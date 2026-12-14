import gg.meza.stonecraft.mod
import org.gradle.api.tasks.bundling.AbstractArchiveTask
import org.gradle.language.jvm.tasks.ProcessResources

plugins {
    id("gg.meza.stonecraft")
}

repositories {
    maven("https://maven.terraformersmc.com/") { name = "TerraformersMC" } // Mod Menu
    maven("https://maven.shedaniel.me/") { name = "Shedaniel" } // Cloth Config
}

val hasYarnMappings = project.hasProperty("yarn_mappings")

// Numeric, component-wise Minecraft version comparison ("26.3" >= "26.2", "1.21.11" >= "1.21.1").
fun mcAtLeast(version: String): Boolean {
    val current = mod.minecraftVersion.split(".").map { it.toInt() }
    val other = version.split(".").map { it.toInt() }
    for (i in 0 until maxOf(current.size, other.size)) {
        val c = current.getOrElse(i) { 0 }
        val o = other.getOrElse(i) { 0 }
        if (c != o) return c > o
    }
    return true
}
// The config screen (Cloth Config + Mod Menu) is Fabric-only. Every Fabric target has a
// matching build of both (see versions/dependencies/). Cloth Config's first 26.2 build
// shipped an `intermediary`-namespace access widener that Loom rejects on Mojmap-only
// targets; current 26.x builds use `official`.
val hasConfigScreenSupport = mod.isFabric

// Cloth Config's Yarn build only works on Fabric
dependencies {
    if (hasConfigScreenSupport && mod.isFabric) {
        // cloth-config-fabric's own POM hard-pins a very old fabric-api (0.83.0+1.20) as a compile
        // dependency. Fabric API dropped the fabric-mining-level-api-v1 submodule as of the 1.21
        // tool-component rework, so on >=1.21 there's no newer version for Gradle to conflict-resolve
        // that stale, now-incompatible submodule against - it leaks onto the runtime classpath as-is
        // and its Mixin (targeting the pre-rework SwordItem.isSuitableFor) crashes when the
        // server/datagen bootstrap first loads SwordItem. Nothing on >=1.21 needs this submodule
        // (mining levels were replaced by tool components), so exclude it outright.
        // Mojmap-only (26.2+) targets have nothing to remap, so Loom doesn't create its mod*
        // configurations there - the plain Java ones take mod jars as-is.
        val implementationConf = if (hasYarnMappings) "modImplementation" else "implementation"
        val compileOnlyConf = if (hasYarnMappings) "modCompileOnly" else "compileOnly"
        val localRuntimeConf = if (hasYarnMappings) "modLocalRuntime" else "localRuntime"

        implementationConf("me.shedaniel.cloth:cloth-config-fabric:${project.property("cloth_config_version")}") {
            exclude(group = "net.fabricmc.fabric-api", module = "fabric-mining-level-api-v1")
        }

        // Mod Menu is an optional/soft dependency
        compileOnlyConf("com.terraformersmc:modmenu:${project.property("modmenu_version")}")
        localRuntimeConf("com.terraformersmc:modmenu:${project.property("modmenu_version")}")
    }
}

java {
    // Loom will automatically attach sourcesJar to a RemapSourcesJar task and to the
    // "build" task if it is present. If you remove this, sources will not be generated.
    withSourcesJar()
}

// 26.3 restructured worldgen (configured features folded into worldgen/feature), so its
// datagen output can't share 26.2's Mojmap directory.
val generatedResourcesDir: Directory = rootProject.layout.projectDirectory.dir(
    when {
        hasYarnMappings -> "src/main/generated/yarn"
        mcAtLeast("26.3") -> "src/main/generated/mojmap-26.3-plus"
        else -> "src/main/generated/mojmap"
    }
)
modSettings {
    generatedResources = generatedResourcesDir
}

// Recipe in 1.21.1 changed from `item` to `id`
// Recipe in 1.21.11 flattened the ingredient format
// 26.3 made brewing and composting data-driven (brewing recipes, context_int_provider) and
// reworked the advancement and loot table schemas, so it gets its own recipe/advancement output,
// converted loot tables (see processResources) and those new data files.
val recipeGeneratedResources: String = when {
    mcAtLeast("26.3") -> "versions/data/26.3-plus/src/main/resources"
    mcAtLeast("1.21.11") -> "versions/data/1.21.11-plus/src/main/resources"
    mcAtLeast("1.21.1") -> "versions/data/1.21.1/src/main/resources"
    else -> "versions/data/1.20.1/src/main/resources"
}

// Hand-written 26.2-only data that isn't datagen'd (the yew shelf's recipe advancement); 26.3
// renamed recipe_unlocked's `recipe` to `recipes`, so 26.3-plus carries its own copy.
val recipe26_2OnlyResources: String? = if (mod.minecraftVersion == "26.2") {
    "versions/data/26.2/src/main/resources"
} else {
    null
}

// 26.4 made dispenser behaviors data-driven; this overrides vanilla's bone meal behavior list
// (see ModDispenserBehavior.GrowOrHarvestFlowerBehavior).
val dispenseBehaviorResources: String? = if (mcAtLeast("26.4")) {
    "versions/data/26.4-plus/src/main/resources"
} else {
    null
}

// Loot table folder is singularized in 1.21.1+ (data/minecraft/loot_tables/{blocks,entities,gameplay,items}/*.json)
val lootTableResources: String = if (mod.minecraftVersion == "1.20.1") {
    "versions/data/1.20.1/src/main/resources"
} else {
    "versions/data/1.21.1-plus/src/main/resources"
}

// Tag folder is singularized in 1.21.1+ (data/minecraft/tags/{block,entity,gameplay,item}/*.json)
val tagResources: String = if (mod.minecraftVersion == "1.20.1") {
    "versions/data/1.20.1/src/main/resources"
} else {
    "versions/data/1.21.1-plus/src/main/resources"
}

// 26.2 moved sign rendering onto ordinary blockstate + block-model JSON; this overrides the
// shared, model-less blockstate/model used by every earlier version.
val signBlockAssetResources: String? = if (mcAtLeast("26.2")) {
    "versions/data/26.2-plus/src/main/resources"
} else {
    null
}

// Only Fabric builds ship the Cloth Config screen, so only they depend on it.
val clothConfigDependsLine = if (hasConfigScreenSupport) ",\n\t\t\"cloth-config\": \"*\"" else ""

// SignBlockEntityRendererMixin/HangingSignBlockEntityRendererMixin only exist for >=1.21 && <26.2
// (see their Stonecutter guards); listing them unconditionally makes Mixin log "was not found"
// errors on 1.20.1 and 26.2, where the classes compile to nothing.
val signRendererMixinsLine = if (mod.minecraftVersion == "1.21.1" || mod.minecraftVersion == "1.21.11") {
    ",\n  \"client\": [\n    \"client.SignBlockEntityRendererMixin\",\n    \"client.HangingSignBlockEntityRendererMixin\"\n  ]"
} else {
    ""
}

tasks.named<ProcessResources>("processResources") {
    // Gradle doesn't see values captured inside filter {} lambdas, so declare them as inputs;
    // otherwise changing one leaves a stale, UP-TO-DATE fabric.mod.json / mixins config.
    inputs.property("clothConfigDependsLine", clothConfigDependsLine)
    inputs.property("signRendererMixinsLine", signRendererMixinsLine)
    filesMatching("fabric.mod.json") {
        filter { line -> line.replace("@CLOTH_CONFIG_DEPENDS_LINE@", clothConfigDependsLine) }
    }
    filesMatching("emeraldisleflora.mixins.json") {
        filter { line -> line.replace("@SIGN_RENDERER_MIXINS_LINE@", signRendererMixinsLine) }
    }
    // NeoForge 26.3 dropped its compostables data map (composting is an item property now,
    // see ModBlocks.compostChance), so don't ship a file for a data map that no longer exists.
    if (mcAtLeast("26.3")) {
        exclude("data/neoforge/data_maps/item/compostables.json")
    }
    // 26.3 reworked the loot table schema (conditions -> condition, functions -> modifier, ...) and
    // replaced block-model elements' `shade` with `shade_direction_override`. 26.3-plus carries
    // converted copies of every affected file; drop the older-format copies at the same path that
    // src/main/resources and the shared 1.21.1-plus/26.2-plus directories (still needed for
    // everything else) would otherwise also bring.
    if (mcAtLeast("26.3")) {
        val overrideRoot = rootProject.file("versions/data/26.3-plus/src/main/resources")
        val overridden = overrideRoot.walkTopDown().filter { it.isFile }
            .map { it.relativeTo(overrideRoot).invariantSeparatorsPath }.toSet()
        eachFile {
            if (path in overridden && !file.absolutePath.startsWith(overrideRoot.absolutePath + File.separator)) {
                exclude()
            }
        }
    }
}

// Stonecraft (as of 1.15) packs generatedResources into the jar (and dev-run classpath) itself,
// except on NeoForge >=1.21.4, where it expects NeoForge's split client/ + server/ datagen layout
// instead of this repo's single shared directory - so only those targets need it added here.
if (mod.isNeoforge && mcAtLeast("1.21.4")) {
    sourceSets.main {
        resources.srcDir(generatedResourcesDir)
    }
}

// Stonecraft 1.15 points Fabric datagen's output at the per-target project directory
// (versions/<target>/src/main/generated) rather than modSettings.generatedResources, which
// would leave the checked-in, shared output directories above stale. Point it back (run
// properties are a map, so this replaces Stonecraft's value).
if (mod.isFabric) {
    loom.runs.matching { it.name == "datagen" }.configureEach {
        property("fabric-api.datagen.output-dir", generatedResourcesDir.asFile.absolutePath)
    }
}

// These aren't covered by Stonecraft's ForgeLike auto-add, so every loader needs them added explicitly.
// Deduplicated by directory value since they often resolve to the same path.
listOfNotNull(recipeGeneratedResources, recipe26_2OnlyResources, lootTableResources, tagResources, signBlockAssetResources, dispenseBehaviorResources).distinct().forEach {
    sourceSets.main {
        resources.srcDir(rootProject.layout.projectDirectory.dir(it))
    }
}

// signBlockAssetResources overrides files at the same path as src/main/resources; sourcesJar
// needs an explicit duplicates strategy for that overlap (processResources handles it fine by default).
tasks.named<Jar>("sourcesJar") {
    duplicatesStrategy = DuplicatesStrategy.INCLUDE
}

tasks.named<Jar>("jar") {
    from(rootProject.layout.projectDirectory.file("LICENSE")) {
        rename { "${it}_${mod.id}" }
    }
}

// Dev convenience: copy this target's built jar into the matching Prism Launcher
// instance's mods folder. Instance folder names are expected to match
// the chiseled subproject name exactly (e.g. "1.21.11-neoforge").
val prismInstancesDir = (project.findProperty("prismInstancesDir") as String?)
    ?: "/home/Rhonan/.var/app/org.prismlauncher.PrismLauncher/data/PrismLauncher/instances"

tasks.register<Copy>("deployToPrism") {
    group = "deployment"
    description = "Copies the built jar into this target's matching Prism Launcher instance's mods folder."

    val instanceDir = file(prismInstancesDir).resolve(project.name)
    val modsDir = instanceDir.resolve("minecraft/mods")
    // Mojmap-only targets (no yarn_mappings, e.g. 26.2+) have nothing to remap, so Loom
    // doesn't create a remapJar task there - fall back to the plain jar task's output.
    val jarTaskName = if (tasks.names.contains("remapJar")) "remapJar" else "jar"
    val jarTask = tasks.named<AbstractArchiveTask>(jarTaskName)
    dependsOn(jarTask)

    onlyIf {
        val exists = instanceDir.exists()
        if (!exists) logger.warn("deployToPrism: no Prism instance '${project.name}' at $instanceDir, skipping")
        exists
    }

    doFirst {
        modsDir.mkdirs()
        modsDir.listFiles { f -> f.name.startsWith("${mod.id}-") && f.name.endsWith(".jar") }
            ?.forEach { it.delete() }
    }

    from(jarTask.flatMap { it.archiveFile })
    into(modsDir)
}

// Changelog for the current version is extracted from the CHANGELOG.md file, if it exists and has an entry for this version.
val changelogForCurrentVersion = run {
    val file = rootProject.layout.projectDirectory.file("CHANGELOG.md").asFile
    if (!file.exists()) return@run "No changelog provided."
    val lines = file.readLines()
    val start = lines.indexOfFirst { it.startsWith("## [${mod.version}]") }
    if (start == -1) return@run "No changelog provided."
    val end = lines.drop(start + 1).indexOfFirst { it.startsWith("## ") }
        .let { if (it == -1) lines.size else start + 1 + it }
    lines.subList(start + 1, end).joinToString("\n").trim()
}

// mod.loader is the lowercase Stonecutter loader id ("fabric"/"forge"/"neoforge").
val loaderDisplayName = when (mod.loader) {
    "neoforge" -> "NeoForge"
    else -> mod.loader.replaceFirstChar { it.uppercase() }
}

publishMods {
    version.set("${mod.version}+${mod.minecraftVersion}-${mod.loader}")
    displayName.set("${mod.name} ${mod.version} ($loaderDisplayName ${mod.minecraftVersion})")
    changelog.set(changelogForCurrentVersion)

    // Only do Modrinth if the environment variables are present, so CI can skip it if the secrets aren't set up.
    if (project.providers.environmentVariable("MODRINTH_TOKEN").isPresent &&
        project.providers.environmentVariable("MODRINTH_ID").isPresent) {
        modrinth {
            // Only require fabric-api if this is a Fabric build.
            if (mod.isFabric) {
                requires("fabric-api")
                // Only require cloth-config and modmenu if this is a Fabric build with config screen support.
                if (hasConfigScreenSupport) {
                    requires("cloth-config")
                    optional("modmenu")
                }
            }
        }
    }
}

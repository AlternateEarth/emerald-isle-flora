plugins {
    id("dev.kikugie.stonecutter")
    id("gg.meza.stonecraft")
}

stonecutter active "1.20.1-fabric" /* [SC] DO NOT EDIT */

// Regenerates every checked-in datagen output and tidies it up, in one command:
//   ./gradlew runDatagenWithCleanup
// 1. Clears each shared generated tree (and its gitignored .cache), so the output is exactly
//    what CI's clean checkout generates and anything no longer generated disappears.
// 2. Runs one Fabric target's runDatagen per tree, one after another (two runs into the same
//    tree race on Fabric's stale-file cache and can delete files - see CONTRIBUTING.md).
// 3. Moves the recipe/advancement output out of each tree into its versions/data format
//    group, keeping the hand-written yew_shelf.json files.
// Review and commit the result with `git status -- src/main/generated versions/data`.
data class DatagenTree(
    val target: String,       // Fabric target whose runDatagen writes this tree
    val tree: String,         // src/main/generated/<tree>
    val dataGroup: String,    // versions/data/<dataGroup>, where its recipes live
    val recipeDir: String,    // recipe output folder names, which changed at 1.21
    val advancementDir: String,
)

val datagenTrees = listOf(
    DatagenTree("1.20.1-fabric", "yarn", "1.20.1", "recipes", "advancements"),
    DatagenTree("26.2-fabric", "mojmap", "1.21.11-plus", "recipe", "advancement"),
    DatagenTree("26.3-fabric", "mojmap-26.3-plus", "26.3-plus", "recipe", "advancement"),
)

val repoDir = layout.projectDirectory.asFile

val clearGeneratedTasks = datagenTrees.map { t ->
    tasks.register<Delete>("clearGenerated-${t.tree}") {
        group = "datagen"
        description = "Deletes src/main/generated/${t.tree} before runDatagenWithCleanup regenerates it."
        delete(repoDir.resolve("src/main/generated/${t.tree}"))
    }
}

// Order only, so a plain :<target>:runDatagen still works on its own: each run waits for its
// tree to be cleared and for the previous tree's run to finish.
gradle.projectsEvaluated {
    datagenTrees.forEachIndexed { i, t ->
        project(":${t.target}").tasks.named("runDatagen") {
            mustRunAfter(clearGeneratedTasks[i])
            if (i > 0) mustRunAfter(":${datagenTrees[i - 1].target}:runDatagen")
        }
    }
}

tasks.register("runDatagenWithCleanup") {
    group = "datagen"
    description = "Runs every datagen target in turn, then moves recipe/advancement output into versions/data."
    dependsOn(clearGeneratedTasks)
    dependsOn(datagenTrees.map { ":${it.target}:runDatagen" })

    doLast {
        for (t in datagenTrees) {
            val generated = repoDir.resolve("src/main/generated/${t.tree}/data/emeraldisleflora")
            val group = repoDir.resolve("versions/data/${t.dataGroup}/src/main/resources/data/emeraldisleflora")
            for (dir in listOf(t.recipeDir, t.advancementDir)) {
                val from = generated.resolve(dir)
                if (!from.isDirectory) throw GradleException("${t.target} wrote no $dir output to $from")
                val to = group.resolve(dir)
                // Replace the group's generated files, but keep the hand-written yew shelf.
                to.walkBottomUp().filter { it.isFile && it.name != "yew_shelf.json" }.forEach { it.delete() }
                to.walkBottomUp().filter { it.isDirectory && it != to && it.list().isNullOrEmpty() }.forEach { it.delete() }
                from.copyRecursively(to, overwrite = true)
                from.deleteRecursively()
            }
        }
        logger.lifecycle("Datagen done. Review and commit: git status -- src/main/generated versions/data")
    }
}

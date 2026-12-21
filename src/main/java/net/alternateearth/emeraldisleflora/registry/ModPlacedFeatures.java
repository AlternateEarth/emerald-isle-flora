package net.alternateearth.emeraldisleflora.registry;

import java.util.List;

import net.alternateearth.emeraldisleflora.EmeraldIsleFlora;
/*? if <26.2 {*/
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.PlacedFeature;
import net.minecraft.world.gen.feature.PlacedFeatures;
import net.minecraft.world.gen.placementmodifier.BiomePlacementModifier;
import net.minecraft.world.gen.placementmodifier.PlacementModifier;
import net.minecraft.world.gen.placementmodifier.RarityFilterPlacementModifier;
import net.minecraft.world.gen.placementmodifier.SquarePlacementModifier;
import net.minecraft.world.gen.placementmodifier.SurfaceWaterDepthFilterPlacementModifier;
/*?} else {*/
/*import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
/^? if <26.3 {^/
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.RandomOffsetPlacement;
/^?} else {^/
/^import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.OffsetPlacement;
^//^?}^/
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.placement.RarityFilter;
import net.minecraft.world.level.levelgen.placement.SurfaceWaterDepthFilter;
*/
/*?}*/

public class ModPlacedFeatures {
    // ModConfig field that switches natural yew generation off (ConfigEnabledPlacementModifier). Saplings don't use it.
    private static final String YEW_TREE_GENERATION_OPTION = "enableYewTreeGeneration";

    /*? if <26.2 {*/
    public static final RegistryKey<PlacedFeature> PATCH_BELLS_OF_IRELAND_MEADOW_KEY = registerKey("patch_bells_of_ireland_meadow");
    public static final RegistryKey<PlacedFeature> PATCH_BELLS_OF_IRELAND_PLAINS_KEY = registerKey("patch_bells_of_ireland_plains");

    public static final RegistryKey<PlacedFeature> PATCH_BOG_ROSEMARY_SWAMP_KEY = registerKey("patch_bog_rosemary_swamp");
    public static final RegistryKey<PlacedFeature> PATCH_BOG_ROSEMARY_MANGROVE_SWAMP_KEY = registerKey("patch_bog_rosemary_mangrove_swamp");

    public static final RegistryKey<PlacedFeature> PATCH_BULBOUS_BUTTERCUP_PLAINS_KEY = registerKey("patch_bulbous_buttercup_plains");
    public static final RegistryKey<PlacedFeature> PATCH_BULBOUS_BUTTERCUP_SUNFLOWER_PLAINS_KEY = registerKey("patch_bulbous_buttercup_sunflower_plains");
    public static final RegistryKey<PlacedFeature> PATCH_BULBOUS_BUTTERCUP_MEADOW_KEY = registerKey("patch_bulbous_buttercup_meadow");

    public static final RegistryKey<PlacedFeature> PATCH_BLUEBELL_FOREST_KEY = registerKey("patch_bluebell_forest");
    public static final RegistryKey<PlacedFeature> PATCH_BLUEBELL_FLOWER_FOREST_KEY = registerKey("patch_bluebell_flower_forest");

    public static final RegistryKey<PlacedFeature> YEW_TREE_FOREST_KEY = registerKey("yew_tree_forest");
    /*?} else {*/
    /*public static final ResourceKey<PlacedFeature> PATCH_BELLS_OF_IRELAND_MEADOW_KEY = registerKey("patch_bells_of_ireland_meadow");
    public static final ResourceKey<PlacedFeature> PATCH_BELLS_OF_IRELAND_PLAINS_KEY = registerKey("patch_bells_of_ireland_plains");

    public static final ResourceKey<PlacedFeature> PATCH_BOG_ROSEMARY_SWAMP_KEY = registerKey("patch_bog_rosemary_swamp");
    public static final ResourceKey<PlacedFeature> PATCH_BOG_ROSEMARY_MANGROVE_SWAMP_KEY = registerKey("patch_bog_rosemary_mangrove_swamp");

    public static final ResourceKey<PlacedFeature> PATCH_BULBOUS_BUTTERCUP_PLAINS_KEY = registerKey("patch_bulbous_buttercup_plains");
    public static final ResourceKey<PlacedFeature> PATCH_BULBOUS_BUTTERCUP_SUNFLOWER_PLAINS_KEY = registerKey("patch_bulbous_buttercup_sunflower_plains");
    public static final ResourceKey<PlacedFeature> PATCH_BULBOUS_BUTTERCUP_MEADOW_KEY = registerKey("patch_bulbous_buttercup_meadow");

    public static final ResourceKey<PlacedFeature> PATCH_BLUEBELL_FOREST_KEY = registerKey("patch_bluebell_forest");
    public static final ResourceKey<PlacedFeature> PATCH_BLUEBELL_FLOWER_FOREST_KEY = registerKey("patch_bluebell_flower_forest");
    
    public static final ResourceKey<PlacedFeature> YEW_TREE_FOREST_KEY = registerKey("yew_tree_forest");*/
    /*?}*/

    //--------------------------------------------------------------------------------------------------------------------------------------------------

    /*? if <26.2 {*/
    public static void bootstrap(Registerable<PlacedFeature> context) {
        var configuredFeatureRegistryEntryLookup = context.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);

        register(
            context,
            PATCH_BELLS_OF_IRELAND_MEADOW_KEY,
            configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.PATCH_BELLS_OF_IRELAND_KEY),
            List.of(
                RarityFilterPlacementModifier.of(8),
                SquarePlacementModifier.of(),
                PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP,
                BiomePlacementModifier.of()
            )
        );

        register(
            context,
            PATCH_BELLS_OF_IRELAND_PLAINS_KEY,
            configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.PATCH_BELLS_OF_IRELAND_KEY),
            List.of(
                RarityFilterPlacementModifier.of(32),
                SquarePlacementModifier.of(),
                PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP,
                BiomePlacementModifier.of()
            )
        );

        register(
            context,
            PATCH_BOG_ROSEMARY_SWAMP_KEY,
            configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.PATCH_BLENDED_BOG_ROSEMARY_KEY),
            List.of(
                RarityFilterPlacementModifier.of(40),
                SquarePlacementModifier.of(),
                PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP,
                BiomePlacementModifier.of()
            )
        );

        register(
            context,
            PATCH_BOG_ROSEMARY_MANGROVE_SWAMP_KEY,
            configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.PATCH_BOG_ROSEMARY_KEY),
            List.of(
                RarityFilterPlacementModifier.of(8),
                SquarePlacementModifier.of(),
                PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP,
                BiomePlacementModifier.of()
            )
        );

        register(
            context,
            PATCH_BULBOUS_BUTTERCUP_PLAINS_KEY,
            configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.PATCH_BLENDED_BULBOUS_BUTTERCUP_KEY),
            List.of(
                RarityFilterPlacementModifier.of(16),
                SquarePlacementModifier.of(),
                PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP,
                BiomePlacementModifier.of()
            )
        );

        register(
            context,
            PATCH_BULBOUS_BUTTERCUP_SUNFLOWER_PLAINS_KEY,
            configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.PATCH_BLENDED_BULBOUS_BUTTERCUP_KEY),
            List.of(
                RarityFilterPlacementModifier.of(16),
                SquarePlacementModifier.of(),
                PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP,
                BiomePlacementModifier.of()
            )
        );

        register(
            context,
            PATCH_BULBOUS_BUTTERCUP_MEADOW_KEY,
            configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.PATCH_BLENDED_BULBOUS_BUTTERCUP_KEY),
            List.of(
                RarityFilterPlacementModifier.of(24),
                SquarePlacementModifier.of(),
                PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP,
                BiomePlacementModifier.of()
            )
        );

        register(
            context,
            PATCH_BLUEBELL_FOREST_KEY,
            configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.PATCH_BLUEBELL_KEY),
            List.of(
                RarityFilterPlacementModifier.of(24),
                SquarePlacementModifier.of(),
                PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP,
                BiomePlacementModifier.of()
            )
        );

        register(
            context,
            PATCH_BLUEBELL_FLOWER_FOREST_KEY,
            configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.PATCH_BLUEBELL_KEY),
            List.of(
                RarityFilterPlacementModifier.of(12),
                SquarePlacementModifier.of(),
                PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP,
                BiomePlacementModifier.of()
            )
        );

        register(
            context,
            YEW_TREE_FOREST_KEY,
            configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.YEW_TREE_TALL_NARROW_KEY),
            List.of(
                new ConfigEnabledPlacementModifier(YEW_TREE_GENERATION_OPTION),
                RarityFilterPlacementModifier.of(4),
                SquarePlacementModifier.of(),
                SurfaceWaterDepthFilterPlacementModifier.of(0),
                PlacedFeatures.OCEAN_FLOOR_HEIGHTMAP,
                BiomePlacementModifier.of(),
                PlacedFeatures.wouldSurvive(ModBlocks.YEW_SAPLING)
            )
        );
    }
    /*?} else {*/
    /*
    // 26.2: tries=64/xzSpread=6/ySpread=4 (previously on RandomPatchFeatureConfig) is now
    // two extra placement modifiers: CountPlacement.of(64) and RandomOffsetPlacement.ofTriangle(6, 4).
    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        /^? if <26.3 {^/
        var configuredFeatureRegistryEntryLookup = context.lookup(Registries.CONFIGURED_FEATURE);
        /^?} else {^/
        /^var configuredFeatureRegistryEntryLookup = context.lookup(Registries.FEATURE);
        ^//^?}^/

        register(
            context,
            PATCH_BELLS_OF_IRELAND_MEADOW_KEY,
            configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.PATCH_BELLS_OF_IRELAND_KEY),
            List.of(
                RarityFilter.onAverageOnceEvery(8),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome(),
                CountPlacement.of(64),
                patchOffset(),
                onlyInAir()
            )
        );

        register(
            context,
            PATCH_BELLS_OF_IRELAND_PLAINS_KEY,
            configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.PATCH_BELLS_OF_IRELAND_KEY),
            List.of(
                RarityFilter.onAverageOnceEvery(32),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome(),
                CountPlacement.of(64),
                patchOffset(),
                onlyInAir()
            )
        );

        register(
            context,
            PATCH_BOG_ROSEMARY_SWAMP_KEY,
            configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.PATCH_BLENDED_BOG_ROSEMARY_KEY),
            List.of(
                RarityFilter.onAverageOnceEvery(40),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome(),
                CountPlacement.of(64),
                patchOffset(),
                onlyInAir()
            )
        );

        register(
            context,
            PATCH_BOG_ROSEMARY_MANGROVE_SWAMP_KEY,
            configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.PATCH_BOG_ROSEMARY_KEY),
            List.of(
                RarityFilter.onAverageOnceEvery(8),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome(),
                CountPlacement.of(64),
                patchOffset(),
                onlyInAir()
            )
        );

        register(
            context,
            PATCH_BULBOUS_BUTTERCUP_PLAINS_KEY,
            configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.PATCH_BLENDED_BULBOUS_BUTTERCUP_KEY),
            List.of(
                RarityFilter.onAverageOnceEvery(16),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome(),
                CountPlacement.of(64),
                patchOffset(),
                onlyInAir()
            )
        );

        register(
            context,
            PATCH_BULBOUS_BUTTERCUP_SUNFLOWER_PLAINS_KEY,
            configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.PATCH_BLENDED_BULBOUS_BUTTERCUP_KEY),
            List.of(
                RarityFilter.onAverageOnceEvery(16),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome(),
                CountPlacement.of(64),
                patchOffset(),
                onlyInAir()
            )
        );

        register(
            context,
            PATCH_BULBOUS_BUTTERCUP_MEADOW_KEY,
            configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.PATCH_BLENDED_BULBOUS_BUTTERCUP_KEY),
            List.of(
                RarityFilter.onAverageOnceEvery(24),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome(),
                CountPlacement.of(64),
                patchOffset(),
                onlyInAir()
            )
        );

        register(
            context,
            PATCH_BLUEBELL_FOREST_KEY,
            configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.PATCH_BLUEBELL_KEY),
            List.of(
                RarityFilter.onAverageOnceEvery(24),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome(),
                CountPlacement.of(64),
                patchOffset(),
                onlyInAir()
            )
        );

        register(
            context,
            PATCH_BLUEBELL_FLOWER_FOREST_KEY,
            configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.PATCH_BLUEBELL_KEY),
            List.of(
                RarityFilter.onAverageOnceEvery(12),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome(),
                CountPlacement.of(64),
                patchOffset(),
                onlyInAir()
            )
        );

        register(
            context,
            YEW_TREE_FOREST_KEY,
            configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.YEW_TREE_TALL_NARROW_KEY),
            List.of(
                new ConfigEnabledPlacementModifier(YEW_TREE_GENERATION_OPTION),
                RarityFilter.onAverageOnceEvery(4),
                InSquarePlacement.spread(),
                SurfaceWaterDepthFilter.forMaxDepth(0),
                PlacementUtils.HEIGHTMAP_OCEAN_FLOOR,
                BiomeFilter.biome(),
                PlacementUtils.filteredByBlockSurvival(ModBlocks.YEW_SAPLING)
            )
        );
    }
    */
    /*?}*/

    //--------------------------------------------------------------------------------------------------------------------------------------------------

    /*? if <26.2 {*/
    public static RegistryKey<PlacedFeature> registerKey(String name) {
        return RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of(EmeraldIsleFlora.MOD_ID, name));
    }

    private static void register(Registerable<PlacedFeature> context, RegistryKey<PlacedFeature> key, RegistryEntry<ConfiguredFeature<?, ?>> configuration, List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
    /*?} else {*/
    /*public static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(EmeraldIsleFlora.MOD_ID, name));
    }

    /^? if <26.3 {^/
    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, Holder<ConfiguredFeature<?, ?>> configuration, List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }

    private static PlacementModifier patchOffset() {
        return RandomOffsetPlacement.ofTriangle(6, 4);
    }
    /^?} else {^/
    /^// 26.3: ConfiguredFeature -> Feature (see ModConfiguredFeatures), RandomOffsetPlacement -> OffsetPlacement.
    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, Holder<Feature> configuration, List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }

    private static PlacementModifier patchOffset() {
        return OffsetPlacement.ofTriangle(6, 4);
    }
    ^//^?}^/

    // Last modifier of every patch: the offset above moves each try up to 4 blocks up or down, and
    // simple_block only checks canSurvive, not what it replaces, so without this a flower can replace
    // the surface grass block (leaving a 1-deep pit), buried dirt or water. Matches vanilla's 26.2+
    // flower patches, and the air-only check the pre-26.2 random_patch feature had built in.
    private static PlacementModifier onlyInAir() {
        return BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE);
    }
    *//*?}*/
}

package net.alternateearth.emeraldisleflora.registry;

import net.alternateearth.emeraldisleflora.EmeraldIsleFlora;
/*? if <26.2 {*/
import net.minecraft.block.BlockState;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
/*? if <1.21.11 {*/
import net.minecraft.util.collection.DataPool;
/*?} else {*/
/*import net.minecraft.util.collection.WeightedPool;*/
/*?}*/
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.FeatureConfig;
import net.minecraft.world.gen.feature.PlacedFeatures;
import net.minecraft.world.gen.feature.RandomPatchFeatureConfig;
import net.minecraft.world.gen.feature.SimpleBlockFeatureConfig;
import net.minecraft.world.gen.feature.TreeFeatureConfig;
import net.minecraft.world.gen.feature.size.TwoLayersFeatureSize;
import net.minecraft.world.gen.foliage.LargeOakFoliagePlacer;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import net.minecraft.world.gen.stateprovider.WeightedBlockStateProvider;
import net.minecraft.world.gen.trunk.StraightTrunkPlacer;
/*?} else {*/
/*import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.random.WeightedList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.state.BlockState;
/^? if <26.3 {^/
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
/^?} else {^/
/^import net.minecraft.data.worldgen.BlockStateProviders;
import net.minecraft.world.level.levelgen.feature.SimpleBlockFeature;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
^//^?}^/
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FancyFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
*/
/*?}*/

public class ModConfiguredFeatures {
    /*? if <26.2 {*/
    public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_BELLS_OF_IRELAND_KEY = registerKey("patch_bells_of_ireland");
    public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_BOG_ROSEMARY_KEY = registerKey("patch_bog_rosemary");
    public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_BLENDED_BOG_ROSEMARY_KEY = registerKey("patch_blended_bog_rosemary");
    public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_BLENDED_BULBOUS_BUTTERCUP_KEY = registerKey("patch_blended_bulbous_buttercup");
    public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_BLUEBELL_KEY = registerKey("patch_bluebell");
    public static final RegistryKey<ConfiguredFeature<?, ?>> YEW_TREE_TALL_NARROW_KEY = registerKey("yew_tree_tall_narrow");
    /*?} else {*/
    /*// 26.3: ConfiguredFeature was folded into Feature itself (now a registry of configured
    // feature records, worldgen/feature instead of worldgen/configured_feature).
    /^? if <26.3 {^/
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_BELLS_OF_IRELAND_KEY = registerKey("patch_bells_of_ireland");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_BOG_ROSEMARY_KEY = registerKey("patch_bog_rosemary");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_BLENDED_BOG_ROSEMARY_KEY = registerKey("patch_blended_bog_rosemary");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_BLENDED_BULBOUS_BUTTERCUP_KEY = registerKey("patch_blended_bulbous_buttercup");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_BLUEBELL_KEY = registerKey("patch_bluebell");
    public static final ResourceKey<ConfiguredFeature<?, ?>> YEW_TREE_TALL_NARROW_KEY = registerKey("yew_tree_tall_narrow");
    /^?} else {^/
    /^public static final ResourceKey<Feature> PATCH_BELLS_OF_IRELAND_KEY = registerKey("patch_bells_of_ireland");
    public static final ResourceKey<Feature> PATCH_BOG_ROSEMARY_KEY = registerKey("patch_bog_rosemary");
    public static final ResourceKey<Feature> PATCH_BLENDED_BOG_ROSEMARY_KEY = registerKey("patch_blended_bog_rosemary");
    public static final ResourceKey<Feature> PATCH_BLENDED_BULBOUS_BUTTERCUP_KEY = registerKey("patch_blended_bulbous_buttercup");
    public static final ResourceKey<Feature> PATCH_BLUEBELL_KEY = registerKey("patch_bluebell");
    public static final ResourceKey<Feature> YEW_TREE_TALL_NARROW_KEY = registerKey("yew_tree_tall_narrow");
    ^//^?}^/
    *//*?}*/

    //--------------------------------------------------------------------------------------------------------------------------------------------------

    /*? if <26.2 {*/
    public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> context) {
        register(
            context,
            PATCH_BELLS_OF_IRELAND_KEY,
            Feature.FLOWER,
            new RandomPatchFeatureConfig(
                64,
                6,
                4,
                PlacedFeatures.createEntry(
                    Feature.SIMPLE_BLOCK,
                    new SimpleBlockFeatureConfig(
                        BlockStateProvider.of(ModBlocks.BELLS_OF_IRELAND)
                    )
                ))
        );

        register(
            context,
            PATCH_BOG_ROSEMARY_KEY,
            Feature.FLOWER,
            new RandomPatchFeatureConfig(
                64,
                6,
                4,
                PlacedFeatures.createEntry(
                    Feature.SIMPLE_BLOCK,
                    new SimpleBlockFeatureConfig(
                        BlockStateProvider.of(ModBlocks.BOG_ROSEMARY)
                    )
                ))
        );

        register(
            context,
            PATCH_BLENDED_BOG_ROSEMARY_KEY,
            Feature.FLOWER,
            new RandomPatchFeatureConfig(
                64,
                6,
                4,
                PlacedFeatures.createEntry(
                    Feature.SIMPLE_BLOCK,
                    new SimpleBlockFeatureConfig(
                        new WeightedBlockStateProvider(
                            statePool()
                                .add(ModBlocks.BOG_ROSEMARY.getDefaultState(), 4)
                                .add(ModBlocks.GROWN_BOG_ROSEMARY.getDefaultState(), 1)
                        )
                    )
                )
            )
        );

        register(
            context,
            PATCH_BLENDED_BULBOUS_BUTTERCUP_KEY,
            Feature.FLOWER,
            new RandomPatchFeatureConfig(
                64,
                6,
                4,
                PlacedFeatures.createEntry(
                    Feature.SIMPLE_BLOCK,
                    new SimpleBlockFeatureConfig(
                        new WeightedBlockStateProvider(
                            statePool()
                                .add(ModBlocks.BULBOUS_BUTTERCUP.getDefaultState(), 1)
                                .add(ModBlocks.GROWN_BULBOUS_BUTTERCUP.getDefaultState(), 2)
                        )
                    )
                ))
        );

        register(
            context,
            PATCH_BLUEBELL_KEY,
            Feature.FLOWER,
            new RandomPatchFeatureConfig(
                64,
                6,
                4,
                PlacedFeatures.createEntry(
                    Feature.SIMPLE_BLOCK,
                    new SimpleBlockFeatureConfig(
                        BlockStateProvider.of(ModBlocks.BLUEBELL)
                    )
                ))
        );

        // Tall & Narrow Yew Tree
        register(
            context,
            YEW_TREE_TALL_NARROW_KEY,
            Feature.TREE,
            new TreeFeatureConfig.Builder(
                BlockStateProvider.of(ModBlocks.YEW_LOG),
                new StraightTrunkPlacer(11, 2, 1),
                BlockStateProvider.of(ModBlocks.YEW_LEAVES),
                new LargeOakFoliagePlacer(ConstantIntProvider.create(2), ConstantIntProvider.create(0), 8),
                new TwoLayersFeatureSize(1, 0, 1)
            ).build()
        );
    }
    /*?} else {*/
    /*
    // 26.2: Feature.FLOWER/RandomPatchFeatureConfig are gone. Tries/spread moved to
    // placement modifiers, leaving just Feature.SIMPLE_BLOCK + SimpleBlockConfiguration here.
    /^? if <26.3 {^/
    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);

        register(
            context,
            PATCH_BELLS_OF_IRELAND_KEY,
            Feature.SIMPLE_BLOCK,
            new SimpleBlockConfiguration(
                BlockStateProvider.simple(ModBlocks.BELLS_OF_IRELAND)
            )
        );

        register(
            context,
            PATCH_BOG_ROSEMARY_KEY,
            Feature.SIMPLE_BLOCK,
            new SimpleBlockConfiguration(
                BlockStateProvider.simple(ModBlocks.BOG_ROSEMARY)
            )
        );

        register(
            context,
            PATCH_BLENDED_BOG_ROSEMARY_KEY,
            Feature.SIMPLE_BLOCK,
            new SimpleBlockConfiguration(
                new WeightedStateProvider(
                    statePool()
                        .add(ModBlocks.BOG_ROSEMARY.defaultBlockState(), 4)
                        .add(ModBlocks.GROWN_BOG_ROSEMARY.defaultBlockState(), 1)
                )
            )
        );

        register(
            context,
            PATCH_BLENDED_BULBOUS_BUTTERCUP_KEY,
            Feature.SIMPLE_BLOCK,
            new SimpleBlockConfiguration(
                new WeightedStateProvider(
                    statePool()
                        .add(ModBlocks.BULBOUS_BUTTERCUP.defaultBlockState(), 1)
                        .add(ModBlocks.GROWN_BULBOUS_BUTTERCUP.defaultBlockState(), 2)
                )
            )
        );

        register(
            context,
            PATCH_BLUEBELL_KEY,
            Feature.SIMPLE_BLOCK,
            new SimpleBlockConfiguration(
                BlockStateProvider.simple(ModBlocks.BLUEBELL)
            )
        );

        // Tall & Narrow Yew Tree
        register(
            context,
            YEW_TREE_TALL_NARROW_KEY,
            Feature.TREE,
            new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.YEW_LOG),
                new StraightTrunkPlacer(11, 2, 1),
                BlockStateProvider.simple(ModBlocks.YEW_LEAVES),
                new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 8),
                new TwoLayersFeatureSize(1, 0, 1),
                TreeConfiguration.defaultPlaceBelowTreeTrunkProvider(biomes)
            ).build()
        );
    }
    /^?} else {^/
    /^// 26.3: SimpleBlockConfiguration + Feature.SIMPLE_BLOCK are now one SimpleBlockFeature
    // record; BlockStateProvider.simple(...) was renamed of(...).
    public static void bootstrap(BootstrapContext<Feature> context) {
        HolderGetter<BlockStateProvider> stateProviders = context.lookup(Registries.BLOCK_STATE_PROVIDER);

        context.register(PATCH_BELLS_OF_IRELAND_KEY, new SimpleBlockFeature(
            BlockStateProvider.of(ModBlocks.BELLS_OF_IRELAND)
        ));

        context.register(PATCH_BOG_ROSEMARY_KEY, new SimpleBlockFeature(
            BlockStateProvider.of(ModBlocks.BOG_ROSEMARY)
        ));

        context.register(PATCH_BLENDED_BOG_ROSEMARY_KEY, new SimpleBlockFeature(
            new WeightedStateProvider(
                statePool()
                    .add(ModBlocks.BOG_ROSEMARY.defaultBlockState(), 4)
                    .add(ModBlocks.GROWN_BOG_ROSEMARY.defaultBlockState(), 1)
            )
        ));

        context.register(PATCH_BLENDED_BULBOUS_BUTTERCUP_KEY, new SimpleBlockFeature(
            new WeightedStateProvider(
                statePool()
                    .add(ModBlocks.BULBOUS_BUTTERCUP.defaultBlockState(), 1)
                    .add(ModBlocks.GROWN_BULBOUS_BUTTERCUP.defaultBlockState(), 2)
            )
        ));

        context.register(PATCH_BLUEBELL_KEY, new SimpleBlockFeature(
            BlockStateProvider.of(ModBlocks.BLUEBELL)
        ));

        // Tall & Narrow Yew Tree
        context.register(YEW_TREE_TALL_NARROW_KEY, new TreeFeature.Builder(
            BlockStateProvider.of(ModBlocks.YEW_LOG),
            new StraightTrunkPlacer(11, 2, 1),
            BlockStateProvider.of(ModBlocks.YEW_LEAVES),
            new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 8),
            new TwoLayersFeatureSize(1, 0, 1),
            stateProviders.getOrThrow(BlockStateProviders.SOIL_BENEATH_TREE)
        ).build());
    }
    ^//^?}^/
    
    *//*?}*/

    //--------------------------------------------------------------------------------------------------------------------------------------------------

    // DataPool -> WeightedPool (1.21.11) -> WeightedList (26.2), same shape each time.
    // Isolated here so call sites above don't need a version conditional each.
    /*? if <1.21.11 {*/
    private static DataPool.Builder<BlockState> statePool() {
        return DataPool.builder();
    }
    /*?}*/
    /*? if >=1.21.11 && <26.2 {*/
    /*private static WeightedPool.Builder<BlockState> statePool() {
        return WeightedPool.builder();
    }*/
    /*?}*/
    /*? if >=26.2 {*/
    /*private static WeightedList.Builder<BlockState> statePool() {
        return WeightedList.builder();
    }*/
    /*?}*/

    //--------------------------------------------------------------------------------------------------------------------------------------------------

    /*? if <26.2 {*/
    public static RegistryKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(EmeraldIsleFlora.MOD_ID, name));
    }

    private static <FC extends FeatureConfig, F extends Feature<FC>> void register(Registerable<ConfiguredFeature<?, ?>> context, RegistryKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
    /*?} else {*/
    /*/^? if <26.3 {^/
    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, Identifier.fromNamespaceAndPath(EmeraldIsleFlora.MOD_ID, name));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<ConfiguredFeature<?, ?>> context, ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
    /^?} else {^/
    /^public static ResourceKey<Feature> registerKey(String name) {
        return ResourceKey.create(Registries.FEATURE, Identifier.fromNamespaceAndPath(EmeraldIsleFlora.MOD_ID, name));
    }
    ^//^?}^/
    *//*?}*/
}

package net.alternateearth.emeraldisleflora.registry;

/*? if <26.2 {*/
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.SaplingBlock;
/*? if <1.21 {*/
import net.minecraft.block.sapling.SaplingGenerator;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.gen.feature.ConfiguredFeature;
/*?} else {*/
/*import java.util.Optional;
import net.minecraft.block.SaplingGenerator;*/
/*?}*/
/*?} else {*/
/*import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
/^? if <26.3 {^/
import java.util.Optional;
/^?} else {^/
/^import net.minecraft.util.random.WeightedList;
^//^?}^/
*/
/*?}*/

/**
 * The yew sapling. Grows into the Tall & Narrow yew (ModConfiguredFeatures.YEW_TREE_TALL_NARROW_KEY)
 * through vanilla's own sapling logic: random ticks, bone meal and dispensers all work like an oak
 * sapling's. Only the "which tree" lookup is ours.
 */
/*? if <26.2 {*/
/*? if <1.21 {*/
public class ModSaplingBlock extends SaplingBlock {

    private static final SaplingGenerator YEW = new SaplingGenerator() {
        @Override
        protected RegistryKey<ConfiguredFeature<?, ?>> getTreeFeature(Random random, boolean bees) {
            return ModConfiguredFeatures.YEW_TREE_TALL_NARROW_KEY;
        }
    };

    public ModSaplingBlock(AbstractBlock.Settings settings) {
        super(YEW, settings);
    }
}
/*?} else {*/
/*
public class ModSaplingBlock extends SaplingBlock {

    private static final SaplingGenerator YEW = new SaplingGenerator(
        "emeraldisleflora:yew",
        Optional.empty(),
        Optional.of(ModConfiguredFeatures.YEW_TREE_TALL_NARROW_KEY),
        Optional.empty()
    );

    public ModSaplingBlock(AbstractBlock.Settings settings) {
        super(YEW, settings);
    }
}
*/
/*?}*/
/*?} else {*/
/*
public class ModSaplingBlock extends SaplingBlock {

    /^? if <26.3 {^/
    private static final TreeGrower YEW = new TreeGrower(
        "emeraldisleflora:yew",
        Optional.empty(),
        Optional.of(ModConfiguredFeatures.YEW_TREE_TALL_NARROW_KEY),
        Optional.empty()
    );
    /^?} else if <26.4 {^/
    private static final TreeGrower YEW = new TreeGrower(
        "emeraldisleflora:yew",
        WeightedList.of(ModConfiguredFeatures.YEW_TREE_TALL_NARROW_KEY),
        WeightedList.of(),
        WeightedList.of(),
        ModConfiguredFeatures.YEW_TREE_TALL_NARROW_KEY
    );
    ^//^?} else {^/
    private static final TreeGrower YEW = new TreeGrower(
        WeightedList.of(ModConfiguredFeatures.YEW_TREE_TALL_NARROW_KEY),
        WeightedList.of(),
        WeightedList.of(),
        ModConfiguredFeatures.YEW_TREE_TALL_NARROW_KEY
    );
    ^//^?}^/

    public ModSaplingBlock(BlockBehaviour.Properties settings) {
        super(YEW, settings);
    }
}
*/
/*?}*/

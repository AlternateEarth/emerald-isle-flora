package net.alternateearth.emeraldisleflora.registry;

/*? if <26.2 {*/
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.SaplingBlock;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
/*? if <1.21 {*/
import net.minecraft.block.sapling.SaplingGenerator;
import net.minecraft.registry.RegistryKey;
import net.minecraft.world.gen.feature.ConfiguredFeature;
/*?} else {*/
/*import net.minecraft.block.SaplingGenerator;*/
/*?}*/
/*?} else {*/
/*import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
/^? if >=26.3 {^/
/^import net.minecraft.world.level.block.BonemealSource;
^//^?}^/
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;*/
/*?}*/

/**
 * A sapling that's deliberately inert - it plants but never grows via bonemeal or naturally; real
 * tree growth is deferred to a separate branch. SaplingGenerator was renamed TreeGrower at 26.2,
 * alongside a Fertilizable -> BonemealableBlock rename.
 */
/*? if <26.2 {*/
/*? if <1.21 {*/
public class ModSaplingBlock extends SaplingBlock {

    public ModSaplingBlock(AbstractBlock.Settings settings) {
        super(new SaplingGenerator() {
            @Override
            protected RegistryKey<ConfiguredFeature<?, ?>> getTreeFeature(Random random, boolean bees) {
                throw new UnsupportedOperationException("Yew tree growth isn't implemented yet - see ModSaplingBlock");
            }
        }, settings);
    }

    @Override
    public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        // Inert for now - see this class's javadoc.
    }

    @Override
    public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state, boolean isClient) {
        return false;
    }

    @Override
    public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
        return false;
    }
}
/*?} else {*/
/*
public class ModSaplingBlock extends SaplingBlock {

    public ModSaplingBlock(AbstractBlock.Settings settings) {
        super(SaplingGenerator.OAK, settings);
    }

    @Override
    protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        // Inert for now - see this class's javadoc.
    }

    @Override
    public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
        return false;
    }

    @Override
    public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
        return false;
    }
}
*/
/*?}*/
/*?} else {*/
/*
public class ModSaplingBlock extends SaplingBlock {

    public ModSaplingBlock(BlockBehaviour.Properties settings) {
        super(TreeGrower.OAK, settings);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        // Inert for now - see this class's javadoc.
    }

    // 26.3 added a trailing BonemealSource (interaction vs. mob) parameter to both.
    /^? if <26.3 {^/
    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
        return false;
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return false;
    }
    /^?} else {^/
    /^@Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state, BonemealSource source) {
        return false;
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state, BonemealSource source) {
        return false;
    }
    ^//^?}^/
}
*/
/*?}*/

package net.alternateearth.emeraldisleflora.util;

import net.alternateearth.emeraldisleflora.EmeraldIsleFlora;
/*? if <26.2 {*/
import net.minecraft.block.DispenserBlock;
import net.minecraft.block.dispenser.FallibleItemDispenserBehavior;
import net.minecraft.item.BoneMealItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPointer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
/*?} else {*/
/*import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
/^? if <26.4 {^/
import net.minecraft.core.dispenser.OptionalDispenseItemBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.BoneMealItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
/^?} else {^/
/^import com.mojang.serialization.MapCodec;
import net.minecraft.core.Registry;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
^//^?}^/
/^? if neoforge && >=26.4 {^/
/^import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.RegisterEvent;
^//^?}^/

*//*?}*/

public final class ModDispenserBehavior {
    public static void register() {
        EmeraldIsleFlora.LOGGER.info("Registering Dispenser Behavior for " + EmeraldIsleFlora.MOD_ID);

        /*? if <26.2 {*/
        DispenserBlock.registerBehavior(Items.BONE_MEAL, new FallibleItemDispenserBehavior() {
            @Override
            protected ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
                /*? if <1.21 {*/
                World world = pointer.getWorld();
                BlockPos targetPos = pointer.getPos().offset(pointer.getBlockState().get(DispenserBlock.FACING));
                /*?} else {*/
                
                /*World world = pointer.world();
                BlockPos targetPos = pointer.pos().offset(pointer.state().get(DispenserBlock.FACING));
                
                *//*?}*/

                // If we're on the server, try to grow or harvest the block at the target position. If successful, decrement the stack and return it.
                if (!world.isClient() && world instanceof ServerWorld serverWorld && ModCommonLogic.growOrHarvest(serverWorld, targetPos)) {
                    this.setSuccess(true);
                    stack.decrement(1);
                    return stack;
                }

                // Vanilla fallback: fertilizing crops, growing grass/saplings from dispensed-on-ground bone meal, etc. - see the javadoc above.
                if (!BoneMealItem.useOnFertilizable(stack, world, targetPos)
                        && !BoneMealItem.useOnGround(stack, world, targetPos, (Direction) null)) {
                    this.setSuccess(false);
                } else {
                    this.setSuccess(true);
                    if (!world.isClient()) {
                        world.syncWorldEvent(1505, targetPos, 0);
                    }
                }

                return stack;
            }
        });
        /*?} else {*/
        
        /*// 26.2: FallibleItemDispenserBehavior is now OptionalDispenseItemBehavior, and useOnFertilizable/useOnGround became 
        // growCrop/growWaterPlant. growWaterPlant dereferences its Direction, so pass the dispenser's facing instead of null.
        // 26.4: see GrowOrHarvestFlowerBehavior below - registered as a behavior type instead (Fabric here, NeoForge in onRegister).
        /^? if <26.4 {^/
        DispenserBlock.registerBehavior(Items.BONE_MEAL, new OptionalDispenseItemBehavior() {
            @Override
            protected ItemStack execute(BlockSource pointer, ItemStack stack) {
                Direction facing = pointer.state().getValue(DispenserBlock.FACING);
                Level world = pointer.level();
                BlockPos targetPos = pointer.pos().relative(facing);

                if (!world.isClientSide() && world instanceof ServerLevel serverWorld && ModCommonLogic.growOrHarvest(serverWorld, targetPos)) {
                    this.setSuccess(true);
                    stack.shrink(1);
                    return stack;
                }

                if (!BoneMealItem.growCrop(stack, world, targetPos)
                        && !BoneMealItem.growWaterPlant(stack, world, targetPos, facing)) {
                    this.setSuccess(false);
                } else {
                    this.setSuccess(true);
                    if (!world.isClientSide()) {
                        world.levelEvent(1505, targetPos, 0);
                    }
                }

                return stack;
            }
        });
        /^?} else {^/
        /^/^? if fabric {^/
        Registry.register(BuiltInRegistries.DISPENSE_BEHAVIOR_TYPE, GROW_OR_HARVEST_FLOWER_ID, GrowOrHarvestFlowerBehavior.MAP_CODEC);
        /^?}^/
        ^//^?}^/
        
        *//*?}*/

        EmeraldIsleFlora.LOGGER.info("Finished registering Dispenser Behavior for " + EmeraldIsleFlora.MOD_ID);
    }

    /*? if >=26.4 {*/
    /*public static final Identifier GROW_OR_HARVEST_FLOWER_ID = Identifier.fromNamespaceAndPath(EmeraldIsleFlora.MOD_ID, "grow_or_harvest_flower");

    /^*
     * 26.4: dispensing is data-driven - each item names a list of behaviors (dispense_behavior registry),
     * tried in order until one succeeds. versions/data/26.4-plus overrides minecraft:bone_meal's list to
     * [this, minecraft:grow_plant], so a plain failure here falls through to vanilla's own bone-meal
     * behavior for every block that isn't ours - the same fallback the pre-26.4 code reimplemented by hand.
     ^/
    public static final class GrowOrHarvestFlowerBehavior implements DispenseBehavior {
        public static final GrowOrHarvestFlowerBehavior INSTANCE = new GrowOrHarvestFlowerBehavior();
        public static final MapCodec<GrowOrHarvestFlowerBehavior> MAP_CODEC = MapCodec.unit(INSTANCE);

        private GrowOrHarvestFlowerBehavior() {
        }

        @Override
        public DispenseResult execute(BlockSource source, ItemStack stack) {
            Direction facing = source.state().getValue(DispenserBlock.FACING);
            BlockPos targetPos = source.pos().relative(facing);
            if (ModCommonLogic.growOrHarvest(source.level(), targetPos)) {
                stack.shrink(1);
                return DispenseResult.success(stack);
            }
            return DispenseResult.failure();
        }

        @Override
        public MapCodec<GrowOrHarvestFlowerBehavior> codec() {
            return MAP_CODEC;
        }
    }
    *//*?}*/

    // NeoForge freezes built-in registries before mod construction, so the behavior type goes through RegisterEvent.
    /*? if neoforge && >=26.4 {*/
    /*public static void onRegister(RegisterEvent event) {
        event.register(Registries.DISPENSE_BEHAVIOR_TYPE, helper -> helper.register(GROW_OR_HARVEST_FLOWER_ID, GrowOrHarvestFlowerBehavior.MAP_CODEC));
    }
    *//*?}*/
}

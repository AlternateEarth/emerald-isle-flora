package net.alternateearth.emeraldisleflora.registry;

import net.alternateearth.emeraldisleflora.EmeraldIsleFlora;
/*? if <26.2 {*/
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.placementmodifier.PlacementModifierType;
/*?}*/
/*? if >=26.2 {*/
/*import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
*/
/*?}*/
/*? if >=26.2 && <26.3 {*/
/*import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
*/
/*?}*/
/*? if >=26.3 {*/
/*import com.mojang.serialization.MapCodec;
*/
/*?}*/
/*? if forge {*/
/*import net.minecraftforge.registries.RegisterEvent;
*/
/*?}*/
/*? if neoforge {*/
/*import net.neoforged.neoforge.registries.RegisterEvent;
*/
/*?}*/

/**
 * This mod's worldgen placement modifier types. See {@link ConfigEnabledPlacementModifier}.
 */
public final class ModPlacementModifiers {

    private ModPlacementModifiers() {
    }

    private static final String CONFIG_ENABLED_ID = "config_enabled";

    // 26.3 removed PlacementModifierType: the registry holds each modifier's MapCodec directly.
    /*? if <26.3 {*/
    public static final PlacementModifierType<ConfigEnabledPlacementModifier> CONFIG_ENABLED =
            () -> ConfigEnabledPlacementModifier.CODEC;
    /*?} else {*/
    /*public static final MapCodec<ConfigEnabledPlacementModifier> CONFIG_ENABLED = ConfigEnabledPlacementModifier.CODEC;*/
    /*?}*/

    /** Fabric-only: registers directly. Forge/NeoForge instead use {@link #onRegister}. */
    public static void register() {
        /*? if fabric {*/
        EmeraldIsleFlora.LOGGER.info("Registering Placement Modifiers for " + EmeraldIsleFlora.MOD_ID);

        /*? if <26.2 {*/
        Registry.register(Registries.PLACEMENT_MODIFIER_TYPE, Identifier.of(EmeraldIsleFlora.MOD_ID, CONFIG_ENABLED_ID), CONFIG_ENABLED);
        /*?} else {*/
        /*Registry.register(BuiltInRegistries.PLACEMENT_MODIFIER_TYPE, Identifier.fromNamespaceAndPath(EmeraldIsleFlora.MOD_ID, CONFIG_ENABLED_ID), CONFIG_ENABLED);*/
        /*?}*/
        /*?}*/
    }

    /*? if forgeLike && <26.2 {*/
    /*public static void onRegister(RegisterEvent event) {
        event.register(RegistryKeys.PLACEMENT_MODIFIER_TYPE, helper ->
            helper.register(Identifier.of(EmeraldIsleFlora.MOD_ID, CONFIG_ENABLED_ID), CONFIG_ENABLED));
    }*/
    /*?}*/
    /*? if neoforge && >=26.2 {*/
    /*public static void onRegister(RegisterEvent event) {
        event.register(Registries.PLACEMENT_MODIFIER_TYPE, helper ->
            helper.register(Identifier.fromNamespaceAndPath(EmeraldIsleFlora.MOD_ID, CONFIG_ENABLED_ID), CONFIG_ENABLED));
    }*/
    /*?}*/
}

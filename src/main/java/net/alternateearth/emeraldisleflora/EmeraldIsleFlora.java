package net.alternateearth.emeraldisleflora;

import net.alternateearth.emeraldisleflora.config.ModConfig;
import net.alternateearth.emeraldisleflora.registry.ModBlockEntities;
import net.alternateearth.emeraldisleflora.registry.ModBlocks;
import net.alternateearth.emeraldisleflora.registry.ModEntities;
import net.alternateearth.emeraldisleflora.registry.ModItemGroups;
import net.alternateearth.emeraldisleflora.registry.ModItems;
import net.alternateearth.emeraldisleflora.registry.ModPlacementModifiers;
import net.alternateearth.emeraldisleflora.registry.ModWorldGen;
import net.alternateearth.emeraldisleflora.util.ModBoneMealInteraction;
import net.alternateearth.emeraldisleflora.util.ModBrewing;
import net.alternateearth.emeraldisleflora.util.ModDispenserBehavior;
/*? if fabric {*/
import net.fabricmc.api.ModInitializer;
/*?}*/
/*? if forge {*/
/*import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
*/
/*?}*/
/*? if neoforge {*/
/*import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
*/
/*?}*/
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Main (common) entrypoint, running on both client and dedicated server. Registration timing
 * differs by loader (Fabric registers directly, Forge/NeoForge defer to RegisterEvent), so the loader bodies aren't shared.
 */
/*? if forgeLike {*/
/*@Mod(EmeraldIsleFlora.MOD_ID)*/
/*?}*/
/*? if fabric {*/
public class EmeraldIsleFlora implements ModInitializer {
/*?}*/
/*? if forgeLike {*/
/*public class EmeraldIsleFlora {*/
/*?}*/

	/** Must match the "id" field in fabric.mod.json / mods.toml. */
	public static final String MOD_ID = "emeraldisleflora";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static ModConfig config;

	/*? if forge {*/
	/*public EmeraldIsleFlora() {
		LOGGER.info("Initializing Emerald Isle Flora...");
		config = ModConfig.load();

		var modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
		modEventBus.addListener(ModBlocks::onRegister);
		modEventBus.addListener(ModBlockEntities::onRegister);
		modEventBus.addListener(ModEntities::onRegister);
		modEventBus.addListener(ModItems::onRegister);
		modEventBus.addListener(ModPlacementModifiers::onRegister);
		modEventBus.addListener(EmeraldIsleFloraClient::onRegisterRenderers);
		modEventBus.addListener(EmeraldIsleFloraClient::onRegisterLayers);
		modEventBus.addListener(ModItemGroups::onRegisterCreativeTab);
		modEventBus.addListener(ModItemGroups::onBuildCreativeTabContents);
		MinecraftForge.EVENT_BUS.addListener(ModBoneMealInteraction::onRightClickBlock);

		ModBoneMealInteraction.register();
		ModBrewing.register();
		ModDispenserBehavior.register();
		ModWorldGen.register();

		LOGGER.info("Emerald Isle Flora has loaded!");
	}*/
	/*?}*/

	/*? if neoforge {*/
	/*public EmeraldIsleFlora(IEventBus modEventBus) {
		LOGGER.info("Initializing Emerald Isle Flora...");
		config = ModConfig.load();

		modEventBus.addListener(ModBlocks::onRegister);
		modEventBus.addListener(ModBlockEntities::onRegister);
		modEventBus.addListener(ModEntities::onRegister);
		modEventBus.addListener(ModItems::onRegister);
		modEventBus.addListener(ModPlacementModifiers::onRegister);
		modEventBus.addListener(EmeraldIsleFloraClient::onRegisterRenderers);
		modEventBus.addListener(EmeraldIsleFloraClient::onRegisterLayers);
		modEventBus.addListener(ModItemGroups::onRegisterCreativeTab);
		modEventBus.addListener(ModItemGroups::onBuildCreativeTabContents);
		NeoForge.EVENT_BUS.addListener(ModBoneMealInteraction::onRightClickBlock);
		/^? if >=26.4 {^/
		/^modEventBus.addListener(ModDispenserBehavior::onRegister);
		^//^?}^/
		// 26.3: RegisterBrewingRecipesEvent is gone - brewing mixes are data-driven recipes.
		/^? if <26.3 {^/
		NeoForge.EVENT_BUS.addListener(ModBrewing::onRegisterBrewingRecipes);
		/^?}^/

		ModBoneMealInteraction.register();
		ModDispenserBehavior.register();
		ModWorldGen.register();

		LOGGER.info("Emerald Isle Flora has loaded!");
	}*/
	/*?}*/

	/*? if fabric {*/
	@Override
	public void onInitialize() {
		LOGGER.info("Initializing Emerald Isle Flora...");
		config = ModConfig.load();

		ModItemGroups.register();
		ModBlocks.register();
		ModBlockEntities.register();
		ModEntities.register();
		ModItems.register();
		ModPlacementModifiers.register();
		ModBrewing.register();
		ModBoneMealInteraction.register();
		ModDispenserBehavior.register();
		ModWorldGen.register();

		LOGGER.info("Emerald Isle Flora has loaded!");
	}
	/*?}*/

	/**
	 * The loaded config instance. Available after mod init has run.
	 */
	public static ModConfig getConfig() {
		return config;
	}
}

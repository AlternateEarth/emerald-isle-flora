package net.alternateearth.emeraldisleflora.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.alternateearth.emeraldisleflora.EmeraldIsleFlora;
/*? if fabric {*/
import net.fabricmc.loader.api.FabricLoader;
/*?}*/
/*? if forge {*/
/*import net.minecraftforge.fml.loading.FMLPaths;*/
/*?}*/
/*? if neoforge {*/
/*import net.neoforged.fml.loading.FMLPaths;*/
/*?}*/

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * A small, hand-rolled JSON config, saved to config/emerald-isle-flora.json.
 */
public class ModConfig {

	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	/*? if fabric {*/
	private static final Path CONFIG_PATH =
			FabricLoader.getInstance().getConfigDir().resolve(EmeraldIsleFlora.MOD_ID + ".json");
	/*?}*/
	/*? if forgeLike {*/
	/*private static final Path CONFIG_PATH =
			FMLPaths.CONFIGDIR.get().resolve(EmeraldIsleFlora.MOD_ID + ".json");*/
	/*?}*/

	/**
	 * When true (default), bone meal on an already-grown flower drops an extra item without reverting the block.
	 */
	public boolean enableGrownFlowerHarvesting = true;

	/**
	 * When true (default), bone meal on a flower grows it into its grown variant; when false, nothing happens.
	 */
	public boolean enableGrownFlowering = true;

	/**
	 * When true (default), yew trees generate naturally in forests and flower forests. Only affects chunks
	 * generated after the change; yew saplings grow either way.
	 */
	public boolean enableYewTreeGeneration = true;

	/**
	 * Looks up a worldgen toggle by its field name, for {@code ConfigEnabledPlacementModifier}'s "option" value.
	 * An unknown name generates (true), so a typo in data can't silently remove content.
	 */
	public boolean isWorldGenEnabled(String option) {
		switch (option) {
			case "enableYewTreeGeneration":
				return enableYewTreeGeneration;
			default:
				EmeraldIsleFlora.LOGGER.warn("Unknown worldgen config option '{}', generating anyway", option);
				return true;
		}
	}

	public static ModConfig load() {
		EmeraldIsleFlora.LOGGER.info("Loading config from {}", CONFIG_PATH);
		if (Files.exists(CONFIG_PATH)) {
			try (Reader reader = Files.newBufferedReader(CONFIG_PATH, StandardCharsets.UTF_8)) {
				ModConfig loaded = GSON.fromJson(reader, ModConfig.class);
				if (loaded != null) {
					EmeraldIsleFlora.LOGGER.info("Loaded config from {}", CONFIG_PATH);
					// Writes back any options added since the file was saved, so they show up in it.
					loaded.save();
					return loaded;
				}
			} catch (IOException e) {
				EmeraldIsleFlora.LOGGER.warn(
						"Failed to read {}, falling back to default config", CONFIG_PATH.getFileName(), e);
			}
		}

		EmeraldIsleFlora.LOGGER.info("Config file {} does not exist, creating default config", CONFIG_PATH.getFileName());
		ModConfig defaults = new ModConfig();
		defaults.save();
		return defaults;
	}

	public void save() {
		try {
			Files.createDirectories(CONFIG_PATH.getParent());
			try (Writer writer = Files.newBufferedWriter(CONFIG_PATH, StandardCharsets.UTF_8)) {
				GSON.toJson(this, writer);
			}
		} catch (IOException e) {
			EmeraldIsleFlora.LOGGER.warn("Failed to save {}", CONFIG_PATH.getFileName(), e);
		}
	}
}

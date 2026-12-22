package net.alternateearth.emeraldisleflora.config;

/*? if fabric {*/
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.alternateearth.emeraldisleflora.EmeraldIsleFlora;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
/*? if <26.2 {*/
import net.minecraft.text.Text;
/*?} else {*/
/*import net.minecraft.network.chat.Component;
*//*?}*/

/**
 * Wires this mod's config into Mod Menu's "config" button, so nothing here runs if Mod Menu isn't installed.
 */
@Environment(EnvType.CLIENT)
public class ModMenuIntegration implements ModMenuApi {

	private static final String TRANSLATION_PREFIX = "config." + EmeraldIsleFlora.MOD_ID + ".";

	/*? if <26.2 {*/
	private static Text tr(String key) {
		return Text.translatable(TRANSLATION_PREFIX + key);
	}
	/*?} else {*/
	/*private static Component tr(String key) {
		return Component.translatable(TRANSLATION_PREFIX + key);
	}
	*//*?}*/

	@Override
	public ConfigScreenFactory<?> getModConfigScreenFactory() {
		return parentScreen -> {
			ModConfig config = EmeraldIsleFlora.getConfig();

			ConfigBuilder builder = ConfigBuilder.create()
					.setParentScreen(parentScreen)
					.setTitle(tr("title"))
					.setSavingRunnable(config::save);

			ConfigCategory general =
					builder.getOrCreateCategory(tr("category.general"));
			ConfigEntryBuilder entryBuilder = builder.entryBuilder();

			general.addEntry(entryBuilder
					.startBooleanToggle(
							tr("enableGrownFlowering"),
							config.enableGrownFlowering)
					.setDefaultValue(true)
					.setTooltip(tr("enableGrownFlowering.tooltip"))
					.setSaveConsumer(value -> config.enableGrownFlowering = value)
					.build());

			general.addEntry(entryBuilder
					.startBooleanToggle(
							tr("enableGrownFlowerHarvesting"),
							config.enableGrownFlowerHarvesting)
					.setDefaultValue(true)
					.setTooltip(tr("enableGrownFlowerHarvesting.tooltip"))
					.setSaveConsumer(value -> config.enableGrownFlowerHarvesting = value)
					.build());

			ConfigCategory worldGeneration =
					builder.getOrCreateCategory(tr("category.worldGeneration"));

			worldGeneration.addEntry(entryBuilder
					.startBooleanToggle(
							tr("enableYewTreeGeneration"),
							config.enableYewTreeGeneration)
					.setDefaultValue(true)
					.setTooltip(tr("enableYewTreeGeneration.tooltip"))
					.setSaveConsumer(value -> config.enableYewTreeGeneration = value)
					.build());

			return builder.build();
		};
	}
}
/*?}*/

package net.alternateearth.emeraldisleflora.registry;

import net.alternateearth.emeraldisleflora.EmeraldIsleFlora;
import com.mojang.serialization.Codec;
/*? if >=1.21 {*/
/*import com.mojang.serialization.MapCodec;
*/
/*?}*/
/*? if <26.2 {*/
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.feature.FeaturePlacementContext;
import net.minecraft.world.gen.placementmodifier.AbstractConditionalPlacementModifier;
import net.minecraft.world.gen.placementmodifier.PlacementModifierType;
/*?}*/
/*? if >=26.2 && <26.3 {*/
/*import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
*/
/*?}*/
/*? if >=26.3 {*/
/*import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;
*/
/*?}*/

/**
 * Placement filter that lets a placed feature through only while a boolean {@code ModConfig} option is on.
 *
 * The config is read at generation time: a change applies to chunks generated afterwards, with no restart, and
 * leaves existing chunks alone. 
 *
 * JSON form: {@code {"type": "emeraldisleflora:config_enabled", "option": "enableYewTreeGeneration"}}, where
 * option names a field accepted by {@code ModConfig#isWorldGenEnabled}.
 */
/*? if <26.2 {*/
public class ConfigEnabledPlacementModifier extends AbstractConditionalPlacementModifier {
/*?}*/
/*? if >=26.2 && <26.3 {*/
/*public class ConfigEnabledPlacementModifier extends PlacementFilter {*/
/*?}*/
/*? if >=26.3 {*/
/*public class ConfigEnabledPlacementModifier implements PlacementFilter {*/
/*?}*/

    // 1.21 moved placement modifier codecs from Codec to MapCodec.
    /*? if <1.21 {*/
    public static final Codec<ConfigEnabledPlacementModifier> CODEC = Codec.STRING
            .fieldOf("option")
            .xmap(ConfigEnabledPlacementModifier::new, modifier -> modifier.option)
            .codec();
    /*?} else {*/
    /*public static final MapCodec<ConfigEnabledPlacementModifier> CODEC = Codec.STRING
            .fieldOf("option")
            .xmap(ConfigEnabledPlacementModifier::new, modifier -> modifier.option);*/
    /*?}*/

    private final String option;

    public ConfigEnabledPlacementModifier(String option) {
        this.option = option;
    }

    /*? if <26.2 {*/
    @Override
    protected boolean shouldPlace(FeaturePlacementContext context, Random random, BlockPos pos) {
        return EmeraldIsleFlora.getConfig().isWorldGenEnabled(option);
    }

    @Override
    public PlacementModifierType<?> getType() {
        return ModPlacementModifiers.CONFIG_ENABLED;
    }
    /*?}*/

    /*? if >=26.2 && <26.3 {*/
    /*@Override
    protected boolean shouldPlace(PlacementContext context, RandomSource random, BlockPos pos) {
        return EmeraldIsleFlora.getConfig().isWorldGenEnabled(option);
    }

    @Override
    public PlacementModifierType<?> type() {
        return ModPlacementModifiers.CONFIG_ENABLED;
    }*/
    /*?}*/

    /*? if >=26.3 {*/
    /*// 26.3: PlacementModifierType is gone; the registry holds the MapCodec itself, returned from codec().
    @Override
    public boolean shouldPlace(PlacementContext context, RandomSource random, BlockPos pos) {
        return EmeraldIsleFlora.getConfig().isWorldGenEnabled(option);
    }

    @Override
    public MapCodec<ConfigEnabledPlacementModifier> codec() {
        return CODEC;
    }*/
    /*?}*/
}

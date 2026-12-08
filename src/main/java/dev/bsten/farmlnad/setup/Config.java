package dev.bsten.farmlnad.setup;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue GROW_ON_REDSTONE_PULSE = BUILDER
            .comment("Whether to trigger additional growth on redstone pulses")
            .translation("farmlnad.configuration.growOnRedstonePulse")
            .define("growOnRedstonePulse", true);

    public static final ModConfigSpec SPEC = BUILDER.build();
}

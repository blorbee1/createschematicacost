package com.blorbee.schematicacost.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class CommonConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.IntValue BELT_WHEEL_MAX_DISTANCE = BUILDER
            .comment("Maximum allowed link distance for Belt Wheel (hard capped at 64 blocks)")
            .defineInRange("beltWheelMaxDistance", 16, 1, 64);

    private static final ModConfigSpec SPEC = BUILDER.build();

    public static ModConfigSpec getSpec() {
        return SPEC;
    }
}

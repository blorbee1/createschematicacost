package com.blorbee.schematicacost.config;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.minecraft.core.registries.BuiltInRegistries;

public class CommonConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.ConfigValue<String> CANNON_FUEL = BUILDER
            .comment("Item consumed by the schematic cannon as fuel, as a namespace:item ID.",
                    "Default: minecraft:gunpowder. Use the same value on the server and clients.")
            .define("cannonFuel", "minecraft:gunpowder", value -> value instanceof String id
                    && ResourceLocation.tryParse(id) != null && !id.equals("minecraft:air"));

    private static final ModConfigSpec SPEC = BUILDER.build();

    public static boolean isCannonFuel(ItemStack stack) {
        return !stack.isEmpty() && BuiltInRegistries.ITEM.getKey(stack.getItem()).equals(ResourceLocation.tryParse(CANNON_FUEL.get()));
    }

    public static ModConfigSpec getSpec() {
        return SPEC;
    }
}

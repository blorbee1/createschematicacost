package com.blorbee.schematicacost.config;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.ModConfigSpec;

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

    public static ItemStack getCannonFuelStack() {
        ResourceLocation id = ResourceLocation.tryParse(CANNON_FUEL.get());
        return id == null ? ItemStack.EMPTY : BuiltInRegistries.ITEM.getOptional(id).map(ItemStack::new).orElse(ItemStack.EMPTY);
    }

    public static Component getCannonFuelName() {
        ItemStack stack = getCannonFuelStack();
        return stack.isEmpty() ? Component.literal(CANNON_FUEL.get()) : stack.getHoverName();
    }

    public static ModConfigSpec getSpec() {
        return SPEC;
    }
}

package com.blorbee.schematicacost;

import com.blorbee.schematicacost.config.CommonConfig;
import com.mojang.logging.LogUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(CreateSchematicaCost.MOD_ID)
public class CreateSchematicaCost {
    public static final String MOD_ID = "schematicacost";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CreateSchematicaCost(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.COMMON, CommonConfig.getSpec());

        LOGGER.info("Create: Schematica Cost Gantry started");
    }

    public static Component lang(String path, Object... args) {
        return Component.translatable(MOD_ID + "." + path, args);
    }

    public static ResourceLocation path(final String path) {
        return ResourceLocation.tryBuild(MOD_ID, path);
    }
}

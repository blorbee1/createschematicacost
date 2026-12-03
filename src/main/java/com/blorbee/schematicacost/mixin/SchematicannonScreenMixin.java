package com.blorbee.schematicacost.mixin;

import com.blorbee.schematicacost.config.CommonConfig;
import com.simibubi.create.content.schematics.cannon.SchematicannonScreen;
import com.simibubi.create.foundation.utility.CreateLang;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@OnlyIn(Dist.CLIENT)
@Mixin(SchematicannonScreen.class)
public abstract class SchematicannonScreenMixin {
    @Redirect(
        method = {"renderBg", "renderForeground", "getFuelLevelTooltip"},
        at = @At(
            value = "INVOKE",
            target = "Lcom/simibubi/create/foundation/utility/CreateLang;translateDirect(Ljava/lang/String;[Ljava/lang/Object;)Lnet/minecraft/network/chat/MutableComponent;"
        )
    )
    private MutableComponent schematicacost$translateFuel(String key, Object[] args) {
        Component fuel = CommonConfig.getCannonFuelName();
        return switch (key) {
            case "schematicannon.status.noGunpowder" -> Component.translatable("schematicacost.cannon.out_of_fuel", fuel);
            case "gui.schematicannon.slot.gunpowder" -> Component.translatable("schematicacost.cannon.fuel_slot", fuel);
            case "gui.schematicannon.gunpowderLevel" -> Component.translatable("schematicacost.cannon.fuel_level", fuel, args[0]);
            default -> CreateLang.translateDirect(key, args);
        };
    }
}



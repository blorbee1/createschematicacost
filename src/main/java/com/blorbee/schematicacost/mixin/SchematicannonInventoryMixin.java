package com.blorbee.schematicacost.mixin;

import com.blorbee.schematicacost.config.CommonConfig;
import com.simibubi.create.content.schematics.cannon.SchematicannonInventory;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SchematicannonInventory.class)
public abstract class SchematicannonInventoryMixin {
    @Inject(method = "isItemValid", at = @At("HEAD"), cancellable = true)
    private void schematicacost$acceptConfiguredFuel(int slot, ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (slot == 4) {
            cir.setReturnValue(CommonConfig.isCannonFuel(stack));
        }
    }
}

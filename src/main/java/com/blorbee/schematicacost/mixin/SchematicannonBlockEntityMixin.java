package com.blorbee.schematicacost.mixin;

import com.blorbee.schematicacost.config.CommonConfig;
import com.simibubi.create.content.schematics.cannon.SchematicannonBlockEntity;
import com.simibubi.create.content.schematics.cannon.SchematicannonInventory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SchematicannonBlockEntity.class)
public abstract class SchematicannonBlockEntityMixin {
    @Shadow public SchematicannonInventory inventory;

    @Inject(method = "refillFuelIfPossible", at = @At("HEAD"), cancellable = true)
    private void schematicacost$rejectOldFuel(CallbackInfo ci) {
        if (!inventory.getStackInSlot(4).isEmpty() && !CommonConfig.isCannonFuel(inventory.getStackInSlot(4))) {
            ci.cancel();
        }
    }
}

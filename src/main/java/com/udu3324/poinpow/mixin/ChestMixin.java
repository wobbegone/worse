package com.udu3324.poinpow.mixin;

import com.udu3324.poinpow.utils.BlockChestAds;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerScreen.class)
public class ChestMixin {

    @Inject(method = "extractSlot", at = @At("HEAD"), cancellable = true)
    private void onItemRender(
            GuiGraphicsExtractor graphics,
            Slot slot,
            int x,
            int y,
            CallbackInfo ci
    ) {
        BlockChestAds.check(slot);
    }
}

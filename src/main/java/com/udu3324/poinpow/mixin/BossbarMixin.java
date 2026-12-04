package com.udu3324.poinpow.mixin;

import com.udu3324.poinpow.utils.BlockLobbyMapAds;
import com.udu3324.poinpow.utils.BlockRaids;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.BossHealthOverlay;
import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Map;
import java.util.UUID;

//https://github.com/haze/starfruit/blob/de8250677ed640423a18ed30ddf5b081afa06e4d/src/main/java/software/tachyon/starfruit/mixin/gui/BossBarHudMixin.java#L19
@Mixin(BossHealthOverlay.class)
public class BossbarMixin {

    @Final
    @Shadow
    private Map<UUID, LerpingBossEvent> events;

    @Inject(method = "extractRenderState", at = @At("HEAD"), cancellable = true)
    private void onBossbarRender(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        if (events.isEmpty()) return;

        events.values().forEach(bossEvent -> {
            String displayText = bossEvent.getName().getString();

            if (BlockLobbyMapAds.checkBossbar(displayText)) {
                bossEvent.setName(Component.literal(""));
            } else if (BlockRaids.checkBossbar(displayText)) {
                bossEvent.setName(Component.literal(""));
            }
        });
    }
}

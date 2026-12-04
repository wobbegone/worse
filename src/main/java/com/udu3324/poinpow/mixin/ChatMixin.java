package com.udu3324.poinpow.mixin;

import com.udu3324.poinpow.api.Minehut;
import com.udu3324.poinpow.commands.Commands;
import com.udu3324.poinpow.utils.*;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.multiplayer.chat.GuiMessageSource;
import net.minecraft.client.multiplayer.chat.GuiMessageTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MessageSignature;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatComponent.class)
public class ChatMixin {

    @Inject(
            method = "addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/multiplayer/chat/GuiMessageSource;Lnet/minecraft/client/multiplayer/chat/GuiMessageTag;)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void onMessage(
            Component message,
            MessageSignature signature,
            GuiMessageSource source,
            GuiMessageTag tag,
            CallbackInfo ci
    ) {
        String chat = message.getString();

        // Don't allow blockers to run while help command is running
        if (Commands.running) return;

        // If lobby chat is toggled, don't run checks
        if (MuteLobbyChat.toggled) {
            // If they're in lobby & the message isn't allowed, cancel.
            Boolean inLobby = Minehut.inLobby();

            if (inLobby != null && inLobby && !MuteLobbyChat.isAllowed(chat)) {
                ci.cancel();
                return;
            }
        }

        if (BlockLobbyWelcome.check(chat, ci)) return;

        if (BlockLobbyAds.check(chat, ci)) return;

        if (BlockFreeCredits.check(chat, ci)) return;

        if (BlockMinehutAds.checkChat(chat, ci)) return;

        if (BlockRaids.check(chat, ci)) return;

        if (BlockBoopAnnounce.check(chat, ci)) return;

        ChatPhraseFilter.check(chat, ci);
    }
}
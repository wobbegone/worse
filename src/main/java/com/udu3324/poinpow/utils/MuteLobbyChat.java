package com.udu3324.poinpow.utils;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.udu3324.poinpow.Config;
import com.udu3324.poinpow.api.Minehut;
import com.udu3324.poinpow.commands.Commands;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;

public class MuteLobbyChat {
    public static String name = "muteLobbyChat";
    public static String description = "This mutes the lobby chat if you don't want to see it.";

    public static boolean toggled = false;
    public static boolean canSendCheck = false;

    public static void registerCommand(CommandDispatcher<FabricClientCommandSource> dispatcher) {
        dispatcher.register(ClientCommandManager.literal(name).executes(ctx -> toggle(ctx.getSource())));
    }

    private static int toggle(FabricClientCommandSource source) {
        Commands.running = true;

        //don't allow check as they already know
        canSendCheck = false;

        if (toggled) {
            source.sendFeedback(Component.literal("Lobby chat has been unmuted.").withStyle(style -> style
                    .withColor(ChatFormatting.RED)));

            toggled = false;
        } else {
            source.sendFeedback(Component.literal("Lobby chat has been muted.").withStyle(style -> style
                    .withColor(ChatFormatting.GREEN)));

            toggled = true;
        }

        Config.setValueFromConfig(name, String.valueOf(toggled));

        Commands.running = false;
        return Command.SINGLE_SUCCESS;
    }

    public static boolean isAllowed(String chat) {
        if (Minecraft.getInstance().player == null || Minecraft.getInstance().player.getName().tryCollapseToString() == null)
            return false;

        //it is a /msg from someone
        if (chat.startsWith("To") || chat.startsWith("From")) { //it is a /msg from someone
            return true;
        } else { //messages with the player's ign
            if (!chat.contains(":")) { //misc message should be allowed
                return true;
            } else {
                return chat.toLowerCase().contains(Minecraft.getInstance().player.getName().tryCollapseToString().toLowerCase());
            }
        }
    }

    //this is run when joining back into the lobby while it is muted.
    public static void check() {
        if (!canSendCheck) return;

        if (!toggled) return;

        Boolean inLobby = Minehut.inLobby();
        if (inLobby != null && inLobby) {
            Minecraft.getInstance().gui.hud.getChat().addClientSystemMessage(Component.literal("Lobby is currently muted by you. (click)").withStyle(style -> style
                    .withClickEvent(new ClickEvent.RunCommand("/" + MuteLobbyChat.name))
                    .withColor(ChatFormatting.DARK_GRAY)));
        }

        canSendCheck = false;
    }
}

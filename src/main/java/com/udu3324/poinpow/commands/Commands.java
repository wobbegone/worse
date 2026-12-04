package com.udu3324.poinpow.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.udu3324.poinpow.Config;
import com.udu3324.poinpow.utils.*;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;

import java.net.URI;
import java.util.concurrent.atomic.AtomicBoolean;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.argument;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.literal;

public class Commands {
    // this bool stops the utils from running when showing examples
    public static Boolean running = false;

    //register poinpow commands in the mc brigadier
    public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher) {
        ServerLookup.registerCommand(dispatcher);
        MuteLobbyChat.registerCommand(dispatcher);

        dispatcher.register(literal("poinpow")
                .executes(ctx -> help(ctx.getSource()))

                .then(literal(AutoSkipBarrier.name)
                        .executes(ctx -> description(ctx.getSource(), AutoSkipBarrier.name, AutoSkipBarrier.description, AutoSkipBarrier.toggled))
                        .then(literal("true").executes(ctx -> toggle(ctx.getSource(), AutoSkipBarrier.name, AutoSkipBarrier.toggled, true)))
                        .then(literal("false").executes(ctx -> toggle(ctx.getSource(), AutoSkipBarrier.name, AutoSkipBarrier.toggled, false))))

                .then(literal(ChatPhraseFilter.name)
                        .executes(ctx -> description(ctx.getSource(), ChatPhraseFilter.name, ChatPhraseFilter.description, ChatPhraseFilter.toggled))
                        .then(literal("add").then(argument("regex", StringArgumentType.string()).executes(ChatPhraseFilter::add)))
                        .then(literal("remove").then(argument("regex", StringArgumentType.string()).executes(ChatPhraseFilter::remove)))
                        .then(literal("list").executes(ctx -> ChatPhraseFilter.list(ctx.getSource())))
                        .then(literal("true").executes(ctx -> toggle(ctx.getSource(), ChatPhraseFilter.name, ChatPhraseFilter.toggled, true)))
                        .then(literal("false").executes(ctx -> toggle(ctx.getSource(), ChatPhraseFilter.name, ChatPhraseFilter.toggled, false))))

                .then(literal(BlockLobbyWelcome.name)
                        .executes(ctx -> description(ctx.getSource(), BlockLobbyWelcome.name, BlockLobbyWelcome.description, BlockLobbyWelcome.toggled))
                        .then(literal("true").executes(ctx -> toggle(ctx.getSource(), BlockLobbyWelcome.name, BlockLobbyWelcome.toggled, true)))
                        .then(literal("false").executes(ctx -> toggle(ctx.getSource(), BlockLobbyWelcome.name, BlockLobbyWelcome.toggled, false))))

                .then(literal(BlockLobbyAds.name)
                        .executes(ctx -> description(ctx.getSource(), BlockLobbyAds.name, BlockLobbyAds.description, BlockLobbyAds.toggled))
                        .then(literal("true").executes(ctx -> toggle(ctx.getSource(), BlockLobbyAds.name, BlockLobbyAds.toggled, true)))
                        .then(literal("false").executes(ctx -> toggle(ctx.getSource(), BlockLobbyAds.name, BlockLobbyAds.toggled, false))))

                .then(literal(BlockBoopAnnounce.name)
                        .executes(ctx -> description(ctx.getSource(), BlockBoopAnnounce.name, BlockBoopAnnounce.description, BlockBoopAnnounce.toggled))
                        .then(literal("true").executes(ctx -> toggle(ctx.getSource(), BlockBoopAnnounce.name, BlockBoopAnnounce.toggled, true)))
                        .then(literal("false").executes(ctx -> toggle(ctx.getSource(), BlockBoopAnnounce.name, BlockBoopAnnounce.toggled, false))))

                .then(literal(BlockMinehutAds.name)
                        .executes(ctx -> description(ctx.getSource(), BlockMinehutAds.name, BlockMinehutAds.description, BlockMinehutAds.toggled))
                        .then(literal("true").executes(ctx -> toggle(ctx.getSource(), BlockMinehutAds.name, BlockMinehutAds.toggled, true)))
                        .then(literal("false").executes(ctx -> toggle(ctx.getSource(), BlockMinehutAds.name, BlockMinehutAds.toggled, false))))

                .then(literal(BlockFreeCredits.name)
                        .executes(ctx -> description(ctx.getSource(), BlockFreeCredits.name, BlockFreeCredits.description, BlockFreeCredits.toggled))
                        .then(literal("true").executes(ctx -> toggle(ctx.getSource(), BlockFreeCredits.name, BlockFreeCredits.toggled, true)))
                        .then(literal("false").executes(ctx -> toggle(ctx.getSource(), BlockFreeCredits.name, BlockFreeCredits.toggled, false))))

                .then(literal(BlockLobbyMapAds.name)
                        .executes(ctx -> description(ctx.getSource(), BlockLobbyMapAds.name, BlockLobbyMapAds.description, BlockLobbyMapAds.toggled))
                        .then(literal("true").executes(ctx -> toggle(ctx.getSource(), BlockLobbyMapAds.name, BlockLobbyMapAds.toggled, true)))
                        .then(literal("false").executes(ctx -> toggle(ctx.getSource(), BlockLobbyMapAds.name, BlockLobbyMapAds.toggled, false))))

                .then(literal(HubCommandBack.name)
                        .executes(ctx -> description(ctx.getSource(), HubCommandBack.name, HubCommandBack.description, HubCommandBack.toggled))
                        .then(literal("true").executes(ctx -> toggle(ctx.getSource(), HubCommandBack.name, HubCommandBack.toggled, true)))
                        .then(literal("false").executes(ctx -> toggle(ctx.getSource(), HubCommandBack.name, HubCommandBack.toggled, false))))

                .then(literal(BlockRaids.name)
                        .executes(ctx -> description(ctx.getSource(), BlockRaids.name, BlockRaids.description, BlockRaids.toggled))
                        .then(literal("true").executes(ctx -> toggle(ctx.getSource(), BlockRaids.name, BlockRaids.toggled, true)))
                        .then(literal("false").executes(ctx -> toggle(ctx.getSource(), BlockRaids.name, BlockRaids.toggled, false))))

                .then(literal(BlockChestAds.name)
                        .executes(ctx -> description(ctx.getSource(), BlockChestAds.name, BlockChestAds.description, BlockChestAds.toggled))
                        .then(literal("true").executes(ctx -> toggle(ctx.getSource(), BlockChestAds.name, BlockChestAds.toggled, true)))
                        .then(literal("false").executes(ctx -> toggle(ctx.getSource(), BlockChestAds.name, BlockChestAds.toggled, false))))

                .then(literal(ToggleSpecificAds.name)
                        .executes(ctx -> ToggleSpecificAds.description(ctx.getSource()))
                        .then(literal("default").executes(ctx -> ToggleSpecificAds.toggle(ctx.getSource(), "default")))
                        .then(literal("vip").executes(ctx -> ToggleSpecificAds.toggle(ctx.getSource(), "vip")))
                        .then(literal("vipPlus").executes(ctx -> ToggleSpecificAds.toggle(ctx.getSource(), "vipPlus")))
                        .then(literal("pro").executes(ctx -> ToggleSpecificAds.toggle(ctx.getSource(), "pro")))
                        .then(literal("legend").executes(ctx -> ToggleSpecificAds.toggle(ctx.getSource(), "legend")))
                        .then(literal("patron").executes(ctx -> ToggleSpecificAds.toggle(ctx.getSource(), "patron"))))
        );
    }

    //this generalizes the toggling function of common/repetitive commands/features
    private static int toggle(FabricClientCommandSource source, String name, AtomicBoolean original, Boolean toggled) {
        running = true;
        original.set(toggled);

        ChatFormatting color = ChatFormatting.RED;
        if (toggled) color = ChatFormatting.GREEN;
        ChatFormatting finalColor = color;

        source.sendFeedback(Component.literal(name + " has been set to " + toggled + ".").withStyle(style -> style.withColor(finalColor)));
        Config.setValueFromConfig(name, String.valueOf(toggled));
        running = false;
        return Command.SINGLE_SUCCESS;
    }

    //this generalizes creating the lore for the text in /poinpow command
    private static int description(FabricClientCommandSource source, String name, String description, AtomicBoolean toggled) {
        running = true;

        //show the command
        source.sendFeedback(Component.literal("\n/poinpow " + name + " " + toggled.get()).withStyle(style -> style
                .withHoverEvent(new HoverEvent.ShowText(Component.literal("Click to Toggle!")))
                .withClickEvent(new ClickEvent.RunCommand("/poinpow " + name + " " + !toggled.get()))
                .withColor(ChatFormatting.GOLD)
                .withUnderlined(true)));

        //show the command's description
        source.sendFeedback(Component.literal(description).withStyle(style -> style
                .withHoverEvent(new HoverEvent.ShowText(Component.literal("Click to Toggle!")))
                .withClickEvent(new ClickEvent.RunCommand("/poinpow " + name + " " + !toggled.get()))));

        running = false;
        return Command.SINGLE_SUCCESS;
    }

    //help command (/poinpow) for the mod
    private static int help(FabricClientCommandSource source) {
        running = true;

        //auto skip barrier
        source.sendFeedback(Component.literal("[" + AutoSkipBarrier.toggled + "] " + AutoSkipBarrier.name).withStyle(style -> style
                .withHoverEvent(new HoverEvent.ShowText(Component.literal(AutoSkipBarrier.description + "\n\nClick to Toggle")))
                .withClickEvent(new ClickEvent.SuggestCommand("/poinpow " + AutoSkipBarrier.name + " " + !AutoSkipBarrier.toggled.get()))
                .withColor(ChatFormatting.DARK_GRAY)
        ));

        //block lobby welcome
        source.sendFeedback(Component.literal("[" + BlockLobbyWelcome.toggled + "] " + BlockLobbyWelcome.name).withStyle(style -> style
                .withHoverEvent(new HoverEvent.ShowText(Component.literal(BlockLobbyWelcome.description + "\n\nClick to Toggle")))
                .withClickEvent(new ClickEvent.SuggestCommand("/poinpow " + BlockLobbyWelcome.name + " " + !BlockLobbyWelcome.toggled.get()))
                .withColor(ChatFormatting.DARK_GRAY)
        ));

        //block lobby ads
        source.sendFeedback(Component.literal("[" + BlockLobbyAds.toggled + "] " + BlockLobbyAds.name).withStyle(style -> style
                .withHoverEvent(new HoverEvent.ShowText(Component.literal(BlockLobbyAds.description + "\n\nClick to Toggle")))
                .withClickEvent(new ClickEvent.SuggestCommand("/poinpow " + BlockLobbyAds.name + " " + !BlockLobbyAds.toggled.get()))
                .withColor(ChatFormatting.DARK_GRAY)
        ));

        //block Boop Arena Anouncements
        source.sendFeedback(Component.literal("[" + BlockBoopAnnounce.toggled + "] " + BlockBoopAnnounce.name).withStyle(style -> style
                .withHoverEvent(new HoverEvent.ShowText(Component.literal(BlockBoopAnnounce.description + "\n\nClick to Toggle")))
                .withClickEvent(new ClickEvent.SuggestCommand("/poinpow " + BlockBoopAnnounce.name + " " + !BlockBoopAnnounce.toggled.get()))
                .withColor(ChatFormatting.DARK_GRAY)
        ));

        //block minehut ads
        source.sendFeedback(Component.literal("[" + BlockMinehutAds.toggled + "] " + BlockMinehutAds.name).withStyle(style -> style
                .withHoverEvent(new HoverEvent.ShowText(Component.literal(BlockMinehutAds.description + "\n\nClick to Toggle")))
                .withClickEvent(new ClickEvent.SuggestCommand("/poinpow " + BlockMinehutAds.name + " " + !BlockMinehutAds.toggled.get()))
                .withColor(ChatFormatting.DARK_GRAY)
        ));

        //block free credits
        source.sendFeedback(Component.literal("[" + BlockFreeCredits.toggled + "] " + BlockFreeCredits.name).withStyle(style -> style
                .withHoverEvent(new HoverEvent.ShowText(Component.literal(BlockFreeCredits.description + "\n\nClick to Toggle")))
                .withClickEvent(new ClickEvent.SuggestCommand("/poinpow " + BlockFreeCredits.name + " " + !BlockFreeCredits.toggled.get()))
                .withColor(ChatFormatting.DARK_GRAY)
        ));

        //block lobby map ads
        source.sendFeedback(Component.literal("[" + BlockLobbyMapAds.toggled + "] " + BlockLobbyMapAds.name).withStyle(style -> style
                .withHoverEvent(new HoverEvent.ShowText(Component.literal(BlockLobbyMapAds.description + "\n\nClick to Toggle")))
                .withClickEvent(new ClickEvent.SuggestCommand("/poinpow " + BlockLobbyMapAds.name + " " + !BlockLobbyMapAds.toggled.get()))
                .withColor(ChatFormatting.DARK_GRAY)
        ));

        //block lobby raids
        source.sendFeedback(Component.literal("[" + BlockRaids.toggled + "] " + BlockRaids.name).withStyle(style -> style
                .withHoverEvent(new HoverEvent.ShowText(Component.literal(BlockRaids.description + "\n\nClick to Toggle")))
                .withClickEvent(new ClickEvent.SuggestCommand("/poinpow " + BlockRaids.name + " " + !BlockRaids.toggled.get()))
                .withColor(ChatFormatting.DARK_GRAY)
        ));

        //block chest ads
        source.sendFeedback(Component.literal("[" + BlockChestAds.toggled + "] " + BlockChestAds.name).withStyle(style -> style
                .withHoverEvent(new HoverEvent.ShowText(Component.literal(BlockChestAds.description + "\n\nClick to Toggle")))
                .withClickEvent(new ClickEvent.SuggestCommand("/poinpow " + BlockChestAds.name + " " + !BlockChestAds.toggled.get()))
                .withColor(ChatFormatting.DARK_GRAY)
        ));

        //hub command back
        source.sendFeedback(Component.literal("[" + HubCommandBack.toggled + "] " + HubCommandBack.name).withStyle(style -> style
                .withHoverEvent(new HoverEvent.ShowText(Component.literal(HubCommandBack.description + "\n\nClick to Toggle")))
                .withClickEvent(new ClickEvent.SuggestCommand("/poinpow " + HubCommandBack.name + " " + !HubCommandBack.toggled.get()))
                .withColor(ChatFormatting.DARK_GRAY)
        ));

        //toggle lobby chat
        source.sendFeedback(Component.literal("[" + MuteLobbyChat.toggled + "] " + MuteLobbyChat.name).withStyle(style -> style
                .withHoverEvent(new HoverEvent.ShowText(Component.literal(MuteLobbyChat.description + "\n\nClick to Toggle")))
                .withClickEvent(new ClickEvent.SuggestCommand("/" + MuteLobbyChat.name))
                .withColor(ChatFormatting.DARK_GRAY)
        ));

        //chat phrase filter
        source.sendFeedback(Component.literal("/poinpow " + ChatPhraseFilter.name + " <true/false/list/add/remove>").withStyle(style -> style
                .withHoverEvent(new HoverEvent.ShowText(Component.literal(ChatPhraseFilter.description + "\n\nClick to change")))
                .withClickEvent(new ClickEvent.SuggestCommand("/poinpow " + ChatPhraseFilter.name + " "))
                .withColor(ChatFormatting.GRAY)
        ));

        //toggle specific ads
        source.sendFeedback(Component.literal("/poinpow " + ToggleSpecificAds.name + " <rank>").withStyle(style -> style
                .withHoverEvent(new HoverEvent.ShowText(Component.literal(ToggleSpecificAds.description + "\n\nClick to Toggle")))
                .withClickEvent(new ClickEvent.SuggestCommand("/poinpow " + ToggleSpecificAds.name + " "))
                .withColor(ChatFormatting.GRAY)
        ));

        //lookup server
        //source.sendFeedback(Component.literal("/" + ServerLookup.name + " <serverName>").withStyle(style -> style
        //        .withHoverEvent(new HoverEvent.ShowText(Component.literal(ServerLookup.description + "\n\nClick to lookup a server!")))
        //        .withClickEvent(new ClickEvent.SuggestCommand("/" + ServerLookup.name + " "))
        //        .withColor(ChatFormatting.GRAY)
        //));

        //credits <3
        source.sendFeedback(Component.literal("[+] Poinpow v" + Config.version + " by udu3324 [+]").withStyle(style -> style
                .withHoverEvent(new HoverEvent.ShowText(Component.literal("Poinpow is by udu3324. \nFeedback can be sent through the repo by clicking.")))
                .withClickEvent(new ClickEvent.OpenUrl(URI.create("https://github.com/udu3324/poinpow")))
                .withColor(ChatFormatting.GOLD)
                .withBold(true)));

        running = false;

        return Command.SINGLE_SUCCESS;
    }
}

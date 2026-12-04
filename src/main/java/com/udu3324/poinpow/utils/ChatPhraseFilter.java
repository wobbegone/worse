package com.udu3324.poinpow.utils;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.udu3324.poinpow.Config;
import com.udu3324.poinpow.Poinpow;
import com.udu3324.poinpow.commands.Commands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.client.Minecraft;
import net.minecraft.world.scores.Scoreboard;
import net.minecraft.world.scores.Objective;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

public class ChatPhraseFilter {
    public static String name = "chat_phrase_filter";
    public static String description = "This filters out messages in lobby that match the regex. Go to https://regex101.com to create some.";
    public static AtomicBoolean toggled = new AtomicBoolean(true);

    public static ArrayList<Pattern> list = Config.getListOfRegex();

    public static void check(String chat, CallbackInfo ci) {
        // Return if toggled off
        if (!toggled.get()) return;

        // Return if not on Minehut
        if (!Poinpow.onMinehut) return;

        // Return if there's nothing in the list
        if (list.isEmpty()) return;

        Minecraft client = Minecraft.getInstance();

        // Return if there is no world
        if (client.level == null) return;

        // Check for scoreboard
        Scoreboard scoreboard = client.level.getScoreboard();
        ArrayList<String> scores = new ArrayList<>();

        for (Objective objective : scoreboard.getObjectives()) {
            scores.add(objective.getDisplayName().toString());
        }

        // Return if this isn't the Minehut lobby
        if (!scores.toString().toLowerCase().contains("minehut")) return;

        for (Pattern p : list) {
            if (p.matcher(chat).find()) {
                Poinpow.log.info("Filtered: {}", chat);
                ci.cancel();
                return;
            }
        }
    }

    public static int add(CommandContext<FabricClientCommandSource> context) {
        Commands.running = true;
        String input = StringArgumentType.getString(context, "regex");

        // Refresh list
        list = Config.getListOfRegex();

        // Check if regex already exists
        for (Pattern p : list) {
            if (p.toString().equals(input)) {
                context.getSource().sendFeedback(
                        Component.literal("The regex you provided is already in the filter.")
                                .withStyle(style -> style.withColor(ChatFormatting.RED))
                );

                Commands.running = false;
                return Command.SINGLE_SUCCESS;
            }
        }

        context.getSource().sendFeedback(
                Component.literal("\nAdded the regex below to ChatPhraseFilter")
                        .withStyle(style -> style.withColor(ChatFormatting.GREEN))
        );

        context.getSource().sendFeedback(
                Component.literal(input + "\n")
                        .withStyle(style -> style.withColor(ChatFormatting.GOLD))
        );

        Poinpow.log.info("addRegex(): {}", input);

        Config.addRegex(input);
        list.add(Pattern.compile(input));

        Commands.running = false;
        return Command.SINGLE_SUCCESS;
    }

    public static int remove(CommandContext<FabricClientCommandSource> context) {
        Commands.running = true;
        String input = StringArgumentType.getString(context, "regex");

        // Refresh list
        list = Config.getListOfRegex();

        // Check if regex exists
        for (Pattern p : list) {
            if (p.toString().equals(input)) {
                Poinpow.log.info("removeRegex(): {}", input);

                Config.removeRegex(input);
                list.remove(p);

                context.getSource().sendFeedback(
                        Component.literal(
                                "Successfully removed \"" + input + "\" from the filter."
                        ).withStyle(style -> style.withColor(ChatFormatting.GREEN))
                );

                Commands.running = false;
                return Command.SINGLE_SUCCESS;
            }
        }

        context.getSource().sendFeedback(
                Component.literal(
                        "Couldn't find \"" + input +
                                "\" in the list of regex! \nDo \"/poinpow " +
                                name +
                                " list\" to see a clickable list to remove regex."
                ).withStyle(style -> style
                        .withClickEvent(
                                new ClickEvent.SuggestCommand(
                                        "/poinpow " + name + " list"
                                )
                        )
                        .withUnderlined(true)
                        .withColor(ChatFormatting.RED)
                )
        );

        Commands.running = false;
        return Command.SINGLE_SUCCESS;
    }

    public static int list(FabricClientCommandSource source) {
        Commands.running = true;

        // Refresh list
        list = Config.getListOfRegex();

        // Check if list is empty
        if (list.isEmpty()) {
            source.sendFeedback(
                    Component.literal("\nThere is no regex in ChatPhraseFilter.")
                            .withStyle(style -> style.withColor(ChatFormatting.BLUE))
            );

            Commands.running = false;
            return Command.SINGLE_SUCCESS;
        }

        // Show the list
        source.sendFeedback(
                Component.literal("\nHere's the list of regex in ChatPhraseFilter.")
                        .withStyle(style -> style.withColor(ChatFormatting.GREEN))
        );

        for (Pattern p : list) {
            source.sendFeedback(
                    Component.literal(p.toString())
                            .withStyle(style -> style
                                    .withClickEvent(
                                            new ClickEvent.SuggestCommand(
                                                    "/poinpow " +
                                                            name +
                                                            " remove \"" +
                                                            p +
                                                            "\""
                                            )
                                    )
                                    .withColor(ChatFormatting.GOLD)
                            )
            );
        }

        source.sendFeedback(
                Component.literal(
                        "Click on the text to remove it from the filter.\n"
                ).withStyle(style -> style.withColor(ChatFormatting.RED))
        );

        Commands.running = false;
        return Command.SINGLE_SUCCESS;
    }
}
package com.udu3324.poinpow;

import com.mojang.brigadier.CommandDispatcher;
import com.udu3324.poinpow.api.GitHubVersion;
import com.udu3324.poinpow.commands.Commands;
import com.udu3324.poinpow.utils.AutoSkipBarrier;
import com.udu3324.poinpow.utils.MuteLobbyChat;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandBuildContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;

public class Poinpow implements ModInitializer {
    public static final Logger log = LoggerFactory.getLogger("poinpow");
    public static Boolean onMinehut = false;

    public static void registerCommands(CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext registryAccess) {
        Commands.register(dispatcher);
    }

    @Override
    public void onInitialize() {
        log.info("udu3324 was here!!! | poinpow v{}", Config.version);

        // register the commands
        ClientCommandRegistrationCallback.EVENT.register(Poinpow::registerCommands);

        // runs when joining a world/server
        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> onJoin());

        // create a config
        Config.create();
    }

    private static void onJoin() {
        //only enable the mod when in minehut
        if (!Minecraft.getInstance().hasSingleplayerServer()) {
            String ip = Objects.requireNonNull(Minecraft.getInstance().getCurrentServer()).ip;
            if (ip.contains("minehut")) onMinehut = true;
        }

        //check for latest version of mod
        if (onMinehut) GitHubVersion.check();

        AutoSkipBarrier.check();

        //allow to send a check only once cause chat gets rendered per tick
        MuteLobbyChat.canSendCheck = true;
    }
}

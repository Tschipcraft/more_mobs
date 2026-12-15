package net.tschipcraft.moremobs.neoforge;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.MinecraftServer;

public class sendConfig {

    public static void sendConfig(MinecraftServer server) {
        for (String command : Config.getSettingCommands()) {
            sendCommand(command, server);
        }
    }

    public static void sendCommand(String command, MinecraftServer server) {
        CommandSourceStack commandSource = server.createCommandSourceStack();
        try {
            server.getCommands().getDispatcher().execute(command, commandSource);
        } catch (CommandSyntaxException ignored) {
        }
    }

}

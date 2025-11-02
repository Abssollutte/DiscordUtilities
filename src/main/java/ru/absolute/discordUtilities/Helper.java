package ru.absolute.discordUtilities;

import lombok.experimental.UtilityClass;

@UtilityClass
public class Helper {
    public static void sendMessage(String message) {
        DiscordUtilities.channel.sendMessage(message).queue();
    }
}

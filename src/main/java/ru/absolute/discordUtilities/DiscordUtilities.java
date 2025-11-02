package ru.absolute.discordUtilities;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.OnlineStatus;
import net.dv8tion.jda.api.entities.Activity;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;



public final class DiscordUtilities extends JavaPlugin {

    private FileConfiguration config = getConfig();
    private String token = this.config.getString("token");
    private String channelId = this.config.getString("channel_id");
    private JDA jda;
    public static TextChannel channel;

    @Override
    public void onEnable() {
        // Plugin startup logic
        getCommand("ban").setExecutor(new CommandsOverrides());
        saveDefaultConfig();
        if (token == null || token.equals("") ||
                channelId == null || channelId.equals("")) {
            getLogger().severe("Пожалуйста настройте config.yml!");
            return;
        }
        try {
            jda = JDABuilder.createDefault(token)
                    .setStatus(OnlineStatus.IDLE)
                    .build();

            jda.awaitReady();
            channel = jda.getTextChannelById(channelId);

            getLogger().info("DiscordUtilites enabled!");


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }



    @Override
    public void onDisable() {
        // Plugin shutdown logic
        getLogger().info("DiscordUtilites disabled");
    }
}

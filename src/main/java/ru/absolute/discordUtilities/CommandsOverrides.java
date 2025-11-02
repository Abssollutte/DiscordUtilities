package ru.absolute.discordUtilities;

import io.papermc.paper.ban.BanListType;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class CommandsOverrides implements CommandExecutor {



    private static Duration timeConvert(String string) {
        List<String> seconds = List.of("s", "S", "sec", "second", "seconds");
        List<String> days = List.of("d", "D", "day", "days");
        List<String> minutes = List.of("m", "M", "min", "minute", "minutes");
        List<String> hours = List.of("h", "H", "hour", "hours");
        StringBuilder numbers = new StringBuilder();
        StringBuilder letters = new StringBuilder();
        for (char character :string.toCharArray()){
            if (Character.isDigit(character)) {
                numbers.append(character);
            }
            else if (Character.isLetter(character)) {
                letters.append(character);
            }
            else {
                return null;
            }
        }
        long time = Long.parseLong(numbers.toString());
        String typeOfTime = letters.toString();
        if (seconds.contains(typeOfTime)) {return Duration.of(time, ChronoUnit.SECONDS);}
        else if (days.contains(typeOfTime)) {return Duration.of(time, ChronoUnit.DAYS);}
        else if (minutes.contains(typeOfTime)) {return Duration.of(time, ChronoUnit.MINUTES);}
        else if (hours.contains(typeOfTime)) {return Duration.of(time, ChronoUnit.HOURS);}
        return null;
    }


    private static void banPlayer(OfflinePlayer player, String reason, String time, CommandSender admin) {
        if (player.isBanned()) {
            admin.sendMessage("§cИгрок уже заблокирован");
            return;
        }

        if (time.equalsIgnoreCase("0")) {
            player.ban(reason, (Duration) null, admin.getName());
            Bukkit.broadcast(Component.text("§dИгрок §7§l" + player.getName() + " §dбыл заблокирован администратором §5§l" + admin.getName() + " §r§dс причиной: §8" + reason));
            Helper.sendMessage("Игрок `" + player.getName() + "` был заблокирован администратором `" + admin.getName() + "` по причине: `" + reason + "`");
            return;
        }
        Duration duration = timeConvert(time);
        player.ban(reason, duration, admin.getName());
        Bukkit.broadcast(Component.text("§dИгрок §7§l" + player.getName() + " §dбыл заблокирован администратором §5§l" + admin.getName() + " §r§dна срок §4§l" + duration.toHours() + " §r§dчасов" +" §r§dс причиной: §8" + reason));
        Helper.sendMessage("Игрок `" + player.getName() + "` был заблокирован администратором `" + admin.getName() + "` на `" + duration.toHours() + "` часов по причине: `" + reason + "`");
    }



    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (command.getName().equals("ban")) {
            if (args.length == 0) {
                sender.sendMessage("Использование: /ban [ник] <время> <причина>");
                return true;
            }
            OfflinePlayer player = Bukkit.getOfflinePlayer(args[0]);
            if (args.length == 1) {
                banPlayer(player, "Причина не указана", "0", sender);
            }
            else if (args.length == 2) {
                banPlayer(player, args[1], "0", sender);
            }
            else {
                StringBuilder reason = new StringBuilder();
                for (int i = 2; i < args.length; i++) {
                    reason.append(args[i]);
                    reason.append(" ");
                }
                reason.deleteCharAt(reason.length()-1);
                banPlayer(player, reason.toString(), args[1], sender);
            }


        }
        return true;
    }
}

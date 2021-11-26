package uk.co.ndaeasy.skywarspractice;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

import java.util.*;

public class DiscordCommand implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (Objects.equals(label, "discord")) {
            if (sender instanceof Player) {
                Player player = (Player) sender;
                Bukkit.getServer().dispatchCommand(Bukkit.getConsoleSender(), "tellraw "+ player.getName() +" {\"text\":\"Click here to join our Discord!\",\"bold\":true,\"color\":\"dark_aqua\",\"clickEvent\":{\"action\":\"open_url\",\"value\":\"https://discord.gg/ZSF79M7uqA\"}}");
            }
        }
        return true;
    }
}

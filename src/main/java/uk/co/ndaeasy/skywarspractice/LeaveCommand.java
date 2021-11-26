package uk.co.ndaeasy.skywarspractice;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

import java.util.*;

public class LeaveCommand implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (Objects.equals(label, "leave") || Objects.equals(label, "l")) {
            if (sender instanceof Player) {
                Player player = (Player) sender;
                if (Main.playersInPearlFight.contains(player.getUniqueId())) {
                    for (String s : Main.playersInPearlFightData) {
                        if (s.contains(player.getUniqueId().toString())) {
                            String[] parts = s.split(":");
                            if (Objects.equals(parts[0], player.getUniqueId().toString())) {
                                PearlFightGame.lose(player, Bukkit.getPlayer(UUID.fromString(parts[1])), parts[2]);
                            } else {
                                PearlFightGame.lose(player, Bukkit.getPlayer(UUID.fromString(parts[0])), parts[2]);
                            }

                            break;
                        }
                    }
                } else if (Main.pearlQueue.contains(player.getUniqueId())) {
                    Main.pearlQueue.remove(player.getUniqueId());
                    player.sendMessage("Removed from Queue successfully.");
                } else if (Main.lootQueue.contains(player.getUniqueId())) {
                    Main.lootQueue.remove(player.getUniqueId());
                    player.sendMessage("Removed from Queue successfully.");
                }
            }
        }
        return true;
    }
}

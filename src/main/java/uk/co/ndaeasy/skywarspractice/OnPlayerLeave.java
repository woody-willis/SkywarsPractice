package uk.co.ndaeasy.skywarspractice;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.*;

public class OnPlayerLeave implements Listener {
    @EventHandler
    public void onPlayerLeave(PlayerQuitEvent e) {
        e.setQuitMessage(ChatColor.AQUA + "[" + ChatColor.RED + "-" + ChatColor.AQUA + "] " + e.getPlayer().getName());
        Player player = e.getPlayer();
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
        }
        if (Main.pearlQueue.contains(player.getUniqueId())) {
            Main.pearlQueue.remove(player.getUniqueId());
        }
        if (Main.playersInLootingPractice.contains(player.getUniqueId())) {
            Main.playersInLootingPractice.remove(player.getUniqueId());
        }
        if (Main.lootQueue.contains(player.getUniqueId())) {
            Main.lootQueue.remove(player.getUniqueId());
        }
    }
}

package uk.co.ndaeasy.skywarspractice;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

import java.util.*;

public class OnPlayerMove implements Listener {
    @EventHandler(priority = EventPriority.HIGH)
    public void onPlayerMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();
        if (player.getLocation().getY() <= 1) {
            if (Main.playersInPearlFight.contains(player.getUniqueId())) {
//                if (player.getKiller() == null) {
//                    Collection<Entity> near = player.getNearbyEntities(50.0D, 50.0D, 50.0D);
//                    List<Entity> nearList = new ArrayList<>(near);
//                    for (Entity entity : nearList) {
//                        if (entity instanceof Player) {
//                            UUID player2UUID = entity.getUniqueId();
//                            if (Main.playersInPearlFight.contains(player2UUID)) {
//                                PearlFightGame.lose(player, (Player) entity);
//                                break;
//                            }
//                        }
//                    }
//                } else {
//                    PearlFightGame.lose(player, player.getKiller());
//                }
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
            } else {
                Location spawn = new Location(Bukkit.getWorld("world"), -657.5, 27.5, 531.5, -180, 0);
                player.teleport(spawn);
            }
            if (Main.playersInLootingPractice.contains(player.getUniqueId())) {
                for (String s : Main.playersInLootingPracticeData) {
                    if (s.contains(player.getUniqueId().toString())) {
                        String[] parts = s.split(":");

                        LootPracticeGame.lose(player, parts[1], 0);
                        break;
                    }
                }
            }
        }
        // Pearl Fight Manager
        if (Main.pearlQueue.size() > 1 && Main.pearlMaps.size() > 0) {
            Bukkit.getLogger().info("1v1 on " + Main.pearlMaps.get(0));
            PearlFightGame.start(Main.pearlMaps.get(0), Bukkit.getPlayer(Main.pearlQueue.get(0)), Bukkit.getPlayer(Main.pearlQueue.get(1)));
        }

        // Loot Practice Manager
        if (Main.lootQueue.size() > 0 && Main.lootMaps.size() > 0) {
            Bukkit.getLogger().info("Loot Practice on " + Main.lootMaps.get(0));
            LootPracticeGame.start(Main.lootMaps.get(0), Bukkit.getPlayer(Main.lootQueue.get(0)));
        }

        // Bot Duel Manager
        if (Main.botQueue.size() > 0 && Main.botMaps.size() > 0) {
            Bukkit.getLogger().info("Bot Duel on " + Main.botMaps.get(0));
            SkywarsBotDuelGame.start(Main.botMaps.get(0), Bukkit.getPlayer(Main.botQueue.get(0)));
        }
    }
}


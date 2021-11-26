package uk.co.ndaeasy.skywarspractice;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

import java.util.Objects;
import java.util.UUID;

public class OnPlayerDeath implements Listener {
    @EventHandler
    public void OnPlayerDeath(PlayerDeathEvent e) {
        Player player = e.getEntity();
        if (e.getEntity().hasMetadata("NPC")) {
            for (String s : Main.playersInBotDuelsData) {
                if (s.contains(String.valueOf(e.getEntity().getEntityId()))) {
                    String[] parts = s.split(":");

                    SkywarsBotDuelGame.win(parts[0], parts[1], parts[2]);
                    break;
                }
            }
        } else if (Main.playersInBotDuels.contains(player.getUniqueId())) {
            for (String s : Main.playersInBotDuelsData) {
                if (s.contains(player.getUniqueId().toString())) {
                    String[] parts = s.split(":");

                    SkywarsBotDuelGame.lose(player, parts[1], parts[2]);
                    break;
                }
            }
        } else if (Main.playersInPearlFight.contains(player.getUniqueId())) {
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
    }
}

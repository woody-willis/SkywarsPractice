package uk.co.ndaeasy.skywarspractice;

import org.bukkit.Material;
import org.bukkit.entity.Fireball;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;

public class OnPlayerUse implements Listener {
    @EventHandler(priority= EventPriority.HIGH)
    public void onPlayerUse(PlayerInteractEvent event){
        Player player = event.getPlayer();

        if (player.getInventory().getItemInHand().getType().equals(Material.COMPASS)) {
            player.openInventory(NavigationMenu.menu);
        }
    }
}

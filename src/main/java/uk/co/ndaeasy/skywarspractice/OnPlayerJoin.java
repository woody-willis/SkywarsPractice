package uk.co.ndaeasy.skywarspractice;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class OnPlayerJoin implements Listener {
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent e) {
        e.setJoinMessage(ChatColor.AQUA + "[" + ChatColor.GREEN + "+" + ChatColor.AQUA + "] " + e.getPlayer().getName());
        Player player = e.getPlayer();
        Inventory pinv = player.getInventory();
        pinv.setItem(0, new ItemStack(Material.COMPASS, 1));
        Location spawn = new Location(Bukkit.getWorld("world"), -657, 27, 531, -180, 0);
        player.teleport(spawn);
    }
}

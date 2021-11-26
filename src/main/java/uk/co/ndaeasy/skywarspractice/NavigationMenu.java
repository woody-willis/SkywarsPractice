package uk.co.ndaeasy.skywarspractice;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;

public class NavigationMenu implements Listener {
    public static Inventory menu = Bukkit.createInventory(null, 9, "Find a game!");

    static {
        NavigationMenu.createDisplay(Material.COMPASS, menu, 0, "Spawn", "Teleport to spawn!");
        NavigationMenu.createDisplay(Material.ENDER_PEARL, menu, 2, "Pearl Fights", "Play Pearl Fights!");
        NavigationMenu.createDisplay(Material.CHEST, menu, 3, "Loot Practice", "Practice your Looting skill!");
    }

    public static void createDisplay(Material material, Inventory inv, int Slot, String name, String lore) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(name);
        ArrayList<String> Lore = new ArrayList<String>();
        Lore.add(lore);
        meta.setLore(Lore);
        item.setItemMeta(meta);

        inv.setItem(Slot, item);

    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        Player player = (Player) event.getWhoClicked(); // The player that clicked the item
        ItemStack clicked = event.getCurrentItem(); // The item that was clicked
        Inventory inventory = event.getInventory(); // The inventory that was clicked in
        if (inventory.getName().equals(menu.getName())) {
            if (clicked.getType() == Material.COMPASS) { // The item that the player clicked it compass
                event.setCancelled(true); // Make it so the compass is back in its original spot
                player.closeInventory(); // Closes there inventory
                player.teleport(new Location(Bukkit.getWorld("world"), -657.5, 27.5, 531.5, -180, 0)); // TP to spawn
            } else if (clicked.getType() == Material.ENDER_PEARL) { // The item that the player clicked it ender pearl
                event.setCancelled(true); // Make it so the ender pearl is back in its original spot
                player.closeInventory(); // Closes there inventory
                player.chat("/pearlfight");
            } else if (clicked.getType() == Material.CHEST) { // The item that the player clicked it Chest
                event.setCancelled(true); // Make it so the chest is back in its original spot
                player.closeInventory(); // Closes there inventory
                player.chat("/lootpractice");
            }
        }
    }
}

package uk.co.ndaeasy.skywarspractice;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Objects;

public class LootPracticeWin implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (Main.playersInLootingPractice.contains(Bukkit.getPlayer(args[0]).getUniqueId())) {
            Player player = Bukkit.getPlayer(args[0]);
            int weapon = 0;
            for(ItemStack item : player.getInventory()) {
                if (item != null) {
                    if (item.getType() == Material.IRON_SWORD) {
                        ++weapon;
                    } else if (item.getType() == Material.DIAMOND_SWORD) {
                        ++weapon;
                    }
                }
            }
            if (player.getInventory().getHelmet() == null && player.getInventory().getChestplate() == null && player.getInventory().getLeggings() == null && player.getInventory().getBoots() == null) {
                LootPracticeGame.lose(Bukkit.getPlayer(args[0]), args[1], 1);
            } else if (weapon == 0) {
                LootPracticeGame.lose(Bukkit.getPlayer(args[0]), args[1], 2);
            } else {
                LootPracticeGame.win(args[1], Bukkit.getPlayer(args[0]));
            }
        }
        return true;
    }
}

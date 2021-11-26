package uk.co.ndaeasy.skywarspractice;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class LootPractice implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (sender instanceof Player) {
            if (label.equalsIgnoreCase("lootpractice")) {
                Player player = (Player) sender;
                if (Main.lootQueue.contains(player.getUniqueId())) {
                    player.sendMessage("You are already in the Loot Practice queue!");
                } else {
                    int lastplace = Main.lootQueue.toArray().length;
                    Main.lootQueue.add(lastplace, player.getUniqueId());
                    String placeMessage = "There are " + Main.lootQueue.indexOf(player.getUniqueId()) + " players ahead of you.";
                    if (Integer.toString(Main.lootQueue.indexOf(player.getUniqueId())).equals("0")) {
                        player.sendMessage("You are next in queue!");
                    } else if (placeMessage.equals("There are 1 players ahead of you.")) {
                        player.sendMessage("There is 1 player ahead of you.");
                    } else {
                        player.sendMessage(placeMessage);
                    }
                }
            }
            if (label.equalsIgnoreCase("viewlootqueue")) {
                Player player = (Player) sender;
                player.sendMessage(String.valueOf(Main.lootQueue));
            }
            if (label.equalsIgnoreCase("leavelootqueue")) {
                Player player = (Player) sender;
                Main.lootQueue.remove(player.getUniqueId());
                player.sendMessage("You left the Loot Practice queue.");
            }
        } else {
            Bukkit.getLogger().info("You must be a player to use this command!");
        }

        // If the player (or console) uses our command correct, we can return true
        return true;
    }
}

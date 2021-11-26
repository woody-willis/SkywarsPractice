package uk.co.ndaeasy.skywarspractice;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class PearlFight implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (sender instanceof Player) {
            if (label.equalsIgnoreCase("pearlfight")) {
                Player player = (Player) sender;
                if (Main.pearlQueue.contains(player.getUniqueId())) {
                    player.sendMessage("You are already in the Pearl Fight queue!");
                } else {
                    int lastplace = Main.pearlQueue.toArray().length;
                    Main.pearlQueue.add(lastplace, player.getUniqueId());
                    String placeMessage = "There are " + Main.pearlQueue.indexOf(player.getUniqueId()) + " players ahead of you.";
                    if (Integer.toString(Main.pearlQueue.indexOf(player.getUniqueId())).equals("0")) {
                        player.sendMessage("You are next in queue!");
                    } else if (placeMessage.equals("There are 1 players ahead of you.")) {
                        player.sendMessage("There is 1 player ahead of you.");
                    } else {
                        player.sendMessage(placeMessage);
                    }
                }
            }
            if (label.equalsIgnoreCase("viewpearlqueue")) {
                Player player = (Player) sender;
                player.sendMessage(String.valueOf(Main.pearlQueue));
            }
            if (label.equalsIgnoreCase("leavepearlqueue")) {
                Player player = (Player) sender;
                Main.pearlQueue.remove(player.getUniqueId());
                player.sendMessage("You left the Pearl Fight queue.");
            }
        } else {
            Bukkit.getLogger().info("You must be a player to use this command!");
        }

        // If the player (or console) uses our command correct, we can return true
        return true;
    }
}

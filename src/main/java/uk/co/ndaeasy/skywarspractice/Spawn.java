package uk.co.ndaeasy.skywarspractice;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Objects;

public class Spawn implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (Objects.equals(label, "spawn")) {
            Player player = (Player) sender;
            player.sendMessage("Teleporting to spawn...");
            Location spawn = new Location(Bukkit.getWorld("world"), -657.5, 27.5, 531.5, -180, 0);
            player.teleport(spawn);
        } else if (Objects.equals(label, "lobby")) {
            Player player = (Player) sender;
            player.sendMessage("Teleporting to spawn...");
            Location spawn = new Location(Bukkit.getWorld("world"), -657.5, 27.5, 531.5, -180, 0);
            player.teleport(spawn);
        } else if (Objects.equals(label, "hub")) {
            Player player = (Player) sender;
            player.sendMessage("Teleporting to spawn...");
            Location spawn = new Location(Bukkit.getWorld("world"), -657.5, 27.5, 531.5, -180, 0);
            player.teleport(spawn);
        }
        return true;
    }
}

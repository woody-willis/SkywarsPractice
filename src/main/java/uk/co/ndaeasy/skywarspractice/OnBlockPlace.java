package uk.co.ndaeasy.skywarspractice;

import net.minecraft.server.v1_8_R3.BlockPosition;
import net.minecraft.server.v1_8_R3.PacketPlayOutBlockBreakAnimation;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

public class OnBlockPlace implements Listener {
    @EventHandler
    public void onBlockPlace(BlockPlaceEvent e) {
        Player player = e.getPlayer();
        if (Main.playersInPearlFight.contains(player.getUniqueId())) {
            BukkitRunnable countdown = new BukkitRunnable() {
                int counter = 0;
                @Override
                public void run() {
                    if ( counter == 10) {
                        PacketPlayOutBlockBreakAnimation packet = new PacketPlayOutBlockBreakAnimation(ThreadLocalRandom.current().nextInt(2000), new BlockPosition(e.getBlock().getX(), e.getBlock().getY(), e.getBlock().getZ()), 0);
                        if (player.getKiller() == null) {
                            Collection<Entity> near = player.getNearbyEntities(50.0D, 50.0D, 50.0D);
                            List<Entity> nearList = new ArrayList<>(near);
                            for (Entity entity : nearList) {
                                if (entity instanceof Player) {
                                    UUID player2UUID = entity.getUniqueId();
                                    if (Main.playersInPearlFight.contains(player2UUID)) {
                                        ((CraftPlayer) entity).getHandle().playerConnection.sendPacket(packet);
                                        break;
                                    }
                                }
                            }
                        } else {
                            ((CraftPlayer) player.getKiller()).getHandle().playerConnection.sendPacket(packet);
                        }
                        ((CraftPlayer) player).getHandle().playerConnection.sendPacket(packet);
                        e.getBlock().setType(Material.AIR);
                        this.cancel();
                    } else {
                        PacketPlayOutBlockBreakAnimation removePacket = new PacketPlayOutBlockBreakAnimation(ThreadLocalRandom.current().nextInt(2000), new BlockPosition(e.getBlock().getX(), e.getBlock().getY(), e.getBlock().getZ()), 0);
                        PacketPlayOutBlockBreakAnimation packet = new PacketPlayOutBlockBreakAnimation(ThreadLocalRandom.current().nextInt(2000), new BlockPosition(e.getBlock().getX(), e.getBlock().getY(), e.getBlock().getZ()), counter);
                        if (player.getKiller() == null) {
                            Collection<Entity> near = player.getNearbyEntities(50.0D, 50.0D, 50.0D);
                            List<Entity> nearList = new ArrayList<>(near);
                            for (Entity entity : nearList) {
                                if (entity instanceof Player) {
                                    UUID player2UUID = entity.getUniqueId();
                                    if (Main.playersInPearlFight.contains(player2UUID)) {
                                        ((CraftPlayer) entity).getHandle().playerConnection.sendPacket(removePacket);
                                        ((CraftPlayer) entity).getHandle().playerConnection.sendPacket(packet);
                                        break;
                                    }
                                }
                            }
                        } else {
                            ((CraftPlayer) player.getKiller()).getHandle().playerConnection.sendPacket(removePacket);
                            ((CraftPlayer) player.getKiller()).getHandle().playerConnection.sendPacket(packet);
                        }
                        ((CraftPlayer) player).getHandle().playerConnection.sendPacket(removePacket);
                        ((CraftPlayer) player).getHandle().playerConnection.sendPacket(packet);
                        counter++;
                    }
                }
            };
            countdown.runTaskTimer(Main.instance, 0L, 7);
        }
    }
}

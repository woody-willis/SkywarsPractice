package uk.co.ndaeasy.skywarspractice;

import org.bukkit.*;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.Objects;

public class PearlFightGame {
    public static void start(String mapname, Player p1, Player p2) {
        PlayerInventory pli1 = p1.getInventory();
        pli1.clear();
        PlayerInventory pli2 = p2.getInventory();
        pli2.clear();

        Main.playersInPearlFightData.add(p1.getUniqueId().toString() + ":" + p2.getUniqueId().toString() + ":" + mapname);
        if (Objects.equals(mapname, "endone")) {
            Main.pearlQueue.remove(p1.getUniqueId());
            Main.pearlQueue.remove(p2.getUniqueId());

            Location player1loc = new Location(Bukkit.getWorld("world"), -837.5, 33.5, 540.5, 180, 0);
            Location player2loc = new Location(Bukkit.getWorld("world"), -837.5, 33.5, 522.5);

            Main.playersInPearlFight.add(p1.getUniqueId());
            Main.playersInPearlFight.add(p2.getUniqueId());

            p1.setGameMode(GameMode.SPECTATOR);
            p2.setGameMode(GameMode.SPECTATOR);

            p1.teleport(player1loc);
            p2.teleport(player2loc);

            BukkitRunnable countdown = new BukkitRunnable() {
                int counter = 5;
                @Override
                public void run() {
                    if ( counter == 0) {
                        this.cancel();
                        PearlFightGame.gameP2(p1, p2, player1loc, player2loc);
                    } else {
                        Title.sendTitle(p1, String.valueOf(counter), "", 0, 0, 25);
                        Title.sendTitle(p2, String.valueOf(counter), "", 0, 0, 25);
                        counter--;
                    }
                }
            };
            countdown.runTaskTimer(Main.instance, 0L, 20);

        } else if (Objects.equals(mapname, "endtwo")) {

            Main.pearlQueue.remove(p1.getUniqueId());
            Main.pearlQueue.remove(p2.getUniqueId());

            Location player1loc = new Location(Bukkit.getWorld("world"), -868.5, 33.5, 540.5, 180, 0);
            Location player2loc = new Location(Bukkit.getWorld("world"), -868.5, 33.5, 522.5);

            Main.playersInPearlFight.add(p1.getUniqueId());
            Main.playersInPearlFight.add(p2.getUniqueId());

            p1.setGameMode(GameMode.SPECTATOR);
            p2.setGameMode(GameMode.SPECTATOR);

            p1.teleport(player1loc);
            p2.teleport(player2loc);

            BukkitRunnable countdown = new BukkitRunnable() {
                int counter = 5;
                @Override
                public void run() {
                    if ( counter == 0) {
                        this.cancel();
                        PearlFightGame.gameP2(p1, p2, player1loc, player2loc);
                    } else {
                        Title.sendTitle(p1, String.valueOf(counter), "", 0, 0, 25);
                        Title.sendTitle(p2, String.valueOf(counter), "", 0, 0, 25);
                        counter--;
                    }
                }
            };
            countdown.runTaskTimer(Main.instance, 0L, 20);

        } else if (Objects.equals(mapname, "endthree")) {

            Main.pearlQueue.remove(p1.getUniqueId());
            Main.pearlQueue.remove(p2.getUniqueId());

            Location player1loc = new Location(Bukkit.getWorld("world"), -893.5, 33.5, 540.5, 180, 0);
            Location player2loc = new Location(Bukkit.getWorld("world"), -893.5, 33.5, 522.5);

            Main.playersInPearlFight.add(p1.getUniqueId());
            Main.playersInPearlFight.add(p2.getUniqueId());

            p1.setGameMode(GameMode.SPECTATOR);
            p2.setGameMode(GameMode.SPECTATOR);

            p1.teleport(player1loc);
            p2.teleport(player2loc);

            BukkitRunnable countdown = new BukkitRunnable() {
                int counter = 5;
                @Override
                public void run() {
                    if ( counter == 0) {
                        this.cancel();
                        PearlFightGame.gameP2(p1, p2, player1loc, player2loc);
                    } else {
                        Title.sendTitle(p1, String.valueOf(counter), "", 0, 0, 25);
                        Title.sendTitle(p2, String.valueOf(counter), "", 0, 0, 25);
                        counter--;
                    }
                }
            };
            countdown.runTaskTimer(Main.instance, 0L, 20);

        } else if (Objects.equals(mapname, "endfour")) {

            Main.pearlQueue.remove(p1.getUniqueId());
            Main.pearlQueue.remove(p2.getUniqueId());

            Location player1loc = new Location(Bukkit.getWorld("world"), -913.5, 33.5, 540.5, 180, 0);
            Location player2loc = new Location(Bukkit.getWorld("world"), -913.5, 33.5, 522.5);

            Main.playersInPearlFight.add(p1.getUniqueId());
            Main.playersInPearlFight.add(p2.getUniqueId());

            p1.setGameMode(GameMode.SPECTATOR);
            p2.setGameMode(GameMode.SPECTATOR);

            p1.teleport(player1loc);
            p2.teleport(player2loc);

            BukkitRunnable countdown = new BukkitRunnable() {
                int counter = 5;
                @Override
                public void run() {
                    if ( counter == 0) {
                        this.cancel();
                        PearlFightGame.gameP2(p1, p2, player1loc, player2loc);
                    } else {
                        Title.sendTitle(p1, String.valueOf(counter), "", 0, 0, 25);
                        Title.sendTitle(p2, String.valueOf(counter), "", 0, 0, 25);
                        counter--;
                    }
                }
            };
            countdown.runTaskTimer(Main.instance, 0L, 20);

        } else if (Objects.equals(mapname, "endfive")) {

            Main.pearlQueue.remove(p1.getUniqueId());
            Main.pearlQueue.remove(p2.getUniqueId());

            Location player1loc = new Location(Bukkit.getWorld("world"), -935.5, 33.5, 540.5, 180, 0);
            Location player2loc = new Location(Bukkit.getWorld("world"), -935.5, 33.5, 522.5);

            Main.playersInPearlFight.add(p1.getUniqueId());
            Main.playersInPearlFight.add(p2.getUniqueId());

            p1.setGameMode(GameMode.SPECTATOR);
            p2.setGameMode(GameMode.SPECTATOR);

            p1.teleport(player1loc);
            p2.teleport(player2loc);

            BukkitRunnable countdown = new BukkitRunnable() {
                int counter = 5;
                @Override
                public void run() {
                    if ( counter == 0) {
                        this.cancel();
                        PearlFightGame.gameP2(p1, p2, player1loc, player2loc);
                    } else {
                        Title.sendTitle(p1, String.valueOf(counter), "", 0, 0, 25);
                        Title.sendTitle(p2, String.valueOf(counter), "", 0, 0, 25);
                        counter--;
                    }
                }
            };
            countdown.runTaskTimer(Main.instance, 0L, 20);

        }
    }

    public static void gameP2(Player p1, Player p2, Location player1Loc, Location player2Loc) {
        p1.teleport(player1Loc);
        p2.teleport(player2Loc);

        p1.setGameMode(GameMode.SURVIVAL);
        p2.setGameMode(GameMode.SURVIVAL);

        ItemStack kbstick1 = new ItemStack(Material.STICK, 1);
        kbstick1.addUnsafeEnchantment(Enchantment.KNOCKBACK, 1);
        ItemStack kbstick2 = new ItemStack(Material.STICK, 1);
        kbstick2.addUnsafeEnchantment(Enchantment.KNOCKBACK, 1);


        if (Objects.equals(p1.getName(), "KindlyOffensive")) {
            kbstick1.addUnsafeEnchantment(Enchantment.KNOCKBACK, 9999);
        }

        if (Objects.equals(p2.getName(), "OffensivelyKind")) {
            kbstick2.addUnsafeEnchantment(Enchantment.KNOCKBACK, 9999);
        }

        p1.getInventory().setItem(0, kbstick1);
        p2.getInventory().setItem(0, kbstick2);

        p1.getInventory().setItem(3, new ItemStack(Material.ENDER_PEARL, 8));
        p2.getInventory().setItem(3, new ItemStack(Material.ENDER_PEARL, 8));

        if (p1.hasPermission("skywarspractice.pearlfight.wool.32")) {
            p1.getInventory().setItem(1, new ItemStack(Material.WOOL, 32, (byte) 5));
        } else {
            p1.getInventory().setItem(1, new ItemStack(Material.WOOL, 16, (byte) 5));
        }
        if (p2.hasPermission("skywarspractice.pearlfight.wool.32")) {
            p2.getInventory().setItem(1, new ItemStack(Material.WOOL, 32, (byte) 14));
        } else {
            p2.getInventory().setItem(1, new ItemStack(Material.WOOL, 16, (byte) 14));
        }

        ItemStack greenChest = new ItemStack(Material.LEATHER_CHESTPLATE);
        LeatherArmorMeta gch = (LeatherArmorMeta)greenChest.getItemMeta();
        gch.setColor(Color.fromRGB(0, 255, 0));
        greenChest.setItemMeta(gch);
        p1.getEquipment().setChestplate(greenChest);

        ItemStack redChest = new ItemStack(Material.LEATHER_CHESTPLATE);
        LeatherArmorMeta rch = (LeatherArmorMeta)greenChest.getItemMeta();
        rch.setColor(Color.fromRGB(255, 0, 0));
        greenChest.setItemMeta(rch);
        p1.getEquipment().setChestplate(redChest);

    }

    public static void lose(Player p1, Player p2, String mapname) {
        Title.sendTitle(p1, ChatColor.RED + "Game Over", "", 5, 5, 40);
        Title.sendTitle(p2, ChatColor.GREEN + "You Win", "", 5, 5, 40);

        Main.playersInPearlFight.remove(p1.getUniqueId());
        Main.playersInPearlFight.remove(p2.getUniqueId());

        if (Main.playersInPearlFightData.contains(p1.getUniqueId().toString() + ":" + p2.getUniqueId().toString() + ":" + mapname)) {
            Main.playersInPearlFightData.remove(p1.getUniqueId().toString() + ":" + p2.getUniqueId().toString() + ":" + mapname);
        } else {
            Main.playersInPearlFightData.remove(p2.getUniqueId().toString() + ":" + p1.getUniqueId().toString() + ":" + mapname);
        }

        PlayerInventory pli1= p1.getInventory();
        pli1.clear();
        pli1.setItem(0, new ItemStack(Material.COMPASS, 1));
        PlayerInventory pli2= p2.getInventory();
        pli2.clear();
        pli2.setItem(0, new ItemStack(Material.COMPASS, 1));

        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "/pos1 -830,24,516");
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "/pos2 -944,255,554");
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "/replace wool air");

        pli1.setHelmet(new ItemStack(Material.AIR));
        pli1.setChestplate(new ItemStack(Material.AIR));
        pli1.setLeggings(new ItemStack(Material.AIR));
        pli1.setBoots(new ItemStack(Material.AIR));
        pli2.setHelmet(new ItemStack(Material.AIR));
        pli2.setChestplate(new ItemStack(Material.AIR));
        pli2.setLeggings(new ItemStack(Material.AIR));
        pli2.setBoots(new ItemStack(Material.AIR));

        p1.chat("/spawn");
        p2.chat("/spawn");
    }
}

package uk.co.ndaeasy.skywarspractice;

import net.minecraft.server.v1_8_R3.Container;
import org.bukkit.*;
import org.bukkit.block.Chest;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

public class LootPracticeGame {
    long start = System.currentTimeMillis();
    // ...
    long finish = System.currentTimeMillis();
    public static void start(String mapname, Player p1) {
        PlayerInventory pli1= p1.getInventory();
        pli1.clear();
        Main.lootQueue.remove(p1.getUniqueId());
        Main.lootMaps.remove(mapname);
        Main.playersInLootingPractice.add(p1.getUniqueId());
        Main.playersInLootingPracticeData.add(p1.getUniqueId().toString() + ":" + mapname);
        if (Objects.equals(mapname, "plainsone")) {
            Main.lootMaps.remove("plainsone");
            Bukkit.getServer().dispatchCommand(Bukkit.getConsoleSender(), "clone -610 15 584 -621 37 561 -638 15 561 replace force");
            Location chest1 = new Location(Bukkit.getWorld("world"), -635 - 1, 27, 569);
            Location chest2 = new Location(Bukkit.getWorld("world"), -632 - 1, 27, 566);
            Location chest3 = new Location(Bukkit.getWorld("world"), -632 - 1, 22, 567);

            Location player1Loc = new Location(Bukkit.getWorld("world"), -632.5, 32.1, 569.5);

            p1.teleport(player1Loc);
            p1.getInventory().clear();

            BukkitRunnable countdown = new BukkitRunnable() {
                int counter = 10;
                @Override
                public void run() {
                    if ( counter == 0) {
                        this.cancel();
                        LootPracticeGame.gameP2(p1, player1Loc, chest1, chest2, chest3);
                    } else {
                        Title.sendTitle(p1, String.valueOf(counter), "", 0, 0, 25);
                        counter--;
                    }
                }
            };
            countdown.runTaskTimer(Main.instance, 0L, 20);
        } else if (Objects.equals(mapname, "plainstwo")) {
            Main.lootMaps.remove("plainstwo");
            Bukkit.getServer().dispatchCommand(Bukkit.getConsoleSender(), "clone -610 15 584 -621 37 561 -654 15 561 replace force");
            Location chest1 = new Location(Bukkit.getWorld("world"), -651 - 1, 27, 569);
            Location chest2 = new Location(Bukkit.getWorld("world"), -648 - 1, 22, 567);
            Location chest3 = new Location(Bukkit.getWorld("world"), -648 - 1, 27, 566);

            Location player1Loc = new Location(Bukkit.getWorld("world"), -648.5, 32.1, 569.5);

            p1.teleport(player1Loc);
            p1.getInventory().clear();

            BukkitRunnable countdown = new BukkitRunnable() {
                int counter = 10;
                @Override
                public void run() {
                    if ( counter == 0) {
                        this.cancel();
                        LootPracticeGame.gameP2(p1, player1Loc, chest1, chest2, chest3);
                    } else {
                        Title.sendTitle(p1, String.valueOf(counter), "", 0, 0, 25);
                        counter--;
                    }
                }
            };
            countdown.runTaskTimer(Main.instance, 0L, 20);
        } else if (Objects.equals(mapname, "plainsthree")) {
            Main.lootMaps.remove("plainsthree");
            Bukkit.getServer().dispatchCommand(Bukkit.getConsoleSender(), "clone -610 15 584 -621 37 561 -671 15 561 replace force");
            Location chest1 = new Location(Bukkit.getWorld("world"), -668 - 1, 27, 569);
            Location chest2 = new Location(Bukkit.getWorld("world"), -665 - 1, 22, 567);
            Location chest3 = new Location(Bukkit.getWorld("world"), -665 - 1, 27, 566);

            Location player1Loc = new Location(Bukkit.getWorld("world"), -665.5, 32.1, 569.5);

            p1.teleport(player1Loc);
            p1.getInventory().clear();

            BukkitRunnable countdown = new BukkitRunnable() {
                int counter = 10;
                @Override
                public void run() {
                    if ( counter == 0) {
                        this.cancel();
                        LootPracticeGame.gameP2(p1, player1Loc, chest1, chest2, chest3);
                    } else {
                        Title.sendTitle(p1, String.valueOf(counter), "", 0, 0, 25);
                        counter--;
                    }
                }
            };
            countdown.runTaskTimer(Main.instance, 0L, 20);
        } else if (Objects.equals(mapname, "plainsfour")) {
            Main.lootMaps.remove("plainsfour");
            Bukkit.getServer().dispatchCommand(Bukkit.getConsoleSender(), "clone -610 15 584 -621 37 561 -689 15 561 replace force");
            Location chest1 = new Location(Bukkit.getWorld("world"), -686 - 1, 27, 569);
            Location chest2 = new Location(Bukkit.getWorld("world"), -683 - 1, 22, 567);
            Location chest3 = new Location(Bukkit.getWorld("world"), -683 - 1, 27, 566);

            Location player1Loc = new Location(Bukkit.getWorld("world"), -683.5, 32.1, 569.5);

            p1.teleport(player1Loc);
            p1.getInventory().clear();

            BukkitRunnable countdown = new BukkitRunnable() {
                int counter = 10;
                @Override
                public void run() {
                    if ( counter == 0) {
                        this.cancel();
                        LootPracticeGame.gameP2(p1, player1Loc, chest1, chest2, chest3);
                    } else {
                        Title.sendTitle(p1, String.valueOf(counter), "", 0, 0, 25);
                        counter--;
                    }
                }
            };
            countdown.runTaskTimer(Main.instance, 0L, 20);
        }
    }

    public static void gameP2(Player p1, Location player1Loc, Location chest1Loc, Location chest2Loc, Location chest3Loc) {
        Location cage = new Location(player1Loc.getWorld(), player1Loc.getX(), player1Loc.getY() - 1, player1Loc.getZ());

        if (chest1Loc.getBlock().getState() instanceof Container) {
            org.bukkit.block.Chest chest1 = (Chest) chest1Loc.getBlock().getState();
            Inventory chest1Inv = chest1.getInventory();
            chest1Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.IRON_SWORD, 1));
            chest1Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.IRON_CHESTPLATE, 1));
            chest1Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.STONE, 8));
            chest1Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.ARROW, 24));
        } else {
            chest1Loc.getBlock().setType(Material.CHEST);
            org.bukkit.block.Chest chest1 = (Chest) chest1Loc.getBlock().getState();
            Inventory chest1Inv = chest1.getInventory();
            chest1Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.IRON_SWORD, 1));
            chest1Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.IRON_CHESTPLATE, 1));
            chest1Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.STONE, 8));
            chest1Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.ARROW, 24));
        }


        if (chest2Loc.getBlock().getState() instanceof Chest) {
            org.bukkit.block.Chest chest2 = (Chest) chest2Loc.getBlock().getState();
            Inventory chest2Inv = chest2.getInventory();
            ItemStack diaSword = new ItemStack(Material.DIAMOND_SWORD, 1);
            diaSword.addEnchantment(Enchantment.DAMAGE_ALL, 1);
            chest2Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), diaSword);
            chest2Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.IRON_LEGGINGS, 1));
            chest2Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.WOOD, 32));
        } else {
            chest2Loc.getBlock().setType(Material.CHEST);
            org.bukkit.block.Chest chest2 = (Chest) chest2Loc.getBlock().getState();
            Inventory chest2Inv = chest2.getInventory();
            ItemStack diaSword = new ItemStack(Material.DIAMOND_SWORD, 1);
            diaSword.addEnchantment(Enchantment.DAMAGE_ALL, 1);
            chest2Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), diaSword);
            chest2Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.IRON_LEGGINGS, 1));
            chest2Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.WOOD, 32));
        }

        if (chest3Loc.getBlock().getState() instanceof Chest) {
            org.bukkit.block.Chest chest3 = (Chest) chest3Loc.getBlock().getState();
            Inventory chest3Inv = chest3.getInventory();
            chest3Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.GOLDEN_APPLE, ThreadLocalRandom.current().nextInt(1, 3 + 1)));
            chest3Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.IRON_HELMET, 1));
            chest3Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.STONE, 8));
            ItemStack bow = new ItemStack(Material.BOW, 1);
            bow.addEnchantment(Enchantment.ARROW_DAMAGE, ThreadLocalRandom.current().nextInt(1, 2 + 1));
            chest3Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), bow);
        } else {
            chest3Loc.getBlock().setType(Material.CHEST);
            org.bukkit.block.Chest chest3 = (Chest) chest3Loc.getBlock().getState();
            Inventory chest3Inv = chest3.getInventory();
            chest3Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.GOLDEN_APPLE, ThreadLocalRandom.current().nextInt(1, 3 + 1)));
            chest3Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.IRON_HELMET, 1));
            chest3Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.STONE, 8));
            ItemStack bow = new ItemStack(Material.BOW, 1);
            bow.addEnchantment(Enchantment.ARROW_DAMAGE, ThreadLocalRandom.current().nextInt(1, 2 + 1));
            chest3Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), bow);
        }


        cage.getBlock().setType(Material.AIR);
        Main.plainsonestart = System.currentTimeMillis();
        BukkitRunnable countdown = new BukkitRunnable() {
            int counter = 3;

            @Override
            public void run() {
                if (counter == 0) {
                    this.cancel();
                    cage.getBlock().setType(Material.GLASS);
                } else {
                    counter--;
                }
            }
        };
        countdown.runTaskTimer(Main.instance, 0L, 20);
    }

    public static void win(String mapname, Player player) {
        long finish = System.currentTimeMillis();
        long timeElapsed = finish - Main.plainsonestart;
        int secs = (int) timeElapsed / 1000;
        int mili = (int) timeElapsed / 10;

        PlayerInventory pli1= player.getInventory();
        pli1.clear();

        pli1.setHelmet(new ItemStack(Material.AIR));
        pli1.setChestplate(new ItemStack(Material.AIR));
        pli1.setLeggings(new ItemStack(Material.AIR));
        pli1.setBoots(new ItemStack(Material.AIR));

        player.sendMessage(String.valueOf(secs) + "." + String.valueOf(mili) + " seconds!");
        Main.lootMaps.add(mapname);
        LootPracticeGame.start(mapname, player);
    }

    public static void lose(Player player, String mapname, Integer data) {
        Main.lootMaps.add(mapname);
        player.teleport(new Location(Bukkit.getWorld("world"), -657.5, 27.5, 531.5, -180, 0));
        Main.playersInLootingPractice.remove(player.getUniqueId());
        Main.playersInLootingPracticeData.remove(player.getUniqueId().toString() + ":" + mapname);
        player.getInventory().clear();

        PlayerInventory pli1= player.getInventory();
        pli1.clear();
        pli1.setItem(0, new ItemStack(Material.COMPASS, 1));

        pli1.setHelmet(new ItemStack(Material.AIR));
        pli1.setChestplate(new ItemStack(Material.AIR));
        pli1.setLeggings(new ItemStack(Material.AIR));
        pli1.setBoots(new ItemStack(Material.AIR));

        if (data == 0) {
            Title.sendTitle(player, ChatColor.BOLD + "" + ChatColor.RED + "YOU DIED!", "", 0, 1, 50);
        } else if (data == 1) {
            Title.sendTitle(player, ChatColor.BOLD + "" + ChatColor.RED + "YOU DIED!", ChatColor.YELLOW + "Get some armour to protect you!", 0, 1, 50);
        } else if (data == 2) {
            Title.sendTitle(player, ChatColor.BOLD + "" + ChatColor.RED + "YOU DIED!", ChatColor.YELLOW + "Acquire a weapon for self-defence!", 0, 1, 50);
        }
    }
}

package uk.co.ndaeasy.skywarspractice;

import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.trait.trait.Equipment;
import net.minecraft.server.v1_8_R3.Container;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Chest;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.scheduler.BukkitRunnable;
import org.mcmonkey.sentinel.SentinelTrait;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

public class SkywarsBotDuelGame {
    public static void start(String mapname, Player player) {
        Main.botQueue.remove(player.getUniqueId());
        Main.playersInBotDuels.add(player.getUniqueId());

        List<String> bigSkywarsPlayerNames = new ArrayList<>();
        bigSkywarsPlayerNames.add("RKY");
        bigSkywarsPlayerNames.add("Technoblade");
        bigSkywarsPlayerNames.add("SpecularPotato");
        bigSkywarsPlayerNames.add("Quaqq");
        bigSkywarsPlayerNames.add("Refraction");

        String npcname = bigSkywarsPlayerNames.get((int) (System.currentTimeMillis() % bigSkywarsPlayerNames.size()));
        if (mapname == "celestiaone") {
            NPC npc = CitizensAPI.getNPCRegistry().createNPC(EntityType.PLAYER, npcname);

            SentinelTrait sentinel = npc.getTrait(SentinelTrait.class);
            sentinel.setHealth(20);

            npc.getTrait(Equipment.class).set(Equipment.EquipmentSlot.HELMET, new ItemStack(Material.IRON_HELMET, 1));
            npc.getTrait(Equipment.class).set(Equipment.EquipmentSlot.CHESTPLATE, new ItemStack(Material.IRON_CHESTPLATE, 1));
            npc.getTrait(Equipment.class).set(Equipment.EquipmentSlot.LEGGINGS, new ItemStack(Material.IRON_LEGGINGS, 1));
            npc.getTrait(Equipment.class).set(Equipment.EquipmentSlot.BOOTS, new ItemStack(Material.IRON_BOOTS, 1));

            ItemStack diasword = new ItemStack(Material.DIAMOND_SWORD, 1);
            diasword.addEnchantment(Enchantment.FIRE_ASPECT, 2);
            diasword.addEnchantment(Enchantment.DAMAGE_ALL, 1);
            npc.getTrait(Equipment.class).set(Equipment.EquipmentSlot.HAND, diasword);

            PlayerInventory pli1 = player.getInventory();
            pli1.clear();

            pli1.setItem(0, diasword);
            pli1.setHelmet(new ItemStack(Material.IRON_HELMET, 1));
            pli1.setChestplate(new ItemStack(Material.IRON_CHESTPLATE, 1));
            pli1.setLeggings(new ItemStack(Material.IRON_LEGGINGS, 1));
            pli1.setBoots(new ItemStack(Material.IRON_BOOTS, 1));

            npc.spawn(new Location(Bukkit.getWorld("world"), -669.5, 35.1, 329.5));
            sentinel.addTarget("uuid:" + player.getUniqueId());

            player.teleport(new Location(Bukkit.getWorld("world"), -611.5, 35, 321.5));

            Location pchest1 = new Location(Bukkit.getWorld("world"), -635 - 1, 27, 569);
            Location pchest2 = new Location(Bukkit.getWorld("world"), -632 - 1, 27, 566);
            Location pchest3 = new Location(Bukkit.getWorld("world"), -632 - 1, 22, 567);
            Location npcchest1 = new Location(Bukkit.getWorld("world"), -635 - 1, 27, 569);
            Location npcchest2 = new Location(Bukkit.getWorld("world"), -632 - 1, 27, 566);
            Location npcchest3 = new Location(Bukkit.getWorld("world"), -632 - 1, 22, 567);

            Location player1Loc = new Location(Bukkit.getWorld("world"), -611.5, 35, 321.5);
            Location npcLoc = new Location(Bukkit.getWorld("world"), -669.5, 35.1, 329.5);

            BukkitRunnable countdown = new BukkitRunnable() {
                int counter = 10;
                @Override
                public void run() {
                    if ( counter == 0) {
                        this.cancel();
                        SkywarsBotDuelGame.gameP2(player, npc, player1Loc, pchest1, pchest2, pchest3, npcLoc, npcchest1, npcchest2, npcchest3);
                    } else {
                        Title.sendTitle(player, String.valueOf(counter), "", 0, 0, 25);
                        counter--;
                    }
                }
            };
            countdown.runTaskTimer(Main.instance, 0L, 20);
        }

    }

    public static void gameP2(Player player, NPC npc, Location player1Loc, Location pchest1, Location pchest2, Location pchest3, Location npcLoc, Location npcchest1, Location npcchest2, Location npcchest3) {
        Location cage1 = new Location(player1Loc.getWorld(), player1Loc.getX(), player1Loc.getY() - 1, player1Loc.getZ());
        Location cage2 = new Location(npcLoc.getWorld(), npcLoc.getX(), npcLoc.getY() - 1, npcLoc.getZ());

        if (pchest1.getBlock().getState() instanceof Container) {
            org.bukkit.block.Chest chest1 = (Chest) pchest1.getBlock().getState();
            Inventory chest1Inv = chest1.getInventory();
            chest1Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.IRON_SWORD, 1));
            chest1Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.IRON_CHESTPLATE, 1));
            chest1Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.STONE, 8));
            chest1Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.ARROW, 24));
        } else {
            pchest1.getBlock().setType(Material.CHEST);
            org.bukkit.block.Chest chest1 = (Chest) pchest1.getBlock().getState();
            Inventory chest1Inv = chest1.getInventory();
            chest1Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.IRON_SWORD, 1));
            chest1Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.IRON_CHESTPLATE, 1));
            chest1Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.STONE, 8));
            chest1Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.ARROW, 24));
        }


        if (pchest2.getBlock().getState() instanceof Chest) {
            org.bukkit.block.Chest chest2 = (Chest) pchest2.getBlock().getState();
            Inventory chest2Inv = chest2.getInventory();
            ItemStack diaSword = new ItemStack(Material.DIAMOND_SWORD, 1);
            diaSword.addEnchantment(Enchantment.DAMAGE_ALL, 1);
            chest2Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), diaSword);
            chest2Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.IRON_LEGGINGS, 1));
            chest2Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.WOOD, 32));
        } else {
            pchest2.getBlock().setType(Material.CHEST);
            org.bukkit.block.Chest chest2 = (Chest) pchest2.getBlock().getState();
            Inventory chest2Inv = chest2.getInventory();
            ItemStack diaSword = new ItemStack(Material.DIAMOND_SWORD, 1);
            diaSword.addEnchantment(Enchantment.DAMAGE_ALL, 1);
            chest2Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), diaSword);
            chest2Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.IRON_LEGGINGS, 1));
            chest2Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.WOOD, 32));
        }

        if (pchest3.getBlock().getState() instanceof Chest) {
            org.bukkit.block.Chest chest3 = (Chest) pchest3.getBlock().getState();
            Inventory chest3Inv = chest3.getInventory();
            chest3Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.GOLDEN_APPLE, ThreadLocalRandom.current().nextInt(1, 3 + 1)));
            chest3Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.IRON_HELMET, 1));
            chest3Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.STONE, 8));
            ItemStack bow = new ItemStack(Material.BOW, 1);
            bow.addEnchantment(Enchantment.ARROW_DAMAGE, ThreadLocalRandom.current().nextInt(1, 2 + 1));
            chest3Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), bow);
        } else {
            pchest3.getBlock().setType(Material.CHEST);
            org.bukkit.block.Chest chest3 = (Chest) pchest3.getBlock().getState();
            Inventory chest3Inv = chest3.getInventory();
            chest3Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.GOLDEN_APPLE, ThreadLocalRandom.current().nextInt(1, 3 + 1)));
            chest3Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.IRON_HELMET, 1));
            chest3Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.STONE, 8));
            ItemStack bow = new ItemStack(Material.BOW, 1);
            bow.addEnchantment(Enchantment.ARROW_DAMAGE, ThreadLocalRandom.current().nextInt(1, 2 + 1));
            chest3Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), bow);
        }

        if (npcchest1.getBlock().getState() instanceof Container) {
            org.bukkit.block.Chest chest1 = (Chest) npcchest1.getBlock().getState();
            Inventory chest1Inv = chest1.getInventory();
            chest1Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.IRON_SWORD, 1));
            chest1Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.IRON_CHESTPLATE, 1));
            chest1Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.STONE, 8));
            chest1Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.ARROW, 24));
        } else {
            npcchest1.getBlock().setType(Material.CHEST);
            org.bukkit.block.Chest chest1 = (Chest) npcchest1.getBlock().getState();
            Inventory chest1Inv = chest1.getInventory();
            chest1Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.IRON_SWORD, 1));
            chest1Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.IRON_CHESTPLATE, 1));
            chest1Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.STONE, 8));
            chest1Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.ARROW, 24));
        }


        if (npcchest2.getBlock().getState() instanceof Chest) {
            org.bukkit.block.Chest chest2 = (Chest) npcchest2.getBlock().getState();
            Inventory chest2Inv = chest2.getInventory();
            ItemStack diaSword = new ItemStack(Material.DIAMOND_SWORD, 1);
            diaSword.addEnchantment(Enchantment.DAMAGE_ALL, 1);
            chest2Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), diaSword);
            chest2Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.IRON_LEGGINGS, 1));
            chest2Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.WOOD, 32));
        } else {
            npcchest2.getBlock().setType(Material.CHEST);
            org.bukkit.block.Chest chest2 = (Chest) npcchest2.getBlock().getState();
            Inventory chest2Inv = chest2.getInventory();
            ItemStack diaSword = new ItemStack(Material.DIAMOND_SWORD, 1);
            diaSword.addEnchantment(Enchantment.DAMAGE_ALL, 1);
            chest2Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), diaSword);
            chest2Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.IRON_LEGGINGS, 1));
            chest2Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.WOOD, 32));
        }

        if (npcchest3.getBlock().getState() instanceof Chest) {
            org.bukkit.block.Chest chest3 = (Chest) npcchest3.getBlock().getState();
            Inventory chest3Inv = chest3.getInventory();
            chest3Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.GOLDEN_APPLE, ThreadLocalRandom.current().nextInt(1, 3 + 1)));
            chest3Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.IRON_HELMET, 1));
            chest3Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.STONE, 8));
            ItemStack bow = new ItemStack(Material.BOW, 1);
            bow.addEnchantment(Enchantment.ARROW_DAMAGE, ThreadLocalRandom.current().nextInt(1, 2 + 1));
            chest3Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), bow);
        } else {
            npcchest3.getBlock().setType(Material.CHEST);
            org.bukkit.block.Chest chest3 = (Chest) npcchest3.getBlock().getState();
            Inventory chest3Inv = chest3.getInventory();
            chest3Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.GOLDEN_APPLE, ThreadLocalRandom.current().nextInt(1, 3 + 1)));
            chest3Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.IRON_HELMET, 1));
            chest3Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), new ItemStack(Material.STONE, 8));
            ItemStack bow = new ItemStack(Material.BOW, 1);
            bow.addEnchantment(Enchantment.ARROW_DAMAGE, ThreadLocalRandom.current().nextInt(1, 2 + 1));
            chest3Inv.setItem(ThreadLocalRandom.current().nextInt(0, 26 + 1), bow);
        }

        cage1.getBlock().setType(Material.AIR);
        cage2.getBlock().setType(Material.AIR);
        Main.plainsonestart = System.currentTimeMillis();
        BukkitRunnable countdown = new BukkitRunnable() {
            int counter = 3;

            @Override
            public void run() {
                if (counter == 0) {
                    this.cancel();
                    cage1.getBlock().setType(Material.GLASS);
                    cage2.getBlock().setType(Material.GLASS);
                } else {
                    counter--;
                }
            }
        };
        countdown.runTaskTimer(Main.instance, 0L, 20);
    }

    public static void win(String playerUUID, String entityID, String mapname) {
        NPC npc = null;

        for (Entity e: Bukkit.getWorld("world").getEntities()) {
            if (e.getEntityId() == Integer.parseInt(entityID)) {
                npc = CitizensAPI.getNPCRegistry().getNPC(e);
                npc.destroy();
                break;
            }
        }

        Player player = Bukkit.getPlayer(UUID.fromString(playerUUID));

        Main.botMaps.add(mapname);
        Main.playersInBotDuels.remove(player.getUniqueId());
        assert npc != null;
        Main.playersInBotDuelsData.remove(player.getUniqueId().toString() + ":" + npc.getEntity().getEntityId() + ":" + mapname);

        Location spawn = new Location(Bukkit.getWorld("world"), -657.5, 27.5, 531.5, -180, 0);
        player.teleport(spawn);

        Title.sendTitle(player, ChatColor.GREEN + "You Win", "", 5, 5, 40);
    }
    public static void lose(Player player, String entityID, String mapname) {
        NPC npc = null;

        for (Entity e: Bukkit.getWorld("world").getEntities()) {
            if (e.getEntityId() == Integer.parseInt(entityID)) {
                npc = CitizensAPI.getNPCRegistry().getNPC(e);
                break;
            }
        }

        assert npc != null;
        CitizensAPI.getNPCRegistry().deregister(npc);
        npc.destroy();

        Main.botMaps.add(mapname);
        Main.playersInBotDuels.remove(player.getUniqueId());
        Main.playersInBotDuelsData.remove(player.getUniqueId().toString() + ":" + npc.getEntity().getEntityId() + ":" + mapname);

        Location spawn = new Location(Bukkit.getWorld("world"), -657.5, 27.5, 531.5, -180, 0);
        player.teleport(spawn);

        Title.sendTitle(player, ChatColor.RED + "Game Over", "", 5, 5, 40);
    }
}

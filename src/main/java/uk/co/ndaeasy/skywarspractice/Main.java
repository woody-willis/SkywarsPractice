package uk.co.ndaeasy.skywarspractice;

import com.mysql.jdbc.Connection;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.plugin.java.JavaPlugin;
import uk.co.ndaeasy.skywarspractice.monetization.Listener;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.*;
import java.util.logging.Level;

public class Main extends JavaPlugin {

    public static Main instance;

    public static Connection conn;

    static {
        try {
            conn = (Connection) DriverManager.getConnection(
                    "jdbc:mysql://www.ndaeasy.co.uk:3306/skywarspractice",
                    "root",
                    "W0ody0Wi11is" );
        } catch (SQLException e) {
            Bukkit.getLogger().info(Arrays.toString(e.getStackTrace()));
        }
    }

    public static Location spawn = new Location(Bukkit.getWorld("world"), -657.5, 27.5, 531.5, -180, 0);

    public static long plainsonestart = System.currentTimeMillis();

    public static List<UUID> pearlQueue = new ArrayList<>();
    public static List<String> pearlMaps = new ArrayList<>();
    public static List<UUID> playersInPearlFight = new ArrayList<>();
    public static List<String> playersInPearlFightData = new ArrayList<>();

    public static List<UUID> lootQueue = new ArrayList<>();
    public static List<String> lootMaps = new ArrayList<>();
    public static List<UUID> playersInLootingPractice = new ArrayList<>();
    public static List<String> playersInLootingPracticeData = new ArrayList<>();

    public static List<UUID> botQueue = new ArrayList<>();
    public static List<String> botMaps = new ArrayList<>();
    public static List<UUID> playersInBotDuels = new ArrayList<>();
    public static List<String> playersInBotDuelsData = new ArrayList<>();

    @Override
    public void onEnable() {
        instance = this;

        pearlMaps.add("endone");
        pearlMaps.add("endtwo");
        pearlMaps.add("endthree");
        pearlMaps.add("endfour");
        pearlMaps.add("endfive");

        lootMaps.add("plainsone");
        lootMaps.add("plainstwo");
        lootMaps.add("plainsthree");
        lootMaps.add("plainsfour");

        botMaps.add("PLACEHOLDER");

        this.getCommand("pearlfight").setExecutor(new PearlFight());
        this.getCommand("viewpearlqueue").setExecutor(new PearlFight());
        this.getCommand("leavepearlqueue").setExecutor(new PearlFight());

        this.getCommand("botduel").setExecutor(new SkywarsBotDuel());
        this.getCommand("viewbotqueue").setExecutor(new SkywarsBotDuel());
        this.getCommand("leavebotqueue").setExecutor(new SkywarsBotDuel());

        this.getCommand("lootpractice").setExecutor(new LootPractice());
        this.getCommand("viewlootqueue").setExecutor(new LootPractice());
        this.getCommand("leavelootqueue").setExecutor(new LootPractice());
        this.getCommand("lootpracticewin").setExecutor(new LootPracticeWin());

        this.getCommand("hub").setExecutor(new Spawn());
        this.getCommand("spawn").setExecutor(new Spawn());
        this.getCommand("lobby").setExecutor(new Spawn());

        this.getCommand("l").setExecutor(new LeaveCommand());
        this.getCommand("leave").setExecutor(new LeaveCommand());

        this.getCommand("discord").setExecutor(new DiscordCommand());


        Bukkit.getServer().getPluginManager().registerEvents(new OnPlayerMove(), Main.instance);
        Bukkit.getServer().getPluginManager().registerEvents(new OnPlayerJoin(), Main.instance);
        Bukkit.getServer().getPluginManager().registerEvents(new OnPlayerDeath(), Main.instance);
        Bukkit.getServer().getPluginManager().registerEvents(new OnPlayerLeave(), Main.instance);
        Bukkit.getServer().getPluginManager().registerEvents(new OnBlockPlace(), Main.instance);
        Bukkit.getServer().getPluginManager().registerEvents(new OnPlayerUse(), Main.instance);
        Bukkit.getServer().getPluginManager().registerEvents(new FallDamageListener(), Main.instance);
        Bukkit.getServer().getPluginManager().registerEvents(new NavigationMenu(), Main.instance);

        if(getServer().getPluginManager().getPlugin("Citizens") == null || !getServer().getPluginManager().getPlugin("Citizens").isEnabled()) {
            getLogger().log(Level.SEVERE, "Citizens 2.0 not found or not enabled");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        Listener api = new Listener();

        getLogger().info("Skywars Practice enabled!");}
    @Override
    public void onDisable() {
        getLogger().info("Skywars Practice disabled!");
    }

}

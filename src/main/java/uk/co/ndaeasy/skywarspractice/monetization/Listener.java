package uk.co.ndaeasy.skywarspractice.monetization;

import org.bukkit.Bukkit;

import static spark.Spark.*;

public class Listener {
    public static void main(String[] args) {
        port(2959);
        initExceptionHandler((e) -> Bukkit.getLogger().info("Error starting API."));

        get("/hello/:name", (request, response) -> {
            return "Hello: " + request.params(":name");
        });
    }
}

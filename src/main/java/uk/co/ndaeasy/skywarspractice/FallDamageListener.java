package uk.co.ndaeasy.skywarspractice;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;

public class FallDamageListener implements Listener {

    @EventHandler
    public void NoPearlDamage(PlayerTeleportEvent event){
        Player p = event.getPlayer();
        //if(plugin.getPlayerClass(p) == Class.ANIMAL_SPIRIT){
        //if(plugin.getPlayerSpirit(p) == Spirit.ENDERMAN){
        if(event.getCause() == TeleportCause.ENDER_PEARL){
            event.setCancelled(true);
            p.teleport(event.getTo());
        }
        //}
        //}
    }
}
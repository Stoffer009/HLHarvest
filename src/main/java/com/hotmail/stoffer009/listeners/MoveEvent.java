package com.hotmail.stoffer009.listeners;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

public class MoveEvent implements Listener {
    private OnHeadClick headClick;

    public MoveEvent(OnHeadClick headClick) {
        this.headClick = headClick;
    }

    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();
        Location location = player.getLocation();
        if (event.getFrom().getBlockX() != event.getTo().getBlockX() || event.getFrom().getBlockY() != event.getTo().getBlockY() || event.getFrom().getBlockZ() != event.getTo().getBlockZ()) {
            if (headClick.contains(player.getUniqueId())) {
                headClick.remove(player.getUniqueId());
                player.sendMessage("§cDu bevægede dig, så du fik ikke din belønning");
            }
        }


    }
}

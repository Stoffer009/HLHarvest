package com.hotmail.stoffer009.listeners;

import com.hotmail.stoffer009.gui.Npcgui;
import net.citizensnpcs.api.event.NPCRightClickEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class NpcRightClick implements Listener {
    private Npcgui npcgui;
    public NpcRightClick(Npcgui npcgui) {
        this.npcgui = npcgui;
    }
    @EventHandler
    public void onNpcRightClick(NPCRightClickEvent event){
        Player player = event.getClicker();
        if(event.getNPC().getFullName().equals("§7Gardner Kaj")){
            npcgui.create(player);
        }
    }
}


package com.hotmail.stoffer009;

import com.hotmail.stoffer009.gui.Npcgui;
import com.hotmail.stoffer009.listeners.MoveEvent;
import com.hotmail.stoffer009.listeners.NpcRightClick;
import com.hotmail.stoffer009.listeners.OnHeadClick;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class HLHarvest extends JavaPlugin {
    public Economy econ = null;

    public static HLHarvest instance;
    public void onEnable() {

        instance = this;
        setupEconomy();
        OnHeadClick onHeadClick = new OnHeadClick(this);
        Bukkit.getPluginManager().registerEvents(onHeadClick,this);
        MoveEvent moveEvent = new MoveEvent(onHeadClick);
        Bukkit.getPluginManager().registerEvents(moveEvent,this);
        Npcgui npcgui = new Npcgui(econ);
        Bukkit.getPluginManager().registerEvents(npcgui, this);
        NpcRightClick npcRightClick = new NpcRightClick(npcgui);
        Bukkit.getPluginManager().registerEvents(npcRightClick, this);


    }
    public void onDisable() {

    }
    private boolean setupEconomy() {
        if (getServer().getPluginManager().getPlugin("Vault") == null) {
            return false;
        }
        RegisteredServiceProvider<Economy> rsp = getServer().getServicesManager().getRegistration(Economy.class);
        if (rsp == null) {
            return false;
        }
        econ = rsp.getProvider();
        return econ != null;
    }

}

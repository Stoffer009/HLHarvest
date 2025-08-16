package com.hotmail.stoffer009.gui;

import me.arcaniax.hdb.enums.EconomyEnum;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class Npcgui implements Listener {
    private Economy economy;

    public Npcgui(Economy economy) {
        this.economy = economy;
    }

    public void create(Player player){
        Inventory inventory = Bukkit.createInventory(null, 27, "§aGardner Kaj");
        ItemStack havesaks = new ItemStack(Material.SHEARS);
        ItemMeta havesaksmeta = havesaks.getItemMeta();
        havesaksmeta.setDisplayName("§2Have Saks");
        List<String> lore = new ArrayList<>();
        lore.add("§7Koster §a2500$");
        lore.add("§2Have Saksen §7bruges til at.");
        lore.add("§7Plukke æbler i udeområdet.");
        havesaksmeta.setLore(lore);
        havesaks.setItemMeta(havesaksmeta);
        inventory.setItem(13, havesaks);
        fillempty(inventory);
        player.openInventory(inventory);

    }
    public void fillempty(Inventory inventory) {
        ItemStack filler = new ItemStack(Material.LIME_STAINED_GLASS_PANE, 1);
        for(ItemStack item : inventory.getContents()){
            if(item == null){
                inventory.setItem(inventory.firstEmpty(), filler);
            }
        }
    }
    @EventHandler
    public void onInventoryClick(InventoryClickEvent event){
        if(!(event.getWhoClicked() instanceof Player)) {
            return;
        }
        if(event.getClickedInventory() == null){
            return;
        }
        if(event.getCurrentItem() == null) {
            return;
        }
        if(event.getView().getTitle().equals("§aGardner Kaj")) {
            event.setCancelled(true);
            event.setResult(Event.Result.DENY);
            int clickedslot = event.getRawSlot();
            Player player = (Player) event.getWhoClicked();
            if(clickedslot == 13) {
                if(!economy.has(player, 2500)) {
                    player.sendMessage("§7Du Mangler penge");
                    return;
                }
                economy.withdrawPlayer(player, 2500);
                ItemStack itemStack = new ItemStack(Material.SHEARS);
                ItemMeta meta = itemStack.getItemMeta();
                meta.setDisplayName("§2Have Saks");
                List<String> lore = new ArrayList<>();
                lore.add("§7Du kan bruge din §2Have Saks§7.");
                lore.add("§7Til at høste æbler i udeområdet!");
                meta.setLore(lore);
                itemStack.setItemMeta(meta);
                player.getInventory().addItem(itemStack);
                player.sendMessage("§7Du har nu købt en §2Have Saks§7 for §a2500$");

            }
        }

    }
}

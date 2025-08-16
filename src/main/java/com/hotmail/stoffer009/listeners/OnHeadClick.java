package com.hotmail.stoffer009.listeners;

import com.gmail.markushygedombrowski.HLUtils;
import com.gmail.markushygedombrowski.utils.Utils;
import com.hotmail.stoffer009.HLHarvest;
import me.arcaniax.hdb.api.HeadDatabaseAPI;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;


import java.util.*;


public class OnHeadClick implements Listener {
    private HLHarvest hlHarvest;
    private final HeadDatabaseAPI api = new HeadDatabaseAPI();
    private List<UUID> playerList = new ArrayList<>();
    public OnHeadClick(HLHarvest hlHarvest) {
        this.hlHarvest = hlHarvest;
    }

    @EventHandler
    public void onHeadClick(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_AIR && event.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        if (event.getClickedBlock() == null) {
            return;
        }

        Block clickedblock = event.getClickedBlock();
        Player player = event.getPlayer();

        if(api.getBlockID(clickedblock) == null) {
            return;
        }
        if (!(api.getBlockID(clickedblock).equals("4570"))) {
            return;
        }

        ItemStack item = player.getItemInHand();
        if(!item.getType().equals(Material.SHEARS)){
            return;
        }
        if(!item.hasItemMeta()){
            return;
        }
        if(!item.getItemMeta().getDisplayName().equals("§2Have Saks")) {
            return;
        }

        if(playerList.contains(player.getUniqueId())) {
            player.sendMessage("§7Du kan ikke høste mere end 1 æble afgangen");
            return;
        }
        if(Utils.procent(10)){
            player.setItemInHand(null);
            player.playSound(player.getLocation(), Sound.BLOCK_ANVIL_BREAK, 10, 2);
            player.sendMessage("§cDit værktøj gik i stykker");

        }
        playerList.add(player.getUniqueId());
        String squares = "⬛⬛⬛⬛⬛⬛⬛⬛⬛⬛";
        int[] c = {0};
        BukkitTask[] task = new BukkitTask[1];
        task[0] = Bukkit.getScheduler().runTaskTimer(hlHarvest, () -> {
            if (c[0] > 10) {
                player.getInventory().addItem(new ItemStack(Material.APPLE));
                if(Utils.procent(10)){
                    ItemStack head = api.getItemHead("65522");
                    head.addUnsafeEnchantment(Enchantment.EFFICIENCY, 1);
                    ItemMeta meta = head.getItemMeta();
                    if (meta != null) {
                        meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
                        head.setItemMeta(meta);
                    }
                    player.getInventory().addItem(head);
                }
                playerList.remove(player.getUniqueId());
                task[0].cancel();
            } else {
                if(!playerList.contains(player.getUniqueId())){
                    task[0].cancel();
                    return;
                }
                String message = "§aHøster æble §2" + squares.substring(0, c[0]) + "§c" + squares.substring(c[0]);
                Utils.sendActionbar(player, message);
                c[0] = c[0] + 1;
            }
        }, 0L, 10L);

        player.sendMessage("§7Du høster nu et æble.");

    }
    public List<UUID> getPlayerList() {
        return playerList;
    }
    public boolean contains(UUID uuid){
        return playerList.contains(uuid);
    }
    public void remove(UUID uuid) {
        playerList.remove(uuid);
    }

}

package org.zachary.prisonevolvedtrading;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import org.zachary.prisonevolvedtrading.Commands.TradeCommand;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TradesCreationListener implements Listener {

    private static String color(String string) {
        return ChatColor.translateAlternateColorCodes('&', string);
    }
    TradesCreationHandler tradesCreationHandler = new TradesCreationHandler();

    public String tradeWindowName;


    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        Player player = (Player) event.getWhoClicked();
        Inventory inventory = event.getInventory();
        String inventoryTitle = event.getView().getTitle();
        //get the item that the player
        ItemStack clickedItem = event.getCurrentItem();
        int slot = event.getSlot();

        System.out.println(event.getInventory().getType());


        if (inventoryTitle.equals(TradesCreationHandler.getStoredInventoryTitle())) {
            if (slot == 11 || slot == 12 || slot == 14 || slot == 22) {

                if (slot == 22) {
                    event.setCancelled(true);

                    List<ItemStack> tradeItems = new ArrayList<ItemStack>();
                    //check if the item is null and if it is null turn it into material air
                    if (inventory.getItem(11) == null) {
                        ItemStack air = new ItemStack(Material.AIR);
                        tradeItems.add(air);
                    } else {
                        tradeItems.add(inventory.getItem(11));
                    }

                    if (inventory.getItem(12) == null) {
                        ItemStack air = new ItemStack(Material.AIR);
                        tradeItems.add(air);
                    } else {
                        tradeItems.add(inventory.getItem(12));
                    }

                    tradesCreationHandler.saveItemToConfig(player, inventoryTitle, tradeItems, inventory.getItem(14));

                    // make sure that both the item in slot 11 and 12 are not null and that the item in slot 14 is not null
                    if (inventory.getItem(11) == null && inventory.getItem(12) == null) {
                        player.sendMessage(color(PrisonEvolvedTrading.prefix + "&cPlease add an item to one of the trading slots!"));
                        return;
                    }
                    if (inventory.getItem(14) == null) {
                        player.sendMessage(color(PrisonEvolvedTrading.prefix +"&cPlease add an item to the receiving slot!"));
                        return;
                    }

                    player.sendMessage(color(PrisonEvolvedTrading.prefix + "&aYou have successfully saved the trade!"));
                    player.closeInventory();
                    return;
                }
                return;
            }

            if (TradesCreationHandler.getinventoryFillList().contains(clickedItem))
                event.setCancelled(true);


        }
    }
}

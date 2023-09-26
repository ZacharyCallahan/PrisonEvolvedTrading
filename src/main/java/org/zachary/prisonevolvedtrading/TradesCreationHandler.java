package org.zachary.prisonevolvedtrading;

import net.citizensnpcs.npc.ai.speech.Chat;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class TradesCreationHandler {
    private static String color(String string) {
        return ChatColor.translateAlternateColorCodes('&', string);
    }
    PrisonEvolvedTrading plugin = PrisonEvolvedTrading.getPlugin(PrisonEvolvedTrading.class);

    private static ArrayList<ItemStack> inventoryFillList = new ArrayList<ItemStack>();
    private static String storedInventoryTitle;

    public void openTradeWindow(Player player, String tradeWindowName) {
        Inventory tradeWindow = Bukkit.createInventory(player, 27, tradeWindowName);

        ItemStack glassPane = new ItemStack(Material.LIGHT_BLUE_STAINED_GLASS_PANE);
        for (int slot : new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 13, 15, 16, 17, 18, 19, 20, 21, 23, 24, 25, 26}) {
            ItemStack blueGlassPane = new ItemStack(Material.LIGHT_BLUE_STAINED_GLASS_PANE);
            // give the item enchantments and hide them
            blueGlassPane.addUnsafeEnchantment(Enchantment.DURABILITY, 1);
            ItemMeta meta = blueGlassPane.getItemMeta();
            meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);

            tradeWindow.setItem(slot, blueGlassPane);
            setinventoryFillList(blueGlassPane);

        }

        ItemStack confirmItem = new ItemStack(Material.LIME_DYE);

        ItemMeta confirmItemMeta = confirmItem.getItemMeta();
        confirmItemMeta.setDisplayName(color("&a&lSave"));
        List<String> confirmItemLore = new ArrayList<>();
        confirmItemLore.add(color(""));
        confirmItemLore.add(color("&7Click to save the trade!"));
        confirmItemLore.add(color("&7You can add more trades later by"));
        confirmItemLore.add(color("&7using the command &a/trade create <tradeWindowName>"));
        confirmItemMeta.setLore(confirmItemLore);
        confirmItem.setItemMeta(confirmItemMeta);

        tradeWindow.setItem(22, confirmItem);

        setinventoryFillList(confirmItem);
        player.openInventory(tradeWindow);
    }




    public void saveItemToConfig(Player player, String tradeWindowName, List<ItemStack> tradeItems, ItemStack boughtItem) {
        File configFile = new File(plugin.getDataFolder(), tradeWindowName + ".yml");
        FileConfiguration config = YamlConfiguration.loadConfiguration(configFile);

        // Find the next available trade number (1, 2, 3, ...)
        int nextTradeNumber = 1;
        while (config.isConfigurationSection(String.valueOf(nextTradeNumber))) {
            nextTradeNumber++;
        }

        // Create a new trade section
        ConfigurationSection tradeSection = config.createSection(String.valueOf(nextTradeNumber));

        // Save trade items
        for (int i = 0; i < tradeItems.size(); i++) {
            tradeSection.set("tradeItem" + (i + 1), tradeItems.get(i));
        }

        // Save the bought item
        tradeSection.set("boughtItem", boughtItem);

        try {
            config.save(configFile);

        } catch (IOException e) {
            e.printStackTrace();
            player.sendMessage(color(PrisonEvolvedTrading.prefix + "&cAn error occurred while saving the trade!"));
        }
    }


    public List<List<ItemStack>> getAllItemsFromConfig(Player player, String tradeWindowName) {
        File configFile = new File(plugin.getDataFolder(), tradeWindowName + ".yml");
        FileConfiguration config = YamlConfiguration.loadConfiguration(configFile);
        if (!configFile.exists()) {
            player.sendMessage("The configuration file does not exist.");
            return new ArrayList<>();
        }

        List<List<ItemStack>> allTradeItems = new ArrayList<>();

        // Iterate through all trade sections (1, 2, 3, etc.)
        for (String tradeSectionKey : config.getKeys(false)) {
            ConfigurationSection tradeSection = config.getConfigurationSection(tradeSectionKey);

            // Retrieve trade items for each trade section
            List<ItemStack> tradeItems = new ArrayList<>();
            for (int i = 1; tradeSection.isItemStack("tradeItem" + i); i++) {
                tradeItems.add(tradeSection.getItemStack("tradeItem" + i));
            }

            // Retrieve the bought item for each trade section
            ItemStack boughtItem = tradeSection.getItemStack("boughtItem");

            // Combine trade items and bought item into a single list for each trade section
            List<ItemStack> items = new ArrayList<>(tradeItems);
            items.add(boughtItem);

            // Add the list of items for this trade section to the result list
            allTradeItems.add(items);
        }

        return allTradeItems;
    }

    public static void saveInventoryTitle(String title) {
        // Store the inventory title in a field or shared data structure
        storedInventoryTitle = title;
    }

    public static String getStoredInventoryTitle() {
        // Access the stored inventory title from other parts of your code
        return storedInventoryTitle;
    }

    private static void setinventoryFillList(ItemStack item) {
        inventoryFillList.add(item);
    }

    public static ArrayList<ItemStack> getinventoryFillList() {
        return inventoryFillList;
    }


}

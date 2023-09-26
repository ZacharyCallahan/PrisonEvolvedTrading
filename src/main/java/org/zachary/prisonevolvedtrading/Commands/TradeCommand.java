
package org.zachary.prisonevolvedtrading.Commands;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.zachary.prisonevolvedtrading.MerchantHandler;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Bukkit;
import org.zachary.prisonevolvedtrading.PrisonEvolvedTrading;
import org.zachary.prisonevolvedtrading.TradesCreationHandler;
import org.zachary.prisonevolvedtrading.TradesCreationListener;

public class TradeCommand implements CommandExecutor {
    private static String color(String string) {
        return ChatColor.translateAlternateColorCodes('&', string);
    }
    MerchantHandler merchantHandler = new MerchantHandler();
    TradesCreationHandler tradesCreationHandler = new TradesCreationHandler();

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (cmd.getName().equalsIgnoreCase("trade")) {
            if (sender instanceof Player) {
                Player player = (Player) sender;
                if (args.length == 0 ) {
                    player.sendMessage(color(PrisonEvolvedTrading.prefix + "&cWrong usage! Please use /trade create <name>"));
                    return true;
                }
                if (args.length == 1) {
                    player.sendMessage(color(PrisonEvolvedTrading.prefix + "&cPlease enter a trade window name!"));
                    return true;
                }
                if (args[0].equalsIgnoreCase("create")) {
                    //create a new inventory
                    //when the player adds an item to slot 2 that is the item they are trading
                    //when the players adds a item to slot 4 that is the item they are receiving
                    //these items will be saved in a config file and will be loaded when the player opens the trade window
                    //args[1] will be the name of the trade window and the name of the saved config file

                    TradesCreationHandler.saveInventoryTitle(args[1]);
                    tradesCreationHandler.openTradeWindow(player, args[1]);
                } else {
                    List<List<ItemStack>> loadedRecipes = tradesCreationHandler.getAllItemsFromConfig(player, args[0]);

                    System.out.println(loadedRecipes.toString());

                    List<ItemStack[]> recipes = new ArrayList<>();
// Loop through the loaded recipes and add them to the recipes list
                    for (int i = 0; i < loadedRecipes.size(); i++) {
                        List<ItemStack> tradeItems = loadedRecipes.get(i);

                        // Convert the trade items into an array
                        ItemStack[] recipeArray = new ItemStack[tradeItems.size()];
                        tradeItems.toArray(recipeArray);
                        System.out.println(loadedRecipes.toString());
                        recipes.add(recipeArray);
                    }

                    merchantHandler.openTradeWindow("Test", recipes, player);
                }


            }
        }
        return true;
    }
}

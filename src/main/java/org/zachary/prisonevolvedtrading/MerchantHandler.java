package org.zachary.prisonevolvedtrading;

import org.bukkit.Bukkit;
import org.bukkit.Statistic;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Merchant;
import org.bukkit.inventory.MerchantRecipe;

import java.util.ArrayList;
import java.util.List;

public class MerchantHandler {
    private MerchantRecipe createMerchantRecipe(ItemStack buyItem1, ItemStack buyItem2, ItemStack sellingItem) {
        MerchantRecipe recipe = new MerchantRecipe(sellingItem, 10000); // no max-uses limit
        recipe.setExperienceReward(false); // no experience rewards
        recipe.addIngredient(buyItem1);
        recipe.addIngredient(buyItem2);

        return recipe;
    }

    public boolean openTradeWindow(String title, List<ItemStack[]> recipes, Player player) {
        // create empty merchant:
        Merchant merchant = Bukkit.createMerchant(title);

        // create list of merchant recipes:
        List<MerchantRecipe> merchantRecipes = new ArrayList<MerchantRecipe>();
        for (ItemStack[] recipe : recipes) {
            // skip invalid recipes:
            if (recipe == null || recipe.length != 3 ) {
                continue;
            }

            // create and add merchant recipe:
            merchantRecipes.add(this.createMerchantRecipe(recipe[0], recipe[1], recipe[2]));
        }

        // set merchant's recipes:
        merchant.setRecipes(merchantRecipes);

        // increase 'talked-to-villager' statistic:
        player.incrementStatistic(Statistic.TALKED_TO_VILLAGER);

        // open merchant:
        return player.openMerchant(merchant, true) != null;
    }
}

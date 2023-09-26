package org.zachary.prisonevolvedtrading;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;
import org.zachary.prisonevolvedtrading.Commands.TradeCommand;

public final class PrisonEvolvedTrading extends JavaPlugin {
    private static String color(String string) {
        return ChatColor.translateAlternateColorCodes('&', string);
    }
    public static String prefix = "&8[&6Prison&bEvolved&7-&aTrading&8]&r ";
    @Override
    public void onEnable() {
        getLogger().info("PrisonEvolvedTrader has been enabled!");

        Bukkit.getPluginCommand("trade").setExecutor(new TradeCommand());
        Bukkit.getPluginManager().registerEvents(new TradesCreationListener(), this);

    }

    public void onDisable() {
        // Plugin shutdown logic
    }



    //make a command to open the trade window

}

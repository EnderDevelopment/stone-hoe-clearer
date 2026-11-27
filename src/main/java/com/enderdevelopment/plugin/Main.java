package com.enderdevelopment.plugin;

import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new GrassRemoverListener(), this);
        getCommand("grassremover").setExecutor(new GrassRemoverCommand());
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}

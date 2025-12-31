package me.mods.darkEntity.config;

import lombok.Getter;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.Plugin;

public class Config {
    private final Plugin plugin;
    @Getter private String gameName = null;

    public Config(Plugin plugin){
        this.plugin = plugin;
    }

    public void loadConfig(){
        plugin.saveDefaultConfig();
        FileConfiguration config = plugin.getConfig();

        gameName = config.getString("game-name", "ВВЕДИТЕ НАЗВАНИЕ РЕЖИМА В КОНФИГЕ");
    }
}
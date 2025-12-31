package me.mods.darkEntity;

import me.mods.darkEntity.command.EntityCommand;
import me.mods.darkEntity.config.Config;
import me.mods.darkEntity.listener.EntityListener;
import me.mods.darkEntity.webhook.WebhookManager;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import static ru.civworld.darkAPI.DarkAPI.*;

public final class DarkEntity extends JavaPlugin {
    @Override
    public void onEnable() {
        registerPlugin(this, "<gray>[<gold>Entity<gray>] <white>");

        WebhookManager webhookManager;
        try {
            webhookManager = new WebhookManager("https://discord.com/api/webhooks/1452329351872909473/BBYRBLbp4U11Ed2-inHLt91Gmq3s8RUYZa4RBDiu0JUXWHTpSGrApRv350elTf0MEG_g");
        } catch (Exception e) {
            error("Неверная ссылка на WebhookManager!");
            error("Error - " + e.getMessage());
            return;
        }

        Config config = new Config(this);
        config.loadConfig();

        Bukkit.getPluginManager().registerEvents(new EntityListener(webhookManager, config, this), this);

        setCommand("de", new EntityCommand());

        log("DarkEntity is enabled.");
    }

    @Override
    public void onDisable() {
        log("DarkEntity is disabled.");
    }
}
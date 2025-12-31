package me.mods.darkEntity.listener;

import me.mods.darkEntity.config.Config;
import me.mods.darkEntity.webhook.WebhookManager;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntitySpawnEvent;
import org.bukkit.plugin.Plugin;

import java.util.HashMap;

public class EntityListener implements Listener {
    private final WebhookManager webhookManager;
    private final Config config;
    private final HashMap<Chunk, Integer> notifiedChunks = new HashMap<>();

    public EntityListener(WebhookManager webhookManager, Config config, Plugin plugin) {
        this.webhookManager = webhookManager;
        this.config = config;

        Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            for(Chunk chunk : notifiedChunks.keySet()){
                int timer = notifiedChunks.get(chunk);
                if(timer <= 0){
                    notifiedChunks.remove(chunk);
                } else {
                    notifiedChunks.put(chunk, timer - 1);
                }
            }
        }, 20 * 2L, 20 * 2L);
    }

    @EventHandler
    public void onSpawnEntity(EntitySpawnEvent event){
        int armorStands = 0;
        int items = 0;
        int mobs = 0;

        if(notifiedChunks.containsKey(event.getEntity().getChunk())) return;

        for (Entity entity : event.getEntity().getChunk().getEntities()) {
            switch (entity.getType()) {
                case ARMOR_STAND -> armorStands++;
                case DROPPED_ITEM -> items++;
                case ZOMBIE, SKELETON, CREEPER, SPIDER, ENDERMAN -> mobs++;
            }
        }

        int total = armorStands + items + mobs;

        if(total < 75) return;

        notifiedChunks.put(event.getEntity().getChunk(), 30);

        int colorLevel;

        if(total >= 250)      colorLevel = 10;
        else if(total >= 210) colorLevel = 9;
        else if(total >= 180) colorLevel = 8;
        else if(total >= 150) colorLevel = 7;
        else if(total >= 130) colorLevel = 6;
        else if(total >= 110) colorLevel = 5;
        else if(total >= 90)  colorLevel = 4;
        else if(total >= 70)  colorLevel = 3;
        else if(total >= 50)  colorLevel = 2;
        else                  colorLevel = 1;

        Entity entity = event.getEntity();
        Location location = event.getLocation();

        webhookManager.sendWebhook(
                "World Entity Monitor [" + config.getGameName() + "]",
                "ArmorStands: " + armorStands + "\nItems: " + items + "\nMobs: " + mobs + "\nTotal: " + total +
                        "\nCoordinates: X=" + (int)location.getX() +
                        " Y=" + (int)location.getY() +
                        " Z=" + (int)location.getZ() +
                        "\nWorld: " + entity.getWorld().getName() +
                        "\nSpawned Entity: " + entity.getType().name() +
                        "\nTPS: " + String.format("%.2f", entity.getServer().getTPS()[0]) +
                        "\nOnline: " + entity.getServer().getOnlinePlayers().size(),
                colorLevel
        );
    }
}
package me.smp.perf;

import org.bukkit.Chunk;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.CreatureSpawnEvent;

import java.util.EnumMap;
import java.util.Map;

/** Stops "mob farm" style lag by capping how many of the same mob can pile up in one chunk. */
final class MobCap implements Listener {
    private final Main plugin;

    MobCap(Main plugin) {
        this.plugin = plugin;
    }

    @EventHandler(ignoreCancelled = true)
    public void onSpawn(CreatureSpawnEvent e) {
        int cap = plugin.getConfig().getInt("mob-cap-per-chunk", 16);
        if (cap <= 0 || e.getEntity() instanceof Player) return;
        EntityType type = e.getEntityType();
        Chunk c = e.getLocation().getChunk();
        int count = 0;
        for (Entity ent : c.getEntities()) {
            if (ent.getType() == type && ent instanceof LivingEntity && !(ent instanceof Player)) count++;
        }
        if (count >= cap) e.setCancelled(true);
    }
}

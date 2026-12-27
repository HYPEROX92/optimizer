package me.smp.perf;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ItemSpawnEvent;

/** Vanilla despawns dropped items at 6000 ticks; this just warns nearby players shortly before that happens. */
final class DespawnWarning implements Listener {
    private final Main plugin;

    DespawnWarning(Main plugin) {
        this.plugin = plugin;
    }

    @EventHandler(ignoreCancelled = true)
    public void onDrop(ItemSpawnEvent e) {
        if (!plugin.getConfig().getBoolean("item-despawn-warning.enabled", true)) return;
        int warnBefore = plugin.getConfig().getInt("item-despawn-warning.warn-seconds-before", 30);
        long delay = 6000L - warnBefore * 20L;
        if (delay <= 0) return;
        Item item = e.getEntity();
        plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
            if (!item.isValid()) return;
            for (Player p : item.getLocation().getNearbyPlayers(16)) {
                p.sendMessage(Component.text("Items nearby will despawn in " + warnBefore + "s!", NamedTextColor.GOLD));
            }
        }, delay);
    }
}

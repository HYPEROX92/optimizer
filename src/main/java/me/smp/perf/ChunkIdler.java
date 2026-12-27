package me.smp.perf;

import org.bukkit.Chunk;
import org.bukkit.World;

/** Lets generated chunks with nobody nearby unload sooner, instead of sitting ticked in memory. */
final class ChunkIdler {
    private final Main plugin;

    ChunkIdler(Main plugin) {
        this.plugin = plugin;
    }

    void run() {
        int after = plugin.getConfig().getInt("unload-after-seconds", 20);
        if (after <= 0) return;
        for (World w : plugin.getServer().getWorlds()) {
            for (Chunk c : w.getLoadedChunks()) {
                if (!c.isForceLoaded() && c.getPlayerChunkTickets().isEmpty() && w.getPlayers().stream()
                        .noneMatch(p -> p.getLocation().getChunk().equals(c))) {
                    c.unload(true);
                }
            }
        }
    }
}

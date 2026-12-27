package me.smp.perf;

import org.bukkit.Bukkit;
import org.bukkit.World;

/** Temporarily lowers view/simulation distance while the main thread is struggling. */
final class AutoViewDistance {
    private final Main plugin;
    private boolean lowered;

    AutoViewDistance(Main plugin) {
        this.plugin = plugin;
    }

    boolean lowered() {
        return lowered;
    }

    void tick() {
        if (!plugin.getConfig().getBoolean("auto-view-distance.enabled", true)) return;
        double mspt = Bukkit.getAverageTickTime();
        double trigger = plugin.getConfig().getDouble("auto-view-distance.mspt-trigger", 45.0);
        double recover = plugin.getConfig().getDouble("auto-view-distance.mspt-recover", 30.0);

        if (!lowered && mspt > trigger) {
            apply("low-view-distance", "low-simulation-distance");
            lowered = true;
            Bukkit.getConsoleSender().sendMessage("[HXPerf] Server is struggling (" + String.format("%.1f", mspt)
                    + "ms/tick) — lowering view distance until it recovers.");
        } else if (lowered && mspt < recover) {
            apply("normal-view-distance", "normal-simulation-distance");
            lowered = false;
            Bukkit.getConsoleSender().sendMessage("[HXPerf] Server recovered — view distance restored.");
        }
    }

    private void apply(String viewKey, String simKey) {
        int view = plugin.getConfig().getInt("auto-view-distance." + viewKey, 10);
        int sim = plugin.getConfig().getInt("auto-view-distance." + simKey, 8);
        for (World w : Bukkit.getWorlds()) {
            w.setViewDistance(view);
            w.setSimulationDistance(sim);
        }
    }
}

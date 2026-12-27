package me.smp.perf;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {
    @Override
    public void onEnable() {
        saveDefaultConfig();
        AutoViewDistance avd = new AutoViewDistance(this);
        ItemMerger merger = new ItemMerger(this);
        MobCap mobCap = new MobCap(this);
        ChunkIdler idler = new ChunkIdler(this);
        Health health = new Health(this, avd);

        Bukkit.getPluginManager().registerEvents(mobCap, this);
        Bukkit.getPluginManager().registerEvents(new DespawnWarning(this), this);

        Bukkit.getScheduler().runTaskTimer(this, avd::tick, 20L, 20L);
        Bukkit.getScheduler().runTaskTimer(this, merger::run,
                getConfig().getLong("item-merging.interval-seconds", 5) * 20L,
                getConfig().getLong("item-merging.interval-seconds", 5) * 20L);
        Bukkit.getScheduler().runTaskTimer(this, idler::run, 200L, 200L);

        getLifecycleManager().registerEventHandler(
                io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents.COMMANDS, event ->
                        event.registrar().register("health", "Server performance", new HealthCommand(health)));
    }
}

package me.smp.perf;

import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.Bukkit;

import java.lang.management.ManagementFactory;

/** /health: a quick readout, no extra background cost since it only reads numbers Paper already tracks. */
final class Health {
    private static final TextColor ACCENT = TextColor.color(0x7DD3FC);

    private final AutoViewDistance avd;

    Health(me.smp.perf.Main plugin, AutoViewDistance avd) {
        this.avd = avd;
    }

    void send(Audience to) {
        double[] tps = Bukkit.getTPS();
        double mspt = Bukkit.getAverageTickTime();
        Runtime rt = Runtime.getRuntime();
        long usedMb = (rt.totalMemory() - rt.freeMemory()) / 1_048_576;
        long maxMb = rt.maxMemory() / 1_048_576;
        double load = ManagementFactory.getOperatingSystemMXBean().getSystemLoadAverage();
        int entities = Bukkit.getWorlds().stream().mapToInt(w -> w.getEntityCount()).sum();
        int chunks = Bukkit.getWorlds().stream().mapToInt(w -> w.getLoadedChunks().length).sum();

        to.sendMessage(Component.text("— HXPerf health —", ACCENT));
        to.sendMessage(row("TPS (1m/5m/15m)", String.format("%.1f / %.1f / %.1f", tps[0], tps[1], tps[2]), tps[0] >= 19.5));
        to.sendMessage(row("Tick time", String.format("%.1f ms", mspt), mspt < 45));
        to.sendMessage(row("Memory", usedMb + " / " + maxMb + " MB", usedMb < maxMb * 0.85));
        if (load >= 0) to.sendMessage(row("System load avg", String.format("%.2f", load), true));
        to.sendMessage(row("Loaded chunks", String.valueOf(chunks), true));
        to.sendMessage(row("Entities", String.valueOf(entities), true));
        to.sendMessage(row("View distance", avd.lowered() ? "lowered (server busy)" : "normal", true));
    }

    private static Component row(String label, String value, boolean good) {
        return Component.text(label + ": ", NamedTextColor.GRAY)
                .append(Component.text(value, good ? NamedTextColor.GREEN : NamedTextColor.RED));
    }
}

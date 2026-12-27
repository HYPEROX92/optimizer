package me.smp.perf;

import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Item;

import java.util.List;

/** Folds nearby identical dropped items into one stack, so there are fewer entities to tick and send to clients. */
final class ItemMerger {
    private final Main plugin;

    ItemMerger(Main plugin) {
        this.plugin = plugin;
    }

    void run() {
        if (!plugin.getConfig().getBoolean("item-merging.enabled", true)) return;
        double radius = plugin.getConfig().getDouble("item-merging.radius", 1.5);
        for (World w : plugin.getServer().getWorlds()) {
            List<Item> drops = w.getEntitiesByType(EntityType.DROPPED_ITEM).stream().toList();
            for (Item item : drops) {
                if (!item.isValid() || item.getPickupDelay() > 0) continue;
                int max = item.getItemStack().getMaxStackSize();
                if (item.getItemStack().getAmount() >= max) continue;
                for (Entity other : item.getNearbyEntities(radius, radius, radius)) {
                    if (!(other instanceof Item o) || !o.isValid() || o.getPickupDelay() > 0 || o.equals(item)) continue;
                    if (!o.getItemStack().isSimilar(item.getItemStack())) continue;
                    int room = max - item.getItemStack().getAmount();
                    if (room <= 0) break;
                    int take = Math.min(room, o.getItemStack().getAmount());
                    item.getItemStack().setAmount(item.getItemStack().getAmount() + take);
                    int left = o.getItemStack().getAmount() - take;
                    if (left <= 0) o.remove();
                    else o.getItemStack().setAmount(left);
                }
            }
        }
    }
}

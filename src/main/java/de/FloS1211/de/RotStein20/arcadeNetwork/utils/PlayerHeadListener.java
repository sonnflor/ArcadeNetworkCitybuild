package de.FloS1211.de.RotStein20.arcadeNetwork.utils;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;

public class PlayerHeadListener implements Listener {
  @EventHandler
  public void onPlayerKill(EntityDeathEvent event) {
    if (!(event.getEntity() instanceof Player player)) return;
    if (!(event.getDamageSource().getCausingEntity() instanceof Player killer)) return;
    Location loc = player.getLocation();
    ItemStack head = ItemStack.of(Material.PLAYER_HEAD);
    head.editMeta(SkullMeta.class, meta -> {
      meta.setOwningPlayer(player);
    });
    loc.getWorld().dropItemNaturally(loc, head);
  }
}

package de.FloS1211.de.RotStein20.arcadeNetwork.arcadeattack;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.Color;

import de.FloS1211.de.RotStein20.arcadeNetwork.ArcadeNetwork;

public class ArcadeAttackEggListener implements Listener {

  @EventHandler
  public void onClose(InventoryCloseEvent event) {
    if (!(event.getPlayer() instanceof Player player)) return;

    if (event.getInventory().getType() == InventoryType.PLAYER) return;

    Inventory inv = event.getView().getTopInventory();
    World world = player.getWorld();
    Location loc = player.getLocation();

    for (int i = 0; i < inv.getSize(); i++) {
      ItemStack item = inv.getItem(i);

      if (item != null && item.getType() == Material.DRAGON_EGG) {
        inv.setItem(i, null); // ❗ Item entfernen
        world.dropItemNaturally(loc, item);
      }
    }
  }

  @EventHandler
  public void onPlace(BlockPlaceEvent event) {
    if (event.getBlock().getType() == Material.DRAGON_EGG) {
      event.setCancelled(true);
    }
  }

  @EventHandler
  public void onInteract(PlayerInteractEvent event) {
    if (event.getItem() != null && event.getItem().getType() == Material.DRAGON_EGG) {
      event.setCancelled(true);
    }
  }

  @EventHandler
  public void onEntityInteract(PlayerInteractEntityEvent event) {
    ItemStack item = event.getPlayer().getInventory().getItem(event.getHand());
    if (item.getType() == Material.DRAGON_EGG) {
      event.setCancelled(true);
    }
  }

  @EventHandler
  public void onDrop(PlayerDropItemEvent event) {
    if (event.getItemDrop().getItemStack().getType() == Material.DRAGON_EGG) {
      event.setCancelled(true);
    }
  }

  public static void startEggParticleTask() {
    new BukkitRunnable() {
      @Override
      public void run() {
        for (Player player : Bukkit.getOnlinePlayers()) {
          Inventory inv = player.getInventory();
          for (ItemStack item : inv.getContents()) {
            if (item!=null) {
              if (item.getType().equals(Material.DRAGON_EGG)) {
                player.getWorld().spawnParticle(Particle.TRIAL_SPAWNER_DETECTION_OMINOUS, player.getLocation().add(0, 2.2, 0), 75, 0.5, 1.5, 0.5, 0, new Particle.DustOptions(Color.fromRGB(170, 0, 255), 1F));
              }
            }
          }
        }
      }
    }.runTaskTimer(ArcadeNetwork.getInstance(), 0L, 20L);
  }
}
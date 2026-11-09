package de.FloS1211.de.RotStein20.arcadeNetwork.utils;

import de.FloS1211.de.RotStein20.arcadeNetwork.ArcadeNetwork;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

public class XpToBottleListener implements Listener {
  @EventHandler
  public void onRightClick(PlayerInteractEvent event) {
    if (event.getAction().equals(Action.RIGHT_CLICK_BLOCK)) {
      Block block = event.getClickedBlock();
      if (block.getType().equals(Material.ENCHANTING_TABLE)) {
        Player player = event.getPlayer();
        PlayerInventory inv = player.getInventory();
        ItemStack itemInMainHand = inv.getItemInMainHand();
        if (itemInMainHand.getType().equals(Material.GLASS_BOTTLE)) {
          event.setCancelled(true);
          Bukkit.getScheduler().runTaskLater(ArcadeNetwork.getInstance(),() -> {
            int amountToTransform = 1;
            if (player.isSneaking()) {
              amountToTransform = itemInMainHand.getAmount();
            }
            int xp = player.getTotalExperience();
            if (((float)xp)/8 < amountToTransform) {
              amountToTransform = (int) Math.floor(((float)xp)/8);
            }
            if (amountToTransform == 0) {
              return;
            }
            itemInMainHand.setAmount(itemInMainHand.getAmount()-amountToTransform);
            ItemStack xpBottle = new ItemStack(Material.EXPERIENCE_BOTTLE, amountToTransform);
            player.getWorld().dropItemNaturally(player.getLocation(), xpBottle);
            player.giveExp(-8*xpBottle.getAmount());
            player.playSound(player.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP,1f,1f);
          },1L);
        }
      }
    }
  }
}

package de.FloS1211.de.RotStein20.arcadeNetwork.invsee;

import org.bukkit.OfflinePlayer;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.jetbrains.annotations.NotNull;

public class InvseeHolder implements InventoryHolder {
  @Override
  public @NotNull Inventory getInventory() {
    return null;
  }
  public OfflinePlayer player;
  public InvseeHolder(OfflinePlayer player) {
    this.player = player;
  }
}

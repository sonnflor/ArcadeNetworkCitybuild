package de.FloS1211.de.RotStein20.arcadeNetwork.sidebar;

import de.FloS1211.de.RotStein20.arcadeNetwork.Utils;
import de.FloS1211.de.RotStein20.arcadeNetwork.serverStructure.MessageManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataType;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ConfigSidebarExecutor implements CommandExecutor {
  @Override
  public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] args) {
    if (!(commandSender instanceof Player player)) {
      commandSender.sendMessage(MessageManager.get("general.chat.invalid-executor"));
      return true;
    }
    if (args.length == 1) {
      if (args[0].equals("enable")) {
        SidebarManager.enable(player);
        return true;
      } else if (args[0].equals("disable")) {
        SidebarManager.disable(player);
        return true;
      } else return false;
    } else if (args.length == 3) {
      if (!args[0].equals("config")) return false;
      String item = args[1];
      if (!SidebarManager.features.contains(item)) {
        player.sendMessage(MessageManager.get("sidebar.chat.invalid-feature"));
        return false;
      }
      String mode = args[2];
      if (!List.of("on", "off").contains(mode)) {
        player.sendMessage(MessageManager.get("sidebar.chat.invalid-mode"));
        return false;
      }
      String oldFeatures = player.getPersistentDataContainer().get(Utils.key_sidebar, PersistentDataType.STRING);
      if (oldFeatures == null) oldFeatures = "";
      if (mode.equals("on")) {
        if (!oldFeatures.contains(item)) {
          player.getPersistentDataContainer().set(Utils.key_sidebar, PersistentDataType.STRING, oldFeatures + "," + item);
        }
      } else {
        if (oldFeatures.contains(item)) {
          player.getPersistentDataContainer().set(Utils.key_sidebar, PersistentDataType.STRING, oldFeatures.replace(item, "").replace(",,", ","));
        }
      }
      return true;
    } else {
      return false;
    }
  }
}

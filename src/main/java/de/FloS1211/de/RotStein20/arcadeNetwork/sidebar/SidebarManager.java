package de.FloS1211.de.RotStein20.arcadeNetwork.sidebar;

import com.comphenix.protocol.wrappers.EnumWrappers;
import de.FloS1211.de.RotStein20.arcadeNetwork.ArcadeNetwork;
import de.FloS1211.de.RotStein20.arcadeNetwork.Utils;
import de.FloS1211.de.RotStein20.arcadeNetwork.clan.ClanManager;
import de.FloS1211.de.RotStein20.arcadeNetwork.coins.CoinsManager;
import de.FloS1211.de.RotStein20.arcadeNetwork.namecolor.NamecolorManager;
import de.FloS1211.de.RotStein20.arcadeNetwork.rank.PlayerNameManager;
import de.FloS1211.de.RotStein20.arcadeNetwork.rank.RankManager;
import de.FloS1211.de.RotStein20.arcadeNetwork.serverStructure.FeatureManager;
import de.FloS1211.de.RotStein20.arcadeNetwork.serverStructure.LanguageManager;
import de.FloS1211.de.RotStein20.arcadeNetwork.serverStructure.ProxyManager;
import io.papermc.paper.scoreboard.numbers.NumberFormat;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Statistic;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scoreboard.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class SidebarManager implements Listener {
  @EventHandler
  public void onJoin(PlayerJoinEvent event) {
    if (!event.getPlayer().hasPlayedBefore()) {
      event.getPlayer().getPersistentDataContainer().set(Utils.key_sidebar,PersistentDataType.STRING,"coins");
    }
  }

  public static void startUpdateCycle() {
    new BukkitRunnable() {
      @Override
      public void run() {
        for (Player player : Bukkit.getOnlinePlayers()) {
          setSidebar(player);
        }
      }
    }.runTaskTimer(ArcadeNetwork.getInstance(), 0L, 1L);
  }

  public static void enable(Player player) {
    player.getPersistentDataContainer().set(Utils.key_sidebar_active, PersistentDataType.BOOLEAN, true);
  }

  public static void disable(Player player) {
    player.getPersistentDataContainer().set(Utils.key_sidebar_active, PersistentDataType.BOOLEAN, false);
  }

  public static void setSidebar(Player player) {
    PersistentDataContainer pdc = player.getPersistentDataContainer();
    if (pdc.has(Utils.key_sidebar_active)
        && !pdc.get(Utils.key_sidebar_active, PersistentDataType.BOOLEAN)) {
      player.setScoreboard(Bukkit.getScoreboardManager().getNewScoreboard());
      return;
    }
    ScoreboardManager manager = Bukkit.getScoreboardManager();
    Scoreboard board = manager.getNewScoreboard();

    Objective objective = board.registerNewObjective("sidebar", "dummy", Component.text("§3§l§nArcadeNetwork"));
    objective.setDisplaySlot(DisplaySlot.SIDEBAR);
    objective.numberFormat(NumberFormat.blank());

    String world = ProxyManager.getServerName();
    List<String> elements = new ArrayList<>();
    elements.add(getDate(player));
    elements.add(getTime(player));
    elements.add("§0");
    elements.addAll(getSidebarElements(player).reversed());
    elements.add(getName(player));
    elements.add("§1");
    elements.add("§f§l"+world);

    int i = 0;
    for (String el : elements) {
      objective.getScore(el).setScore(i);
      i++;
    }

    player.setScoreboard(board);
  }

  private static List<String> getEnablesElements(Player player) {
    String data = player.getPersistentDataContainer().get(Utils.key_sidebar,PersistentDataType.STRING);
    if (data == null) return List.of();
    return List.of(data.split(","));
  }

  static List<String> features = ArcadeNetwork.getInstance().featureManager.getSettingStringList("sidebar","features");

  private static List<String> getSidebarElements(Player player) {
    List<String> result = new ArrayList<>();
    List<String> enabled = getEnablesElements(player);
    for (String feature : features) {
      if (enabled.contains(feature)) {
        result.add(getSidebarElement(feature, player));
      }
    }
    return result;
  }

  private static String getSidebarElement(String name, Player player) {
    String result = "";
    switch (name) {
      case "coins" -> result=getCoins(player);
      case "kills" -> result=getKills(player);
      case "deaths" -> result=getDeaths(player);
      case "height" -> result=getHeight(player);
      case "pos" -> result=getPos(player);
      case "velocity" -> result=getVelocity(player);
      case "ping" -> result=getPing(player);
      case "rank" -> result=getRank(player);
    }
    return result;
  }

  private static String getName(Player player) {
    FeatureManager featureManager = ArcadeNetwork.getInstance().featureManager;
    String result = LegacyComponentSerializer.legacySection().serialize(LanguageManager.get(player, "sidebar.gui.sidebar.pre-profile"))+"§r§r§f";
    if (featureManager.getState("clan")) {
      result += LegacyComponentSerializer.legacySection().serialize(ClanManager.getPrefix(ClanManager.getClan(player.getUniqueId().toString()))) + " ";
    }
    if (featureManager.getState("namecolor")) {
      result += NamecolorManager.getColoredNameAsString(NamecolorManager.getActiveNamecolor(player.getUniqueId().toString()),player.getName());
    } else {
      result += "§7" + player.getName();
    }
    return result;
  }

  private static String getRank(Player player) {
    FeatureManager featureManager = ArcadeNetwork.getInstance().featureManager;
    String result = LegacyComponentSerializer.legacySection().serialize(LanguageManager.get(player, "sidebar.gui.sidebar.pre-rank"))+"§r§f";
    if (featureManager.getState("rank")) {
      String rank = LegacyComponentSerializer.legacySection().serialize(RankManager.getRankPrefix(RankManager.getRank(player.getUniqueId().toString())));
      String extraRank = LegacyComponentSerializer.legacySection().serialize(RankManager.getRankSuffix(RankManager.getExtraRank(player.getUniqueId().toString())));
      if (!rank.isEmpty() && !extraRank.isEmpty()) {
        result += rank + "§f, " + extraRank;
      } else {
        result +=rank + extraRank;
      }

    } else {
      result += "Nicht aktiviert";
    }
    return result;
  }

  private static String getCoins(Player player) {
    return LegacyComponentSerializer.legacySection().serialize(LanguageManager.get(player, "sidebar.gui.sidebar.pre-coins"))+"§r§f"+CoinsManager.getCoins(player.getUniqueId().toString());
  }

  private static String getKills(Player player) {
    return LegacyComponentSerializer.legacySection().serialize(LanguageManager.get(player, "sidebar.gui.sidebar.pre-kills"))+"§r§f"+player.getStatistic(Statistic.PLAYER_KILLS);
  }

  private static String getDeaths(Player player) {
    return LegacyComponentSerializer.legacySection().serialize(LanguageManager.get(player, "sidebar.gui.sidebar.pre-deaths"))+"§r§f"+player.getStatistic(Statistic.DEATHS);
  }

  private static String getHeight(Player player) {
    int distance = 0;
    Location loc = player.getLocation();
    for (int blocks = 0; !(player.getWorld().getBlockAt(loc.getBlockX(),loc.getBlockY()-blocks,loc.getBlockZ()).isSolid())&&loc.getBlockY() - blocks > -128; blocks++) {
      distance = blocks;
    }
    return LegacyComponentSerializer.legacySection().serialize(LanguageManager.get(player, "sidebar.gui.sidebar.pre-height"))+"§r§f"+distance+"m";
  }

  private static String getPos(Player player) {
    Location loc = player.getLocation();
    return LegacyComponentSerializer.legacySection().serialize(LanguageManager.get(player, "sidebar.gui.sidebar.pre-pos"))+"§r§f"+loc.getBlockX()+" "+loc.getBlockY()+" "+loc.getBlockZ();
  }

  private static final Map<UUID, Location> lastLocations = new HashMap<>();

  private static String getVelocity(Player player) {
    Location current = player.getLocation();
    Location last = lastLocations.get(player.getUniqueId());
    String result = "";

    if (last != null) {
      double distancePerTick = current.distance(last);
      double blocksPerSecond = distancePerTick * 20;
      result = LegacyComponentSerializer.legacySection().serialize(LanguageManager.get(player, "sidebar.gui.sidebar.pre-velocity"))+"§r§f"+String.format("%.3f", blocksPerSecond);
    }

    lastLocations.put(player.getUniqueId(), current.clone());
    return result;
  }

  private static String getPing(Player player) {
    int ping = player.getPing();
    String colorCode;
    if (ping < 150) colorCode = "f";
    else if (ping < 300) colorCode = "e";
    else if (ping < 600) colorCode = "6";
    else if (ping < 1000) colorCode = "c";
    else colorCode = "4";

    return LegacyComponentSerializer.legacySection().serialize(LanguageManager.get(player, "sidebar.gui.sidebar.pre-ping"))+"§r§"+colorCode+ping+"ms";
  }

  private static String getDate(Player player) {
    return LegacyComponentSerializer.legacySection().serialize(LanguageManager.get(player, "sidebar.gui.sidebar.pre-date"))+"§r§f"+LocalDate.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
  }

  private static String getTime(Player player) {
    return LegacyComponentSerializer.legacySection().serialize(LanguageManager.get(player, "sidebar.gui.sidebar.pre-time"))+"§r§f"+LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
  }
}

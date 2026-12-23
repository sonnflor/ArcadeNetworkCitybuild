package de.FloS1211.de.RotStein20.arcadeNetwork.sidebar;

import de.FloS1211.de.RotStein20.arcadeNetwork.ArcadeNetwork;
import de.FloS1211.de.RotStein20.arcadeNetwork.Utils;
import de.FloS1211.de.RotStein20.arcadeNetwork.clan.ClanManager;
import de.FloS1211.de.RotStein20.arcadeNetwork.coins.CoinsManager;
import de.FloS1211.de.RotStein20.arcadeNetwork.namecolor.NamecolorManager;
import de.FloS1211.de.RotStein20.arcadeNetwork.rank.RankManager;
import de.FloS1211.de.RotStein20.arcadeNetwork.serverStructure.FeatureManager;
import de.FloS1211.de.RotStein20.arcadeNetwork.serverStructure.LanguageManager;
import de.FloS1211.de.RotStein20.arcadeNetwork.serverStructure.ProxyManager;
import io.papermc.paper.scoreboard.numbers.NumberFormat;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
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
      event.getPlayer().getPersistentDataContainer().set(Utils.key_sidebar, PersistentDataType.STRING,"coins");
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
    }.runTaskTimer(ArcadeNetwork.getInstance(), 0L, 4L);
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

    Objective objective = board.registerNewObjective("sidebar", "dummy", MiniMessage.miniMessage().deserialize("<gradient:#11787C:#0DB1AB><bold><underlined>Arcade Network</underlined></bold></gradient>"));
    objective.setDisplaySlot(DisplaySlot.SIDEBAR);
    objective.numberFormat(NumberFormat.blank());

    String world = ProxyManager.getServerName();
    List<Component> elements = new ArrayList<>();
    elements.add(getDate(player));
    elements.add(getTime(player));
    elements.add(Component.empty());
    elements.addAll(getSidebarElements(player).reversed());
    elements.add(getName(player));
    elements.add(Component.empty());
    elements.add(Component.text(world).color(NamedTextColor.WHITE).decorate(TextDecoration.BOLD));

    for (int i = 0; i < elements.size(); i++) {
      String name = "§" + Integer.toHexString(i);
      Team team = board.registerNewTeam("line_" + i);
      team.addEntry(name);
      team.prefix(elements.get(i));
      objective.getScore(name).setScore(i);
    }
    player.setScoreboard(board);
  }

  private static List<String> getEnablesElements(Player player) {
    String data = player.getPersistentDataContainer().get(Utils.key_sidebar,PersistentDataType.STRING);
    if (data == null) return List.of();
    return List.of(data.split(","));
  }

  static List<String> features = ArcadeNetwork.getInstance().featureManager.getSettingStringList("sidebar","features");

  private static List<Component> getSidebarElements(Player player) {
    List<Component> result = new ArrayList<>();
    List<String> enabled = getEnablesElements(player);
    for (String feature : features) {
      if (enabled.contains(feature)) {
        result.add(getSidebarElement(feature, player));
      }
    }
    return result;
  }

  private static Component getSidebarElement(String name, Player player) {
    Component result = Component.empty();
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

  private static Component getName(Player player) {
    FeatureManager featureManager = ArcadeNetwork.getInstance().featureManager;
    Component result = LanguageManager.get(player, "sidebar.gui.sidebar.pre-profile");
    if (featureManager.getState("clan")) {
      String clan = ClanManager.getClan(player.getUniqueId().toString());
      if (!clan.isBlank())
        result = result.append(ClanManager.getPrefix(clan)).append(Component.text(" "));
    }
    if (featureManager.getState("namecolor")) {
      result = result.append(NamecolorManager.getColoredName(NamecolorManager.getActiveNamecolor(player.getUniqueId().toString()),player.getName(), true));
    } else {
      result = result.append(Component.text(player.getName()).color(NamedTextColor.GRAY));
    }
    return result;
  }

  private static Component getRank(Player player) {
    FeatureManager featureManager = ArcadeNetwork.getInstance().featureManager;
    Component result = LanguageManager.get(player, "sidebar.gui.sidebar.pre-rank");
    if (featureManager.getState("rank")) {
      Component rank = RankManager.getRankPrefix(RankManager.getRank(player.getUniqueId().toString()));
      Component extraRank = RankManager.getRankSuffix(RankManager.getExtraRank(player.getUniqueId().toString()));
      if (!PlainTextComponentSerializer.plainText().serialize(rank).isEmpty()
          && !PlainTextComponentSerializer.plainText().serialize(extraRank).isEmpty()) {
        result = result
            .append(rank)
            .append(
                Component.text(", ")
                    .color(NamedTextColor.WHITE)
            )
            .append(extraRank);
      } else {
        result = result.append(rank).append(extraRank);
      }

    } else {
      result = result.append(Component.text("Nicht aktiviert").color(NamedTextColor.WHITE));
    }
    return result;
  }

  private static Component getCoins(Player player) {
    return LanguageManager.get(player, "sidebar.gui.sidebar.pre-coins").append(Component.text(CoinsManager.getCoins(player.getUniqueId().toString()).toString()).color(NamedTextColor.WHITE));
  }

  private static Component getKills(Player player) {
    return LanguageManager.get(player, "sidebar.gui.sidebar.pre-kills").append(Component.text(player.getStatistic(Statistic.PLAYER_KILLS)).color(NamedTextColor.WHITE));
  }

  private static Component getDeaths(Player player) {
    return LanguageManager.get(player, "sidebar.gui.sidebar.pre-deaths").append(Component.text(player.getStatistic(Statistic.DEATHS)).color(NamedTextColor.WHITE)) ;
  }

  private static Component getHeight(Player player) {
    int distance = 0;
    Location loc = player.getLocation();
    for (int blocks = 0; !(player.getWorld().getBlockAt(loc.getBlockX(),loc.getBlockY()-blocks,loc.getBlockZ()).isSolid())&&loc.getBlockY() - blocks > -128; blocks++) {
      distance = blocks;
    }
    return LanguageManager.get(player, "sidebar.gui.sidebar.pre-height").append(Component.text(distance+"m"));
  }

  private static Component getPos(Player player) {
    Location loc = player.getLocation();
    return LanguageManager.get(player, "sidebar.gui.sidebar.pre-pos").append(Component.text(loc.getBlockX()+" "+loc.getBlockY()+" "+loc.getBlockZ()).color(NamedTextColor.WHITE));
  }

  private static final Map<UUID, Location> lastLocations = new HashMap<>();

  private static Component getVelocity(Player player) {
    Location current = player.getLocation();
    Location last = lastLocations.get(player.getUniqueId());
    Component result = Component.text("");

    if (last != null) {
      double distancePerTick = current.distance(last);
      double blocksPerSecond = distancePerTick * 5;
      result = LanguageManager.get(player, "sidebar.gui.sidebar.pre-velocity").append(Component.text(String.format("%.3f", blocksPerSecond)).color(NamedTextColor.WHITE));
    }

    lastLocations.put(player.getUniqueId(), current.clone());
    return result;
  }

  private static Component getPing(Player player) {
    int ping = player.getPing();
    NamedTextColor color;
    if (ping < 150) color = NamedTextColor.WHITE;
    else if (ping < 300) color = NamedTextColor.YELLOW;
    else if (ping < 600) color = NamedTextColor.GOLD;
    else if (ping < 1000) color = NamedTextColor.RED;
    else color = NamedTextColor.DARK_RED;

    return LanguageManager.get(player, "sidebar.gui.sidebar.pre-ping").append(Component.text(ping+"ms").color(color));
  }

  private static Component getDate(Player player) {
    return LanguageManager.get(player, "sidebar.gui.sidebar.pre-date").append(Component.text(LocalDate.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))).color(NamedTextColor.WHITE));
  }

  private static Component getTime(Player player) {
    return LanguageManager.get(player, "sidebar.gui.sidebar.pre-time").append(Component.text(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"))).color(NamedTextColor.WHITE));
  }
}

package de.FloS1211.de.RotStein20.arcadeNetwork;


import de.FloS1211.de.RotStein20.arcadeNetwork.mail.*;
import de.FloS1211.de.RotStein20.arcadeNetwork.mute.*;
import de.FloS1211.de.RotStein20.arcadeNetwork.proxyTeleport.*;
import de.FloS1211.de.RotStein20.arcadeNetwork.serverStructure.*;
import de.FloS1211.de.RotStein20.arcadeNetwork.serverStructure.initialize.DatabaseInitializer;
import de.FloS1211.de.RotStein20.arcadeNetwork.serverStructure.initialize.FeatureInitializer;
import de.FloS1211.de.RotStein20.arcadeNetwork.shop.*;
import de.FloS1211.de.RotStein20.arcadeNetwork.tpa.TpaListener;
import de.FloS1211.de.RotStein20.arcadeNetwork.utils.*;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;


public final class ArcadeNetwork extends JavaPlugin {
  //Managers
  public DatabaseManager databaseManager;
  public static ArcadeNetwork instance;
  public ShopManager shopManager;
  public FeatureManager featureManager;

  @Override
  public void onEnable() {
    instance = this;
    DatabaseInitializer.initializeDatabase();
    saveDefaultConfig();
    getConfig().options().copyDefaults(true);
    saveConfig();

    FeatureVisibilityManager.disabledCommands.clear();
    featureManager = new FeatureManager(getConfig());
    saveResource("messages.yml", true);
    MessageManager.load();

    Utils.init();
    FeatureInitializer.init();
    getServer().getPluginManager().registerEvents(new FeatureVisibilityManager(this), this);
    getServer().getMessenger().registerOutgoingPluginChannel(this, "BungeeCord");
    if (featureManager.getState("proxy")) {
      Bukkit.getMessenger().registerOutgoingPluginChannel(this, "arcadenetwork:tab");
      getServer().getMessenger().registerOutgoingPluginChannel(this, "arcadenetwork:chat");
      getServer().getMessenger().registerOutgoingPluginChannel(this, "arcadenetwork:tpa");
      getServer().getMessenger().registerIncomingPluginChannel(this, "arcadenetwork:tpa", new TpaListener());
    }
    LanguageManager.load();
  }

  public static ArcadeNetwork getInstance() {
    return instance;
  }

  @Override
  public void onDisable() {
    if (databaseManager != null) {
      databaseManager.disconnect();
    }
  }

  public DatabaseManager getDatabaseManager() {
    return databaseManager;
  }


}


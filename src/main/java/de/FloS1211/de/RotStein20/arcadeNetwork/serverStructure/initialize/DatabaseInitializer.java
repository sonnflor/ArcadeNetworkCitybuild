package de.FloS1211.de.RotStein20.arcadeNetwork.serverStructure.initialize;

import de.FloS1211.de.RotStein20.arcadeNetwork.ArcadeNetwork;
import de.FloS1211.de.RotStein20.arcadeNetwork.serverStructure.DatabaseManager;
import org.bukkit.Bukkit;

import java.util.logging.Level;

import static org.bukkit.Bukkit.getServer;

public class DatabaseInitializer {
    public static void initializeDatabase(){
        ArcadeNetwork.getInstance().databaseManager = new DatabaseManager();
        try {
            ArcadeNetwork.getInstance().databaseManager.connect();
            ArcadeNetwork.getInstance().databaseManager.createTables();
        } catch (Exception e) {
            Bukkit.getLogger().log(
                    Level.SEVERE,
                    "Could not initialize database. Disabling plugin.",
                    e
            );
            getServer().getPluginManager().disablePlugin(ArcadeNetwork.getInstance());
            return;
        }
    }


}

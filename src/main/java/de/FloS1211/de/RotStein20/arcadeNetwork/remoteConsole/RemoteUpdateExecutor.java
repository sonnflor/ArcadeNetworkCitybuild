package de.FloS1211.de.RotStein20.arcadeNetwork.remoteConsole;

import de.FloS1211.de.RotStein20.arcadeNetwork.ArcadeNetwork;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

import java.nio.file.Files;
import java.nio.file.Path;

public class RemoteUpdateExecutor implements CommandExecutor {

  @Override
  public boolean onCommand(
      @NotNull CommandSender sender,
      @NotNull Command command,
      @NotNull String label,
      @NotNull String[] args
  ) {

    ArcadeNetwork plugin = ArcadeNetwork.getInstance();

    // Pfad zum PowerShell-Skript
    Path scriptPath = plugin.getDataFolder().toPath()
        .resolve("moli")
        .resolve("update.ps1");

    // Prüfen, ob das Skript existiert
    if (!Files.isRegularFile(scriptPath)) {
      sender.sendMessage("§cUpdate-Skript wurde nicht gefunden!");
      return true;
    }

    sender.sendMessage("§aUpdate wurde gestartet.");

    // Update asynchron ausführen
    Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {

      try {
        // Logdatei
        Path logPath = scriptPath.getParent()
            .resolve("update.log");

        ProcessBuilder processBuilder = new ProcessBuilder(
            "powershell.exe",
            "-NoProfile",
            "-NonInteractive",
            "-ExecutionPolicy", "Bypass",
            "-File", scriptPath.toAbsolutePath().toString()
        );

        // Fehlerausgabe mit normaler Ausgabe zusammenführen
        processBuilder.redirectErrorStream(true);
        processBuilder.redirectOutput(
            ProcessBuilder.Redirect.appendTo(logPath.toFile())
        );

        // PowerShell starten
        Process process = processBuilder.start();

        // Auf Abschluss warten
        int exitCode = process.waitFor();

        if (exitCode == 0) {
          plugin.getLogger().info(
              "Update erfolgreich. Server wird heruntergefahren."
          );

          Bukkit.getScheduler().runTask(plugin, () -> {
            Bukkit.shutdown();
          });

        } else {
          plugin.getLogger().warning(
              "Update fehlgeschlagen! Exit-Code: " + exitCode
          );

          plugin.getLogger().warning(
              "Weitere Informationen: " + logPath
          );
        }

      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        plugin.getLogger().warning(
            "Update wurde unterbrochen: " + e.getMessage()
        );

      } catch (Exception e) {
        plugin.getLogger().severe(
            "Update fehlgeschlagen: " + e.getMessage()
        );
      }
    });

    return true;
  }
}
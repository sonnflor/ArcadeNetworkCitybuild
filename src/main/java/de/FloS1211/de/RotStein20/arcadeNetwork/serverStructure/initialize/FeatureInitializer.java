package de.FloS1211.de.RotStein20.arcadeNetwork.serverStructure.initialize;

import de.FloS1211.de.RotStein20.arcadeNetwork.ArcadeNetwork;
import de.FloS1211.de.RotStein20.arcadeNetwork.arcadeattack.ArcadeAttackEggListener;
import de.FloS1211.de.RotStein20.arcadeNetwork.clan.ClanExecutor;
import de.FloS1211.de.RotStein20.arcadeNetwork.clan.ClanTabCompleter;
import de.FloS1211.de.RotStein20.arcadeNetwork.clickableMessages.PerformactionExecutor;
import de.FloS1211.de.RotStein20.arcadeNetwork.coins.AuszahlenExecutor;
import de.FloS1211.de.RotStein20.arcadeNetwork.coins.CoinRightclickListener;
import de.FloS1211.de.RotStein20.arcadeNetwork.coins.PayAllExecutor;
import de.FloS1211.de.RotStein20.arcadeNetwork.coins.PayExecutor;
import de.FloS1211.de.RotStein20.arcadeNetwork.ec.EcExecutor;
import de.FloS1211.de.RotStein20.arcadeNetwork.ec.EcGuiListener;
import de.FloS1211.de.RotStein20.arcadeNetwork.ec.EcTabCompleter;
import de.FloS1211.de.RotStein20.arcadeNetwork.friends.FriendsExecutor;
import de.FloS1211.de.RotStein20.arcadeNetwork.friends.FriendsTabCompleter;
import de.FloS1211.de.RotStein20.arcadeNetwork.gui.GuiManager;
import de.FloS1211.de.RotStein20.arcadeNetwork.invsee.InvseeExecutor;
import de.FloS1211.de.RotStein20.arcadeNetwork.invsee.InvseeManager;
import de.FloS1211.de.RotStein20.arcadeNetwork.invsee.InvseeTabCompleter;
import de.FloS1211.de.RotStein20.arcadeNetwork.mail.MailExecutor;
import de.FloS1211.de.RotStein20.arcadeNetwork.mail.MailListener;
import de.FloS1211.de.RotStein20.arcadeNetwork.mail.MailTabCompleter;
import de.FloS1211.de.RotStein20.arcadeNetwork.mute.*;
import de.FloS1211.de.RotStein20.arcadeNetwork.namecolor.NamecolorCouponManager;
import de.FloS1211.de.RotStein20.arcadeNetwork.namecolor.NamecolorExecutor;
import de.FloS1211.de.RotStein20.arcadeNetwork.namecolor.NamecolorGuiListener;
import de.FloS1211.de.RotStein20.arcadeNetwork.perks.PerkCouponManager;
import de.FloS1211.de.RotStein20.arcadeNetwork.perks.PerkEffectListener;
import de.FloS1211.de.RotStein20.arcadeNetwork.perks.PerkExecutor;
import de.FloS1211.de.RotStein20.arcadeNetwork.perks.PerkManager;
import de.FloS1211.de.RotStein20.arcadeNetwork.position.PositionExecutor;
import de.FloS1211.de.RotStein20.arcadeNetwork.position.PositionTabCompleter;
import de.FloS1211.de.RotStein20.arcadeNetwork.proxyTeleport.*;
import de.FloS1211.de.RotStein20.arcadeNetwork.rank.PermissionManager;
import de.FloS1211.de.RotStein20.arcadeNetwork.rank.PlayerNameManager;
import de.FloS1211.de.RotStein20.arcadeNetwork.rank.SetRankExecutor;
import de.FloS1211.de.RotStein20.arcadeNetwork.rank.SetRankTabCompleter;
import de.FloS1211.de.RotStein20.arcadeNetwork.remoteConsole.CommandPoller;
import de.FloS1211.de.RotStein20.arcadeNetwork.remoteConsole.FastPollingExecutor;
import de.FloS1211.de.RotStein20.arcadeNetwork.remoteConsole.RemoteUpdateExecutor;
import de.FloS1211.de.RotStein20.arcadeNetwork.serverStructure.*;
import de.FloS1211.de.RotStein20.arcadeNetwork.shop.ShopConfigGuiListener;
import de.FloS1211.de.RotStein20.arcadeNetwork.shop.ShopListener;
import de.FloS1211.de.RotStein20.arcadeNetwork.shop.ShopManager;
import de.FloS1211.de.RotStein20.arcadeNetwork.shop.ShopStorageGuiListener;
import de.FloS1211.de.RotStein20.arcadeNetwork.sidebar.ConfigSidebarExecutor;
import de.FloS1211.de.RotStein20.arcadeNetwork.sidebar.ConfigSidebarTabCompleter;
import de.FloS1211.de.RotStein20.arcadeNetwork.sidebar.SidebarManager;
import de.FloS1211.de.RotStein20.arcadeNetwork.sign.SignExecutor;
import de.FloS1211.de.RotStein20.arcadeNetwork.tabcompleters.EmptyTabCompleter;
import de.FloS1211.de.RotStein20.arcadeNetwork.tabcompleters.OfflinePlayerTabCompleter;
import de.FloS1211.de.RotStein20.arcadeNetwork.tabcompleters.PlayerTabCompleter;
import de.FloS1211.de.RotStein20.arcadeNetwork.tpa.TpaExecutor;
import de.FloS1211.de.RotStein20.arcadeNetwork.tpa.TpaTabCompleter;
import de.FloS1211.de.RotStein20.arcadeNetwork.utils.*;
import de.FloS1211.de.RotStein20.arcadeNetwork.vanish.UnvanishExecutor;
import de.FloS1211.de.RotStein20.arcadeNetwork.vanish.VanishExecutor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class FeatureInitializer {

    private static final FeatureManager featureManager = ArcadeNetwork.getInstance().featureManager;
    private static final Plugin plugin = ArcadeNetwork.getInstance();
    private static final DatabaseManager databaseManager = ArcadeNetwork.getInstance().databaseManager;

    public static void init() {
        if (featureManager.getState("anti_xashinn")) {
            Bukkit.getPluginManager().registerEvents(new AntiXashinnListener(), plugin);
        }

        initArcadeAttack(featureManager.getState("arcade_attack"));
        initBan(featureManager.getState("ban"));
        initClan(featureManager.getState("clan"));
        initCoins(featureManager.getState("coins"));
        initColorCodes(featureManager.getState("colorcodes"));
        initDiscord(featureManager.getState("discord"));
        initEc(featureManager.getState("ec"));
        initFriends(featureManager.getState("friends"));
        initInvisibleItemFrame(featureManager.getState("invisible_itemframe"));
        initInvsee(featureManager.getState("invsee"));
        initLobby(featureManager.getState("lobby"));
        initMail(featureManager.getState("mail"));
        initMoliMessage(featureManager.getState("molimessage"));
        initMute(featureManager.getState("mute"));
        initNameColor(featureManager.getState("namecolor"));
        initPay(featureManager.getState("pay"));
        initPerks(featureManager.getState("perks"));
        initPing(featureManager.getState("ping"));
        initPlayerHeadDrop(featureManager.getState("player_head_drop"));
        initPosition(featureManager.getState("position"));
        initProxyTeleport(featureManager.getState("proxy_teleport"));
        initRank(featureManager.getState("rank"));
        initRemoteCommands(featureManager.getState("remote"));
        initServerStructure(featureManager.getState("server_structure"));
        initShop(featureManager.getState("shop"));
        initSidebar(featureManager.getState("sidebar"));
        initSign(featureManager.getState("sign"));
        initSpawn(featureManager.getState("spawn"));
        initTpa(featureManager.getState("tpa"));
        initTrash(featureManager.getState("trash"));
        initVanish(featureManager.getState("vanish"));
        initXpToBottle(featureManager.getState("xp_to_bottle"));
    }

    private static void initArcadeAttack(boolean enabled) {
        if (enabled) {
            Bukkit.getPluginManager().registerEvents(new ArcadeAttackEggListener(), plugin);
            ArcadeAttackEggListener.startEggParticleTask();
        }
    }

    private static void initBan(boolean enabled) {
        FeatureManager.registerCommand("tempban", new TempBanExecutor(), new TempbanTabCompleter(), enabled);
    }

    private static void initClan(boolean enabled) {
        FeatureManager.registerCommand("clan", new ClanExecutor(), new ClanTabCompleter(), enabled);
    }

    private static void initCoins(boolean enabled) {
        FeatureManager.registerCommand("auszahlen", new AuszahlenExecutor(), new EmptyTabCompleter(), enabled);

        if (enabled) {
            Bukkit.getPluginManager().registerEvents(new CoinRightclickListener(), plugin);
        }
    }

    private static void initColorCodes(boolean enabled) {
        FeatureManager.registerCommand("colorcodes", new ColorcodesExecutor(), new EmptyTabCompleter(), enabled);
    }

    private static void initDiscord(boolean enabled) {
        FeatureManager.registerCommand("discord", new DiscordExecutor(), new EmptyTabCompleter(), enabled);
    }

    private static void initEc(boolean enabled) {
        FeatureManager.registerCommand("ec", new EcExecutor(), new EcTabCompleter(), enabled);

        if (enabled) {
            Bukkit.getPluginManager().registerEvents(new EcGuiListener(), plugin);
        }
    }

    private static void initFriends(boolean enabled) {
        FeatureManager.registerCommand("friends", new FriendsExecutor(), new FriendsTabCompleter(), enabled);
    }

    private static void initInvisibleItemFrame(boolean enabled) {
        if (enabled) {
            Bukkit.getPluginManager().registerEvents(new InvisibleItemframeManager(), plugin);
            InvisibleItemframeManager.registerRecipe();
        }
    }

    private static void initInvsee(boolean enabled) {
        FeatureManager.registerCommand("invsee", new InvseeExecutor(), new InvseeTabCompleter(), enabled);

        if (enabled) {
            Bukkit.getPluginManager().registerEvents(new InvseeManager(), plugin);
        }
    }

    private static void initLobby(boolean enabled) {
        if (enabled) {
            Bukkit.getPluginManager().registerEvents(new LobbyProtectListener(), plugin);
            LobbyProtectListener.startVoidProtection();
        }
    }

    private static void initMail(boolean enabled) {
        FeatureManager.registerCommand("mail", new MailExecutor(), new MailTabCompleter(), enabled);

        if (enabled) {
            Bukkit.getPluginManager().registerEvents(new MailListener(), plugin);
        }
    }

    private static void initMoliMessage(boolean enabled) {
        try {
            plugin.saveResource("moli/notify.ps1", true);
        } catch (Exception e) {
            Bukkit.getLogger().severe("Konnte notify.ps1 nicht bereitstellen!");
            e.printStackTrace();
            return;
        }

        Bukkit.getLogger().info("Notification-System geladen!");

        FeatureManager.registerCommand("molimessage", new MoliMessageExecutor(), new EmptyTabCompleter(), enabled);
    }

    private static void initMute(boolean enabled) {
        FeatureManager.registerCommand("mute", new MuteExecutor(), new MuteTabCompleter(), enabled);
        FeatureManager.registerCommand("muteinfo", new MuteinfoExecutor(), new OfflinePlayerTabCompleter(), enabled);
        FeatureManager.registerCommand("tempmute", new TempmuteExecutor(), new TempmuteTabCompleter(), enabled);
        FeatureManager.registerCommand("unmute", new UnmuteExecutor(), new OfflinePlayerTabCompleter(), enabled);

        if (enabled) {
            Bukkit.getPluginManager().registerEvents(new MuteManager(), plugin);
        }
    }

    private static void initNameColor(boolean enabled) {
        FeatureManager.registerCommand("namecolor", new NamecolorExecutor(), new EmptyTabCompleter(), enabled);

        if (enabled) {
            Bukkit.getPluginManager().registerEvents(new NamecolorCouponManager(), plugin);
            Bukkit.getPluginManager().registerEvents(new NamecolorGuiListener(), plugin);
        }
    }

    private static void initPay(boolean enabled) {
        FeatureManager.registerCommand("pay", new PayExecutor(), new PlayerTabCompleter(), enabled);
        FeatureManager.registerCommand("payall", new PayAllExecutor(), new EmptyTabCompleter(), enabled);
    }

    private static void initPerks(boolean enabled) {
        FeatureManager.registerCommand("perks", new PerkExecutor(), new EmptyTabCompleter(), enabled);

        if (enabled) {
            Bukkit.getPluginManager().registerEvents(new PerkCouponManager(), plugin);
            Bukkit.getPluginManager().registerEvents(new PerkEffectListener(), plugin);

            Bukkit.getScheduler().runTaskTimer(plugin, () -> {
                for (Player player : Bukkit.getOnlinePlayers()) {
                    PerkManager.updatePerks(player);
                }
            }, 0L, 20L * 10L);
        }
    }

    private static void initPing(boolean enabled) {
        FeatureManager.registerCommand("ping", new PingExecutor(), new PlayerTabCompleter(), enabled);
    }

    private static void initPlayerHeadDrop(boolean enabled) {
        if (enabled) {
            Bukkit.getPluginManager().registerEvents(new PlayerHeadListener(), plugin);
        }
    }

    private static void initPosition(boolean enabled) {
        FeatureManager.registerCommand("position", new PositionExecutor(), new PositionTabCompleter(), enabled);
    }

    private static void initProxyTeleport(boolean enabled) {
        FeatureManager.registerCommand(
                "arcadeattack",
                new ArcadeAttackTpExecutor(),
                new EmptyTabCompleter(),
                enabled && featureManager.getSettingBoolean("proxy", "arcadeattack")
        );

        FeatureManager.registerCommand(
                "citybuild",
                new CitybuildTpExecutor(),
                new EmptyTabCompleter(),
                enabled && featureManager.getSettingBoolean("proxy", "citybuild")
        );

        FeatureManager.registerCommand(
                "farming",
                new FarmingTpExecutor(),
                new EmptyTabCompleter(),
                enabled && featureManager.getSettingBoolean("proxy", "farming")
        );

        FeatureManager.registerCommand(
                "lobby",
                new LobbyTpExecutor(),
                new EmptyTabCompleter(),
                enabled && featureManager.getSettingBoolean("proxy", "lobby")
        );
    }

    private static void initRank(boolean enabled) {
        FeatureManager.registerCommand("getcustomitem", new GetCustomItemExecutor(), new GetCustomItemTabCompleter(), enabled);
        FeatureManager.registerCommand("setrank", new SetRankExecutor(), new SetRankTabCompleter(), enabled);

        if (enabled) {
            PermissionManager.initialize();
            Bukkit.getPluginManager().registerEvents(new PermissionManager(), plugin);
        }
    }

    private static void initRemoteCommands(boolean enabled) {
        try {
            plugin.saveResource("moli/update.ps1", true);
            plugin.saveResource("moli/update.log", false);
        } catch (Exception e) {
            Bukkit.getLogger().severe("Konnte update.ps1 nicht bereitstellen!");
            e.printStackTrace();
            return;
        }

        FeatureManager.registerCommand("fastpoll", new FastPollingExecutor(), new EmptyTabCompleter(), enabled);
        FeatureManager.registerCommand("update", new RemoteUpdateExecutor(), new EmptyTabCompleter(), enabled);

        if (enabled) {
            CommandPoller.start();
        }
    }

    private static void initServerStructure(boolean enabled) {
        FeatureManager.registerCommand("performaction", new PerformactionExecutor(), null, enabled);
        FeatureManager.registerCommand("sql", new SqlExecutor(), null, enabled);
        FeatureManager.registerCommand("testcom", new TestCom(), null, enabled);

        if (enabled) {
            if (featureManager.getState("proxy")) {
                Bukkit.getPluginManager().registerEvents(new TabListManager(), plugin);
            }

            Bukkit.getPluginManager().registerEvents(new CustomGuiHolder(), plugin);
            Bukkit.getPluginManager().registerEvents(new GuiManager(), plugin);
            Bukkit.getPluginManager().registerEvents(new PlayerNameManager(), plugin);
            Bukkit.getPluginManager().registerEvents(databaseManager, plugin);
        }
    }

    private static void initShop(boolean enabled) {
        if (enabled) {
            ArcadeNetwork.getInstance().shopManager = new ShopManager();

            ShopManager.registerShelfRecipes();

            Bukkit.getPluginManager().registerEvents(new ShopConfigGuiListener(), plugin);
            Bukkit.getPluginManager().registerEvents(new ShopListener(), plugin);
            Bukkit.getPluginManager().registerEvents(new ShopStorageGuiListener(), plugin);
        }
    }

    private static void initSidebar(boolean enabled) {
        FeatureManager.registerCommand("sidebar", new ConfigSidebarExecutor(), new ConfigSidebarTabCompleter(), enabled);

        if (enabled) {
            Bukkit.getPluginManager().registerEvents(new ChatMessageManager(), plugin);
            Bukkit.getPluginManager().registerEvents(new SidebarManager(), plugin);

            SidebarManager.startUpdateCycle();
        }
    }

    private static void initSign(boolean enabled) {
        FeatureManager.registerCommand("sign", new SignExecutor(), new EmptyTabCompleter(), enabled);
    }

    private static void initSpawn(boolean enabled) {
        FeatureManager.registerCommand("spawn", new SpawnExecutor(), new EmptyTabCompleter(), enabled);
    }

    private static void initTpa(boolean enabled) {
        FeatureManager.registerCommand("tpa", new TpaExecutor(), new TpaTabCompleter(), enabled);
    }

    private static void initTrash(boolean enabled) {
        FeatureManager.registerCommand("müll", new TrashExecutor(), new EmptyTabCompleter(), enabled);
    }

    private static void initVanish(boolean enabled) {
        FeatureManager.registerCommand("unvanish", new UnvanishExecutor(), new EmptyTabCompleter(), enabled);
        FeatureManager.registerCommand("vanish", new VanishExecutor(), new EmptyTabCompleter(), enabled);
    }

    private static void initXpToBottle(boolean enabled) {
        if (enabled) {
            Bukkit.getPluginManager().registerEvents(new XpToBottleListener(), plugin);
        }
    }
}
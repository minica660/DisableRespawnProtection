package MiniCash.disableRespawnProtection;

import org.bukkit.plugin.java.JavaPlugin;

public final class DisableRespawnProtection extends JavaPlugin {

    private static boolean joinSpawn = true;

    @Override
    public void onEnable() {
        // Plugin startup logic

        saveDefaultConfig();

        joinSpawn = getConfig().getBoolean("join", true);

        getServer().getPluginManager().registerEvents(new RespawnEvent(), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public static boolean getJoinSpawn(){
        return joinSpawn;
    }

}

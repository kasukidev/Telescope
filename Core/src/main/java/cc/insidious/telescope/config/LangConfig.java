package cc.insidious.telescope.config;

import cc.insidious.config.Config;
import cc.insidious.config.annotation.ConfigAnnotation;
import org.bukkit.plugin.java.JavaPlugin;

public class LangConfig extends Config {
    @ConfigAnnotation(path = "server_name")
    public static String SERVER_NAME = "Factions";

    @ConfigAnnotation(path = "server_prefix")
    public static String SERVER_PREFIX = "&7[&b&lAtlas&d&lPvP&7]";
    public LangConfig(JavaPlugin plugin) {
        super(plugin, "lang");
    }
}

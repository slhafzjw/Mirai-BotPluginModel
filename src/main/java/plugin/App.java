package plugin;

import net.mamoe.mirai.console.plugin.jvm.JavaPlugin;
import net.mamoe.mirai.console.plugin.jvm.JvmPluginDescriptionBuilder;


public final class App extends JavaPlugin {
    public static final App INSTANCE = new App();
    private static final String PLUGIN_NAME = "PluginModel";
    private App() {
        super(new JvmPluginDescriptionBuilder("com.plugin."+PLUGIN_NAME, "0.1.0")
                .name(PLUGIN_NAME)
                .author("Author")
                .build());
    }

    @Override
    public void onEnable() {
        getLogger().info(PLUGIN_NAME+" loaded!");


    }

    @Override
    public void onDisable() {
        getLogger().info(PLUGIN_NAME+" disabled!");
    }
}
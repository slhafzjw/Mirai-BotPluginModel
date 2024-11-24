import net.mamoe.mirai.console.plugin.PluginManager;
import net.mamoe.mirai.console.terminal.MiraiConsoleImplementationTerminal;
import net.mamoe.mirai.console.terminal.MiraiConsoleTerminalLoader;
import org.junit.Test;
import plugin.App;

public class MyTest {
    @Test
    public void mainTest() {
        MiraiConsoleTerminalLoader.INSTANCE.startAsDaemon(new MiraiConsoleImplementationTerminal());
        PluginManager.INSTANCE.loadPlugin(App.INSTANCE);
        PluginManager.INSTANCE.enablePlugin(App.INSTANCE);
        while (true);
    }
}

import net.mamoe.mirai.console.plugin.PluginManager;
import net.mamoe.mirai.console.terminal.MiraiConsoleImplementationTerminal;
import net.mamoe.mirai.console.terminal.MiraiConsoleTerminalLoader;
import org.junit.Test;
import plugin.App;

import java.nio.file.Path;
import java.util.Scanner;

public class MyTest {
    @Test
    public void mainTest() {
        Scanner scanner = new Scanner(System.in);
        MiraiConsoleTerminalLoader.INSTANCE.startAsDaemon(new MiraiConsoleImplementationTerminal());
        PluginManager.INSTANCE.loadPlugin(App.INSTANCE);
        PluginManager.INSTANCE.enablePlugin(App.INSTANCE);
        String input = scanner.nextLine();
        while (true) {
            if (input.equals("exit")) {
                return;
            }
        }
    }
}

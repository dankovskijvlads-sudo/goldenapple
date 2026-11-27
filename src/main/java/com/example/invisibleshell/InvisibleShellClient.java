package com.example.invisibleshell;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.lwjgl.glfw.GLFW;

public class InvisibleShellClient implements ClientModInitializer {
    /** Включён ли показ контура (переключается клавишей J). */
    public static boolean shellEnabled = false;

    /** Радиус (в блоках), в котором показываются контуры невидимых игроков. */
    public static final double RADIUS = 64.0;

    private static boolean wasDown = false;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.getWindow() == null) return;

            // Клавиша J работает только когда не открыт чат/меню.
            boolean down = client.currentScreen == null
                    && GLFW.glfwGetKey(client.getWindow().getHandle(), GLFW.GLFW_KEY_J) == GLFW.GLFW_PRESS;

            if (down && !wasDown) {
                shellEnabled = !shellEnabled;
            }
            wasDown = down;
        });
    }
}

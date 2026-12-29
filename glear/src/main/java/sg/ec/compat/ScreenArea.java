package sg.ec.compat;

import net.minecraft.client.gui.navigation.ScreenRectangle;

/** Порт 1.21.4: в 1.21.4 ScreenArea отсутствует; интерфейс повторяет bounds(). */
public interface ScreenArea {
   ScreenRectangle bounds();
}

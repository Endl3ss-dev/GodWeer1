package sg.ec.compat;

import com.mojang.blaze3d.platform.Window;

/**
 * Порт 1.21.4: в 1.21.4 курсорного API нет (появилось в 26.x).
 * Заглушка сохраняет компиляцию ModuleBrowserScreen; select() — no-op.
 */
public class CursorType {
   public static final CursorType DEFAULT = new CursorType();

   private CursorType() {
   }

   public static CursorType createStandardCursor(int id, String nameHint, CursorType base) {
      return new CursorType();
   }

   public void select(Window window) {
   }
}

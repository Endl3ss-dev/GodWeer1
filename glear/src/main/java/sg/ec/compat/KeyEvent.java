package sg.ec.compat;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 net.minecraft.client.input.KeyEvent.
 * Поля повторяют семантику 26.x; input() — алиас key() (код клавиши GLFW, как в KeyboardHandlerMixin glear).
 */
public record KeyEvent(int key, int scancode, int action, int modifiers) {
   public int input() {
      return this.key;
   }
}

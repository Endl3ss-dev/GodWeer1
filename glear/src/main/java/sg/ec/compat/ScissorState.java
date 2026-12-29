package sg.ec.compat;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 com.mojang.blaze3d.systems.ScissorState.
 */
public record ScissorState(boolean enabled, int x, int y, int width, int height) {
   public static final ScissorState DISABLED = new ScissorState(false, 0, 0, 0, 0);

   public boolean enabled() {
      return this.enabled;
   }
}

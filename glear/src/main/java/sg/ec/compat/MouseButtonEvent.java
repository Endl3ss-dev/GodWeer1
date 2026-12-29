package sg.ec.compat;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 net.minecraft.client.input.MouseButtonEvent.
 * button() делегирует в buttonInfo, как в 26.x.
 */
public record MouseButtonEvent(double x, double y, MouseButtonInfo buttonInfo, int action, int modifiers) {
   public int button() {
      return this.buttonInfo != null ? this.buttonInfo.button() : -1;
   }
}

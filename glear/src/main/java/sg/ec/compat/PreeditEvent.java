package sg.ec.compat;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 net.minecraft.client.input.PreeditEvent.
 * В 1.21.4 IME-преэдита нет; тип сохранён для совместимости сигнатур экрана бота.
 */
public record PreeditEvent(String text, int selectionStart, int selectionLength) {
   public PreeditEvent(String text) {
      this(text, 0, 0);
   }
}

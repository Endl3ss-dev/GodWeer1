package sg.ec.compat;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 net.minecraft.client.input.CharacterEvent.
 */
public record CharacterEvent(int codepoint, int modifiers) {
   public String codepointAsString() {
      return new String(Character.toChars(this.codepoint));
   }
}

package offline.safety;

public final class Disabled {
   public static void reject() {
      throw new SecurityException("This offline client has disabled external processes and screen capture.");
   }
}

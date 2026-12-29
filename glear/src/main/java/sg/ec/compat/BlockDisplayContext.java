package sg.ec.compat;

/** Порт 1.21.4: в 1.21.4 BlockDisplayContext отсутствует. */
public final class BlockDisplayContext {
   private static final BlockDisplayContext INSTANCE = new BlockDisplayContext();

   private BlockDisplayContext() {
   }

   public static BlockDisplayContext create() {
      return INSTANCE;
   }
}

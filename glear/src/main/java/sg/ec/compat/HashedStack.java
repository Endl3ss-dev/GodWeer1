package sg.ec.compat;

/** Порт 1.21.4: в 1.21.4 HashedStack отсутствует (пакет клика несёт голый ItemStack). */
public record HashedStack(net.minecraft.world.item.ItemStack stack, byte[] hash) {
   public static HashedStack create(net.minecraft.world.item.ItemStack stack, Object ops) {
      return new HashedStack(stack, new byte[0]);
   }
}

package sg.ec.compat;

/** Порт 1.21.4: замена отсутствующего в 1.21.4 net.minecraft.util.LightCoordsUtil. */
public final class LightCoordsUtil {
   private LightCoordsUtil() {
   }

   public static int block(int packedLight) {
      return packedLight & 0xFFFF;
   }

   public static int sky(int packedLight) {
      return (packedLight >> 16) & 0xFFFF;
   }

   public static int pack(int block, int sky) {
      return (sky << 16) | (block & 0xFFFF);
   }

   public static int fullbright(int packedLight) {
      return pack(15, 15);
   }

   public interface BrightnessGetter {
      int getBrightness(int layer, net.minecraft.core.BlockPos pos);
   }
}

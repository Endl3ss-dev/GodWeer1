package baritone.utils.schematic.litematica;

import baritone.api.schematic.IStaticSchematic;
import baritone.api.utils.Pair;
import net.minecraft.core.Vec3i;

public final class LitematicaHelper {
   public static boolean isLitematicaPresent() {
      try {
         Class.forName("fi.dy.masa.litematica.Litematica");
         return true;
      } catch (NoClassDefFoundError | ClassNotFoundException var1) {
         return false;
      }
   }

   public static boolean hasLoadedSchematic(int var0) {
      return false;
   }

   public static Pair<IStaticSchematic, Vec3i> getSchematic(int var0) {
      return null;
   }
}

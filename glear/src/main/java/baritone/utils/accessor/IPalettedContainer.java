package baritone.utils.accessor;

import net.minecraft.util.BitStorage;
import net.minecraft.world.level.chunk.Palette;

public interface IPalettedContainer<T> {
   BitStorage getStorage();

   Palette<T> getPalette();

   public interface IData<T> {
      BitStorage getStorage();

      Palette<T> getPalette();
   }
}

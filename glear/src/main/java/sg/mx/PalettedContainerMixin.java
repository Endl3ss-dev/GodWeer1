package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import baritone.utils.accessor.IPalettedContainer;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;
import net.minecraft.util.BitStorage;
import net.minecraft.world.level.chunk.Palette;
import net.minecraft.world.level.chunk.PalettedContainer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({PalettedContainer.class})
public abstract class PalettedContainerMixin<T> implements IPalettedContainer<T> {
   private static final MethodHandle DATA_GETTER;
   private static final String хВю = new String("PalettedContainer has more than one Data field.");
   private static final String хВм = new String("PalettedContainer has no Data field.");
   private static final String хВь = new String("PalettedContainer may not access its own field?!");

   @Override
   public Palette<T> getPalette() {
      return this.data().getPalette();
   }

   @Override
   public BitStorage getStorage() {
      return this.data().getStorage();
   }

   @Unique
   private IPalettedContainer.IData<T> data() {
      try {
         return (IPalettedContainer.IData<T>)(Object)DATA_GETTER.invoke((PalettedContainer)((PalettedContainer)(Object)this));
      } catch (Throwable var2) {
         throw (RuntimeException)sneaky(var2, RuntimeException.class);
      }
   }

   @Unique
   @SuppressWarnings("unchecked")
   private static <T extends Throwable> T sneaky(Throwable var0, Class<T> var1) throws T {
      throw (T)var0;
   }

   static {
      Field var0 = null;

      for (Field var4 : PalettedContainer.class.getDeclaredFields()) {
         Class var5 = var4.getType();
         if (IPalettedContainer.IData.class.isAssignableFrom(var5) && (var4.getModifiers() & 24) == 0 && !var4.isSynthetic()) {
            if (var0 != null) {
               throw new IllegalStateException(хВю);
            }

            var0 = var4;
         }
      }

      if (var0 == null) {
         throw new IllegalStateException(хВм);
      } else {
         MethodHandle var7;
         try {
            var7 = MethodHandles.lookup().unreflectGetter(var0);
         } catch (IllegalAccessException var6) {
            throw new IllegalStateException(хВь, var6);
         }

         MethodType var8 = MethodType.methodType(IPalettedContainer.IData.class, PalettedContainer.class);
         DATA_GETTER = MethodHandles.explicitCastArguments(var7, var8);
      }
   }
}

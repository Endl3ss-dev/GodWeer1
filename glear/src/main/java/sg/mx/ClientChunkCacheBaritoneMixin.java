package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import baritone.utils.accessor.IChunkArray;
import baritone.utils.accessor.IClientChunkProvider;
import java.lang.reflect.Field;
import java.util.Arrays;
import net.minecraft.client.multiplayer.ClientChunkCache;
import net.minecraft.client.multiplayer.ClientLevel;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({ClientChunkCache.class})
public class ClientChunkCacheBaritoneMixin implements IClientChunkProvider {
   @Final
   @Shadow
   ClientLevel level;

   @Override
   public ClientChunkCache createThreadSafeCopy() {
      IChunkArray source = this.extractReferenceArray();
      ClientChunkCache copy = new ClientChunkCache(this.level, source.viewDistance() - 3);
      IChunkArray destination = ((IClientChunkProvider)copy).extractReferenceArray();
      destination.copyFrom(source);
      if (destination.viewDistance() != source.viewDistance()) {
         throw new IllegalStateException(destination.viewDistance() + " " + source.viewDistance());
      } else {
         return copy;
      }
   }

   @Override
   public IChunkArray extractReferenceArray() {
      for (Field storageField : ClientChunkCache.class.getDeclaredFields()) {
         if (IChunkArray.class.isAssignableFrom(storageField.getType())) {
            try {
               return (IChunkArray)storageField.get(this);
            } catch (IllegalAccessException var6) {
               throw new RuntimeException(var6);
            }
         }
      }

      throw new RuntimeException(Arrays.toString((Object[])ClientChunkCache.class.getDeclaredFields()));
   }
}

package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher.RenderSection;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;

public final class ChunkAnimationController {
   private final Minecraft а = Minecraft.getInstance();
   private final WeakHashMap<Object, ChunkAnimationController.SectionAnimationState> З = new WeakHashMap<>();
   private ClientLevel П;
   private static final String ЕЙЗ = new String("По направлению");
   private static final double ЕЙН = 1000000.0;
   private static final String ЕЙЩ = new String("От горизонта");
   private static final String ЕЙа = new String("Снизу");
   private static final String ЕЙс = new String("Сверху");
   private static final String ЕЙх = new String("Сверху");
   private static final String ЕЙ必 = new String("От игрока");
   private static final String ЕЙП = new String("По направлению");
   private static final double ЕЙф = 8.0;
   private static final double ЕЙл = 8.0;
   private static final String ЕЙД = new String("Quad");
   private static final String ЕЙШ = new String("Cubic");
   private static final String ЕЙР = new String("Quart");
   private static final String ЕЙз = new String("Quint");
   private static final String ЕЙр = new String("Expo");
   private static final String ЕЙГ = new String("Sine");
   private static final String ЕЙт = new String("Circ");
   private static final String ЕЙА = new String("Back");
   private static final String ЕЙг = new String("Bounce");
   private static final String ЕЙЖ = new String("Elastic");

   public Vec3 method_32(RenderSection var1, BetterMinecraftModule var2) {
      return this.method_32(var1, var1.getRenderOrigin(), var2);
   }

   private Direction method_32(BlockPos var1) {
      double var2 = this.а.player.getX() - (double)var1.getX() - 8.0;
      double var4 = this.а.player.getZ() - (double)var1.getZ() - 8.0;
      return Math.abs(var2) > Math.abs(var4) ? (var2 > 0.0 ? Direction.EAST : Direction.WEST) : (var4 > 0.0 ? Direction.SOUTH : Direction.NORTH);
   }

   public void method_32(Object var1, BlockPos var2) {
      this.РН();
      if (this.а.player != null && this.а.level != null) {
         this.З.put(var1, new ChunkAnimationController.SectionAnimationState(var2.asLong(), this.method_32(var2)));
      }
   }

   public static double method_32(String var0, double var1) {
      double var3 = Math.clamp(var1, 0.0, 1.0);

      return switch (var0) {
         case "Quad" -> DoubleEasings.QUAD_OUT.к(var3);
         case "Cubic" -> DoubleEasings.CUBIC_OUT.к(var3);
         case "Quart" -> DoubleEasings.QUART_OUT.к(var3);
         case "Quint" -> DoubleEasings.QUINT_OUT.к(var3);
         case "Expo" -> DoubleEasings.EXPO_OUT.к(var3);
         case "Sine" -> DoubleEasings.SINE_OUT.к(var3);
         case "Circ" -> Math.sqrt(1.0 - (var3 - 1.0) * (var3 - 1.0));
         case "Back" -> DoubleEasings.BACK_OUT.к(var3);
         case "Bounce" -> DoubleEasings.BOUNCE_OUT.к(var3);
         case "Elastic" -> DoubleEasings.ELASTIC_OUT.к(var3);
         default -> var3;
      };
   }

   private void РН() {
      if (this.П != this.а.level) {
         this.З.clear();
         this.П = this.а.level;
      }
   }

   public Vec3 method_32(Object var1, BlockPos var2, BetterMinecraftModule var3) {
      this.РН();
      if (var3.isEnabled() && var3.chunkAnimationSetting.getValue() && this.а.player != null && this.а.level != null) {
         ChunkAnimationController.SectionAnimationState var4 = this.З.get(var1);
         if (var4 == null || var4.Щж != var2.asLong()) {
            this.method_32(var1, var2);
            var4 = this.З.get(var1);
         }

         long var5 = System.nanoTime();
         if (var4.Щщ == 0L) {
            var4.Щщ = var5;
            if (var3.chunkDirectionSetting.is(ЕЙЗ)) {
               var4.Щ = this.method_32(var2);
            }
         }

         double var7 = Math.min(1.0, (double)(var5 - var4.Щщ) / ((double)var3.chunkAnimationDurationSetting.getValue().floatValue() * 1000000.0));
         if (var7 >= 1.0) {
            return Vec3.ZERO;
         } else {
            double var9 = 1.0 - method_32(var3.chunkInterpolationSetting.getSelectedOption().getName(), var7);
            String var11 = var3.chunkDirectionSetting.getSelectedOption().getName();
            if (var11.equals(ЕЙЩ)) {
               var11 = var2.getY() < this.а.level.getSeaLevel() ? ЕЙа : ЕЙс;
            }
            return switch (var11) {
               case "Сверху" -> new Vec3(0.0, (double)(this.а.level.getMinY() + this.а.level.getHeight() - var2.getY()) * var9, 0.0);
               case "От игрока", "По направлению" -> new Vec3((double)(-var4.Щ.getStepX() * 200) * var9, 0.0, (double)(-var4.Щ.getStepZ() * 200) * var9);
               default -> new Vec3(0.0, (double)(this.а.level.getMinY() - var2.getY()) * var9, 0.0);
            };
         }
      } else {
         this.РС();
         return Vec3.ZERO;
      }
   }

   public void РС() {
      // Вызывается на каждую секцию рендера каждый кадр, пока модуль выключен. clear() на
      // WeakHashMap не бесплатен (внутри expungeStaleEntries), поэтому пустую карту не трогаем.
      if (!this.З.isEmpty() || this.П != null) {
         this.З.clear();
         this.П = null;
      }
   }

   public void method_32(RenderSection var1) {
      this.method_32(var1, var1.getRenderOrigin());
   }

   private static final class SectionAnimationState {
      private final long Щж;
      private long Щщ;
      private Direction Щ;

      private SectionAnimationState(long var1, Direction var3) {
         this.Щж = var1;
         this.Щ = var3;
      }
   }
}

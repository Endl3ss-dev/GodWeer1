package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Arrays;
import java.util.Objects;
import net.minecraft.world.entity.Entity;

public final class FrameTimingService extends ClientService implements MinecraftAccess {
   private static final int Нс = 120;
   private static final FrameTimingService Н = new FrameTimingService();
   private final float[] Д = new float[120];
   private int Нх;
   private int Н必;
   private long ЕА;
   private long Ег;
   private float ЗХ;
   private int НП;
   private int Нф;
   private int Нл;
   private int НД;
   private long ЕЖ;
   private final EventListener<HudRenderEvent> ы = new EventListener<HudRenderEvent>() {
      {
         Objects.requireNonNull(FrameTimingService.this);
      }

      public void onEvent(HudRenderEvent event) {
         this.handleEvent(event);
      }

      public void handleEvent(HudRenderEvent event) {
         FrameTimingService.this.Ег = System.nanoTime();
         FrameTimingService.this.Эц();
         FrameTimingService.this.Эо();
      }

      @Override
      public int getPriority() {
         return 10000;
      }
   };
   private final EventListener<HudRenderEvent> ш = new EventListener<HudRenderEvent>() {
      private static final float сЬ4 = 1000000.0F;

      {
         Objects.requireNonNull(FrameTimingService.this);
      }

      @Override
      public int getPriority() {
         return -10000;
      }

      public void onEvent(HudRenderEvent event) {
         this.handleEvent(event);
      }

      public void handleEvent(HudRenderEvent event) {
         if (FrameTimingService.this.Ег != 0L) {
            FrameTimingService.this.ЗХ = (float)(System.nanoTime() - FrameTimingService.this.Ег) / 1000000.0F;
         }
      }
   };
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener = var1 -> this.НП++;
   private final EventListener<PacketSendEvent> packetSendEventListener = var1 -> this.Нф++;
   private static final float Еяф = 250.0F;
   private static final float Еял = 1000000.0F;
   private static final long ЕяД = 1000L;
   private static final float ЕяШ = 0.5F;
   private static final float ЕяР = 1000.0F;
   private static final long Еяз = 1048576L;
   private static final long Еяр = 1048576L;

   public float ВС() {
      return this.ЗХ;
   }

   private void Эо() {
      long var1 = System.currentTimeMillis();
      if (this.ЕЖ == 0L) {
         this.ЕЖ = var1;
      }

      if (var1 - this.ЕЖ >= 1000L) {
         this.Нл = this.НП;
         this.НД = this.Нф;
         this.НП = 0;
         this.Нф = 0;
         this.ЕЖ = var1;
      }
   }

   private void Эц() {
      long var1 = System.nanoTime();
      if (this.ЕА != 0L) {
         float var3 = Math.min(250.0F, (float)(var1 - this.ЕА) / 1000000.0F);
         this.Д[this.Нх] = var3;
         this.Нх = (this.Нх + 1) % 120;
         this.Н必 = Math.min(120, this.Н必 + 1);
      }

      this.ЕА = var1;
   }

   public float Вя() {
      if (this.Н必 == 0) {
         return 0.0F;
      } else {
         float[] var1 = this.method_42d__floatArray1();
         Arrays.sort(var1);
         int var2 = Math.max(0, var1.length - 1 - Math.max(1, var1.length / 100));
         float var3 = Math.max(0.5F, var1[var2]);
         return 1000.0F / var3;
      }
   }

   private FrameTimingService() {
   }

   public int method_436__int() {
      return MC != null && MC.player != null ? ClientDisplayInfo.getLatency(MC.player) : 0;
   }

   public float[] method_42d__floatArray1() {
      float[] var1 = new float[this.Н必];
      int var2 = (this.Нх - this.Н必 + 120) % 120;

      for (int var3 = 0; var3 < this.Н必; var3++) {
         var1[var3] = this.Д[(var2 + var3) % 120];
      }

      return var1;
   }

   public long method_418__long() {
      Runtime var1 = Runtime.getRuntime();
      return (var1.totalMemory() - var1.freeMemory()) / 1048576L;
   }

   public static FrameTimingService method_449__s8YpgJe8Tuu3xZqN_1olpydi() {
      return Н;
   }

   public int method_41d__int() {
      return MC == null ? 0 : MC.getFps();
   }

   public int method_31() {
      if (MC != null && MC.level != null) {
         int var1 = 0;

         for (Entity var3 : MC.level.entitiesForRendering()) {
            var1++;
         }

         return var1;
      } else {
         return 0;
      }
   }

   public int method_444__int() {
      return this.Нл;
   }

   public int method_433__int() {
      return this.НД;
   }

   public float В必() {
      if (this.Н必 == 0) {
         return 0.0F;
      } else {
         float var1 = 0.0F;

         for (int var2 = 0; var2 < this.Н必; var2++) {
            var1 += this.Д[var2];
         }

         return var1 / (float)this.Н必;
      }
   }

   public long method_44e__long() {
      return Runtime.getRuntime().maxMemory() / 1048576L;
   }
}

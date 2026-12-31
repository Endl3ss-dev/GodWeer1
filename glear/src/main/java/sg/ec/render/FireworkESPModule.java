package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector2f;

public final class FireworkESPModule extends Module {
   private final BooleanSetting showTimeSetting;
   private final BooleanSetting themeColorSetting;
   private final ColorSetting colorSetting;
   private final SliderSetting markerDurationSetting;
   private final SliderSetting mergeRadiusSetting;
   private final Queue<Vec3> Ш;
   private final List<FireworkESPModule.ExplosionTrace> Нр;
   private ClientLevel 弟;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<HudRenderEvent> hudRenderEventListener;
   private static final String MODULE_NAME = new String("FireworkESP");
   private static final String MODULE_DESCRIPTION = new String("Показывает места запуска фейерверков");
   private static final String хОЮ = new String("Показывать время");
   private static final String хОъ = new String("Цвет темы");
   private static final String хОЛ = new String("Цвет");
   private static final int хОO = -9905665;
   private static final String хОТ = new String("Время метки");
   private static final float хОЧ = 8.0F;
   private static final float хОв = 3.0F;
   private static final float хОж = 20.0F;
   private static final float хОщ = 0.5F;
   private static final String хО7 = new String("Радиус объединения");
   private static final float хОl = 5.0F;
   private static final float хОо = 12.0F;
   private static final float хОЪ = 0.5F;
   private static final float хОй = 1000.0F;
   private static final float хОЯ = 1000.0F;
   private static final double хОЦ = 0.5;
   private static final float хО4 = 0.002F;
   private static final String хОя = new String("%.1fс");
   private static final double хО5 = 1000.0;
   private static final float хОэ = 0.92F;
   private static final float хО2 = 0.08F;
   private static final float хО6 = 16.0F;
   private static final float хО8 = 28.0F;
   private static final float хОю = 6.0F;
   private static final float хОм = 5.0F;
   private static final float хОь = 12.0F;
   private static final float хОи = 25.0F;
   private static final float хОе = 10.0F;
   private static final float хОМ = 0.5F;
   private static final float хОч = 0.5F;
   private static final float хОп = 4.0F;
   private static final float хОЫ = 4.0F;
   private static final float хО诶 = 14.0F;
   private static final float хОБ = 145.0F;
   private static final float хО西 = 10.0F;
   private static final float хОК = 180.0F;
   private static final float хО弟 = 7.0F;
   private static final float хОО = 105.0F;
   private static final float хОВ = 0.5F;
   private static final float хОЬ = 6.0F;
   private static final float хОУ = 0.5F;
   private static final float хОб = 255.0F;
   private static final float хОС = 5.0F;
   private static final float хОд = 0.5F;
   private static final float хОИ = 255.0F;
   private static final float хО9 = 0.0025F;
   private static final float хОк = 0.5F;
   private static final long хО3 = 420L;

   @Override
   public void onDisable() {
      this.ХМ();
   }

   public FireworkESPModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.showTimeSetting = new BooleanSetting(хОЮ, true);
      this.themeColorSetting = new BooleanSetting(хОъ, true);
      this.colorSetting = new ColorSetting(хОЛ, false, -9905665).visibleWhen(() -> !this.themeColorSetting.getValue());
      this.markerDurationSetting = new SliderSetting(хОТ, 8.0F, 3.0F, 20.0F).withStep(0.5F);
      this.mergeRadiusSetting = new SliderSetting(хО7, 5.0F, 1.0F, 12.0F).withStep(0.5F);
      this.Ш = new ConcurrentLinkedQueue<>();
      this.Нр = new ArrayList<>();
      this.packetReceiveEventListener = this::Вн;
      this.playerTickEventListener = this::Еы;
      this.hudRenderEventListener = this::В1;
      this.addSettings(new Setting[]{this.showTimeSetting, this.themeColorSetting, this.colorSetting, this.markerDurationSetting, this.mergeRadiusSetting});
   }

   private void ХМ() {
      this.Ш.clear();
      this.Нр.clear();
      this.弟 = null;
   }

   private void Вн(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundSoundPacket var2 && var2.getSound().value() == SoundEvents.FIREWORK_ROCKET_LAUNCH) {
         this.Ш.add(new Vec3(var2.getX(), var2.getY(), var2.getZ()));
      }
   }

   private void р(Vec3 var1) {
      double var2 = (double)(this.mergeRadiusSetting.getValue() * this.mergeRadiusSetting.getValue());
      long var4 = System.currentTimeMillis();

      for (FireworkESPModule.ExplosionTrace var7 : this.Нр) {
         if (var4 - var7.必П < var7.必ф && var7.Ею.distanceToSqr(var1) <= var2) {
            var7.йм((long)(this.markerDurationSetting.getValue() * 1000.0F));
            return;
         }
      }

      this.Нр.add(new FireworkESPModule.ExplosionTrace(var1, (long)(this.markerDurationSetting.getValue() * 1000.0F)));
   }

   private void Еы(PlayerTickEvent var1) {
      if (MC.level != null && MC.player != null) {
         if (this.弟 != MC.level) {
            this.ХМ();
            this.弟 = MC.level;
         }

         Vec3 var2;
         while ((var2 = this.Ш.poll()) != null) {
            this.р(var2);
         }

         long var3 = System.currentTimeMillis();
         this.Нр.removeIf(var2x -> var3 - var2x.必П > var2x.必ф + 420L);
      } else {
         this.ХМ();
      }
   }

   private int Е(FireworkESPModule.ExplosionTrace var1, long var2) {
      if (!this.themeColorSetting.getValue()) {
         return this.colorSetting.getValue();
      } else {
         float var4 = (Mth.sin((double)((float)(var2 - var1.必П) * 0.0025F)) + 1.0F) * 0.5F;
         return ColorUtils.lerpRgbaVector(ThemeEditor.Я(ThemeColorRole.MAIN), ThemeEditor.Я(ThemeColorRole.MAIN_TWO), var4);
      }
   }

   private int Г(int var1, int var2) {
      return ColorUtils.packArgb(ColorUtils.red(var1), ColorUtils.green(var1), ColorUtils.blue(var1), (double)Mth.clamp(var2, 0, 255));
   }

   private void В1(HudRenderEvent var1) {
      if (var1.getGraphics() != null && !this.Нр.isEmpty() && MC.player != null) {
         GuiRenderContext.setMatrix(new Matrix4f());
         long var2 = System.currentTimeMillis();

         for (FireworkESPModule.ExplosionTrace var5 : this.Нр) {
            Vector2f var6 = ScreenProjection.projectToScreen(var5.Ею.add(0.0, 0.5, 0.0));
            if (var6 != null) {
               float var7 = var5.O(var2);
               if (!(var7 <= 0.002F)) {
                  float var8 = var5.е(var2);
                  int var9 = this.Е(var5, var2);
                  String var10 = String.format(Locale.ROOT, Localization.translate(хОя), Math.max(0.0, (double)(var5.必ф - (var2 - var5.必П)) / 1000.0));
                  String var11 = this.showTimeSetting.getValue() ? var10 : "";
                  byte var12 = 11;
                  float var13 = 0.92F + 0.08F * var8;
                  float var14 = 16.0F * var13;
                  float var15 = var11.isEmpty() ? 0.0F : GuiRenderContext.getTextWidth(SdfFonts.medium(), var11, var12);
                  float var16 = var11.isEmpty() ? 28.0F : 6.0F + var14 + 5.0F + var15 + 12.0F;
                  float var17 = 25.0F;
                  float var18 = (1.0F - var8) * 10.0F;
                  float var19 = var6.x - var16 * 0.5F;
                  float var20 = var6.y - var17 * 0.5F + var18;
                  GuiRenderContext.drawShadow(var19 - 2.0F, var20 - 2.0F, var16 + 4.0F, var17 + 4.0F, 14.0F, this.Г(var9, Math.round(145.0F * var7)));
                  GuiRenderContext.drawShadow(var19, var20, var16, var17, 10.0F, ColorUtils.packArgb(0, 0, 0, (double)Math.round(180.0F * var7)));
                  GuiRenderContext.drawRoundedRect(var19, var20, var16, var17, 7.0F, ColorUtils.packArgb(8, 13, 22, (double)Math.round(105.0F * var7)));
                  float var21 = var11.isEmpty() ? var19 + (var16 - var14) * 0.5F : var19 + 6.0F;
                  float var22 = var20 + (var17 - var14) * 0.5F;
                  GuiRenderContext.setOpacity(var7 * 255.0F);

                  try {
                     GuiRenderContext.drawItem(Items.FIREWORK_ROCKET.getDefaultInstance(), var21, var22, var13, false);
                  } finally {
                     GuiRenderContext.resetOpacity();
                  }

                  if (!var11.isEmpty()) {
                     float var23 = var21 + var14 + 5.0F;
                     float var24 = GuiRenderContext.getCenteredY(SdfFonts.medium(), var20 + var17 * 0.5F, (float)var12);
                     GuiRenderContext.drawText(
                        SdfFonts.medium(), var11, var23, var24, var12, ColorUtils.packArgb(238, 247, 255, (double)Math.round(255.0F * var7))
                     );
                  }
               }
            }
         }
      }
   }

   private static final class ExplosionTrace {
      private final Vec3 Ею;
      private long 必П = System.currentTimeMillis();
      private long 必ф;
      private static final float сЭх = 260.0F;
      private static final double сЭ必 = 3.0;
      private static final float сЭП = 420.0F;

      private ExplosionTrace(Vec3 var1, long var2) {
         this.Ею = var1;
         this.必ф = var2;
      }

      private float O(long var1) {
         long var3 = var1 - this.必П;
         if (var3 <= this.必ф) {
            return this.е(var1);
         } else {
            float var5 = 1.0F - Mth.clamp((float)(var3 - this.必ф) / 420.0F, 0.0F, 1.0F);
            return var5 * var5;
         }
      }

      private float е(long var1) {
         float var3 = Mth.clamp((float)(var1 - this.必П) / 260.0F, 0.0F, 1.0F);
         return 1.0F - (float)Math.pow((double)(1.0F - var3), 3.0);
      }

      private void йм(long var1) {
         this.必П = System.currentTimeMillis();
         this.必ф = var1;
      }
   }
}

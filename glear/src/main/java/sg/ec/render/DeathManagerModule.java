package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class DeathManagerModule extends Module {
   private static final float р衣 = 12.0F;
   private static final float рХ = 0.0F;
   private static final float р1 = 0.0F;
   private static final float рн = 0.0F;
   private static final float р_ = 0.0F;
   private final SliderSetting lifetimeSetting;
   private final BooleanSetting playersSetting;
   private final BooleanSetting mobsSetting;
   private final List<DeathManagerModule.DeathMarker> НН;
   private final Set<Integer> ЕЙ;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<HudRenderEvent> hudRenderEventListener;
   private static final String MODULE_NAME = new String("DeathManager");
   private static final String MODULE_DESCRIPTION = new String("Метка на месте смерти");
   private static final String а诶ю = new String("Время жизни");
   private static final float а诶м = 15000.0F;
   private static final float а诶ь = 2000.0F;
   private static final float а诶и = 20000.0F;
   private static final float а诶е = 100.0F;
   private static final String а诶М = new String("Игроки");
   private static final String а诶ч = new String("Мобы");
   private static final String а诶п = new String("%.1f, %.1f, %.1f");
   private static final double а诶Ы = 0.15;
   private static final float а诶诶 = 0.12F;
   private static final String а诶Б = new String("DEAD");
   private static final String а诶西 = new String("XYZ");
   private static final float а诶К = 13.0F;
   private static final float а诶弟 = 12.0F;
   private static final float а诶О = 14.0F;
   private static final String а诶В = new String("I");
   private static final float а诶Ь = 7.0F;
   private static final float а诶У = 10.0F;
   private static final float а诶б = 8.0F;
   private static final float а诶С = 116.0F;
   private static final float а诶д = 20.0F;
   private static final float а诶И = 51.4F;
   private static final float а诶9 = 4.0F;
   private static final float а诶к = 255.0F;
   private static final float а诶3 = 12.0F;
   private static final double а诶衣 = 255.0;
   private static final float а诶Х = 10.0F;
   private static final float а诶1 = 5.0F;
   private static final String а诶н = new String("I");
   private static final float а诶_ = 7.0F;
   private static final float а诶0 = 10.0F;
   private static final float а诶у = 22.0F;
   private static final float а诶I = 0.5F;
   private static final float а诶ы = 0.5F;
   private static final double а诶ш = 700.0;
   private static final float а诶ц = 0.55F;
   private static final float аБЕ = 10.0F;
   private static final float аБЗ = 20.0F;
   private static final float аБН = 1.4F;
   private static final float аБЩ = 1.4F;
   private static final float аБа = 5.0F;
   private static final float аБс = 10.0F;
   private static final float аБх = 10.0F;

   private void method_30_32(HudRenderEvent var1) {
      if (!this.НН.isEmpty() && var1.getGraphics() != null) {
         long var2 = System.currentTimeMillis();

         for (DeathManagerModule.DeathMarker sx : this.НН) {
            float sxx = sx.Л(var2);
            sxx *= sxx;
            if (!(sxx <= 0.12F)) {
               Vector2f sxxx = ScreenProjection.projectToScreen(sx.Щ);
               if (sxxx != null) {
                  String sxxxx = а诶Б;
                  String sxxxxx = sx.field_33;
                  String sxxxxxx = а诶西;
                  String sxxxxxxx = sx.衣;
                  float sxxxxxxxx = 13.0F;
                  float sxxxxxxxxx = 12.0F;
                  float sxxxxxxxxxx = 14.0F;
                  float sxxxxxxxxxxx = GuiRenderContext.getTextWidth(SdfFonts.medium(), sxxxx, (int)sxxxxxxxx);
                  float sxxxxxxxxxxxx = GuiRenderContext.getTextWidth(SdfFonts.medium(), sxxxxx, (int)sxxxxxxxx);
                  float sxxxxxxxxxxxxx = GuiRenderContext.getTextWidth(SdfFonts.medium(), sxxxxxxx, (int)sxxxxxxxxx);
                  float sxxxxxxxxxxxxxx = GuiRenderContext.getTextWidth(SdfFonts.icons(), а诶В, (int)sxxxxxxxxxx);
                  float sxxxxxxxxxxxxxxx = sxxxxxxxxxxxxxx + 7.0F + sxxxxxxxxxxx + 10.0F + sxxxxxxxxxxxx;
                  float sxxxxxxxxxxxxxxxx = GuiRenderContext.getTextWidth(SdfFonts.medium(), sxxxxxx, (int)sxxxxxxxxx) + 8.0F + sxxxxxxxxxxxxx;
                  float sxxxxxxxxxxxxxxxxx = Math.max(116.0F, Math.max(sxxxxxxxxxxxxxxx, sxxxxxxxxxxxxxxxx) + 20.0F);
                  float sxxxxxxxxxxxxxxxxxx = 51.4F;
                  float sxxxxxxxxxxxxxxxxxxx = sxxx.x - sxxxxxxxxxxxxxxxxx / 2.0F;
                  float sxxxxxxxxxxxxxxxxxxxx = sxxx.y - sxxxxxxxxxxxxxxxxxx - 4.0F;
                  GuiRenderContext.setOpacity(255.0F * sxx);
                  GuiRenderContext.drawPanel(sxxxxxxxxxxxxxxxxxxx, sxxxxxxxxxxxxxxxxxxxx, sxxxxxxxxxxxxxxxxx, sxxxxxxxxxxxxxxxxxx, 12.0F);
                  int sxxxxxxxxxxxxxxxxxxxxx = ThemeEditor.Я(ThemeColorRole.MAIN);
                  int sxxxxxxxxxxxxxxxxxxxxxx = ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT);
                  int sxxxxxxxxxxxxxxxxxxxxxxx = ThemeEditor.Я(ThemeColorRole.WINDOW_SUR_TEXT);
                  int sxxxxxxxxxxxxxxxxxxxxxxxx = ColorUtils.packArgb(255, 72, 88, 255.0);
                  float sxxxxxxxxxxxxxxxxxxxxxxxxx = sxxxxxxxxxxxxxxxxxxx + 10.0F;
                  float sxxxxxxxxxxxxxxxxxxxxxxxxxx = sxxxxxxxxxxxxxxxxxxxx + 5.0F;
                  GuiDrawing.beginBatch(SdfFonts.medium(), SdfFonts.icons());
                  GuiDrawing.drawText(
                     SdfFonts.icons(), а诶н, sxxxxxxxxxxxxxxxxxxxxxxxxx, sxxxxxxxxxxxxxxxxxxxxxxxxxx + 1.0F, (int)sxxxxxxxxxx, sxxxxxxxxxxxxxxxxxxxxx
                  );
                  sxxxxxxxxxxxxxxxxxxxxxxxxx += sxxxxxxxxxxxxxx + 7.0F;
                  GuiDrawing.drawText(
                     SdfFonts.medium(), sxxxx, sxxxxxxxxxxxxxxxxxxxxxxxxx, sxxxxxxxxxxxxxxxxxxxxxxxxxx, (int)sxxxxxxxx, sxxxxxxxxxxxxxxxxxxxxxxxx
                  );
                  sxxxxxxxxxxxxxxxxxxxxxxxxx += sxxxxxxxxxxx + 10.0F;
                  GuiDrawing.drawText(
                     SdfFonts.medium(), sxxxxx, sxxxxxxxxxxxxxxxxxxxxxxxxx, sxxxxxxxxxxxxxxxxxxxxxxxxxx, (int)sxxxxxxxx, sxxxxxxxxxxxxxxxxxxxxxx
                  );
                  float sxxxxxxxxxxxxxxxxxxxxxxxxxxx = sxxxxxxxxxxxxxxxxxxxx + 22.0F;
                  int sxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ColorUtils.withOpacity(
                     ColorUtils.lerpRgba(
                        sxxxxxxxxxxxxxxxxxxxxx,
                        ThemeEditor.Я(ThemeColorRole.MAIN_TWO),
                        0.5F + 0.5F * (float)Math.sin((double)System.currentTimeMillis() / 700.0)
                     ),
                     0.55F
                  );
                  int sxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ColorUtils.withOpacity(sxxxxxxxxxxxxxxxxxxxxx, 0.0F);
                  GuiDrawing.drawRoundedRect(
                     sxxxxxxxxxxxxxxxxxxx + 10.0F,
                     sxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     sxxxxxxxxxxxxxxxxx - 20.0F,
                     1.4F,
                     new Vector4f(0.0F),
                     new Vector4i(sxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, sxxxxxxxxxxxxxxxxxxxxxxxxxxxx, sxxxxxxxxxxxxxxxxxxxxxxxxxxxx, sxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  );
                  float sxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = sxxxxxxxxxxxxxxxxxxxxxxxxxxx + 1.4F + 5.0F;
                  GuiDrawing.drawText(
                     SdfFonts.medium(), sxxxxxx, sxxxxxxxxxxxxxxxxxxx + 10.0F, sxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, (int)sxxxxxxxxx, sxxxxxxxxxxxxxxxxxxxxx
                  );
                  GuiDrawing.drawText(
                     SdfFonts.medium(),
                     sxxxxxxx,
                     sxxxxxxxxxxxxxxxxxxx + sxxxxxxxxxxxxxxxxx - 10.0F - sxxxxxxxxxxxxx,
                     sxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     (int)sxxxxxxxxx,
                     sxxxxxxxxxxxxxxxxxxxxxxx
                  );
                  GuiDrawing.endBatch(SdfFonts.medium(), SdfFonts.icons());
                  GuiRenderContext.resetOpacity();
               }
            }
         }
      }
   }

   public DeathManagerModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.lifetimeSetting = new SliderSetting(а诶ю, 15000.0F, 2000.0F, 20000.0F).withStep(100.0F);
      this.playersSetting = new BooleanSetting(а诶М, true);
      this.mobsSetting = new BooleanSetting(а诶ч, false);
      this.НН = new ArrayList<>();
      this.ЕЙ = new HashSet<>();
      this.playerTickEventListener = this::method_30_42b;
      this.hudRenderEventListener = this::method_30_32;
      this.addSettings(new Setting[]{this.lifetimeSetting, this.playersSetting, this.mobsSetting});
   }

   private void method_30_42b(PlayerTickEvent var1) {
      if (MC.level == null || MC.player == null) {
         this.НН.clear();
         this.ЕЙ.clear();
      } else if (this.playersSetting.getValue() || this.mobsSetting.getValue()) {
         HashSet var2 = new HashSet();

         for (Entity var4 : MC.level.entitiesForRendering()) {
            if (var4 instanceof LivingEntity) {
               LivingEntity var5 = (LivingEntity)var4;
               var2.add(var5.getId());
               boolean var6 = var5 instanceof Player;
               if ((!var6 || this.playersSetting.getValue())
                  && (var6 || this.mobsSetting.getValue())
                  && (!(var5.getHealth() > 0.0F) || !var5.isAlive())
                  && this.ЕЙ.add(var5.getId())
                  && this.НН.size() < 35) {
                  Vec3 var7 = var5.position();
                  float var8 = var5.getBbHeight();
                  String var9 = var5.getDisplayName().getString();
                  String var10 = String.format(а诶п, var7.x, var7.y, var7.z);
                  this.НН
                     .add(
                        new DeathManagerModule.DeathMarker(
                           var5.getId(), var7.add(0.0, (double)var8 + 0.15, 0.0), var9, var10, (long)Math.round(this.lifetimeSetting.getValue())
                        )
                     );
               }
            }
         }

         for (DeathManagerModule.DeathMarker var13 : this.НН) {
            var2.add(var13.Ес);
         }

         this.ЕЙ.retainAll(var2);
         long var12 = System.currentTimeMillis();
         this.НН.removeIf(var2x -> var12 - var2x.м >= var2x.ь);
      }
   }

   @Override
   public void onDisable() {
      this.НН.clear();
      this.ЕЙ.clear();
   }

   private static final class DeathMarker {
      private final Vec3 Щ;
      private final String field_33;
      private final String 衣;
      private final long м = System.currentTimeMillis();
      private final long ь;
      private final int Ес;
      private static final float ЕУц = 0.08F;
      private static final float ЕбЕ = 0.2F;

      private DeathMarker(int var1, Vec3 var2, String var3, String var4, long var5) {
         this.Ес = var1;
         this.Щ = var2;
         this.field_33 = var3;
         this.衣 = var4;
         this.ь = var5;
      }

      private float Л(long var1) {
         float var3 = Mth.clamp((float)(var1 - this.м) / (float)this.ь, 0.0F, 1.0F);
         float var4 = Mth.clamp(var3 / 0.08F, 0.0F, 1.0F);
         float var5 = Mth.clamp((1.0F - var3) / 0.2F, 0.0F, 1.0F);
         return var4 * var5;
      }
   }
}

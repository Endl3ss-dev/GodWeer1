package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import com.mojang.math.Axis;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector4f;

public class HitMarkersModule extends Module {
   private static final String MODULE_NAME = new String("HitMarkers");
   private static final double сю = 0.3;
   private static final double см = 0.0;
   private static final double сь = 0.0;
   private static final double си = 0.0;
   private static final float ГЦ = 0.0F;
   private static final float Г4 = 0.0F;
   private static final float Гя = 0.0F;
   private static final float Г5 = 0.0F;
   private static final double се = 0.0;
   private static final double сМ = 0.0;
   private static final float Гэ = 0.0F;
   private static final float Г2 = 0.0F;
   private static final float Г6 = 0.0F;
   private static final float Г8 = 0.0F;
   private static final float Гю = 0.0F;
   private static final float Гм = 0.0F;
   private static final float Гь = 0.0F;
   private static final float Ги = 0.0F;
   private static final float Ге = 0.0F;
   private static final float ГМ = 0.0F;
   private static final float Гч = 0.0F;
   private static final float Гп = 0.0F;
   private static final float ГЫ = 0.0F;
   private static final float Г诶 = 0.0F;
   private static final float ГБ = 0.0F;
   private static final float Г西 = 0.0F;
   private static final float ГК = 0.0F;
   private static final float Г弟 = 0.0F;
   private static final float ГО = 0.0F;
   private static final float ГВ = 0.0F;
   private static final float ГЬ = 0.0F;
   private static final float ГУ = 0.0F;
   private static final int field_442_441__int = 0;
   private static final float Гб = 0.0F;
   private static final float ГС = 0.0F;
   private static final float Гд = 0.0F;
   private static final float ГИ = 0.0F;
   private static final float Г9 = 0.0F;
   private static final float Гк = 0.0F;
   private static final int field_442_445__int = 0;
   private static final int field_442_5fc5__int = 0;
   private static final int field_442_41f__int = 0;
   private static final String ъг = null;
   private static final float Г3 = 0.0F;
   private static final String ъЖ = null;
   private static final String ъЭ = null;
   private static final float Г衣 = 0.0F;
   private static final float ГХ = 0.0F;
   private static final float Г1 = 0.0F;
   private static final float Гн = 0.0F;
   private static final float Г_ = 0.0F;
   private static final double сч = 0.0;
   private static final double сп = 0.0;
   private static final float Г0 = 0.0F;
   private static final float Гу = 0.0F;
   private static final float ГI = 0.0F;
   private static final float Гы = 0.0F;
   private static final float Гш = 0.0F;
   private static final float Гц = 0.0F;
   private static final float тЕ = 0.0F;
   private static final float тЗ = 0.0F;
   private static final float тН = 0.0F;
   private static final float тЩ = 0.0F;
   private static final float та = 0.0F;
   private static final float field_442_441__float = 0.0F;
   private static final float field_442_445__float = 0.0F;
   private static final int field_442_444__int = 0;
   private static final float field_442_5fc5__float = 0.0F;
   private static final int field_442_43b__int = 0;
   private static final float field_442_41f__float = 0.0F;
   private static final float field_442_444__float = 0.0F;
   private static final float field_442_43b__float = 0.0F;
   private static final float field_442_414__float = 0.0F;
   private static final int field_442_414__int = 0;
   private static final int field_442_428__int = 0;
   private static final float field_442_428__float = 0.0F;
   private static final int field_442_420__int = 0;
   private static final float field_442_420__float = 0.0F;
   private final ModeSetting modeSetting;
   private final ModeSetting colorSetting;
   private final ColorSetting staticColorSetting;
   private final ColorSetting criticalColorSetting;
   private final SliderSetting sizeSetting;
   private final SliderSetting durationMillisSetting;
   private final BooleanSetting criticalEffectSetting;
   private final BooleanSetting floatingDamageSetting;
   private final List<HitMarkerState> НГ;
   private final RenderPipeline З9;
   private final RenderPipeline Зк;
   private final EventListener<AttackEntityEvent> attackEntityEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private final EventListener<HudRenderEvent> hudRenderEventListener;
   private static final String MODULE_DESCRIPTION = new String("Маркеры попадания и плавающий урон");
   private static final String хгй = new String("Режим");
   private static final String хгЯ = new String("3D");
   private static final String хгЦ = new String("2D");
   private static final String хг4 = new String("Текст");
   private static final String хгя = new String("Цвет");
   private static final String хг5 = new String("Тема");
   private static final String хгэ = new String("Статичный");
   private static final String хг2 = new String("По ХП");
   private static final String хг6 = new String("Статичный цвет");
   private static final String хг8 = new String("Цвет крита");
   private static final String хгю = new String("Размер");
   private static final String хгМ = new String("Длительность (мс)");
   private static final float хгм = 0.45F;
   private static final float хгь = 0.15F;
   private static final float хги = 1.2F;
   private static final float хге = 0.05F;
   private static final String хгБ = new String("Эффект крита");
   private static final float хгч = 550.0F;
   private static final float хгп = 200.0F;
   private static final float хгЫ = 1500.0F;
   private static final float хг诶 = 50.0F;
   private static final String хг西 = new String("Плавающий урон");
   private static final String хгК = new String("dimasik/hit_markers_bloom");
   private static final String хг弟 = new String("dead_chams");
   private static final String хгО = new String("dead_chams");
   private static final String хгВ = new String("Sampler0");
   private static final String хгЬ = new String("dimasik/hit_markers_cross");
   private static final String хгУ = new String("sixth_sense");
   private static final String хгб = new String("sixth_sense");
   private static final String хг衣 = new String("3D");
   private static final double хгС = 0.3;
   private static final double хгд = 0.15;
   private static final double хгИ = 0.5;
   private static final double хг9 = 0.55;
   private static final double хгк = 0.5;
   private static final double хг3 = 0.5;
   private static final String хгш = new String("hitMarkersBloom");
   private static final float хгХ = 0.01F;
   private static final float хг1 = 0.6F;
   private static final float хгн = 0.4F;
   private static final float хг_ = 4.0F;
   private static final float хг0 = 0.7F;
   private static final float хгу = 3.33F;
   private static final float хгI = 0.3F;
   private static final float хгы = 0.4F;
   private static final String хгц = new String("2D");
   private static final String хЖЕ = new String("Текст");
   private static final String хЖЗ = new String("Текст");
   private static final String хЖФ = new String("hitMarkersCross");
   private static final float хЖН = 0.01F;
   private static final float хЖЩ = 4.0F;
   private static final float хЖа = 6.0F;
   private static final float хЖс = 0.8F;
   private static final float хЖх = 0.2F;
   private static final float хЖ必 = 0.3F;
   private static final float хЖП = 4.5F;
   private static final float хЖф = 0.9F;
   private static final float хЖл = 0.1F;
   private static final float хЖД = 1.2F;
   private static final float хЖШ = 0.8F;
   private static final float хЖР = 0.8F;
   private static final float хЖз = 2.5F;
   private static final int хЖр = -16777216;
   private static final float хЖГ = 0.5F;
   private static final float хЖт = 1.85F;
   private static final float хЖА = 1.85F;
   private static final float хЖг = 0.25F;
   private static final float хЖЖ = 1.25F;
   private static final float хЖЭ = 1.15F;
   private static final float хЖЙ = 2.2F;
   private static final String хЖ8 = new String("%.1f");
   private static final float хЖЮ = 8.0F;
   private static final float хЖъ = 0.6F;
   private static final float хЖЛ = 2.5F;
   private static final float хЖO = 0.01F;
   private static final double хЖТ = 0.3;
   private static final double хЖЧ = 0.7;
   private static final int хЖв = -16777216;
   private static final float хЖж = 0.7F;
   private static final float хЖщ = 0.88F;
   private static final float хЖ7 = 0.14F;
   private static final float хЖl = 5.0F;
   private static final float хЖо = 0.18F;
   private static final float хЖЪ = 7.0F;
   private static final float хЖй = 0.65F;
   private static final float хЖЯ = 0.5F;
   private static final float хЖЦ = 0.5F;
   private static final float хЖ4 = 0.01F;
   private static final float хЖя = 0.6F;
   private static final float хЖ5 = 0.7F;
   private static final float хЖэ = 0.01F;
   private static final double хЖ2 = 0.3;
   private static final double хЖ6 = 0.7;
   private static final String хЖб = new String("Статичный");
   private static final int хЖю = -16777216;
   private static final float хЖм = 0.7F;
   private static final float хЖь = 0.92F;
   private static final float хЖи = 0.16F;
   private static final float хЖе = 5.0F;
   private static final float хЖМ = 0.18F;
   private static final float хЖч = 7.0F;
   private static final float хЖп = 0.65F;
   private static final float хЖЫ = 0.5F;
   private static final float хЖ诶 = 0.5F;
   private static final float хЖБ = -0.65F;
   private static final float хЖ西 = -0.65F;
   private static final float хЖК = 0.65F;
   private static final float хЖ弟 = 0.65F;
   private static final float хЖО = 0.001F;
   private static final float хЖВ = 0.5F;
   private static final float хЖЬ = 0.5F;
   private static final float хЖУ = -1.0F;
   private static final String хЖС = new String("По ХП");
   private static final String хЖ3 = new String("Статичный");
   private static final int хЖд = -46518;
   private static final int хЖИ = -10944645;
   private static final float хЖ9 = 0.35F;
   private static final float хЖк = 0.35F;
   private static final String хЖ1 = new String("MISS");
   private static final float хЖ衣 = 0.45F;
   private static final float хЖХ = 0.45F;
   private static final String хЖ_ = new String("+");
   private static final int хЖн = -3618616;
   private static final String хЖу = new String("-");
   private static final int хЖ0 = -50116;
   private static final String хЖы = new String("MISS");
   private static final int хЖI = -12779716;
   private static final String хЖц = new String("-%.1f");
   private static final float хЖш = 0.001F;
   private static final String хЭЗ = new String("+%.1f");
   private static final float хЭЕ = 0.001F;
   private static final String хЭЩ = new String("-%.1f");
   private static final float хЭН = 0.001F;
   private static final String хЭс = new String("-%.1f");
   private static final float хЭа = 0.01F;
   private static final String хЭШ = new String("Sampler0");
   private static final float хЭх = 6.0F;
   private static final float хЭ必 = 0.5F;
   private static final float хЭП = 1.70158F;
   private static final double хЭф = 3.0;
   private static final double хЭл = 2.0;
   private static final float хЭД = 3.0F;
   private static final String хЭР = new String("Текст");
   private static final String хЭз = new String("Текст");
   private static final String хЭр = new String("Статичный");
   private static final String хЭГ = new String("Текст");
   private static final String хЭт = new String("Статичный");
   private static final String хЭА = new String("Текст");
   private static final String хЭг = new String("dimasik");
   private static final String хЭЖ = new String("images/hitmarkers/bloom.png");
   private static final Identifier Е必 = Identifier.fromNamespaceAndPath(хЭг, хЭЖ);

   private int Н(BufferBuilder var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      float var10 = var6 - var7;
      float sx = var6 - var8;
      int sxx = 0;
      sxx += this.п(var1, var2 - var10, var3 - sx, var2 + var10, var3 + sx, var7, var8, var4, var5, var9);
      sxx += this.п(var1, var2 - var10, var3 + sx, var2 + var10, var3 - sx, var7, var8, var4, var5, var9);
      sxx += this.п(var1, var2 - sx, var3 - var10, var2 + sx, var3 + var10, var8, var7, var4, var5, var9);
      return sxx + this.п(var1, var2 - sx, var3 + var10, var2 + sx, var3 - var10, var8, var7, var4, var5, var9);
   }

   private int п(BufferBuilder var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10) {
      float var11 = var4 - var2;
      float var12 = var5 - var3;
      float var13 = Mth.sqrt(var11 * var11 + var12 * var12);
      if (var13 <= 0.001F) {
         return 0;
      } else {
         float var14 = -var12 / var13 * var6 * 0.5F;
         float var15 = var11 / var13 * var7 * 0.5F;
         п(var1, var2 + var14, var3 + var15, var2 - var14, var3 - var15, var4 - var14, var5 - var15, var4 + var14, var5 + var15, var8, var9, var10);
         return 4;
      }
   }

   private float method_43f__float(HitMarkerState var1) {
      float var2 = 1.0F;
      if (MC.level == null) {
         return var2;
      } else {
         if (MC.level.getEntity(var1.entityId) instanceof LivingEntity var4) {
            float var5 = Math.max(1.0F, var4.getMaxHealth() + Math.max(0.0F, var4.getAbsorptionAmount()));
            var2 = Mth.clamp(М(var4) / var5, 0.0F, 1.0F);
         }

         return var2;
      }
   }

   private void method_35_436(long var1) {
      Iterator var3 = this.НГ.iterator();

      while (var3.hasNext()) {
         HitMarkerState var4 = (HitMarkerState)var3.next();
         if (var4.isExpired(var1)) {
            var3.remove();
         } else if (!var4.damageResolved && MC.level != null) {
            Entity var5 = MC.level.getEntity(var4.entityId);
            if (var5 instanceof LivingEntity) {
               LivingEntity var6 = (LivingEntity)var5;
               float var7 = М(var6);
               if (var7 < var4.initialHealth) {
                  var4.damage = var4.initialHealth - var7;
                  var4.damageResolved = true;
               }
            } else if (var5 == null) {
               var4.damage = var4.initialHealth;
               var4.damageResolved = true;
            }
         }
      }
   }

   private void method_35_438(long var1) {
      float var3 = Math.max(1.0F, (float)MC.getWindow().getGuiScale());

      for (HitMarkerState var5 : this.НГ) {
         if (var5.damageResolved && !(var5.damage <= 0.01F)) {
            float var6 = var5.progress(var1);
            float var7 = 1.0F - п8(var6 * 0.6F);
            float var8 = 1.0F - п诶(Math.max(0.0F, var6 - 0.7F) * 2.0F);
            float var9 = пи(var7 * var8);
            if (!(var9 <= 0.01F)) {
               Vec3 var10 = var5.position.add(0.0, 0.3 + (double)п8(var6) * 0.7, 0.0);
               Vector2f var11 = ScreenProjection.projectToScreen(var10);
               if (var11 != null) {
                  String var12 = String.format(Locale.US, хЖ8, var5.damage);
                  int var13 = ColorUtils.withOpacity(this.о(var5), var9);
                  int var14 = ColorUtils.withOpacity(-16777216, var9 * 0.7F);
                  float var15 = 0.92F + (var5.critical ? 0.16F : 0.0F) + (1.0F - п8(Math.min(1.0F, var6 * 5.0F))) * 0.18F;
                  float var16 = 7.0F * var3 * var15;
                  float var17 = GuiRenderContext.getTextWidth(SdfFonts.regular(), var12, var16, 1.0F);
                  float var18 = 0.65F * var3;
                  GuiRenderContext.drawStyledText(SdfFonts.regular(), var12, var11.x - var17 / 2.0F + var18, var11.y + var18, var16, var14, 0.0F, 0.5F, 1.0F);
                  GuiRenderContext.drawStyledText(SdfFonts.regular(), var12, var11.x - var17 / 2.0F, var11.y, var16, var13, 0.0F, 0.5F, 1.0F);
               }
            }
         }
      }
   }

   private static float l(float var0, float var1) {
      return 1.0F - var0 * 2.0F / var1;
   }

   private void Н(BufferBuilder var1, int var2, RenderPipeline var3, String var4) {
      MeshData var5 = var1.build();
      if (var5 != null) {
         if (var2 == 0) {
            var5.close();
         } else {
            GpuBuffer var6 = null;

            try {
               DrawState var7 = var5.drawState();
               int var8 = var7.indexCount();
               AutoStorageIndexBuffer var9 = RenderSystem.getSequentialBuffer(var7.primitiveTopology());
               GpuBuffer var10 = var9.getBuffer(var8);
               IndexType var11 = var9.type();
               var6 = RenderSystem.getDevice().createBuffer(() -> var4 + "Vertices", 32, var5.vertexBuffer());
               RenderTarget var12 = MC.gameRenderer.mainRenderTarget();
               CommandEncoder var13 = RenderSystem.getDevice().createCommandEncoder();
               RenderPass var14 = var13.createRenderPass(() -> var4, var12.getColorTextureView(), Optional.empty());

               try {
                  RenderSystem.bindDefaultUniforms(var14);
                  var14.setPipeline(var3);
                  var14.setVertexBuffer(0, var6.slice());
                  var14.setIndexBuffer(var10, var11);
                  var14.drawIndexed(var8, 1, 0, 0, 0);
               } catch (Throwable var22) {
                  if (var14 != null) {
                     try {
                        var14.close();
                     } catch (Throwable var21) {
                        var22.addSuppressed(var21);
                     }
                  }

                  throw var22;
               }

               if (var14 != null) {
                  var14.close();
               }
            } finally {
               if (var6 != null) {
                  var6.close();
               }

               var5.close();
            }
         }
      }
   }

   private static float п8(float var0) {
      float var1 = пи(var0);
      return 1.0F - (1.0F - var1) * (1.0F - var1);
   }

   private int method_43f__int(HitMarkerState var1) {
      if (this.colorSetting.is(хЖб)) {
         return var1.critical ? this.criticalColorSetting.getValue() : this.staticColorSetting.getValue();
      } else if (this.colorSetting.is(хЖС)) {
         float var4 = this.method_43f__float(var1);
         int var3 = ColorUtils.lerpRgba(-46518, -10944645, var4);
         return var1.critical ? ColorUtils.lerpRgba(var3, -7286, 0.35F) : var3;
      } else {
         int var2 = ThemeEditor.Я(ThemeColorRole.MAIN);
         return var1.critical ? ColorUtils.lerpRgba(var2, -7286, 0.35F) : var2;
      }
   }

   private int о(HitMarkerState var1) {
      return var1.critical ? ColorUtils.lerpRgba(this.method_43f__int(var1), -10128, 0.45F) : this.method_43f__int(var1);
   }

   private static float п诶(float var0) {
      float var1 = пи(var0);
      return var1 * var1;
   }

   private void Д(AttackEntityEvent var1) {
      if (this.isEnabled()
         && MC.player != null
         && MC.level != null
         && var1.getStage() == AttackEntityEvent.Stage.PRE
         && var1.getPlayer() == MC.player
         && var1.getTarget() instanceof LivingEntity var2
         && var1.getTarget() != MC.player) {
         double var13 = (double)var2.getBbWidth() * 0.3;
         double var5 = (double)var2.getBbHeight() * 0.15;
         Vec3 var7 = new Vec3(
            var2.getX() + (Math.random() - 0.5) * var13,
            var2.getY() + (double)var2.getBbHeight() * 0.55 + (Math.random() - 0.5) * var5,
            var2.getZ() + (Math.random() - 0.5) * var13
         );
         boolean var8 = this.Йы() && this.criticalEffectSetting.getValue();
         long var9 = this.durationMillisSetting.getValue().longValue();
         long var11 = System.currentTimeMillis();
         this.НГ.add(new HitMarkerState(var7, var11, var9, var8, М(var2), var2.getId()));
      }
   }

   private void method_35_38(long var1) {
      float var3 = Math.max(1.0F, (float)MC.getWindow().getGuiScale());

      for (HitMarkerState var5 : this.НГ) {
         float var6 = var5.progress(var1);
         float var7 = пж(Math.min(1.0F, var6 * 8.0F)) * (1.0F - п8(Math.max(0.0F, var6 - 0.6F) * 2.5F));
         var7 = пи(var7);
         if (!(var7 <= 0.01F)) {
            Vec3 var8 = var5.position.add(0.0, 0.3 + (double)п8(var6) * 0.7, 0.0);
            Vector2f var9 = ScreenProjection.projectToScreen(var8);
            if (var9 != null) {
               String var10 = this.method_43f__String_10kvj7p(var5);
               int var11 = ColorUtils.withOpacity(this.п(var5, var10), var7);
               int var12 = ColorUtils.withOpacity(-16777216, var7 * 0.7F);
               float var13 = 0.88F + (var5.critical ? 0.14F : 0.0F) + (1.0F - п8(Math.min(1.0F, var6 * 5.0F))) * 0.18F;
               float var14 = 7.0F * var3 * var13;
               float var15 = GuiRenderContext.getTextWidth(SdfFonts.regular(), var10, var14, 1.0F);
               float var16 = 0.65F * var3;
               GuiRenderContext.drawStyledText(SdfFonts.regular(), var10, var9.x - var15 / 2.0F + var16, var9.y + var16, var14, var12, 0.0F, 0.5F, 1.0F);
               GuiRenderContext.drawStyledText(SdfFonts.regular(), var10, var9.x - var15 / 2.0F, var9.y, var14, var11, 0.0F, 0.5F, 1.0F);
            }
         }
      }
   }

   private void method_35_8bf6(long var1) {
      float var3 = (float)MC.getWindow().getGuiScaledWidth();
      float var4 = (float)MC.getWindow().getGuiScaledHeight();
      float var5 = var3 / 2.0F;
      float var6 = var4 / 2.0F;
      BufferBuilder var7 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_COLOR);
      int var8 = 0;

      for (HitMarkerState var10 : this.НГ) {
         float var11 = var10.progress(var1);
         float var12 = по(var11);
         if (!(var12 <= 0.01F)) {
            float var13 = пЖ(Math.min(1.0F, var11 * 4.0F));
            float var14 = this.sizeSetting.getValue() * 6.0F * (0.8F + 0.2F * var13) * (1.0F + var11 * 0.3F);
            float var15 = this.sizeSetting.getValue() * 4.5F * (0.9F + 0.1F * var13);
            float var16 = this.sizeSetting.getValue() * 1.2F * Mth.clamp(0.8F, 0.8F, 2.5F);
            int var17 = ColorUtils.withOpacity(-16777216, var12 * 0.5F);
            int var18 = ColorUtils.withOpacity(this.method_43f__int(var10), var12);
            var8 += this.п(var7, var5, var6, var3, var4, var14 * 1.85F, var15, var16 * 1.85F, var17);
            var8 += this.п(var7, var5, var6, var3, var4, var14, var15, var16, var18);
            if (var10.critical) {
               float var19 = var12 * 0.25F * (1.0F - var11);
               int var20 = ColorUtils.withOpacity(this.Н(var10), var19);
               var8 += this.п(var7, var5, var6, var3, var4, var14 * 1.25F, var15 * 1.15F, var16 * 2.2F, var20);
            }
         }
      }

      this.Н(var7, var8, this.Зк, хЖФ);
   }

   private void method_35_5fc5(HudRenderEvent var1) {
      if (MC.level != null && MC.player != null && !this.НГ.isEmpty()) {
         long var2 = System.currentTimeMillis();
         this.method_35_436(var2);
         if (!this.НГ.isEmpty()) {
            if (this.modeSetting.is(хгц)) {
               this.method_35_8bf6(var2);
            }

            GuiRenderContext.setMatrix(new Matrix4f());
            if (this.modeSetting.is(хЖЕ)) {
               this.method_35_38(var2);
            }

            if (this.floatingDamageSetting.getValue() && !this.modeSetting.is(хЖЗ)) {
               this.method_35_438(var2);
            }
         }
      }
   }

   private int п(HitMarkerState var1, String var2) {
      if (хЖ1.equals(var2)) {
         return -3618616;
      } else if (var2.startsWith(хЖ_)) {
         return -50116;
      } else {
         return var2.startsWith(хЖу) ? -12779716 : this.method_43f__int(var1);
      }
   }

   private static int п(BufferBuilder var0, Matrix4f var1, int var2) {
      Vector4f var3 = ColorUtils.normalizedArgb(var2);
      float var4 = -0.65F;
      float var5 = -0.65F;
      float var6 = 0.65F;
      float var7 = 0.65F;
      var0.addVertex(var1, var4, var5, 0.0F).setUv(0.0F, 0.0F).setColor(var3.x, var3.y, var3.z, var3.w);
      var0.addVertex(var1, var4, var7, 0.0F).setUv(0.0F, 1.0F).setColor(var3.x, var3.y, var3.z, var3.w);
      var0.addVertex(var1, var6, var7, 0.0F).setUv(1.0F, 1.0F).setColor(var3.x, var3.y, var3.z, var3.w);
      var0.addVertex(var1, var6, var5, 0.0F).setUv(1.0F, 0.0F).setColor(var3.x, var3.y, var3.z, var3.w);
      return 4;
   }

   private void method_35_427(WorldRenderEvent var1) {
      if (MC.level != null && MC.player != null && !this.НГ.isEmpty()) {
         long var2 = System.currentTimeMillis();
         this.method_35_436(var2);
         if (!this.НГ.isEmpty() && this.modeSetting.is(хг衣)) {
            Camera var4 = MC.gameRenderer.mainCamera();
            Vec3 var5 = var4.position();
            PoseStack var6 = var1.getPoseStack();
            BufferBuilder var7 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            int var8 = 0;

            for (HitMarkerState var10 : this.НГ) {
               float var11 = var10.progress(var2);
               float var12 = по(var11);
               if (!(var12 <= 0.01F)) {
                  float var13 = 0.6F + 0.4F * Math.min(1.0F, var11 * 4.0F) * пЖ(var11);
                  float var14 = 1.0F - п诶(Math.max(0.0F, var11 - 0.7F) * 3.33F) * 0.3F;
                  float var15 = this.sizeSetting.getValue() * var13 * var14;
                  float var16 = п8(var11) * 0.4F;
                  int var17 = ColorUtils.withOpacity(this.method_43f__int(var10), var12);
                  var6.pushPose();
                  var6.translate(var10.position.x - var5.x, var10.position.y - var5.y + (double)var16, var10.position.z - var5.z);
                  var6.mulPose(Axis.YP.rotationDegrees(-var4.yRot()));
                  var6.mulPose(Axis.XP.rotationDegrees(var4.xRot()));
                  var6.scale(var15, var15, var15);
                  var8 += п(var7, var6.last().pose(), var17);
                  var6.popPose();
               }
            }

            this.п(var7, Е必, var8, this.З9, хгш);
         }
      }
   }

   @Override
   public void onDisable() {
      this.НГ.clear();
   }

   private String method_43f__String_10kvj7p(HitMarkerState var1) {
      String var2 = хЖы;
      if (MC.level == null) {
         return var2;
      } else {
         if (MC.level.getEntity(var1.entityId) instanceof LivingEntity var4) {
            float var5 = М(var4);
            if (var5 < var1.initialHealth - 0.001F) {
               return String.format(Locale.US, хЖц, var1.initialHealth - var5);
            }

            if (var5 > var1.initialHealth + 0.001F) {
               return String.format(Locale.US, хЭЗ, var5 - var1.initialHealth);
            }

            if (var1.damageResolved && var1.damage > 0.001F) {
               return String.format(Locale.US, хЭЩ, var1.damage);
            }
         } else if (var1.damageResolved && var1.damage > 0.01F) {
            return String.format(Locale.US, хЭс, var1.damage);
         }

         return var2;
      }
   }

   private static float е(float var0, float var1) {
      return -1.0F + var0 * 2.0F / var1;
   }

   private static float М(LivingEntity var0) {
      return var0.getHealth() + Math.max(0.0F, var0.getAbsorptionAmount());
   }

   public HitMarkersModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.modeSetting = new ModeSetting(хгй, new SettingOption(хгЯ), new SettingOption(хгЦ), new SettingOption(хг4));
      this.colorSetting = new ModeSetting(хгя, new SettingOption(хг5), new SettingOption(хгэ), new SettingOption(хг2))
         .visibleWhen(() -> !this.modeSetting.is(хЭА));
      this.staticColorSetting = new ColorSetting(хг6, false, -1).visibleWhen(() -> !this.modeSetting.is(хЭГ) && this.colorSetting.is(хЭт));
      this.criticalColorSetting = new ColorSetting(хг8, false, -10496).visibleWhen(() -> !this.modeSetting.is(хЭз) && this.colorSetting.is(хЭр));
      this.sizeSetting = new SliderSetting(хгю, 0.45F, 0.15F, 1.2F).withStep(0.05F);
      this.durationMillisSetting = new SliderSetting(хгМ, 550.0F, 200.0F, 1500.0F).withStep(50.0F);
      this.criticalEffectSetting = new BooleanSetting(хгБ, true);
      this.floatingDamageSetting = new BooleanSetting(хг西, true).visibleWhen(() -> !this.modeSetting.is(хЭР));
      this.НГ = new ArrayList<>();
      this.З9 = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(хгК)
         .withVertexShader(ResourceIdentifiers.core(хг弟))
         .withFragmentShader(ResourceIdentifiers.core(хгО))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(хгВ)
         .build();
      this.Зк = RenderPipelineBuilder.create()
         .withLocation(хгЬ)
         .withVertexShader(ResourceIdentifiers.core(хгУ))
         .withFragmentShader(ResourceIdentifiers.core(хгб))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, PrimitiveTopology.QUADS)
         .build();
      this.attackEntityEventListener = this::Д;
      this.worldRenderEventListener = this::method_35_427;
      this.hudRenderEventListener = this::method_35_5fc5;
      this.addSettings(
         new Setting[]{
            this.modeSetting,
            this.colorSetting,
            this.staticColorSetting,
            this.criticalColorSetting,
            this.sizeSetting,
            this.durationMillisSetting,
            this.criticalEffectSetting,
            this.floatingDamageSetting
         }
      );
   }

   private static float по(float var0) {
      float var1 = пж(var0 * 6.0F);
      float var2 = 1.0F - п诶(Math.max(0.0F, var0 - 0.5F) * 2.0F);
      return пи(var1 * var2);
   }

   private boolean Йы() {
      return MC.player == null
         ? false
         : MC.player.fallDistance > 0.0
            && !MC.player.onGround()
            && !MC.player.onClimbable()
            && !MC.player.isInWater()
            && !MC.player.hasEffect(MobEffects.BLINDNESS)
            && !MC.player.isPassenger();
   }

   private int Н(HitMarkerState var1) {
      return this.colorSetting.is(хЖ3) ? this.criticalColorSetting.getValue() : ColorUtils.lerpRgba(this.method_43f__int(var1), -1, 0.45F);
   }

   private int п(BufferBuilder var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      return this.Н(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   private static float пи(float var0) {
      return Mth.clamp(var0, 0.0F, 1.0F);
   }

   private static float пЖ(float var0) {
      float var1 = пи(var0);
      float var2 = 1.70158F;
      float var3 = var2 + 1.0F;
      return 1.0F + var3 * (float)Math.pow((double)(var1 - 1.0F), 3.0) + var2 * (float)Math.pow((double)(var1 - 1.0F), 2.0);
   }

   private static void п(
      BufferBuilder var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, int var11
   ) {
      Vector4f var12 = ColorUtils.normalizedArgb(var11);
      var0.addVertex(е(var1, var9), l(var2, var10), 0.0F).setColor(var12.x, var12.y, var12.z, var12.w);
      var0.addVertex(е(var3, var9), l(var4, var10), 0.0F).setColor(var12.x, var12.y, var12.z, var12.w);
      var0.addVertex(е(var5, var9), l(var6, var10), 0.0F).setColor(var12.x, var12.y, var12.z, var12.w);
      var0.addVertex(е(var7, var9), l(var8, var10), 0.0F).setColor(var12.x, var12.y, var12.z, var12.w);
   }

   private void п(BufferBuilder var1, Identifier var2, int var3, RenderPipeline var4, String var5) {
      MeshData var6 = var1.build();
      if (var6 != null) {
         if (var3 == 0) {
            var6.close();
         } else {
            GpuBuffer var7 = null;

            try {
               DrawState var8 = var6.drawState();
               int var9 = var8.indexCount();
               AutoStorageIndexBuffer var10 = RenderSystem.getSequentialBuffer(var8.primitiveTopology());
               GpuBuffer var11 = var10.getBuffer(var9);
               IndexType var12 = var10.type();
               var7 = RenderSystem.getDevice().createBuffer(() -> var5 + "Vertices", 32, var6.vertexBuffer());
               RenderTarget var13 = MC.gameRenderer.mainRenderTarget();
               CommandEncoder var14 = RenderSystem.getDevice().createCommandEncoder();
               AbstractTexture var15 = MC.getTextureManager().getTexture(var2);
               RenderPass var16 = var14.createRenderPass(
                  () -> var5, var13.getColorTextureView(), Optional.empty(), var13.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var16);
                  var16.setPipeline(var4);
                  var16.bindTexture(хЭШ, var15.getTextureView(), var15.getSampler());
                  var16.setVertexBuffer(0, var7.slice());
                  var16.setIndexBuffer(var11, var12);
                  var16.drawIndexed(var9, 1, 0, 0, 0);
               } catch (Throwable var24) {
                  if (var16 != null) {
                     try {
                        var16.close();
                     } catch (Throwable var23) {
                        var24.addSuppressed(var23);
                     }
                  }

                  throw var24;
               }

               if (var16 != null) {
                  var16.close();
               }
            } finally {
               if (var7 != null) {
                  var7.close();
               }

               var6.close();
            }
         }
      }
   }

   private static float пж(float var0) {
      float var1 = пи(var0);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }
}

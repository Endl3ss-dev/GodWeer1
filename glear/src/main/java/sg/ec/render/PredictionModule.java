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
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import net.minecraft.world.entity.projectile.hurtingprojectile.windcharge.AbstractWindCharge;
import net.minecraft.world.entity.projectile.throwableitemprojectile.AbstractThrownPotion;
import net.minecraft.world.entity.projectile.throwableitemprojectile.Snowball;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEgg;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownExperienceBottle;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class PredictionModule extends Module {
   private static final float хЦ = (float) (Math.PI / 180.0);
   private static final int хЩ = 0;
   private static final double НЛ = 0.0;
   private static final int ха = 0;
   private static final int хс = 0;
   private static final double НO = 0.0;
   private static final float х4 = 0.0F;
   private static final String MODULE_NAME = new String("Prediction");
   private static final String MODULE_DESCRIPTION = new String("Траектория метательных предметов");
   private static final String НЙ弟 = new String("Что предиктить");
   private static final String НЙО = new String("Эндер Жемчуги");
   private static final String НЙВ = new String("Стрелы");
   private static final String НЙЬ = new String("Удочки");
   private static final String НЙУ = new String("Снежки");
   private static final String НЙб = new String("Зелья");
   private static final String НЙС = new String("Трезубец");
   private static final String НЙд = new String("Яйца");
   private static final String НЙИ = new String("Бутыльки опыта");
   private static final String НЙ9 = new String("Ветрозаряды");
   private final MultiToggleSetting predictionTargetsSetting = new MultiToggleSetting(
      НЙ弟,
      new SettingOption(НЙО, true),
      new SettingOption(НЙВ, true),
      new SettingOption(НЙЬ, true),
      new SettingOption(НЙУ, true),
      new SettingOption(НЙб, true),
      new SettingOption(НЙС, true),
      new SettingOption(НЙд, true),
      new SettingOption(НЙИ, true),
      new SettingOption(НЙ9, true)
   );
   private final BooleanSetting showInHandsSetting;
   private static final float хя = 0.0F;
   private final RenderPipeline Е4;
   private final RenderPipeline Ея;
   private final RenderPipeline Е5;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private final EventListener<HudRenderEvent> hudRenderEventListener;
   private final List<PredictionModule.ProjectilePath> ЕЭ;
   private final List<PredictionModule.ProjectilePath> ЕЙ;
   private long Нг;
   private ClientLevel Ж;
   private final Map<Integer, PredictionModule.TooltipState> Е7;
   private static final String НЙк = new String("Показывать в руках");
   private static final String аэ = null;
   private DynamicTexture field_41d__DynamicTexture_1daxgp8;
   private static final String НЙ3 = new String("dimasik/prediction_trail");
   private static final String НЙ衣 = new String("dimasik/prediction_box");
   private static final String НЙХ = new String("dimasik/prediction_potions");
   private static final String НЙн = new String("prediction_trail");
   private static final String НЙ_ = new String("prediction_trail");
   private static final String НЙ0 = new String("prediction_trail");
   private static final String НЙу = new String("prediction_box");
   private static final String НФЙ = new String("Эндер жемчуг");
   private static final String НФФ = new String("Лук");
   private static final String НФЮ = new String("Арбалет");
   private static final String НФъ = new String("Удочка");
   private static final String НФЛ = new String("Ветрозаряд");
   private static final String НФO = new String("Эндер Жемчуги");
   private static final String НФТ = new String("Стрелы");
   private static final String НФЧ = new String("Удочки");
   private static final String НФв = new String("Ветрозаряды");
   private static final long НЙ1 = Long.MIN_VALUE;
   private static final String НФМ = new String("instant_damage");
   private static final String НФч = new String("poison");
   private static final String НФп = new String("slowness");
   private static final String НФЫ = new String("weakness");
   private static final long НЙI = Long.MIN_VALUE;
   private static final float НЙы = (float) (Math.PI / 180.0);
   private static final float НЙш = (float) (Math.PI / 180.0);
   private static final float НЙц = (float) (Math.PI / 180.0);
   private static final float НФЕ = (float) (Math.PI / 180.0);
   private static final float НФЗ = (float) (Math.PI / 180.0);
   private static final double НФН = 0.1;
   private static final float НФЩ = (float) (Math.PI / 180.0);
   private static final float НФа = (float) Math.PI;
   private static final float НФс = (float) (Math.PI / 180.0);
   private static final float НФх = (float) Math.PI;
   private static final float НФ必 = (float) (Math.PI / 180.0);
   private static final float НФП = (float) (Math.PI / 180.0);
   private static final float НФф = -5.0F;
   private static final float НФл = 5.0F;
   private static final double НФД = 1.0E-6;
   private static final double НФШ = 0.3;
   private static final double НФР = 0.3;
   private static final double НФз = 0.6;
   private static final double НФр = 0.5;
   private static final float НФГ = 0.1F;
   private static final double НФт = 0.05;
   private static final double НФА = 0.99;
   private static final float НФг = 3.0F;
   private static final double НФЖ = 1.0E-4;
   private static final double НФЭ = 16384.0;
   private static final String НФ诶 = new String("invisibility");
   private static final String НФБ = new String("instant_health");
   private static final String НФ西 = new String("regeneration");
   private static final String НФК = new String("fire_resistance");
   private static final String НФ弟 = new String("strength");
   private static final String НФО = new String("water_breathing");
   private static final String НФВ = new String("night_vision");
   private static final String НФЬ = new String("jump_boost");
   private static final String НФУ = new String("speed");
   private static final double НФж = 0.8;
   private static final double НФщ = Double.MAX_VALUE;
   private static final double НФ7 = 0.3;
   private static final double НФl = Double.MAX_VALUE;
   private static final double НФо = Double.MAX_VALUE;
   private static final double НФЪ = Double.MAX_VALUE;
   private static final double НФй = -Double.MAX_VALUE;
   private static final double НФЯ = -Double.MAX_VALUE;
   private static final double НФЦ = -Double.MAX_VALUE;
   private static final double НФ4 = 2.0;
   private static final long НФя = 600000L;
   private static final float НФ5 = 1000.0F;
   private static final double НФэ = 1.0E-8;
   private static final float НФ2 = 0.25F;
   private static final double НФ6 = 0.025;
   private static final float НФ8 = 0.5F;
   private static final float НФю = 0.5F;
   private static final double НФм = 0.035;
   private static final double НФь = 0.035;
   private static final float НФи = 3.0F;
   private static final float НФе = 4.0F;
   private static final String НФ_ = new String(", ");
   private static final String НЮЧ = new String("Неизвестно");
   private static final String НЮl = new String("%.1fс");
   private static final String НЮо = new String("%.1f блоков");
   private static final String НЮЪ = new String("%.1fс");
   private static final String НЮЯ = new String(" · ");
   private static final String НЮ诶 = new String(
      "iVBORw0KGgoAAAANSUhEUgAAABAAAAAQBAMAAADt3eJSAAAAIVBMVEUAAACM9OIszbE0mYglhHQbe2sQXlELTUIMNzAGOTEDJiC5a2thAAAAAXRSTlMAQObYZgAAAFtJREFUeNpjwAo4OqB0swmE1WyS5rIAJGAiVJ7mBWIYas4szwLJOM1aNb0MKLc4HchwAzKWgBhmQAaXe+XMIisGIMOtvFwRpJhhabozUAYktCxtFZACsVYh2wwA2BYa2KT1S0MAAAAASUVORK5CYII="
   );
   private static final String НЮБ = new String("Cannot decode bundled vanilla pearl");
   private static final String НЮ西 = new String("Prediction vanilla pearl");
   private static final String НЮК = new String("prediction");
   private static final String НЮ弟 = new String("predictionVertices");
   private static final String НЮб = new String("Эндер жемчуг");
   private static final String НЮ9 = new String("Снежки");
   private static final int НФб = -44976;
   private static final int НФС = -11468976;
   private static final int НФд = -11513601;
   private static final int НФИ = -6908266;
   private static final int НФ9 = -16726016;
   private static final int НФк = -38476;
   private static final int НФ3 = -16738616;
   private static final int НФ衣 = -10223416;
   private static final int НФХ = -16711786;
   private static final int НФ1 = -10158081;
   private static final int НФн = -16777216;
   private static final String НЮХ = new String("Яйца");
   private static final double НФ0 = 0.92;
   private static final double НФу = 1.0E-8;
   private static final double НФI = 0.02;
   private static final double НФы = 0.55F;
   private static final float НФш = 0.93F;
   private static final float НФц = 0.07F;
   private static final float НЮЕ = 4.0F;
   private static final double НЮЗ = 0.78;
   private static final double НЮН = 0.004;
   private static final double НЮЩ = 0.58;
   private static final float НЮа = 0.5F;
   private static final float НЮс = 0.9F;
   private static final double НЮх = 0.65;
   private static final double НЮ必 = 1.15;
   private static final double НЮП = 0.93;
   private static final float НЮф = 200.0F;
   private static final float НЮл = (float) (Math.PI * 2);
   private static final float НЮД = 44.0F;
   private static final float НЮШ = (float) (Math.PI * 2);
   private static final float НЮР = 44.0F;
   private static final float НЮз = 44.0F;
   private static final float НЮр = 44.0F;
   private static final double НЮГ = 0.06;
   private static final double НЮт = 1.0E-8;
   private static final double НЮА = 1.0E-6;
   private static final double НЮг = 0.012;
   private static final double НЮЖ = 0.007;
   private static final float НЮЭ = 0.05F;
   private static final float НЮЙ = 0.45F;
   private static final float НЮФ = 1.1F;
   private static final float НЮЮ = 0.58F;
   private static final float НЮъ = 0.42F;
   private static final float НЮЛ = 13.0F;
   private static final float НЮO = 6.0F;
   private static final float НЮТ = 255.0F;
   private static final String НЮ0 = new String("Зелья");
   private static final float НЮв = 0.01F;
   private static final float НЮж = 0.01F;
   private static final float НЮщ = 20.0F;
   private static final float НЮ7 = 255.0F;
   private static final String НЮц = new String("Бутыльки опыта");
   private static final String Нъа = new String("Ветрозаряд");
   private static final String Нъх = new String("Трезубец");
   private static final float НЮй = 20.0F;
   private static final String Нъл = new String("Арбалет");
   private static final float НЮЦ = 34.0F;
   private static final float НЮ4 = 8.0F;
   private static final float НЮя = 26.0F;
   private static final float НЮ5 = 14.0F;
   private static final float НЮэ = 8.0F;
   private static final float НЮ2 = 26.0F;
   private static final float НЮ6 = 8.0F;
   private static final float НЮ8 = 5.0F;
   private static final float НЮю = 16.0F;
   private static final float НЮм = 16.0F;
   private static final float НЮь = 8.0F;
   private static final float НЮи = 5.0F;
   private static final float НЮе = 16.0F;
   private static final float НЮМ = 16.0F;
   private static final float НЮч = 6.0F;
   private static final float НЮп = 8.0F;
   private static final float НЮЫ = 6.0F;
   private static final String Нъз = new String("Лук");
   private static final String Нът = new String("Удочка");
   private static final String НъЖ = new String("dimasik");
   private static final String НъЭ = new String("dynamic/prediction_vanilla_pearl");
   private static final float[] field_34 = new float[]{-10.0F, 0.0F, 10.0F};
   private static final double НЮО = 0.3;
   private static final float НЮВ = -10.0F;
   private static final float НЮЬ = 10.0F;
   private static final double НЮУ = 255.0;
   private static final int хх = ColorUtils.packArgb(255, 0, 0, 255.0);
   private static final double НЮС = 0.03;
   private static final double НЮд = 0.99;
   private static final float НЮИ = 1.5F;
   private static final PredictionModule.ProjectileSpec З = new PredictionModule.ProjectileSpec(
      НЮб, PredictionModule.PhysicsGroup.THROWN, 0.03, 0.99, 1.5F, 0.0F, false
   );
   private static final double НЮк = 0.03;
   private static final double НЮ3 = 0.99;
   private static final float НЮ衣 = 1.5F;
   private static final PredictionModule.ProjectileSpec field_41d__PredictionModule_k4RGipAvwRe7gEWY_i5bhf8 = new PredictionModule.ProjectileSpec(
      НЮ9, PredictionModule.PhysicsGroup.THROWN, 0.03, 0.99, 1.5F, 0.0F, false
   );
   private static final double НЮ1 = 0.03;
   private static final double НЮн = 0.99;
   private static final float НЮ_ = 1.5F;
   private static final PredictionModule.ProjectileSpec Щ = new PredictionModule.ProjectileSpec(
      НЮХ, PredictionModule.PhysicsGroup.THROWN, 0.03, 0.99, 1.5F, 0.0F, false
   );
   private static final double НЮу = 0.05;
   private static final double НЮI = 0.99;
   private static final float НЮы = 0.5F;
   private static final float НЮш = -20.0F;
   private static final PredictionModule.ProjectileSpec а = new PredictionModule.ProjectileSpec(
      НЮ0, PredictionModule.PhysicsGroup.THROWN, 0.05, 0.99, 0.5F, -20.0F, false
   );
   private static final double НъЕ = 0.07;
   private static final double НъЗ = 0.99;
   private static final float НъН = 0.7F;
   private static final float НъЩ = -20.0F;
   private static final PredictionModule.ProjectileSpec с = new PredictionModule.ProjectileSpec(
      НЮц, PredictionModule.PhysicsGroup.THROWN, 0.07, 0.99, 0.7F, -20.0F, false
   );
   private static final float Нъс = 1.5F;
   private static final PredictionModule.ProjectileSpec х = new PredictionModule.ProjectileSpec(
      Нъа, PredictionModule.PhysicsGroup.STRAIGHT, 0.0, 1.0, 1.5F, 0.0F, false
   );
   private static final double Нъ必 = 0.05;
   private static final double НъП = 0.99;
   private static final float Нъф = 2.5F;
   private static final PredictionModule.ProjectileSpec 必 = new PredictionModule.ProjectileSpec(
      Нъх, PredictionModule.PhysicsGroup.ARROW, 0.05, 0.99, 2.5F, 0.0F, false
   );
   private static final double НъД = 0.05;
   private static final double НъШ = 0.99;
   private static final float НъР = 3.15F;
   private static final PredictionModule.ProjectileSpec П = new PredictionModule.ProjectileSpec(
      Нъл, PredictionModule.PhysicsGroup.ARROW, 0.05, 0.99, 3.15F, 0.0F, false
   );
   private static final double Нър = 0.05;
   private static final double НъГ = 0.99;
   private static final PredictionModule.ProjectileSpec ф = new PredictionModule.ProjectileSpec(
      Нъз, PredictionModule.PhysicsGroup.ARROW, 0.05, 0.99, 0.0F, 0.0F, false
   );
   private static final double НъА = 0.03;
   private static final double Нъг = 0.92;
   private static final PredictionModule.ProjectileSpec л = new PredictionModule.ProjectileSpec(
      Нът, PredictionModule.PhysicsGroup.BOBBER, 0.03, 0.92, 0.0F, 0.0F, true
   );
   private static final Identifier э = Identifier.fromNamespaceAndPath(НъЖ, НъЭ);

   private void В(HudRenderEvent var1) {
      if (MC.level != null && MC.player != null && this.Ж == MC.level) {
         GuiRenderContext.setMatrix(new Matrix4f());
         GuiDrawing.beginBatch(SdfFonts.medium());

         try {
            this.Т8();
         } finally {
            GuiDrawing.endBatch(SdfFonts.medium());
         }
      } else {
         this.ТВ();
      }
   }

   private List<PredictionModule.ProjectileLaunch> б(float var1) {
      if (!this.showInHandsSetting.getValue()) {
         return List.of();
      } else {
         LocalPlayer var2 = MC.player;
         if (var2.isUsingItem()) {
            List<PredictionModule.ProjectileLaunch> var3 = this.б(var2.getItemInHand(var2.getUsedItemHand()), true, var1);
            if (!var3.isEmpty()) {
               return var3;
            }
         }

         List<PredictionModule.ProjectileLaunch> var4 = this.б(var2.getMainHandItem(), false, var1);
         return var4.isEmpty() ? this.б(var2.getOffhandItem(), false, var1) : var4;
      }
   }

   private boolean б(PredictionModule.ProjectileSpec var1) {
      String var3 = var1.group();

      String var2 = switch (var3) {
         case "Эндер жемчуг" -> НФO;
         case "Лук", "Арбалет" -> НФТ;
         case "Удочка" -> НФЧ;
         case "Ветрозаряд" -> НФв;
         default -> var1.group();
      };
      return this.predictionTargetsSetting.isSelected(var2);
   }

   private List<PredictionModule.ProjectileLaunch> б(ItemStack var1, boolean var2, float var3) {
      PredictionModule.ProjectileSpec var4 = this.б(var1, var2);
      if (var4 != null && this.б(var4)) {
         LocalPlayer var5 = MC.player;
         float var6 = var5.getXRot();
         float var7 = var5.getYRot();
         Vec3 var8 = new Vec3(
            Mth.lerp((double)var3, var5.xo, var5.getX()), Mth.lerp((double)var3, var5.yo, var5.getY()), Mth.lerp((double)var3, var5.zo, var5.getZ())
         );
         double var9 = var5.getEyeY() - var5.getY();
         if (var4.physics() == PredictionModule.PhysicsGroup.BOBBER) {
            PredictionModule.ProjectileLaunch var19 = this.ж(var4, var8, var9, var6, var7);
            return var19 == null ? List.of() : List.of(var19.withInfo(true));
         } else {
            boolean var11 = var4 == П && this.Б(var1);
            float[] var12 = var11 ? field_34 : new float[]{0.0F};
            ArrayList var13 = new ArrayList(var12.length);

            for (float var17 : var12) {
               PredictionModule.ProjectileLaunch var18 = this.б(var4, var8, var9, var6, var7 + var17);
               if (var18 != null) {
                  var13.add(var18.withInfo(var17 == 0.0F).withItem(var1));
               }
            }

            return var13;
         }
      } else {
         return List.of();
      }
   }

   private void б(BufferBuilder var1, Matrix4f var2, Vec3 var3, float var4, float var5, int var6) {
      Vector4f var7 = ColorUtils.normalizedArgb(var6);
      var1.addVertex(var2, (float)var3.x, (float)var3.y, (float)var3.z).setUv(var4, var5).setColor(var7.x, var7.y, var7.z, var7.w);
   }

   private int ж(BufferBuilder var1, Matrix4f var2, Vec3 var3, PredictionModule.ProjectilePath var4, float var5) {
      Vec3 var6 = var4.normal() == null ? this.method_44f__Vec3_1tpvibv(var4.impact(), var3) : var4.normal();
      Vec3 var7 = var6.cross(Math.abs(var6.y) > 0.92 ? new Vec3(1.0, 0.0, 0.0) : new Vec3(0.0, 1.0, 0.0));
      if (var7.lengthSqr() < 1.0E-8) {
         return 0;
      } else {
         var7 = var7.normalize();
         Vec3 var8 = var6.cross(var7).normalize();
         Vec3 var9 = var4.impact().add(var6.scale(0.02)).subtract(var3);
         double var10 = 0.55F;
         int var12 = this.ж(1.0F);
         int var13 = 0;
         float var14 = 0.93F + 0.07F * Mth.sin((double)(var5 * 4.0F));
         var13 += this.б(var1, var2, var9, var7, var8, var10 * 0.78 * (double)var14, var10 * (double)var14, 0.0F, 1.0F, this.я(var12, 235));
         var13 += this.б(var1, var2, var9, var7, var8, 0.004, var10 * 0.58, 0.5F, 0.0F, this.я(var12, 110));
         float var15 = var5 * 0.9F % 1.0F;
         float var16 = 1.0F - var15;
         double var17 = var10 * (0.65 + (double)var15 * 1.15);
         return var13 + this.б(var1, var2, var9, var7, var8, var17 * 0.93, var17, 0.0F, 1.0F, this.я(var12, Math.round(200.0F * var16 * var16)));
      }
   }

   private PredictionModule.ProjectileLaunch ж(PredictionModule.ProjectileSpec var1, Vec3 var2, double var3, float var5, float var6) {
      float var7 = Mth.cos((double)(-var6 * (float) (Math.PI / 180.0) - (float) Math.PI));
      float var8 = Mth.sin((double)(-var6 * (float) (Math.PI / 180.0) - (float) Math.PI));
      float var9 = -Mth.cos((double)(-var5 * (float) (Math.PI / 180.0)));
      float var10 = Mth.sin((double)(-var5 * (float) (Math.PI / 180.0)));
      Vec3 var11 = new Vec3((double)(-var8), (double)Mth.clamp(-(var10 / var9), -5.0F, 5.0F), (double)(-var7));
      double var12 = var11.length();
      if (var12 < 1.0E-6) {
         return null;
      } else {
         Vec3 var14 = new Vec3(var2.x - (double)var8 * 0.3, var2.y + var3, var2.z - (double)var7 * 0.3);
         return new PredictionModule.ProjectileLaunch(var1, var14, var11.scale(0.6 / var12 + 0.5), true, false);
      }
   }

   private static RenderPipeline ж(String var0, CompareOp var1) {
      return RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(var0)
         .withVertexShader(ResourceIdentifiers.core(НЙ0))
         .withFragmentShader(ResourceIdentifiers.core(НЙу))
         .withDepthTest(var1)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build();
   }

   private int я(int var1, int var2) {
      return ColorUtils.packArgb(ColorUtils.red(var1), ColorUtils.green(var1), ColorUtils.blue(var1), (double)Mth.clamp(var2, 0, 255));
   }

   private PredictionModule.EntityPrediction method_431__PredictionModule_OUsEG3gWR4IwzPuj_1nodly4(List<Vec3> var1, PredictionModule.ProjectileLaunch var2) {
      Entity var3 = var2.source();
      Entity var4 = (Entity)(var3 instanceof Projectile var5 ? var5.getOwner() : MC.player);
      List<Entity> var18 = MC.level
         .getEntities(
            (Entity)(var3 == null ? MC.player : var3),
            this.б(var1),
            var3x -> this.и(var3x) && (var3x != var4 || !var3x.getBoundingBox().inflate(0.3).contains(var2.origin()))
         );
      if (var18.isEmpty()) {
         return null;
      } else {
         for (int var6 = 0; var6 < var1.size() - 1; var6++) {
            Vec3 var7 = var1.get(var6);
            Vec3 var8 = var1.get(var6 + 1);
            Entity var9 = null;
            Vec3 var10 = null;
            double var11 = Double.MAX_VALUE;

            for (Entity var14 : var18) {
               Optional<Vec3> var15 = var14.getBoundingBox().inflate(0.3).clip(var7, var8);
               if (!var15.isEmpty()) {
                  double var16 = var7.distanceToSqr(var15.get());
                  if (!(var16 >= var11)) {
                     var9 = var14;
                     var10 = var15.get();
                     var11 = var16;
                  }
               }
            }

            if (var9 != null) {
               return new PredictionModule.EntityPrediction(var9, var10, var6);
            }
         }

         return null;
      }
   }

   private int б(BufferBuilder var1, Matrix4f var2, Vec3 var3, Entity var4) {
      AABB var5 = var4.getBoundingBox().inflate(0.06);
      int var6 = хх;
      Vec3[] var7 = new Vec3[]{
         new Vec3(var5.minX, var5.minY, var5.minZ),
         new Vec3(var5.maxX, var5.minY, var5.minZ),
         new Vec3(var5.maxX, var5.minY, var5.maxZ),
         new Vec3(var5.minX, var5.minY, var5.maxZ)
      };
      Vec3[] var8 = new Vec3[]{
         new Vec3(var5.minX, var5.maxY, var5.minZ),
         new Vec3(var5.maxX, var5.maxY, var5.minZ),
         new Vec3(var5.maxX, var5.maxY, var5.maxZ),
         new Vec3(var5.minX, var5.maxY, var5.maxZ)
      };
      int var9 = 0;

      for (int var10 = 0; var10 < 4; var10++) {
         int var11 = (var10 + 1) % 4;
         var9 += this.б(var1, var2, var3, var7[var10], var7[var11], var6);
         var9 += this.б(var1, var2, var3, var8[var10], var8[var11], var6);
         var9 += this.б(var1, var2, var3, var7[var10], var8[var10], var6);
      }

      return var9;
   }

   private DynamicTexture method_436__DynamicTexture_1daxgp8() {
      if (this.field_41d__DynamicTexture_1daxgp8 == null) {
         try (ByteArrayInputStream var1 = new ByteArrayInputStream(Base64.getDecoder().decode(НЮ诶))) {
            NativeImage var2 = NativeImage.read(var1);
            this.field_41d__DynamicTexture_1daxgp8 = new DynamicTexture(() -> НЮ西, var2);
            MC.getTextureManager().register(э, this.field_41d__DynamicTexture_1daxgp8);
         } catch (IOException var61) {
            throw new IllegalStateException(НЮБ, var61);
         }
      }

      return this.field_41d__DynamicTexture_1daxgp8;
   }

   private boolean Б(ItemStack var1) {
      if (MC.level != null && var1 != null && !var1.isEmpty()) {
         Reference var2 = MC.level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.MULTISHOT);
         return EnchantmentHelper.getItemEnchantmentLevel(var2, var1) > 0;
      } else {
         return false;
      }
   }

   private void б(Matrix4f var1, Vec3 var2, float var3) {
      BufferBuilder var4 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      int var5 = 0;

      for (PredictionModule.ProjectilePath var7 : this.ЕЭ) {
         if (var7.spec() == а) {
            var5 += this.б(var4, var1, var2, var7, var3);
            if (var7.impact() != null && this.б(var7)) {
               var5 += this.б(var4, var1, var2, var7);
            }
         }
      }

      this.б(var4, var5, this.Е5);
   }

   private PredictionModule.ProjectileSpec method_431__PredictionModule_k4RGipAvwRe7gEWY_i5bhf8(Entity var1) {
      if (var1 instanceof ThrownEnderpearl) {
         return З;
      } else if (var1 instanceof Snowball) {
         return field_41d__PredictionModule_k4RGipAvwRe7gEWY_i5bhf8;
      } else if (var1 instanceof ThrownEgg) {
         return Щ;
      } else if (var1 instanceof AbstractThrownPotion) {
         return а;
      } else if (var1 instanceof ThrownExperienceBottle) {
         return с;
      } else if (var1 instanceof AbstractWindCharge) {
         return х;
      } else if (var1 instanceof ThrownTrident) {
         return 必;
      } else if (var1 instanceof AbstractArrow) {
         return ф;
      } else {
         return var1 instanceof FishingHook ? л : null;
      }
   }

   private void Т必() {
      this.ЕЙ.clear();

      for (Entity var2 : MC.level.entitiesForRendering()) {
         if (this.ЕЙ.size() >= 12) {
            break;
         }

         PredictionModule.ProjectileLaunch var3 = this.method_431__PredictionModule_MUtOKzcJm6XOjT8A_1l9vipl(var2);
         if (var3 != null) {
            this.method_431__void(this.ЕЙ, var3.withInfo(true));
         }
      }
   }

   private int б(BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3 var4, Vec3 var5, double var6, double var8, float var10, float var11, int var12) {
      if (ColorUtils.alpha(var12) <= 1) {
         return 0;
      } else {
         byte var13 = 0;

         for (int var14 = 0; var14 < 44; var14++) {
            float var15 = (float) (Math.PI * 2) * (float)var14 / 44.0F;
            float var16 = (float) (Math.PI * 2) * (float)(var14 + 1) / 44.0F;
            Vec3 var17 = var4.scale((double)Mth.cos((double)var15)).add(var5.scale((double)Mth.sin((double)var15)));
            Vec3 var18 = var4.scale((double)Mth.cos((double)var16)).add(var5.scale((double)Mth.sin((double)var16)));
            float var19 = (float)var14 / 44.0F;
            float var20 = (float)(var14 + 1) / 44.0F;
            this.б(var1, var2, var3.add(var17.scale(var6)), var19, var10, var12);
            this.б(var1, var2, var3.add(var17.scale(var8)), var19, var11, var12);
            this.б(var1, var2, var3.add(var18.scale(var8)), var20, var11, var12);
            this.б(var1, var2, var3.add(var18.scale(var6)), var20, var10, var12);
            var13 = (byte)(var13 + 4);
         }

         return var13;
      }
   }

   @Override
   public void onEnable() {
      this.ТВ();
   }

   private ItemStack method_431__ItemStack_1batz4a(Entity var1) {
      if (var1 instanceof ThrownEnderpearl) {
         return new ItemStack(Items.ENDER_PEARL);
      } else if (var1 instanceof ThrowableItemProjectile var3) {
         return var3.getItem().copyWithCount(1);
      } else if (var1 instanceof AbstractArrow var2) {
         return var2.getPickupItemStackOrigin().copyWithCount(1);
      } else if (var1 instanceof AbstractWindCharge) {
         return new ItemStack(Items.WIND_CHARGE);
      } else {
         return var1 instanceof FishingHook ? new ItemStack(Items.FISHING_ROD) : ItemStack.EMPTY;
      }
   }

   private int б(float var1, float var2, double var3, boolean var5) {
      float var6 = var5 ? Mth.clamp(var1 / 0.05F, 0.0F, 1.0F) : 1.0F;
      float var7 = Mth.clamp(((float)var3 - 0.45F) / 1.1F, 0.0F, 1.0F);
      float var8 = 0.58F + 0.42F * Mth.sin((double)(var1 * 13.0F - var2 * 6.0F));
      return this.я(this.ж(var1), Math.round(255.0F * var6 * var7 * var8));
   }

   private PredictionModule.ProjectileLaunch method_431__PredictionModule_MUtOKzcJm6XOjT8A_1l9vipl(Entity var1) {
      PredictionModule.ProjectileSpec var2 = this.method_431__PredictionModule_k4RGipAvwRe7gEWY_i5bhf8(var1);
      if (var2 == null) {
         return null;
      } else {
         Vec3 var3 = var1.getDeltaMovement();
         if (var3.lengthSqr() < 1.0E-4) {
            return null;
         } else if (!var2.stopsInWater() || !var1.isInWater() && !var1.onGround()) {
            return var1.distanceToSqr(MC.player) > 16384.0
               ? null
               : new PredictionModule.ProjectileLaunch(
                  var2, var1.position(), var3, false, true, var1, var1 instanceof ThrowableItemProjectile var4 ? var4.getItem().copy() : ItemStack.EMPTY
               );
         } else {
            return null;
         }
      }
   }

   private AABB б(List<Vec3> var1) {
      double var2 = Double.MAX_VALUE;
      double var4 = Double.MAX_VALUE;
      double var6 = Double.MAX_VALUE;
      double var8 = -Double.MAX_VALUE;
      double var10 = -Double.MAX_VALUE;
      double var12 = -Double.MAX_VALUE;

      for (Vec3 var15 : var1) {
         var2 = Math.min(var2, var15.x);
         var4 = Math.min(var4, var15.y);
         var6 = Math.min(var6, var15.z);
         var8 = Math.max(var8, var15.x);
         var10 = Math.max(var10, var15.y);
         var12 = Math.max(var12, var15.z);
      }

      return new AABB(var2, var4, var6, var8, var10, var12).inflate(2.0);
   }

   private void О(WorldRenderEvent var1) {
      if (this.Ж != MC.level || MC.player == null || MC.level == null) {
         this.ТВ();
      }

      this.ЕЭ.clear();
      if (MC.player != null && MC.level != null) {
         this.method_35_44f(var1.getDeltaTracker().getGameTimeDeltaPartialTick(true));
         if (!this.ЕЭ.isEmpty()) {
            this.method_32(var1);
         }
      }
   }

   private void Тк() {
      for (PredictionModule.ProjectilePath var2 : this.ЕЭ) {
         if (var2.spec() == а && var2.impact() != null && !var2.item().isEmpty() && (var2.source() == null || !var2.source().isRemoved())) {
            Vector2f var3 = ScreenProjection.projectToScreen(var2.impact());
            if (var3 != null) {
               PredictionModule.TargetStyle var4 = this.б(var2.item());
               ArrayList var5 = new ArrayList();
               if (this.б(var2)) {
                  var5.add(String.format(Locale.ROOT, Localization.translate(НЮо), var4.radius()));
               }

               float var6 = var2.handheld() ? 0.0F : MC.getDeltaTracker().getGameTimeDeltaPartialTick(false);
               var5.add(String.format(Locale.ROOT, Localization.translate(НЮЪ), Math.max(0.0F, (float)var2.ticks() - var6) / 20.0F));
               this.б(var3, var4.name(), String.join(НЮЯ, var5), var2.item());
            }
         }
      }
   }

   private void Т8() {
      for (PredictionModule.TooltipState var2 : this.Е7.values()) {
         var2.ДЗ = false;
      }

      for (PredictionModule.ProjectilePath var11 : this.ЕЭ) {
         if (var11.spec() != а && !var11.handheld() && var11.source() != null && !var11.source().isRemoved() && var11.impact() != null) {
            PredictionModule.TooltipState var3 = this.Е7
               .computeIfAbsent(var11.source().getId(), var2x -> new PredictionModule.TooltipState(this.method_431__ItemStack_1batz4a(var11.source())));
            var3.З = var11;
            var3.ДЗ = true;
            Entity var4 = ((Projectile)var11.source()).getOwner();
            var3.ЛФ = var4 == null ? Localization.translate(НЮЧ) : var4.getName().getString();
         }
      }

      Iterator<PredictionModule.TooltipState> var10 = this.Е7.values().iterator();

      while (var10.hasNext()) {
         PredictionModule.TooltipState var12 = var10.next();
         if (!this.б(var12.З.spec())) {
            var10.remove();
         } else {
            var12.timedAnimation.update(var12.ДЗ ? 1.0F : 0.0F);
            if (!var12.ДЗ && var12.timedAnimation.getValue() <= 0.01F) {
               var10.remove();
            } else {
               Vector2f var13 = ScreenProjection.projectToScreen(var12.З.impact());
               if (var13 != null && !(var12.timedAnimation.getValue() <= 0.01F)) {
                  float var14 = MC.getDeltaTracker().getGameTimeDeltaPartialTick(false);
                  float var5 = var12.ДЗ ? Math.max(0.0F, (float)var12.З.ticks() - var14) / 20.0F : 0.0F;
                  GuiRenderContext.setOpacity(255.0F * var12.timedAnimation.getValue());

                  try {
                     this.б(var13, var12.ЛФ, String.format(Locale.ROOT, Localization.translate(НЮl), var5), var12.й);
                  } finally {
                     GuiRenderContext.resetOpacity();
                  }
               }
            }
         }
      }

      this.Тк();
   }

   private double б(double var1) {
      return Math.max(0.012, 0.007 * var1);
   }

   private void ТВ() {
      this.ЕЭ.clear();
      this.Е7.clear();
      this.Ж = MC.level;
      this.ЕЙ.clear();
      this.Нг = Long.MIN_VALUE;
   }

   private int ж(float var1) {
      int var2 = ThemeEditor.Я(ThemeColorRole.MAIN);
      int var3 = ThemeEditor.Я(ThemeColorRole.MAIN_TWO);
      return ColorUtils.lerpRgbaVector(var2, var3, Mth.clamp(var1, 0.0F, 1.0F));
   }

   private Vec3 method_44f__Vec3_1tpvibv(Vec3 var1, Vec3 var2) {
      Vec3 var3 = var2.subtract(var1);
      return var3.lengthSqr() < 1.0E-6 ? new Vec3(0.0, 1.0, 0.0) : var3.normalize();
   }

   private static RenderPipeline б(String var0, CompareOp var1) {
      return RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(var0)
         .withVertexShader(ResourceIdentifiers.core(НЙн))
         .withFragmentShader(ResourceIdentifiers.core(НЙ_))
         .withDepthTest(var1)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build();
   }

   private void method_431__void(List<PredictionModule.ProjectilePath> var1, PredictionModule.ProjectileLaunch var2) {
      if (var2 != null && this.б(var2.spec())) {
         PredictionModule.ProjectilePath var3 = this.б(var2);
         if (var3.path().size() >= 2) {
            var1.add(var3);
         }
      }
   }

   private int б(BufferBuilder var1, Matrix4f var2, Vec3 var3, PredictionModule.ProjectilePath var4) {
      PredictionModule.TargetStyle var5 = this.б(var4.item());
      Vec3 var6 = var4.impact().subtract(var3).add(0.0, 0.025, 0.0);
      Vec3 var7 = new Vec3(1.0, 0.0, 0.0);
      Vec3 var8 = new Vec3(0.0, 0.0, 1.0);
      double var9 = (double)var5.radius();
      int var11 = this.б(var1, var2, var6, var7, var8, 0.0, var9, 0.5F, 0.5F, this.я(var5.color(), 24));
      return var11 + this.б(var1, var2, var6, var7, var8, var9 - 0.035, var9 + 0.035, 0.0F, 1.0F, this.я(var5.color(), 200));
   }

   private void б(Matrix4f var1, Vec3 var2) {
      BufferBuilder var3 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      int var4 = 0;

      for (PredictionModule.ProjectilePath var6 : this.ЕЭ) {
         if (var6.spec() != а && var6.victim() != null) {
            var4 += this.б(var3, var1, var2, var6.victim());
         }
      }

      this.б(var3, var4, this.Ея);
   }

   private PredictionModule.ProjectileSpec б(ItemStack var1, boolean var2) {
      Item var3 = var1.getItem();
      if (var3 == Items.ENDER_PEARL) {
         return З;
      } else if (var3 == Items.SNOWBALL) {
         return field_41d__PredictionModule_k4RGipAvwRe7gEWY_i5bhf8;
      } else if (var3 == Items.EGG) {
         return Щ;
      } else if (var3 == Items.SPLASH_POTION || var3 == Items.LINGERING_POTION) {
         return а;
      } else if (var3 == Items.EXPERIENCE_BOTTLE) {
         return с;
      } else if (var3 == Items.WIND_CHARGE) {
         return х;
      } else if (var3 == Items.TRIDENT) {
         return 必;
      } else if (var3 == Items.FISHING_ROD) {
         return л;
      } else if (var3 instanceof BowItem) {
         if (MC.player.getProjectile(var1).isEmpty() && !MC.player.hasInfiniteMaterials()) {
            return null;
         } else {
            float var5 = var2 ? BowItem.getPowerForTime(MC.player.getTicksUsingItem()) : 1.0F;
            return var5 < 0.1F
               ? null
               : new PredictionModule.ProjectileSpec(ф.group(), PredictionModule.PhysicsGroup.ARROW, 0.05, 0.99, var5 * 3.0F, 0.0F, false);
         }
      } else if (!(var3 instanceof CrossbowItem)) {
         return null;
      } else if (!CrossbowItem.isCharged(var1)) {
         return null;
      } else {
         ChargedProjectiles var4 = (ChargedProjectiles)var1.get(DataComponents.CHARGED_PROJECTILES);
         return var4 != null && var4.contains(Items.FIREWORK_ROCKET) ? null : П;
      }
   }

   public PredictionModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.showInHandsSetting = new BooleanSetting(НЙк, true);
      this.Е4 = б(НЙ3, CompareOp.ALWAYS_PASS);
      this.Ея = ж(НЙ衣, CompareOp.GREATER_THAN_OR_EQUAL);
      this.Е5 = ж(НЙХ, CompareOp.ALWAYS_PASS);
      this.worldRenderEventListener = this::О;
      this.hudRenderEventListener = this::В;
      this.ЕЭ = new ArrayList<>();
      this.ЕЙ = new ArrayList<>();
      this.Нг = Long.MIN_VALUE;
      this.Е7 = new LinkedHashMap<>();
      this.addSettings(new Setting[]{this.predictionTargetsSetting, this.showInHandsSetting});
   }

   private int б(BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3 var4, Vec3 var5, int var6) {
      Vec3 var7 = var4.subtract(var3);
      Vec3 var8 = var5.subtract(var3);
      Vec3 var9 = var8.subtract(var7).cross(var7);
      if (var9.lengthSqr() < 1.0E-8) {
         return 0;
      } else {
         var9 = var9.normalize();
         Vec3 var10 = var9.scale(this.б(var7.length()));
         Vec3 var11 = var9.scale(this.б(var8.length()));
         this.б(var1, var2, var7.add(var10), 0.0F, 0.0F, var6);
         this.б(var1, var2, var7.subtract(var10), 0.0F, 1.0F, var6);
         this.б(var1, var2, var8.subtract(var11), 1.0F, 1.0F, var6);
         this.б(var1, var2, var8.add(var11), 1.0F, 0.0F, var6);
         return 4;
      }
   }

   private PredictionModule.ProjectileLaunch б(PredictionModule.ProjectileSpec var1, Vec3 var2, double var3, float var5, float var6) {
      LocalPlayer var7 = MC.player;
      Vec3 var8 = var7.getDeltaMovement();
      Vec3 var9 = new Vec3(
         (double)(-Mth.sin((double)(var6 * (float) (Math.PI / 180.0))) * Mth.cos((double)(var5 * (float) (Math.PI / 180.0)))),
         (double)(-Mth.sin((double)((var5 + var1.roll()) * (float) (Math.PI / 180.0)))),
         (double)(Mth.cos((double)(var6 * (float) (Math.PI / 180.0))) * Mth.cos((double)(var5 * (float) (Math.PI / 180.0))))
      );
      Vec3 var10 = var9.normalize().scale((double)var1.speed()).add(var8.x, var7.onGround() ? 0.0 : var8.y, var8.z);
      return new PredictionModule.ProjectileLaunch(var1, var2.add(0.0, var3 - 0.1, 0.0), var10, true, false);
   }

   private void б(BufferBuilder var1, int var2, RenderPipeline var3) {
      MeshData var4 = var1.build();
      if (var4 != null) {
         if (var2 == 0) {
            var4.close();
         } else {
            GpuBuffer var5 = null;

            try {
               DrawState var6 = var4.drawState();
               int var7 = var6.indexCount();
               AutoStorageIndexBuffer var8 = RenderSystem.getSequentialBuffer(var6.primitiveTopology());
               GpuBuffer var9 = var8.getBuffer(var7);
               IndexType var10 = var8.type();
               var5 = RenderSystem.getDevice().createBuffer(() -> НЮ弟, 32, var4.vertexBuffer());
               RenderTarget var11 = MC.gameRenderer.mainRenderTarget();
               CommandEncoder var12 = RenderSystem.getDevice().createCommandEncoder();
               RenderPass var13 = var12.createRenderPass(
                  () -> НЮК, var11.getColorTextureView(), Optional.empty(), var11.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var13);
                  var13.setPipeline(var3);
                  var13.setVertexBuffer(0, var5.slice());
                  var13.setIndexBuffer(var9, var10);
                  var13.drawIndexed(var7, 1, 0, 0, 0);
               } catch (Throwable var21) {
                  if (var13 != null) {
                     try {
                        var13.close();
                     } catch (Throwable var20) {
                        var21.addSuppressed(var20);
                     }
                  }

                  throw var21;
               }

               if (var13 != null) {
                  var13.close();
               }
            } finally {
               if (var5 != null) {
                  var5.close();
               }

               var4.close();
            }
         }
      }
   }

   private PredictionModule.ProjectilePath б(PredictionModule.ProjectileLaunch var1) {
      PredictionModule.ProjectileSpec var2 = var1.spec();
      PredictionModule.PhysicsGroup var3 = var2.physics();
      ArrayList var4 = new ArrayList();
      var4.add(var1.origin());
      Vec3 var5 = var1.origin();
      Vec3 var6 = var1.velocity();
      Vec3 var7 = null;
      Fluid var8 = var2.stopsInWater() ? Fluid.ANY : Fluid.NONE;

      for (int var9 = 0; var9 < 400; var9++) {
         double var10 = var1.source() != null && var1.source().isNoGravity() ? 0.0 : var2.gravity();
         if (var3.Щ5) {
            var6 = var6.add(0.0, -var10, 0.0);
         }

         double var12 = (var2 == З || var2 == а) && MC.level.getFluidState(BlockPos.containing(var5)).is(FluidTags.WATER) ? 0.8 : var2.drag();
         if (var3.Щэ) {
            var6 = var6.scale(var12);
         }

         Vec3 var14 = var5.add(var6);
         BlockHitResult var15 = MC.level.clip(new ClipContext(var5, var14, Block.COLLIDER, var8, MC.player));
         boolean var16 = var15.getType() != Type.MISS;
         var5 = var16 ? var15.getLocation() : var14;
         var4.add(var5);
         if (var16) {
            var7 = var15.getDirection().getUnitVec3();
            break;
         }

         if (!var3.Щэ) {
            var6 = var6.scale(var12);
         }

         if (!var3.Щ5) {
            var6 = var6.add(0.0, -var10, 0.0);
         }

         if (var5.y < (double)(MC.level.getMinY() - 16)) {
            break;
         }
      }

      PredictionModule.EntityPrediction var17 = this.method_431__PredictionModule_OUsEG3gWR4IwzPuj_1nodly4(var4, var1);
      if (var17 != null) {
         ArrayList var18 = new ArrayList(var4.subList(0, var17.step() + 1));
         var18.add(var17.position());
         return new PredictionModule.ProjectilePath(
            var2, var18, var17.position(), null, var17.entity(), var17.step() + 1, var1.handheld(), var1.info(), var1.source(), var1.item()
         );
      } else {
         return new PredictionModule.ProjectilePath(
            var2, var4, var7 == null ? null : var5, var7, null, var4.size() - 1, var1.handheld(), var1.info(), var1.source(), var1.item()
         );
      }
   }

   private void method_35_44f(float var1) {
      for (PredictionModule.ProjectileLaunch var3 : this.б(var1)) {
         this.method_431__void(this.ЕЭ, var3);
      }

      long var6 = MC.level.getGameTime();
      if (var6 != this.Нг) {
         this.Нг = var6;
         this.Т必();
      }

      for (PredictionModule.ProjectilePath var5 : this.ЕЙ) {
         if (this.б(var5.spec()) && (var5.source() == null || !var5.source().isRemoved())) {
            this.ЕЭ.add(var5);
         }
      }
   }

   private void б(Vector2f var1, String var2, String var3, ItemStack var4) {
      byte var5 = 12;
      byte var6 = 12;
      float var7 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var2, var5);
      float var8 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var3, var6);
      float var9 = 34.0F + var7 + 8.0F + var8;
      float var10 = 26.0F;
      float var11 = HudScaleCoordinates.getScale();
      float var12 = var1.x - var9 * var11 / 2.0F;
      float var13 = var1.y - var10 * var11 - 14.0F;
      GuiRenderContext.pushScale(var12, var13);
      GuiDrawing.beginBatch(SdfFonts.medium());

      try {
         GuiDrawing.drawThemedPanel(var12, var13, var9, var10, 8.0F);
         float var14 = var12 + 26.0F;
         if (var4.is(Items.ENDER_PEARL)) {
            GuiDrawing.drawFlippedTexture(
               var12 + 8.0F,
               var13 + 5.0F,
               16.0F,
               16.0F,
               new Vector4f(0.0F),
               new Vector4f(0.0F, 0.0F, 1.0F, 1.0F),
               new Vector4i(-1),
               this.method_436__DynamicTexture_1daxgp8().getTextureView()
            );
         } else {
            GuiDrawing.drawItemTexture(var12 + 8.0F, var13 + 5.0F, 16.0F, 16.0F, new Vector4f(0.0F), new Vector4i(-1), var4);
         }

         GuiDrawing.drawText(SdfFonts.medium(), var2, var14 + 2.0F, var13 + 6.0F, var5, ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT));
         GuiDrawing.drawText(SdfFonts.medium(), var3, var14 + var7 + 8.0F, var13 + 6.0F, var6, ThemeEditor.Я(ThemeColorRole.WINDOW_SUR_TEXT));
      } finally {
         GuiDrawing.endBatch(SdfFonts.medium());
         GuiRenderContext.popTransform();
      }
   }

   private int б(BufferBuilder var1, Matrix4f var2, Vec3 var3, PredictionModule.ProjectilePath var4, float var5) {
      List<Vec3> var6 = var4.path();
      int var7 = var6.size();
      Vec3[] var8 = new Vec3[var7];
      int[] var9 = new int[var7];

      for (int var10 = 0; var10 < var7; var10++) {
         Vec3 var11 = var6.get(var10);
         Vec3 var12 = var6.get(Math.min(var7 - 1, var10 + 1)).subtract(var6.get(Math.max(0, var10 - 1)));
         Vec3 var13 = var11.subtract(var3);
         Vec3 var14 = var12.cross(var13);
         double var15 = var13.length();
         var8[var10] = (var14.lengthSqr() < 1.0E-8 ? new Vec3(1.0, 0.0, 0.0) : var14.normalize())
            .scale(this.б(var15) * (double)(var4.spec() == а ? 0.25F : 1.0F));
         var9[var10] = var4.spec() == а ? this.ж((float)var10 / (float)(var7 - 1)) : this.б((float)var10 / (float)(var7 - 1), var5, var15, var4.handheld());
      }

      byte var17 = 0;

      for (int var18 = 0; var18 < var7 - 1; var18++) {
         if (ColorUtils.alpha(var9[var18]) > 1 || ColorUtils.alpha(var9[var18 + 1]) > 1) {
            float var19 = (float)var18 / (float)(var7 - 1);
            float var20 = (float)(var18 + 1) / (float)(var7 - 1);
            Vec3 var21 = var6.get(var18).subtract(var3);
            Vec3 var22 = var6.get(var18 + 1).subtract(var3);
            this.б(var1, var2, var21.add(var8[var18]), var19, 0.0F, var9[var18]);
            this.б(var1, var2, var21.subtract(var8[var18]), var19, 1.0F, var9[var18]);
            this.б(var1, var2, var22.subtract(var8[var18 + 1]), var20, 1.0F, var9[var18 + 1]);
            this.б(var1, var2, var22.add(var8[var18 + 1]), var20, 0.0F, var9[var18 + 1]);
            var17 = (byte)(var17 + 4);
         }
      }

      return var17;
   }

   @Override
   public void onDisable() {
      this.ТВ();
   }

   private void method_32(WorldRenderEvent var1) {
      Vec3 var2 = MC.gameRenderer.mainCamera().position();
      Matrix4f var3 = var1.getPoseStack().last().pose();
      float var4 = (float)(System.currentTimeMillis() % 600000L) / 1000.0F;
      BufferBuilder var5 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      int var6 = 0;

      for (PredictionModule.ProjectilePath var8 : this.ЕЭ) {
         if (var8.spec() != а) {
            var6 += this.б(var5, var3, var2, var8, var4);
            if (var8.impact() != null) {
               var6 += this.ж(var5, var3, var2, var8, var4);
            }
         }
      }

      this.б(var5, var6, this.Е4);
      this.б(var3, var2);
      this.б(var3, var2, var4);
   }

   private boolean б(PredictionModule.ProjectilePath var1) {
      return !var1.handheld() && var1.source() instanceof AbstractThrownPotion && !var1.source().isRemoved();
   }

   private boolean и(Entity var1) {
      return var1.isAlive() && !var1.isSpectator() && var1.canBeHitByProjectile();
   }

   private PredictionModule.TargetStyle б(ItemStack var1) {
      PotionContents var2 = (PotionContents)var1.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY);
      ArrayList var3 = new ArrayList();
      String var4 = "";

      for (MobEffectInstance var6 : var2.getAllEffects()) {
         if (var3.isEmpty()) {
            var4 = BuiltInRegistries.MOB_EFFECT.getKey((MobEffect)var6.getEffect().value()).getPath();
         }

         var3.add(((MobEffect)var6.getEffect().value()).getDisplayName().getString() + (var6.getAmplifier() > 0 ? " " + (var6.getAmplifier() + 1) : ""));
      }

      float var9 = var1.is(Items.LINGERING_POTION) ? 3.0F : 4.0F;

      int var10 = switch (var4) {
         case "instant_damage" -> -44976;
         case "poison" -> -11468976;
         case "slowness" -> -11513601;
         case "weakness", "invisibility" -> -6908266;
         case "instant_health" -> -16726016;
         case "regeneration" -> -38476;
         case "fire_resistance", "strength" -> -29696;
         case "water_breathing" -> -16738616;
         case "night_vision" -> -10223416;
         case "jump_boost" -> -16711786;
         case "speed" -> -10158081;
         default -> 0xFF000000 | var2.getColor();
      };
      return new PredictionModule.TargetStyle(var3.isEmpty() ? var1.getHoverName().getString() : String.join(НФ_, var3), var9, var10);
   }

   private static record EntityPrediction(Entity entity, Vec3 position, int step) {
   }

   private static enum PhysicsGroup {
      THROWN(true, true),
      ARROW(false, false),
      STRAIGHT(false, true),
      BOBBER(true, false);

      private final boolean Щ5;
      private final boolean Щэ;

      private PhysicsGroup(boolean var3, boolean var4) {
         this.Щ5 = var3;
         this.Щэ = var4;
      }
   }

   private static record ProjectileLaunch(
      PredictionModule.ProjectileSpec spec, Vec3 origin, Vec3 velocity, boolean handheld, boolean info, Entity source, ItemStack item
   ) {
      private ProjectileLaunch(PredictionModule.ProjectileSpec var1, Vec3 var2, Vec3 var3, boolean var4, boolean var5) {
         this(var1, var2, var3, var4, var5, null, ItemStack.EMPTY);
      }

      private PredictionModule.ProjectileLaunch withItem(ItemStack var1) {
         return new PredictionModule.ProjectileLaunch(this.spec, this.origin, this.velocity, this.handheld, this.info, this.source, var1.copy());
      }

      private PredictionModule.ProjectileLaunch withInfo(boolean var1) {
         return new PredictionModule.ProjectileLaunch(this.spec, this.origin, this.velocity, this.handheld, var1, this.source, this.item);
      }
   }

   private static record ProjectilePath(
      PredictionModule.ProjectileSpec spec,
      List<Vec3> path,
      Vec3 impact,
      Vec3 normal,
      Entity victim,
      int ticks,
      boolean handheld,
      boolean info,
      Entity source,
      ItemStack item
   ) {
   }

   private static record ProjectileSpec(
      String group, PredictionModule.PhysicsGroup physics, double gravity, double drag, float speed, float roll, boolean stopsInWater
   ) {
   }

   private static record TargetStyle(String name, float radius, int color) {
   }

   private static final class TooltipState {
      private final TimedAnimation timedAnimation = new TimedAnimation(0.0F, 10.0F);
      private final ItemStack й;
      private PredictionModule.ProjectilePath З;
      private String ЛФ;
      private boolean ДЗ;
      private static final float й6 = 10.0F;

      private TooltipState(ItemStack var1) {
         this.й = var1;
      }
   }
}

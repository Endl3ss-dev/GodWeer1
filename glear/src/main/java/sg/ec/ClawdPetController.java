package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class ClawdPetController {
   private static final double св = 0.6;
   private static final double сж = 0.0;
   private static final double сщ = 0.0;
   private static final double с7 = 0.0;
   private static final double сl = 0.0;
   private static final double со = 0.0;
   private static final String ЩЩ西 = new String("clawd");
   private boolean фТ;
   private Level Щ;
   private Player Ж;
   double сЪ;
   double сй;
   double сЯ;
   double сЦ;
   double с4;
   double ся;
   float ГЙ;
   float ГФ;
   ClawdPetController.AnimationState field_417__C_2VavEValpzMAVUor_XTxcc4DKyABS9c3s_jvj3jv = ClawdPetController.AnimationState.IDLE;
   int ГЧ;
   float ГЮ;
   float Гъ;
   float ГЛ;
   float ГO;
   boolean фЧ;
   private double с5;
   private double сэ;
   private double с2;
   private boolean фв;
   private int Гв;
   private int Гж;
   private int Гщ;
   private int Г7;
   private int Гl;
   private int Го;
   private int ГЪ;
   private int Гй;
   private ClawdPetController.AnimationState Н;
   private int ГЯ;
   private int ГЦ;
   private int Г4;
   private int Гя;
   private boolean фж;
   private final Random т = new Random();
   private boolean фщ;
   private static final double ЩНС = 0.035;
   private static final double ЩНд = 3.0;
   private static final double ЩНИ = 0.025;
   private static final double ЩН9 = 0.003;
   private static final double ЩНк = 1.6;
   private static final double ЩН3 = 1.2000000000000002;
   private static final double ЩН衣 = 0.4;
   private static final double ЩНХ = 6.0;
   private static final double ЩН1 = 0.42;
   private static final double ЩНн = 3.0;
   private static final double ЩН_ = 0.34;
   private static final double ЩН0 = 0.26;
   private static final double ЩНу = 0.45;
   private static final double ЩНI = 1.15;
   private static final double ЩНы = 0.05;
   private static final double ЩНш = 1.35;
   private static final double ЩНц = 0.55;
   private static final double ЩЩЕ = 1.2;
   private static final double ЩЩЗ = 1.4;
   private static final double ЩЩН = 1.4;
   private static final double ЩЩЩ = 6.0;
   private static final double ЩЩа = 28.0;
   private static final double ЩЩс = 14.0;
   private static final float ЩЩх = 0.35F;
   private static final float ЩЩ必 = 10.0F;
   private static final double ЩЩП = 0.25;
   private static final float ЩЩф = 90.0F;
   private static final float ЩЩл = 0.45F;
   private static final float ЩЩД = -14.0F;
   private static final float ЩЩШ = 14.0F;
   private static final double ЩЩР = 0.3;
   private static final double ЩЩз = 0.1;
   private static final double ЩЩр = 0.99;
   private static final double ЩЩГ = 0.99;
   private static final double ЩЩт = 0.15;
   private static final double ЩЩА = 0.14;
   private static final double ЩЩг = 0.055;
   private static final double ЩЩЖ = 0.92;
   private static final double ЩЩЭ = 0.92;
   private static final double ЩЩЙ = -1.2;
   private static final double ЩЩФ = 0.08;
   private static final double ЩЩЮ = 0.98;
   private static final double ЩЩъ = 1.0E-5;
   private static final double ЩЩЛ = 1.0E-5;
   private static final double ЩЩO = 1.0E-5;
   private static final double ЩЩТ = 1.0E-5;
   private static final double ЩЩЧ = 0.6;
   private static final double ЩЩв = 0.6;
   private static final double ЩЩж = 0.05;
   private static final double ЩЩщ = 0.6;
   private static final double ЩЩ7 = 0.002;
   private static final double ЩЩl = 1.05;
   private static final double ЩЩо = 0.64;
   private static final double ЩЩЪ = 0.56;
   private static final double ЩЩй = 0.3;
   private static final double ЩЩЯ = 0.3;
   private static final double ЩЩЦ = 0.3;
   private static final double ЩЩ4 = 0.72;
   private static final double ЩЩя = 0.3;
   private static final double ЩЩ5 = -0.06;
   private static final double ЩЩэ = -0.059;
   private static final double ЩЩ2 = 0.05;
   private static final double ЩЩ6 = 1.2;
   private static final double ЩЩ8 = 1.2;
   private static final double ЩЩю = 1.5;
   private static final double ЩЩм = 0.01;
   private static final double ЩЩь = 0.001;
   private static final double ЩЩи = 0.03;
   private static final float ЩЩе = 0.16F;
   private static final float ЩЩМ = 0.025F;
   private static final double ЩЩч = 256.0;
   private static final double ЩЩп = 0.56;
   private static final double ЩЩЫ = 0.15;
   private static final double ЩЩ诶 = 4.0;
   private static final float ЩЩБ = 0.7F;
   private static final String ЩЩ弟 = new String("auto");
   private static final double ЩЩК = 0.4;
   private static final String ЩЩО = new String("auto");
   private static final String ЩЩВ = new String("auto");
   private static final ClawdPetController.AnimationState[] field_417__C_2VavEValpzMAVUor_XTxcc4DKyABS9c3s_jvj3jvArray1 = new ClawdPetController.AnimationState[]{
      ClawdPetController.AnimationState.GREETING,
      ClawdPetController.AnimationState.THINKING,
      ClawdPetController.AnimationState.USING_TOOL,
      ClawdPetController.AnimationState.TYPING,
      ClawdPetController.AnimationState.DONE,
      ClawdPetController.AnimationState.ERROR,
      ClawdPetController.AnimationState.WAITING,
      ClawdPetController.AnimationState.DANCE,
      ClawdPetController.AnimationState.ASLEEP,
      ClawdPetController.AnimationState.COFFEE,
      ClawdPetController.AnimationState.ROBOT,
      ClawdPetController.AnimationState.GREETING
   };

   private boolean method_445__boolean(Level var1, Player var2) {
      List var3 = new ArrayList();
      Vec3 sx = Entity.collideBoundingBox(var2, new Vec3(0.0, -0.06, 0.0), this.method_445__AABB_1tphc4s(), var1, var3);
      return sx.y > -0.059;
   }

   public boolean шк() {
      if (this.фТ && this.ш1() && this.ГЦ <= 0 && this.фЧ) {
         Minecraft var1 = Minecraft.getInstance();
         if (var1.gui != null && var1.gui.screen() != null) {
            return false;
         } else {
            LocalPlayer var2 = var1.player;
            if (var2 == null) {
               return false;
            } else {
               Vec3 var3 = var2.getEyePosition();
               Vec3 var4 = var2.getLookAngle();
               if (this.method_445__AABB_1tphc4s().inflate(0.15).clip(var3, var3.add(var4.scale(4.0))).isEmpty()) {
                  return false;
               } else {
                  this.уБ();
                  return true;
               }
            }
         }
      } else {
         return false;
      }
   }

   private boolean method_445__boolean(Level var1, double var2, double var4) {
      MutableBlockPos var6 = new MutableBlockPos();

      for (int var7 = 0; var7 <= 3; var7++) {
         var6.set(Mth.floor(var2), Mth.floor(this.сй - 0.05 - (double)var7), Mth.floor(var4));
         if (!var1.getBlockState(var6).getCollisionShape(var1, var6).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   public void х(WorldRenderEvent var1, CosmeticDefinition var2, float var3) {
      if (this.фТ && this.ш1()) {
         float var4 = var1.getPartialTick();
         double var5 = Mth.lerp((double)var4, this.сЦ, this.сЪ);
         double var7 = Mth.lerp((double)var4, this.с4, this.сй);
         double var9 = Mth.lerp((double)var4, this.ся, this.сЯ);
         float var11 = (float)Math.toDegrees(Math.atan2(-(this.Ж.getX() - var5), this.Ж.getZ() - var9));
         CosmeticRenderOptions var12 = CosmeticRenderOptions.forCosmetic(var2);
         PoseStack var13 = var1.getPoseStack();
         RenderType var14 = RenderTypes.entityTranslucent(var2.texture());
         var13.pushPose();

         try {
            var13.translate(var5 - var1.getCameraPosition().x, var7 - var1.getCameraPosition().y, var9 - var1.getCameraPosition().z);
            var13.scale(var2.scale(), var2.scale(), var2.scale());
            var13.translate(var2.x(), var2.y(), var2.z());
            var12.applyTransform(var13);
            BlockPos var15 = BlockPos.containing(var5, var7 + 0.4, var9);
            ClientLevel var16 = Minecraft.getInstance().level;
            int var17 = var12.getLight(LightCoordsUtil.pack(var16.getBrightness(LightLayer.BLOCK, var15), var16.getBrightness(LightLayer.SKY, var15)));
            String var18 = var12.playback.equals(ЩЩ弟)
               ? var12.stateAnimations.getOrDefault(this.field_417__C_2VavEValpzMAVUor_XTxcc4DKyABS9c3s_jvj3jv.name().toLowerCase(Locale.ROOT), ЩЩО)
               : var12.playback;
            ClawdPetController.AnimationState var19 = this.field_417__C_2VavEValpzMAVUor_XTxcc4DKyABS9c3s_jvj3jv;
            if (!var18.equals(ЩЩВ)) {
               try {
                  var19 = ClawdPetController.AnimationState.valueOf(var18.toUpperCase(Locale.ROOT));
               } catch (IllegalArgumentException var24) {
               }
            }

            ClawdPetGeometry.method_36(
               var13,
               var1.getBuffers().getBuffer(var14),
               ClawdPetGeometry.method_36(
                  this, var19, var11, var4, var12.speed, (float)Math.toRadians((double)(-Minecraft.getInstance().gameRenderer.mainCamera().yRot()))
               ),
               var17,
               var12.getRed(),
               var12.getGreen(),
               var12.getBlue(),
               var3
            );
         } finally {
            var13.popPose();
         }

         if (var1.getBuffers() instanceof WorldRenderBuffers.Buffer var26) {
            var26.flush(var14);
         }
      }
   }

   private void е(Player var1) {
      double var2 = Math.hypot(var1.getDeltaMovement().x, var1.getDeltaMovement().z);
      double var4 = Math.hypot(var1.getX() - this.сЪ, var1.getZ() - this.сЯ);
      boolean var6 = var2 > 0.035 || var4 > 3.0 || var1.swinging || var1.isUsingItem() || var1.hurtTime > 0 || Minecraft.getInstance().gui.screen() != null;
      if (var6) {
         this.Гя = 0;
         if (this.фж) {
            this.уК();
         }
      } else {
         if (this.Гя < 6000) {
            this.Гя++;
         }

         if (!this.фж && this.Гя > 120 && this.фЧ && this.ГЯ <= 0 && this.Гl <= 0) {
            this.фж = true;
            this.field_417__C_2VavEValpzMAVUor_XTxcc4DKyABS9c3s_jvj3jv = ClawdPetController.AnimationState.ASLEEP;
            this.ГЧ = 0;
         }
      }
   }

   private void Ю(double var1) {
      if (var1 <= 0.6) {
         this.сй += var1 + 0.002;
         this.фЧ = true;
         this.Гв = 4;
      } else {
         this.сэ = var1 > 1.05 ? 0.64 : 0.56;
         this.фЧ = false;
         this.Гв = 6;
      }
   }

   private boolean ш1() {
      Minecraft var1 = Minecraft.getInstance();
      if (var1.level != null && this.Ж != null && !this.Ж.isRemoved()) {
         CosmeticDefinition var2 = CosmeticSettings.getPlayerCosmetic(this.Ж, CosmeticCategory.PETS);
         return var2 != null && var2.name().equals(ЩЩ西) && CosmeticSettings.shouldRenderForPlayer(this.Ж, var1);
      } else {
         return false;
      }
   }

   private AABB method_445__AABB_1tphc4s() {
      return new AABB(this.сЪ - 0.3, this.сй, this.сЯ - 0.3, this.сЪ + 0.3, this.сй + 0.72, this.сЯ + 0.3);
   }

   public void х(ClawdPetController.AnimationState var1, int var2) {
      if (this.фТ && this.ш1() && this.Г4 <= 0) {
         this.фж = false;
         this.Гя = 0;
         this.Н = var1;
         this.ГЯ = var2;
         this.Г4 = 40;
         this.field_417__C_2VavEValpzMAVUor_XTxcc4DKyABS9c3s_jvj3jv = var1;
         this.ГЧ = 0;
         this.Гl = 0;
         this.Гщ = 0;
         this.Г7 = 0;
      }
   }

   private boolean шТ() {
      if (this.фж) {
         return true;
      } else {
         return this.ГЯ <= 0
            ? false
            : this.Н == ClawdPetController.AnimationState.ASLEEP
               || this.Н == ClawdPetController.AnimationState.DANCE
               || this.Н == ClawdPetController.AnimationState.COFFEE;
      }
   }

   private double х(Level var1, double var2, double var4, double var6) {
      MutableBlockPos var8 = new MutableBlockPos();

      for (int var9 = 0; var9 < 48; var9++) {
         double var10 = var4 - (double)var9;
         var8.set(Mth.floor(var2), Mth.floor(var10), Mth.floor(var6));
         VoxelShape var12 = var1.getBlockState(var8).getCollisionShape(var1, var8);
         if (!var12.isEmpty()) {
            double var13 = (double)var8.getY() + var12.bounds().maxY;
            if (var13 <= var4 + 0.01) {
               return var13 + 0.001;
            }
         }
      }

      return var4;
   }

   private void х(Minecraft var1, Player var2) {
      if (var2.isDeadOrDying()) {
         this.фж = false;
         this.Н = ClawdPetController.AnimationState.ERROR;
         this.ГЯ = 2;
      }

      ClawdPetController.AnimationState var3;
      if (this.ГЯ > 0 && this.Н != null) {
         var3 = this.Н;
      } else if (this.фж) {
         var3 = ClawdPetController.AnimationState.ASLEEP;
      } else if (this.Гl > 0) {
         var3 = ClawdPetController.AnimationState.GREETING;
      } else if (this.Гщ > 0) {
         var3 = ClawdPetController.AnimationState.DONE;
      } else if (this.Г7 > 0 || var2.hurtTime > 0) {
         var3 = ClawdPetController.AnimationState.ERROR;
      } else if (!this.фЧ) {
         var3 = this.сэ > 0.03 ? ClawdPetController.AnimationState.JUMP : ClawdPetController.AnimationState.FALL;
      } else if (var2 == var1.player && var1.gui.screen() instanceof ChatScreen) {
         var3 = ClawdPetController.AnimationState.TYPING;
      } else if (var2 == var1.player && var1.gui.screen() != null) {
         var3 = ClawdPetController.AnimationState.WAITING;
      } else if (var2.swinging || var2.isUsingItem()) {
         var3 = ClawdPetController.AnimationState.USING_TOOL;
      } else if (this.Гъ > 0.16F) {
         var3 = ClawdPetController.AnimationState.RUN;
      } else if (this.Гъ > 0.025F) {
         var3 = ClawdPetController.AnimationState.WALK;
      } else if (this.Го > 0) {
         var3 = ClawdPetController.AnimationState.DANCE;
      } else if (this.х(var2) != null) {
         var3 = ClawdPetController.AnimationState.THINKING;
      } else {
         var3 = ClawdPetController.AnimationState.IDLE;
      }

      if (var3 != this.field_417__C_2VavEValpzMAVUor_XTxcc4DKyABS9c3s_jvj3jv) {
         this.field_417__C_2VavEValpzMAVUor_XTxcc4DKyABS9c3s_jvj3jv = var3;
         this.ГЧ = 0;
      } else {
         this.ГЧ++;
      }
   }

   ClawdPetController() {
   }

   public void у3() {
      if (this.ш1()) {
         this.Гщ = 100;
         this.Г7 = 0;
         this.Гl = 0;
      }
   }

   private static boolean не(ItemStack var0) {
      return var0 != null && !var0.isEmpty() ? var0.get(DataComponents.FOOD) != null || var0.getItem() instanceof PotionItem : false;
   }

   private void уК() {
      this.фж = false;
      this.Гя = 0;
      this.Гl = 30;
      this.field_417__C_2VavEValpzMAVUor_XTxcc4DKyABS9c3s_jvj3jv = ClawdPetController.AnimationState.GREETING;
      this.ГЧ = 0;
   }

   private void л(Level var1, Player var2) {
      double var3 = Math.toRadians((double)var2.getYRot());
      double var5 = -Math.sin(var3);
      double var7 = Math.cos(var3);
      double var9 = var2.getX() - var5 * 1.2;
      double var11 = var2.getZ() - var7 * 1.2;
      this.сЪ = var9;
      this.сЯ = var11;
      this.сй = this.х(var1, var9, var2.getY() + 1.5, var11);
      this.сЦ = this.сЪ;
      this.с4 = this.сй;
      this.ся = this.сЯ;
      this.с5 = 0.0;
      this.сэ = 0.0;
      this.с2 = 0.0;
      this.фЧ = false;
      this.Гв = 0;
      this.фж = false;
      this.Гя = 0;
      this.ГЙ = var2.getYRot();
      this.ГФ = this.ГЙ;
   }

   private void 衣(Level var1, Player var2) {
      this.фТ = true;
      this.Щ = var1;
      this.Ж = var2;
      this.ГЮ = 0.0F;
      this.Гж = 0;
      this.Гщ = 0;
      this.Г7 = 0;
      this.Го = 0;
      this.Гй = var2.hurtTime;
      this.л(var1, var2);
      this.Гl = 50;
      this.field_417__C_2VavEValpzMAVUor_XTxcc4DKyABS9c3s_jvj3jv = ClawdPetController.AnimationState.GREETING;
      this.ГЧ = 0;
   }

   private void х(Level var1, Player var2, double var3, double var5) {
      double var7 = this.фЧ ? 0.3 : 0.1;
      this.с5 = this.с5 + (var3 - this.с5) * var7;
      this.с2 = this.с2 + (var5 - this.с2) * var7;
      if (!this.фЧ) {
         this.с5 *= 0.99;
         this.с2 *= 0.99;
      }

      boolean var9 = !var1.getFluidState(BlockPos.containing(this.сЪ, this.сй + 0.15, this.сЯ)).isEmpty();
      if (var9) {
         this.сэ = Math.min(0.14, this.сэ + 0.055);
         this.с5 *= 0.92;
         this.с2 *= 0.92;
      } else {
         this.сэ = Math.max(-1.2, (this.сэ - 0.08) * 0.98);
      }

      Vec3 var10 = new Vec3(this.с5, this.сэ, this.с2);
      ArrayList var11 = new ArrayList();
      Vec3 var12 = Entity.collideBoundingBox(var2, var10, this.method_445__AABB_1tphc4s(), var1, var11);
      boolean var13 = Math.abs(var12.x - this.с5) > 1.0E-5;
      boolean var14 = Math.abs(var12.z - this.с2) > 1.0E-5;
      boolean var15 = Math.abs(var12.y - this.сэ) > 1.0E-5;
      this.сЪ = this.сЪ + var12.x;
      this.сй = this.сй + var12.y;
      this.сЯ = this.сЯ + var12.z;
      if (var15) {
         if (this.сэ < 0.0) {
            this.фЧ = true;
         }

         this.сэ = 0.0;
      } else if (this.сэ < 0.0) {
         this.фЧ = false;
      }

      if (!this.фЧ && this.сэ <= 0.0) {
         this.фЧ = this.method_445__boolean(var1, var2);
      }

      if ((var13 || var14) && this.фЧ && this.Гв == 0 && (var3 != 0.0 || var5 != 0.0)) {
         this.Ю(this.method_445__double(var1, var3, var5));
      }

      if (this.Гв > 0) {
         this.Гв--;
      }
   }

   private void method_445__void(Level var1, Player var2) {
      double var3 = var2.getX() - this.сЪ;
      double var5 = var2.getZ() - this.сЯ;
      double var7 = Math.hypot(var3, var5);
      Vec3 var9 = var2.getDeltaMovement();
      double var10 = Math.hypot(var9.x, var9.z);
      double var12 = 0.0;
      double var14 = 0.0;
      if (!this.фв && var7 > 1.6) {
         this.фв = true;
      } else if (this.фв && var7 < 1.2000000000000002) {
         this.фв = false;
      }

      if (this.фв && var7 > 0.4) {
         double var16 = var7 > 6.0 ? 0.42 : (var7 > 3.0 ? 0.34 : 0.26);
         var16 = Math.max(var16, Math.min(0.45, var10 * 1.15 + 0.05));
         double var18 = Math.min(var16, Math.max(0.0, var7 - 1.35) * 0.55);
         var12 = var3 / var7 * var18;
         var14 = var5 / var7 * var18;
      }

      if (this.шТ()) {
         var12 = 0.0;
         var14 = 0.0;
      }

      if (this.фЧ
         && (var12 != 0.0 || var14 != 0.0)
         && var2.getY() > this.сй - 1.2
         && !this.method_445__boolean(var1, this.сЪ + var12 * 1.4, this.сЯ + var14 * 1.4)) {
         var12 = 0.0;
         var14 = 0.0;
      }

      if (var2.getY() - this.сй > 6.0) {
         var12 = 0.0;
         var14 = 0.0;
      }

      if (!(var7 > 28.0) && !(this.сй < var2.getY() - 14.0) && !(this.сй < (double)var1.getMinY() + 1.0)) {
         this.х(var1, var2, var12, var14);
         double var22 = this.сЪ - this.сЦ;
         double var23 = this.сЯ - this.ся;
         float var20 = (float)Math.hypot(var22, var23);
         this.Гъ = this.Гъ + (var20 - this.Гъ) * 0.35F;
         this.ГO = this.фЧ ? Math.min(var20 * 10.0F, 2.0F) : 0.0F;
         this.ГЛ = this.ГЛ + this.ГO;
         this.Й(var2);
      } else {
         this.л(var1, var2);
      }
   }

   public void мн() {
      this.фТ = false;
      this.Щ = null;
      this.Ж = null;
      this.field_417__C_2VavEValpzMAVUor_XTxcc4DKyABS9c3s_jvj3jv = ClawdPetController.AnimationState.IDLE;
      this.ГЧ = 0;
      this.Гl = 0;
      this.Гщ = 0;
      this.Г7 = 0;
      this.Го = 0;
      this.Н = null;
      this.ГЯ = 0;
      this.ГЦ = 0;
      this.Г4 = 0;
      this.Гя = 0;
      this.фж = false;
      this.Гж = 0;
      this.ГЮ = 0.0F;
      this.Гъ = 0.0F;
      this.ГЛ = 0.0F;
      this.ГO = 0.0F;
      this.с5 = 0.0;
      this.сэ = 0.0;
      this.с2 = 0.0;
      this.фЧ = false;
      this.Гв = 0;
      this.Гй = 0;
      this.фщ = false;
      this.ГЪ = 0;
      this.фв = false;
   }

   private void Ч(Player var1) {
      if (this.Гщ > 0) {
         this.Гщ--;
      }

      if (this.Г7 > 0) {
         this.Г7--;
      }

      if (this.Гl > 0) {
         this.Гl--;
      }

      if (this.Го > 0) {
         this.Го--;
      }

      if (this.ГЪ > 0) {
         this.ГЪ--;
      }

      if (this.ГЯ > 0) {
         this.ГЯ--;
      }

      if (this.ГЦ > 0) {
         this.ГЦ--;
      }

      if (this.Г4 > 0) {
         this.Г4--;
      }

      if (var1.hurtTime > this.Гй) {
         this.Г7 = Math.max(this.Г7, 30);
      }

      this.Гй = var1.hurtTime;
      boolean var2 = var1.isUsingItem();
      if (var2 && !this.фщ && не(var1.getUseItem())) {
         this.х(ClawdPetController.AnimationState.COFFEE, 90);
      }

      this.фщ = var2;
      boolean var3 = this.фЧ && Math.hypot(this.с5, this.с2) < 0.025 && !var1.swinging && !var1.isUsingItem();
      this.Гж = var3 ? this.Гж + 1 : 0;
      if (this.Гж > 300 && this.ГЪ == 0 && Math.random() < 0.003) {
         this.Го = 90;
         this.ГЪ = 700;
      }
   }

   private LivingEntity х(Player var1) {
      if (var1 != Minecraft.getInstance().player) {
         return null;
      } else {
         AttackAuraModule var2 = DimasikClient.getInstance().getManagers().getModules().getAttackAura();
         LivingEntity var3 = var2.isEnabled() ? var2.method_420__LivingEntity_2zo57r() : null;
         return var3 != null && var3.isAlive() && var3.distanceToSqr(var1) < 256.0 ? var3 : null;
      }
   }

   public void уГ() {
      if (this.фТ && this.ш1() && !this.фж && this.фЧ) {
         this.сэ = 0.56;
         this.фЧ = false;
         this.Гв = 4;
      }
   }

   private double method_445__double(Level var1, double var2, double var4) {
      double var6 = Math.hypot(var2, var4);
      if (var6 < 1.0E-5) {
         return 1.0;
      } else {
         double var8 = this.сЪ + var2 / var6 * 0.6;
         double var10 = this.сЯ + var4 / var6 * 0.6;
         MutableBlockPos var12 = new MutableBlockPos();

         for (int var13 = 0; var13 <= 3; var13++) {
            var12.set(Mth.floor(var8), Mth.floor(this.сй + (double)var13), Mth.floor(var10));
            VoxelShape var14 = var1.getBlockState(var12).getCollisionShape(var1, var12);
            if (!var14.isEmpty()) {
               double var15 = (double)var12.getY() + var14.bounds().maxY;
               if (var15 > this.сй + 0.05) {
                  return var15 - this.сй;
               }
            }
         }

         return 1.0;
      }
   }

   public void ш(Player var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var1 != null && var2.level != null && !var1.isSpectator() && !var1.isRemoved()) {
         if (var2.level != this.Щ || var1 != this.Ж) {
            this.Щ = var2.level;
            this.Ж = var1;
            this.фТ = false;
         }

         if (!this.фТ) {
            this.衣(var2.level, var1);
         }

         this.сЦ = this.сЪ;
         this.с4 = this.сй;
         this.ся = this.сЯ;
         this.ГФ = this.ГЙ;
         this.ГЮ++;
         this.Ч(var1);
         this.method_445__void(var2.level, var1);
         this.е(var1);
         this.х(var2, var1);
      } else {
         this.мн();
      }
   }

   private int х(ClawdPetController.AnimationState var1) {
      short var2 = switch (var1) {
         case GREETING, ERROR -> 55;
         case THINKING, USING_TOOL, WAITING, TYPING, COFFEE, ROBOT -> 90;
         case DONE -> 70;
         case ASLEEP -> 160;
         case DANCE -> 110;
         default -> 70;
      };
      return var2 + this.т.nextInt(25) - 12;
   }

   private void уБ() {
      this.фж = false;
      this.Гя = 0;
      ClawdPetController.AnimationState var1 = field_417__C_2VavEValpzMAVUor_XTxcc4DKyABS9c3s_jvj3jvArray1[this.т
         .nextInt(field_417__C_2VavEValpzMAVUor_XTxcc4DKyABS9c3s_jvj3jvArray1.length)];
      if (var1 == this.Н && this.т.nextFloat() < 0.7F) {
         var1 = field_417__C_2VavEValpzMAVUor_XTxcc4DKyABS9c3s_jvj3jvArray1[this.т.nextInt(field_417__C_2VavEValpzMAVUor_XTxcc4DKyABS9c3s_jvj3jvArray1.length)];
      }

      this.Н = var1;
      this.ГЯ = this.х(var1);
      this.ГЦ = 6;
      this.field_417__C_2VavEValpzMAVUor_XTxcc4DKyABS9c3s_jvj3jv = var1;
      this.ГЧ = 0;
      this.Гl = 0;
      this.Гщ = 0;
      this.Г7 = 0;
   }

   private void Й(Player var1) {
      double var2 = var1.getX() - this.сЪ;
      double var4 = var1.getZ() - this.сЯ;
      if (!(Math.hypot(var2, var4) < 0.25)) {
         float var6 = (float)Math.toDegrees(Math.atan2(-var2, var4));
         float var7 = Mth.wrapDegrees(var6 - this.ГЙ);
         if (Math.abs(var7) > 90.0F) {
            this.ГЙ = var6;
         } else {
            this.ГЙ = this.ГЙ + Mth.clamp(var7 * 0.45F, -14.0F, 14.0F);
         }
      }
   }

   public static enum AnimationState {
      IDLE,
      WALK,
      RUN,
      JUMP,
      FALL,
      GREETING,
      THINKING,
      USING_TOOL,
      DONE,
      ASLEEP,
      ERROR,
      WAITING,
      TYPING,
      DANCE,
      COFFEE,
      ROBOT;
   }
}

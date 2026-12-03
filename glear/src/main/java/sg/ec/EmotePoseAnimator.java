package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class EmotePoseAnimator {
   private static final String сУO = new String("head");
   private static final String сУТ = new String("torso");
   private static final String сУЧ = new String("right_arm");
   private static EmotePoseAnimator.EmotePlayback З;
   private static final float сУЮ = 1.0E-4F;
   private static final float сУъ = 1.0E9F;
   private static final long сУЛ = 180L;
   private static final String сУж = new String("left_arm");
   private static final String сУ7 = new String("right_leg");
   private static final String сУй = new String("left_leg");
   private static final float сУв = -5.0F;
   private static final String сУя = new String("body");
   private static final float сУщ = 5.0F;
   private static final String сУю = new String("left_arm");
   private static final float сУl = -1.9F;
   private static final float сУо = 12.0F;
   private static final float сУЪ = 0.1F;
   private static final String сУм = new String("right_arm");
   private static final float сУЯ = 1.9F;
   private static final float сУЦ = 12.0F;
   private static final float сУ4 = 0.1F;
   private static final String сУМ = new String("left_leg");
   private static final float сУ5 = 16.0F;
   private static final float сУэ = 16.0F;
   private static final float сУ2 = 16.0F;
   private static final float сУ6 = 0.7F;
   private static final float сУ8 = -0.7F;
   private static final String сУч = new String("right_leg");
   private static final String сУЫ = new String("body");
   private static final float сУь = 1.0E-4F;
   private static final float сУи = 0.25F;
   private static final float сУе = -0.25F;
   private static final String сУ诶 = new String("torso");
   private static final String сУ弟 = new String("body");
   private static final float сУп = 0.375F;
   private static final String сУО = new String("torso");
   private static final String сУВ = new String("right_arm");
   private static final float сУБ = 0.375F;
   private static final float сУ西 = 1.0E-4F;
   private static final float сУК = (float) (Math.PI / 180.0);
   private static final String сУЬ = new String("left_arm");
   private static final String сУУ = new String("right_leg");
   private static final String сУб = new String("left_leg");
   private static final Map<AvatarRenderState, UUID> Р = new WeakHashMap<>();
   private static final Map<String, Integer> з = new HashMap<>();
   private static final Map<UUID, EmotePoseAnimator.EmotePlayback> р = new HashMap<>();

   static void Еэ() {
      З = null;
      р.clear();
      Р.clear();
   }

   static void Э(UUID var0, EmoteSyncMessage var1, EmoteDefinition var2, long var3, long var5) {
      if (var1.state() != EmoteSyncMessage.State.CLEAR && (var1.state() != EmoteSyncMessage.State.STOP || var1.stopAgeMillis() + var5 < 180L)) {
         long var7 = var1.elapsedMillis() + var5;
         EmotePoseAnimator.EmotePlayback sx = р.get(var0);
         if (sx == null || !sx.П.equals(var1.id()) || sx.emoteDefinition != var2 || !sx.аО.equals(var1.variant())) {
            sx = new EmotePoseAnimator.EmotePlayback(var1.id(), var2, var1.variant(), var3, var7);
            р.put(var0, sx);
         }

         sx.emoteTimeline.synchronize(var3, var7, var1.state() == EmoteSyncMessage.State.STOP, var1.stopAgeMillis() + var5);
         sx.Р(var3);
      } else {
         р.remove(var0);
      }
   }

   private static void Э(HumanoidModel<?> var0) {
      ModelBendingRenderer.clearCubeBends(var0.body);
      ModelBendingRenderer.clearCubeBends(var0.rightArm);
      ModelBendingRenderer.clearCubeBends(var0.leftArm);
      ModelBendingRenderer.clearCubeBends(var0.rightLeg);
      ModelBendingRenderer.clearCubeBends(var0.leftLeg);
      ModelBendingRenderer.clearPartBend(var0.head);
      ModelBendingRenderer.clearPartBend(var0.rightArm);
      ModelBendingRenderer.clearPartBend(var0.leftArm);
      if (var0 instanceof PlayerModel var1) {
         ModelBendingRenderer.clearCubeBends(var1.jacket);
         ModelBendingRenderer.clearCubeBends(var1.rightSleeve);
         ModelBendingRenderer.clearCubeBends(var1.leftSleeve);
         ModelBendingRenderer.clearCubeBends(var1.rightPants);
         ModelBendingRenderer.clearCubeBends(var1.leftPants);
      }
   }

   private static void Э(AvatarRenderState var0, String var1, float var2, PoseStack var3) {
      long var4 = System.nanoTime();
      EmotePoseAnimator.EmotePlayback var6 = Э(var0, var4);
      if (var6 != null) {
         EmoteAnimationClip.BonePose var7 = var6.emoteAnimationClip.sampleBone(var1, var6.Ю(var4));
         Э(var7.bendDirection(), var7.bend() * var6.Ш(var4), var2, var3);
      }
   }

   public static void 弟(boolean var0) {
      long var1 = System.nanoTime();
      р.entrySet()
         .removeIf(var2 -> !EmotePartySync.method_418__C_781G7imWXPfUQrzq_13ehp0o().И(var2.getKey(), var1) || var2.getValue().emoteTimeline.hasFinished(var1));
      if (З != null) {
         Minecraft var3 = Minecraft.getInstance();
         if (var3.player != null && var3.level != null) {
            if (!var0
               && (
                  var3.player.input.getMoveVector().lengthSquared() > 1.0E-4F
                     || var3.player.input.keyPresses.jump()
                     || var3.player.input.keyPresses.shift()
                     || var3.player.isFallFlying()
                     || var3.player.isSwimming()
               )) {
               Ев();
            }

            if (З != null) {
               float var4 = (float)(var1 - З.emoteTimeline.startedAtNanos) / 1.0E9F;
               if (!З.emoteDefinition.loop() && var4 >= З.emoteAnimationClip.getLength()) {
                  Ев();
               }

               if (З != null && З.emoteTimeline.hasFinished(var1)) {
                  Еп();
               }
            }
         } else {
            Еп();
         }
      }
   }

   public static void Э(HumanoidModel<?> var0, AvatarRenderState var1) {
      Э(var0);
      long var2 = System.nanoTime();
      EmotePoseAnimator.EmotePlayback var4 = Э(var1, var2);
      if (var4 != null) {
         EmoteAnimationClip var5 = var4.emoteAnimationClip;
         float var6 = var4.Ю(var2);
         float var7 = var4.Ш(var2);
         Э(var0.head, var5.sampleBone(сУO, var6), var7, 0.0F, 0.0F, 0.0F);
         Э(var0.body, var5.sampleBone(сУТ, var6), var7, 0.0F, 0.0F, 0.0F);
         Э(var0.rightArm, var5.sampleBone(сУЧ, var6), var7, -5.0F, 2.0F, 0.0F);
         Э(var0.leftArm, var5.sampleBone(сУж, var6), var7, 5.0F, 2.0F, 0.0F);
         Э(var0.rightLeg, var5.sampleBone(сУ7, var6), var7, -1.9F, 12.0F, 0.1F);
         Э(var0.leftLeg, var5.sampleBone(сУй, var6), var7, 1.9F, 12.0F, 0.1F);
         Э(var0, var5, var6, var7);
      }
   }

   public static void Э(AvatarRenderState var0, boolean var1, PoseStack var2) {
      Э(var0, var1 ? сУМ : сУч, 0.375F, var2);
   }

   public static void Э(AvatarRenderState var0, UUID var1) {
      Р.put(var0, var1);
   }

   public static boolean method_42e__boolean() {
      return З != null;
   }

   public static void Ев() {
      if (З != null && З.emoteTimeline.stoppedAtNanos == 0L) {
         З.emoteTimeline.stop(System.nanoTime());
         EmotePartySync.method_418__C_781G7imWXPfUQrzq_13ehp0o().кЗ();
      }
   }

   private static void Э(ModelPart var0, EmoteAnimationClip.BonePose var1, float var2, float var3, float var4, float var5) {
      Vector3f var6 = var1.rotation();
      Vector3f var7 = var1.position();
      float var8 = (float) (Math.PI / 180.0);
      if (var1.hasRotation()) {
         var0.xRot = Mth.lerp(var2, var0.xRot, var6.x * var8);
         var0.yRot = Mth.lerp(var2, var0.yRot, var6.y * var8);
         var0.zRot = Mth.lerp(var2, var0.zRot, var6.z * var8);
      }

      if (var1.hasPosition()) {
         var0.x = Mth.lerp(var2, var0.x, var3 + var7.x);
         var0.y = Mth.lerp(var2, var0.y, var4 - var7.y);
         var0.z = Mth.lerp(var2, var0.z, var5 + var7.z);
      }
   }

   private static EmotePoseAnimator.EmotePlayback Э(AvatarRenderState var0, long var1) {
      UUID var3 = Р.get(var0);
      Minecraft var4 = Minecraft.getInstance();
      if (var3 != null && var4.player != null && EmotePartySync.method_418__C_781G7imWXPfUQrzq_13ehp0o().Вд()) {
         EmotePoseAnimator.EmotePlayback var5 = var3.equals(var4.player.getUUID())
            ? З
            : (EmotePartySync.method_418__C_781G7imWXPfUQrzq_13ehp0o().И(var3, var1) ? р.get(var3) : null);
         if (var5 == null) {
            return null;
         } else {
            var5.Р(var1);
            return var5.emoteTimeline.hasFinished(var1) ? null : var5;
         }
      } else {
         return null;
      }
   }

   public static void Э(EmoteDefinition var0) {
      EmotePartySync.method_418__C_781G7imWXPfUQrzq_13ehp0o().ке();
      int var1 = з.getOrDefault(var0.id(), 0);
      String var2 = var0.animations().get(var1 % var0.animations().size());
      з.put(var0.id(), (var1 + 1) % var0.animations().size());
      З = new EmotePoseAnimator.EmotePlayback(UUID.randomUUID(), var0, var2, System.nanoTime(), 0L);
      З.emoteTimeline.startedAtNanos = System.nanoTime();
      EmotePartySync.method_418__C_781G7imWXPfUQrzq_13ehp0o().кЗ();
   }

   public static void Ш(AvatarRenderState var0, PoseStack var1) {
      long var2 = System.nanoTime();
      EmotePoseAnimator.EmotePlayback var4 = Э(var0, var2);
      if (var4 != null) {
         EmoteAnimationClip var5 = var4.emoteAnimationClip;
         float var6 = var4.Ю(var2);
         float var7 = var4.Ш(var2);
         EmoteAnimationClip.BonePose var8 = var5.sampleBone(сУЫ, var6);
         EmoteAnimationClip.BonePose var9 = var5.sampleBone(сУ诶, var6);
         Э(var8.bendDirection() + var9.bendDirection(), (var8.bend() + var9.bend()) * var7, 0.375F, var1);
      }
   }

   public static void Еп() {
      З = null;
      EmotePartySync.method_418__C_781G7imWXPfUQrzq_13ehp0o().к2();
   }

   private static void Э(HumanoidModel<?> var0, EmoteAnimationClip var1, float var2, float var3) {
      Object var4 = ModelBendingRenderer.getOrCreateOwner(var0.root());
      EmoteAnimationClip.BonePose var5 = var1.sampleBone(сУ弟, var2);
      EmoteAnimationClip.BonePose var6 = var1.sampleBone(сУО, var2);
      EmoteAnimationClip.BonePose var7 = var1.sampleBone(сУВ, var2);
      EmoteAnimationClip.BonePose var8 = var1.sampleBone(сУЬ, var2);
      EmoteAnimationClip.BonePose var9 = var1.sampleBone(сУУ, var2);
      EmoteAnimationClip.BonePose var10 = var1.sampleBone(сУб, var2);
      float var11 = var6.bendDirection() + var5.bendDirection();
      float var12 = (var6.bend() + var5.bend()) * var3;
      ModelBendingRenderer.setCubeBends(var0.body, var4, true, var11, var12);
      ModelBendingRenderer.setCubeBends(var0.rightArm, var4, false, var7.bendDirection(), var7.bend() * var3);
      ModelBendingRenderer.setCubeBends(var0.leftArm, var4, false, var8.bendDirection(), var8.bend() * var3);
      ModelBendingRenderer.setCubeBends(var0.rightLeg, var4, false, var9.bendDirection(), var9.bend() * var3);
      ModelBendingRenderer.setCubeBends(var0.leftLeg, var4, false, var10.bendDirection(), var10.bend() * var3);
      ModelBendingRenderer.setPartBend(var0.head, var4, var11, var12);
      ModelBendingRenderer.setPartBend(var0.rightArm, var4, var11, var12);
      ModelBendingRenderer.setPartBend(var0.leftArm, var4, var11, var12);
      if (var0 instanceof PlayerModel var13) {
         ModelBendingRenderer.setCubeBends(var13.jacket, var4, true, var11, var12);
         ModelBendingRenderer.setCubeBends(var13.rightSleeve, var4, false, var7.bendDirection(), var7.bend() * var3);
         ModelBendingRenderer.setCubeBends(var13.leftSleeve, var4, false, var8.bendDirection(), var8.bend() * var3);
         ModelBendingRenderer.setCubeBends(var13.rightPants, var4, false, var9.bendDirection(), var9.bend() * var3);
         ModelBendingRenderer.setCubeBends(var13.leftPants, var4, false, var10.bendDirection(), var10.bend() * var3);
      }
   }

   public static void Э(AvatarRenderState var0, PoseStack var1) {
      long var2 = System.nanoTime();
      EmotePoseAnimator.EmotePlayback var4 = Э(var0, var2);
      if (var4 != null) {
         EmoteAnimationClip var5 = var4.emoteAnimationClip;
         float var6 = var4.Ю(var2);
         float var7 = var4.Ш(var2);
         EmoteAnimationClip.BonePose var8 = var5.sampleBone(сУя, var6);
         Vector3f var9 = var8.position();
         Vector3f var10 = var8.rotation();
         float var11 = var8.hasPosition() ? -var9.x * var7 / 16.0F : 0.0F;
         float var12 = var8.hasPosition() ? var9.y * var7 / 16.0F : 0.0F;
         float var13 = var8.hasPosition() ? var9.z * var7 / 16.0F : 0.0F;
         float var14 = var8.hasRotation() ? -var10.x * var7 : 0.0F;
         float var15 = var8.hasRotation() ? -var10.y * var7 : 0.0F;
         float var16 = var8.hasRotation() ? var10.z * var7 : 0.0F;
         var1.translate(var11, var12 + 0.7F, var13);
         var1.mulPose(Axis.ZP.rotationDegrees(var16));
         var1.mulPose(Axis.YP.rotationDegrees(var15));
         var1.mulPose(Axis.XP.rotationDegrees(var14));
         var1.translate(0.0F, -0.7F, 0.0F);
      }
   }

   public static void Э(AvatarRenderState var0, HumanoidArm var1, PoseStack var2) {
      long var3 = System.nanoTime();
      EmotePoseAnimator.EmotePlayback var5 = Э(var0, var3);
      if (var5 != null) {
         EmoteAnimationClip var6 = var5.emoteAnimationClip;
         float var7 = var5.Ю(var3);
         float var8 = var5.Ш(var3);
         EmoteAnimationClip.BonePose var9 = var6.sampleBone(var1 == HumanoidArm.LEFT ? сУю : сУм, var7);
         float var10 = var9.bend() * var8;
         if (!(Math.abs(var10) < 1.0E-4F)) {
            float var11 = -var9.bendDirection();
            var2.translate(0.0F, 0.25F, 0.0F);
            var2.mulPose(new Quaternionf().rotateAxis(var10, (float)Math.cos((double)var11), 0.0F, (float)Math.sin((double)var11)));
            var2.translate(0.0F, -0.25F, 0.0F);
         }
      }
   }

   private static void Э(float var0, float var1, float var2, PoseStack var3) {
      if (!(Math.abs(var1) < 1.0E-4F)) {
         float var4 = -var0;
         var3.translate(0.0F, var2, 0.0F);
         var3.mulPose(new Quaternionf().rotateAxis(var1, (float)Math.cos((double)var4), 0.0F, (float)Math.sin((double)var4)));
         var3.translate(0.0F, -var2, 0.0F);
      }
   }

   private EmotePoseAnimator() {
   }

   static EmotePoseAnimator.EmotePlayback method_42d__C_92HteVpCfgjeBrdQ_IrothwLWHxKWOXii_1ghe3nd() {
      return З;
   }

   static final class EmotePlayback {
      final UUID П;
      final EmoteDefinition emoteDefinition;
      final String аО;
      final EmoteAnimationClip emoteAnimationClip;
      final EmoteTimeline emoteTimeline;
      private static final float ЩЩУ = 1.0E9F;
      private static final float ЩЩб = 1.0E9F;

      float Ш(long var1) {
         return this.emoteTimeline.getOpacity(var1);
      }

      void Р(long var1) {
         if (!this.emoteDefinition.loop() && this != EmotePoseAnimator.З) {
            long var3 = this.emoteTimeline.startedAtNanos + (long)(this.emoteAnimationClip.getLength() * 1.0E9F);
            if (var1 >= var3 && (this.emoteTimeline.stoppedAtNanos == 0L || this.emoteTimeline.stoppedAtNanos > var3)) {
               this.emoteTimeline.stoppedAtNanos = var3;
            }
         }
      }

      EmotePlayback(UUID var1, EmoteDefinition emoteDefinition, String var3, long var4, long var6) {
         this.П = var1;
         this.emoteDefinition = emoteDefinition;
         this.аО = var3;
         this.emoteAnimationClip = EmoteAnimationClip.load(emoteDefinition, var3);
         this.emoteTimeline = new EmoteTimeline(var4, var6);
      }

      float Ю(long var1) {
         return this.emoteAnimationClip.resolveTime((float)(var1 - this.emoteTimeline.startedAtNanos) / 1.0E9F, this.emoteDefinition.loop());
      }
   }
}

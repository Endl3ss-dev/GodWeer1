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
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public class KillSprayModule extends Module {
   private static final String MODULE_NAME = new String("KillSpray");
   private static final long НА = 2500L;
   private final BooleanSetting playersOnlySetting;
   private final SliderSetting sizeSetting;
   private final SliderSetting durationSetting;
   private final List<KillSprayModule.SprayParticle> Ег;
   private final List<KillSprayModule.PendingKill> ЕЖ;
   private final Map<Integer, Long> Ещ;
   private final RenderPipeline ЕЦ;
   private final EventListener<AttackEntityEvent> attackEntityEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private static final String MODULE_DESCRIPTION = new String("Спрей с логотипом Dimasik на месте килла");
   private static final String Е2а = new String("Только игроки");
   private static final String Е2с = new String("Размер");
   private static final String Е2л = new String("Длительность");
   private static final float Е2х = 1.2F;
   private static final float Е2必 = 0.5F;
   private static final float Е2П = 2.5F;
   private static final float Е2ф = 0.05F;
   private static final String Е2з = new String("dimasik/killspray");
   private static final float Е2Д = 5.0F;
   private static final float Е2Ш = 12.0F;
   private static final float Е2Р = 0.5F;
   private static final String Е2р = new String("dead_chams");
   private static final String Е2Г = new String("dead_chams");
   private static final String Е2т = new String("Sampler0");
   private static final String Е2l = new String("Sampler0");
   private static final float Е2А = 180.0F;
   private static final float Е2г = 3.0F;
   private static final float Е2Ж = 0.65F;
   private static final float Е2Э = 0.65F;
   private static final float Е2Й = 0.35F;
   private static final float Е2Ф = 0.01F;
   private static final float Е2Ю = 0.55F;
   private static final float Е2ъ = 0.45F;
   private static final float Е2Л = 0.15F;
   private static final long Е2O = 2500L;
   private static final long Е2Т = 2500L;
   private static final double Е2Ч = 0.55;
   private static final double Е2в = 0.9;
   private static final double Е2ж = 4.0;
   private static final float Е2щ = 1000.0F;
   private static final long Е27 = 750L;
   private static final String Е2о = new String("killspray");
   private static final String Е2Ъ = new String("killSprayVertices");
   private static final String Е2й = new String("killspray/logo");
   private static final Identifier field_35 = ResourceIdentifiers.image(Е2й);

   private boolean М(LivingEntity var1) {
      if (var1 != null && var1 != MC.player) {
         return this.playersOnlySetting.getValue() ? var1 instanceof Player : true;
      } else {
         return false;
      }
   }

   private void И(AttackEntityEvent var1) {
      if (var1.getStage() == AttackEntityEvent.Stage.POST && var1.getPlayer() == MC.player && var1.getTarget() instanceof LivingEntity var2 && var2.isAlive()) {
         this.弟(var2);
      }
   }

   private synchronized void т(LivingEntity var1) {
      if (this.М(var1)) {
         long var2 = System.currentTimeMillis();
         Long var4 = this.Ещ.get(var1.getId());
         if (var4 == null || var4 <= var2) {
            Vec3 var5 = var1.position().add(0.0, Math.max((double)var1.getBbHeight() * 0.55, 0.9), 0.0);

            for (KillSprayModule.SprayParticle var7 : this.Ег) {
               if (var7.и.distanceToSqr(var5) < 4.0) {
                  return;
               }
            }

            long var8 = (long)(this.durationSetting.getValue() * 1000.0F);
            this.Ещ.put(var1.getId(), var2 + var8 + 750L);
            this.Ег.clear();
            this.Ег.add(new KillSprayModule.SprayParticle(var5, this.sizeSetting.getValue(), var8));
         }
      }
   }

   private void ч(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      var1.addVertex(var2, var3, var4, var5).setUv(var6, var7).setColor(1.0F, 1.0F, 1.0F, var8);
   }

   private void А(BufferBuilder var1) {
      MeshData var2 = var1.build();
      if (var2 != null) {
         GpuBuffer var3 = null;

         try {
            DrawState var4 = var2.drawState();
            int var5 = var4.indexCount();
            AutoStorageIndexBuffer var6 = RenderSystem.getSequentialBuffer(var4.primitiveTopology());
            GpuBuffer var7 = var6.getBuffer(var5);
            IndexType var8 = var6.type();
            var3 = RenderSystem.getDevice().createBuffer(() -> Е2Ъ, 32, var2.vertexBuffer());
            RenderTarget var9 = MC.gameRenderer.mainRenderTarget();
            AbstractTexture var10 = MC.getTextureManager().getTexture(field_35);
            CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
            RenderPass var12 = var11.createRenderPass(
               () -> Е2о, var9.getColorTextureView(), Optional.empty(), var9.getDepthTextureView(), OptionalDouble.empty()
            );

            try {
               RenderSystem.bindDefaultUniforms(var12);
               var12.setPipeline(this.ЕЦ);
               var12.bindTexture(Е2l, var10.getTextureView(), var10.getSampler());
               var12.setVertexBuffer(0, var3.slice());
               var12.setIndexBuffer(var7, var8);
               var12.drawIndexed(var5, 1, 0, 0, 0);
            } catch (Throwable var20) {
               if (var12 != null) {
                  try {
                     var12.close();
                  } catch (Throwable var19) {
                     var20.addSuppressed(var19);
                  }
               }

               throw var20;
            }

            if (var12 != null) {
               var12.close();
            }
         } finally {
            if (var3 != null) {
               var3.close();
            }

            var2.close();
         }
      }
   }

   private void 弟(LivingEntity var1) {
      if (this.М(var1)) {
         long var2 = System.currentTimeMillis();

         for (KillSprayModule.PendingKill var5 : this.ЕЖ) {
            if (var5.Р.getId() == var1.getId()) {
               var5.НI = var2 + 2500L;
               return;
            }
         }

         this.ЕЖ.add(new KillSprayModule.PendingKill(var1, var2 + 2500L));
      }
   }

   private void к(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundEntityEventPacket var2
         && MC.level != null
         && var2.getEntity(MC.level) instanceof LivingEntity var4
         && this.М(var4)
         && var2.getEventId() == 3
         && this.ф(var4)) {
         MC.execute(() -> this.т(var4));
      }
   }

   private boolean ф(LivingEntity var1) {
      long var2 = System.currentTimeMillis();

      for (KillSprayModule.PendingKill var5 : this.ЕЖ) {
         if (var5.Р.getId() == var1.getId() && var5.э(var2)) {
            return true;
         }
      }

      return false;
   }

   private void 西А(PlayerTickEvent var1) {
      if (MC.level != null && MC.player != null) {
         try {
            AttackAuraModule var2 = DimasikClient.getInstance().getManagers().getModules().getAttackAura();
            if (var2 != null && var2.isEnabled() && var2.method_420__LivingEntity_2zo57r() != null && var2.method_420__LivingEntity_2zo57r().isAlive()) {
               this.弟(var2.method_420__LivingEntity_2zo57r());
            }
         } catch (Throwable var8) {
         }

         long var9 = System.currentTimeMillis();
         Iterator var4 = this.ЕЖ.iterator();

         while (var4.hasNext()) {
            KillSprayModule.PendingKill var5 = (KillSprayModule.PendingKill)var4.next();
            if (!var5.э(var9)) {
               var4.remove();
            } else {
               LivingEntity var6 = var5.Р;
               boolean var7 = MC.level.getEntity(var6.getId()) == null;
               if (var6.getHealth() <= 0.0F || !var6.isAlive() || var7) {
                  this.т(var6);
               }
            }
         }

         this.Ег.removeIf(var2x -> var9 - var2x.Н7 > var2x.Нщ);
         this.Ещ.entrySet().removeIf(var2x -> var2x.getValue() < var9);
      } else {
         this.Ег.clear();
         this.ЕЖ.clear();
         this.Ещ.clear();
      }
   }

   public KillSprayModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.playersOnlySetting = new BooleanSetting(Е2а, true);
      this.sizeSetting = new SliderSetting(Е2с, 1.2F, 0.5F, 2.5F).withStep(0.05F);
      this.durationSetting = new SliderSetting(Е2л, 5.0F, 1.0F, 12.0F).withStep(0.5F);
      this.Ег = new ArrayList<>();
      this.ЕЖ = new ArrayList<>();
      this.Ещ = new HashMap<>();
      this.ЕЦ = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(Е2з)
         .withVertexShader(ResourceIdentifiers.core(Е2р))
         .withFragmentShader(ResourceIdentifiers.core(Е2Г))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(Е2т)
         .build();
      this.attackEntityEventListener = this::И;
      this.packetReceiveEventListener = this::к;
      this.playerTickEventListener = this::西А;
      this.worldRenderEventListener = this::method_5f;
      this.addSettings(new Setting[]{this.playersOnlySetting, this.sizeSetting, this.durationSetting});
   }

   private void method_5f(WorldRenderEvent var1) {
      if (!this.Ег.isEmpty() && MC.gameRenderer != null) {
         Camera var2 = MC.gameRenderer.mainCamera();
         long var3 = System.currentTimeMillis();

         for (KillSprayModule.SprayParticle var6 : this.Ег) {
            float var7 = (float)(var3 - var6.Н7);
            if (!(var7 < 0.0F) && !(var7 > (float)var6.Нщ)) {
               float var8 = var7 / (float)var6.Нщ;
               float var9 = Mth.clamp(var7 / 180.0F, 0.0F, 1.0F);
               var9 = var9 * var9 * (3.0F - 2.0F * var9);
               float var10 = var8 > 0.65F ? 1.0F - (var8 - 0.65F) / 0.35F : 1.0F;
               float var11 = Mth.clamp(var9 * var10, 0.0F, 1.0F);
               if (!(var11 <= 0.01F)) {
                  float var12 = var6.必Н * (0.55F + 0.45F * var9);
                  Vec3 var13 = var6.и;
                  PoseStack var14 = var1.getPoseStack();
                  var14.pushPose();
                  var14.translate(var13.x - var1.getCameraPosition().x, var13.y - var1.getCameraPosition().y, var13.z - var1.getCameraPosition().z);
                  var14.mulPose(Axis.YP.rotationDegrees(-var2.yRot()));
                  var14.translate(0.0F, 0.15F, 0.0F);
                  Matrix4f var15 = var14.last().pose();
                  BufferBuilder var16 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
                  float var17 = var12 / 2.0F;
                  this.ч(var16, var15, -var17, -var17, 0.0F, 0.0F, 1.0F, var11);
                  this.ч(var16, var15, -var17, var17, 0.0F, 0.0F, 0.0F, var11);
                  this.ч(var16, var15, var17, var17, 0.0F, 1.0F, 0.0F, var11);
                  this.ч(var16, var15, var17, -var17, 0.0F, 1.0F, 1.0F, var11);
                  var14.popPose();
                  this.А(var16);
               }
            }
         }
      }
   }

   @Override
   public void onDisable() {
      this.Ег.clear();
      this.ЕЖ.clear();
      this.Ещ.clear();
   }

   private static final class PendingKill {
      private final LivingEntity Р;
      private long НI;

      private PendingKill(LivingEntity var1, long var2) {
         this.Р = var1;
         this.НI = var2;
      }

      private boolean э(long var1) {
         return var1 <= this.НI && this.Р != null;
      }
   }

   private static final class SprayParticle {
      private final Vec3 и;
      private final float 必Н;
      private final long Нщ;
      private final long Н7 = System.currentTimeMillis();

      private SprayParticle(Vec3 var1, float var2, long var3) {
         this.и = var1;
         this.必Н = var2;
         this.Нщ = var3;
      }
   }
}

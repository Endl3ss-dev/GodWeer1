package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Map.Entry;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class TNTEffectModule extends Module {
   private static final int 必Я = 8;
   private static final int 必Ц = 0;
   private static final int 必4 = 0;
   private static final int 必я = 0;
   private final SliderSetting strengthSetting;
   private final SliderSetting radiusSetting;
   private final SliderSetting durationSetting;
   private final List<TNTEffectModule.Explosion> Еэ;
   private final Map<Integer, TNTEffectModule.TrackedTnt> Е西;
   private TextureTarget l;
   private final RenderPipeline Еь;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private static final String MODULE_NAME = new String("TNTEffect");
   private static final String MODULE_DESCRIPTION = new String("Ударная волна при взрыве TNT");
   private static final String сЬ2 = new String("Сила");
   private static final float сЬ6 = 1.35F;
   private static final float сЬ8 = 0.5F;
   private static final float сЬю = 2.5F;
   private static final float сЬм = 0.05F;
   private static final String сЬь = new String("Радиус");
   private static final float сЬи = 16.0F;
   private static final float сЬе = 8.0F;
   private static final float сЬМ = 28.0F;
   private static final float сЬч = 0.5F;
   private static final String сЬп = new String("Длительность");
   private static final float сЬЫ = 0.9F;
   private static final float сЬ诶 = 0.5F;
   private static final float сЬБ = 1.6F;
   private static final float сЬ西 = 0.05F;
   private static final String сЬК = new String("dimasik/tnt_effect");
   private static final String сЬ弟 = new String("tnt_effect");
   private static final String сЬО = new String("tnt_effect");
   private static final String сЬВ = new String("TNTSphere");
   private static final String сЬЬ = new String("SceneSampler");
   private static final double сЬУ = 128.0;
   private static final double сЬб = 16.0;
   private static final long сЬС = 1000L;
   private static final double сЬд = 0.25;
   private static final long сЬИ = 150000000L;
   private static final float сЬ9 = 4.0F;
   private static final float сЬк = 0.75F;
   private static final float сЬ3 = 0.1F;
   private static final float сЬ衣 = 1.0E9F;
   private static final double сЬХ = 3.4;
   private static final float сЬ1 = 0.35F;
   private static final float сЬн = 0.045F;
   private static final float сЬ_ = 0.52F;
   private static final float сЬ0 = 0.18F;
   private static final float сЬу = 0.022F;
   private static final float сЬI = 0.038F;
   private static final int сЬы = -16777216;
   private static final float сЬш = 1.15F;
   private static final float сЬц = 0.58F;
   private static final float сУЕ = 0.05F;
   private static final float сУЗ = 1.05F;
   private static final float сУН = 0.52F;
   private static final String сУЩ = new String("SceneSampler");
   private static final String сУа = new String("TNTSphere");
   private static final float сУс = 24.0F;
   private static final float сУх = 24.0F;
   private static final float сУ必 = 0.5F;
   private static final float сУП = (float) Math.PI;
   private static final float сУф = 0.5F;
   private static final float сУл = (float) Math.PI;
   private static final float сУД = 36.0F;
   private static final float сУШ = 36.0F;
   private static final float сУР = (float) (Math.PI * 2);
   private static final float сУз = (float) (Math.PI * 2);
   private static final String сУр = new String("tnt-effect-scene");
   private static final float сУГ = 3.0F;
   private static final String сУт = new String("TNT shockwave spheres");
   private static final String сУА = new String("TNT shockwave sphere uniforms");
   private static final String сУг = new String("TNT shockwave sphere vertices");
   private static final float сУЖ = 1.0E9F;
   private static final long сУЭ = 1000L;

   private void а(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundExplodePacket var2) {
         Vec3 var5 = var2.center();
         float var4 = var2.radius();
         MC.execute(() -> this.method_31(var5, var4));
      }
   }

   public TNTEffectModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.strengthSetting = new SliderSetting(сЬ2, 1.35F, 0.5F, 2.5F).withStep(0.05F);
      this.radiusSetting = new SliderSetting(сЬь, 16.0F, 8.0F, 28.0F).withStep(0.5F);
      this.durationSetting = new SliderSetting(сЬп, 0.9F, 0.5F, 1.6F).withStep(0.05F);
      this.Еэ = new ArrayList<>();
      this.Е西 = new HashMap<>();
      this.Еь = RenderPipelineBuilder.create()
         .withLocation(сЬК)
         .withVertexShader(ResourceIdentifiers.core(сЬ弟))
         .withFragmentShader(ResourceIdentifiers.core(сЬО))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR_NORMAL, PrimitiveTopology.TRIANGLES)
         .withUniform(сЬВ, UniformType.UNIFORM_BUFFER)
         .withSampler(сЬЬ)
         .build();
      this.playerTickEventListener = this::эЛ;
      this.packetReceiveEventListener = this::а;
      this.worldRenderEventListener = this::у;
      this.addSettings(new Setting[]{this.strengthSetting, this.radiusSetting, this.durationSetting});
   }

   private void эЛ(PlayerTickEvent var1) {
      if (MC.level != null && MC.player != null) {
         long var2 = System.currentTimeMillis();

         for (PrimedTnt var5 : MC.level.getEntitiesOfClass(PrimedTnt.class, MC.player.getBoundingBox().inflate(128.0), var0 -> true)) {
            this.Е西.put(var5.getId(), new TNTEffectModule.TrackedTnt(var5.position(), var2));
         }

         this.Е西.values().removeIf(var2xx -> var2 - var2xx.lastSeen > 1000L);
      } else {
         this.Еэ.clear();
         this.Е西.clear();
      }
   }

   private void method_31(RenderTarget var1, List<TNTEffectModule.RingUniforms> var2, Matrix4f var3, Matrix4f var4) {
      TextureTarget var5 = this.method_31(var1);
      CommandEncoder var6 = RenderSystem.getDevice().createCommandEncoder();
      var6.copyTextureToTexture(var1.getColorTexture(), var5.getColorTexture(), 0, 0, 0, 0, 0, var1.width, var1.height);
      Vector4f var7 = ColorUtils.normalizedArgb(ThemeEditor.Я(ThemeColorRole.MAIN) | 0xFF000000);
      BufferBuilder var8 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.TRIANGLES, DefaultVertexFormat.POSITION_TEX_COLOR_NORMAL);
      Matrix4f var9 = new Matrix4f();
      int var10 = 0;

      for (TNTEffectModule.RingUniforms var12 : var2) {
         float var13 = var12.centerX * var12.centerX + var12.centerY * var12.centerY + var12.centerZ * var12.centerZ;
         boolean var14 = var13 < (var12.radius + var12.thickness) * (var12.radius + var12.thickness);
         var10 += this.method_31(var8, var9, var12, var12.radius + var12.thickness * 1.15F, var12.strength * 0.58F, var14, var7);
         var10 += this.method_31(var8, var9, var12, Math.max(0.05F, var12.radius - var12.thickness * 1.05F), -var12.strength * 0.52F, var14, var7);
         var10 += this.method_31(var8, var9, var12, var12.radius, var12.strength, var14, var7);
      }

      MeshData var35 = var8.build();
      if (var35 != null && var10 != 0) {
         MeshData var36 = var35;

         try {
            MemoryStack var37 = MemoryStack.stackPush();

            try {
               DrawState var38 = var35.drawState();
               AutoStorageIndexBuffer var15 = RenderSystem.getSequentialBuffer(var38.primitiveTopology());
               GpuBuffer var16 = var15.getBuffer(var38.indexCount());
               ByteBuffer var17 = Std140Builder.onStack(var37, 144)
                  .putMat4f(var3)
                  .putMat4f(var4)
                  .putVec4((float)var1.width, (float)var1.height, var3.m00(), var3.m11())
                  .get();
               GpuBuffer var18 = RenderSystem.getDevice().createBuffer(() -> сУг, 32, var35.vertexBuffer());

               try {
                  GpuBuffer var19 = RenderSystem.getDevice().createBuffer(() -> сУА, 128, var17);

                  try {
                     RenderPass var20 = var6.createRenderPass(
                        () -> сУт, var1.getColorTextureView(), Optional.empty(), var1.getDepthTextureView(), OptionalDouble.empty()
                     );

                     try {
                        var20.setPipeline(this.Еь);
                        var20.bindTexture(сУЩ, var5.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                        var20.setUniform(сУа, var19);
                        var20.setVertexBuffer(0, var18.slice());
                        var20.setIndexBuffer(var16, var15.type());
                        var20.drawIndexed(var38.indexCount(), 1, 0, 0, 0);
                     } catch (Throwable var28) {
                        if (var20 != null) {
                           try {
                              var20.close();
                           } catch (Throwable var27) {
                              var28.addSuppressed(var27);
                           }
                        }

                        throw var28;
                     }

                     if (var20 != null) {
                        var20.close();
                     }
                  } catch (Throwable var29) {
                     if (var19 != null) {
                        try {
                           var19.close();
                        } catch (Throwable var26) {
                           var29.addSuppressed(var26);
                        }
                     }

                     throw var29;
                  }

                  if (var19 != null) {
                     var19.close();
                  }
               } catch (Throwable var30) {
                  if (var18 != null) {
                     try {
                        var18.close();
                     } catch (Throwable var25) {
                        var30.addSuppressed(var25);
                     }
                  }

                  throw var30;
               }

               if (var18 != null) {
                  var18.close();
               }
            } catch (Throwable var31) {
               if (var37 != null) {
                  try {
                     var37.close();
                  } catch (Throwable var24) {
                     var31.addSuppressed(var24);
                  }
               }

               throw var31;
            }

            if (var37 != null) {
               var37.close();
            }
         } catch (Throwable var32) {
            if (var35 != null) {
               try {
                  var36.close();
               } catch (Throwable var23) {
                  var32.addSuppressed(var23);
               }
            }

            throw var32;
         }

         if (var35 != null) {
            var35.close();
         }
      } else if (var35 != null) {
         var35.close();
      }
   }

   @Override
   public void onEnable() {
      this.Еэ.clear();
      this.Е西.clear();
   }

   private TNTEffectModule.RingUniforms method_31(TNTEffectModule.Explosion var1, Vec3 var2, long var3, float var5) {
      float var6 = Mth.clamp((float)(var3 - var1.startedAt) / 1.0E9F / var5, 0.0F, 1.0F);
      float var7 = 1.0F - (float)Math.pow((double)(1.0F - var6), 3.4);
      float var8 = (0.35F + var7 * this.radiusSetting.getValue()) * var1.power;
      Vec3 var9 = var1.position.subtract(var2);
      float var10 = Э(0.0F, 0.045F, var6);
      float var11 = 1.0F - Э(0.52F, 1.0F, var6);
      float var12 = var10 * var11;
      float var13 = Math.max(0.18F, var8 * (0.022F + 0.038F * (1.0F - var6)));
      float var14 = this.strengthSetting.getValue() * var1.power * var12;
      return new TNTEffectModule.RingUniforms((float)var9.x, (float)var9.y, (float)var9.z, var8, var13, var14, var12, var6);
   }

   private TextureTarget method_31(RenderTarget var1) {
      if (this.l == null) {
         this.l = new TextureTarget(сУр, var1.width, var1.height, false, GpuFormat.RGBA8_UNORM);
      } else if (this.l.width != var1.width || this.l.height != var1.height) {
         this.l.resize(var1.width, var1.height);
      }

      return this.l;
   }

   @Override
   public void onDisable() {
      this.Еэ.clear();
      this.Е西.clear();
      if (this.l != null) {
         this.l.destroyBuffers();
         this.l = null;
      }
   }

   private void у(WorldRenderEvent var1) {
      if (MC.level != null && MC.player != null && !this.Еэ.isEmpty()) {
         long var2 = System.nanoTime();
         float var4 = Math.max(0.1F, this.durationSetting.getValue());
         this.Еэ.removeIf(var3 -> (float)(var2 - var3.startedAt) / 1.0E9F >= var4);
         if (!this.Еэ.isEmpty()) {
            RenderTarget var5 = MC.gameRenderer.mainRenderTarget();
            if (var5 != null && var5.getColorTexture() != null && var5.getDepthTexture() != null && !var5.getDepthTexture().isClosed()) {
               ArrayList var6 = new ArrayList(8);

               for (TNTEffectModule.Explosion var8 : this.Еэ) {
                  TNTEffectModule.RingUniforms var9 = this.method_31(var8, var1.getCameraPosition(), var2, var4);
                  if (var9 != null) {
                     var6.add(var9);
                  }
               }

               if (!var6.isEmpty()) {
                  this.method_31(var5, var6, var1.getProjectionMatrix(), var1.getViewRotationMatrix());
               }
            }
         }
      }
   }

   private void method_31(Vec3 var1, float var2) {
      if (this.isEnabled() && MC.level != null && MC.player != null) {
         long var3 = System.currentTimeMillis();
         Integer var5 = null;
         double var6 = 16.0;

         for (Entry var9 : this.Е西.entrySet()) {
            TNTEffectModule.TrackedTnt var10 = (TNTEffectModule.TrackedTnt)var9.getValue();
            if (var3 - var10.lastSeen <= 1000L) {
               double var11 = var10.position.distanceToSqr(var1);
               if (var11 < var6) {
                  var6 = var11;
                  var5 = (Integer)var9.getKey();
               }
            }
         }

         if (var5 != null) {
            this.Е西.remove(var5);
            long var13 = System.nanoTime();

            for (TNTEffectModule.Explosion var16 : this.Еэ) {
               if (var16.position.distanceToSqr(var1) < 0.25 && var13 - var16.startedAt < 150000000L) {
                  return;
               }
            }

            float var15 = Mth.clamp(var2 / 4.0F, 0.75F, 2.0F);
            this.Еэ.add(new TNTEffectModule.Explosion(var1, var13, var15));

            while (this.Еэ.size() > 8) {
               this.Еэ.removeFirst();
            }
         }
      }
   }

   private int method_31(
      BufferBuilder var1,
      Matrix4f var2,
      TNTEffectModule.RingUniforms var3,
      float var4,
      float var5,
      float var6,
      float var7,
      boolean var8,
      Vector4f var9,
      float var10,
      float var11
   ) {
      float var12 = Mth.cos((double)var6);
      float var13 = var12 * Mth.cos((double)var5);
      float var14 = Mth.sin((double)var6);
      float var15 = var12 * Mth.sin((double)var5);
      var1.addVertex(var2, var3.centerX + var13 * var4, var3.centerY + var14 * var4, var3.centerZ + var15 * var4)
         .setUv(var7, var8 ? -var4 : var4)
         .setColor(var9.x, var9.y, var9.z, var3.alpha)
         .setNormal(var13, var14, var15);
      return 1;
   }

   private int method_31(BufferBuilder var1, Matrix4f var2, TNTEffectModule.RingUniforms var3, float var4, float var5, boolean var6, Vector4f var7) {
      int var8 = 0;

      for (int var9 = 0; var9 < 24; var9++) {
         float var10 = (float)var9 / 24.0F;
         float var11 = ((float)var9 + 1.0F) / 24.0F;
         float var12 = (var10 - 0.5F) * (float) Math.PI;
         float var13 = (var11 - 0.5F) * (float) Math.PI;

         for (int var14 = 0; var14 < 36; var14++) {
            float var15 = (float)var14 / 36.0F;
            float var16 = ((float)var14 + 1.0F) / 36.0F;
            float var17 = var15 * (float) (Math.PI * 2);
            float var18 = var16 * (float) (Math.PI * 2);
            var8 += this.method_31(var1, var2, var3, var4, var17, var12, var5, var6, var7, var15, var10);
            var8 += this.method_31(var1, var2, var3, var4, var18, var13, var5, var6, var7, var16, var11);
            var8 += this.method_31(var1, var2, var3, var4, var18, var12, var5, var6, var7, var16, var10);
            var8 += this.method_31(var1, var2, var3, var4, var17, var12, var5, var6, var7, var15, var10);
            var8 += this.method_31(var1, var2, var3, var4, var17, var13, var5, var6, var7, var15, var11);
            var8 += this.method_31(var1, var2, var3, var4, var18, var13, var5, var6, var7, var16, var11);
         }
      }

      return var8;
   }

   private static float Э(float var0, float var1, float var2) {
      float var3 = Mth.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static record Explosion(Vec3 position, long startedAt, float power) {
   }

   private static record RingUniforms(float centerX, float centerY, float centerZ, float radius, float thickness, float strength, float alpha, float progress) {
   }

   private static record TrackedTnt(Vec3 position, long lastSeen) {
   }
}

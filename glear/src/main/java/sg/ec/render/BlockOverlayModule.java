package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;

public final class BlockOverlayModule extends Module {
   private static final double ЩЧ = 1.0E-7;
   private static final double Щв = 0.0;
   private static final String MODULE_NAME = new String("BlockOverlay");
   private final ModeSetting shaderSetting;
   private final BooleanSetting useThemeColorSetting;
   private final ColorSetting customShaderColorSetting;
   private final SliderSetting opacitySetting;
   private final SliderSetting shaderSpeedSetting;
   private final SliderSetting shaderScaleSetting;
   private final BooleanSetting smoothnessSetting;
   private final SliderSetting spawnRateSetting;
   private final RenderPipeline За;
   private final RenderPipeline Зс;
   private BlockPos Ю;
   private Object м;
   private long ЩВ;
   private float лГ;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private static final String MODULE_DESCRIPTION = new String("Шейдерная подсветка граней блока под прицелом");
   private static final String йп = new String("Шейдер");
   private static final String йЫ = new String("Аврора");
   private static final String й诶 = new String("Плазма");
   private static final String йБ = new String("Волны");
   private static final String й西 = new String("Сетка");
   private static final String йК = new String("Заливка");
   private static final String й弟 = new String("Авто цвет под тему");
   private static final String йО = new String("Свой цвет шейдера");
   private static final String йЬ = new String("Прозрачность");
   private static final int йВ = -12877066;
   private static final String йд = new String("Скорость шейдера");
   private static final float йУ = 0.55F;
   private static final float йб = 0.1F;
   private static final float йС = 0.05F;
   private static final String й3 = new String("Масштаб шейдера");
   private static final float йИ = 0.1F;
   private static final float й9 = 5.0F;
   private static final float йк = 0.1F;
   private static final String йн = new String("Плавность");
   private static final float й衣 = 0.5F;
   private static final float йХ = 6.0F;
   private static final float й1 = 0.1F;
   private static final String й_ = new String("Скорость появления");
   private static final String йы = new String("dimasik/block_overlay_surface");
   private static final float й0 = 12.0F;
   private static final float йу = 25.0F;
   private static final float йI = 0.5F;
   private static final String йш = new String("block_overlay_surface");
   private static final String йц = new String("block_overlay_surface");
   private static final String ЯЕ = new String("BlockOverlaySurface");
   private static final String ЯЗ = new String("dimasik/block_overlay_glow");
   private static final String ЯН = new String("block_overlay_surface");
   private static final String ЯЩ = new String("block_overlay_glow");
   private static final String Яр = new String("BlockOverlaySurface");
   private static final double Яа = 36.0;
   private static final double Яс = 1.0E-7;
   private static final float Ях = 255.0F;
   private static final int Я必 = 16777215;
   private static final double ЯП = 1.0E-7;
   private static final double Яф = 0.001;
   private static final float Ял = 255.0F;
   private static final float ЯД = 255.0F;
   private static final float ЯШ = 255.0F;
   private static final long ЯР = 3600000000000L;
   private static final float Яз = 1.0E9F;
   private static final String ЯГ = new String("Плазма");
   private static final String Ят = new String("Волны");
   private static final String ЯА = new String("Сетка");
   private static final String Яг = new String("Заливка");
   private static final String ЯФ = new String("blockOverlaySurface");
   private static final double ЯЖ = 0.016666666666666666;
   private static final double ЯЭ = 0.1;
   private static final double ЯЙ = 1.0E9;
   private static final String Яl = new String("Заливка");
   private static final double ЯЮ = 9.999999999999998E-15;
   private static final double Яъ = 0.5;
   private static final double ЯЛ = -1.0;
   private static final double ЯO = 9.999999999999998E-15;
   private static final double ЯТ = 0.9;
   private static final double ЯЧ = 0.012;
   private static final double Яв = 0.016;
   private static final double Яж = 0.002;
   private static final float Ящ = -1.0F;
   private static final float Я7 = -1.0F;
   private static final String Яо = new String("Заливка");
   private static final Direction[] Щ = Direction.values();

   private static double ц(AABB var0, Direction var1) {
      return Я(var1) > 0 ? я(var0, var1) : method_42f__double(var0, var1);
   }

   private void Я(MeshData var1, RenderPipeline var2) {
      RenderTarget var3 = MC.gameRenderer.mainRenderTarget();
      if (var3.getColorTextureView() != null && var3.getDepthTextureView() != null) {
         DrawState var4 = var1.drawState();
         AutoStorageIndexBuffer var5 = RenderSystem.getSequentialBuffer(var4.primitiveTopology());
         GpuBuffer var6 = var5.getBuffer(var4.indexCount());
         MemoryStack var7 = MemoryStack.stackPush();

         try {
            GpuBufferSlice var8 = GpuStaging.uploadUniforms(
               Std140Builder.onStack(var7, 16)
                  .putVec4(
                     (float)(System.nanoTime() % 3600000000000L) / 1.0E9F,
                     this.shaderSpeedSetting.getValue(),
                     this.shaderScaleSetting.getValue(),
                     (float)this.Я必()
                  )
                  .get()
            );
            GpuBufferSlice var9 = GpuStaging.uploadVertices(var1.vertexBuffer(), DefaultVertexFormat.POSITION_TEX_COLOR.getVertexSize());
            RenderPass var10 = RenderSystem.getDevice()
               .createCommandEncoder()
               .createRenderPass(() -> ЯФ, var3.getColorTextureView(), Optional.empty(), var3.getDepthTextureView(), OptionalDouble.empty());

            try {
               RenderSystem.bindDefaultUniforms(var10);
               var10.setPipeline(var2);
               if (var2 == this.За) {
                  var10.setUniform(Яр, var8);
               }

               var10.setVertexBuffer(0, var9);
               var10.setIndexBuffer(var6, var5.type());
               var10.drawIndexed(var4.indexCount(), 1, 0, 0, 0);
            } catch (Throwable var15) {
               if (var10 != null) {
                  try {
                     var10.close();
                  } catch (Throwable var14) {
                     var15.addSuppressed(var14);
                  }
               }

               throw var15;
            }

            if (var10 != null) {
               var10.close();
            }
         } catch (Throwable var16) {
            if (var7 != null) {
               try {
                  var7.close();
               } catch (Throwable var13) {
                  var16.addSuppressed(var13);
               }
            }

            throw var16;
         }

         if (var7 != null) {
            var7.close();
         }
      }
   }

   private static double я(AABB var0, Direction var1) {
      return switch (var1.getAxis()) {
         case X -> var0.maxX;
         case Y -> var0.maxY;
         case Z -> var0.maxZ;
         default -> throw new MatchException(null, null);
      };
   }

   private void Я(BufferBuilder var1, Matrix4f var2, Vec3 var3, Direction var4, double var5, BlockOverlayModule.UvRegion var7, int var8) {
      this.Я(var1, var2, var3, var4, var5, var7.u0, var7.v0, var8);
      this.Я(var1, var2, var3, var4, var5, var7.u1, var7.v0, var8);
      this.Я(var1, var2, var3, var4, var5, var7.u1, var7.v1, var8);
      this.Я(var1, var2, var3, var4, var5, var7.u0, var7.v1, var8);
   }

   private void Ы(WorldRenderEvent var1) {
      if (MC.level != null
         && MC.player != null
         && !MC.gui.hud.isHidden()
         && MC.hitResult instanceof BlockHitResult var2
         && var2.getType() == Type.BLOCK
         && !var2.isInside()
         && !(MC.player.getEyePosition().distanceToSqr(var2.getLocation()) > 36.0)) {
         BlockPos var23 = var2.getBlockPos();
         VoxelShape var4 = MC.level.getBlockState(var23).getShape(MC.level, var23);
         List<AABB> var5 = var4.toAabbs();
         Vec3 var6 = var1.getCameraPosition().subtract((double)var23.getX(), (double)var23.getY(), (double)var23.getZ());
         if (!var5.isEmpty() && !var5.stream().anyMatch(var1x -> var1x.contains(var6))) {
            this.Р(var23);
            Vec3 var7 = new Vec3((double)var23.getX(), (double)var23.getY(), (double)var23.getZ()).subtract(var1.getCameraPosition());
            BufferBuilder var8 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            Matrix4f var9 = var1.getPoseStack().last().pose();
            int var10 = this.useThemeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.customShaderColorSetting.getValue();

            for (AABB var12 : var5) {
               for (Direction var16 : Щ) {
                  double var17 = ц(var12, var16);
                  if (!((Я(var6, var16) - var17) * (double)Я(var16) <= 1.0E-7)) {
                     for (BlockOverlayModule.UvRegion var20 : Я(var12, var16, var5)) {
                        this.Я(var8, var9, var7, var16, var17, var20, var10);
                     }
                  }
               }
            }

            MeshData var24 = var8.build();

            try {
               if (var24 != null) {
                  this.Я(var24);
               }
            } catch (Throwable var22) {
               if (var24 != null) {
                  try {
                     var24.close();
                  } catch (Throwable var21) {
                     var22.addSuppressed(var21);
                  }
               }

               throw var22;
            }

            if (var24 != null) {
               var24.close();
            }

            this.Я(var1, var4, var7, var10);
         } else {
            this.к5();
         }
      } else {
         this.к5();
      }
   }

   private void Р(BlockPos var1) {
      long var2 = System.nanoTime();
      double var4 = this.ЩВ == 0L ? 0.016666666666666666 : Math.min(0.1, (double)(var2 - this.ЩВ) / 1.0E9);
      if (this.м != MC.level || !var1.equals(this.Ю)) {
         this.лГ = 0.0F;
      }

      this.м = MC.level;
      this.Ю = var1.immutable();
      this.ЩВ = var2;
      this.лГ = this.smoothnessSetting.getValue()
         ? (float)((double)this.лГ + (1.0 - (double)this.лГ) * (1.0 - Math.exp((double)(-this.spawnRateSetting.getValue()) * var4)))
         : 1.0F;
   }

   private static void я(BufferBuilder var0, Matrix4f var1, Vec3 var2, float var3, float var4, int var5) {
      var0.addVertex(var1, (float)var2.x, (float)var2.y, (float)var2.z).setUv(var3, var4).setColor(var5);
   }

   private void Я(WorldRenderEvent var1, VoxelShape var2, Vec3 var3, int var4) {
      BufferBuilder var5 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      Matrix4f var6 = var1.getPoseStack().last().pose();
      int var7 = Math.round(255.0F * this.лГ) << 24 | var4 & 16777215;
      var2.forAllEdges((var4x, var6xx, var8x, var10, var12x, var14) -> {
         Vec3 var16 = var3.add(var4x, var6xx, var8x);
         Vec3 var17 = var3.add(var10, var12x, var14);
         Vec3 var18 = var17.subtract(var16);
         if (!(var18.lengthSqr() <= 9.999999999999998E-15)) {
            Vec3 var19 = var16.add(var17).scale(0.5);
            Vec3 var20 = var19.scale(-1.0).normalize();
            Vec3 var21 = var18.cross(var20);
            if (var21.lengthSqr() < 9.999999999999998E-15) {
               var21 = var18.cross(Math.abs(var18.y) < var18.length() * 0.9 ? new Vec3(0.0, 1.0, 0.0) : new Vec3(1.0, 0.0, 0.0));
            }

            var21 = var21.normalize().scale(Math.max(0.012, var19.length() * 0.016));
            Vec3 var22 = var20.scale(0.002);
            var16 = var16.add(var22);
            var17 = var17.add(var22);
            я(var5, var6, var16.subtract(var21), -1.0F, 0.0F, var7);
            я(var5, var6, var17.subtract(var21), -1.0F, 1.0F, var7);
            я(var5, var6, var17.add(var21), 1.0F, 1.0F, var7);
            я(var5, var6, var16.add(var21), 1.0F, 0.0F, var7);
         }
      });
      MeshData var8 = var5.build();

      try {
         if (var8 != null) {
            this.Я(var8, this.Зс);
         }
      } catch (Throwable var12) {
         if (var8 != null) {
            try {
               var8.close();
            } catch (Throwable var11) {
               var12.addSuppressed(var11);
            }
         }

         throw var12;
      }

      if (var8 != null) {
         var8.close();
      }
   }

   private void Я(MeshData var1) {
      this.Я(var1, this.За);
   }

   private static List<BlockOverlayModule.UvRegion> Я(AABB var0, Direction var1, List<AABB> var2) {
      List<BlockOverlayModule.UvRegion> var3 = List.of(method_42f__BlockOverlayModule_C_4dLZUgygrAqqEn1F_qd4qx4(var0, var1));
      double var4 = ц(var0, var1) + (double)Я(var1) * 1.0E-7;

      for (AABB var7 : var2) {
         if (var7 != var0 && !(var4 <= method_42f__double(var7, var1)) && !(var4 >= я(var7, var1))) {
            BlockOverlayModule.UvRegion var8 = method_42f__BlockOverlayModule_C_4dLZUgygrAqqEn1F_qd4qx4(var7, var1);
            ArrayList var9 = new ArrayList();

            for (BlockOverlayModule.UvRegion var11 : var3) {
               var11.subtract(var8, var9);
            }

            var3 = var9;
            if (var9.isEmpty()) {
               break;
            }
         }
      }

      return var3;
   }

   private void Я(BufferBuilder var1, Matrix4f var2, Vec3 var3, Direction var4, double var5, double var7, double var9, int var11) {
      double var12 = var5 + (double)Я(var4) * 0.001;

      Vec3 var14 = switch (var4.getAxis()) {
         case X -> new Vec3(var12, var9, var7);
         case Y -> new Vec3(var7, var12, var9);
         case Z -> new Vec3(var7, var9, var12);
         default -> throw new MatchException(null, null);
      };
      var1.addVertex(var2, (float)(var14.x + var3.x), (float)(var14.y + var3.y), (float)(var14.z + var3.z))
         .setUv((float)var7, (float)var9)
         .setColor(
            (float)(var11 >> 16 & 0xFF) / 255.0F, (float)(var11 >> 8 & 0xFF) / 255.0F, (float)(var11 & 0xFF) / 255.0F, this.opacitySetting.getValue() * this.лГ
         );
   }

   private int Я必() {
      if (this.shaderSetting.is(ЯГ)) {
         return 1;
      } else if (this.shaderSetting.is(Ят)) {
         return 2;
      } else if (this.shaderSetting.is(ЯА)) {
         return 3;
      } else {
         return this.shaderSetting.is(Яг) ? 4 : 0;
      }
   }

   public BlockOverlayModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.shaderSetting = new ModeSetting(
         йп, new SettingOption(йЫ), new SettingOption(й诶), new SettingOption(йБ), new SettingOption(й西), new SettingOption(йК)
      );
      this.useThemeColorSetting = new BooleanSetting(й弟, true);
      this.customShaderColorSetting = new ColorSetting(йО, false, -12877066).visibleWhen(() -> !this.useThemeColorSetting.getValue());
      this.opacitySetting = new SliderSetting(йЬ, 0.55F, 0.1F, 1.0F).withStep(0.05F);
      this.shaderSpeedSetting = new SliderSetting(йд, 1.0F, 0.1F, 5.0F).withStep(0.1F).visibleWhen(() -> !this.shaderSetting.is(Яо));
      this.shaderScaleSetting = new SliderSetting(й3, 2.0F, 0.5F, 6.0F).withStep(0.1F).visibleWhen(() -> !this.shaderSetting.is(Яl));
      this.smoothnessSetting = new BooleanSetting(йн, true);
      this.spawnRateSetting = new SliderSetting(й_, 12.0F, 2.0F, 25.0F).withStep(0.5F).visibleWhen(this.smoothnessSetting::getValue);
      this.За = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(йы)
         .withVertexShader(ResourceIdentifiers.core(йш))
         .withFragmentShader(ResourceIdentifiers.core(йц))
         .withUniform(ЯЕ, UniformType.UNIFORM_BUFFER)
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build();
      this.Зс = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(ЯЗ)
         .withVertexShader(ResourceIdentifiers.core(ЯН))
         .withFragmentShader(ResourceIdentifiers.core(ЯЩ))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build();
      this.worldRenderEventListener = this::Ы;
      this.addSettings(
         new Setting[]{
            this.shaderSetting,
            this.useThemeColorSetting,
            this.customShaderColorSetting,
            this.opacitySetting,
            this.shaderSpeedSetting,
            this.shaderScaleSetting,
            this.smoothnessSetting,
            this.spawnRateSetting
         }
      );
   }

   private static int Я(Direction var0) {
      return var0.getStepX() + var0.getStepY() + var0.getStepZ();
   }

   public static boolean чд() {
      DimasikClient var0 = DimasikClient.getInstance();
      if (var0 != null && var0.getManagers() != null && var0.getManagers().getModules() != null) {
         BlockOverlayModule var1 = var0.getManagers().getModules().getBlockOverlay();
         return var1 != null && var1.isEnabled();
      } else {
         return false;
      }
   }

   private static double method_42f__double(AABB var0, Direction var1) {
      return switch (var1.getAxis()) {
         case X -> var0.minX;
         case Y -> var0.minY;
         case Z -> var0.minZ;
         default -> throw new MatchException(null, null);
      };
   }

   private static double Я(Vec3 var0, Direction var1) {
      return switch (var1.getAxis()) {
         case X -> var0.x;
         case Y -> var0.y;
         case Z -> var0.z;
         default -> throw new MatchException(null, null);
      };
   }

   @Override
   public void onDisable() {
      this.к5();
      super.onDisable();
   }

   private void к5() {
      this.Ю = null;
      this.м = null;
      this.ЩВ = 0L;
      this.лГ = 0.0F;
   }

   private static BlockOverlayModule.UvRegion method_42f__BlockOverlayModule_C_4dLZUgygrAqqEn1F_qd4qx4(AABB var0, Direction var1) {
      return switch (var1.getAxis()) {
         case X -> new BlockOverlayModule.UvRegion(var0.minZ, var0.minY, var0.maxZ, var0.maxY);
         case Y -> new BlockOverlayModule.UvRegion(var0.minX, var0.minZ, var0.maxX, var0.maxZ);
         case Z -> new BlockOverlayModule.UvRegion(var0.minX, var0.minY, var0.maxX, var0.maxY);
         default -> throw new MatchException(null, null);
      };
   }

   private static record UvRegion(double u0, double v0, double u1, double v1) {
      void subtract(BlockOverlayModule.UvRegion var1, List<BlockOverlayModule.UvRegion> var2) {
         double var3 = Math.max(this.u0, var1.u0);
         double var5 = Math.max(this.v0, var1.v0);
         double var7 = Math.min(this.u1, var1.u1);
         double var9 = Math.min(this.v1, var1.v1);
         if (!(var7 - var3 <= 1.0E-7) && !(var9 - var5 <= 1.0E-7)) {
            add(var2, this.u0, this.v0, var3, this.v1);
            add(var2, var7, this.v0, this.u1, this.v1);
            add(var2, var3, this.v0, var7, var5);
            add(var2, var3, var9, var7, this.v1);
         } else {
            var2.add(this);
         }
      }

      private static void add(List<BlockOverlayModule.UvRegion> var0, double var1, double var3, double var5, double var7) {
         if (var5 - var1 > 1.0E-7 && var7 - var3 > 1.0E-7) {
            var0.add(new BlockOverlayModule.UvRegion(var1, var3, var5, var7));
         }
      }
   }
}

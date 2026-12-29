package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.GpuFormat;
import sg.ec.compat.PrimitiveTopology;
import sg.ec.compat.GpuBufferSlice;
import sg.ec.compat.BlendFunction;
import sg.ec.compat.ColorTargetState;
import sg.ec.compat.DepthStencilState;
import sg.ec.compat.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import sg.ec.compat.CompareOp;
import sg.ec.compat.ShaderType;
import sg.ec.compat.RenderPass;
import sg.ec.compat.RenderSystem;
import sg.ec.compat.FilterMode;
import sg.ec.compat.GpuSampler;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class CrystalWallRenderer {
   public static final String лТ = "DimasikCrystalWalls";
   private static final int зх = 0;
   private static final float РЙ = 0.0F;
   private static final double а1 = 0.0;
   private static final double ан = 0.0;
   private static final String ЗцI = new String("crystal-aura-walls");
   private static final String НЕШ = new String("WallColor");
   private static final String НЕР = new String("WallDepth");
   private static final String НЕз = new String("SceneDepth");
   private static final String НЕр = new String("DimasikCrystalWalls");
   private static boolean 必衣;
   private static boolean 必Х;
   private static boolean 必1;
   private static TextureTarget К;
   private static ClientLevel М;
   private static Object б;
   private static long хД;
   private static final String НЕА = new String("DimasikCrystalWalls");
   private static final float Зцн = 0.016666668F;
   private static final float Зц_ = 0.1F;
   private static final float Зц0 = 1.0E9F;
   private static final float Зцу = 0.14F;
   private static final String НЕг = new String("minecraft");
   private static final double Зцы = 0.25;
   private static final double Зцш = 256.0;
   private static final float Зцц = -1.0F;
   private static final double НЕЕ = 0.65;
   private static final double НЕЗ = 0.5;
   private static final double НЕН = 1.0E-4;
   private static final double НЕЩ = 0.15;
   private static final double НЕа = 0.15;
   private static final double НЕс = 2.0;
   private static final double НЕх = 2.0;
   private static final double НЕ必 = 2.0;
   private static final double НЕП = 0.65;
   private static final double НЕф = 0.65;
   private static final double НЕл = 0.65;
   private static final double НЕД = 0.65;
   private static final String НЕЖ = new String("core/terrain");
   private static final String НЕЭ = new String("sodium");
   private static final String НЕЙ = new String("blocks/block_layer_opaque");
   private static final String НЕФ = new String("vec3 pos = Position + (ChunkPosition - CameraBlockPos) + CameraOffset;");
   private static final float НЕГ = 3.0F;
   private static final float НЕт = 0.6F;
   private static final String НЕЮ = new String("gl_Position = u_ProjectionMatrix * u_ModelViewMatrix * vec4(position, 1.0);");
   private static final String НЕъ = new String("void main() {");
   private static final String НЕЛ = new String("out vec3 dimasik_WallPosition;\nvoid main() {");
   private static final String НЕO = new String("pos");
   private static final String НЕТ = new String("position");
   private static final String НЕЧ = new String(
      "in vec3 dimasik_WallPosition;\nlayout(std140) uniform DimasikCrystalWalls {\n    vec4 dimasik_WallInfo;\n    vec4 dimasik_WallBlocks[64];\n};\nvoid main() {\n    bool wall = false;\n    float wallOpacity = 1.0;\n    if (dot(dimasik_WallPosition, dimasik_WallPosition) <= dimasik_WallInfo.z) {\n        for (int i = 0; i < int(dimasik_WallInfo.x); ++i) {\n            vec3 local = dimasik_WallPosition - dimasik_WallBlocks[i].xyz;\n            if (all(greaterThanEqual(local, vec3(-0.001))) && all(lessThanEqual(local, vec3(1.001)))) {\n                wall = true;\n                wallOpacity = clamp(dimasik_WallBlocks[i].w, 0.4, 1.0);\n                break;\n            }\n        }\n    }\n    if (wall != (dimasik_WallInfo.y > 0.5)) discard;\n"
   );
   private static final String НЕв = new String("void main() {");
   private static final String НЕж = new String("crystalAuraWallComposite");
   private static final String НЕl = new String("dimasik/crystal_wall_composite");
   private static final String НЕо = new String("hands_fullscreen");
   private static final String НЕЪ = new String("crystal_wall_composite");
   private static final String НЕй = new String("WallColor");
   private static final String НЕЯ = new String("WallDepth");
   private static final String НЕЦ = new String("SceneDepth");
   private static final float НЕщ = 0.14F;
   private static final float НЕ7 = 0.2F;
   private static final List<BlockPos> Зч = new ArrayList<>();
   private static final Map<BlockPos, Float> Зу = new LinkedHashMap<>();
   private static final Map<RenderPipeline, RenderPipeline> ЗI = new IdentityHashMap<>();
   private static final GpuBufferSlice[] З = new GpuBufferSlice[2];
   private static Vec3 Ев = Vec3.ZERO;
   private static final RenderPipeline З7 = RenderPipelineBuilder.create()
      .withLocation(НЕl)
      .withVertexShader(ResourceIdentifiers.core(НЕо))
      .withFragmentShader(ResourceIdentifiers.core(НЕЪ))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withSampler(НЕй)
      .withSampler(НЕЯ)
      .withSampler(НЕЦ)
      .build();

   private CrystalWallRenderer() {
   }

   public static void я(Runnable var0) {
      if (西И() && !必衣) {
         必衣 = true;

         try {
            var0.run();
            必1 = true;
         } finally {
            必衣 = false;
         }
      }
   }

   public static RenderTarget method_442__RenderTarget_rwzmmh() {
      return 必衣 ? К : null;
   }

   private static void з(Minecraft var0, Vec3 var1, Set<BlockPos> var2) {
      AABB var3 = new AABB(Ев, var1).inflate(0.65);

      for (BlockPos var5 : BlockPos.betweenClosed(BlockPos.containing(var3.minX, var3.minY, var3.minZ), BlockPos.containing(var3.maxX, var3.maxY, var3.maxZ))) {
         if (var2.size() >= 64) {
            break;
         }

         BlockState var6 = var0.level.getBlockState(var5);
         if (var6.isSolidRender() && !var6.hasBlockEntity()) {
            AABB var7 = new AABB(var5);
            if (!var7.contains(Ев)) {
               AABB var8 = var7.inflate(0.65);
               if (var1.y < Ев.y - 0.65) {
                  var8 = new AABB(var8.minX, Math.min(var8.minY, var1.y - 0.65), var8.minZ, var8.maxX, var8.maxY, var8.maxZ);
               }

               if (!var8.clip(Ев, var1).isEmpty()) {
                  var2.add(var5.immutable());
               }
            }
         }
      }
   }

   public static void method_39_425() {
      if (西И() && 必1) {
         RenderTarget var0 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
         if (var0 != null && sg.ec.compat.RenderSystem.getDepthTextureView(var0) != null) {
            RenderPass var1 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> НЕж, sg.ec.compat.RenderSystem.getColorTextureView(var0), Optional.empty());

            try {
               GpuSampler var2 = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
               var1.setPipeline(З7);
               var1.bindTexture(НЕШ, sg.ec.compat.RenderSystem.getColorTextureView(К), var2);
               var1.bindTexture(НЕР, sg.ec.compat.RenderSystem.getDepthTextureView(К), var2);
               var1.bindTexture(НЕз, sg.ec.compat.RenderSystem.getDepthTextureView(var0), var2);
               var1.draw(3, 1, 0, 0);
            } catch (Throwable var5) {
               if (var1 != null) {
                  try {
                     var1.close();
                  } catch (Throwable var4) {
                     var5.addSuppressed(var4);
                  }
               }

               throw var5;
            }

            if (var1 != null) {
               var1.close();
            }

            必1 = false;
         }
      }
   }

   public static String У(ResourceLocation var0, ShaderType var1, String var2) {
      if (var2 == null) {
         return null;
      } else {
         boolean var3 = var0.getNamespace().equals(НЕг) && var0.getPath().equals(НЕЖ);
         boolean var4 = var0.getNamespace().equals(НЕЭ) && var0.getPath().equals(НЕЙ);
         if (!var3 && !var4) {
            return var2;
         } else if (var1 == ShaderType.VERTEX) {
            String var8 = var3 ? НЕФ : НЕЮ;
            return var2.replace(НЕъ, НЕЛ).replace(var8, var8 + "\n    dimasik_WallPosition = " + (var3 ? НЕO : НЕТ) + ";");
         } else if (var1 != ShaderType.FRAGMENT) {
            return var2;
         } else {
            String var5 = НЕЧ;
            String var6 = var2.replace(НЕв, var5);
            int var7 = var6.lastIndexOf(125);
            return var6.substring(0, var7) + "\n    if (dimasik_WallInfo.y > 0.5) fragColor.a = wallOpacity;\n" + var6.substring(var7);
         }
      }
   }

   private static ColorTargetState[] method_437__ColorTargetState_1xnbjq7Array1(RenderPipeline var0) {
      ColorTargetState[] var1 = (ColorTargetState[])var0.getColorTargetStates().clone();
      if (var1[0] != null) {
         var1[0] = new ColorTargetState(Optional.empty(), GpuFormat.RGBA8_UNORM, 15);
      }

      return var1;
   }

   public static void т(RenderPass var0) {
      int var1 = 必衣 ? 1 : 0;
      if (RainModule.г5()) {
         MemoryStack var16 = MemoryStack.stackPush();

         try {
            var0.setUniform(НЕр, GpuStaging.uploadUniforms(var16.calloc(1040)));
         } catch (Throwable var14) {
            if (var16 != null) {
               try {
                  var16.close();
               } catch (Throwable var13) {
                  var14.addSuppressed(var13);
               }
            }

            throw var14;
         }

         if (var16 != null) {
            var16.close();
         }
      } else {
         if (З[var1] == null) {
            MemoryStack var2 = MemoryStack.stackPush();

            try {
               ByteBuffer var3 = var2.calloc(1040);
               var3.putFloat(0, 西И() ? (float)Зч.size() : 0.0F);
               var3.putFloat(4, (float)var1);
               float var4 = 0.0F;

               for (int var5 = 0; var5 < Зч.size(); var5++) {
                  BlockPos var6 = Зч.get(var5);
                  int var7 = 16 + var5 * 16;
                  var3.putFloat(var7, (float)((double)var6.getX() - Ев.x));
                  var3.putFloat(var7 + 4, (float)((double)var6.getY() - Ев.y));
                  var3.putFloat(var7 + 8, (float)((double)var6.getZ() - Ев.z));
                  float var8 = Зу.get(var6);
                  float var9 = var8 * var8 * (3.0F - 2.0F * var8);
                  var3.putFloat(var7 + 12, 1.0F - 0.6F * var9);
                  double var10 = Vec3.atCenterOf(var6).distanceTo(Ев) + 1.0;
                  var4 = Math.max(var4, (float)(var10 * var10));
               }

               var3.putFloat(8, var4);
               З[var1] = GpuStaging.uploadUniforms(var3);
            } catch (Throwable var15) {
               if (var2 != null) {
                  try {
                     var2.close();
                  } catch (Throwable var12) {
                     var15.addSuppressed(var12);
                  }
               }

               throw var15;
            }

            if (var2 != null) {
               var2.close();
            }
         }

         var0.setUniform(НЕА, З[var1]);
      }
   }

   public static boolean 西И() {
      return 必Х && !Зч.isEmpty() && !RainModule.г5();
   }

   public static RenderPipeline method_437__RenderPipeline_1e5847u(RenderPipeline var0) {
      return 必衣 ? ЗI.computeIfAbsent(var0, CrystalWallRenderer.PipelineCache::new) : var0;
   }

   private static Set<BlockPos> з(Minecraft var0, Vec3 var1) {
      LinkedHashSet var2 = new LinkedHashSet();
      if (var1 == null) {
         return var2;
      } else {
         Vec3 var3 = var1.subtract(Ев);
         if (!(var3.lengthSqr() < 0.25) && !(var3.lengthSqr() > 256.0)) {
            Vector3f var4 = new Vector3f(0.0F, 0.0F, -1.0F).rotate(var0.gameRenderer.mainCamera().rotation());
            Vec3 var5 = new Vec3((double)var4.x, (double)var4.y, (double)var4.z);
            boolean var6 = var1.y < Ев.y - 0.65;
            Vec3 var7 = new Vec3(var3.x, 0.0, var3.z);
            double var8 = var7.length();
            if (var8 < 0.5) {
               var7 = new Vec3((double)var4.x, 0.0, (double)var4.z);
            }

            if (var7.lengthSqr() < 1.0E-4) {
               var7 = Vec3.directionFromRotation(0.0F, var0.player.getYRot());
            }

            var7 = var7.normalize();
            if (!(var3.normalize().dot(var5) <= 0.15) || var6 && var7.dot(var5) > 0.15) {
               if (var6) {
                  Vec3 var10 = Ев.add(var7.scale(Math.max(2.0, var8 + 2.0)));
                  з(var0, var10, var2);
               }

               з(var0, var1, var2);
               if (!var2.isEmpty()) {
                  з(var0, var1.add(var3.normalize().scale(2.0)), var2);
               }

               return var2;
            } else {
               return var2;
            }
         } else {
            return var2;
         }
      }
   }

   public static void method_39_41d() {
      if (!RainModule.г5()) {
         Зч.clear();
         З[0] = З[1] = null;
         必1 = false;
         必Х = false;
         必衣 = false;
         Minecraft var0 = Minecraft.getInstance();
         long var1 = System.nanoTime();
         float var3 = хД == 0L ? 0.016666668F : Math.min(0.1F, (float)(var1 - хД) / 1.0E9F);
         хД = var1;
         if (М != var0.level || б != var0.player) {
            Зу.clear();
            М = var0.level;
            б = var0.player;
         }

         DimasikClient var4 = DimasikClient.getInstance();
         if (var0.level != null
            && var0.player != null
            && var4 != null
            && var4.getManagers() != null
            && var4.getManagers().getModules() != null
            && !UnhookState.诶Б()) {
            Ев = var0.gameRenderer.mainCamera().position();
            Vec3 var5 = var4.getManagers().getModules().getCrystalAura().С();
            Set<BlockPos> var6 = з(var0, var5);
            Зу.replaceAll((var2, var3xx) -> var6.contains(var2) ? Math.min(1.0F, var3xx + var3 / 0.14F) : Math.max(0.0F, var3xx - var3 / 0.2F));
            Зу.entrySet().removeIf(var1x -> var1x.getValue() <= 0.0F || !var0.level.getBlockState(var1x.getKey()).isSolidRender());

            for (BlockPos var8 : var6) {
               if (Зу.size() >= 64) {
                  break;
               }

               Зу.putIfAbsent(var8, Math.min(1.0F, var3 / 0.14F));
            }

            Зч.addAll(Зу.keySet());
            if (!Зч.isEmpty()) {
               RenderTarget var9 = var0.gameRenderer.mainRenderTarget();
               if (var9 != null) {
                  if (К == null) {
                     К = new TextureTarget(ЗцI, var9.width, var9.height, true, GpuFormat.RGBA8_UNORM);
                  } else if (К.width != var9.width || К.height != var9.height) {
                     К.resize(var9.width, var9.height);
                  }

                  RenderSystem.getDevice().createCommandEncoder().clearColorAndDepthTextures(sg.ec.compat.RenderSystem.getColorTexture(К), new Vector4f(0.0F), sg.ec.compat.RenderSystem.getDepthTexture(К), 0.0);
                  必Х = true;
               }
            }
         } else {
            Зу.clear();
         }
      }
   }

   private static final class PipelineCache extends RenderPipeline {
      private static final String мА = new String("dimasik");

      private PipelineCache(RenderPipeline var1) {
         super(
            ResourceLocation.fromNamespaceAndPath(мА, "crystal_walls/" + var1.getLocation().getNamespace() + "/" + var1.getLocation().getPath()),
            var1.getVertexShader(),
            var1.getFragmentShader(),
            var1.getShaderDefines(),
            var1.getBindGroupLayouts(),
            CrystalWallRenderer.method_437__ColorTargetState_1xnbjq7Array1(var1),
            new DepthStencilState(var1.getDepthStencilState().depthTest(), true),
            var1.getPolygonMode(),
            var1.isCull(),
            var1.getVertexFormatBindings(),
            var1.getPrimitiveTopology(),
            var1.getSortKey()
         );
      }
   }
}

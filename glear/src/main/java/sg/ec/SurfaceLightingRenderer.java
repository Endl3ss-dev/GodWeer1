package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.BlendFactor;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.Optional;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class SurfaceLightingRenderer implements MinecraftAccess {
   private static final int MAX_LIGHTS = 4;
   private static final int фц = 0;
   private static final String Еlш = new String("dimasik-target-lighting-depth");
   private static final String Еlц = new String("dimasik-target-lighting-color");
   private static final float ЕоЕ = 0.02F;
   private static final float ЕоЗ = 255.0F;
   private static final float ЕоН = 0.025F;
   private static final float ЕоЩ = 6400.0F;
   private static final float Еоа = 1.2F;
   private static final float Еос = 255.0F;
   private static final float Еох = 255.0F;
   private static final float Ео必 = 255.0F;
   private static final float ЕоП = 1.6F;
   private static final float Еоф = 1.6F;
   private static GpuTexture depthTexture;
   private static GpuTextureView depthView;
   private static GpuTexture sceneTexture;
   private static GpuTextureView sceneView;
   private static boolean captured;
   private static boolean collecting;
   private static int lightCount;
   private static final float Еол = 1.8F;
   private static final float ЕоД = 3.8F;
   private static final float ЕоШ = 0.64F;
   private static final float ЕоР = 0.01F;
   private static final float Еоз = 0.5F;
   private static final float Еор = 0.5F;
   private static final float ЕоГ = 0.5F;
   private static final float Еот = 0.5F;
   private static final float ЕоА = 4.5F;
   private static final String Еог = new String("TargetLighting");
   private static final String ЕоЖ = new String("DepthSampler");
   private static final String ЕоЭ = new String("SceneSampler");
   private static final String ЕоЙ = new String("Target surface lighting");
   private static final String ЕоФ = new String("dimasik/target_surface_light");
   private static final String ЕоЮ = new String("hands_fullscreen");
   private static final String Еоъ = new String("target_surface_light");
   private static final String ЕоЛ = new String("TargetLighting");
   private static final String ЕоO = new String("DepthSampler");
   private static final String ЕоТ = new String("SceneSampler");
   private static final RenderPipeline pipeline = RenderPipelineBuilder.create()
      .withLocation(ЕоФ)
      .withVertexShader(ResourceIdentifiers.core(ЕоЮ))
      .withFragmentShader(ResourceIdentifiers.core(Еоъ))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(new BlendFunction(BlendFactor.ONE, BlendFactor.ONE, BlendFactor.ZERO, BlendFactor.ONE))
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withUniform(ЕоЛ, UniformType.UNIFORM_BUFFER)
      .withSampler(ЕоO)
      .withSampler(ЕоТ)
      .build();
   private static final Vector3f[] positions = new Vector3f[4];
   private static final Vector3f[] colors = new Vector3f[4];
   private static final float[] weights = new float[4];
   private static final float[] intensities = new float[4];
   private static final float[] radii = new float[4];
   private static final Matrix4f viewMatrix = new Matrix4f();
   private static final Matrix4f inverseProjection = new Matrix4f();
   private static final Matrix4f inverseView = new Matrix4f();
   private static final SurfaceOcclusionGrid occlusion = new SurfaceOcclusionGrid();
   private static final Vector3f transformedPosition = new Vector3f();
   private static final Vector4f projectedCorner = new Vector4f();

   public static void release() {
      endFrame();
      if (depthView != null && !depthView.isClosed()) {
         depthView.close();
      }

      if (depthTexture != null && !depthTexture.isClosed()) {
         depthTexture.close();
      }

      if (sceneView != null && !sceneView.isClosed()) {
         sceneView.close();
      }

      if (sceneTexture != null && !sceneTexture.isClosed()) {
         sceneTexture.close();
      }

      depthView = null;
      depthTexture = null;
      sceneView = null;
      sceneTexture = null;
      occlusion.clear();
   }

   public static void addLight(float x, float y, float z, float strength, int color) {
      addLight(viewMatrix, x, y, z, strength, color);
   }

   public static void addLight(Matrix4f matrix, float x, float y, float z, float strength, int color) {
      if (collecting && !(strength <= 0.02F)) {
         float alpha = (float)(color >>> 24) / 255.0F;
         if (!(alpha <= 0.025F)) {
            matrix.transformPosition(x, y, z, transformedPosition);
            if (transformedPosition.isFinite() && !(transformedPosition.lengthSquared() > 6400.0F)) {
               float weight = Math.min(strength, 1.2F) * alpha;
               int nearestIndex = -1;
               float nearestDistanceSquared = Float.POSITIVE_INFINITY;

               for (int index = 0; index < lightCount; index++) {
                  float distanceSquared = positions[index].distanceSquared(transformedPosition);
                  if (distanceSquared < nearestDistanceSquared) {
                     nearestIndex = index;
                     nearestDistanceSquared = distanceSquared;
                  }
               }

               float red = (float)(color >> 16 & 0xFF) / 255.0F;
               float green = (float)(color >> 8 & 0xFF) / 255.0F;
               float blue = (float)(color & 0xFF) / 255.0F;
               float radius = Math.clamp(1.6F + strength * 1.6F, 1.8F, 3.8F);
               if (nearestIndex < 0 || nearestDistanceSquared > 0.64F && lightCount < 4) {
                  int newIndex = lightCount++;
                  positions[newIndex].set(transformedPosition);
                  colors[newIndex].set(red, green, blue);
                  weights[newIndex] = intensities[newIndex] = weight;
                  radii[newIndex] = radius;
               } else {
                  float totalWeight = weights[nearestIndex] + weight;
                  float blendWeight = weight / totalWeight;
                  positions[nearestIndex].lerp(transformedPosition, blendWeight);
                  Vector3f mergedColor = colors[nearestIndex];
                  mergedColor.set(
                     mergedColor.x + (red - mergedColor.x) * blendWeight,
                     mergedColor.y + (green - mergedColor.y) * blendWeight,
                     mergedColor.z + (blue - mergedColor.z) * blendWeight
                  );
                  weights[nearestIndex] = totalWeight;
                  intensities[nearestIndex] = Math.max(intensities[nearestIndex], weight);
                  radii[nearestIndex] = Math.max(radii[nearestIndex], radius);
               }
            }
         }
      }
   }

   private SurfaceLightingRenderer() {
   }

   public static void beginCollection(boolean enabled, Matrix4f viewTransform) {
      collecting = enabled && captured;
      lightCount = 0;
      viewMatrix.set(viewTransform);
   }

   public static void endFrame() {
      captured = false;
      collecting = false;
      lightCount = 0;
   }

   public static void composite(Matrix4f projection) {
      collecting = false;
      if (captured && lightCount != 0 && MC.level != null && projection != null) {
         captured = false;
         RenderTarget target = MC.gameRenderer.mainRenderTarget();
         if (target != null
            && target.getColorTextureView() != null
            && depthTexture != null
            && !depthTexture.isClosed()
            && depthView != null
            && !depthView.isClosed()
            && sceneTexture != null
            && !sceneTexture.isClosed()
            && sceneView != null
            && !sceneView.isClosed()
            && depthTexture.getWidth(0) == target.width
            && depthTexture.getHeight(0) == target.height) {
            inverseProjection.set(projection).invert();
            inverseView.set(viewMatrix).invert();
            if (inverseProjection.isFinite() && inverseView.isFinite()) {
               float minU = 1.0F;
               float minV = 1.0F;
               float maxU = 0.0F;
               float maxV = 0.0F;

               for (int lightIndex = 0; lightIndex < lightCount; lightIndex++) {
                  Vector3f position = positions[lightIndex];
                  float radius = radii[lightIndex];
                  if (!(position.z - radius >= 0.0F)) {
                     for (int cornerIndex = 0; cornerIndex < 8; cornerIndex++) {
                        projectedCorner.set(
                              position.x + ((cornerIndex & 1) == 0 ? -radius : radius),
                              position.y + ((cornerIndex & 2) == 0 ? -radius : radius),
                              position.z + ((cornerIndex & 4) == 0 ? -radius : radius),
                              1.0F
                           )
                           .mul(projection);
                        if (projectedCorner.w <= 0.01F) {
                           minV = 0.0F;
                           minU = 0.0F;
                           maxV = 1.0F;
                           maxU = 1.0F;
                           break;
                        }

                        float u = projectedCorner.x / projectedCorner.w * 0.5F + 0.5F;
                        float v = projectedCorner.y / projectedCorner.w * 0.5F + 0.5F;
                        minU = Math.min(minU, u);
                        minV = Math.min(minV, v);
                        maxU = Math.max(maxU, u);
                        maxV = Math.max(maxV, v);
                     }
                  }
               }

               int scissorX = Math.max(0, (int)Math.floor((double)(minU * (float)target.width)) - 2);
               int scissorY = Math.max(0, (int)Math.floor((double)(minV * (float)target.height)) - 2);
               int scissorRight = Math.min(target.width, (int)Math.ceil((double)(maxU * (float)target.width)) + 2);
               int scissorTop = Math.min(target.height, (int)Math.ceil((double)(maxV * (float)target.height)) + 2);
               if (scissorRight > scissorX && scissorTop > scissorY) {
                  Vec3 camera = MC.gameRenderer.mainCamera().position();
                  occlusion.update(inverseView, positions, radii, lightCount, camera);
                  MemoryStack stack = MemoryStack.stackPush();

                  try {
                     Std140Builder uniforms = Std140Builder.onStack(stack, 4448)
                        .putMat4f(projection)
                        .putMat4f(inverseProjection)
                        .putVec4(1.0F / (float)target.width, 1.0F / (float)target.height, (float)lightCount, 4.5F);

                     for (int positionIndex = 0; positionIndex < 4; positionIndex++) {
                        Vector3f lightPosition = positions[positionIndex];
                        uniforms.putVec4(lightPosition.x, lightPosition.y, lightPosition.z, radii[positionIndex]);
                     }

                     for (int colorIndex = 0; colorIndex < 4; colorIndex++) {
                        Vector3f lightColor = colors[colorIndex];
                        uniforms.putVec4(lightColor.x, lightColor.y, lightColor.z, intensities[colorIndex]);
                     }

                     uniforms.putMat4f(inverseView)
                        .putVec4(occlusion.getRelativeOriginX(camera), occlusion.getRelativeOriginY(camera), occlusion.getRelativeOriginZ(camera), 2.0F);
                     int[] occupancy = occlusion.getPackedOccupancy();

                     for (int wordIndex = 0; wordIndex < occupancy.length; wordIndex += 4) {
                        uniforms.putIVec4(occupancy[wordIndex], occupancy[wordIndex + 1], occupancy[wordIndex + 2], occupancy[wordIndex + 3]);
                     }

                     GpuBufferSlice uniformSlice = GpuStaging.uploadUniforms(uniforms.get());
                     RenderPass pass = RenderSystem.getDevice()
                        .createCommandEncoder()
                        .createRenderPass(() -> ЕоЙ, target.getColorTextureView(), Optional.empty());

                     try {
                        pass.setPipeline(pipeline);
                        pass.setUniform(Еог, uniformSlice);
                        pass.bindTexture(ЕоЖ, depthView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                        pass.bindTexture(ЕоЭ, sceneView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                        pass.enableScissor(scissorX, scissorY, scissorRight - scissorX, scissorTop - scissorY);
                        pass.draw(3, 1, 0, 0);
                     } catch (Throwable var20) {
                        if (pass != null) {
                           try {
                              pass.close();
                           } catch (Throwable var19) {
                              var20.addSuppressed(var19);
                           }
                        }

                        throw var20;
                     }

                     if (pass != null) {
                        pass.close();
                     }
                  } catch (Throwable var21) {
                     if (stack != null) {
                        try {
                           stack.close();
                        } catch (Throwable var18) {
                           var21.addSuppressed(var18);
                        }
                     }

                     throw var21;
                  }

                  if (stack != null) {
                     stack.close();
                  }
               }
            }
         }
      }
   }

   public static void captureScene() {
      if (!captured && MC.level != null) {
         RenderTarget target = MC.gameRenderer.mainRenderTarget();
         if (target != null) {
            GpuTexture sourceDepth = target.getDepthTexture();
            GpuTexture sourceColor = target.getColorTexture();
            if (sourceDepth != null && !sourceDepth.isClosed() && sourceColor != null && !sourceColor.isClosed()) {
               int width = sourceDepth.getWidth(0);
               int height = sourceDepth.getHeight(0);
               if (width > 0 && height > 0) {
                  if (depthTexture == null
                     || depthTexture.isClosed()
                     || depthView == null
                     || depthView.isClosed()
                     || depthTexture.getWidth(0) != width
                     || depthTexture.getHeight(0) != height
                     || depthTexture.getFormat() != sourceDepth.getFormat()
                     || sceneTexture == null
                     || sceneTexture.isClosed()
                     || sceneView == null
                     || sceneView.isClosed()
                     || sceneTexture.getFormat() != sourceColor.getFormat()) {
                     release();
                     depthTexture = RenderSystem.getDevice().createTexture(Еlш, 5, sourceDepth.getFormat(), width, height, 1, 1);
                     depthView = RenderSystem.getDevice().createTextureView(depthTexture);
                     sceneTexture = RenderSystem.getDevice().createTexture(Еlц, 5, sourceColor.getFormat(), width, height, 1, 1);
                     sceneView = RenderSystem.getDevice().createTextureView(sceneTexture);
                  }

                  CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
                  encoder.copyTextureToTexture(sourceDepth, depthTexture, 0, 0, 0, 0, 0, width, height);
                  encoder.copyTextureToTexture(sourceColor, sceneTexture, 0, 0, 0, 0, 0, width, height);
                  captured = true;
               }
            }
         }
      }
   }

   static {
      for (int var0 = 0; var0 < 4; var0++) {
         positions[var0] = new Vector3f();
         colors[var0] = new Vector3f();
      }
   }
}

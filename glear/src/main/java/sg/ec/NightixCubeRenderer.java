package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;

public final class NightixCubeRenderer implements MinecraftAccess {
   private static final String GLOW_VERTEX_SHADER = new String("nightix_cube_glow");
   private static final String SOLID_VERTEX_SHADER = new String("nightix_cube");
   private static final String GLOW_FRAGMENT_SHADER = new String("nightix_cube_glow");
   private static final String SOLID_FRAGMENT_SHADER = new String("nightix_cube");
   private static final String TEXTURE_SAMPLER_DECLARATION = new String("Sampler0");
   private static final String TEXTURE_SAMPLER_BINDING = new String("Sampler0");
   private static final String PASS_NAME = new String("Nightix cubes");
   private static final String VERTEX_BUFFER_NAME = new String("Nightix cube vertices");
   private static final String FIRST_TEXTURE_NAMESPACE = new String("dimasik");
   private static final String FIRST_TEXTURE_PATH = new String("textures/nightix/particles_1.png");
   private static final String SECOND_TEXTURE_NAMESPACE = new String("dimasik");
   private static final String SECOND_TEXTURE_PATH = new String("textures/nightix/particles_2.png");
   public static final Identifier FIRST_GLOW_TEXTURE = Identifier.fromNamespaceAndPath(FIRST_TEXTURE_NAMESPACE, FIRST_TEXTURE_PATH);
   public static final Identifier SECOND_GLOW_TEXTURE = Identifier.fromNamespaceAndPath(SECOND_TEXTURE_NAMESPACE, SECOND_TEXTURE_PATH);
   private static final RenderPipeline[] SOLID_PIPELINES = new RenderPipeline[]{createPipeline(false, false, false), createPipeline(false, false, true)};
   private static final RenderPipeline[] WIRE_PIPELINES = new RenderPipeline[]{createPipeline(true, false, false), createPipeline(true, false, true)};
   private static final RenderPipeline[] GLOW_PIPELINES = new RenderPipeline[]{createPipeline(false, true, false), createPipeline(false, true, true)};

   private static RenderPipeline createPipeline(boolean wireframe, boolean textured, boolean depthTest) {
      RenderPipelineBuilder builder = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation("dimasik/nightix_cube_" + wireframe + "_" + textured + "_" + depthTest)
         .withVertexShader(ResourceIdentifiers.core(textured ? GLOW_VERTEX_SHADER : SOLID_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(textured ? GLOW_FRAGMENT_SHADER : SOLID_FRAGMENT_SHADER))
         .withVertexFormat(
            textured ? DefaultVertexFormat.POSITION_TEX_COLOR : DefaultVertexFormat.POSITION_COLOR,
            wireframe ? PrimitiveTopology.DEBUG_LINES : PrimitiveTopology.QUADS
         )
         .withDepthTest(depthTest ? CompareOp.GREATER_THAN_OR_EQUAL : CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.LIGHTNING);
      if (textured) {
         builder.withSampler(TEXTURE_SAMPLER_DECLARATION);
      }

      return builder.build();
   }

   public static void emitTexturedQuad(BufferBuilder vertices, Matrix4f matrix, float halfSize, int color) {
      vertices.addVertex(matrix, -halfSize, -halfSize, 0.0F).setColor(color).setUv(0.0F, 1.0F);
      vertices.addVertex(matrix, halfSize, -halfSize, 0.0F).setColor(color).setUv(1.0F, 1.0F);
      vertices.addVertex(matrix, halfSize, halfSize, 0.0F).setColor(color).setUv(1.0F, 0.0F);
      vertices.addVertex(matrix, -halfSize, halfSize, 0.0F).setColor(color).setUv(0.0F, 0.0F);
   }

   public static void emitSolidCube(BufferBuilder vertices, Matrix4f matrix, float halfSize, int color) {
      emitQuad(
         vertices, matrix, -halfSize, halfSize, -halfSize, halfSize, halfSize, -halfSize, halfSize, halfSize, halfSize, -halfSize, halfSize, halfSize, color
      );
      emitQuad(
         vertices,
         matrix,
         -halfSize,
         -halfSize,
         halfSize,
         halfSize,
         -halfSize,
         halfSize,
         halfSize,
         -halfSize,
         -halfSize,
         -halfSize,
         -halfSize,
         -halfSize,
         color
      );
      emitQuad(
         vertices, matrix, halfSize, -halfSize, -halfSize, halfSize, -halfSize, halfSize, halfSize, halfSize, halfSize, halfSize, halfSize, -halfSize, color
      );
      emitQuad(
         vertices,
         matrix,
         -halfSize,
         -halfSize,
         halfSize,
         -halfSize,
         -halfSize,
         -halfSize,
         -halfSize,
         halfSize,
         -halfSize,
         -halfSize,
         halfSize,
         halfSize,
         color
      );
      emitQuad(
         vertices, matrix, -halfSize, -halfSize, halfSize, halfSize, -halfSize, halfSize, halfSize, halfSize, halfSize, -halfSize, halfSize, halfSize, color
      );
      emitQuad(
         vertices,
         matrix,
         halfSize,
         -halfSize,
         -halfSize,
         -halfSize,
         -halfSize,
         -halfSize,
         -halfSize,
         halfSize,
         -halfSize,
         halfSize,
         halfSize,
         -halfSize,
         color
      );
   }

   public static void draw(BufferBuilder vertices, boolean wireframe, Identifier texture, boolean depthTest) {
      MeshData mesh = vertices.build();
      if (mesh != null) {
         MeshData var5 = mesh;

         try {
            GpuBuffer vertexBuffer = RenderSystem.getDevice().createBuffer(() -> VERTEX_BUFFER_NAME, 32, mesh.vertexBuffer());

            try {
               DrawState drawState = mesh.drawState();
               AutoStorageIndexBuffer indexStorage = RenderSystem.getSequentialBuffer(drawState.primitiveTopology());
               GpuBuffer indexBuffer = indexStorage.getBuffer(drawState.indexCount());
               RenderTarget mainTarget = MC.gameRenderer.mainRenderTarget();
               RenderPass pass = RenderSystem.getDevice()
                  .createCommandEncoder()
                  .createRenderPass(
                     () -> PASS_NAME, mainTarget.getColorTextureView(), Optional.empty(), mainTarget.getDepthTextureView(), OptionalDouble.empty()
                  );

               try {
                  RenderSystem.bindDefaultUniforms(pass);
                  pass.setPipeline((texture != null ? GLOW_PIPELINES : (wireframe ? WIRE_PIPELINES : SOLID_PIPELINES))[depthTest ? 1 : 0]);
                  if (texture != null) {
                     AbstractTexture abstractTexture = MC.getTextureManager().getTexture(texture);
                     pass.bindTexture(TEXTURE_SAMPLER_BINDING, abstractTexture.getTextureView(), abstractTexture.getSampler());
                  }

                  pass.setVertexBuffer(0, vertexBuffer.slice());
                  pass.setIndexBuffer(indexBuffer, indexStorage.type());
                  pass.drawIndexed(drawState.indexCount(), 1, 0, 0, 0);
               } catch (Throwable var17) {
                  if (pass != null) {
                     try {
                        pass.close();
                     } catch (Throwable var16) {
                        var17.addSuppressed(var16);
                     }
                  }

                  throw var17;
               }

               if (pass != null) {
                  pass.close();
               }
            } catch (Throwable var18) {
               if (vertexBuffer != null) {
                  try {
                     vertexBuffer.close();
                  } catch (Throwable var15) {
                     var18.addSuppressed(var15);
                  }
               }

               throw var18;
            }

            if (vertexBuffer != null) {
               vertexBuffer.close();
            }
         } catch (Throwable var19) {
            if (mesh != null) {
               try {
                  var5.close();
               } catch (Throwable var14) {
                  var19.addSuppressed(var14);
               }
            }

            throw var19;
         }

         if (mesh != null) {
            mesh.close();
         }
      }
   }

   public static void emitWireCube(BufferBuilder vertices, Matrix4f matrix, float halfSize, int color) {
      for (byte ySign = -1; ySign <= 1; ySign = (byte)(ySign + 2)) {
         emitLine(vertices, matrix, -halfSize, (float)ySign * halfSize, -halfSize, halfSize, (float)ySign * halfSize, -halfSize, color);
         emitLine(vertices, matrix, halfSize, (float)ySign * halfSize, -halfSize, halfSize, (float)ySign * halfSize, halfSize, color);
         emitLine(vertices, matrix, halfSize, (float)ySign * halfSize, halfSize, -halfSize, (float)ySign * halfSize, halfSize, color);
         emitLine(vertices, matrix, -halfSize, (float)ySign * halfSize, halfSize, -halfSize, (float)ySign * halfSize, -halfSize, color);
      }

      for (byte xSign = -1; xSign <= 1; xSign = (byte)(xSign + 2)) {
         for (byte zSign = -1; zSign <= 1; zSign = (byte)(zSign + 2)) {
            emitLine(
               vertices, matrix, (float)xSign * halfSize, -halfSize, (float)zSign * halfSize, (float)xSign * halfSize, halfSize, (float)zSign * halfSize, color
            );
         }
      }
   }

   private NightixCubeRenderer() {
   }

   public static BufferBuilder begin(boolean wireframe, boolean textured) {
      return ManagedVertexBuffer.shared()
         .begin(
            wireframe ? PrimitiveTopology.DEBUG_LINES : PrimitiveTopology.QUADS,
            textured ? DefaultVertexFormat.POSITION_TEX_COLOR : DefaultVertexFormat.POSITION_COLOR
         );
   }

   private static void emitLine(BufferBuilder vertices, Matrix4f matrix, float x1, float y1, float z1, float x2, float y2, float z2, int color) {
      vertices.addVertex(matrix, x1, y1, z1).setColor(color);
      vertices.addVertex(matrix, x2, y2, z2).setColor(color);
   }

   private static void emitQuad(
      BufferBuilder vertices,
      Matrix4f matrix,
      float x1,
      float y1,
      float z1,
      float x2,
      float y2,
      float z2,
      float x3,
      float y3,
      float z3,
      float x4,
      float y4,
      float z4,
      int color
   ) {
      vertices.addVertex(matrix, x1, y1, z1).setColor(color);
      vertices.addVertex(matrix, x2, y2, z2).setColor(color);
      vertices.addVertex(matrix, x3, y3, z3).setColor(color);
      vertices.addVertex(matrix, x4, y4, z4).setColor(color);
   }
}

package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.Optional;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class NightixAuroraRenderer implements AutoCloseable {
   private final RenderPipeline pipeline;
   private GpuBuffer settingsBuffer;
   private GpuBuffer viewBuffer;
   private final Matrix4f inverseProjection;
   private final Matrix4f inverseView;
   private static final String PIPELINE_LOCATION = new String("dimasik/nightix_aurora");
   private static final String VERTEX_SHADER = new String("nightix_aurora");
   private static final String FRAGMENT_SHADER = new String("nightix_aurora");
   private static final String DECLARED_SETTINGS_UNIFORM = new String("ShaderSkyData");
   private static final String DECLARED_VIEW_UNIFORM = new String("AuroraView");
   private static final long SETTINGS_BUFFER_BYTES = 96L;
   private static final long VIEW_BUFFER_BYTES = 128L;
   private static final float VANILLA_SKY_OPACITY = 0.78F;
   private static final float MILLIS_PER_SECOND = 1000.0F;
   private static final String BOUND_SETTINGS_UNIFORM = new String("ShaderSkyData");
   private static final String BOUND_VIEW_UNIFORM = new String("AuroraView");
   private static final String RENDER_PASS_LABEL = new String("Nightix Aurora");
   private static final String VIEW_BUFFER_LABEL = new String("Aurora camera");
   private static final String SETTINGS_BUFFER_LABEL = new String("Aurora settings");

   @Override
   public void close() {
      if (this.settingsBuffer != null) {
         this.settingsBuffer.close();
      }

      if (this.viewBuffer != null) {
         this.viewBuffer.close();
      }

      this.settingsBuffer = this.viewBuffer = null;
   }

   public void render(
      RenderTarget target,
      Matrix4f projection,
      Matrix4f view,
      long startMillis,
      float strength,
      float speed,
      float scale,
      float stars,
      int primaryArgb,
      int secondaryArgb,
      boolean vanillaSky
   ) {
      if (this.settingsBuffer == null) {
         this.settingsBuffer = RenderSystem.getDevice().createBuffer(() -> SETTINGS_BUFFER_LABEL, 136, 96L);
         this.viewBuffer = RenderSystem.getDevice().createBuffer(() -> VIEW_BUFFER_LABEL, 136, 128L);
      }

      Vector4f primaryColor = ColorUtils.normalizedArgb(primaryArgb);
      Vector4f secondaryColor = ColorUtils.normalizedArgb(secondaryArgb);
      float opacity = vanillaSky ? 0.78F : 1.0F;
      CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
      MemoryStack stack = MemoryStack.stackPush();

      try {
         encoder.writeToBuffer(
            this.settingsBuffer.slice(),
            Std140Builder.onStack(stack, 96)
               .putVec4((float)target.width, (float)target.height, (float)(System.currentTimeMillis() - startMillis) / 1000.0F, opacity)
               .putVec4(primaryColor.x, primaryColor.y, primaryColor.z, primaryColor.w * opacity)
               .putVec4(secondaryColor.x, secondaryColor.y, secondaryColor.z, secondaryColor.w * opacity)
               .putVec4(1.0F, 1.0F, 1.0F, opacity)
               .putVec4(0.0F, speed, scale, strength)
               .putVec4(stars, vanillaSky ? 1.0F : 0.0F, 0.0F, 0.0F)
               .get()
         );
         encoder.writeToBuffer(
            this.viewBuffer.slice(),
            Std140Builder.onStack(stack, 128).putMat4f(this.inverseProjection.set(projection).invert()).putMat4f(this.inverseView.set(view).invert()).get()
         );
      } catch (Throwable var23) {
         if (stack != null) {
            try {
               stack.close();
            } catch (Throwable var21) {
               var23.addSuppressed(var21);
            }
         }

         throw var23;
      }

      if (stack != null) {
         stack.close();
      }

      RenderPass pass = encoder.createRenderPass(() -> RENDER_PASS_LABEL, target.getColorTextureView(), Optional.empty());

      try {
         pass.setPipeline(this.pipeline);
         pass.setUniform(BOUND_SETTINGS_UNIFORM, this.settingsBuffer);
         pass.setUniform(BOUND_VIEW_UNIFORM, this.viewBuffer);
         pass.draw(3, 1, 0, 0);
      } catch (Throwable var22) {
         if (pass != null) {
            try {
               pass.close();
            } catch (Throwable var20) {
               var22.addSuppressed(var20);
            }
         }

         throw var22;
      }

      if (pass != null) {
         pass.close();
      }
   }

   public NightixAuroraRenderer() {
      this.pipeline = RenderPipelineBuilder.create()
         .withLocation(PIPELINE_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(FRAGMENT_SHADER))
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withUniform(DECLARED_SETTINGS_UNIFORM, UniformType.UNIFORM_BUFFER)
         .withUniform(DECLARED_VIEW_UNIFORM, UniformType.UNIFORM_BUFFER)
         .build();
      this.inverseProjection = new Matrix4f();
      this.inverseView = new Matrix4f();
   }
}

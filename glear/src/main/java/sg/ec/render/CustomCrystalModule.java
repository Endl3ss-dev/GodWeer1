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
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.nio.ByteBuffer;
import java.util.Optional;
import net.minecraft.client.model.object.crystal.EndCrystalModel;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import org.lwjgl.system.MemoryStack;

public final class CustomCrystalModule extends Module {
   private static final int Пк = -1;
   private final ModeSetting modeSetting;
   private final SliderSetting sizeSetting;
   private final BooleanSetting themeOutlineSetting;
   private final SliderSetting opacitySetting;
   private final SliderSetting outlineWidthSetting;
   private final SliderSetting outlineOpacitySetting;
   private final SliderSetting glowStrengthSetting;
   private final RenderPipeline compositePipeline;
   private boolean crystalRendered;
   private final EventListener<EntityRenderStateEvent> renderStateListener;
   private static final String MODULE_NAME = new String("CustomCrystal");
   private static final String MODULE_DESCRIPTION = new String("Шейдер и анимация кристалла");
   private static final String MODE_LABEL = new String("Режим");
   private static final String SHADER_OPTION = new String("Шейдер");
   private static final String FILL_OPTION = new String("Заливка");
   private static final String SIZE_LABEL = new String("Размер");
   private static final float MIN_SIZE = 0.2F;
   private static final float MAX_SIZE = 3.0F;
   private static final float SIZE_STEP = 0.05F;
   private static final String THEME_OUTLINE_LABEL = new String("Обводка темы");
   private static final String OPACITY_LABEL = new String("Прозрачность");
   private static final float DEFAULT_OPACITY = 85.0F;
   private static final float MIN_OPACITY = 10.0F;
   private static final float MAX_OPACITY = 100.0F;
   private static final String OUTLINE_WIDTH_LABEL = new String("Ширина оутлайна");
   private static final float DEFAULT_OUTLINE_WIDTH = 2.5F;
   private static final float MIN_OUTLINE_WIDTH = 0.5F;
   private static final float MAX_OUTLINE_WIDTH = 8.0F;
   private static final float OUTLINE_WIDTH_STEP = 0.25F;
   private static final String OUTLINE_OPACITY_LABEL = new String("Прозрачность оутлайна");
   private static final float DEFAULT_OUTLINE_OPACITY = 65.0F;
   private static final float MIN_OUTLINE_OPACITY = 5.0F;
   private static final float MAX_OUTLINE_OPACITY = 100.0F;
   private static final String GLOW_STRENGTH_LABEL = new String("Сила свечения");
   private static final float DEFAULT_GLOW_STRENGTH = 0.7F;
   private static final float MIN_GLOW_STRENGTH = 0.2F;
   private static final float GLOW_STRENGTH_STEP = 0.05F;
   private static final String PIPELINE_LOCATION = new String("dimasik/custom_crystal_composite");
   private static final String VERTEX_SHADER = new String("hands_fullscreen");
   private static final String FRAGMENT_SHADER = new String("custom_crystal_composite");
   private static final String UNIFORM_DECLARATION = new String("CustomCrystalComposite");
   private static final String SAMPLER_DECLARATION = new String("MaskSampler");
   private static final float HIDDEN_GLASS_Y = 24.0F;
   private static final float RED_SCALE = 255.0F;
   private static final float GREEN_SCALE = 255.0F;
   private static final float BLUE_SCALE = 255.0F;
   private static final float OPACITY_SCALE = 100.0F;
   private static final long TIME_PERIOD_MILLIS = 100000L;
   private static final float MILLIS_PER_SECOND = 1000.0F;
   private static final String SHADER_MODE = new String("Шейдер");
   private static final float OUTLINE_OPACITY_SCALE = 100.0F;
   private static final String SAMPLER_BINDING = new String("MaskSampler");
   private static final String UNIFORM_BINDING = new String("CustomCrystalComposite");
   private static final String PASS_NAME = new String("customCrystalComposite");
   private static final String BUFFER_NAME = new String("customCrystalComposite");

   public void restoreModelParts(EndCrystalModel model, boolean cubeVisible, boolean baseVisible, float outerGlassY) {
      model.cube.visible = cubeVisible;
      model.base.visible = baseVisible;
      model.outerGlass.y = outerGlassY;
   }

   public void scaleModel(PoseStack pose) {
      float scale = this.sizeSetting.getValue();
      pose.scale(scale, scale, scale);
   }

   public CustomCrystalModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.modeSetting = new ModeSetting(MODE_LABEL, new SettingOption(SHADER_OPTION), new SettingOption(FILL_OPTION));
      this.sizeSetting = new SliderSetting(SIZE_LABEL, 1.0F, 0.2F, 3.0F).withStep(0.05F);
      this.themeOutlineSetting = new BooleanSetting(THEME_OUTLINE_LABEL, true);
      this.opacitySetting = new SliderSetting(OPACITY_LABEL, 85.0F, 10.0F, 100.0F).withStep(1.0F);
      this.outlineWidthSetting = new SliderSetting(OUTLINE_WIDTH_LABEL, 2.5F, 0.5F, 8.0F).withStep(0.25F).visibleWhen(this.themeOutlineSetting::getValue);
      this.outlineOpacitySetting = new SliderSetting(OUTLINE_OPACITY_LABEL, 65.0F, 5.0F, 100.0F).withStep(1.0F).visibleWhen(this.themeOutlineSetting::getValue);
      this.glowStrengthSetting = new SliderSetting(GLOW_STRENGTH_LABEL, 0.7F, 0.2F, 2.0F).withStep(0.05F).visibleWhen(this.themeOutlineSetting::getValue);
      this.compositePipeline = RenderPipelineBuilder.create()
         .withLocation(PIPELINE_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(UNIFORM_DECLARATION, UniformType.UNIFORM_BUFFER)
         .withSampler(SAMPLER_DECLARATION)
         .build();
      this.renderStateListener = this::onEntityRenderState;
      this.addSettings(
         new Setting[]{
            this.modeSetting,
            this.sizeSetting,
            this.themeOutlineSetting,
            this.opacitySetting,
            this.outlineWidthSetting,
            this.outlineOpacitySetting,
            this.glowStrengthSetting
         }
      );
   }

   public boolean consumeRenderedCrystal() {
      boolean rendered = this.crystalRendered;
      this.crystalRendered = false;
      return rendered;
   }

   public void hideModelParts(EndCrystalModel model) {
      model.cube.visible = false;
      model.base.visible = false;
      model.outerGlass.y = 24.0F;
   }

   public void composite(RenderTarget mask, RenderTarget target) {
      if (this.isEnabled() && mask != null && target != null && mask.getColorTextureView() != null) {
         Color color = new Color(ThemeEditor.Я(ThemeColorRole.MAIN), true);
         CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
         GpuBuffer uniformBuffer = null;

         try {
            MemoryStack stack = MemoryStack.stackPush();

            try {
               ByteBuffer uniformData = Std140Builder.onStack(stack, 64)
                  .putVec4(
                     (float)color.getRed() / 255.0F, (float)color.getGreen() / 255.0F, (float)color.getBlue() / 255.0F, this.opacitySetting.getValue() / 100.0F
                  )
                  .putVec4(
                     (float)(System.currentTimeMillis() % 100000L) / 1000.0F,
                     this.themeOutlineSetting.getValue() ? 1.0F : 0.0F,
                     this.modeSetting.is(SHADER_MODE) ? 1.0F : 0.0F,
                     0.0F
                  )
                  .putVec4(this.outlineWidthSetting.getValue(), this.outlineOpacitySetting.getValue() / 100.0F, this.glowStrengthSetting.getValue(), 0.0F)
                  .putVec2((float)mask.width, (float)mask.height)
                  .get();
               uniformBuffer = RenderSystem.getDevice().createBuffer(() -> BUFFER_NAME, 128, uniformData);
               RenderPass pass = encoder.createRenderPass(() -> PASS_NAME, target.getColorTextureView(), Optional.empty());

               try {
                  RenderSystem.bindDefaultUniforms(pass);
                  pass.bindTexture(SAMPLER_BINDING, mask.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                  pass.setUniform(UNIFORM_BINDING, uniformBuffer);
                  pass.setPipeline(this.compositePipeline);
                  pass.draw(3, 1, 0, 0);
               } catch (Throwable var19) {
                  if (pass != null) {
                     try {
                        pass.close();
                     } catch (Throwable var18) {
                        var19.addSuppressed(var18);
                     }
                  }

                  throw var19;
               }

               if (pass != null) {
                  pass.close();
               }
            } catch (Throwable var20) {
               if (stack != null) {
                  try {
                     stack.close();
                  } catch (Throwable var17) {
                     var20.addSuppressed(var17);
                  }
               }

               throw var20;
            }

            if (stack != null) {
               stack.close();
            }
         } finally {
            if (uniformBuffer != null) {
               uniformBuffer.close();
            }
         }
      }
   }

   private void onEntityRenderState(EntityRenderStateEvent event) {
      if (this.isEnabled() && event.getEntity() instanceof EndCrystal) {
         event.getRenderState().outlineColor = -1;
         event.getRenderState().isInvisible = true;
         this.crystalRendered = true;
      }
   }

   @Override
   public void onDisable() {
      this.crystalRendered = false;
   }
}

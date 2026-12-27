package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.common.base.Suppliers;
import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import net.minecraft.resources.Identifier;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class CustomGuiBatchRenderer implements MinecraftAccess, CustomGuiRenderSupport {
   private final VertexFormat format;
   private final RenderPipeline pipeline;
   private final ConcurrentHashMap<SdfFontRenderer, Integer> fontSamplers;
   private final AsyncGpuTextureAtlas textureAtlas;
   private final RenderTarget mainRenderTarget;
   private final Supplier<TextureTarget> blurTarget;
   private CustomVertexBuilder vertices;
   private static final String НвР = new String("Position");
   private static final String Нвз = new String("Color");
   private static final String Нвр = new String("UV0");
   private static final String НвГ = new String("Parameters");
   private static final String Нвт = new String("Size");
   private static final String НвА = new String("Radius");
   private static final String Нвг = new String("Scissor");
   private static final String НвЖ = new String("dimasik/beta");
   private static final String НвЭ = new String("beta");
   private static final String НвЙ = new String("beta");
   private static final String НвФ = new String("font_sampler1");
   private static final String НвЮ = new String("font_sampler2");
   private static final String Нвъ = new String("font_sampler3");
   private static final String НвЛ = new String("font_sampler4");
   private static final String НвO = new String("font_sampler5");
   private static final String НвТ = new String("font_sampler6");
   private static final String НвЧ = new String("atlas_sampler1");
   private static final String Нвв = new String("blur_sampler");
   private static final String Нвж = new String("dimasik-atlas");
   private static final float Нвщ = 255.0F;
   private static final float Нв7 = 0.15F;
   private static final float Нвl = 1.25F;
   private static final int Нво = 262144;
   private static final String НвЪ = new String("blur_sampler");
   private static final String Нвй = new String("atlas_sampler1");
   private static final String НвЯ = new String("beta_pass");
   private static final String НвЦ = new String("blur");

   public void flush() {
      this.textureAtlas.uploadPending(262144);
      CommandEncoder var1 = RenderSystem.getDevice().createCommandEncoder();
      TextureTarget sx = this.blurTarget.get();
      if (MC.gameRenderer.mainRenderTarget().width != sx.width || MC.gameRenderer.mainRenderTarget().height != sx.height) {
         sx.resize(MC.gameRenderer.mainRenderTarget().width, MC.gameRenderer.mainRenderTarget().height);
      }

      var1.copyTextureToTexture(
         MC.gameRenderer.mainRenderTarget().getColorTexture(),
         sx.getColorTexture(),
         0,
         0,
         0,
         0,
         0,
         MC.gameRenderer.mainRenderTarget().width,
         MC.gameRenderer.mainRenderTarget().height
      );
      RenderPass sxx = var1.createRenderPass(() -> НвЯ, MC.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
      RenderSystem.bindDefaultUniforms(sxx);
      sxx.bindTexture(НвЪ, sx.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
      int sxxx = 1;

      for (Entry<SdfFontRenderer, Integer> sxxxx : this.fontSamplers.entrySet()) {
         sxx.bindTexture("font_sampler" + sxxxx.getValue(), sxxxx.getKey().getTexture().getTextureView(), sxxxx.getKey().getTexture().getSampler());
         sxxx++;
      }

      while (sxxx <= 6) {
         sxx.bindTexture(
            "font_sampler" + sxxx, SdfFonts.medium().getRenderer().getTexture().getTextureView(), SdfFonts.medium().getRenderer().getTexture().getSampler()
         );
         sxxx++;
      }

      sxx.bindTexture(Нвй, this.textureAtlas.getTextureView(), this.textureAtlas.getSampler());
      this.fontSamplers.clear();

      try {
         this.drawMesh(this.vertices, this.pipeline, sxx);
      } finally {
         this.vertices = CustomVertexBuffer.shared().begin(PrimitiveTopology.QUADS, this.format);
      }
   }

   public void drawText(SdfFont font, String text, float x, float y, float size, int argb) {
      if (!this.fontSamplers.containsKey(font.getRenderer())) {
         int var7 = this.fontSamplers.size() + 1;
         this.fontSamplers.put(font.getRenderer(), var7);
      }

      y += font.getRenderer().getMetrics().getBaselineOffset() * size;
      new Vector4f(x, y, font.getRenderer().getWidth(text, size, 0.0F) + size * 0.15F, size * 1.25F);
      font.getRenderer()
         .render(this.vertices, text, x, y, size, 0.0F, font.getRenderer().getAtlas().getDistanceRange(), argb, this.fontSamplers.get(font.getRenderer()));
   }

   public void drawShaderQuad(float x, float y, float width, float height, float value, int instruction, Identifier id, Vector4f radii, Vector4i colors) {
      Vector4f var10 = ColorUtils.normalizedArgb(colors.x);
      Vector4f var11 = ColorUtils.normalizedArgb(colors.y);
      Vector4f var12 = ColorUtils.normalizedArgb(colors.z);
      Vector4f var13 = ColorUtils.normalizedArgb(colors.w);
      Vector4f var14 = this.toClipRect(x, y, width, height);
      Vector4f var15 = this.getScissorBounds(new Vector4f(x, y, width, height));
      float var16 = CustomGuiRenderContext.getOpacity() / 255.0F;
      if (instruction == 6) {
         AsyncGpuTextureAtlas.Region var17 = this.textureAtlas.getOrRequest(id);
         if (var17 != null) {
            this.vertices
               .addVertex(CustomGuiRenderContext.getMatrix(), var14.x, var14.y, 0.0F)
               .setColor(var10.x, var10.y, var10.z, var10.w * var16)
               .setUv(var17.u0(), var17.v1())
               .setParameters(value, (float)instruction)
               .setSize(width, height)
               .setRadii(radii.x, radii.y, radii.z, radii.w)
               .setScissor(var15.x, var15.y, var15.z, var15.w);
            this.vertices
               .addVertex(CustomGuiRenderContext.getMatrix(), var14.x + var14.z, var14.y, 0.0F)
               .setColor(var11.x, var11.y, var11.z, var11.w * var16)
               .setUv(var17.u1(), var17.v1())
               .setParameters(value, (float)instruction)
               .setSize(width, height)
               .setRadii(radii.x, radii.y, radii.z, radii.w)
               .setScissor(var15.x, var15.y, var15.z, var15.w);
            this.vertices
               .addVertex(CustomGuiRenderContext.getMatrix(), var14.x + var14.z, var14.y + var14.w, 0.0F)
               .setColor(var12.x, var12.y, var12.z, var12.w * var16)
               .setUv(var17.u1(), var17.v0())
               .setParameters(value, (float)instruction)
               .setSize(width, height)
               .setRadii(radii.x, radii.y, radii.z, radii.w)
               .setScissor(var15.x, var15.y, var15.z, var15.w);
            this.vertices
               .addVertex(CustomGuiRenderContext.getMatrix(), var14.x, var14.y + var14.w, 0.0F)
               .setColor(var13.x, var13.y, var13.z, var13.w * var16)
               .setUv(var17.u0(), var17.v0())
               .setParameters(value, (float)instruction)
               .setSize(width, height)
               .setRadii(radii.x, radii.y, radii.z, radii.w)
               .setScissor(var15.x, var15.y, var15.z, var15.w);
         }
      } else {
         this.vertices
            .addVertex(CustomGuiRenderContext.getMatrix(), var14.x, var14.y, 0.0F)
            .setColor(var10.x, var10.y, var10.z, var10.w * var16)
            .setUv(0.0F, 0.0F)
            .setParameters(value, (float)instruction)
            .setSize(width, height)
            .setRadii(radii.x, radii.y, radii.z, radii.w)
            .setScissor(var15.x, var15.y, var15.z, var15.w);
         this.vertices
            .addVertex(CustomGuiRenderContext.getMatrix(), var14.x + var14.z, var14.y, 0.0F)
            .setColor(var11.x, var11.y, var11.z, var11.w * var16)
            .setUv(1.0F, 0.0F)
            .setParameters(value, (float)instruction)
            .setSize(width, height)
            .setRadii(radii.x, radii.y, radii.z, radii.w)
            .setScissor(var15.x, var15.y, var15.z, var15.w);
         this.vertices
            .addVertex(CustomGuiRenderContext.getMatrix(), var14.x + var14.z, var14.y + var14.w, 0.0F)
            .setColor(var12.x, var12.y, var12.z, var12.w * var16)
            .setUv(1.0F, 1.0F)
            .setParameters(value, (float)instruction)
            .setSize(width, height)
            .setRadii(radii.x, radii.y, radii.z, radii.w)
            .setScissor(var15.x, var15.y, var15.z, var15.w);
         this.vertices
            .addVertex(CustomGuiRenderContext.getMatrix(), var14.x, var14.y + var14.w, 0.0F)
            .setColor(var13.x, var13.y, var13.z, var13.w * var16)
            .setUv(0.0F, 1.0F)
            .setParameters(value, (float)instruction)
            .setSize(width, height)
            .setRadii(radii.x, radii.y, radii.z, radii.w)
            .setScissor(var15.x, var15.y, var15.z, var15.w);
      }
   }

   public CustomGuiBatchRenderer() {
      this.format = VertexFormat.builder(0)
         .addAttribute(НвР, GpuFormat.RGB32_FLOAT)
         .addAttribute(Нвз, GpuFormat.RGBA8_UNORM)
         .addAttribute(Нвр, GpuFormat.RG32_FLOAT)
         .addAttribute(НвГ, GpuFormat.RG32_FLOAT)
         .addAttribute(Нвт, GpuFormat.RG32_FLOAT)
         .addAttribute(НвА, GpuFormat.RGBA32_FLOAT)
         .addAttribute(Нвг, GpuFormat.RGBA32_FLOAT)
         .build();
      this.pipeline = RenderPipelineBuilder.create()
         .withLocation(НвЖ)
         .withVertexShader(ResourceIdentifiers.core(НвЭ))
         .withFragmentShader(ResourceIdentifiers.core(НвЙ))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withVertexFormat(this.format, PrimitiveTopology.QUADS)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withSampler(НвФ)
         .withSampler(НвЮ)
         .withSampler(Нвъ)
         .withSampler(НвЛ)
         .withSampler(НвO)
         .withSampler(НвТ)
         .withSampler(НвЧ)
         .withSampler(Нвв)
         .withCull(false)
         .build();
      this.fontSamplers = new ConcurrentHashMap<>();
      this.textureAtlas = new AsyncGpuTextureAtlas(Нвж, 4096);
      this.mainRenderTarget = MC.gameRenderer.mainRenderTarget();
      this.blurTarget = Suppliers.memoize(() -> new TextureTarget(НвЦ, 1920, 1024, false, GpuFormat.RGBA8_UNORM));
      this.vertices = CustomVertexBuffer.shared().begin(PrimitiveTopology.QUADS, this.format);
   }
}

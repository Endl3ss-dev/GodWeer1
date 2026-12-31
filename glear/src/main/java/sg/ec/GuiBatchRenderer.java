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
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.function.Supplier;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class GuiBatchRenderer implements GuiRenderSupport, MinecraftAccess {
   private final Map<SdfFont, Integer> fontSamplers = new HashMap<>();
   private SdfFont[] samplerFonts = new SdfFont[0];
   private final VertexFormat format;
   private final RenderPipeline normalPipeline;
   private final RenderPipeline lightningPipeline;
   private RenderPipeline pipeline;
   private final AsyncDynamicTextureAtlas textureAtlas;
   private final BatchedItemAtlas itemAtlas;
   private final Supplier<TextureTarget> blurTarget;
   private final RenderTarget mainRenderTarget;
   private final List<GpuTextureView> textureViews;
   private final List<FilterMode> textureFilters;
   private int batchDepth;
   private RenderTarget renderTarget;
   private boolean refreshBlur;
   private boolean reuseBlur;
   private boolean blurSnapshotReady;
   private GpuTextureView fallbackTexture;
   private final ManagedVertexBuffer buffer;
   private BufferBuilder vertices;
   private static final String З5т = new String("Position");
   private static final String З5А = new String("Color");
   private static final String З5г = new String("UV0");
   private static final String З5Ж = new String("UV1");
   private static final String З5Э = new String("UV2");
   private static final String З5Й = new String("dimasik/batch");
   private static final String З5Ф = new String("dimasik/batch_lightning");
   private static final String З5Ю = new String("dimasik");
   private static final String З5ъ = new String("batching");
   private static final int З5Л = 2097152;
   private static final String З5O = new String("batch");
   private static final String З5Т = new String("batch");
   private static final String З5Ч = new String("Sampler0");
   private static final String З5в = new String("Sampler1");
   private static final String З5ж = new String("Sampler2");
   private static final String З5щ = new String("Sampler3");
   private static final String З57 = new String("Sampler4");
   private static final String З5l = new String("Sampler5");
   private static final String З5о = new String("Sampler6");
   private static final String З5Ъ = new String("Sampler10");
   private static final String З5й = new String("Sampler11");
   private static final String З5Я = new String("Sampler12");
   private static final String З5Ц = new String("Sampler13");
   private static final float З54 = -1.0F;
   private static final float З5я = 255.0F;
   private static final float З55 = 255.0F;
   private static final float З5э = 255.0F;
   private static final float З52 = 255.0F;
   private static final float З56 = 32767.0F;
   private static final float З58 = 32767.0F;
   private static final float З5ю = -1.0F;
   private static final float З5м = 255.0F;
   private static final float З5ь = 255.0F;
   private static final float З5и = 255.0F;
   private static final float З5е = 255.0F;
   private static final float З5М = 32767.0F;
   private static final float З5ч = 32767.0F;
   private static final float З5п = 0.5F;
   private static final float З5Ы = 0.5F;
   private static final float З5诶 = -1.0F;
   private static final float З5Б = 255.0F;
   private static final float З5西 = 32767.0F;
   private static final float З5К = 32767.0F;
   private static final float З5弟 = 30.0F;
   private static final float З5О = -1.0F;
   private static final float З5В = 255.0F;
   private static final float З5Ь = 32767.0F;
   private static final float З5У = 32767.0F;
   private static final float З5б = 4.0F;
   private static final float З5С = 20.0F;
   private static final float З5д = 4.0F;
   private static final float З5И = 4.0F;
   private static final float З59 = 4.0F;
   private static final float З5к = 4.0F;
   private static final String З53 = new String("Sampler10");
   private static final String З5衣 = new String("Sampler11");
   private static final String З5Х = new String("Sampler12");
   private static final String З51 = new String("Sampler13");
   private static final int З5н = 16777215;
   private static final String З5_ = new String("batchPass");
   private static final String З50 = new String("temp");

   public void drawShaderQuad(float x, float y, float width, float height, float value, int instruction, Vector4f radii, Vector4i colors) {
      if (!(width <= 0.0F) && !(height <= 0.0F) && !(GuiRenderContext.getOpacity() <= 0.0F) && (colors.x | colors.y | colors.z | colors.w) >>> 24 != 0) {
         this.refreshBlur |= instruction == 9;
         this.reuseBlur |= instruction == 11;
         float var9 = 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth() * width;
         float sx = 2.0F / (float)Minecraft.getInstance().getWindow().getScreenHeight() * height;
         float sxx = -1.0F + x * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth();
         float sxxx = 1.0F - y * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenHeight() - sx;
         Vector4f sxxxx = ColorUtils.normalizedArgb(colors.x);
         Vector4f sxxxxx = ColorUtils.normalizedArgb(colors.y);
         Vector4f sxxxxxx = ColorUtils.normalizedArgb(colors.z);
         Vector4f sxxxxxxx = ColorUtils.normalizedArgb(colors.w);
         sxxxx.w = sxxxx.w * (GuiRenderContext.getOpacity() / 255.0F);
         sxxxxx.w = sxxxxx.w * (GuiRenderContext.getOpacity() / 255.0F);
         sxxxxxx.w = sxxxxxx.w * (GuiRenderContext.getOpacity() / 255.0F);
         sxxxxxxx.w = sxxxxxxx.w * (GuiRenderContext.getOpacity() / 255.0F);
         int sxxxxxxxx = Math.round(Math.clamp(width, 0.0F, 32767.0F));
         int sxxxxxxxxx = Math.round(Math.clamp(height, 0.0F, 32767.0F));
         int sxxxxxxxxxx = this.packRadii(radii.x, radii.y);
         int sxxxxxxxxxxx = this.packRadii(radii.z, radii.w);
         this.vertices
            .addVertex(GuiRenderContext.getMatrix(), sxx, sxxx, 0.0F)
            .setUv(value, (float)instruction)
            .setColor(sxxxx.x, sxxxx.y, sxxxx.z, sxxxx.w)
            .setUv1(sxxxxxxxxxx, sxxxxxxxxxxx)
            .setUv2(sxxxxxxxxx, sxxxxxxxx);
         this.vertices
            .addVertex(GuiRenderContext.getMatrix(), sxx + var9, sxxx, 0.0F)
            .setUv(value, (float)instruction)
            .setColor(sxxxxx.x, sxxxxx.y, sxxxxx.z, sxxxxx.w)
            .setUv1(sxxxxxxxxxx, sxxxxxxxxxxx)
            .setUv2(sxxxxxxxxx, sxxxxxxxx);
         this.vertices
            .addVertex(GuiRenderContext.getMatrix(), sxx + var9, sxxx + sx, 0.0F)
            .setUv(value, (float)instruction)
            .setColor(sxxxxxx.x, sxxxxxx.y, sxxxxxx.z, sxxxxxx.w)
            .setUv1(sxxxxxxxxxx, sxxxxxxxxxxx)
            .setUv2(sxxxxxxxxx, sxxxxxxxx);
         this.vertices
            .addVertex(GuiRenderContext.getMatrix(), sxx, sxxx + sx, 0.0F)
            .setUv(value, (float)instruction)
            .setColor(sxxxxxxx.x, sxxxxxxx.y, sxxxxxxx.z, sxxxxxxx.w)
            .setUv1(sxxxxxxxxxx, sxxxxxxxxxxx)
            .setUv2(sxxxxxxxxx, sxxxxxxxx);
      }
   }

   private float drawTextRun(
      SdfFont font, BufferBuilder vertices, String text, float x, float y, float size, int samplerIndex, int argb, float fadeStart, float fadeEnd
   ) {
      if (text.isEmpty()) {
         return x;
      } else {
         if (Float.isFinite(fadeStart) && Float.isFinite(fadeEnd)) {
            font.getRenderer()
               .renderFaded(vertices, text, size, font.getRenderer().getAtlas().getDistanceRange(), samplerIndex, 0.0F, x, y, argb, fadeStart, fadeEnd);
         } else {
            font.getRenderer().render(vertices, text, size, font.getRenderer().getAtlas().getDistanceRange(), samplerIndex, 0.0F, x, y, argb);
         }

         return x + font.getRenderer().getWidth(text, size, 0.0F, 1.0F);
      }
   }

   public void drawItemTexture(float x, float y, float width, float height, Vector4f radii, Vector4i colors, ItemStack stack, BatchedItemAtlas.Handle cache) {
      if (!(width <= 0.0F) && !(height <= 0.0F) && !(GuiRenderContext.getOpacity() <= 0.0F) && (colors.x | colors.y | colors.z | colors.w) >>> 24 != 0) {
         BatchedItemAtlas.Region var9 = cache == null ? this.itemAtlas.get(stack) : this.itemAtlas.get(stack, cache);
         if (var9 != null) {
            GpuTextureView var10 = this.itemAtlas.getColorView();
            float var11 = 0.5F / (float)var10.getWidth(0);
            float var12 = 0.5F / (float)var10.getHeight(0);
            Vector4f var13 = new Vector4f(
               var9.u0() + var11, var9.vTop() - var12, var9.u1() - var9.u0() - var11 * 2.0F, var9.vBottom() - var9.vTop() + var12 * 2.0F
            );
            this.drawTextureQuad(x, y, width, height, radii, var13, colors, var10, true, FilterMode.LINEAR);
         }
      }
   }

   private RenderPipeline createPipeline(String label, BlendFunction blend) {
      return RenderPipelineBuilder.create()
         .withLocation(label)
         .withVertexShader(ResourceIdentifiers.core(З5O))
         .withFragmentShader(ResourceIdentifiers.core(З5Т))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withVertexFormat(this.format, PrimitiveTopology.QUADS)
         .withBlend(blend)
         .withSampler(З5Ч)
         .withSampler(З5в)
         .withSampler(З5ж)
         .withSampler(З5щ)
         .withSampler(З57)
         .withSampler(З5l)
         .withSampler(З5о)
         .withSampler(З5Ъ)
         .withSampler(З5й)
         .withSampler(З5Я)
         .withSampler(З5Ц)
         .withCull(false)
         .build();
   }

   public void endBatch(SdfFont... fonts) {
      if (this.batchDepth > 0) {
         this.batchDepth--;
      }

      if (this.batchDepth <= 0) {
         this.flush(this.getSamplerFonts());
         this.fontSamplers.clear();
      }
   }

   public void finish() {
      try {
         if (this.vertices.vertices > 0) {
            this.flush(this.getSamplerFonts());
         }
      } finally {
         this.batchDepth = 0;
         this.refreshBlur = false;
         this.reuseBlur = false;
         this.blurSnapshotReady = false;
         this.fontSamplers.clear();
         this.fallbackTexture = null;
         this.textureViews.clear();
         this.textureFilters.clear();
         this.pipeline = this.normalPipeline;
         if (this.vertices.vertices > 0) {
            this.discardVertices();
         }
      }
   }

   public void drawText(SdfFont font, Component component, float x, float y, int size, int argb) {
      this.drawTextFaded(font, component, x, y, size, argb, Float.NaN, Float.NaN);
   }

   private BufferBuilder beginVertices() {
      return this.buffer.begin(PrimitiveTopology.QUADS, this.format);
   }

   public void setLightningBlend(boolean enabled) {
      RenderPipeline var2 = enabled ? this.lightningPipeline : this.normalPipeline;
      if (this.pipeline != var2) {
         if (this.vertices.vertices > 0) {
            this.flush(this.getSamplerFonts());
         }

         this.pipeline = var2;
      }
   }

   public void drawFlippedTextureNearest(float x, float y, float width, float height, Vector4f radii, Vector4f uvRect, Vector4i colors, GpuTextureView texture) {
      this.drawTextureQuad(x, y, width, height, radii, uvRect, colors, texture, true, FilterMode.NEAREST);
   }

   public GuiBatchRenderer() {
      this.format = VertexFormat.builder(0)
         .addAttribute(З5т, GpuFormat.RGB32_FLOAT)
         .addAttribute(З5А, GpuFormat.RGBA8_UNORM)
         .addAttribute(З5г, GpuFormat.RG32_FLOAT)
         .addAttribute(З5Ж, GpuFormat.RG16_SINT)
         .addAttribute(З5Э, GpuFormat.RG16_SINT)
         .build();
      this.normalPipeline = this.createPipeline(З5Й, BlendFunction.TRANSLUCENT);
      this.lightningPipeline = this.createPipeline(З5Ф, BlendFunction.LIGHTNING);
      this.pipeline = this.normalPipeline;
      this.textureAtlas = new AsyncDynamicTextureAtlas(Identifier.fromNamespaceAndPath(З5Ю, З5ъ), 4096);
      this.itemAtlas = new BatchedItemAtlas();
      this.blurTarget = Suppliers.memoize(() -> new TextureTarget(З50, 1920, 1024, false, GpuFormat.RGBA8_UNORM));
      this.mainRenderTarget = MC.gameRenderer.mainRenderTarget();
      this.textureViews = new ArrayList<>();
      this.textureFilters = new ArrayList<>();
      this.buffer = new ManagedVertexBuffer(2097152);
      this.vertices = this.buffer.begin(PrimitiveTopology.QUADS, this.format);
   }

   public void drawItemTexture(float x, float y, float width, float height, Vector4f radii, Vector4i colors, ItemStack stack) {
      this.drawItemTexture(x, y, width, height, radii, colors, stack, null);
   }

   public void beginBatch(SdfFont... fonts) {
      if (this.batchDepth <= 0) {
         this.batchDepth = 1;
         this.blurSnapshotReady = false;
         this.fontSamplers.clear();
         this.itemAtlas.beginFrame();

         for (SdfFont var13 : fonts) {
            this.fontSamplers.putIfAbsent(var13, this.fontSamplers.size());
         }
      } else {
         this.batchDepth++;
         boolean var2 = false;

         for (SdfFont var6 : fonts) {
            if (!this.fontSamplers.containsKey(var6)) {
               var2 = true;
               break;
            }
         }

         if (var2 && (!this.textureViews.isEmpty() || this.fallbackTexture != null)) {
            this.flush(this.getSamplerFonts());
         }

         for (SdfFont var14 : fonts) {
            this.fontSamplers.putIfAbsent(var14, this.fontSamplers.size());
         }
      }
   }

   public void drawAtlasItem(float x, float y, float width, float height, Vector4f radii, Vector4i colors, ItemStack stack, BatchedItemAtlas.Handle cache) {
      if (!(width <= 0.0F) && !(height <= 0.0F) && !(GuiRenderContext.getOpacity() <= 0.0F) && (colors.x | colors.y | colors.z | colors.w) >>> 24 != 0) {
         BatchedItemAtlas.Region var9 = this.itemAtlas.get(stack, cache);
         if (var9 != null) {
            this.drawItemRegion(x, y, width, height, radii, colors, var9);
         }
      }
   }

   private void drawTextureQuad(
      float x, float y, float width, float height, Vector4f radii, Vector4f uvRect, Vector4i colors, GpuTextureView texture, boolean flipV, FilterMode filter
   ) {
      if (texture != null && !(width <= 0.0F) && !(height <= 0.0F) && !(GuiRenderContext.getOpacity() <= 0.0F) && colors.x >>> 24 != 0) {
         int var11 = -1;
         int var12 = Math.max(0, 7 - this.fontSamplers.size());
         if (var12 <= 0) {
            if (this.fallbackTexture != null && this.fallbackTexture != texture) {
               this.flush(this.getSamplerFonts());
            }

            this.fallbackTexture = texture;
         } else {
            for (int var13 = 0; var13 < this.textureViews.size(); var13++) {
               if (this.textureViews.get(var13) == texture) {
                  var11 = this.fontSamplers.size() + var13;
                  break;
               }
            }

            if (var11 < 0) {
               if (this.textureViews.size() >= var12) {
                  this.flush(this.getSamplerFonts());
               }

               this.textureViews.add(texture);
               this.textureFilters.add(filter);
               var11 = this.fontSamplers.size() + this.textureViews.size() - 1;
            }
         }

         float var29 = 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth() * width;
         float var14 = 2.0F / (float)Minecraft.getInstance().getWindow().getScreenHeight() * height;
         float var15 = -1.0F + x * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth();
         float var16 = 1.0F - y * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenHeight() - var14;
         Vector4f var17 = ColorUtils.normalizedArgb(colors.x);
         var17.w = var17.w * (GuiRenderContext.getOpacity() / 255.0F);
         int var18 = Math.round(Math.clamp(width, 0.0F, 32767.0F));
         int var19 = Math.round(Math.clamp(height, 0.0F, 32767.0F));
         int var20 = this.packRadii(radii.x, radii.y);
         int var21 = this.packRadii(radii.z, radii.w);
         float var22 = var11 < 0 ? 4.0F : 20.0F + (float)var11 * 2.0F;
         float var23 = uvRect.x;
         float var24 = uvRect.y;
         float var25 = var23 + uvRect.z;
         float var26 = var24 + uvRect.w;
         float var27 = flipV ? var26 : var24;
         float var28 = flipV ? var24 : var26;
         this.vertices
            .addVertex(GuiRenderContext.getMatrix(), var15, var16, 0.0F)
            .setUv(var22 + var23, 4.0F + var27)
            .setColor(var17.x, var17.y, var17.z, var17.w)
            .setUv1(var20, var21)
            .setUv2(var19, var18);
         this.vertices
            .addVertex(GuiRenderContext.getMatrix(), var15 + var29, var16, 0.0F)
            .setUv(var22 + var25, 4.0F + var27)
            .setColor(var17.x, var17.y, var17.z, var17.w)
            .setUv1(var20, var21)
            .setUv2(var19, var18);
         this.vertices
            .addVertex(GuiRenderContext.getMatrix(), var15 + var29, var16 + var14, 0.0F)
            .setUv(var22 + var25, 4.0F + var28)
            .setColor(var17.x, var17.y, var17.z, var17.w)
            .setUv1(var20, var21)
            .setUv2(var19, var18);
         this.vertices
            .addVertex(GuiRenderContext.getMatrix(), var15, var16 + var14, 0.0F)
            .setUv(var22 + var23, 4.0F + var28)
            .setColor(var17.x, var17.y, var17.z, var17.w)
            .setUv1(var20, var21)
            .setUv2(var19, var18);
      }
   }

   public void drawShaderQuad(float x, float y, float width, float height, float value, int instruction, float radius, int argb) {
      this.drawShaderQuad(x, y, width, height, value, instruction, new Vector4f(radius), argb);
   }

   public void drawFlippedTexture(float x, float y, float width, float height, Vector4f radii, Vector4f uvRect, Vector4i colors, GpuTextureView texture) {
      this.drawTextureQuad(x, y, width, height, radii, uvRect, colors, texture, true, FilterMode.LINEAR);
   }

   private int packRadii(float first, float second) {
      int var3 = Math.clamp((long)Math.round(first), 0, 255);
      int var4 = Math.clamp((long)Math.round(second), 0, 255);
      return var3 & 0xFF | (var4 & 0xFF) << 8;
   }

   private void discardVertices() {
      MeshData var1 = this.vertices.build();
      if (var1 != null) {
         var1.close();
      }

      this.vertices = this.beginVertices();
   }

   public void drawTexture(float x, float y, float width, float height, Vector4f radii, Vector4i colors, GpuTextureView texture) {
      this.drawTextureQuad(x, y, width, height, radii, new Vector4f(0.0F, 0.0F, 1.0F, 1.0F), colors, texture, false, FilterMode.LINEAR);
   }

   private int withAlpha(int rgb, int alpha) {
      return alpha << 24 | rgb & 16777215;
   }

   private float drawFormattedTextRun(
      SdfFont font,
      BufferBuilder vertices,
      String text,
      float x,
      float y,
      float size,
      int samplerIndex,
      int baseColor,
      int alpha,
      float fadeStart,
      float fadeEnd
   ) {
      int var12 = baseColor;
      int var13 = 0;

      for (int var14 = 0; var14 < text.length() - 1; var14++) {
         if (text.charAt(var14) == 167) {
            if (var13 < var14) {
               x = this.drawTextRun(font, vertices, text.substring(var13, var14), x, y, size, samplerIndex, var12, fadeStart, fadeEnd);
            }

            ChatFormatting var15 = ChatFormatting.getByCode(Character.toLowerCase(text.charAt(var14 + 1)));
            if (var15 != null) {
               if (TextColor.fromLegacyFormat(var15) != null) {
                  Integer var16 = TextColor.fromLegacyFormat(var15).getValue();
                  if (var16 != null) {
                     var12 = this.withAlpha(var16, alpha);
                  }
               } else if (var15 == ChatFormatting.RESET) {
                  var12 = baseColor;
               }
            }

            var13 = ++var14 + 1;
         }
      }

      if (var13 < text.length()) {
         x = this.drawTextRun(font, vertices, var13 == 0 ? text : text.substring(var13), x, y, size, samplerIndex, var12, fadeStart, fadeEnd);
      }

      return x;
   }

   public void drawAtlasTexture(float x, float y, float width, float height, Vector4f radii, Vector4f uvRect, Vector4i colors, Identifier id) {
      if (!(width <= 0.0F) && !(height <= 0.0F) && !(GuiRenderContext.getOpacity() <= 0.0F) && (colors.x | colors.y | colors.z | colors.w) >>> 24 != 0) {
         AsyncDynamicTextureAtlas.Region var9 = this.textureAtlas.getOrRequest(id);
         if (var9 != null) {
            float var10 = 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth() * width;
            float var11 = 2.0F / (float)Minecraft.getInstance().getWindow().getScreenHeight() * height;
            float var12 = -1.0F + x * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth();
            float var13 = 1.0F - y * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenHeight() - var11;
            Vector4f var14 = ColorUtils.normalizedArgb(colors.x);
            Vector4f var15 = ColorUtils.normalizedArgb(colors.y);
            Vector4f var16 = ColorUtils.normalizedArgb(colors.z);
            Vector4f var17 = ColorUtils.normalizedArgb(colors.w);
            var14.w = var14.w * (GuiRenderContext.getOpacity() / 255.0F);
            var15.w = var15.w * (GuiRenderContext.getOpacity() / 255.0F);
            var16.w = var16.w * (GuiRenderContext.getOpacity() / 255.0F);
            var17.w = var17.w * (GuiRenderContext.getOpacity() / 255.0F);
            int var18 = Math.round(Math.clamp(width, 0.0F, 32767.0F));
            int var19 = Math.round(Math.clamp(height, 0.0F, 32767.0F));
            int var20 = this.packRadii(radii.x, radii.y);
            int var21 = this.packRadii(radii.z, radii.w);
            float var22 = var9.u1() - var9.u0();
            float var23 = var9.v1() - var9.v0();
            float var24 = var9.u0() + uvRect.x * var22;
            float var25 = var9.v0() + uvRect.y * var23;
            float var26 = var24 + uvRect.z * var22;
            float var27 = var25 + uvRect.w * var23;
            this.vertices
               .addVertex(GuiRenderContext.getMatrix(), var12, var13, 0.0F)
               .setUv(2.0F + var24, 2.0F + var27)
               .setColor(var14.x, var14.y, var14.z, var14.w)
               .setUv1(var20, var21)
               .setUv2(var19, var18);
            this.vertices
               .addVertex(GuiRenderContext.getMatrix(), var12 + var10, var13, 0.0F)
               .setUv(2.0F + var26, 2.0F + var27)
               .setColor(var15.x, var15.y, var15.z, var15.w)
               .setUv1(var20, var21)
               .setUv2(var19, var18);
            this.vertices
               .addVertex(GuiRenderContext.getMatrix(), var12 + var10, var13 + var11, 0.0F)
               .setUv(2.0F + var26, 2.0F + var25)
               .setColor(var16.x, var16.y, var16.z, var16.w)
               .setUv1(var20, var21)
               .setUv2(var19, var18);
            this.vertices
               .addVertex(GuiRenderContext.getMatrix(), var12, var13 + var11, 0.0F)
               .setUv(2.0F + var24, 2.0F + var25)
               .setColor(var17.x, var17.y, var17.z, var17.w)
               .setUv1(var20, var21)
               .setUv2(var19, var18);
         }
      }
   }

   public void drawAtlasItem(float x, float y, float width, float height, Vector4f radii, Vector4i colors, ItemStack stack) {
      if (!(width <= 0.0F) && !(height <= 0.0F) && !(GuiRenderContext.getOpacity() <= 0.0F) && (colors.x | colors.y | colors.z | colors.w) >>> 24 != 0) {
         BatchedItemAtlas.Region var8 = this.itemAtlas.get(stack);
         if (var8 != null) {
            this.drawItemRegion(x, y, width, height, radii, colors, var8);
         }
      }
   }

   private void drawItemRegion(float x, float y, float width, float height, Vector4f radii, Vector4i colors, BatchedItemAtlas.Region region) {
      float var8 = (float)Minecraft.getInstance().getWindow().getScreenWidth();
      float var9 = (float)Minecraft.getInstance().getWindow().getScreenHeight();
      float var10 = 2.0F * width / var8;
      float var11 = 2.0F * height / var9;
      float var12 = -1.0F + x * 2.0F / var8;
      float var13 = 1.0F - y * 2.0F / var9 - var11;
      Vector4f var14 = ColorUtils.normalizedArgb(colors.x);
      Vector4f var15 = ColorUtils.normalizedArgb(colors.y);
      Vector4f var16 = ColorUtils.normalizedArgb(colors.z);
      Vector4f var17 = ColorUtils.normalizedArgb(colors.w);
      float var18 = GuiRenderContext.getOpacity() / 255.0F;
      var14.w *= var18;
      var15.w *= var18;
      var16.w *= var18;
      var17.w *= var18;
      int var19 = Math.round(Math.clamp(width, 0.0F, 32767.0F));
      int var20 = Math.round(Math.clamp(height, 0.0F, 32767.0F));
      int var21 = this.packRadii(radii.x, radii.y);
      int var22 = this.packRadii(radii.z, radii.w);
      float var23 = 30.0F;
      float var24 = region.u0();
      float var25 = region.u1();
      float var26 = region.vTop();
      float var27 = region.vBottom();
      this.vertices
         .addVertex(GuiRenderContext.getMatrix(), var12, var13, 0.0F)
         .setUv(var23 + var24, var23 + var27)
         .setColor(var14.x, var14.y, var14.z, var14.w)
         .setUv1(var21, var22)
         .setUv2(var20, var19);
      this.vertices
         .addVertex(GuiRenderContext.getMatrix(), var12 + var10, var13, 0.0F)
         .setUv(var23 + var25, var23 + var27)
         .setColor(var15.x, var15.y, var15.z, var15.w)
         .setUv1(var21, var22)
         .setUv2(var20, var19);
      this.vertices
         .addVertex(GuiRenderContext.getMatrix(), var12 + var10, var13 + var11, 0.0F)
         .setUv(var23 + var25, var23 + var26)
         .setColor(var16.x, var16.y, var16.z, var16.w)
         .setUv1(var21, var22)
         .setUv2(var20, var19);
      this.vertices
         .addVertex(GuiRenderContext.getMatrix(), var12, var13 + var11, 0.0F)
         .setUv(var23 + var24, var23 + var26)
         .setColor(var17.x, var17.y, var17.z, var17.w)
         .setUv1(var21, var22)
         .setUv2(var20, var19);
   }

   public void drawText(SdfFont font, String text, float x, float y, int size, int argb) {
      Integer var7 = this.fontSamplers.get(font);
      if (var7 != null) {
         font.getRenderer()
            .render(
               this.vertices,
               text,
               (float)size,
               font.getRenderer().getAtlas().getDistanceRange(),
               var7,
               0.0F,
               x,
               y + font.getRenderer().getMetrics().getBaselineOffset() * (float)size,
               argb
            );
      }
   }

   private SdfFont[] getSamplerFonts() {
      if (this.samplerFonts.length != this.fontSamplers.size()) {
         this.samplerFonts = new SdfFont[this.fontSamplers.size()];
      }

      for (Entry<SdfFont, Integer> var2 : this.fontSamplers.entrySet()) {
         this.samplerFonts[var2.getValue()] = var2.getKey();
      }

      return this.samplerFonts;
   }

   public void reset() {
      this.batchDepth = 0;
      this.renderTarget = null;
      this.refreshBlur = false;
      this.reuseBlur = false;
      this.blurSnapshotReady = false;
      this.fontSamplers.clear();
      this.fallbackTexture = null;
      this.textureViews.clear();
      this.textureFilters.clear();
      this.pipeline = this.normalPipeline;
      if (this.vertices.vertices > 0) {
         this.discardVertices();
      }
   }

   public void drawTextFaded(SdfFont font, Component component, float x, float y, int size, int argb, float maxWidth, float fadeWidth) {
      Integer var9 = this.fontSamplers.get(font);
      if (var9 != null) {
         float var10 = y + font.getRenderer().getMetrics().getBaselineOffset() * (float)size;
         float[] var11 = new float[]{x};
         int var12 = argb >>> 24;
         float var13 = x + maxWidth;
         float var14 = Math.max(x, var13 - fadeWidth);
         component.visit((var10xx, var11xx) -> {
            if (!var11xx.isEmpty()) {
               int var12x = var10xx.getColor() == null ? argb : this.withAlpha(var10xx.getColor().getValue(), var12);
               var11[0] = this.drawFormattedTextRun(font, this.vertices, var11xx, var11[0], var10, (float)size, var9, var12x, var12, var14, var13);
            }

            return Optional.empty();
         }, Style.EMPTY);
      }
   }

   public void drawShaderQuad(float x, float y, float width, float height, float value, int instruction, Vector4f radii, int argb) {
      this.drawShaderQuad(x, y, width, height, value, instruction, radii, new Vector4i(argb));
   }

   public void setRenderTarget(RenderTarget target) {
      if (this.renderTarget != target) {
         this.flush(this.getSamplerFonts());
         this.renderTarget = target;
      }
   }

   // [+] Submit queued draws in sampler order before an immediate backdrop pass.
   void flushPending() {
      this.flush(this.getSamplerFonts());
   }

   public void flush(SdfFont... fonts) {
      if (this.vertices.vertices > 0) {
         this.itemAtlas.renderPending();
         this.textureAtlas.uploadPending(4);
         CommandEncoder var2 = RenderSystem.getDevice().createCommandEncoder();
         GpuTextureView var3 = this.textureAtlas.getTexture().getTextureView();
         if (this.refreshBlur || this.reuseBlur) {
            TextureTarget var4 = this.blurTarget.get();
            if (var4.width != this.mainRenderTarget.width || var4.height != this.mainRenderTarget.height) {
               var4.resize(this.mainRenderTarget.width, this.mainRenderTarget.height);
               this.blurSnapshotReady = false;
            }

            if (this.refreshBlur || !this.blurSnapshotReady) {
               var2.copyTextureToTexture(
                  this.mainRenderTarget.getColorTexture(), var4.getColorTexture(), 0, 0, 0, 0, 0, this.mainRenderTarget.width, this.mainRenderTarget.height
               );
               this.blurSnapshotReady = true;
            }

            var3 = var4.getColorTextureView();
         }

         RenderTarget var14 = this.renderTarget == null ? MC.gameRenderer.mainRenderTarget() : this.renderTarget;
         RenderPass var5 = var2.createRenderPass(() -> З5_, var14.getColorTextureView(), Optional.empty());
         RenderSystem.bindDefaultUniforms(var5);
         int var6 = 0;

         for (SdfFont var10 : fonts) {
            var5.bindTexture("Sampler" + var6, var10.getRenderer().getTexture().getTextureView(), var10.getRenderer().getTexture().getSampler());
            var6++;
         }

         for (int var15 = 0; var15 < this.textureViews.size(); var15++) {
            var5.bindTexture("Sampler" + var6, this.textureViews.get(var15), RenderSystem.getSamplerCache().getClampToEdge(this.textureFilters.get(var15)));
            var6++;
         }

         while (var6 < 7) {
            var5.bindTexture("Sampler" + var6, this.textureAtlas.getTexture().getTextureView(), this.textureAtlas.getTexture().getSampler());
            var6++;
         }

         var5.bindTexture(З53, var3, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         var5.bindTexture(З5衣, this.textureAtlas.getTexture().getTextureView(), this.textureAtlas.getTexture().getSampler());
         var5.bindTexture(
            З5Х,
            this.fallbackTexture == null ? this.textureAtlas.getTexture().getTextureView() : this.fallbackTexture,
            RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
         );
         var5.bindTexture(З51, this.itemAtlas.getColorView(), RenderSystem.getSamplerCache().getRepeat(FilterMode.NEAREST));

         try {
            this.drawMesh(this.vertices, var5, this.pipeline);
         } finally {
            this.vertices = this.beginVertices();
            this.refreshBlur = false;
            this.reuseBlur = false;
            this.fallbackTexture = null;
            this.textureViews.clear();
            this.textureFilters.clear();
         }
      }
   }
}

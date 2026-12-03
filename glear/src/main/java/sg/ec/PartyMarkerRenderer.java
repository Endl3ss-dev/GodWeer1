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
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public final class PartyMarkerRenderer implements MinecraftAccess {
   private final LinkedHashMap<UUID, PartyMarkerRenderer.MarkerState> ф = new LinkedHashMap<>();
   private final Matrix4f й = new Matrix4f();
   private final Matrix4f Я = new Matrix4f();
   private final Vector4f р = new Vector4f();
   private final Vector4f Г = new Vector4f();
   private final Vector3f л = new Vector3f();
   private final RenderPipeline Зт;
   private final RenderPipeline ЗА;
   private GpuBuffer ь;
   private GpuBuffer и;
   private int Шс;
   private int Шх;
   private ClientLevel field_36;
   private long сl;
   private static final String 必ап = new String("dimasik/party_marker");
   private static final String 必аЫ = new String("party_marker");
   private static final String 必а诶 = new String("party_marker");
   private static final String 必аБ = new String("dimasik/party_marker_label");
   private static final String 必а西 = new String("party_marker_label");
   private static final String 必аК = new String("party_marker_label");
   private static final float 必а弟 = 0.016666668F;
   private static final float 必аО = 1.0E9F;
   private static final float 必аВ = 0.1F;
   private static final float 必аЬ = 16.0F;
   private static final float 必аУ = 1.8F;
   private static final float 必аб = 0.5F;
   private static final float 必аС = 7.5E8F;
   private static final float 必ад = 0.65F;
   private static final float 必аИ = 0.58F;
   private static final float 必а9 = 0.42F;
   private static final float 必ак = 300.0F;
   private static final float 必а3 = 0.003F;
   private static final float 必а衣 = 1.5F;
   private static final float 必аХ = 0.025F;
   private static final float 必а1 = 1.5F;
   private static final float 必ан = 12.0F;
   private static final float 必а_ = 0.7F;
   private static final float 必а0 = 0.004F;
   private static final float 必ау = 0.7F;
   private static final float 必аI = 4.0F;
   private static final float 必аы = 0.008F;
   private static final float 必аш = 0.1F;
   private static final float 必ац = 0.12F;
   private static final float 必сЕ = 3.0F;
   private static final float 必сЗ = 0.575F;
   private static final float 必сН = 1.65F;
   private static final float 必сЩ = 1.09F;
   private static final float 必са = 0.575F;
   private static final float 必сс = 0.5F;
   private static final float 必сх = 0.001F;
   private static final double 必с必 = 1.0E9;
   private static final double 必сП = Math.PI;
   private static final double 必сф = 2.0;
   private static final double 必сл = 3.2;
   private static final float 必сД = 0.01F;
   private static final float 必сШ = -1.0F;
   private static final float 必сР = 0.5F;
   private static final float 必сз = 0.5F;
   private static final float 必ср = 0.5F;
   private static final float 必сГ = 32.0F;
   private static final float 必ст = 0.5F;
   private static final float 必сА = 32.0F;
   private static final float 必сг = 0.5F;
   private static final float 必сЖ = 0.001F;
   private static final float 必сЭ = 0.5F;
   private static final float 必сЙ = 0.001F;
   private static final float 必сФ = (float) (Math.PI / 2);
   private static final float 必сЮ = 0.5F;
   private static final float 必съ = 0.5F;
   private static final float 必сЛ = 0.9F;
   private static final float 必сO = 0.16F;
   private static final float 必сТ = 80.0F;
   private static final long 必сЧ = 2147483647L;
   private static final float 必св = 0.003F;
   private static final double 必сж = 1.0E9;
   private static final double 必сщ = Math.PI;
   private static final double 必с7 = 2.0;
   private static final double 必сl = 3.2;
   private static final float 必со = 0.055F;
   private static final float 必сЪ = 0.035F;
   private static final float 必сй = 0.06F;
   private static final float 必сЯ = 0.09F;
   private static final double 必сЦ = 0.55;
   private static final double 必с4 = 0.55;
   private static final float 必ся = 0.65F;
   private static final float 必с5 = 0.006F;
   private static final double 必сэ = Math.PI;
   private static final float 必с2 = 0.32F;
   private static final float 必с6 = 0.5F;
   private static final float 必с8 = 0.5F;
   private static final float 必сю = 0.68F;
   private static final float 必см = 0.1F;
   private static final long 必сь = 200000000L;
   private static final float 必си = 0.003F;
   private static final float 必се = 30.0F;
   private static final String 必сМ = new String("minecraft:player");
   private static final float 必сч = 32.0F;
   private static final float 必сп = 0.5F;
   private static final float 必сЫ = 12.0F;
   private static final float 必с诶 = 12.0F;
   private static final float 必сБ = 12.0F;
   private static final float 必с西 = 6.0F;
   private static final float 必сК = 16.0F;
   private static final float 必с弟 = 16.0F;
   private static final float 必сО = 12.0F;
   private static final float 必сВ = 16.0F;
   private static final float 必сЬ = 12.0F;
   private static final float 必сУ = 16.0F;
   private static final float 必сб = 16.0F;
   private static final float 必сС = 0.5F;
   private static final float 必сд = 16.0F;
   private static final float 必сИ = -1.0F;
   private static final float 必с9 = 0.5F;
   private static final float 必ск = 32.0F;
   private static final float 必с3 = 12.0F;
   private static final float 必с衣 = 5.0F;
   private static final float 必сХ = 4.0F;
   private static final float 必с1 = 9.0F;
   private static final float 必сн = 10.0F;
   private static final float 必с_ = 9.5F;
   private static final float 必с0 = -1.0F;
   private static final float 必су = 10.0F;
   private static final float 必сI = 10.0F;
   private static final float 必сы = 20.0F;
   private static final float 必сш = 20.0F;
   private static final float 必сц = 0.88F;
   private static final float 必хЕ = 0.12F;
   private static final float 必хЗ = 24.0F;
   private static final float 必хН = 24.0F;
   private static final float 必хЩ = 5.0F;
   private static final float 必ха = 0.125F;
   private static final float 必хс = 24.0F;
   private static final float 必хх = 24.0F;
   private static final float 必х必 = 5.0F;
   private static final float 必хП = 0.625F;
   private static final float 必хф = 0.125F;
   private static final float 必хл = 0.125F;
   private static final float 必хД = 0.125F;
   private static final float 必хШ = -1.0F;
   private static final float 必хР = 0.5F;
   private static final float 必хз = 0.5F;
   private static final float 必хр = 1.0E-4F;
   private static final float 必хГ = 1.0E-4F;
   private static final float 必хт = 0.9999F;
   private static final float 必хА = 0.9999F;
   private static final int 必хг = 16777215;
   private static final float 必хЖ = 3.0F;
   private static final float 必хЭ = 0.05F;
   private static final String 必хЙ = new String("party-markers");
   private static final String 必хФ = new String("party-labels");
   private static final String 必хЮ = new String("party-markers");

   private void в(PartyMarkerRenderer.MarkerState var1, float var2, float var3) {
      PartyMarker var4 = var1.З.getMarker();
      if (var1.O instanceof AbstractClientPlayer sx) {
         var1.Ер = sx.getSkin().body().texturePath();
      } else if (MC.getConnection() != null) {
         PlayerInfo sx = MC.getConnection().getPlayerInfo(var4.entityUuid());
         if (sx != null) {
            var1.Ер = sx.getSkin().body().texturePath();
         }
      }

      Identifier sx = var1.Ер != null ? var1.Ер : DefaultPlayerSkin.get(var4.entityUuid()).body().texturePath();
      GpuTextureView sxx = MC.getTextureManager().getTexture(sx).getTextureView();
      GuiDrawing.drawFlippedTextureNearest(var2, var3, 24.0F, 24.0F, new Vector4f(5.0F), new Vector4f(0.125F), new Vector4i(-1), sxx);
      GuiDrawing.drawFlippedTextureNearest(var2, var3, 24.0F, 24.0F, new Vector4f(5.0F), new Vector4f(0.625F, 0.125F, 0.125F, 0.125F), new Vector4i(-1), sxx);
   }

   private static boolean ч(Vector4f var0) {
      return var0.w > 0.05F && Math.abs(var0.x) <= var0.w && Math.abs(var0.y) <= var0.w && var0.z <= var0.w;
   }

   private static boolean в(Matrix4f var0, float var1, float var2, float var3, float var4, float var5) {
      return !в(var0.m03() + var0.m00(), var0.m13() + var0.m10(), var0.m23() + var0.m20(), var0.m33() + var0.m30(), var1, var2, var3, var4, var5)
         && !в(var0.m03() - var0.m00(), var0.m13() - var0.m10(), var0.m23() - var0.m20(), var0.m33() - var0.m30(), var1, var2, var3, var4, var5)
         && !в(var0.m03() + var0.m01(), var0.m13() + var0.m11(), var0.m23() + var0.m21(), var0.m33() + var0.m31(), var1, var2, var3, var4, var5)
         && !в(var0.m03() - var0.m01(), var0.m13() - var0.m11(), var0.m23() - var0.m21(), var0.m33() - var0.m31(), var1, var2, var3, var4, var5)
         && !в(var0.m03() - var0.m02(), var0.m13() - var0.m12(), var0.m23() - var0.m22(), var0.m33() - var0.m32(), var1, var2, var3, var4, var5);
   }

   private static void в(
      BufferBuilder var0,
      Matrix4f var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      int var11,
      int var12
   ) {
      var0.addVertex(var1, var2 - var5 - var8, var3 - var6 - var9, var4 - var7 - var10).setUv((float)var11 + 1.0E-4F, 0.0F).setColor(var12);
      var0.addVertex(var1, var2 - var5 + var8, var3 - var6 + var9, var4 - var7 + var10).setUv((float)var11 + 1.0E-4F, 1.0F).setColor(var12);
      var0.addVertex(var1, var2 + var5 + var8, var3 + var6 + var9, var4 + var7 + var10).setUv((float)var11 + 0.9999F, 1.0F).setColor(var12);
      var0.addVertex(var1, var2 + var5 - var8, var3 + var6 - var9, var4 + var7 - var10).setUv((float)var11 + 0.9999F, 0.0F).setColor(var12);
   }

   public PartyMarkerRenderer() {
      this.Зт = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(必ап)
         .withVertexShader(ResourceIdentifiers.core(必аЫ))
         .withFragmentShader(ResourceIdentifiers.core(必а诶))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.LIGHTNING)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build();
      this.ЗА = RenderPipelineBuilder.create()
         .withLocation(必аБ)
         .withVertexShader(ResourceIdentifiers.core(必а西))
         .withFragmentShader(ResourceIdentifiers.core(必аК))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build();
   }

   public void в(int var1, GuiGraphicsExtractor var2) {
      if (MC.level != null && MC.player != null && !this.ф.isEmpty() && !RainModule.г5() && System.nanoTime() - this.сl <= 200000000L && !MC.gui.hud.isHidden()
         )
       {
         int var3 = Math.max(1, MC.getWindow().getScreenWidth());
         int var4 = Math.max(1, MC.getWindow().getScreenHeight());
         Matrix4f var5 = GuiRenderContext.getMatrix();
         this.Я.set(var5);
         float var6 = GuiRenderContext.getOpacity();
         BufferBuilder var7 = null;
         GuiDrawing.beginBatch(SdfFonts.medium());

         try {
            for (PartyMarkerRenderer.MarkerState var9 : this.ф.values()) {
               if (!(var9.А必 < 0.003F)) {
                  float var10 = var9.Ах + var9.АР + 30.0F;
                  boolean var11 = var9.З.getMarker().entityUuid() != null;
                  if (!var11 || var9.ло) {
                     boolean var12 = var11 && 必сМ.equals(var9.З.getMarker().entityType());
                     if (var12) {
                        var10 += 32.0F;
                     }

                     float var13 = var9.Ал * HudScaleCoordinates.getScale();
                     float var14 = var10 * var13 * 0.5F;
                     float var15 = var11 ? var9.АП : Math.clamp(var9.АП, 12.0F + var14, Math.max(12.0F + var14, (float)var3 - var14 - 12.0F));
                     float var16 = var9.ло ? 6.0F * var13 : 16.0F;
                     float var17 = var11
                        ? var9.Аф
                        : Math.clamp(
                           var9.Аф - var16 - 16.0F * var13, 12.0F + 16.0F * var13, Math.max(12.0F + 16.0F * var13, (float)(var4 - 12) - 16.0F * var13)
                        );
                     float var18 = var15 - var10 * 0.5F;
                     float var19 = var17 - 16.0F;
                     float var20 = -1.0F + (var18 + var10 * 0.5F) * 2.0F / (float)var3;
                     float var21 = 1.0F - var17 * 2.0F / (float)var4;
                     var5.identity().translate(var20, var21, 0.0F).scale(var13, var13, 1.0F).translate(-var20, -var21, 0.0F);
                     GuiRenderContext.setOpacity(var6 * var9.А必);
                     GuiDrawing.drawThemedPanel(var18, var19, var10, 32.0F, 12.0F);
                     if (var12) {
                        this.в(var9, var18 + 5.0F, var19 + 4.0F);
                     }

                     GuiDrawing.drawText(
                        SdfFonts.medium(), var9.ъО, var18 + (float)(var12 ? 42 : 10), var19 + 9.0F, 14, ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT)
                     );
                     GuiDrawing.drawText(
                        SdfFonts.medium(), var9.ъВ, var18 + var10 - var9.АР - 10.0F, var19 + 9.5F, 13, ThemeEditor.Я(ThemeColorRole.WINDOW_SUR_TEXT)
                     );
                     if (!var11 && !var9.ло) {
                        if (var7 == null) {
                           var7 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
                        }

                        float var22 = -1.0F + var9.АП * 2.0F / (float)var3;
                        float var23 = 1.0F - var9.Аф * 2.0F / (float)var4;
                        float var24 = (float)var3 / (float)var4;
                        var5.identity()
                           .translate(var22, var23, 0.0F)
                           .scale(1.0F, var24, 1.0F)
                           .rotateZ(-var9.АД)
                           .scale(1.0F, 1.0F / var24, 1.0F)
                           .translate(-var22, -var23, 0.0F);
                        в(var7, var9.АП - 10.0F, var9.Аф - 10.0F + var9.АШ * 2.0F, 20.0F, 20.0F, 8, I(var1, var9.А必 * (0.88F + 0.12F * var9.АШ)));
                     }
                  }
               }
            }
         } finally {
            try {
               GuiDrawing.endBatch(SdfFonts.medium());
            } finally {
               var5.set(this.Я);
               GuiRenderContext.setOpacity(var6);
            }
         }

         if (var7 != null) {
            this.в(var7, true);
         }
      }
   }

   public void С1() {
      this.ф.clear();
      this.field_36 = null;
      this.сl = 0L;
      if (this.ь != null && !this.ь.isClosed()) {
         this.ь.close();
      }

      this.ь = null;
      this.Шс = 0;
      if (this.и != null && !this.и.isClosed()) {
         this.и.close();
      }

      this.и = null;
      this.Шх = 0;
   }

   private static int I(int var0, float var1) {
      return var0 & 16777215 | Math.round((float)(var0 >>> 24) * Math.clamp(var1, 0.0F, 1.0F)) << 24;
   }

   private static boolean в(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      return var0 * var4 + var1 * var5 + var2 * var6 + var3 + (Math.abs(var0) + Math.abs(var2)) * var7 + Math.abs(var1) * var8 < 0.0F;
   }

   private void в(BufferBuilder var1, boolean var2) {
      MeshData var3 = var1.build();
      if (var3 != null) {
         MeshData var4 = var3;

         try {
            int var5 = var3.vertexBuffer().remaining();
            GpuBuffer var6 = var2 ? this.и : this.ь;
            if (var6 == null || var6.isClosed() || (var2 ? this.Шх : this.Шс) < var5) {
               if (var6 != null && !var6.isClosed()) {
                  var6.close();
               }

               int var7 = Math.max(4096, Integer.highestOneBit(var5 - 1) << 1);
               var6 = RenderSystem.getDevice().createBuffer(() -> var2 ? 必хФ : 必хЮ, 40, (long)var7);
               if (var2) {
                  this.и = var6;
                  this.Шх = var7;
               } else {
                  this.ь = var6;
                  this.Шс = var7;
               }
            }

            CommandEncoder var19 = RenderSystem.getDevice().createCommandEncoder();
            var19.writeToBuffer(var6.slice(0L, (long)var5), var3.vertexBuffer());
            AutoStorageIndexBuffer var8 = RenderSystem.getSequentialBuffer(PrimitiveTopology.QUADS);
            int var9 = var3.drawState().indexCount();
            GpuBuffer var10 = var8.getBuffer(var9);
            RenderTarget var11 = MC.gameRenderer.mainRenderTarget();
            RenderPass var12 = var19.createRenderPass(() -> 必хЙ, var11.getColorTextureView(), Optional.empty());

            try {
               RenderSystem.bindDefaultUniforms(var12);
               var12.setPipeline(var2 ? this.ЗА : this.Зт);
               var12.setVertexBuffer(0, var6.slice());
               var12.setIndexBuffer(var10, var8.type());
               var12.drawIndexed(var9, 1, 0, 0, 0);
            } catch (Throwable var17) {
               if (var12 != null) {
                  try {
                     var12.close();
                  } catch (Throwable var16) {
                     var17.addSuppressed(var16);
                  }
               }

               throw var17;
            }

            if (var12 != null) {
               var12.close();
            }
         } catch (Throwable var18) {
            if (var3 != null) {
               try {
                  var4.close();
               } catch (Throwable var15) {
                  var18.addSuppressed(var15);
               }
            }

            throw var18;
         }

         if (var3 != null) {
            var3.close();
         }
      }
   }

   private static void в(BufferBuilder var0, float var1, float var2, float var3, float var4, int var5, int var6) {
      float var7 = (float)Math.max(1, MC.getWindow().getScreenWidth());
      float var8 = (float)Math.max(1, MC.getWindow().getScreenHeight());
      в(
         var0,
         GuiRenderContext.getMatrix(),
         -1.0F + (var1 + var3 * 0.5F) * 2.0F / var7,
         1.0F - (var2 + var4 * 0.5F) * 2.0F / var8,
         0.0F,
         var3 / var7,
         0.0F,
         0.0F,
         0.0F,
         var4 / var8,
         0.0F,
         var5,
         var6
      );
   }

   private static float Йй(float var0) {
      float var1 = Math.clamp(var0, 0.0F, 1.0F);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   public void в(WorldRenderEvent var1, int var2) {
      if (!RainModule.г5()) {
         if (this.field_36 != MC.level) {
            this.С1();
            this.field_36 = MC.level;
         }

         if (MC.level != null && MC.player != null && var1.getProjectionMatrix() != null && var1.getViewRotationMatrix() != null) {
            long var3 = System.nanoTime();
            float var5 = this.сl == 0L ? 0.016666668F : Math.clamp((float)(var3 - this.сl) / 1.0E9F, 0.0F, 0.1F);
            this.сl = var3;

            for (PartyMarkerRenderer.MarkerState var7 : this.ф.values()) {
               var7.лl = false;
            }

            String var53 = MC.level.dimension().identifier().toString();

            for (PartyStateStore.MarkerState var8 : PartyController.method_418__lPc430LIkyo22MjR_waxm6x().method_42e__Map_i9eozg().values()) {
               if (var53.equals(var8.getMarker().dimension())
                  && PartyController.method_418__lPc430LIkyo22MjR_waxm6x().method_418__boolean(var8.getMarker())
                  && var3 < var8.method_41d__long()) {
                  PartyMarkerRenderer.MarkerState var9 = this.ф.get(var8.getMarker().id());
                  if (var9 == null) {
                     if (this.ф.size() >= 64) {
                        this.ф.pollFirstEntry();
                     }

                     var9 = new PartyMarkerRenderer.MarkerState(var8);
                     this.ф.put(var8.getMarker().id(), var9);
                  }

                  var9.З = var8;
                  var9.лl = true;
               }
            }

            if (!this.ф.isEmpty()) {
               float var55 = 1.0F - (float)Math.exp((double)(-var5 * 16.0F));
               int var56 = Math.max(1, MC.getWindow().getScreenWidth());
               int var57 = Math.max(1, MC.getWindow().getScreenHeight());
               Matrix4f var10 = var1.getViewRotationMatrix();
               this.й.set(var1.getProjectionMatrix()).mul(var10);
               Vec3 var11 = var1.getCameraPosition();
               this.л.set(1.0F, 0.0F, 0.0F).rotate(MC.gameRenderer.mainCamera().rotation());
               BufferBuilder var12 = null;
               Iterator var13 = this.ф.values().iterator();

               while (var13.hasNext()) {
                  PartyMarkerRenderer.MarkerState var14 = (PartyMarkerRenderer.MarkerState)var13.next();
                  PartyMarker var15 = var14.З.getMarker();
                  boolean var16 = var15.entityUuid() != null;
                  var14.O = var16 ? PartyController.method_418__lPc430LIkyo22MjR_waxm6x().method_418__LivingEntity_2zo57r(var15) : null;
                  if (var14.O != null) {
                     var14.Т = var14.O;
                  }

                  Vec3 var17 = var14.O == null ? null : var14.O.getPosition(var1.getPartialTick());
                  double var18 = var17 == null ? var15.x() : var17.x;
                  double var20 = var17 == null ? var15.y() : var17.y;
                  double var22 = var17 == null ? var15.z() : var17.z;
                  if (var16) {
                     if (var14.O != null) {
                        Vec3 var24 = var14.O.getBoundingBox().getCenter();
                        var18 += var24.x - var14.O.getX();
                        var20 += var24.y - var14.O.getY();
                        var22 += var24.z - var14.O.getZ();
                     } else {
                        EntityType var58 = (EntityType)BuiltInRegistries.ENTITY_TYPE.getValue(Identifier.parse(var15.entityType()));
                        float var25 = var14.Т != null ? var14.Т.getBbHeight() : (var58 != null ? var58.getDimensions().height() : 1.8F);
                        var20 += (double)(var25 * 0.5F);
                        if (var14.лЪ) {
                           var18 = var14.хШ + (var18 - var14.хШ) * (double)var55;
                           var20 = var14.хР + (var20 - var14.хР) * (double)var55;
                           var22 = var14.хз + (var22 - var14.хз) * (double)var55;
                        }
                     }

                     var14.хШ = var18;
                     var14.хР = var20;
                     var14.хз = var22;
                     var14.лЪ = true;
                  }

                  double var59 = var18 - MC.player.getX();
                  double var26 = var20 - MC.player.getY();
                  double var28 = var22 - MC.player.getZ();
                  double var30 = Math.sqrt(var59 * var59 + var26 * var26 + var28 * var28);
                  float var32 = var14.лl
                     ? Йй((float)(var14.З.method_41d__long() - var3) / 7.5E8F) * Йй((float)var30 / 0.65F) * (0.58F + 0.42F / (1.0F + (float)var30 / 300.0F))
                     : 0.0F;
                  var14.А必 = var14.А必 + (var32 - var14.А必) * var55;
                  if (!var14.лl && var14.А必 < 0.003F) {
                     var13.remove();
                  } else {
                     float var33 = (float)(var18 - var11.x);
                     float var34 = (float)(var20 - var11.y);
                     float var35 = (float)(var22 - var11.z);
                     float var36 = Math.clamp(1.5F + (float)var30 * 0.025F, 1.5F, 12.0F);
                     float var37 = Math.clamp(0.7F + (float)var30 * 0.004F, 0.7F, 4.0F);
                     if (var16) {
                        this.й.transform(this.р.set(var33, var34, var35, 1.0F));
                     } else {
                        this.й.transform(this.р.set(var33, var34 + var36, var35, 1.0F));
                     }

                     this.й.transform(this.Г.set(var33, var34, var35, 1.0F));
                     float var38 = Math.max(0.008F, Math.max(this.р.w, this.Г.w) * 2.0F / ((float)var57 * Math.max(0.1F, var1.getProjectionMatrix().m11())));
                     float var39 = Math.max(0.12F, var38 * 3.0F);
                     var14.ло = var16 ? ч(this.р) : в(this.й, var33, var34 + var36 * 0.575F, var35, Math.max(var37 * 1.65F, var39 * 1.09F), var36 * 0.575F);
                     if (!var16 && !ч(this.р)) {
                        if (var14.ло && !ч(this.Г)) {
                           this.р.add(this.Г).mul(0.5F);
                        } else {
                           this.р.set(this.Г);
                        }
                     }

                     float var40 = Math.max(Math.abs(this.р.w), 0.001F);
                     float var41 = this.р.x / var40;
                     float var42 = this.р.y / var40;
                     var14.АШ = 0.0F;
                     if (!var16 && !var14.ло) {
                        double var43 = (double)(var3 - var14.З.method_442__long()) / 1.0E9;
                        var14.АШ = (float)Math.sin(var43 * Math.PI * 2.0 / 3.2);
                        if (Math.abs(var41) + Math.abs(var42) < 0.01F) {
                           var42 = -1.0F;
                        }

                        float var45 = var41 * (float)var56 * 0.5F;
                        float var46 = -var42 * (float)var57 * 0.5F;
                        float var47 = Math.max(
                           Math.abs(var45) / Math.max(1.0F, (float)var56 * 0.5F - 32.0F), Math.abs(var46) / Math.max(1.0F, (float)var57 * 0.5F - 32.0F)
                        );
                        var14.АП = (float)var56 * 0.5F + var45 / Math.max(var47, 0.001F);
                        var14.Аф = (float)var57 * 0.5F + var46 / Math.max(var47, 0.001F);
                        var14.АД = (float)Math.atan2((double)var46, (double)var45) + (float) (Math.PI / 2);
                     } else {
                        var14.АП = (var41 + 1.0F) * (float)var56 * 0.5F;
                        var14.Аф = (1.0F - var42) * (float)var57 * 0.5F;
                     }

                     var14.Ал = 0.9F + 0.16F / (1.0F + (float)var30 / 80.0F);
                     int var60 = (int)Math.min(2147483647L, Math.round(var30));
                     if (var60 != var14.АЖ) {
                        var14.АЖ = var60;
                        var14.ъВ = var60 + " м";
                        var14.АР = GuiRenderContext.getTextWidth(SdfFonts.medium(), var14.ъВ, 13);
                     }

                     if (!var16 && !(var14.А必 < 0.003F)) {
                        double var44 = (double)(var3 - var14.З.method_442__long()) / 1.0E9;
                        float var61 = (float)Math.sin(var44 * Math.PI * 2.0 / 3.2);
                        float var62 = var36 * (0.055F + 0.035F * var61);
                        float var48 = var36 * (1.0F + 0.06F * var61);
                        float var49 = var39 * (1.0F + 0.09F * var61);
                        float var50 = (float)(var44 * 0.55 - Math.floor(var44 * 0.55));
                        int var51 = I(var2, var14.А必);
                        if (var12 == null) {
                           var12 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
                        }

                        в(var12, var10, var33, var34, var35, var37, 0.0F, 0.0F, 0.0F, 0.0F, var37, 0, var51);
                        float var52 = var37 * (1.0F + var50 * 0.65F);
                        в(
                           var12,
                           var10,
                           var33,
                           var34 + 0.006F,
                           var35,
                           var52,
                           0.0F,
                           0.0F,
                           0.0F,
                           0.0F,
                           var52,
                           0,
                           I(var2, var14.А必 * (float)Math.sin((double)var50 * Math.PI) * 0.32F)
                        );
                        в(
                           var12,
                           var10,
                           var33,
                           var34 + var62 + var48 * 0.5F,
                           var35,
                           this.л.x * var49,
                           this.л.y * var49,
                           this.л.z * var49,
                           0.0F,
                           var48 * 0.5F,
                           0.0F,
                           4,
                           I(var2, var14.А必 * (0.68F + 0.1F * var61))
                        );
                     }
                  }
               }

               if (var12 != null) {
                  this.в(var12, false);
               }
            }
         }
      }
   }

   private static final class MarkerState {
      private PartyStateStore.MarkerState З;
      private final float Ах;
      private final String ъО;
      private boolean лl;
      private boolean ло;
      private float А必;
      private float АП;
      private float Аф;
      private float Ал;
      private float АД;
      private float АШ;
      private LivingEntity O;
      private LivingEntity Т;
      private Identifier Ер;
      private boolean лЪ;
      private double хШ;
      private double хР;
      private double хз;
      private int АЖ = -1;
      private String ъВ = "";
      private float АР;
      private static final String З诶У = new String("minecraft:player");

      private MarkerState(PartyStateStore.MarkerState var1) {
         this.З = var1;
         PartyMarker var2 = var1.getMarker();
         EntityType sx = var2.entityUuid() != null && !З诶У.equals(var2.entityType())
            ? (EntityType)BuiltInRegistries.ENTITY_TYPE.getValue(Identifier.parse(var2.entityType()))
            : null;
         this.ъО = sx != null ? sx.getDescription().getString() : var2.name();
         this.Ах = GuiRenderContext.getTextWidth(SdfFonts.medium(), this.ъО, 14);
      }
   }
}

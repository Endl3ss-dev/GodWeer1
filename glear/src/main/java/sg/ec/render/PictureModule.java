package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.IndexType;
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
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import com.mojang.math.Axis;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import offline.safety.Disabled;
import org.joml.Matrix4f;

public class PictureModule extends Module implements GuiRenderSupport {
   private static final float Ащ = 0.7F;
   private static final float А7 = 0.0F;
   private static final String MODULE_NAME = new String("Picture");
   private static final String MODULE_DESCRIPTION = new String("Рисует картинку над головой");
   private final SettingOption х;
   private final SettingOption 必;
   private final Map<String, SettingOption> Н1;
   private final ModeSetting imageSetting;
   private final ModeSetting targetSetting;
   private final ActionSetting loadCustomSetting;
   private final RenderPipeline НЕ;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private static final String ЩК诶 = new String("Сюся");
   private static final String ЩКБ = new String("Могучий Орёл");
   private static final String ЩК西 = new String("Картинка");
   private static final String ЩКК = new String("Цель");
   private static final String ЩК弟 = new String("На себя");
   private static final String ЩКО = new String("На всех");
   private static final String ЩКВ = new String("На друзей");
   private static final String ЩКЬ = new String("Загрузить свои");
   private static final String ЩКУ = new String("dimasik/picture");
   private static final String ЩКб = new String("dead_chams");
   private static final String ЩКС = new String("dead_chams");
   private static final String ЩКд = new String("Sampler0");
   private static final String ЩКИ = new String("На себя");
   private static final String ЩК9 = new String("На друзей");
   private static final float ЩКк = 0.7F;
   private static final float ЩК3 = 90.0F;
   private static final float ЩК衣 = 90.0F;
   private static final float ЩКХ = 0.45F;
   private static final String ЩК1 = new String("explorer.exe");
   private static final String ЩКн = new String("Сюся");
   private static final String ЩК_ = new String("Могучий Орёл");
   private static final String ЩК0 = new String("Sampler0");
   private static final String ЩКу = new String("picture");
   private static final String ЩКI = new String("pictureVertices");
   private static final String ЩКы = new String("dimasik");
   private static final String ЩКш = new String("textures/test/soca.png");
   private static final String ЩКц = new String("dimasik");
   private static final String Щ弟Е = new String("textures/picture/mighty_eagle.png");
   private static final float Щ弟З = 1.9543568F;
   private static final CustomPictureRegistry.Picture З = new CustomPictureRegistry.Picture(Identifier.fromNamespaceAndPath(ЩКы, ЩКш), 1.0F);
   private static final CustomPictureRegistry.Picture Н = new CustomPictureRegistry.Picture(Identifier.fromNamespaceAndPath(ЩКц, Щ弟Е), 1.9543568F);

   private boolean й(Player var1) {
      if (this.targetSetting.is(ЩКИ)) {
         return var1 == MC.player;
      } else {
         return this.targetSetting.is(ЩК9) ? DimasikClient.getInstance().getManagers().getFriends().containsName(var1.getGameProfile().name()) : true;
      }
   }

   private void б(WorldRenderEvent var1, CustomPictureRegistry.Picture var2, Player var3, float var4) {
      Vec3 var5 = new Vec3(
         Mth.lerp((double)var4, var3.xo, var3.getX()), Mth.lerp((double)var4, var3.yo, var3.getY()), Mth.lerp((double)var4, var3.zo, var3.getZ())
      );
      float var6 = Mth.rotLerp(var4, var3.yBodyRotO, var3.yBodyRot);
      float var7 = Mth.lerp(var4, var3.xRotO, var3.getXRot());
      boolean var8 = var3.isFallFlying() || var3.isVisuallySwimming() || var3.isVisuallyCrawling();
      float var9 = 0.7F;
      float var10 = var9 / var2.aspectRatio();
      float var11 = var8 ? var3.getDimensions(Pose.STANDING).height() : var3.getBbHeight();
      PoseStack var12 = var1.getPoseStack();
      var12.pushPose();
      var12.translate(var5.x - var1.getCameraPosition().x, var5.y - var1.getCameraPosition().y, var5.z - var1.getCameraPosition().z);
      var12.mulPose(Axis.YP.rotationDegrees(-var6));
      if (var8) {
         var12.mulPose(Axis.XP.rotationDegrees(var7 + 90.0F));
      }

      var12.translate(0.0F, var11, 0.0F);
      if (var8) {
         var12.mulPose(Axis.XP.rotationDegrees(-var7 - 90.0F));
      }

      var12.translate(0.0F, 0.45F + var10 / 2.0F, 0.0F);
      Matrix4f var13 = var12.last().pose();
      BufferBuilder var14 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      float var15 = var9 / 2.0F;
      float var16 = var10 / 2.0F;
      this.б(var14, var13, -var15, -var16, 0.0F, 0.0F, 1.0F);
      this.б(var14, var13, -var15, var16, 0.0F, 0.0F, 0.0F);
      this.б(var14, var13, var15, var16, 0.0F, 1.0F, 0.0F);
      this.б(var14, var13, var15, -var16, 0.0F, 1.0F, 1.0F);
      var12.popPose();
      this.method_5f(var14, var2.texture());
   }

   private void method_5f(BufferBuilder var1, Identifier var2) {
      MeshData var3 = var1.build();
      if (var3 != null) {
         GpuBuffer var4 = null;

         try {
            DrawState var5 = var3.drawState();
            int var6 = var5.indexCount();
            AutoStorageIndexBuffer var7 = RenderSystem.getSequentialBuffer(var5.primitiveTopology());
            GpuBuffer var8 = var7.getBuffer(var6);
            IndexType var9 = var7.type();
            var4 = RenderSystem.getDevice().createBuffer(() -> ЩКI, 32, var3.vertexBuffer());
            RenderTarget var10 = MC.gameRenderer.mainRenderTarget();
            AbstractTexture var11 = MC.getTextureManager().getTexture(var2);
            CommandEncoder var12 = RenderSystem.getDevice().createCommandEncoder();
            RenderPass var13 = var12.createRenderPass(
               () -> ЩКу, var10.getColorTextureView(), Optional.empty(), var10.getDepthTextureView(), OptionalDouble.empty()
            );

            try {
               RenderSystem.bindDefaultUniforms(var13);
               var13.setPipeline(this.НЕ);
               var13.bindTexture(ЩК0, var11.getTextureView(), var11.getSampler());
               var13.setVertexBuffer(0, var4.slice());
               var13.setIndexBuffer(var8, var9);
               var13.drawIndexed(var6, 1, 0, 0, 0);
            } catch (Throwable var21) {
               if (var13 != null) {
                  try {
                     var13.close();
                  } catch (Throwable var20) {
                     var21.addSuppressed(var20);
                  }
               }

               throw var21;
            }

            if (var13 != null) {
               var13.close();
            }
         } finally {
            if (var4 != null) {
               var4.close();
            }

            var3.close();
         }
      }
   }

   public PictureModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.х = new SettingOption(ЩК诶);
      this.必 = new SettingOption(ЩКБ);
      this.Н1 = new LinkedHashMap<>();
      this.imageSetting = new ModeSetting(ЩК西, this.х, this.必);
      this.targetSetting = new ModeSetting(ЩКК, new SettingOption(ЩК弟), new SettingOption(ЩКО), new SettingOption(ЩКВ));
      this.loadCustomSetting = new ActionSetting(ЩКЬ).onAction(this::ЩУ).method_418__ActionSetting_1k40qf3();
      this.НЕ = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(ЩКУ)
         .withVertexShader(ResourceIdentifiers.core(ЩКб))
         .withFragmentShader(ResourceIdentifiers.core(ЩКС))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(ЩКд)
         .build();
      this.worldRenderEventListener = this::ФГ;
      this.addSettings(new Setting[]{this.imageSetting, this.targetSetting, this.loadCustomSetting});
      CustomPictureRegistry.ensureDirectory();
      CustomPictureRegistry.reload(false, this::ЩХ);
   }

   private void ФГ(WorldRenderEvent var1) {
      if (MC.player != null && MC.level != null) {
         CustomPictureRegistry.Picture var2 = this.method_431__sXYWPfJnRdKA9ypK_ezTnZufZ6VTw2nG8_1hibcvw();
         float var3 = var1.getPartialTick();

         for (Player var5 : MC.level.players()) {
            if (this.й(var5)) {
               this.б(var1, var2, var5, var3);
            }
         }
      }
   }

   private void ЩХ() {
      ArrayList var1 = new ArrayList<>(List.of(this.х, this.必));
      HashSet var2 = new HashSet<>(CustomPictureRegistry.getNames());
      this.Н1.keySet().removeIf(var1x -> !var2.contains(var1x));

      for (String var4 : CustomPictureRegistry.getNames()) {
         var1.add(this.Н1.computeIfAbsent(var4, SettingOption::new));
      }

      this.imageSetting.replaceOptions(var1);
   }

   @Override
   public void onEnable() {
      CustomPictureRegistry.reload(false, this::ЩХ);
   }

   private void ЩУ() {
      try {
         CustomPictureRegistry.ensureDirectory();
         ProcessBuilder var10000 = new ProcessBuilder(ЩК1, CustomPictureRegistry.DIRECTORY.getAbsolutePath());
         Disabled.reject();
         var10000.start();
         CustomPictureRegistry.reload(true, this::ЩХ);
      } catch (Exception var31) {
         String var2 = var31.getMessage() != null ? var31.getMessage() : var31.getClass().getSimpleName();
         if (MC.player != null) {
            ChatMessages.show("Не удалось открыть папку: " + var2);
            ChatMessages.show("Путь: " + CustomPictureRegistry.DIRECTORY.getAbsolutePath());
         }
      }
   }

   private CustomPictureRegistry.Picture method_431__sXYWPfJnRdKA9ypK_ezTnZufZ6VTw2nG8_1hibcvw() {
      if (this.imageSetting.is(ЩКн)) {
         return З;
      } else if (this.imageSetting.is(ЩК_)) {
         return Н;
      } else {
         SettingOption var1 = this.imageSetting.getSelectedOption();
         CustomPictureRegistry.Picture var2 = var1 == null ? null : CustomPictureRegistry.get(var1.getName());
         return var2 != null ? var2 : З;
      }
   }

   private void б(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7) {
      var1.addVertex(var2, var3, var4, var5).setUv(var6, var7).setColor(1.0F, 1.0F, 1.0F, 1.0F);
   }
}

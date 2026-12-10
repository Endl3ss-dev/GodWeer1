package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.resource.GraphicsResourceAllocator;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.textures.GpuTexture;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.SkyRenderState;
import org.joml.Matrix4fc;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.At.Shift;
import sg.ec.misc.FreeCamModule;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.CrystalWallRenderer;
import sg.ec.render.CustomCrystalModule;
import sg.ec.DimasikClient;
import sg.ec.render.EntityESPModule;
import sg.ec.EntityEspEffectsRenderer;
import sg.ec.render.ImpactNovaModule;
import sg.ec.misc.OptimizationModule;
import sg.ec.PrismaticChamsRenderer;
import sg.ec.render.RainModule;
import sg.ec.SceneEffectDepthManager;
import sg.ec.WorldEffectRenderer;

@Mixin({LevelRenderer.class})
public class LevelRendererEffectsMixin {
   @Shadow
   private RenderTarget entityOutlineTarget;
   @Unique
   private TextureTarget gizmoDepthBackup;
   @Unique
   private boolean restoreGizmoDepth;
   private static final String З6弟 = new String("dimasik-gizmo-depth");

   @Inject(
      method = {"lambda$addSkyPass$0"},
      at = {@At("RETURN")}
   )
   private void renderAmbienceBeforeClouds(GpuBufferSlice cameraBuffer, SkyRenderState skyState, CallbackInfo callback) {
      ((WorldEffectRenderer)Minecraft.getInstance().gameRenderer).dimasik$renderShaderSky(cameraBuffer);
   }

   @Inject(
      method = {"render"},
      at = {@At("HEAD")}
   )
   private void allowFreeCamChunkVisibility(
      GraphicsResourceAllocator allocator,
      DeltaTracker deltaTracker,
      boolean renderBlockOutline,
      CameraRenderState cameraState,
      Matrix4fc viewMatrix,
      GpuBufferSlice cameraBuffer,
      Vector4f fogColor,
      boolean renderSky,
      CallbackInfo callback
   ) {
      CrystalWallRenderer.method_39_41d();
      DimasikClient client = DimasikClient.getInstance();
      if (client != null && client.getManagers() != null && client.getManagers().getModules() != null) {
         FreeCamModule module = client.getManagers().getModules().getFreeCam();
         if (module != null && module.isEnabled() || CrystalWallRenderer.西И()) {
            cameraState.smartCull = false;
         }
      }
   }

   @ModifyArg(
      method = {"invalidateCompiledGeometry"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ViewArea;<init>(Lnet/minecraft/client/renderer/chunk/SectionRenderDispatcher;IIIIILnet/minecraft/client/renderer/SectionOcclusionGraph;)V"
      )},
      index = 5,
      require = 0
   )
   private int capBuiltChunkStorageDistance(int distance) {
      return OptimizationModule.capRenderDistance(distance);
   }

   @Inject(
      method = {"addCloudsPass"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private void skipClouds(CallbackInfo callback) {
      if (OptimizationModule.shouldSkipClouds()) {
         callback.cancel();
      }
   }

   @Inject(
      method = {"lambda$addMainPass$0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;executeSolid()V",
         shift = Shift.AFTER
      )}
   )
   private void captureOpaqueDepthForWorldEffects(CallbackInfo callback) {
      // Копия непрозрачной глубины нужна только эффектам, читающим depth. Без них это лишний
      // полноэкранный blit каждый кадр, поэтому проверка стоит до обращения к таргету.
      if (!RainModule.г5() && SceneEffectDepthManager.worldEffectsActive()) {
         SceneEffectDepthManager.captureOpaqueDepth(Minecraft.getInstance().gameRenderer.mainRenderTarget());
      }
   }

   @Inject(
      method = {"lambda$addMainPass$0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;executeSolid()V"
      )}
   )
   private void captureChamsTerrainDepth(CallbackInfo callback) {
      if (!RainModule.г5()) {
         PrismaticChamsRenderer.П(Minecraft.getInstance().gameRenderer.mainRenderTarget());
      }
   }

   @ModifyExpressionValue(
      method = {"render"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ShaderManager;getPostChain(Lnet/minecraft/resources/Identifier;Ljava/util/Set;)Lnet/minecraft/client/renderer/PostChain;"
      )}
   )
   private PostChain keepRawEntityEspMask(PostChain postChain) {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         EntityESPModule entityEsp = DimasikClient.getInstance().getManagers().getModules().getEntityESP();
         EntityEspEffectsRenderer effectsRenderer = entityEsp != null ? entityEsp.getEffectsRenderer() : null;
         ImpactNovaModule impactNova = DimasikClient.getInstance().getManagers().getModules().getImpactNova();
         CustomCrystalModule customCrystal = DimasikClient.getInstance().getManagers().getModules().getCustomCrystal();
         boolean replaceOutline = entityEsp != null && entityEsp.isEnabled() && effectsRenderer != null && effectsRenderer.shouldReplaceVanillaOutline();
         boolean impactActive = impactNova != null && impactNova.Iр();
         boolean crystalActive = customCrystal != null && customCrystal.isEnabled();
         return !replaceOutline && !impactActive && !crystalActive ? postChain : null;
      } else {
         return postChain;
      }
   }

   @Inject(
      method = {"doEntityOutline"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void drawEntityEspEffects(CallbackInfo callback) {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null
         && this.entityOutlineTarget != null) {
         EntityESPModule entityEsp = DimasikClient.getInstance().getManagers().getModules().getEntityESP();
         EntityEspEffectsRenderer effectsRenderer = entityEsp != null ? entityEsp.getEffectsRenderer() : null;
         ImpactNovaModule impactNova = DimasikClient.getInstance().getManagers().getModules().getImpactNova();
         CustomCrystalModule customCrystal = DimasikClient.getInstance().getManagers().getModules().getCustomCrystal();
         boolean replaceOutline = entityEsp != null && entityEsp.isEnabled() && effectsRenderer != null && effectsRenderer.shouldReplaceVanillaOutline();
         boolean hasFrameEntities = replaceOutline && effectsRenderer.hasFrameEntities();
         boolean impactActive = impactNova != null && impactNova.Iр();
         boolean crystalActive = customCrystal != null && customCrystal.isEnabled() && customCrystal.consumeRenderedCrystal();
         if (hasFrameEntities || impactActive || crystalActive) {
            RenderTarget mainTarget = Minecraft.getInstance().gameRenderer.mainRenderTarget();
            if (mainTarget != null && mainTarget.getColorTextureView() != null && this.entityOutlineTarget.getColorTextureView() != null) {
               callback.cancel();
               if (hasFrameEntities) {
                  effectsRenderer.renderFrame(this.entityOutlineTarget, mainTarget);
               }

               if (impactActive) {
                  impactNova.ф(this.entityOutlineTarget, mainTarget);
               }

               if (crystalActive) {
                  customCrystal.composite(this.entityOutlineTarget, mainTarget);
               }
            }
         }
      }
   }

   @WrapOperation(
      method = {"lambda$addAlwaysOnTopPass$0"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/CommandEncoder;clearDepthTexture(Lcom/mojang/blaze3d/textures/GpuTexture;D)V"
      )}
   )
   private void saveWorldDepthBeforeGizmoClear(CommandEncoder encoder, GpuTexture depthTexture, double clearDepth, Operation<Void> original) {
      // Сохранение и восстановление глубины — два полноэкранных blit каждый кадр. Они нужны только
      // нашим эффектам, которые рисуют поверх мира и читают depth; если таких нет, пропускаем.
      if (!SceneEffectDepthManager.worldEffectsActive()) {
         original.call(new Object[]{encoder, depthTexture, clearDepth});
         return;
      }

      RenderTarget mainTarget = Minecraft.getInstance().gameRenderer.mainRenderTarget();
      if (mainTarget != null && mainTarget.getDepthTexture() == depthTexture && !depthTexture.isClosed()) {
         this.ensureGizmoDepthBackup(mainTarget);
         if (this.gizmoDepthBackup != null && this.gizmoDepthBackup.getDepthTexture() != null && !this.gizmoDepthBackup.getDepthTexture().isClosed()) {
            this.gizmoDepthBackup.copyDepthFrom(mainTarget);
            this.restoreGizmoDepth = true;
         }
      }

      original.call(new Object[]{encoder, depthTexture, clearDepth});
   }

   @Inject(
      method = {"lambda$addAlwaysOnTopPass$0"},
      at = {@At("RETURN")}
   )
   private void restoreWorldDepthAfterGizmos(CallbackInfo callback) {
      if (this.restoreGizmoDepth && this.gizmoDepthBackup != null) {
         this.restoreGizmoDepth = false;
         RenderTarget mainTarget = Minecraft.getInstance().gameRenderer.mainRenderTarget();
         if (mainTarget != null && mainTarget.getDepthTexture() != null && !mainTarget.getDepthTexture().isClosed()) {
            mainTarget.copyDepthFrom(this.gizmoDepthBackup);
         }
      }
   }

   @Inject(
      method = {"close"},
      at = {@At("HEAD")}
   )
   private void releaseGizmoDepthBackup(CallbackInfo callback) {
      SceneEffectDepthManager.release();
      this.restoreGizmoDepth = false;
      if (this.gizmoDepthBackup != null) {
         this.gizmoDepthBackup.destroyBuffers();
         this.gizmoDepthBackup = null;
      }
   }

   @Unique
   private void ensureGizmoDepthBackup(RenderTarget target) {
      int width = Math.max(1, target.width);
      int height = Math.max(1, target.height);
      if (this.gizmoDepthBackup == null) {
         this.gizmoDepthBackup = new TextureTarget(З6弟, width, height, true, GpuFormat.RGBA8_UNORM);
      } else if (this.gizmoDepthBackup.width != width || this.gizmoDepthBackup.height != height) {
         this.gizmoDepthBackup.resize(width, height);
      }
   }
}

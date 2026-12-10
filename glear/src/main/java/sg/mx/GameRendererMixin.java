package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Matrix4fc;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.render.AmbienceModule;
import sg.ec.render.BlockOverlayModule;
import sg.ec.render.BowChargeModule;
import sg.ec.ClientManagers;
import sg.ec.CrystalWallRenderer;
import sg.ec.render.DeathAnimationModule;
import sg.ec.DimasikClient;
import sg.ec.render.FogAtmosphereModule;
import sg.ec.FramePosePool;
import sg.ec.render.FullBrightModule;
import sg.ec.render.HandsModule;
import sg.ec.HoldMyItemsClient;
import sg.ec.HoldMyItemsIntegration;
import sg.ec.render.InvokerModule;
import sg.ec.MinecraftAccess;
import sg.ec.Module;
import sg.ec.render.MotionBlurModule;
import sg.ec.PrismaticChamsRenderer;
import sg.ec.render.RainModule;
import sg.ec.RenderResourceLifecycle;
import sg.ec.SceneEffectDepthManager;
import sg.ec.ScreenProjection;
import sg.ec.render.ShaderMistModule;
import sg.ec.TargetHighlightRenderer;
import sg.ec.TargetScanRenderer;
import sg.ec.UnhookState;
import sg.ec.render.ViewModelModule;
import sg.ec.VisualEffectEvent;
import sg.ec.VisualEffectQueries;
import sg.ec.WorldEffectRenderer;
import sg.ec.WorldRenderBuffers;
import sg.ec.WorldRenderEvent;
import sg.ec.WorldSceneEffectsEvent;
import sg.ec.XrayRenderTypes;

@Mixin({GameRenderer.class})
public class GameRendererMixin implements WorldEffectRenderer {
   @Shadow
   @Final
   private FeatureRenderDispatcher featureRenderDispatcher;
   @Shadow
   @Final
   private SubmitNodeStorage handAndScreenSubmitNodeStorage;
   @Shadow
   @Final
   private Minecraft minecraft;
   @Unique
   private final Matrix4f fogProjection = new Matrix4f();
   @Unique
   private DeltaTracker worldEffectsTickCounter;
   @Unique
   private boolean shaderSkyRendered;
   @Unique
   private WorldRenderEvent worldEffectsEvent;
   private static final double MAX_HMI_FRAME_DELTA_SECONDS = 0.05;

   @Inject(
      method = {"render"},
      at = {@At("HEAD")}
   )
   private void hmiDeltaTime(DeltaTracker var1, boolean var2, CallbackInfo var3) {
      FramePosePool.INSTANCE.reset();
      HoldMyItemsIntegration.syncSelectedPack();
      if (HoldMyItemsIntegration.isEnabled()) {
         float nowSeconds = (float)GLFW.glfwGetTime();
         HoldMyItemsClient.deltaTime = nowSeconds - HoldMyItemsClient.previousFrameTime;
         HoldMyItemsClient.previousFrameTime = nowSeconds;
         if (Minecraft.getInstance().isPaused()) {
            HoldMyItemsClient.deltaTime = 0.0F;
         } else {
            HoldMyItemsClient.deltaTime = (float)Math.min(0.05, (double)HoldMyItemsClient.deltaTime);
         }
      }
   }

   @Inject(
      method = {"displayItemActivation"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void showFloatingItem(ItemStack var1, CallbackInfo var2) {
      if (var1.is(Items.TOTEM_OF_UNDYING) && VisualEffectQueries.isSuppressed(VisualEffectEvent.Type.TOTEM)) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"bobHurt"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void tiltViewWhenHurt(CameraRenderState var1, PoseStack var2, CallbackInfo var3) {
      if (VisualEffectQueries.isSuppressed(VisualEffectEvent.Type.HURT_TIME)) {
         var3.cancel();
      }
   }

   @Inject(
      method = {"extractOptions"},
      at = {@At("TAIL")}
   )
   private void dimasik$removeNauseaDistortion(CallbackInfo var1) {
      if (VisualEffectQueries.isSuppressed(VisualEffectEvent.Type.BAD_EFFECTS)) {
         this.minecraft.gameRenderer.gameRenderState().optionsRenderState.screenEffectScale = 0.0F;
      }
   }

   @Inject(
      method = {"shouldRenderBlockOutline"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void hideVanillaBlockOutline(CallbackInfoReturnable<Boolean> var1) {
      if (BlockOverlayModule.чд()) {
         var1.setReturnValue(false);
      }
   }

   @Inject(
      method = {"renderLevel"},
      at = {@At("HEAD")}
   )
   private void resetChamsFrameState(DeltaTracker var1, CallbackInfo var2) {
      PrismaticChamsRenderer.Пя();
   }

   @Inject(
      method = {"renderLevel"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/CommandEncoder;clearDepthTexture(Lcom/mojang/blaze3d/textures/GpuTexture;D)V"
      )}
   )
   private void applyMotionBlurBeforeHands(DeltaTracker var1, CallbackInfo var2, @Local(ordinal = 0) Matrix4f var3) {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         MotionBlurModule var4 = DimasikClient.getInstance().getManagers().getModules().getMotionBlur();
         if (var4 != null) {
            var4.renderBlur(var3, this.minecraft.gameRenderer.gameRenderState().levelRenderState.cameraRenderState.viewRotationMatrix);
         }
      }
   }

   @Inject(
      method = {"renderLevel"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;renderItemInHand(Lnet/minecraft/client/renderer/state/level/CameraRenderState;FLorg/joml/Matrix4fc;)V",
         shift = Shift.BEFORE
      )}
   )
   private void flushBeforeHandsCapture(DeltaTracker var1, CallbackInfo var2) {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         HandsModule var3 = DimasikClient.getInstance().getManagers().getModules().getHands();
         if (var3 != null && var3.shouldCaptureHands()) {
            this.featureRenderDispatcher.renderAllFeatures(this.handAndScreenSubmitNodeStorage);
            WorldRenderBuffers.shared().flush();
         }
      }
   }

   @Inject(
      method = {"renderLevel"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;renderItemInHand(Lnet/minecraft/client/renderer/state/level/CameraRenderState;FLorg/joml/Matrix4fc;)V",
         shift = Shift.AFTER
      )}
   )
   private void flushAndCompositeHands(DeltaTracker var1, CallbackInfo var2) {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         HandsModule var3 = DimasikClient.getInstance().getManagers().getModules().getHands();
         ViewModelModule var4 = DimasikClient.getInstance().getManagers().getModules().getViewModel();
         boolean var5 = var4 != null && ViewModelModule.лэ;
         boolean var6 = var3 != null && HandsModule.captureActive;
         if (var5 || var6) {
            this.featureRenderDispatcher.renderAllFeatures(this.handAndScreenSubmitNodeStorage);
            WorldRenderBuffers.shared().flush();
            if (var5) {
               var4.АУ();
            } else {
               var3.endCapture();
            }
         }

         BowChargeModule var7 = DimasikClient.getInstance().getManagers().getModules().getBowCharge();
         if (var7 != null && var7.isEnabled()) {
            var7.衣4();
         }
      }
   }

   @Inject(
      method = {"renderItemInHand"},
      at = {@At("HEAD")}
   )
   private void beginBowChargeFrame(CameraRenderState var1, float var2, Matrix4fc var3, CallbackInfo var4) {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         BowChargeModule var5 = DimasikClient.getInstance().getManagers().getModules().getBowCharge();
         if (var5 != null && var5.isEnabled()) {
            var5.ьН(var2);
         }
      }
   }

   @Inject(
      method = {"renderLevel"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;renderItemInHand(Lnet/minecraft/client/renderer/state/level/CameraRenderState;FLorg/joml/Matrix4fc;)V"
      )}
   )
   private void compositeTargetEspCube(DeltaTracker var1, CallbackInfo var2) {
      if (TargetHighlightRenderer.ЭМ()) {
         this.featureRenderDispatcher.renderAllFeatures(this.handAndScreenSubmitNodeStorage);
         WorldRenderBuffers.shared().flush();
         TargetHighlightRenderer.Х衣();
      }
   }

   @Inject(
      method = {"renderLevel"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;render(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lorg/joml/Matrix4fc;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"
      )}
   )
   private void hook(DeltaTracker var1, CallbackInfo var2, @Local(ordinal = 0) Matrix4f var3) {
      Matrix4f var4 = new Matrix4f(this.minecraft.gameRenderer.gameRenderState().levelRenderState.cameraRenderState.viewRotationMatrix);
      this.fogProjection.set(var3);
      this.worldEffectsTickCounter = var1;
      this.shaderSkyRendered = false;
      this.worldEffectsEvent = null;
      if (!RainModule.г5()) {
         SceneEffectDepthManager.clearCaptureTarget();
      }

      ScreenProjection.setMatrices(var4, var3);
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         FullBrightModule var5 = DimasikClient.getInstance().getManagers().getModules().getFullBright();
         if (var5 != null && var5.isEnabled()) {
            var5.updateDynamicLight(var1.getGameTimeDeltaPartialTick(false));
         }
      }
   }

   @Inject(
      method = {"renderLevel"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;render(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lorg/joml/Matrix4fc;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V",
         shift = Shift.AFTER
      )}
   )
   private void renderWorldEffectsFallback(DeltaTracker var1, CallbackInfo var2) {
      if (!RainModule.г5()) {
         // Две полноэкранные копии глубины нужны только эффектам, которые читают depth.
         // Если таких нет, не копируем ничего: это самые дорогие операции в кадре.
         boolean depthNeeded = SceneEffectDepthManager.worldEffectsActive();
         PrismaticChamsRenderer.ПO();
         PrismaticChamsRenderer.Пв();
         this.renderShaderSkyEffects();
         CrystalWallRenderer.method_39_425();
         if (depthNeeded) {
            SceneEffectDepthManager.useOpaqueDepth(this.minecraft.gameRenderer.mainRenderTarget());
         }

         try {
            this.dimasik$renderWorldEffects();
            WorldRenderBuffers.shared().flush();
         } finally {
            if (depthNeeded) {
               SceneEffectDepthManager.restoreFinalDepth();
            }
         }

         this.renderSceneEffects();
      }
   }

   @Unique
   private void renderShaderSkyEffects() {
      if (this.worldEffectsTickCounter != null && !UnhookState.诶Б() && DimasikClient.getInstance() != null) {
         Matrix4f var1 = new Matrix4f(this.fogProjection);
         Matrix4f var2 = new Matrix4f(this.minecraft.gameRenderer.gameRenderState().levelRenderState.cameraRenderState.viewRotationMatrix);
         ClientManagers var3 = DimasikClient.getInstance().getManagers();
         if (var3 != null && var3.getModules() != null) {
            AmbienceModule var4 = var3.getModules().getAmbience();
            if (var4 != null && !this.shaderSkyRendered) {
               var4.а(var1, var2, this.worldEffectsTickCounter, RenderSystem.getShaderFog());
            }

            ShaderMistModule var5 = var3.getModules().getShaderMist();
            if (var5 != null) {
               var5.renderMist(var1, var2, this.worldEffectsTickCounter);
            }

            if (var4 != null) {
               var4.а(var1, var2, this.worldEffectsTickCounter);
               var4.а(var1, var2, RenderSystem.getShaderFog());
               var4.а(var1, var2);
            }

            var3.getModules().getAtmosphere().renderAtmosphere(var1, var2, this.worldEffectsTickCounter);
            FogAtmosphereModule var6 = var3.getModules().getFogAtmosphere();
            if (var6 != null) {
               var6.renderAtmosphere(var1, var2, this.worldEffectsTickCounter);
            }

            if (var4 != null) {
               var4.Т(var1, var2, this.worldEffectsTickCounter);
            }

            var3.getModules().getFogBloom().renderGlow(var1, var2, this.worldEffectsTickCounter);
         }
      }
   }

   @Unique
   private void renderSceneEffects() {
      WorldRenderEvent var1 = this.worldEffectsEvent;
      this.worldEffectsEvent = null;
      if (var1 != null) {
         DimasikClient.getInstance().getEventBus().post(new WorldSceneEffectsEvent(var1));
         WorldRenderBuffers.shared().flush();
      }
   }

   @Override
   public void dimasik$renderShaderSky(GpuBufferSlice var1) {
      if (this.worldEffectsTickCounter != null
         && !UnhookState.诶Б()
         && !RainModule.г5()
         && DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         AmbienceModule var2 = DimasikClient.getInstance().getManagers().getModules().getAmbience();
         if (var2 != null) {
            Matrix4f var3 = new Matrix4f(this.minecraft.gameRenderer.gameRenderState().levelRenderState.cameraRenderState.viewRotationMatrix);
            var2.а(this.fogProjection, var3, this.worldEffectsTickCounter, var1);
            this.shaderSkyRendered = true;
         }
      }
   }

   @Override
   public void dimasik$renderWorldEffects() {
      if (this.worldEffectsTickCounter != null && !RainModule.г5()) {
         DeltaTracker var1 = this.worldEffectsTickCounter;
         this.worldEffectsTickCounter = null;
         Matrix4f var2 = new Matrix4f(this.fogProjection);
         if (!UnhookState.诶Б()) {
            Matrix4f var3 = new Matrix4f(this.minecraft.gameRenderer.gameRenderState().levelRenderState.cameraRenderState.viewRotationMatrix);
            if (DimasikClient.getInstance() != null) {
               TargetHighlightRenderer.Х7();
               Module var4 = null;
               if (DimasikClient.getInstance().getManagers() != null && DimasikClient.getInstance().getManagers().getModules() != null) {
                  var4 = DimasikClient.getInstance().getManagers().getModules().getAttackAura();
               }

               PoseStack var5 = new PoseStack();
               var5.mulPose(new Matrix4f(var3));
               WorldRenderBuffers.Buffer var6 = WorldRenderBuffers.shared();
               Vec3 var7 = MinecraftAccess.MC.gameRenderer.mainCamera().position();
               float var8 = var1.getGameTimeDeltaPartialTick(false);
               WorldRenderEvent var9 = new WorldRenderEvent(var1, var5, var6, var7, var8, new Matrix4f(var2), new Matrix4f(var3));
               this.worldEffectsEvent = var9;
               var6.flush();
               Matrix4fStack var10 = RenderSystem.getModelViewStack();
               var10.pushMatrix();

               try {
                  var10.identity();
                  DimasikClient.getInstance().getEventBus().post(var9);
                  var6.flush(RenderTypes.lines());
                  var6.flush(XrayRenderTypes.LINES);
                  var6.flush(XrayRenderTypes.QUADS);
                  var6.flush(InvokerModule.Щ);
                  var6.flush(InvokerModule.field_430__RenderType_h4mr4j);
                  if (var4 != null && !var4.isEnabled()) {
                     TargetHighlightRenderer.э(var9);
                  }
               } finally {
                  var10.popMatrix();
               }
            }
         }
      }
   }

   @Inject(
      method = {"render"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;doEntityOutline()V",
         shift = Shift.AFTER
      )}
   )
   private void renderTargetEspAboveEntityEsp(DeltaTracker var1, boolean var2, CallbackInfo var3) {
      TargetHighlightRenderer.ХЗ();
   }

   @Inject(
      method = {"render"},
      at = {@At("RETURN")}
   )
   private void endRenderResources(DeltaTracker var1, boolean var2, CallbackInfo var3) {
      RenderResourceLifecycle.endFrame();
   }

   @Inject(
      method = {"mainRenderTarget"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void routeHandsFramebuffer(CallbackInfoReturnable<RenderTarget> var1) {
      RenderTarget var2 = CrystalWallRenderer.method_442__RenderTarget_rwzmmh();
      if (var2 != null) {
         var1.setReturnValue(var2);
      } else if (TargetScanRenderer.renderingMask && TargetScanRenderer.maskOutputOverride != null) {
         var1.setReturnValue(TargetScanRenderer.maskOutputOverride);
      } else if (RainModule.г5() && RainModule.method_418__RenderTarget_rwzmmh() != null) {
         var1.setReturnValue(RainModule.method_418__RenderTarget_rwzmmh());
      } else if (ViewModelModule.лэ && ViewModelModule.з != null) {
         var1.setReturnValue(ViewModelModule.з);
      } else if (HandsModule.captureActive && HandsModule.captureTarget != null) {
         var1.setReturnValue(HandsModule.captureTarget);
      }
   }

   @WrapOperation(
      method = {"extract"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;extractRenderState(Lnet/minecraft/client/DeltaTracker;ZZ)V"
      )}
   )
   private void dimasik$deferGui(Gui var1, DeltaTracker var2, boolean var3, boolean var4, Operation<Void> var5) {
      this.minecraft.gameRenderer.gameRenderState().guiRenderState.isHudHidden = var1.hud.isHidden();
   }

   @Inject(
      method = {"render"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/render/GuiRenderer;render()V"
      )}
   )
   private void dimasik$extractGuiBeforeDrawing(DeltaTracker var1, boolean var2, CallbackInfo var3) {
      DeathAnimationModule.renderPostEffect();
      boolean var4 = this.minecraft.isGameLoadFinished();
      this.minecraft.gui.extractRenderState(var1, var4 && var2 && this.minecraft.level != null, var4);
   }
}

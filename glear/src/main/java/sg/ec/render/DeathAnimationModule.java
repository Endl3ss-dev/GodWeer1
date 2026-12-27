package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.CameraType;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientLevel.ClientLevelData;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector4f;

public class DeathAnimationModule extends Module {
   private static final String Зь = "Твоей собаке полный пиздец";
   private static final String MODULE_NAME = new String("DeathAnimation");
   private static final float Щ必 = 0.0F;
   private static final float ЩП = 0.0F;
   private static final float Щф = 0.0F;
   private static final float Щл = 0.0F;
   private static final double Е1 = 0.0;
   private static final double Ен = 0.0;
   private static final long Еи = 0L;
   private static final long Ее = 0L;
   private static DeathAnimationModule instance;
   private CameraType previousCameraType;
   private boolean animationStarted;
   private long lastFinishedAtMillis;
   private long awaitingRespawnUntilMillis;
   private Screen deferredScreen;
   private final EventListener<PlayerTickEvent> tickListener = this::onPlayerTick;
   private final EventListener<PacketReceiveEvent> packetListener = this::onPacket;
   private final EventListener<HudRenderEvent> hudListener = this::onHudRender;
   private static final String MODULE_DESCRIPTION = new String("После смерти камера кружит вокруг тела, а на экране вылезает жёсткая плашка.");
   private static final String BANNER_MEASURE_TEXT = new String("Твоей собаке полный пиздец");
   private static final float MILLIS_PER_SECOND = 1000.0F;
   private static final float ORBIT_DEGREES_PER_SECOND = 14.0F;
   private static final float PITCH_TRANSITION_MILLIS = 2200.0F;
   private static final float PITCH_SMOOTHSTEP_FACTOR = 3.0F;
   private static final float START_PITCH = 22.0F;
   private static final float PITCH_RANGE = 26.0F;
   private static final float DISTANCE_TRANSITION_MILLIS = 2200.0F;
   private static final float DISTANCE_SMOOTHSTEP_FACTOR = 3.0F;
   private static final float DISTANCE_RANGE = 2.5F;
   private static final double CAMERA_HEIGHT_OFFSET = 0.7;
   private static final float MIN_BANNER_ALPHA = 0.01F;
   private static final float BANNER_ZOOM_ALPHA_SCALE = 1.15F;
   private static final float BANNER_FONT_SIZE = 34.0F;
   private static final float BANNER_START_SCALE = 1.06F;
   private static final float BANNER_SCALE_RANGE = 0.06F;
   private static final String BANNER_SHADOW_TEXT = new String("Твоей собаке полный пиздец");
   private static final float BANNER_SCREEN_Y_FRACTION = 0.5F;
   private static final float BANNER_HEIGHT_SCALE = 1.5F;
   private static final float BANNER_HALF_HEIGHT = 0.5F;
   private static final float BANNER_BORDER_WIDTH = 1.2F;
   private static final float MAX_UI_OPACITY = 255.0F;
   private static final float BANNER_BACKGROUND_ALPHA = 150.0F;
   private static final float BANNER_TOP_BORDER_ALPHA = 90.0F;
   private static final float BANNER_BOTTOM_BORDER_ALPHA = 90.0F;
   private static final float TEXT_VERTICAL_OFFSET = 5.0F;
   private static final float HORIZONTAL_CENTER_FRACTION = 0.5F;
   private static final float TEXT_SHADOW_ALPHA = 120.0F;
   private static final String BANNER_TEXT = new String("Твоей собаке полный пиздец");
   private static final float SHADOW_OFFSET_X = 1.5F;
   private static final float SHADOW_OFFSET_Y = 1.5F;
   private static final int BANNER_TEXT_COLOR = ColorUtils.packArgb(178, 20, 24, 255.0);
   private static final float ЗнЧ = 0.97F;
   private static final float Знв = 0.94F;
   private static final float Знж = 0.35F;
   private static final double DETACHED_CAMERA_DISTANCE_SQUARED = 9.0;
   private static final long TRIGGER_SUPPRESSION_MILLIS = 4000L;
   private static final long RESPAWN_WAIT_MILLIS = 4000L;
   private static final long RESTART_COOLDOWN_MILLIS = 4000L;
   private static final long ANIMATION_DURATION_MILLIS = 6000L;
   private static final double TEXT_COLOR_ALPHA = 255.0;

   private void finishAnimation() {
      if (this.animationStarted) {
         this.animationStarted = false;
         this.lastFinishedAtMillis = System.currentTimeMillis();
         DeathAnimationTrigger.suppressFor(4000L);
         Screen screen = this.deferredScreen;
         this.deferredScreen = null;
         LocalPlayer player = MC.player;
         if (player != null && !player.isAlive()) {
            boolean hardcore = this.isHardcore();
            if (!hardcore) {
               this.awaitingRespawnUntilMillis = System.currentTimeMillis() + 4000L;
               player.respawn();
               MC.gui.setScreen(null);
            } else if (screen != null) {
               MC.gui.setScreen(screen);
            }
         }
      }
   }

   private boolean startAnimation(Screen screen) {
      LocalPlayer player = MC.player;
      if (!this.isEnabled() || player == null) {
         return false;
      } else if (DeathAnimationState.isActive()) {
         if (screen != null && this.deferredScreen == null) {
            this.deferredScreen = screen;
         }

         return true;
      } else if (System.currentTimeMillis() - this.lastFinishedAtMillis < 4000L) {
         if (screen != null && this.animationStarted && this.deferredScreen == null) {
            this.deferredScreen = screen;
         }

         return false;
      } else {
         this.deferredScreen = screen;
         DeathAnimationTrigger.captureNow();
         DeathAnimationState.start(DeathAnimationTrigger.getDeathPosition(), DeathAnimationTrigger.getDeathYaw(), 6000L);
         this.animationStarted = true;
         this.awaitingRespawnUntilMillis = 0L;
         this.previousCameraType = MC.options.getCameraType();
         MC.options.setCameraType(CameraType.THIRD_PERSON_BACK);
         return true;
      }
   }

   @Override
   public void onDisable() {
      DeathAnimationState.reset();
      this.restoreCameraType();
      this.animationStarted = false;
      this.awaitingRespawnUntilMillis = 0L;
      this.deferredScreen = null;
      DeathAnimationTrigger.reset();
   }

   private void updateDetachedCamera() {
      LocalPlayer player = MC.player;
      ClientLevel level = MC.level;
      if (player != null && level != null) {
         Vec3 deathPosition = DeathAnimationState.getDeathPosition();
         if (player.isAlive() && deathPosition != Vec3.ZERO) {
            boolean movedAway = player.position().distanceToSqr(deathPosition) > 9.0;
            BlockPos deathBlock = BlockPos.containing(deathPosition);
            boolean chunkLoaded = level.hasChunk(SectionPos.blockToSectionCoord(deathBlock.getX()), SectionPos.blockToSectionCoord(deathBlock.getZ()));
            DeathAnimationState.setDetachedCamera(movedAway && chunkLoaded);
         } else {
            DeathAnimationState.setDetachedCamera(false);
         }
      } else {
         DeathAnimationState.setDetachedCamera(false);
      }
   }

   public DeathAnimationModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      instance = this;
   }

   public static boolean shouldSuppressDeathScreen() {
      DeathAnimationModule module = getInstance();
      return module != null && module.isEnabled() ? DeathAnimationState.isActive() || module.isAwaitingRespawn() : false;
   }

   public static boolean handleDeathScreen(Screen screen) {
      DeathAnimationModule module = getInstance();
      if (module != null && module.isEnabled()) {
         DeathAnimationTrigger.recordCombatKillNow();
         return module.startAnimation(screen);
      } else {
         return false;
      }
   }

   private boolean isHardcore() {
      boolean var10000;
      if (MC.level == null) {
         var10000 = false;
      } else {
         ClientLevelData var2 = MC.level.getLevelData();
         var10000 = var2 instanceof ClientLevelData && var2.isHardcore();
      }

      return var10000;
   }

   private void onPlayerTick(PlayerTickEvent event) {
      if (DeathAnimationTrigger.consumeDeathSignal()) {
         this.startAnimation(null);
      }

      if (DeathAnimationState.isActive()) {
         if (MC.player != null && MC.level != null) {
            this.updateDetachedCamera();
         } else {
            DeathAnimationState.reset();
         }
      }

      if (!DeathAnimationState.isActive()) {
         this.restoreCameraType();
         this.finishAnimation();
      }
   }

   @Override
   public void onEnable() {
      DeathAnimationTrigger.reset();
   }

   public float getCameraPitch() {
      float progress = Mth.clamp((float)DeathAnimationState.elapsedMillis() / 2200.0F, 0.0F, 1.0F);
      float easedProgress = progress * progress * (3.0F - 2.0F * progress);
      return 22.0F + 26.0F * easedProgress;
   }

   public float getCameraYaw() {
      return DeathAnimationState.getDeathYaw() + (float)DeathAnimationState.elapsedMillis() / 1000.0F * 14.0F;
   }

   private boolean isAwaitingRespawn() {
      if (this.awaitingRespawnUntilMillis == 0L) {
         return false;
      } else {
         LocalPlayer player = MC.player;
         if (player != null && !player.isAlive() && System.currentTimeMillis() <= this.awaitingRespawnUntilMillis) {
            return true;
         } else {
            this.awaitingRespawnUntilMillis = 0L;
            return false;
         }
      }
   }

   public static DeathAnimationModule getInstance() {
      if (instance != null) {
         return instance;
      } else {
         return DimasikClient.getInstance() != null
               && DimasikClient.getInstance().getManagers() != null
               && DimasikClient.getInstance().getManagers().getModules() != null
            ? DimasikClient.getInstance().getManagers().getModules().getDeathAnimation()
            : null;
      }
   }

   public Vec3 getCameraPosition() {
      Vec3 deathPosition = DeathAnimationState.getDeathPosition();
      double yawRadians = Math.toRadians((double)this.getCameraYaw());
      double pitchRadians = Math.toRadians((double)this.getCameraPitch());
      double distance = (double)this.getCameraDistance();
      double cosPitch = Math.cos(pitchRadians);
      double directionX = -Math.sin(yawRadians) * cosPitch;
      double directionY = -Math.sin(pitchRadians);
      double directionZ = Math.cos(yawRadians) * cosPitch;
      return new Vec3(deathPosition.x - directionX * distance, deathPosition.y + 0.7 - directionY * distance, deathPosition.z - directionZ * distance);
   }

   private void onPacket(PacketReceiveEvent event) {
      DeathAnimationTrigger.onPacket(event.getPacket());
   }

   public static boolean isAnimationActive() {
      DeathAnimationModule module = getInstance();
      return module != null && module.isEnabled() && DeathAnimationState.isActive();
   }

   public static void renderPostEffect() {
      if (isAnimationActive()) {
         DeathAnimationRenderer.render(1.0F, 0.97F, 0.94F, 0.35F);
      }
   }

   public float getCameraDistance() {
      float progress = Mth.clamp((float)DeathAnimationState.elapsedMillis() / 2200.0F, 0.0F, 1.0F);
      float easedProgress = progress * progress * (3.0F - 2.0F * progress);
      return 2.0F + 2.5F * easedProgress;
   }

   private void restoreCameraType() {
      if (this.previousCameraType != null && MC.options != null) {
         MC.options.setCameraType(this.previousCameraType);
      }

      this.previousCameraType = null;
   }

   private void onHudRender(HudRenderEvent event) {
      if (isAnimationActive()) {
         float alpha = DeathAnimationState.getBannerAlpha();
         if (!(alpha <= 0.01F)) {
            float guiScale = Math.max(1.0F, (float)MC.getWindow().getGuiScale());
            float screenWidth = (float)MC.getWindow().getScreenWidth();
            float screenHeight = (float)MC.getWindow().getScreenHeight();
            float zoom = Math.min(1.0F, alpha * 1.15F);
            int fontSize = Math.max(1, Math.round(34.0F * guiScale * (1.06F - 0.06F * zoom)));
            float textWidth = GuiRenderContext.getTextWidth(SdfFonts.medium(), BANNER_MEASURE_TEXT, fontSize);
            float centerY = screenHeight * 0.5F;
            float height = (float)fontSize * 1.5F;
            float top = centerY - height * 0.5F;
            float borderWidth = 1.2F * guiScale;
            GuiRenderContext.setOpacity(255.0F * alpha);
            GuiDrawing.beginBatch(SdfFonts.medium());
            GuiDrawing.drawRoundedRect(0.0F, top, screenWidth, height, new Vector4f(0.0F), ColorUtils.packArgb(24, 24, 24, (double)Math.round(150.0F * alpha)));
            GuiDrawing.drawRoundedRect(
               0.0F, top - borderWidth, screenWidth, borderWidth, new Vector4f(0.0F), ColorUtils.packArgb(0, 0, 0, (double)Math.round(90.0F * alpha))
            );
            GuiDrawing.drawRoundedRect(
               0.0F, top + height, screenWidth, borderWidth, new Vector4f(0.0F), ColorUtils.packArgb(0, 0, 0, (double)Math.round(90.0F * alpha))
            );
            float textY = centerY - SdfFonts.medium().getRenderer().getVerticalCenter((float)fontSize) - 5.0F * guiScale;
            float textX = (screenWidth - textWidth) * 0.5F;
            int shadowColor = ColorUtils.packArgb(0, 0, 0, (double)Math.round(120.0F * alpha));
            int textColor = ColorUtils.withOpacity(BANNER_TEXT_COLOR, alpha);
            GuiDrawing.drawText(SdfFonts.medium(), BANNER_SHADOW_TEXT, textX + 1.5F * guiScale, textY + 1.5F * guiScale, fontSize, shadowColor);
            GuiDrawing.drawText(SdfFonts.medium(), BANNER_TEXT, textX, textY, fontSize, textColor);
            GuiDrawing.endBatch(SdfFonts.medium());
            GuiRenderContext.resetOpacity();
         }
      }
   }
}

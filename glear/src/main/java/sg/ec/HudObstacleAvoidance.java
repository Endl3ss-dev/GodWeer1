package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import sg.mx.BossHealthOverlayAccessor;

public final class HudObstacleAvoidance {
   private static final float OBSTACLE_PADDING = 8.0F;
   private static final int INITIAL_HORIZONTAL_SIDE = 0;
   private static final int NEUTRAL_HORIZONTAL_SIDE = 0;
   private static final float NANOS_PER_SECOND = 1.0E9F;
   private static final float MAX_DELTA_SECONDS = 0.25F;
   private static final float HIDE_THRESHOLD = 0.001F;
   private static long lastUpdateNanos;
   private static float tabLeft;
   private static float tabTop;
   private static float tabRight;
   private static float tabBottom;
   private static boolean hasTabBounds;
   private static float animatedObstacleBottom;
   private static float bossLeft;
   private static float bossTop;
   private static float bossRight;
   private static float bossBottom;
   private static boolean hasBossBounds;
   private static boolean enabled;
   private static boolean capturingPlayerList;
   private static final float RESERVE_THRESHOLD = 0.001F;
   private static final float BOTTOM_THRESHOLD = 0.001F;
   private static final float VISIBLE_THRESHOLD = 0.001F;
   private static final float OFFSET_THRESHOLD = 0.001F;
   private static final float TAB_PADDING = 8.0F;
   private static final float BOTTOM_PADDING = 8.0F;
   private static final float MIN_CAPTURE_WIDTH = 8.0F;
   private static final float MIN_CAPTURE_HEIGHT = 4.0F;
   private static final float BOSS_TAB_TOP = 3.0F;
   private static final float BOSS_ROW_HEIGHT = 19.0F;
   private static final float BOSS_HALF_WIDTH = 91.0F;
   private static final float SCREEN_CENTER = 0.5F;
   private static final float BOSS_TOP = 12.0F;
   private static final float BOSS_OVERLAP_TOP = 3.0F;
   private static final float BOSS_OVERLAP_ROW_HEIGHT = 19.0F;
   private static final float BOSS_OVERLAP_CENTER = 0.5F;
   private static final float BOSS_OVERLAP_TOP_MARGIN = 3.0F;
   private static final float BOSS_OVERLAP_BOTTOM_MARGIN = 11.0F;
   private static final float BOSS_OVERLAP_LEFT_HALF_WIDTH = 91.0F;
   private static final float BOSS_OVERLAP_RIGHT_HALF_WIDTH = 91.0F;
   private static final String RENDER_SETUP_ELEMENT_NAME = new String("hud_without_config");
   private static final float ELEMENT_VERTICAL_PADDING = 8.0F;
   private static final float ELEMENT_BOTTOM_MARGIN = 8.0F;
   private static final float SIDE_LEFT_GAP = 8.0F;
   private static final float SIDE_LEFT_MARGIN = 8.0F;
   private static final float SIDE_RIGHT_GAP = 8.0F;
   private static final float SIDE_RIGHT_MARGIN = 8.0F;
   private static final float ELEMENT_CENTER_FACTOR = 0.5F;
   private static final float OBSTACLE_CENTER_FACTOR = 0.5F;
   private static final float HORIZONTAL_MARGIN = 8.0F;
   private static final float HORIZONTAL_MARGIN_FACTOR = 0.5F;
   private static final float HORIZONTAL_LEFT_GAP = 8.0F;
   private static final float HORIZONTAL_RIGHT_GAP = 8.0F;
   private static final float VERTICAL_PADDING = 8.0F;
   private static final float SCREEN_BOTTOM_MARGIN = 8.0F;
   private static final float INTERSECTION_THRESHOLD = 0.001F;
   private static final float INTERSECTION_BOTTOM_PADDING = 8.0F;
   private static final float TAB_ANIMATION_SPEED = 14.0F;
   private static final float BOTTOM_ANIMATION_SPEED = 14.0F;
   private static final TimedAnimation tabVisibility = new TimedAnimation(0.0F, 14.0F, DoubleEasings.CUBIC_OUT);
   private static final TimedAnimation obstacleBottomAnimation = new TimedAnimation(0.0F, 14.0F, DoubleEasings.CUBIC_OUT);
   private static final Map<HudElement, HudObstacleAvoidance.ElementOffset> elementOffsets = new IdentityHashMap<>();
   private static float capturedLeft = Float.POSITIVE_INFINITY;
   private static float capturedTop = Float.POSITIVE_INFINITY;
   private static float capturedRight = Float.NEGATIVE_INFINITY;
   private static float capturedBottom = Float.NEGATIVE_INFINITY;

   public static float getGuiVerticalOffset(float x, float y, float width, float height) {
      Minecraft client = Minecraft.getInstance();
      if (client.getWindow() == null) {
         return 0.0F;
      } else {
         float guiScale = Math.max(1.0F, (float)client.getWindow().getGuiScale());
         return getVerticalOffset(x * guiScale, y * guiScale, width * guiScale, height * guiScale) / guiScale;
      }
   }

   private static int chooseHorizontalSide(float x, float width, float screenWidth, float obstacleLeft, float obstacleRight, int previousSide) {
      boolean fitsLeft = obstacleLeft - 8.0F - width >= 8.0F;
      boolean fitsRight = obstacleRight + 8.0F + width <= screenWidth - 8.0F;
      if (fitsLeft != fitsRight) {
         return fitsLeft ? -1 : 1;
      } else if (previousSide != 0) {
         return previousSide;
      } else {
         return x + width * 0.5F <= (obstacleLeft + obstacleRight) * 0.5F ? -1 : 1;
      }
   }

   private static float computeHorizontalOffset(float x, float width, float screenWidth, float obstacleLeft, float obstacleRight, int side) {
      float availableWidth = Math.max(0.0F, screenWidth - width);
      float margin = Math.min(8.0F, availableWidth * 0.5F);
      float targetX = side < 0 ? obstacleLeft - 8.0F - width : obstacleRight + 8.0F;
      return Math.clamp(targetX, margin, availableWidth - margin) - x;
   }

   private static float getBossBarBottom(Minecraft client) {
      if (client.gui.hud != null && client.getWindow() != null) {
         int bossCount;
         try {
            bossCount = ((BossHealthOverlayAccessor)client.gui.hud.getBossOverlay()).getBossBars().size();
         } catch (Throwable var8) {
            return 0.0F;
         }

         if (bossCount <= 0) {
            return 0.0F;
         } else {
            float guiScale = (float)client.getWindow().getGuiScale();
            int rowHeight = 10 + Math.max(1, 9);
            int heightLimit = Math.max(rowHeight, client.getWindow().getGuiScaledHeight() / (isTabObstacleVisible() ? 1 : 3));
            int visibleCount = 0;
            int rowBottom = 12;

            for (int index = 0; index < bossCount; index++) {
               visibleCount++;
               rowBottom += rowHeight;
               if (rowBottom >= heightLimit) {
                  break;
               }
            }

            return (float)(12 + (visibleCount - 1) * rowHeight + 5) * guiScale;
         }
      } else {
         return 0.0F;
      }
   }

   public static float getBossBarVerticalOffset(float x, float y, float width, float height) {
      Minecraft client = Minecraft.getInstance();
      if (client.getWindow() != null && client.gui.hud != null && !VisualEffectQueries.isSuppressed(VisualEffectEvent.Type.BOSSBAR)) {
         float measuredBossBottom = getBossBarBottom(client);
         if (measuredBossBottom <= 0.0F) {
            return 0.0F;
         } else {
            float guiScale = (float)client.getWindow().getGuiScale();
            int bossCount = ((BossHealthOverlayAccessor)client.gui.hud.getBossOverlay()).getBossBars().size();
            float tabOffset = getPlayerListVerticalOffset(3.0F, (float)bossCount * 19.0F) * guiScale;
            float centerX = (float)client.getWindow().getScreenWidth() * 0.5F;
            float top = 3.0F * guiScale + tabOffset;
            float bottom = measuredBossBottom + tabOffset + 11.0F * guiScale;
            return !(x + width <= centerX - 91.0F * guiScale) && !(x >= centerX + 91.0F * guiScale) && !(y >= bottom) && !(y + height <= top)
               ? Math.min(bottom - y, Math.max(0.0F, (float)client.getWindow().getScreenHeight() - height - y))
               : 0.0F;
         }
      } else {
         return 0.0F;
      }
   }

   public static boolean isTabObstacleVisible() {
      return enabled && tabVisibility.getValue() > 0.001F && hasTabBounds;
   }

   public static float getVerticalOffset(float x, float y, float width, float height) {
      if (isEnabled() && !(animatedObstacleBottom <= 1.0F) && !(width <= 1.0F) && !(height <= 1.0F)) {
         Minecraft client = Minecraft.getInstance();
         return client.getWindow() == null ? 0.0F : computeVerticalOffset(x, y, width, height, (float)client.getWindow().getScreenHeight());
      } else {
         return 0.0F;
      }
   }

   public static void update() {
      Minecraft client = Minecraft.getInstance();
      enabled = queryEnabled();
      if (!enabled) {
         tabVisibility.reset(0.0F);
         obstacleBottomAnimation.reset(0.0F);
         elementOffsets.clear();
         hasTabBounds = false;
         hasBossBounds = false;
         animatedObstacleBottom = 0.0F;
         capturingPlayerList = false;
         lastUpdateNanos = 0L;
      } else {
         long now = System.nanoTime();
         float deltaSeconds = lastUpdateNanos == 0L ? 0.0F : Math.clamp((float)(now - lastUpdateNanos) / 1.0E9F, 0.0F, 0.25F);
         lastUpdateNanos = now;
         boolean tabVisible = isPlayerListVisible(client);
         tabVisibility.update(tabVisible && hasTabBounds ? 1.0F : 0.0F);
         if (!tabVisible && tabVisibility.getValue() <= 0.001F) {
            hasTabBounds = false;
         }

         boolean reserveTabSpace = tabVisible || tabVisibility.getValue() > 0.001F;
         updateBossBarBounds(client, reserveTabSpace);
         float targetBottom = 0.0F;
         if (hasTabBounds && tabVisibility.getValue() > 0.001F) {
            targetBottom = Math.max(targetBottom, tabBottom);
         }

         if (hasBossBounds) {
            targetBottom = Math.max(targetBottom, bossBottom);
         }

         obstacleBottomAnimation.update(targetBottom);
         animatedObstacleBottom = obstacleBottomAnimation.getValue();
         if (client.getWindow() != null) {
            updateElementOffsets(client, tabVisible, deltaSeconds);
         }
      }
   }

   public static boolean isEnabled() {
      return enabled;
   }

   private static boolean isPlayerListVisible(Minecraft client) {
      if (client.player == null || client.options == null || client.getConnection() == null || client.level == null) {
         return false;
      } else if (!client.options.keyPlayerList.isDown()) {
         return false;
      } else if (!client.isLocalServer()) {
         return true;
      } else {
         int playerCount = client.getConnection().getListedOnlinePlayers().size();
         Objective listObjective = client.level.getScoreboard().getDisplayObjective(DisplaySlot.LIST);
         return playerCount > 1 || listObjective != null;
      }
   }

   private static boolean intersectsBossBars(float x, float y, float width, float height) {
      return hasBossBounds && !(bossBottom <= 1.0F) ? intersectsRectangle(x, y, width, height, bossLeft, bossTop, bossRight, bossBottom) : false;
   }

   private static boolean intersectsPlayerList(float x, float y, float width, float height) {
      return hasTabBounds && !(tabVisibility.getValue() <= 0.001F) ? intersectsRectangle(x, y, width, height, tabLeft, tabTop, tabRight, tabBottom) : false;
   }

   private static void updateBossBarBounds(Minecraft client, boolean reserveTabSpace) {
      hasBossBounds = false;
      bossLeft = 0.0F;
      bossTop = 0.0F;
      bossRight = 0.0F;
      bossBottom = 0.0F;
      if (client.getWindow() != null && !VisualEffectQueries.isSuppressed(VisualEffectEvent.Type.BOSSBAR)) {
         int bossCount;
         try {
            if (client.gui.hud == null) {
               return;
            }

            bossCount = ((BossHealthOverlayAccessor)client.gui.hud.getBossOverlay()).getBossBars().size();
         } catch (Throwable var8) {
            return;
         }

         if (bossCount > 0) {
            float measuredBossBottom = getBossBarBottom(client);
            if (!(measuredBossBottom <= 0.0F)) {
               float guiScale = (float)client.getWindow().getGuiScale();
               float tabOffset = 0.0F;
               if (reserveTabSpace && hasTabBounds) {
                  tabOffset = getPlayerListVerticalOffset(3.0F, (float)bossCount * 19.0F) * guiScale;
               }

               float halfWidth = 91.0F * guiScale;
               float centerX = (float)client.getWindow().getScreenWidth() * 0.5F;
               bossLeft = centerX - halfWidth;
               bossRight = centerX + halfWidth;
               bossTop = 12.0F * guiScale + tabOffset;
               bossBottom = measuredBossBottom + tabOffset;
               hasBossBounds = bossRight > bossLeft && bossBottom > bossTop;
            }
         }
      }
   }

   private static boolean intersectsObstacles(float x, float y, float width, float height) {
      return intersectsPlayerList(x, y, width, height) || intersectsBossBars(x, y, width, height);
   }

   public static void endPlayerListCapture() {
      capturingPlayerList = false;
      if (capturedRight > capturedLeft && capturedBottom > capturedTop) {
         Minecraft client = Minecraft.getInstance();
         if (client.getWindow() != null) {
            float guiScale = (float)client.getWindow().getGuiScale();
            tabLeft = capturedLeft * guiScale;
            tabTop = capturedTop * guiScale;
            tabRight = capturedRight * guiScale;
            tabBottom = capturedBottom * guiScale;
            hasTabBounds = true;
         }
      }
   }

   private static float computeVerticalOffset(float x, float y, float width, float height, float screenHeight) {
      if (!intersectsObstacles(x, y, width, height)) {
         return 0.0F;
      } else {
         float obstacleBottom = 0.0F;
         if (intersectsPlayerList(x, y, width, height)) {
            obstacleBottom = Math.max(obstacleBottom, tabBottom);
         }

         if (intersectsBossBars(x, y, width, height)) {
            obstacleBottom = Math.max(obstacleBottom, bossBottom);
         }

         float requestedOffset = Math.max(0.0F, Math.min(animatedObstacleBottom, obstacleBottom) + 8.0F - y);
         float availableHeight = Math.max(0.0F, screenHeight - 8.0F - (y + height));
         return Math.min(requestedOffset, availableHeight);
      }
   }

   public static void capturePlayerListFill(int left, int top, int right, int bottom) {
      if (capturingPlayerList) {
         float minX = (float)Math.min(left, right);
         float maxX = (float)Math.max(left, right);
         float minY = (float)Math.min(top, bottom);
         float maxY = (float)Math.max(top, bottom);
         if (!(maxX - minX < 8.0F) && !(maxY - minY < 4.0F)) {
            capturedLeft = Math.min(capturedLeft, minX);
            capturedTop = Math.min(capturedTop, minY);
            capturedRight = Math.max(capturedRight, maxX);
            capturedBottom = Math.max(capturedBottom, maxY);
         }
      }
   }

   private static void updateElementOffsets(Minecraft client, boolean tabVisible, float deltaSeconds) {
      HudLayout layout;
      try {
         layout = DimasikClient.getInstance().getManagers().getHudLayout();
      } catch (Throwable var16) {
         return;
      }

      if (layout != null) {
         float screenWidth = (float)client.getWindow().getScreenWidth();
         float screenHeight = (float)client.getWindow().getScreenHeight();
         elementOffsets.keySet().removeIf(var1x -> !layout.contains(var1x));

         for (HudElement element : layout) {
            if (!RENDER_SETUP_ELEMENT_NAME.equals(element.getName()) && !(element instanceof ScoreboardHud) && !layout.method_49__boolean(element)) {
               float width = element.уе();
               float height = element.у诶();
               if (!(width <= 1.0F) && !(height <= 1.0F)) {
                  float y = element.method_49__float();
                  float x = element.уЖ();
                  HudObstacleAvoidance.ElementOffset offset = elementOffsets.get(element);
                  float targetX = 0.0F;
                  float targetY = 0.0F;
                  boolean overlapsTab = tabVisible && hasTabBounds && intersectsRectangle(x, y, width, height, tabLeft, tabTop, tabRight, tabBottom);
                  if (overlapsTab) {
                     if (offset == null) {
                        offset = new HudObstacleAvoidance.ElementOffset();
                     }

                     offset.horizontalSide = chooseHorizontalSide(x, width, screenWidth, tabLeft, tabRight, offset.horizontalSide);
                     targetX = computeHorizontalOffset(x, width, screenWidth, tabLeft, tabRight, offset.horizontalSide);
                  } else if (intersectsBossBars(x, y, width, height)) {
                     targetY = Math.min(Math.max(0.0F, bossBottom + 8.0F - y), Math.max(0.0F, screenHeight - 8.0F - (y + height)));
                  }

                  if (offset == null) {
                     if (targetX == 0.0F && targetY == 0.0F) {
                        continue;
                     }

                     offset = new HudObstacleAvoidance.ElementOffset();
                  }

                  offset.horizontal.update(targetX, deltaSeconds);
                  offset.vertical.update(targetY, deltaSeconds);
                  if (targetX == 0.0F && targetY == 0.0F && offset.horizontal.isSettled(0.0F) && offset.vertical.isSettled(0.0F)) {
                     elementOffsets.remove(element);
                  } else {
                     elementOffsets.put(element, offset);
                  }
               } else {
                  elementOffsets.remove(element);
               }
            }
         }
      }
   }

   private static boolean queryEnabled() {
      try {
         VisualAnimationEvents.HudOffsetQuery event = new VisualAnimationEvents.HudOffsetQuery();
         DimasikClient.getInstance().getEventBus().post(event);
         return event.isEnabled();
      } catch (Throwable var1) {
         return false;
      }
   }

   public static float getElementYOffset(HudElement element) {
      if (isEnabled() && element != null) {
         HudObstacleAvoidance.ElementOffset offset = elementOffsets.get(element);
         return offset == null ? 0.0F : offset.vertical.value;
      } else {
         return 0.0F;
      }
   }

   private static boolean intersectsRectangle(float x, float y, float width, float height, float left, float top, float right, float bottom) {
      return x < right && x + width > left && y < bottom + 8.0F && y + height > top;
   }

   public static float getElementXOffset(HudElement element) {
      if (isEnabled() && element != null) {
         HudObstacleAvoidance.ElementOffset offset = elementOffsets.get(element);
         return offset == null ? 0.0F : offset.horizontal.value;
      } else {
         return 0.0F;
      }
   }

   public static float getPlayerListVerticalOffset(float y, float height) {
      if (!enabled) {
         return 0.0F;
      } else {
         float visibility = tabVisibility.getValue();
         if (!(visibility <= 0.001F) && hasTabBounds) {
            Minecraft client = Minecraft.getInstance();
            if (client.getWindow() == null) {
               return 0.0F;
            } else {
               float guiScale = Math.max(1.0F, (float)client.getWindow().getGuiScale());
               float measuredTabBottom = tabBottom / guiScale + 8.0F / guiScale;
               float requestedOffset = measuredTabBottom - y;
               if (requestedOffset <= 0.0F) {
                  return 0.0F;
               } else {
                  float availableHeight = (float)client.getWindow().getGuiScaledHeight() - 8.0F / guiScale - (y + height);
                  return Math.min(requestedOffset, Math.max(0.0F, availableHeight)) * visibility;
               }
            }
         } else {
            return 0.0F;
         }
      }
   }

   private HudObstacleAvoidance() {
   }

   public static void beginPlayerListCapture() {
      if (!enabled) {
         capturingPlayerList = false;
      } else {
         capturingPlayerList = true;
         capturedLeft = Float.POSITIVE_INFINITY;
         capturedTop = Float.POSITIVE_INFINITY;
         capturedRight = Float.NEGATIVE_INFINITY;
         capturedBottom = Float.NEGATIVE_INFINITY;
      }
   }

   private static final class DampedSpring {
      private static final float SPRING_FREQUENCY = 24.0F;
      private float value;
      private float velocity;
      private static final float DISPLACEMENT_FREQUENCY = 24.0F;
      private static final float NEGATIVE_FREQUENCY = -24.0F;
      private static final float VELOCITY_FREQUENCY = 24.0F;
      private static final float POSITION_TOLERANCE = 0.02F;
      private static final float VELOCITY_TOLERANCE = 0.1F;

      private void update(float target, float deltaSeconds) {
         float displacement = this.value - target;
         float dampedVelocity = this.velocity + 24.0F * displacement;
         float decay = (float)Math.exp((double)(-24.0F * deltaSeconds));
         this.value = target + (displacement + dampedVelocity * deltaSeconds) * decay;
         this.velocity = (this.velocity - 24.0F * dampedVelocity * deltaSeconds) * decay;
         if (this.isSettled(target)) {
            this.value = target;
            this.velocity = 0.0F;
         }
      }

      private boolean isSettled(float target) {
         return Math.abs(this.value - target) < 0.02F && Math.abs(this.velocity) < 0.1F;
      }
   }

   private static final class ElementOffset {
      private final HudObstacleAvoidance.DampedSpring horizontal = new HudObstacleAvoidance.DampedSpring();
      private final HudObstacleAvoidance.DampedSpring vertical = new HudObstacleAvoidance.DampedSpring();
      private int horizontalSide;
   }
}

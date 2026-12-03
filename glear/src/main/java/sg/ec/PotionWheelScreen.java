package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.lwjgl.glfw.GLFW;

public final class PotionWheelScreen extends Screen implements MinecraftAccess {
   private static final float з衣 = (float) (Math.PI * 2);
   private final PotionSwapModule module;
   private final int activationKey;
   private final PotionWheelRenderer renderer = new PotionWheelRenderer();
   private final float[] sectorHover = new float[8];
   private float openProgress;
   private float centerX;
   private float centerY;
   private float outerRadius;
   private float scale;
   private float mouseX;
   private float mouseY;
   private int selectedSector = -1;
   private int editingSector = -1;
   private boolean pickerOpen;
   private boolean closing;
   private boolean throwOnClose;
   private float deltaSeconds;
   private long lastFrameNanos = System.nanoTime();
   private static final String SCREEN_TITLE = new String("PotionSwap");
   private static final float REFERENCE_HEIGHT = 720.0F;
   private static final float MIN_SCALE = 0.85F;
   private static final float MAX_SCALE = 1.65F;
   private static final float CENTER_X_FRACTION = 0.5F;
   private static final float CENTER_Y_FRACTION = 0.5F;
   private static final float BASE_OUTER_RADIUS = 116.0F;
   private static final float CLOSE_PROGRESS_THRESHOLD = 0.008F;
   private static final float OPEN_OPACITY_SCALE = 255.0F;
   private static final float OUTER_BASE_SCALE = 0.76F;
   private static final float OUTER_ANIMATION_SCALE = 0.24F;
   private static final float BASE_INNER_RADIUS = 76.0F;
   private static final float FULL_SECTOR_ANGLE = (float) (Math.PI * 2);
   private static final float SECTOR_STAGGER = 0.16F;
   private static final float MIN_SECTOR_VISIBILITY = 0.002F;
   private static final float HOVER_RESPONSE = 15.0F;
   private static final float SECTOR_BASE_SCALE = 0.7F;
   private static final float SECTOR_ANIMATION_SCALE = 0.3F;
   private static final float HOVER_RADIUS_EXPANSION = 6.0F;
   private static final float START_ANGLE = (float) (-Math.PI / 2);
   private static final float OPEN_ANGLE_OFFSET = 0.34F;
   private static final float ICON_ANGLE_FRACTION = 0.5F;
   private static final float ICON_RADIUS_FRACTION = 0.5F;
   private static final float ITEM_BASE_SCALE = 1.22F;
   private static final float ITEM_START_SCALE = 0.48F;
   private static final float ITEM_ANIMATION_SCALE = 0.52F;
   private static final float ITEM_HOVER_GROWTH = 0.27F;
   private static final String EMPTY_SLOT_SYMBOL = new String("+");
   private static final float EMPTY_SLOT_Y_OFFSET = 8.0F;
   private static final float EMPTY_SLOT_FONT_SIZE = 16.0F;
   private static final float ITEM_X_OFFSET = 8.0F;
   private static final float ITEM_Y_OFFSET = 8.0F;
   private static final float CENTER_BASE_SCALE = 0.78F;
   private static final float CENTER_ANIMATION_SCALE = 0.22F;
   private static final float CENTER_RADIUS_INSET = 8.0F;
   private static final float CENTER_DIAMETER_FRACTION = 0.5F;
   private static final double CENTER_BOB_PERIOD_NANOS = 4.2E8;
   private static final float CENTER_BOB_AMPLITUDE = 0.035F;
   private static final float CENTER_ITEM_SCALE = 1.9F;
   private static final float CENTER_ITEM_X_OFFSET = 8.0F;
   private static final float CENTER_ITEM_Y_OFFSET = 13.0F;
   private static final float CENTER_ITEM_HALF_HEIGHT = 8.0F;
   private static final String UNAVAILABLE_HINT = new String("нет в инвентаре");
   private static final String RELEASE_HINT = new String("отпусти для броска");
   private static final float STATUS_Y_OFFSET = 26.0F;
   private static final float STATUS_FONT_SIZE = 8.0F;
   private static final String EDIT_HINT = new String("СКМ — добавить   •   ЛКМ — удалить   •   ПКМ — выбрать");
   private static final float EDIT_HINT_Y_GAP = 25.0F;
   private static final float EDIT_HINT_FONT_SIZE = 9.0F;
   private static final float PICKER_BLUR_RADIUS = 22.0F;
   private static final float PICKER_CORNER_RADIUS = 13.0F;
   private static final double PICKER_BLUR_ALPHA = 220.0;
   private static final float PICKER_FILL_CORNER_RADIUS = 13.0F;
   private static final double PICKER_FILL_ALPHA = 202.0;
   private static final float PICKER_OUTLINE_CORNER_RADIUS = 13.0F;
   private static final double PICKER_OUTLINE_ALPHA = 34.0;
   private static final String PICKER_TITLE = new String("Выбери зелье");
   private static final float PICKER_TITLE_X_PADDING = 12.0F;
   private static final float PICKER_TITLE_Y_PADDING = 10.0F;
   private static final float PICKER_TITLE_FONT_SIZE = 10.0F;
   private static final double PICKER_TITLE_ALPHA = 245.0;
   private static final String EMPTY_INVENTORY_HINT = new String("В инвентаре нет метательных зелий");
   private static final float EMPTY_HINT_X_FRACTION = 0.5F;
   private static final float EMPTY_HINT_Y_OFFSET = 43.0F;
   private static final float EMPTY_HINT_FONT_SIZE = 8.0F;
   private static final double EMPTY_HINT_ALPHA = 230.0;
   private static final float PICKER_CELL_CORNER_RADIUS = 8.0F;
   private static final double PICKER_CELL_HOVER_ALPHA = 235.0;
   private static final float PICKER_ITEM_HOVER_SCALE = 1.32F;
   private static final float PICKER_ITEM_SCALE = 1.14F;
   private static final float PICKER_ITEM_X_FRACTION = 0.5F;
   private static final float PICKER_ITEM_X_OFFSET = 8.0F;
   private static final float PICKER_ITEM_Y_FRACTION = 0.5F;
   private static final float PICKER_ITEM_Y_OFFSET = 8.0F;
   private static final float HUD_CLOSE_PROGRESS_THRESHOLD = 0.008F;
   private static final float CLOSING_OPACITY_SCALE = 255.0F;
   private static final float SELECTION_INNER_RADIUS = 35.0F;
   private static final float SELECTION_OUTER_MARGIN = 65.0F;
   private static final float SELECTION_ANGLE_OFFSET = (float) (Math.PI / 2);
   private static final float SELECTION_WRAP_ANGLE = (float) (Math.PI * 2);
   private static final float SELECTION_FULL_ANGLE = (float) (Math.PI * 2);
   private static final float PICKER_CURSOR_MARGIN = 7.0F;
   private static final float WHEEL_CURSOR_MARGIN = 11.0F;
   private static final float NANOS_PER_SECOND = 1.0E9F;
   private static final float MAX_FRAME_SECONDS = 0.05F;
   private static final float CLOSE_RESPONSE = 12.0F;
   private static final float OPEN_RESPONSE = 8.5F;
   private static final float SMOOTH_CUBIC_COEFFICIENT = 3.0F;
   private static final float OUT_BACK_CUBIC_COEFFICIENT = 2.70158F;
   private static final float OUT_BACK_QUADRATIC_COEFFICIENT = 1.70158F;
   private static final float PICKER_CELL_SIZE = 34.0F;
   private static final float PICKER_CELL_GAP = 5.0F;
   private static final float PICKER_HORIZONTAL_PADDING = 20.0F;
   private static final float PICKER_GRID_TOP_OFFSET = 37.0F;
   private static final float PICKER_BOTTOM_PADDING = 10.0F;
   private static final float PICKER_WHEEL_RIGHT_GAP = 18.0F;
   private static final float PICKER_SCREEN_MARGIN = 10.0F;
   private static final float PICKER_WHEEL_LEFT_GAP = 18.0F;
   private static final float PICKER_Y_CENTERING = 0.5F;
   private static final float TEXT_X_CENTERING = 0.5F;

   public PotionWheelScreen(PotionSwapModule module, int activationKey) {
      super(Component.literal(SCREEN_TITLE));
      this.module = module;
      this.activationKey = activationKey;
   }

   protected void extractPanorama(GuiGraphicsExtractor graphics, float partialTick) {
   }

   private float clamp01(float value) {
      return Math.clamp(value, 0.0F, 1.0F);
   }

   private void centered(String text, float centerX, float y, int fontSize, int color) {
      GuiRenderContext.drawText(SdfFonts.medium(), text, centerX - GuiRenderContext.getTextWidth(SdfFonts.medium(), text, fontSize) * 0.5F, y, fontSize, color);
   }

   public boolean keyPressed(KeyEvent event) {
      if (event.key() == 256) {
         this.finish(false);
         return true;
      } else {
         return super.keyPressed(event);
      }
   }

   private void updateAnimation() {
      long nowNanos = System.nanoTime();
      float frameSeconds = Math.clamp((float)(nowNanos - this.lastFrameNanos) / 1.0E9F, 0.0F, 0.05F);
      this.lastFrameNanos = nowNanos;
      this.deltaSeconds = frameSeconds;
      float targetProgress = this.closing ? 0.0F : 1.0F;
      float blend = 1.0F - (float)Math.exp((double)(-frameSeconds * (this.closing ? 12.0F : 8.5F)));
      this.openProgress = this.openProgress + (targetProgress - this.openProgress) * blend;
   }

   public void onClose() {
      this.finish(false);
   }

   private float outBack(float progress) {
      float offset = this.clamp01(progress) - 1.0F;
      return 1.0F + 2.70158F * offset * offset * offset + 1.70158F * offset * offset;
   }

   private int selectedAt(float mouseX, float mouseY) {
      float deltaX = mouseX - this.centerX;
      float deltaY = mouseY - this.centerY;
      float distance = (float)Math.sqrt((double)(deltaX * deltaX + deltaY * deltaY));
      if (!(distance < 35.0F * this.scale) && !(distance > this.outerRadius + 65.0F * this.scale)) {
         float angle = (float)Math.atan2((double)deltaY, (double)deltaX) + (float) (Math.PI / 2);
         if (angle < 0.0F) {
            angle += (float) (Math.PI * 2);
         }

         return Math.min(this.module.getWheelSlots().size() - 1, (int)(angle / (float) (Math.PI * 2) * (float)this.module.getWheelSlots().size()));
      } else {
         return -1;
      }
   }

   private void renderPicker(GuiGraphicsExtractor graphics) {
      List potions = this.module.getAvailablePotions();
      int itemCount = Math.min(15, potions.size());
      PotionWheelScreen.PickerLayout layout = this.pickerLayout(itemCount);
      GuiRenderContext.drawBlur(layout.x, layout.y, layout.width, layout.height, 22.0F, 13.0F * this.scale, ColorUtils.packArgb(255, 255, 255, 220.0));
      GuiRenderContext.drawRoundedRect(layout.x, layout.y, layout.width, layout.height, 13.0F * this.scale, ColorUtils.packArgb(4, 7, 12, 202.0));
      GuiRenderContext.drawOutline(layout.x, layout.y, layout.width, layout.height, this.scale, 13.0F * this.scale, ColorUtils.packArgb(116, 207, 248, 34.0));
      GuiRenderContext.drawText(
         SdfFonts.medium(),
         Localization.translate(PICKER_TITLE),
         layout.x + 12.0F * this.scale,
         layout.y + 10.0F * this.scale,
         Math.max(9, Math.round(10.0F * this.scale)),
         ColorUtils.packArgb(226, 244, 255, 245.0)
      );
      if (potions.isEmpty()) {
         this.centered(
            Localization.translate(EMPTY_INVENTORY_HINT),
            layout.x + layout.width * 0.5F,
            layout.y + 43.0F * this.scale,
            Math.max(7, Math.round(8.0F * this.scale)),
            ColorUtils.packArgb(113, 137, 157, 230.0)
         );
      } else {
         for (int index = 0; index < itemCount; index++) {
            float cellX = layout.cellX(index);
            float cellY = layout.cellY(index);
            boolean hovered = ScreenProjection.containsPoint(
               (double)this.mouseX, (double)this.mouseY, (double)cellX, (double)cellY, (double)layout.cell, (double)layout.cell
            );
            GuiRenderContext.drawRoundedRect(
               cellX,
               cellY,
               layout.cell,
               layout.cell,
               8.0F * this.scale,
               hovered ? ColorUtils.packArgb(18, 55, 76, 235.0) : ColorUtils.packArgb(16, 23, 34, 0.0)
            );
            float itemScale = this.scale * (hovered ? 1.32F : 1.14F);
            GuiRenderContext.drawItem(
               graphics,
               (ItemStack)potions.get(index),
               cellX + layout.cell * 0.5F - 8.0F * itemScale,
               cellY + layout.cell * 0.5F - 8.0F * itemScale,
               itemScale,
               false
            );
         }
      }
   }

   private void warpCursor(float pixelX, float pixelY) {
      double windowX = (double)(pixelX * (float)this.minecraft.getWindow().getScreenWidth()) / Math.max(1.0, (double)this.minecraft.getWindow().getWidth());
      double windowY = (double)(pixelY * (float)this.minecraft.getWindow().getScreenHeight()) / Math.max(1.0, (double)this.minecraft.getWindow().getHeight());
      GLFW.glfwSetCursorPos(this.minecraft.getWindow().handle(), windowX, windowY);
   }

   private int animatedColor(int red, int green, int blue, int alpha, float opacity) {
      return ColorUtils.packArgb(red, green, blue, (double)((float)alpha * this.clamp01(opacity)));
   }

   public boolean isPauseScreen() {
      return false;
   }

   private Vector2f clampMouse(Vector2f mouse) {
      if (!this.pickerOpen) {
         float deltaX = mouse.x - this.centerX;
         float deltaY = mouse.y - this.centerY;
         float distance = (float)Math.sqrt((double)(deltaX * deltaX + deltaY * deltaY));
         float maxRadius = this.outerRadius + 11.0F * this.scale;
         if (!(distance <= maxRadius) && distance != 0.0F) {
            float radialX = this.centerX + deltaX / distance * maxRadius;
            float radialY = this.centerY + deltaY / distance * maxRadius;
            this.warpCursor(radialX, radialY);
            return new Vector2f(radialX, radialY);
         } else {
            return mouse;
         }
      } else {
         PotionWheelScreen.PickerLayout layout = this.pickerLayout(Math.min(15, this.module.getAvailablePotions().size()));
         float margin = 7.0F * this.scale;
         float clampedX = Math.clamp(
            mouse.x,
            Math.min(this.centerX - this.outerRadius - margin, layout.x - margin),
            Math.max(this.centerX + this.outerRadius + margin, layout.x + layout.width + margin)
         );
         float clampedY = Math.clamp(
            mouse.y,
            Math.min(this.centerY - this.outerRadius - margin, layout.y - margin),
            Math.max(this.centerY + this.outerRadius + margin, layout.y + layout.height + margin)
         );
         if (clampedX != mouse.x || clampedY != mouse.y) {
            this.warpCursor(clampedX, clampedY);
         }

         return new Vector2f(clampedX, clampedY);
      }
   }

   private PotionWheelScreen.PickerLayout pickerLayout(int itemCount) {
      byte columns = 5;
      int rows = Math.max(1, (itemCount + columns - 1) / columns);
      float cellSize = 34.0F * this.scale;
      float gap = 5.0F * this.scale;
      float width = (float)columns * cellSize + (float)(columns - 1) * gap + 20.0F * this.scale;
      float height = 37.0F * this.scale + (float)rows * cellSize + (float)Math.max(0, rows - 1) * gap + 10.0F * this.scale;
      float x = this.centerX + this.outerRadius + 18.0F * this.scale;
      if (x + width > (float)this.minecraft.getWindow().getScreenWidth() - 10.0F * this.scale) {
         x = this.centerX - this.outerRadius - 18.0F * this.scale - width;
      }

      return new PotionWheelScreen.PickerLayout(x, this.centerY - height * 0.5F, width, height, cellSize, gap, columns);
   }

   public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
      Vector2f mouse = ScreenProjection.guiToPixels(event.x(), event.y());
      if (event.button() == 2) {
         this.selectedSector = this.module.addWheelSlot();
         return true;
      } else if (event.button() == 1 && this.selectedSector >= 0) {
         this.editingSector = this.selectedSector;
         this.pickerOpen = true;
         return true;
      } else if (event.button() == 0 && this.pickerOpen) {
         List potions = this.module.getAvailablePotions();
         int itemCount = Math.min(15, potions.size());
         int index = this.pickerLayout(itemCount).at(mouse.x, mouse.y, itemCount);
         if (index >= 0) {
            this.module.setWheelSlot(this.editingSector, (ItemStack)potions.get(index));
            this.pickerOpen = false;
            this.selectedSector = this.editingSector;
         }

         return true;
      } else if (event.button() == 0 && this.selectedSector >= 0) {
         this.module.removeWheelSlot(this.selectedSector);
         this.selectedSector = -1;
         return true;
      } else {
         return true;
      }
   }

   public void finish(boolean throwSelected) {
      if (!this.closing) {
         this.closing = true;
         this.throwOnClose = throwSelected && !this.pickerOpen;
         this.module.setClosingScreen(this);
         this.minecraft.gui.setScreen(null);
      }
   }

   private void renderWheel(GuiGraphicsExtractor graphics, float progress) {
      float expansion = this.outBack(progress);
      float animatedOuterRadius = this.outerRadius * (0.76F + 0.24F * expansion);
      float innerRadius = 76.0F * this.scale;
      ArrowWheelDrawing.drawBackground((float)this.minecraft.getWindow().getScreenWidth(), (float)this.minecraft.getWindow().getScreenHeight());
      this.renderer.captureBackground();
      int sectorCount = this.module.getWheelSlots().size();
      float sectorAngle = (float) (Math.PI * 2) / (float)sectorCount;

      for (int sector = 0; sector < sectorCount; sector++) {
         float delay = sectorCount == 1 ? 0.0F : 0.16F * (float)sector / ((float)sectorCount - 1.0F);
         float sectorProgress = this.clamp01((this.openProgress - delay) / (1.0F - delay));
         float visibility = this.smooth(sectorProgress);
         if (!(visibility < 0.002F)) {
            float sectorExpansion = this.outBack(sectorProgress);
            float hoverTarget = sector == this.selectedSector ? 1.0F : 0.0F;
            this.sectorHover[sector] = this.sectorHover[sector]
               + (hoverTarget - this.sectorHover[sector]) * (1.0F - (float)Math.exp((double)(-this.deltaSeconds * 15.0F)));
            float hover = this.sectorHover[sector];
            float sectorScale = 0.7F + 0.3F * sectorExpansion;
            float sectorInnerRadius = innerRadius * sectorScale;
            float sectorOuterRadius = animatedOuterRadius * sectorScale + hover * 6.0F * this.scale;
            float startAngle = (float) (-Math.PI / 2) + (float)sector * sectorAngle - (1.0F - visibility) * 0.34F;
            ItemStack stack = this.module.getWheelSlots().get(sector);
            boolean available = this.module.hasPotionInInventory(stack);
            ArrowWheelDrawing.drawSector(
               this.renderer,
               this.centerX,
               this.centerY,
               sectorInnerRadius,
               sectorOuterRadius,
               startAngle,
               sectorAngle,
               available,
               visibility,
               hover,
               this.scale
            );
            float iconAngle = startAngle + sectorAngle * 0.5F;
            float iconRadius = (sectorInnerRadius + sectorOuterRadius) * 0.5F;
            float itemScale = this.scale * 1.22F * (0.48F + 0.52F * sectorExpansion) * (1.0F + hover * 0.27F);
            float iconX = this.centerX + (float)Math.cos((double)iconAngle) * iconRadius;
            float iconY = this.centerY + (float)Math.sin((double)iconAngle) * iconRadius;
            if (stack.isEmpty()) {
               this.centered(
                  EMPTY_SLOT_SYMBOL,
                  iconX,
                  iconY - 8.0F * this.scale,
                  Math.max(12, Math.round(16.0F * this.scale)),
                  this.animatedColor(106, 132, 154, 220, visibility)
               );
            } else {
               GuiRenderContext.drawItem(graphics, stack, iconX - 8.0F * itemScale, iconY - 8.0F * itemScale, itemScale, false);
            }
         }
      }

      float centerScale = 0.78F + 0.22F * expansion;
      float centerDiameter = (innerRadius - 8.0F * this.scale) * 2.0F * centerScale;
      ArrowWheelDrawing.drawCenter(this.centerX, this.centerY, centerDiameter * 0.5F, this.scale, progress);
      ItemStack centerStack = this.centerStack();
      if (!centerStack.isEmpty()) {
         float bobScale = 1.0F + (float)Math.sin((double)System.nanoTime() / 4.2E8) * 0.035F;
         float centerItemScale = this.scale * 1.9F * centerScale * bobScale;
         GuiRenderContext.drawItem(
            graphics, centerStack, this.centerX - 8.0F * centerItemScale, this.centerY - 13.0F * this.scale - 8.0F * centerItemScale, centerItemScale, false
         );
      }

      this.centered(
         this.selectedSector >= 0 && !this.module.hasPotionInInventory(this.module.getWheelSlots().get(this.selectedSector))
            ? Localization.translate(UNAVAILABLE_HINT)
            : Localization.translate(RELEASE_HINT),
         this.centerX,
         this.centerY + 26.0F * this.scale,
         Math.max(7, Math.round(8.0F * this.scale)),
         this.animatedColor(104, 135, 158, 220, progress)
      );
      this.centered(
         Localization.translate(EDIT_HINT),
         this.centerX,
         this.centerY + animatedOuterRadius + 25.0F * this.scale,
         Math.max(8, Math.round(9.0F * this.scale)),
         this.animatedColor(142, 169, 190, 220, progress)
      );
   }

   public boolean renderClosing(GuiGraphicsExtractor graphics) {
      GuiRenderContext.setMatrix(new Matrix4f());
      GuiRenderContext.disableScissor();
      GuiRenderContext.resetOpacity();
      this.updateAnimation();
      if (this.openProgress < 0.008F) {
         if (this.throwOnClose) {
            this.module.startThrow(this.selectedSector);
         }

         return true;
      } else {
         float visibility = this.smooth(this.openProgress);
         GuiRenderContext.setOpacity(255.0F * visibility);
         this.renderWheel(graphics, visibility);
         GuiRenderContext.resetOpacity();
         return false;
      }
   }

   protected void extractMenuBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, int width, int height) {
   }

   private float smooth(float progress) {
      float clampedProgress = this.clamp01(progress);
      return clampedProgress * clampedProgress * (3.0F - 2.0F * clampedProgress);
   }

   public boolean keyReleased(KeyEvent event) {
      if (event.key() == this.activationKey) {
         this.finish(true);
         return true;
      } else {
         return super.keyReleased(event);
      }
   }

   public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
      GuiRenderContext.setMatrix(new Matrix4f());
      GuiRenderContext.disableScissor();
      GuiRenderContext.resetOpacity();
      float screenWidth = (float)this.minecraft.getWindow().getScreenWidth();
      float screenHeight = (float)this.minecraft.getWindow().getScreenHeight();
      this.scale = Math.clamp(screenHeight / 720.0F, 0.85F, 1.65F);
      this.centerX = screenWidth * 0.5F;
      this.centerY = screenHeight * 0.5F;
      this.outerRadius = 116.0F * this.scale;
      if (!this.closing) {
         Vector2f mouse = this.clampMouse(ScreenProjection.transformPixelPosition((float)mouseX, (float)mouseY));
         this.mouseX = mouse.x;
         this.mouseY = mouse.y;
      }

      this.updateAnimation();
      if (this.closing && this.openProgress < 0.008F) {
         int selection = this.selectedSector;
         boolean throwSelected = this.throwOnClose;
         this.minecraft.gui.setScreen(null);
         if (throwSelected) {
            this.module.startThrow(selection);
         }
      } else {
         this.selectedSector = this.closing ? this.selectedSector : (this.pickerOpen ? this.editingSector : this.selectedAt(this.mouseX, this.mouseY));
         float visibility = this.smooth(this.openProgress);
         GuiRenderContext.setOpacity(255.0F * visibility);
         this.renderWheel(graphics, visibility);
         if (this.pickerOpen) {
            this.renderPicker(graphics);
         }

         GuiRenderContext.resetOpacity();
      }
   }

   private ItemStack centerStack() {
      if (this.selectedSector >= 0 && this.selectedSector < this.module.getWheelSlots().size()) {
         ItemStack selectedStack = this.module.getWheelSlots().get(this.selectedSector);
         if (!selectedStack.isEmpty()) {
            return selectedStack;
         }
      }

      for (ItemStack stack : this.module.getWheelSlots()) {
         if (!stack.isEmpty()) {
            return stack;
         }
      }

      return ItemStack.EMPTY;
   }

   public boolean mouseReleased(MouseButtonEvent event) {
      if (event.button() == this.activationKey) {
         this.finish(true);
         return true;
      } else {
         return super.mouseReleased(event);
      }
   }

   private static record PickerLayout(float x, float y, float width, float height, float cell, float gap, int columns) {
      private int at(float mouseX, float mouseY, int itemCount) {
         for (int index = 0; index < itemCount; index++) {
            if (ScreenProjection.containsPoint(
               (double)mouseX, (double)mouseY, (double)this.cellX(index), (double)this.cellY(index), (double)this.cell, (double)this.cell
            )) {
               return index;
            }
         }

         return -1;
      }

      private float cellX(int index) {
         return this.x + 10.0F * (this.cell / 34.0F) + (float)(index % this.columns) * (this.cell + this.gap);
      }

      private float cellY(int index) {
         return this.y + 37.0F * (this.cell / 34.0F) + (float)(index / this.columns) * (this.cell + this.gap);
      }
   }
}

package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import sg.ec.compat.KeyEvent;
import sg.ec.compat.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.lwjgl.glfw.GLFW;

public final class ArrowWheelScreen extends Screen implements MinecraftAccess {
   private static final float тФ = (float) (Math.PI * 2);
   private final ArrowSwapModule module;
   private final int activationKey;
   private final PotionWheelRenderer renderer = new PotionWheelRenderer();
   private final float[] hoverProgress = new float[6];
   private float centerX;
   private float centerY;
   private float outerRadius;
   private float scale;
   private float openProgress;
   private float elapsedSeconds;
   private float labelProgress;
   private float selectionProgress = 1.0F;
   private int previousSelection = -1;
   private String selectedLabel = "";
   private int selectedIndex = -1;
   private boolean closing;
   private boolean applyOnClose;
   private long lastFrameNanos = System.nanoTime();
   private static final String хкЙ = new String("ArrowSwap");
   private static final float хкФ = 720.0F;
   private static final float хкЮ = 0.85F;
   private static final float хкъ = 1.55F;
   private static final float хкЛ = 0.5F;
   private static final float хкO = 0.5F;
   private static final float хкТ = 132.0F;
   private static final float хкЧ = 0.008F;
   private static final float хкв = 255.0F;
   private static final float хкж = 0.78F;
   private static final float хкщ = 0.22F;
   private static final float хк7 = 70.0F;
   private static final float хкl = (float) (Math.PI * 2);
   private static final float хко = 0.16F;
   private static final float хкЪ = 0.002F;
   private static final float хкй = 16.0F;
   private static final float хкЯ = 0.7F;
   private static final float хкЦ = 0.3F;
   private static final float хк4 = 6.0F;
   private static final float хкя = (float) (-Math.PI / 2);
   private static final float хк5 = 0.34F;
   private static final float хкэ = 0.5F;
   private static final float хк2 = 0.5F;
   private static final float хк6 = 4.0F;
   private static final float хк8 = 1.38F;
   private static final float хкю = 0.32F;
   private static final float хкм = 0.48F;
   private static final float хкь = 0.52F;
   private static final float хки = 16.0F;
   private static final String хке = new String("+");
   private static final float хкМ = 0.5F;
   private static final float хкч = 8.0F;
   private static final float хкп = 8.0F;
   private static final float хкЫ = 8.0F;
   private static final float хк诶 = 46.0F;
   private static final float хкБ = 0.82F;
   private static final float хк西 = 0.18F;
   private static final float хкК = 12.0F;
   private static final float хк弟 = 14.0F;
   private static final float хкО = 1.55F;
   private static final float хкВ = 0.75F;
   private static final float хкЬ = 0.25F;
   private static final float хкУ = 8.0F;
   private static final float хкб = 8.0F;
   private static final float хкС = 0.02F;
   private static final float хкд = 10.0F;
   private static final float хкИ = 28.0F;
   private static final float хк9 = 24.0F;
   private static final float хкк = 0.5F;
   private static final float хк3 = 14.0F;
   private static final float хк衣 = 12.0F;
   private static final float хкХ = 0.5F;
   private static final double хк1 = 230.0;
   private static final float хкн = 0.5F;
   private static final double хк_ = 100.0;
   private static final float хк0 = 0.5F;
   private static final float хку = 0.5F;
   private static final float хкI = 0.5F;
   private static final float хкы = 24.0F;
   private static final float хкш = 18.0F;
   private static final float хкц = (float) (Math.PI / 2);
   private static final float х3Е = (float) (Math.PI * 2);
   private static final float х3З = (float) (Math.PI * 2);
   private static final float х3Н = 12.0F;
   private static final float х3Щ = 1.0E9F;
   private static final float х3а = 0.05F;
   private static final float х3с = 12.0F;
   private static final float х3х = 8.5F;
   private static final float х3必 = 0.008F;
   private static final float х3П = 255.0F;
   private static final float х3ф = 3.0F;
   private static final float х3л = 2.70158F;
   private static final float х3Д = 1.70158F;

   public boolean isPauseScreen() {
      return false;
   }

   private float smooth(float progress) {
      float clamped = Math.clamp(progress, 0.0F, 1.0F);
      return clamped * clamped * (3.0F - 2.0F * clamped);
   }

   private void updateAnimation() {
      long nowNanos = System.nanoTime();
      this.elapsedSeconds = Math.clamp((float)(nowNanos - this.lastFrameNanos) / 1.0E9F, 0.0F, 0.05F);
      this.lastFrameNanos = nowNanos;
      float target = this.closing ? 0.0F : 1.0F;
      float speed = this.closing ? 12.0F : 8.5F;
      this.openProgress = this.openProgress + (target - this.openProgress) * (1.0F - (float)Math.exp((double)(-this.elapsedSeconds * speed)));
   }

   protected void extractPanorama(GuiGraphics graphics, float partialTick) {
   }

   public boolean renderClosing(GuiGraphics graphics) {
      GuiRenderContext.setMatrix(new Matrix4f());
      GuiRenderContext.disableScissor();
      GuiRenderContext.resetOpacity();
      this.updateAnimation();
      if (this.openProgress < 0.008F) {
         if (this.applyOnClose && this.selectedIndex >= 0) {
            this.module.selectEntry(this.selectedIndex);
         }

         return true;
      } else {
         float progress = this.smooth(this.openProgress);
         GuiRenderContext.setOpacity(255.0F * progress);
         this.renderWheel(graphics, progress);
         GuiRenderContext.resetOpacity();
         return false;
      }
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      return this.mouseClickedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 1, 0), false);
   }

   public boolean mouseClickedOriginalCompat(MouseButtonEvent event, boolean doubleClick) {
      if (event.button() == 0 && this.selectedIndex >= 0) {
         this.minecraft.setScreen(new ArrowItemPickerScreen(this.module, this.selectedIndex, this, this.activationKey));
         return true;
      } else if (event.button() == 0) {
         this.selectedIndex = this.module.addEntry();
         return true;
      } else if (event.button() == 1) {
         this.module.removeEntry(this.selectedIndex);
         if (this.selectedIndex >= this.module.getEntryCount()) {
            this.selectedIndex = this.module.getEntryCount() - 1;
         }

         return true;
      } else {
         return true;
      }
   }

   public void onClose() {
      this.finish(false);
   }

   private Vector2f clampMouse(Vector2f mouse) {
      float deltaX = mouse.x - this.centerX;
      float deltaY = mouse.y - this.centerY;
      float distance = (float)Math.sqrt((double)(deltaX * deltaX + deltaY * deltaY));
      float maximumRadius = this.outerRadius + 12.0F * this.scale;
      if (!(distance <= maximumRadius) && distance != 0.0F) {
         float x = this.centerX + deltaX / distance * maximumRadius;
         float y = this.centerY + deltaY / distance * maximumRadius;
         this.warpCursor(x, y);
         return new Vector2f(x, y);
      } else {
         return mouse;
      }
   }

   private void renderWheel(GuiGraphics graphics, float progress) {
      float screenWidth = (float)this.minecraft.getWindow().getScreenWidth();
      float screenHeight = (float)this.minecraft.getWindow().getScreenHeight();
      int count = this.module.getEntryCount();
      ArrowWheelDrawing.drawBackground(screenWidth, screenHeight);
      float backProgress = this.outBack(progress);
      float animatedOuterRadius = this.outerRadius * (0.78F + 0.22F * backProgress);
      float innerRadius = 70.0F * this.scale;
      float sectorAngle = (float) (Math.PI * 2) / (float)count;
      this.renderer.captureBackground();

      for (int index = 0; index < count; index++) {
         float sectorDelay = count <= 1 ? 0.0F : 0.16F * (float)index / ((float)count - 1.0F);
         float sectorProgress = Math.clamp((this.openProgress - sectorDelay) / (1.0F - sectorDelay), 0.0F, 1.0F);
         float easedSectorProgress = this.smooth(sectorProgress);
         if (!(easedSectorProgress < 0.002F)) {
            float sectorBackProgress = this.outBack(sectorProgress);
            float hoverTarget = index == this.selectedIndex ? 1.0F : 0.0F;
            this.hoverProgress[index] = this.hoverProgress[index]
               + (hoverTarget - this.hoverProgress[index]) * (1.0F - (float)Math.exp((double)(-this.elapsedSeconds * 16.0F)));
            float hover = this.hoverProgress[index];
            float radiusScale = 0.7F + 0.3F * sectorBackProgress;
            float sectorInnerRadius = innerRadius * radiusScale;
            float sectorOuterRadius = animatedOuterRadius * radiusScale + hover * 6.0F * this.scale;
            float startAngle = (float) (-Math.PI / 2) + (float)index * sectorAngle - (1.0F - easedSectorProgress) * 0.34F;
            boolean available = this.module.isAvailable(index);
            float middleAngle = startAngle + sectorAngle * 0.5F;
            ArrowWheelDrawing.drawSector(
               this.renderer,
               this.centerX,
               this.centerY,
               sectorInnerRadius,
               sectorOuterRadius,
               startAngle,
               sectorAngle,
               available,
               easedSectorProgress,
               hover,
               this.scale
            );
            float itemRadius = (sectorInnerRadius + sectorOuterRadius) * 0.5F + hover * 4.0F * this.scale;
            float itemX = this.centerX + (float)Math.cos((double)middleAngle) * itemRadius;
            float itemY = this.centerY + (float)Math.sin((double)middleAngle) * itemRadius;
            ItemStack stack = this.module.getEntry(index);
            float itemScale = this.scale * (1.38F + hover * 0.32F) * (0.48F + 0.52F * sectorBackProgress);
            if (stack.isEmpty()) {
               int placeholderSize = Math.max(12, Math.round(16.0F * this.scale));
               String placeholder = хке;
               GuiRenderContext.drawText(
                  SdfFonts.medium(),
                  placeholder,
                  itemX - GuiRenderContext.getTextWidth(SdfFonts.medium(), placeholder, placeholderSize) * 0.5F,
                  itemY - 8.0F * this.scale,
                  placeholderSize,
                  ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.DEACTIVE_TEXT), easedSectorProgress)
               );
            } else {
               GuiRenderContext.drawItem(graphics, stack, itemX - 8.0F * itemScale, itemY - 8.0F * itemScale, itemScale, false);
            }
         }
      }

      float centerRadius = 46.0F * this.scale * (0.82F + 0.18F * backProgress);
      ArrowWheelDrawing.drawCenter(this.centerX, this.centerY, centerRadius, this.scale, progress);
      if (this.selectedIndex != this.previousSelection) {
         this.previousSelection = this.selectedIndex;
         if (this.selectedIndex >= 0) {
            this.selectionProgress = 0.0F;
         }
      }

      this.selectionProgress = this.selectionProgress + (1.0F - this.selectionProgress) * (1.0F - (float)Math.exp((double)(-this.elapsedSeconds * 12.0F)));
      ItemStack selectedStack = this.selectedIndex >= 0 ? this.module.getEntry(this.selectedIndex) : ItemStack.EMPTY;
      if (!selectedStack.isEmpty()) {
         this.selectedLabel = selectedStack.getHoverName().getString();
      }

      float labelTarget = selectedStack.isEmpty() ? 0.0F : 1.0F;
      this.labelProgress = this.labelProgress + (labelTarget - this.labelProgress) * (1.0F - (float)Math.exp((double)(-this.elapsedSeconds * 14.0F)));
      if (!selectedStack.isEmpty()) {
         float easedSelection = this.smooth(this.selectionProgress);
         float selectedItemScale = 1.55F * this.scale * (0.75F + 0.25F * this.outBack(easedSelection));
         GuiRenderContext.drawItem(
            graphics, selectedStack, this.centerX - 8.0F * selectedItemScale, this.centerY - 8.0F * selectedItemScale, selectedItemScale, false
         );
      }

      if (this.labelProgress > 0.02F && !this.selectedLabel.isEmpty()) {
         int labelSize = Math.max(9, Math.round(10.0F * this.scale));
         float labelWidth = GuiRenderContext.getTextWidth(SdfFonts.medium(), this.selectedLabel, labelSize);
         float pillWidth = labelWidth + 28.0F * this.scale;
         float pillHeight = 24.0F * this.scale;
         float pillX = this.centerX - pillWidth * 0.5F;
         float pillY = this.centerY + this.outerRadius + 14.0F * this.scale;
         float previousOpacity = GuiRenderContext.getOpacity();
         GuiRenderContext.setOpacity(previousOpacity * this.labelProgress);
         GuiRenderContext.drawBlur(pillX, pillY, pillWidth, pillHeight, 12.0F, pillHeight * 0.5F, ColorUtils.packArgb(222, 229, 242, 230.0));
         GuiRenderContext.drawRoundedRect(pillX, pillY, pillWidth, pillHeight, pillHeight * 0.5F, ColorUtils.packArgb(7, 11, 19, 100.0));
         GuiRenderContext.drawText(
            SdfFonts.medium(),
            this.selectedLabel,
            this.centerX - labelWidth * 0.5F,
            pillY + pillHeight * 0.5F - (float)labelSize * 0.5F - 1.0F,
            labelSize,
            this.selectedIndex >= 0 && !this.module.isAvailable(this.selectedIndex)
               ? ThemeEditor.Я(ThemeColorRole.DEACTIVE_TEXT)
               : ThemeEditor.Я(ThemeColorRole.ACTIVE_TEXT)
         );
         GuiRenderContext.setOpacity(previousOpacity);
      }
   }

   private void warpCursor(float x, float y) {
      double windowX = (double)(x * (float)this.minecraft.getWindow().getScreenWidth()) / Math.max(1.0, (double)this.minecraft.getWindow().getWidth());
      double windowY = (double)(y * (float)this.minecraft.getWindow().getScreenHeight()) / Math.max(1.0, (double)this.minecraft.getWindow().getHeight());
      GLFW.glfwSetCursorPos(this.minecraft.getWindow().handle(), windowX, windowY);
   }

   protected void extractMenuBackground(GuiGraphics graphics, int left, int top, int right, int bottom) {
   }

   @Override
   public boolean keyPressed(int keyCode, int scancode, int modifiers) {
      return this.keyPressedOriginalCompat(new sg.ec.compat.KeyEvent(keyCode, scancode, 1, modifiers));
   }

   public boolean keyPressedOriginalCompat(KeyEvent event) {
      if (event.key() == 256) {
         this.finish(false);
         return true;
      } else {
         return super.keyPressed(event.key(), event.scancode(), event.modifiers());
      }
   }

   public ArrowWheelScreen(ArrowSwapModule module, int activationKey) {
      super(Component.literal(хкЙ));
      this.module = module;
      this.activationKey = activationKey;
   }

   public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
      GuiRenderContext.setMatrix(new Matrix4f());
      GuiRenderContext.disableScissor();
      GuiRenderContext.resetOpacity();
      float screenWidth = (float)this.minecraft.getWindow().getScreenWidth();
      float screenHeight = (float)this.minecraft.getWindow().getScreenHeight();
      this.scale = Math.clamp(screenHeight / 720.0F, 0.85F, 1.55F);
      this.centerX = (float)Math.round(screenWidth * 0.5F);
      this.centerY = (float)Math.round(screenHeight * 0.5F);
      this.outerRadius = 132.0F * this.scale;
      Vector2f mouse = this.clampMouse(ScreenProjection.transformPixelPosition((float)mouseX, (float)mouseY));
      this.updateAnimation();
      if (this.closing && this.openProgress < 0.008F) {
         int selection = this.selectedIndex;
         boolean apply = this.applyOnClose;
         this.minecraft.setScreen(null);
         if (apply && selection >= 0) {
            this.module.selectEntry(selection);
         }
      } else {
         if (!this.closing) {
            this.selectedIndex = this.selectedAt(mouse.x, mouse.y);
         }

         float progress = this.smooth(this.openProgress);
         GuiRenderContext.setOpacity(255.0F * progress);
         this.renderWheel(graphics, progress);
         GuiRenderContext.resetOpacity();
      }
   }

   private float outBack(float progress) {
      float shifted = Math.clamp(progress, 0.0F, 1.0F) - 1.0F;
      return 1.0F + 2.70158F * shifted * shifted * shifted + 1.70158F * shifted * shifted;
   }

   private int animatedColor(int red, int green, int blue, int alpha, float opacity) {
      return ColorUtils.packArgb(red, green, blue, (double)((float)alpha * Math.clamp(opacity, 0.0F, 1.0F)));
   }

   public void finish(boolean apply) {
      if (!this.closing) {
         this.closing = true;
         this.applyOnClose = apply;
         this.module.setClosingWheel(this);
         this.minecraft.setScreen(null);
      }
   }

   @Override
   public boolean keyReleased(int keyCode, int scancode, int modifiers) {
      return this.keyReleasedOriginalCompat(new sg.ec.compat.KeyEvent(keyCode, scancode, 0, modifiers));
   }

   public boolean keyReleasedOriginalCompat(KeyEvent event) {
      if (event.key() == this.activationKey) {
         this.finish(true);
         return true;
      } else {
         return super.keyReleased(event.key(), event.scancode(), event.modifiers());
      }
   }

   private int selectedAt(float mouseX, float mouseY) {
      int count = this.module.getEntryCount();
      if (count <= 0) {
         return -1;
      } else {
         float deltaX = mouseX - this.centerX;
         float deltaY = mouseY - this.centerY;
         float distance = (float)Math.sqrt((double)(deltaX * deltaX + deltaY * deltaY));
         if (!(distance < 24.0F * this.scale) && !(distance > this.outerRadius + 18.0F * this.scale)) {
            float angle = (float)Math.atan2((double)deltaY, (double)deltaX) + (float) (Math.PI / 2);
            if (angle < 0.0F) {
               angle += (float) (Math.PI * 2);
            }

            return Math.min(count - 1, (int)(angle / (float) (Math.PI * 2) * (float)count));
         } else {
            return -1;
         }
      }
   }
}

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

public final class AutoSwapWheelScreen extends Screen implements MinecraftAccess {
   private static final int АД = 3;
   private static final float т衣 = 0.0F;
   private final AutoSwapModule module;
   private final int activationKey;
   private final PotionWheelRenderer renderer = new PotionWheelRenderer();
   private final float[] hoverProgress = new float[3];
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
   private long lastFrameNanos = System.nanoTime();
   private static final String аП弟 = new String("AutoSwap");
   private static final float аПО = 720.0F;
   private static final float аПВ = 0.85F;
   private static final float аПЬ = 1.55F;
   private static final float аПУ = 0.5F;
   private static final float аПб = 0.5F;
   private static final float аПС = 132.0F;
   private static final float аПд = 0.008F;
   private static final float аПИ = 255.0F;
   private static final float аП9 = 0.78F;
   private static final float аПк = 0.22F;
   private static final float аП3 = 70.0F;
   private static final float аП衣 = (float) (Math.PI * 2.0 / 3.0);
   private static final float аПХ = 0.16F;
   private static final float аП1 = 0.002F;
   private static final float аПн = 16.0F;
   private static final float аП_ = 0.7F;
   private static final float аП0 = 0.3F;
   private static final float аПу = 6.0F;
   private static final float аПI = (float) (-Math.PI / 2);
   private static final float аПы = 0.34F;
   private static final float аПш = 0.5F;
   private static final float аПц = 0.5F;
   private static final float афЕ = 4.0F;
   private static final float афЗ = 1.38F;
   private static final float афН = 0.32F;
   private static final float афЩ = 0.48F;
   private static final float афа = 0.52F;
   private static final float афс = 16.0F;
   private static final String афх = new String("+");
   private static final float аф必 = 0.5F;
   private static final float афП = 8.0F;
   private static final float афф = 8.0F;
   private static final float афл = 8.0F;
   private static final float афД = 46.0F;
   private static final float афШ = 0.82F;
   private static final float афР = 0.18F;
   private static final float афз = 12.0F;
   private static final float афр = 14.0F;
   private static final float афГ = 1.55F;
   private static final float афт = 0.75F;
   private static final float афА = 0.25F;
   private static final float афг = 8.0F;
   private static final float афЖ = 8.0F;
   private static final float афЭ = 0.02F;
   private static final float афЙ = 10.0F;
   private static final float афФ = 28.0F;
   private static final float афЮ = 24.0F;
   private static final float афъ = 0.5F;
   private static final float афЛ = 14.0F;
   private static final float афO = 12.0F;
   private static final float афТ = 0.5F;
   private static final double афЧ = 230.0;
   private static final float афв = 0.5F;
   private static final double афж = 100.0;
   private static final float афщ = 0.5F;
   private static final float аф7 = 0.5F;
   private static final float афl = 0.5F;
   private static final float афо = 24.0F;
   private static final float афЪ = 18.0F;
   private static final float афй = (float) (Math.PI / 2);
   private static final float афЯ = (float) (Math.PI * 2);
   private static final float афЦ = (float) (Math.PI * 2);
   private static final float аф4 = 3.0F;
   private static final float афя = 12.0F;
   private static final float аф5 = 1.0E9F;
   private static final float афэ = 0.05F;
   private static final float аф2 = 12.0F;
   private static final float аф6 = 8.5F;
   private static final float аф8 = 0.008F;
   private static final float афю = 255.0F;
   private static final float афм = 3.0F;
   private static final float афь = 2.70158F;
   private static final float афи = 1.70158F;

   public void finish(boolean apply) {
      if (!this.closing) {
         this.closing = true;
         this.module.setClosingWheel(this);
         this.minecraft.setScreen(null);
         if (apply && this.selectedIndex >= 0) {
            this.module.selectEntry(this.selectedIndex);
         }
      }
   }

   private void renderWheel(GuiGraphics graphics, float progress) {
      float screenWidth = (float)this.minecraft.getWindow().getScreenWidth();
      float screenHeight = (float)this.minecraft.getWindow().getScreenHeight();
      ArrowWheelDrawing.drawBackground(screenWidth, screenHeight);
      float backProgress = this.outBack(progress);
      float animatedOuterRadius = this.outerRadius * (0.78F + 0.22F * backProgress);
      float innerRadius = 70.0F * this.scale;
      float sectorAngle = (float) (Math.PI * 2.0 / 3.0);
      this.renderer.captureBackground();

      for (int index = 0; index < 3; index++) {
         float sectorDelay = 0.16F * (float)index / 2.0F;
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
               String placeholder = афх;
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

   protected void extractPanorama(GuiGraphics graphics, float partialTick) {
   }

   private float smooth(float progress) {
      float clamped = Math.clamp(progress, 0.0F, 1.0F);
      return clamped * clamped * (3.0F - 2.0F * clamped);
   }

   private void warpCursor(float x, float y) {
      double windowX = (double)(x * (float)this.minecraft.getWindow().getScreenWidth()) / Math.max(1.0, (double)this.minecraft.getWindow().getWidth());
      double windowY = (double)(y * (float)this.minecraft.getWindow().getScreenHeight()) / Math.max(1.0, (double)this.minecraft.getWindow().getHeight());
      GLFW.glfwSetCursorPos(this.minecraft.getWindow().handle(), windowX, windowY);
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

   private void updateAnimation() {
      long nowNanos = System.nanoTime();
      this.elapsedSeconds = Math.clamp((float)(nowNanos - this.lastFrameNanos) / 1.0E9F, 0.0F, 0.05F);
      this.lastFrameNanos = nowNanos;
      float target = this.closing ? 0.0F : 1.0F;
      float speed = this.closing ? 12.0F : 8.5F;
      this.openProgress = this.openProgress + (target - this.openProgress) * (1.0F - (float)Math.exp((double)(-this.elapsedSeconds * speed)));
   }

   private int selectedAt(float mouseX, float mouseY) {
      float deltaX = mouseX - this.centerX;
      float deltaY = mouseY - this.centerY;
      float distance = (float)Math.sqrt((double)(deltaX * deltaX + deltaY * deltaY));
      if (!(distance < 24.0F * this.scale) && !(distance > this.outerRadius + 18.0F * this.scale)) {
         float angle = (float)Math.atan2((double)deltaY, (double)deltaX) + (float) (Math.PI / 2);
         if (angle < 0.0F) {
            angle += (float) (Math.PI * 2);
         }

         return Math.min(2, (int)(angle / (float) (Math.PI * 2) * 3.0F));
      } else {
         return -1;
      }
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

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      return this.mouseClickedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 1, 0), false);
   }

   public boolean mouseClickedOriginalCompat(MouseButtonEvent event, boolean doubleClick) {
      if ((event.button() == 0 || event.button() == 1) && this.selectedIndex >= 0) {
         if (event.button() == 0 && !this.module.getEntry(this.selectedIndex).isEmpty()) {
            this.finish(true);
         } else {
            this.minecraft.setScreen(new AutoSwapItemPickerScreen(this.module, this.selectedIndex, this, this.activationKey));
         }
      }

      return true;
   }

   protected void extractMenuBackground(GuiGraphics graphics, int left, int top, int right, int bottom) {
   }

   private float outBack(float progress) {
      float shifted = Math.clamp(progress, 0.0F, 1.0F) - 1.0F;
      return 1.0F + 2.70158F * shifted * shifted * shifted + 1.70158F * shifted * shifted;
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

   public AutoSwapWheelScreen(AutoSwapModule module, int activationKey) {
      super(Component.literal(аП弟));
      this.module = module;
      this.activationKey = activationKey;
   }

   public void selectAndFinish(int entryIndex) {
      this.selectedIndex = entryIndex;
      this.finish(true);
   }

   public boolean renderClosing(GuiGraphics graphics) {
      GuiRenderContext.setMatrix(new Matrix4f());
      GuiRenderContext.disableScissor();
      GuiRenderContext.resetOpacity();
      this.updateAnimation();
      if (this.openProgress < 0.008F) {
         return true;
      } else {
         float progress = this.smooth(this.openProgress);
         GuiRenderContext.setOpacity(255.0F * progress);
         this.renderWheel(graphics, progress);
         GuiRenderContext.resetOpacity();
         return false;
      }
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
         this.minecraft.setScreen(null);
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

   public boolean isPauseScreen() {
      return false;
   }

   private int animatedColor(int red, int green, int blue, int alpha, float opacity) {
      return ColorUtils.packArgb(red, green, blue, (double)((float)alpha * Math.clamp(opacity, 0.0F, 1.0F)));
   }

   public void onClose() {
      this.finish(false);
   }
}

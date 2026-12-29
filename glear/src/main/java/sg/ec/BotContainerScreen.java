package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import sg.ec.compat.CharacterEvent;
import sg.ec.compat.KeyEvent;
import sg.ec.compat.MouseButtonEvent;
import sg.ec.compat.PreeditEvent;
public final class BotContainerScreen extends Screen {
   private final BotClientWorld world;
   private final AbstractContainerScreen<?> container;
   private boolean releasedForControl;
   private boolean removed;

   @Override
   public boolean mouseReleased(double mouseX, double mouseY, int button) {
      return this.mouseReleasedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 0, 0));
   }

   public boolean mouseReleasedOriginalCompat(MouseButtonEvent event) {
      return this.valid() && this.call(() -> this.container.mouseReleased(event.x(), event.y(), event.button()));
   }

   private void run(Runnable action) {
      BotWorldContexts.runWithIsolatedScreen(this.world, action);
   }

   public void extractBackground(GuiGraphics extractor, int mouseX, int mouseY, float partialTick) {
      if (this.valid()) {
         this.run(() -> this.container.renderBackground(extractor, mouseX, mouseY, partialTick));
      }
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
      return this.valid() && this.call(() -> this.container.mouseScrolled(mouseX, mouseY, horizontal, vertical));
   }

   public void afterMouseMove() {
      if (this.valid()) {
         this.run(this.container::afterMouseMove);
      }
   }

   public void removed() {
      if (!this.removed && !this.releasedForControl) {
         this.removed = true;
         if (this.world.screen == this.container) {
            this.world.screen = null;
         }

         if (this.world.player != null) {
            this.run(() -> BotContainerPresentation.withSuppressedClose(() -> {
                  if (!this.world.session.isClosed() && this.world.player.containerMenu == this.container.getMenu()) {
                     this.world.player.closeContainer();
                  }

                  this.container.removed();
               }));
         }
      }
   }

   private <T> T call(Supplier<T> action) {
      AtomicReference result = new AtomicReference();
      this.run(() -> result.set(action.get()));
      return (T)result.get();
   }

   boolean owns(BotClientWorld world) {
      return this.world == world;
   }

   boolean isRemoved() {
      return this.removed;
   }

   @Override
   public boolean keyPressed(int keyCode, int scancode, int modifiers) {
      return this.keyPressedOriginalCompat(new sg.ec.compat.KeyEvent(keyCode, scancode, 1, modifiers));
   }

   public boolean keyPressedOriginalCompat(KeyEvent event) {
      return this.valid() && this.call(() -> this.container.keyPressed(event.key(), event.scancode(), event.modifiers()));
   }

   public void render(GuiGraphics extractor, int mouseX, int mouseY, float partialTick) {
      if (this.valid()) {
         this.run(() -> this.container.render(extractor, mouseX, mouseY, partialTick));
      }
   }

   public void onClose() {
      BotContainerPresentation.onContainerClosed(this.world);
      this.minecraft.setScreen(null);
   }

   public boolean isInGameUi() {
      return true;
   }

   void releaseForControl() {
      this.releasedForControl = true;
   }

   public List<? extends GuiEventListener> children() {
      return this.container.children();
   }

   public boolean preeditUpdated(PreeditEvent event) {
      return false; // Порт 1.21.4: Screen.preeditUpdated отсутствует (IME поддержан позже)
   }

   boolean belongsTo(Set<BotSession> sessions) {
      return sessions.contains(this.world.session);
   }

   @Override
   public boolean charTyped(char codePoint, int modifiers) {
      return this.charTypedOriginalCompat(new sg.ec.compat.CharacterEvent(codePoint, modifiers));
   }

   public boolean charTypedOriginalCompat(CharacterEvent event) {
      return this.valid() && this.call(() -> this.container.charTyped((char) event.codepoint(), event.modifiers()));
   }

   protected void init() {
      this.run(() -> this.container.init(this.width, this.height));
   }

   public void afterMouseAction() {
      if (this.valid()) {
         this.run(this.container::afterMouseAction);
      }
   }

   @Override
   public boolean keyReleased(int keyCode, int scancode, int modifiers) {
      return this.keyReleasedOriginalCompat(new sg.ec.compat.KeyEvent(keyCode, scancode, 0, modifiers));
   }

   public boolean keyReleasedOriginalCompat(KeyEvent event) {
      return this.valid() && this.call(() -> this.container.keyReleased(event.key(), event.scancode(), event.modifiers()));
   }

   public void tick() {
      if (!this.valid()) {
         this.minecraft.setScreen(null);
      } else {
         this.run(this.container::tick);
      }
   }

   boolean matches(BotClientWorld world, AbstractContainerScreen<?> container) {
      return this.owns(world) && this.container == container;
   }

   @Override
   public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
      return this.mouseDraggedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 1, 0), dragX, dragY);
   }

   public boolean mouseDraggedOriginalCompat(MouseButtonEvent event, double deltaX, double deltaY) {
      return this.valid() && this.call(() -> this.container.mouseDragged(event.x(), event.y(), event.button(), deltaX, deltaY));
   }

   public boolean isPauseScreen() {
      return false;
   }

   BotContainerScreen(BotClientWorld world, AbstractContainerScreen<?> container) {
      super(container.getTitle());
      this.world = world;
      this.container = container;
   }

   public void mouseMoved(double mouseX, double mouseY) {
      if (this.valid()) {
         this.run(() -> this.container.mouseMoved(mouseX, mouseY));
      }
   }

   public void added() {
      if (this.valid()) {
         this.run(this.container::added);
      }
   }

   boolean valid() {
      return !this.world.session.isClosed()
         && this.world.player != null
         && this.world.player.containerMenu == this.container.getMenu()
         && (this.releasedForControl || this.world.screen == this.container);
   }

   public void afterKeyboardAction() {
      if (this.valid()) {
         this.run(this.container::afterKeyboardAction);
      }
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      return this.mouseClickedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 1, 0), false);
   }

   public boolean mouseClickedOriginalCompat(MouseButtonEvent event, boolean doubleClick) {
      return this.valid() && this.call(() -> this.container.mouseClicked(event.x(), event.y(), event.button()));
   }
}

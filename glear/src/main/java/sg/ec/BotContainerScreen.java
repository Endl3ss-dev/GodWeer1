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
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.PreeditEvent;
public final class BotContainerScreen extends Screen {
   private final BotClientWorld world;
   private final AbstractContainerScreen<?> container;
   private boolean releasedForControl;
   private boolean removed;

   public boolean mouseReleased(MouseButtonEvent event) {
      return this.valid() && this.call(() -> this.container.mouseReleased(event));
   }

   private void run(Runnable action) {
      BotWorldContexts.runWithIsolatedScreen(this.world, action);
   }

   public void extractBackground(GuiGraphicsExtractor extractor, int mouseX, int mouseY, float partialTick) {
      if (this.valid()) {
         this.run(() -> this.container.extractBackground(extractor, mouseX, mouseY, partialTick));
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

   public boolean keyPressed(KeyEvent event) {
      return this.valid() && this.call(() -> this.container.keyPressed(event));
   }

   public void extractRenderState(GuiGraphicsExtractor extractor, int mouseX, int mouseY, float partialTick) {
      if (this.valid()) {
         this.run(() -> this.container.extractRenderState(extractor, mouseX, mouseY, partialTick));
      }
   }

   public void onClose() {
      BotContainerPresentation.onContainerClosed(this.world);
      this.minecraft.gui.setScreen(null);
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
      return this.valid() && this.call(() -> this.container.preeditUpdated(event));
   }

   boolean belongsTo(Set<BotSession> sessions) {
      return sessions.contains(this.world.session);
   }

   public boolean charTyped(CharacterEvent event) {
      return this.valid() && this.call(() -> this.container.charTyped(event));
   }

   protected void init() {
      this.run(() -> this.container.init(this.width, this.height));
   }

   public void afterMouseAction() {
      if (this.valid()) {
         this.run(this.container::afterMouseAction);
      }
   }

   public boolean keyReleased(KeyEvent event) {
      return this.valid() && this.call(() -> this.container.keyReleased(event));
   }

   public void tick() {
      if (!this.valid()) {
         this.minecraft.gui.setScreen(null);
      } else {
         this.run(this.container::tick);
      }
   }

   boolean matches(BotClientWorld world, AbstractContainerScreen<?> container) {
      return this.owns(world) && this.container == container;
   }

   public boolean mouseDragged(MouseButtonEvent event, double deltaX, double deltaY) {
      return this.valid() && this.call(() -> this.container.mouseDragged(event, deltaX, deltaY));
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

   public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
      return this.valid() && this.call(() -> this.container.mouseClicked(event, doubleClick));
   }
}

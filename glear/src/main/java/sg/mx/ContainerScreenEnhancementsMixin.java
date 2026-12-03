package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.HopperMenu;
import net.minecraft.world.inventory.ShulkerBoxMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.misc.AhHelperModule;
import sg.ec.AuctionMenuParser;
import sg.ec.misc.AutoJoinerModule;
import sg.ec.BotWorldContexts;
import sg.ec.DimasikClient;
import sg.ec.misc.EcExploitModule;
import sg.ec.ElapsedTimer;
import sg.ec.autobuy.FunTimeModule;
import sg.ec.FuntimeItemCatalog;
import sg.ec.GuiRenderContext;
import sg.ec.HoveredSlotEvent;
import sg.ec.misc.ItemScrollerModule;
import sg.ec.ItemSearchAliases;
import sg.ec.render.ShulkerViewModule;
import sg.ec.ThemeColorRole;
import sg.ec.ThemeEditor;
import sg.ec.UnhookState;

@Mixin({AbstractContainerScreen.class})
public abstract class ContainerScreenEnhancementsMixin extends Screen {
   @Shadow
   protected int leftPos;
   @Shadow
   protected int topPos;
   @Shadow
   protected int imageWidth;
   @Shadow
   @Final
   protected int imageHeight;
   @Shadow
   protected Slot hoveredSlot;
   @Unique
   private Button takeAllButton;
   @Unique
   private Button putAllButton;
   @Unique
   private Button throwAllButton;
   @Unique
   private EditBox itemSearchBox;
   @Unique
   private final ArrayDeque<ContainerScreenEnhancementsMixin.SortOperation> sortOps = new ArrayDeque<>();
   @Unique
   private final List<ContainerScreenEnhancementsMixin.SortAnimation> sortAnims = new ArrayList<>();
   @Unique
   private static final long SORT_ANIM_MS = 180L;
   @Unique
   private long lastSortOpAt;
   @Unique
   private String itemSearchQuery = "";
   private static final String TAKE_LABEL = new String("Взять");
   @Unique
   private Button autoBuyButton;
   @Unique
   private Button autoJoinerStopButton;
   @Unique
   private long lastHoveredDropAt;
   @Unique
   private final ElapsedTimer itemScrollerTimer = new ElapsedTimer();
   @Unique
   private ContainerScreenEnhancementsMixin.BulkAction pendingAction = ContainerScreenEnhancementsMixin.BulkAction.NONE;
   @Unique
   private long lastBulkActionAt;
   @Unique
   private static final int BULK_BATCH_SIZE = 2;
   @Unique
   private static final long BULK_INTERVAL_MS = 50L;
   private static final String PUT_LABEL = new String("Сложить");
   private static final String THROW_LABEL = new String("Выбросить");
   private static final String STOP_AUTO_JOINER_LABEL = new String("Остановить AutoJoiner");
   private static final String SEARCH_LABEL = new String("Поиск");
   private static final String SORT_LABEL = new String("⇅");
   private static final String AUTO_BUY_ON_LABEL = new String("Авто-бай: ВКЛ");
   private static final float SORT_ANIMATION_DURATION = 180.0F;
   private static final double SORT_ARC_PI = Math.PI;
   private static final float SORT_ARC_HEIGHT = 6.0F;
   private static final long SORT_INTERVAL_MS = 50L;
   private static final long SORT_ADVANCE_MS = 50L;
   private static final long SORT_CATCHUP_MS = 80L;
   private static final int MATCH_ALPHA = 1711276032;
   private static final int RGB_MASK = 16777215;
   private static final int DIM_COLOR = -1728053248;
   private static final String AUTO_BUY_OFF_LABEL = new String("Авто-бай: ВЫКЛ");
   private static final String AUTO_BUY_ON_UPDATE_LABEL = new String("Авто-бай: ВКЛ");
   private static final long BULK_TICK_INTERVAL_MS = 50L;
   private static final String AUTO_BUY_OFF_UPDATE_LABEL = new String("Авто-бай: ВЫКЛ");
   private static final String REALLY_WORLD_MODE = new String("ReallyWorld");
   private static final long HOVER_DROP_INTERVAL_MS = 50L;
   private static final long SCROLLER_DELAY_MULTIPLIER = 100L;
   private static final int AUCTION_HIGHLIGHT_COLOR = 1883756543;
   private static final String FUN_TIME_MODE = new String("FunTime");
   @Unique
   private static String dimasik$savedItemSearch = "";
   private static final long SORT_ANIMATION_MAX_AGE_MS = 180L;

   @Shadow
   protected abstract void slotClicked(Slot var1, int var2, int var3, ContainerInput var4);

   protected ContainerScreenEnhancementsMixin(Component title) {
      super(title);
   }

   @Unique
   private AbstractContainerMenu handler() {
      return ((AbstractContainerScreen)(Object)this).getMenu();
   }

   @Inject(
      method = {"init"},
      at = {@At("TAIL")}
   )
   private void addContainerButtons(CallbackInfo callback) {
      if (!BotWorldContexts.isBackgroundContext() && !BotWorldContexts.isIsolatedScreenContext() && !UnhookState.诶Б() && !this.isNonStorageMenu()) {
         int buttonWidth = 80;
         int buttonHeight = 20;
         int spacing = 2;
         int buttonX = this.leftPos + this.imageWidth + 4;
         int buttonY = this.topPos;
         this.takeAllButton = Button.builder(Component.literal(TAKE_LABEL), var1x -> this.startBulkAction(ContainerScreenEnhancementsMixin.BulkAction.TAKE))
            .bounds(buttonX, buttonY, buttonWidth, buttonHeight)
            .build();
         this.putAllButton = Button.builder(Component.literal(PUT_LABEL), var1x -> this.startBulkAction(ContainerScreenEnhancementsMixin.BulkAction.PUT))
            .bounds(buttonX, buttonY + buttonHeight + spacing, buttonWidth, buttonHeight)
            .build();
         this.throwAllButton = Button.builder(Component.literal(THROW_LABEL), var1x -> this.startBulkAction(ContainerScreenEnhancementsMixin.BulkAction.THROW))
            .bounds(buttonX, buttonY + (buttonHeight + spacing) * 2, buttonWidth, buttonHeight)
            .build();
         this.addRenderableWidget(this.takeAllButton);
         this.addRenderableWidget(this.putAllButton);
         this.addRenderableWidget(this.throwAllButton);
         this.autoJoinerStopButton = Button.builder(Component.literal(STOP_AUTO_JOINER_LABEL), var1x -> {
            AutoJoinerModule autoJoiner = DimasikClient.getInstance().getManagers().getModules().getAutoJoiner();
            if (autoJoiner.ю((AbstractContainerScreen<?>)(Object)this)) {
               autoJoiner.disable();
               this.minecraft.player.closeContainer();
            }
         }).bounds(this.leftPos + (this.imageWidth - 154) / 2, Math.max(4, Math.min(this.height - 24, this.topPos + this.imageHeight + 4)), 154, 20).build();
         boolean autoJoinerActive = DimasikClient.getInstance().getManagers().getModules().getAutoJoiner().ю((AbstractContainerScreen<?>)(Object)this);
         this.autoJoinerStopButton.visible = this.autoJoinerStopButton.active = autoJoinerActive;
         this.addRenderableWidget(this.autoJoinerStopButton);
         this.ensureAutoBuyButton();
      }
   }

   @Inject(
      method = {"init"},
      at = {@At("TAIL")}
   )
   private void addItemSearchBox(CallbackInfo callback) {
      this.itemSearchBox = null;
      this.itemSearchQuery = dimasik$savedItemSearch.trim().toLowerCase(Locale.ROOT);
      if (!BotWorldContexts.isBackgroundContext() && !BotWorldContexts.isIsolatedScreenContext() && !UnhookState.诶Б() && !this.isNonStorageMenu()) {
         int sortButtonSize = 18;
         this.itemSearchBox = new EditBox(
            this.minecraft.font, this.leftPos, this.topPos - 22, this.imageWidth - sortButtonSize - 4, 18, Component.literal(SEARCH_LABEL)
         );
         this.itemSearchBox.setMaxLength(64);
         this.itemSearchBox.setResponder(var1x -> {
            dimasik$savedItemSearch = var1x;
            this.itemSearchQuery = var1x.trim().toLowerCase(Locale.ROOT);
         });
         this.itemSearchBox.setValue(dimasik$savedItemSearch);
         this.addRenderableWidget(this.itemSearchBox);
         Button sortButton = Button.builder(Component.literal(SORT_LABEL), var1x -> this.startSortByType())
            .bounds(this.leftPos + this.imageWidth - sortButtonSize, this.topPos - 22, sortButtonSize, sortButtonSize)
            .build();
         this.addRenderableWidget(sortButton);
      }
   }

   @Unique
   private void startSortByType() {
      if (this.pendingAction == ContainerScreenEnhancementsMixin.BulkAction.NONE && this.sortOps.isEmpty()) {
         int slotCount = this.getContainerSlotCount();
         if (slotCount > 0 && this.minecraft != null && this.minecraft.player != null) {
            AbstractContainerMenu menu = this.handler();
            ItemStack[] currentStacks = new ItemStack[slotCount];
            List<ItemStack> sortedStacks = new ArrayList<>();

            for (int slotIndex = 0; slotIndex < slotCount; slotIndex++) {
               currentStacks[slotIndex] = ((Slot)menu.slots.get(slotIndex)).getItem().copy();
               if (!currentStacks[slotIndex].isEmpty()) {
                  sortedStacks.add(currentStacks[slotIndex]);
               }
            }

            sortedStacks.sort(
               Comparator.<ItemStack, String>comparing(var0 -> BuiltInRegistries.ITEM.getKey(var0.getItem()).toString())
                  .thenComparing(var0 -> var0.getHoverName().getString())
                  .thenComparing(Comparator.comparingInt(ItemStack::getCount).reversed())
            );

            for (int destination = 0; destination < slotCount; destination++) {
               ItemStack desiredStack = destination < sortedStacks.size() ? sortedStacks.get(destination) : ItemStack.EMPTY;
               if (!sameStack(currentStacks[destination], desiredStack)) {
                  int source = -1;

                  for (int candidate = destination + 1; candidate < slotCount; candidate++) {
                     if (sameStack(currentStacks[candidate], desiredStack)) {
                        source = candidate;
                        break;
                     }
                  }

                  if (source >= 0) {
                     ItemStack displaced = currentStacks[destination];
                     currentStacks[destination] = currentStacks[source];
                     currentStacks[source] = displaced;
                     this.sortOps.add(new ContainerScreenEnhancementsMixin.SortOperation(source, destination, true));
                     this.sortOps.add(new ContainerScreenEnhancementsMixin.SortOperation(destination, source, false));
                     if (!displaced.isEmpty()) {
                        this.sortOps.add(new ContainerScreenEnhancementsMixin.SortOperation(source, destination, false));
                     }
                  }
               }
            }
         }
      }
   }

   @Unique
   private static boolean sameStack(ItemStack current, ItemStack desired) {
      return desired != null && !desired.isEmpty()
         ? !current.isEmpty() && ItemStack.isSameItemSameComponents(current, desired) && current.getCount() == desired.getCount()
         : current.isEmpty();
   }

   @Unique
   private void startSortAnimation(int from, int to) {
      AbstractContainerMenu menu = this.handler();
      long now = System.currentTimeMillis();
      ItemStack fromStack = ((Slot)menu.slots.get(from)).getItem().copy();
      if (!fromStack.isEmpty()) {
         this.sortAnims.add(new ContainerScreenEnhancementsMixin.SortAnimation(fromStack, from, to, now));
      }

      ItemStack toStack = ((Slot)menu.slots.get(to)).getItem().copy();
      if (!toStack.isEmpty()) {
         this.sortAnims.add(new ContainerScreenEnhancementsMixin.SortAnimation(toStack, to, from, now));
      }
   }

   @Inject(
      method = {"extractRenderState"},
      at = {@At("TAIL")}
   )
   private void renderSortAnimations(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick, CallbackInfo callback) {
      if (!this.sortAnims.isEmpty()) {
         long now = System.currentTimeMillis();
         this.sortAnims.removeIf(var2x -> now - var2x.startedAt() >= 180L);
         if (!this.sortAnims.isEmpty()) {
            AbstractContainerMenu menu = this.handler();
            graphics.nextStratum();

            for (ContainerScreenEnhancementsMixin.SortAnimation animation : this.sortAnims) {
               float progress = (float)(now - animation.startedAt()) / 180.0F;
               float eased = 1.0F - (1.0F - progress) * (1.0F - progress) * (1.0F - progress);
               Slot fromSlot = (Slot)menu.slots.get(animation.from());
               Slot toSlot = (Slot)menu.slots.get(animation.to());
               float x = (float)(this.leftPos + fromSlot.x) + (float)(toSlot.x - fromSlot.x) * eased;
               float y = (float)(this.topPos + fromSlot.y) + (float)(toSlot.y - fromSlot.y) * eased - (float)Math.sin(Math.PI * (double)progress) * 6.0F;
               GuiRenderContext.drawItem(graphics, animation.stack(), x, y, 1.0F, false);
            }
         }
      }
   }

   @Inject(
      method = {"containerTick"},
      at = {@At("TAIL")}
   )
   private void tickSortByType(CallbackInfo callback) {
      if (!this.sortOps.isEmpty()) {
         if (!BotWorldContexts.isBackgroundContext()
            && !BotWorldContexts.isIsolatedScreenContext()
            && !UnhookState.诶Б()
            && this.minecraft != null
            && this.minecraft.player != null
            && this.minecraft.gameMode != null
            && this.minecraft.gui.screen() == this) {
            long now = System.currentTimeMillis();

            for (int processed = 0; !this.sortOps.isEmpty() && now - this.lastSortOpAt >= 50L && processed < 2; processed++) {
               ContainerScreenEnhancementsMixin.SortOperation operation = this.sortOps.peek();
               if (operation.start() && !this.handler().getCarried().isEmpty()) {
                  break;
               }

               this.sortOps.poll();
               this.lastSortOpAt = Math.max(this.lastSortOpAt + 50L, now - 80L);
               if (operation.start()) {
                  this.startSortAnimation(operation.slot(), operation.partner());
               }

               this.minecraft.gameMode.handleContainerInput(this.handler().containerId, operation.slot(), 0, ContainerInput.PICKUP, this.minecraft.player);
            }
         } else {
            this.sortOps.clear();
            this.sortAnims.clear();
         }
      }
   }

   @Unique
   private boolean matchesItemSearch(ItemStack stack) {
      String query = this.itemSearchQuery;
      if (query.isEmpty()) {
         return true;
      } else if (stack.isEmpty()) {
         return false;
      } else {
         Identifier itemId = BuiltInRegistries.ITEM.getKey(stack.getItem());
         String pathQuery = query.replace(' ', '_');
         if (!itemId.toString().contains(query) && !itemId.getPath().contains(pathQuery)) {
            String displayName = stack.getHoverName().getString().toLowerCase(Locale.ROOT);
            if (displayName.contains(query)) {
               return true;
            } else {
               for (String alias : ItemSearchAliases.findItemPaths(query)) {
                  if (itemId.getPath().equals(alias) || displayName.contains(alias.replace('_', ' '))) {
                     return true;
                  }
               }

               return false;
            }
         } else {
            return true;
         }
      }
   }

   @Inject(
      method = {"extractRenderState"},
      at = {@At("TAIL")}
   )
   private void renderItemSearch(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick, CallbackInfo callback) {
      if (!BotWorldContexts.isBackgroundContext()
         && !BotWorldContexts.isIsolatedScreenContext()
         && !UnhookState.诶Б()
         && !this.isNonStorageMenu()
         && !this.itemSearchQuery.isEmpty()) {
         int matchColor = 1711276032 | ThemeEditor.Я(ThemeColorRole.MAIN) & 16777215;
         int dimColor = -1728053248;
         int slotCount = this.getContainerSlotCount();

         for (int slotIndex = 0; slotIndex < slotCount; slotIndex++) {
            Slot slot = (Slot)(Object)this.handler().slots.get(slotIndex);
            int x = this.leftPos + slot.x;
            int y = this.topPos + slot.y;
            int color = this.matchesItemSearch(slot.getItem()) ? matchColor : dimColor;
            graphics.fill(x, y, x + 16, y + 16, color);
         }
      }
   }

   @Unique
   private void ensureAutoBuyButton() {
      boolean auctionMenu = AuctionMenuParser.isAuctionMenu(this.handler());
      boolean auctionScreen = auctionMenu || FuntimeItemCatalog.isAuctionTitle(this.title.getString());
      if (this.autoBuyButton != null) {
         this.autoBuyButton.visible = this.autoBuyButton.active = auctionScreen;
      } else if (auctionScreen) {
         FunTimeModule funTime = DimasikClient.getInstance().getManagers().getModules().getFunTime();
         int buttonWidth = 80;
         int buttonHeight = 20;
         int buttonX = Math.max(4, this.leftPos - buttonWidth - 4);
         this.autoBuyButton = Button.builder(Component.literal(funTime.щ6() ? AUTO_BUY_ON_LABEL : AUTO_BUY_OFF_LABEL), var2x -> {
            funTime.иж(AuctionMenuParser.isAuctionMenu(this.handler()) ? REALLY_WORLD_MODE : FUN_TIME_MODE);
            if (funTime.щ6()) {
               funTime.жЙ(false);
            } else {
               if (!funTime.isEnabled()) {
                  funTime.enable();
               }

               funTime.жЙ(true);
            }
         }).bounds(buttonX, this.topPos, buttonWidth, buttonHeight).build();
         this.addRenderableWidget(this.autoBuyButton);
      }
   }

   @Inject(
      method = {"containerTick"},
      at = {@At("TAIL")}
   )
   private void tickBulkAction(CallbackInfo callback) {
      if (!BotWorldContexts.isBackgroundContext() && !BotWorldContexts.isIsolatedScreenContext()) {
         if (UnhookState.诶Б()) {
            this.pendingAction = ContainerScreenEnhancementsMixin.BulkAction.NONE;
         } else if (this.pendingAction != ContainerScreenEnhancementsMixin.BulkAction.NONE) {
            if (this.minecraft != null && this.minecraft.player != null && this.minecraft.gameMode != null) {
               long now = System.currentTimeMillis();
               if (now - this.lastBulkActionAt >= 50L) {
                  this.lastBulkActionAt = now;

                  boolean moved = switch (this.pendingAction) {
                     case NONE -> false;
                     case TAKE -> this.bulkAct(0, this.getContainerSlotCount(), ContainerInput.QUICK_MOVE, 0);
                     case PUT -> this.bulkAct(this.getContainerSlotCount(), this.handler().slots.size(), ContainerInput.QUICK_MOVE, 0);
                     case THROW -> this.bulkAct(0, this.getContainerSlotCount(), ContainerInput.THROW, 1);
                  };
                  if (!moved) {
                     this.pendingAction = ContainerScreenEnhancementsMixin.BulkAction.NONE;
                  }
               }
            } else {
               this.pendingAction = ContainerScreenEnhancementsMixin.BulkAction.NONE;
            }
         }
      }
   }

   @Unique
   private boolean bulkAct(int start, int end, ContainerInput input, int button) {
      AbstractContainerMenu menu = this.handler();
      int processed = 0;

      for (int slotIndex = start; slotIndex < end && processed < 2; slotIndex++) {
         Slot slot = (Slot)menu.slots.get(slotIndex);
         if (slot.hasItem()) {
            this.slotClicked(slot, slot.index, button, input);
            processed++;
         }
      }

      return processed > 0;
   }

   @Unique
   private void startBulkAction(ContainerScreenEnhancementsMixin.BulkAction action) {
      this.pendingAction = action;
      this.lastBulkActionAt = 0L;
   }

   @Inject(
      method = {"extractRenderState"},
      at = {@At("HEAD")}
   )
   private void updateButtonStates(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick, CallbackInfo callback) {
      if (!BotWorldContexts.isBackgroundContext() && !BotWorldContexts.isIsolatedScreenContext()) {
         if (UnhookState.诶Б()) {
            this.pendingAction = ContainerScreenEnhancementsMixin.BulkAction.NONE;
            this.hideCustomButtons();
         } else if (!this.isNonStorageMenu()) {
            this.ensureAutoBuyButton();
            boolean autoJoinerActive = DimasikClient.getInstance().getManagers().getModules().getAutoJoiner().ю((AbstractContainerScreen<?>)(Object)this);
            if (this.autoJoinerStopButton != null) {
               this.autoJoinerStopButton.visible = this.autoJoinerStopButton.active = autoJoinerActive;
            }

            if (this.takeAllButton != null) {
               this.takeAllButton.visible = !autoJoinerActive;
            }

            if (this.putAllButton != null) {
               this.putAllButton.visible = !autoJoinerActive;
            }

            if (this.throwAllButton != null) {
               this.throwAllButton.visible = !autoJoinerActive;
            }

            boolean bulkActive = this.pendingAction != ContainerScreenEnhancementsMixin.BulkAction.NONE;
            if (this.takeAllButton != null) {
               this.takeAllButton.active = !autoJoinerActive && !bulkActive && this.hasItems(0, this.getContainerSlotCount());
            }

            if (this.putAllButton != null) {
               this.putAllButton.active = !autoJoinerActive && !bulkActive && this.hasItems(this.getContainerSlotCount(), this.handler().slots.size());
            }

            if (this.throwAllButton != null) {
               this.throwAllButton.active = !autoJoinerActive && !bulkActive && this.hasItems(0, this.getContainerSlotCount());
            }

            if (this.autoBuyButton != null) {
               FunTimeModule funTime = DimasikClient.getInstance().getManagers().getModules().getFunTime();
               this.autoBuyButton.setMessage(Component.literal(funTime.щ6() ? AUTO_BUY_ON_UPDATE_LABEL : AUTO_BUY_OFF_UPDATE_LABEL));
            }
         }
      }
   }

   @Inject(
      method = {"extractContents(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V"},
      at = {@At("HEAD")}
   )
   private void handleHoveredSlot(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick, CallbackInfo callback) {
      AbstractContainerScreen screen = (AbstractContainerScreen)(Object)this;
      Slot slot = screen.getHoveredSlot((double)mouseX, (double)mouseY);
      if (!this.dropHoveredStack(screen, slot)) {
         this.scrollHoveredStack(slot);
         HoveredSlotEvent event = new HoveredSlotEvent(screen, slot, () -> {
            if (slot != null) {
               this.slotClicked(slot, slot.index, 1, ContainerInput.QUICK_MOVE);
            }
         });
         DimasikClient.getInstance().getEventBus().post(event);
      }
   }

   @Unique
   private boolean dropHoveredStack(AbstractContainerScreen<?> screen, Slot slot) {
      if (this.minecraft != null
         && this.minecraft.player != null
         && this.minecraft.gameMode != null
         && this.minecraft.gui.screen() == screen
         && this.minecraft.isWindowActive()) {
         long window = this.minecraft.getWindow().handle();
         boolean control = GLFW.glfwGetKey(window, 341) == 1 || GLFW.glfwGetKey(window, 345) == 1;
         boolean shift = GLFW.glfwGetKey(window, 340) == 1 || GLFW.glfwGetKey(window, 344) == 1;
         if (control && !shift && GLFW.glfwGetKey(window, 81) == 1) {
            if (slot != null && slot.isActive() && slot.hasItem() && this.handler().getCarried().isEmpty()) {
               long now = System.currentTimeMillis();
               if (now - this.lastHoveredDropAt >= 50L) {
                  this.slotClicked(slot, slot.index, 1, ContainerInput.THROW);
                  this.lastHoveredDropAt = now;
               }
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @Unique
   private void scrollHoveredStack(Slot slot) {
      if (!BotWorldContexts.isBackgroundContext()
         && !BotWorldContexts.isIsolatedScreenContext()
         && !UnhookState.诶Б()
         && this.minecraft != null
         && this.minecraft.player != null
         && this.minecraft.gameMode != null
         && this.minecraft.gui.screen() == this
         && this.minecraft.isWindowActive()
         && slot != null
         && slot.isActive()) {
         ItemScrollerModule itemScroller = DimasikClient.getInstance().getManagers().getModules().getItemScroller();
         if (itemScroller != null && itemScroller.isEnabled()) {
            long window = this.minecraft.getWindow().handle();
            if (GLFW.glfwGetMouseButton(window, 0) == 1
               && GLFW.glfwGetKey(window, 340) == 1
               && this.itemScrollerTimer.hasElapsed(itemScroller.delay.getValue().longValue() * 100L)
               && slot.hasItem()) {
               this.slotClicked(slot, slot.index, 0, ContainerInput.QUICK_MOVE);
               this.itemScrollerTimer.reset();
            }
         }
      }
   }

   @Inject(
      method = {"extractRenderState"},
      at = {@At("TAIL")}
   )
   private void renderAuctionHighlights(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick, CallbackInfo callback) {
      for (Slot slot : this.handler().slots) {
         if (AhHelperModule.method_35(slot.index)) {
            graphics.fill(this.leftPos + slot.x - 1, this.topPos + slot.y - 1, this.leftPos + slot.x + 17, this.topPos + slot.y + 17, 1883756543);
         }
      }

      if (!((Object)this instanceof InventoryScreen)) {
         ShulkerViewModule.O(graphics, ((AbstractContainerScreen)(Object)this).getHoveredSlot((double)mouseX, (double)mouseY), mouseX, mouseY);
      }
   }

   @Inject(
      method = {"keyPressed"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onKeyPressed(KeyEvent event, CallbackInfoReturnable<Boolean> callback) {
      if (!BotWorldContexts.isBackgroundContext() && !BotWorldContexts.isIsolatedScreenContext() && !UnhookState.诶Б()) {
         if (this.itemSearchBox != null && this.itemSearchBox.isFocused()) {
            if (event.key() == 256) {
               this.itemSearchBox.setFocused(false);
               this.setFocused(null);
            } else {
               this.itemSearchBox.keyPressed(event);
            }

            callback.setReturnValue(true);
         } else {
            int modifiers = event.modifiers();
            boolean control = (modifiers & 2) != 0;
            boolean shift = (modifiers & 1) != 0;
            if (event.key() == 81 && control && shift) {
               this.dropAllSimilarItems();
               callback.setReturnValue(true);
            }
         }
      }
   }

   @Inject(
      method = {"onClose"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void hideEnderChestClientSide(CallbackInfo callback) {
      if (!BotWorldContexts.isBackgroundContext() && !BotWorldContexts.isIsolatedScreenContext()) {
         if (DimasikClient.getInstance().getManagers().getModules().getAutoJoiner().ю((AbstractContainerScreen<?>)(Object)this)) {
            callback.cancel();
         } else {
            EcExploitModule ecExploit = DimasikClient.getInstance().getManagers().getModules().getEcExploit();
            if (ecExploit.Г((AbstractContainerScreen<?>)(Object)this)) {
               this.minecraft.gui.setScreen(null);
               callback.cancel();
            } else if (DimasikClient.getInstance().getManagers().getModules().getGuiMove().method_34_414()) {
               callback.cancel();
            }
         }
      }
   }

   @Unique
   private boolean isNonStorageMenu() {
      AbstractContainerMenu menu = this.handler();
      return !(menu instanceof ChestMenu) && !(menu instanceof ShulkerBoxMenu) && !(menu instanceof HopperMenu);
   }

   @Unique
   private int getContainerSlotCount() {
      AbstractContainerMenu menu = this.handler();
      if (menu instanceof ChestMenu chest) {
         return chest.getRowCount() * 9;
      } else if (menu instanceof ShulkerBoxMenu) {
         return 27;
      } else {
         return menu instanceof HopperMenu ? 5 : 0;
      }
   }

   @Unique
   private boolean hasItems(int start, int end) {
      for (int slotIndex = start; slotIndex < end; slotIndex++) {
         if (((Slot)(Object)this.handler().slots.get(slotIndex)).hasItem()) {
            return true;
         }
      }

      return false;
   }

   @Unique
   private void hideCustomButtons() {
      for (Button button : new Button[]{this.takeAllButton, this.putAllButton, this.throwAllButton, this.autoBuyButton, this.autoJoinerStopButton}) {
         if (button != null) {
            button.visible = false;
            button.active = false;
         }
      }
   }

   @Unique
   private void dropAllSimilarItems() {
      if (this.hoveredSlot != null && this.hoveredSlot.hasItem()) {
         ItemStack hoveredStack = this.hoveredSlot.getItem().copy();

         for (Slot slot : this.handler().slots) {
            if (slot.hasItem() && slot.getItem().getItem().equals(hoveredStack.getItem())) {
               this.slotClicked(slot, slot.index, 1, ContainerInput.THROW);
            }
         }
      }
   }

   @Unique
   private static enum BulkAction {
      NONE,
      TAKE,
      PUT,
      THROW;
   }

   @Unique
   private static record SortAnimation(ItemStack stack, int from, int to, long startedAt) {
   }

   @Unique
   private static record SortOperation(int slot, int partner, boolean start) {
   }
}

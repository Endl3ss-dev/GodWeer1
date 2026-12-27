package sg.ec.misc;

import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.world.inventory.AbstractContainerMenu;
import sg.ec.BooleanSetting;
import sg.ec.BotWorldContexts;
import sg.ec.ChatMessages;
import sg.ec.EventListener;
import sg.ec.InputKeyEvent;
import sg.ec.KeybindSetting;
import sg.ec.Module;
import sg.ec.ModuleCategory;
import sg.ec.PacketSendEvent;
import sg.ec.PlayerTickEvent;
import sg.ec.Setting;

/**
 * Hides a server menu (shop, chest) without telling the server, so the same menu can be shown again any number of times.
 *
 * <p>Based on InvSaver from MotherHack (GPL-3.0): the screen is kept and removed with {@code setScreen(null)}, and
 * disabling the module brings it back. The original shows it only once; the key and the Esc handling are added here.
 *
 * <p>The menu lives until the server closes it: by distance for chests and villagers, never for plugin shops.
 */
public final class ItemSaverModule extends Module {
   private static final String MODULE_NAME = "ItemSaver";
   private static final String MODULE_DESCRIPTION = "Прячет меню магазина или сундука, не закрывая его, и открывает снова по кнопке сколько угодно раз";
   private static final String NOTHING_SAVED_MESSAGE = "ItemSaver: меню не сохранено или закрыто сервером, открой его заново";
   private static final String MENU_SAVED_MESSAGE = "ItemSaver: меню сохранено";
   private static final int DEFAULT_KEY = 82;
   private static final int INVENTORY_MENU_ID = 0;

   private enum Request {
      NONE,
      HIDE,
      SHOW
   }

   private final KeybindSetting menuKey = new KeybindSetting("Кнопка меню", DEFAULT_KEY);
   private final BooleanSetting hideOnOpen = new BooleanSetting("Прятать сразу при открытии", false);
   private final BooleanSetting notifyOnSave = new BooleanSetting("Сообщать о сохранении", false);
   private final EventListener<InputKeyEvent> keyListener = this::onInputKey;
   private final EventListener<PlayerTickEvent> tickListener = this::onPlayerTick;
   private final EventListener<PacketSendEvent> packetListener = this::onPacketSend;
   private AbstractContainerScreen<?> savedScreen;
   private AbstractContainerMenu autoHiddenMenu;
   private Request request = Request.NONE;

   public ItemSaverModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.addSettings(new Setting[]{this.menuKey, this.hideOnOpen, this.notifyOnSave});
   }

   @Override
   public void onEnable() {
      this.clear();
      super.onEnable();
   }

   @Override
   public void onDisable() {
      super.onDisable();
      AbstractContainerScreen<?> screen = this.savedScreen;
      boolean alive = this.isSavedMenuAlive();
      this.clear();
      if (alive && MC.gui.screen() != screen) {
         MC.gui.setScreen(screen);
      }
   }

   /**
    * Called before {@code AbstractContainerScreen.onClose} (Esc or the inventory key) sends the close packet.
    *
    * @return true when the screen must only be removed. The player inventory opened over a hidden menu is included:
    *    its vanilla close would close the hidden menu.
    */
   public boolean keepMenuOnClose(AbstractContainerScreen<?> screen) {
      if (!this.isEnabled() || MC.player == null) {
         return false;
      }

      if (screen.getMenu() == MC.player.containerMenu && screen.getMenu().containerId != INVENTORY_MENU_ID) {
         this.save(screen);
         return true;
      }

      return this.isSavedMenuAlive();
   }

   /** The screen is changed on the next tick, otherwise the new screen would receive the same key press. */
   private void onInputKey(InputKeyEvent event) {
      if (event.getAction() != 1 || event.getKeyCode() != this.menuKey.getValue()) {
         return;
      }

      Screen current = MC.gui.screen();
      if (current == null) {
         this.request = Request.SHOW;
      } else if (current instanceof AbstractContainerScreen<?> container && !(current.getFocused() instanceof EditBox)) {
         this.request = container.getMenu().containerId == INVENTORY_MENU_ID ? Request.SHOW : Request.HIDE;
      }
   }

   private void onPlayerTick(PlayerTickEvent event) {
      if (MC.player == null || BotWorldContexts.isBackgroundContext()) {
         return;
      }

      if (!this.isSavedMenuAlive()) {
         this.savedScreen = null;
      }

      Request pending = this.request;
      this.request = Request.NONE;
      Screen current = MC.gui.screen();
      if (pending == Request.SHOW) {
         this.show(current);
      } else if (current instanceof AbstractContainerScreen<?> container
         && container.getMenu() == MC.player.containerMenu
         && container.getMenu().containerId != INVENTORY_MENU_ID
         && (pending == Request.HIDE || this.hideOnOpen.getValue() && container.getMenu() != this.autoHiddenMenu)) {
         this.save(container);
         MC.gui.setScreen(null);
      }
   }

   private void show(Screen current) {
      if (this.savedScreen == null) {
         if (current == null) {
            ChatMessages.show(NOTHING_SAVED_MESSAGE);
         }
      } else if (current == null || current instanceof AbstractContainerScreen<?>) {
         MC.gui.setScreen(this.savedScreen);
      }
   }

   private void save(AbstractContainerScreen<?> screen) {
      if (this.notifyOnSave.getValue() && this.savedScreen != screen) {
         ChatMessages.show(MENU_SAVED_MESSAGE);
      }

      this.savedScreen = screen;
      this.autoHiddenMenu = screen.getMenu();
   }

   /** Other modules send a close packet for the player inventory, but the server closes any open menu without checking the id. */
   private void onPacketSend(PacketSendEvent event) {
      if (event.getPacket() instanceof ServerboundContainerClosePacket packet && packet.getContainerId() == INVENTORY_MENU_ID && this.isSavedMenuAlive()) {
         event.setCancelled(true);
      }
   }

   private boolean isSavedMenuAlive() {
      AbstractContainerScreen<?> screen = this.savedScreen;
      return screen != null && MC.player != null && MC.player.containerMenu == screen.getMenu();
   }

   private void clear() {
      this.savedScreen = null;
      this.autoHiddenMenu = null;
      this.request = Request.NONE;
   }
}

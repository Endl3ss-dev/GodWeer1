package net.skycore.client.module.misc;

import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.skycore.client.module.BindMode;
import net.skycore.client.module.ModuleCategory;
import net.skycore.client.setting.BooleanSetting;
import net.skycore.client.setting.KeyBindSetting;
import net.skycore.client.setting.ModeSetting;
import net.skycore.client.setting.Setting;

/**
 * Headless smoke test for Item Saver.
 *
 * <p>Only the parts that do not need a running client are checked: settings, default bind mode and
 * the send-path guard. The guard must ignore close packets while nothing is saved, so a freshly
 * constructed module cannot swallow anything.
 */
public final class ItemSaverModuleTest {
   private static void check(boolean condition, String message) {
      if (!condition) throw new AssertionError(message);
   }

   private static Setting<?> setting(ItemSaverModule module, String name) {
      return module.getSettings().stream()
         .filter(setting -> setting.getName().equals(name))
         .findFirst()
         .orElseThrow(() -> new AssertionError("missing setting " + name));
   }

   public static void main(String[] args) {
      ItemSaverModule module = ItemSaverModule.INSTANCE;
      check(module.getCategory() == ModuleCategory.MISC, "misc category");
      check(!module.isEnabled(), "disabled by default");
      check(!module.isScreenSaved(), "nothing is saved before the module runs");
      check(module.getBindMode() == BindMode.TOGGLE, "toggle bind mode by default");
      check(module.getSettings().size() == 6,
         "Notify on Close, Mode, Auto hide, Keep inventory, Key and Manual place settings");

      BooleanSetting notify = (BooleanSetting) setting(module, "Notify on Close");
      check(!notify.get(), "Notify on Close keeps the MotherHack default (false)");
      ModeSetting mode = (ModeSetting) setting(module, "Mode");
      check(mode.is("Hide"), "Hide mode preserves the original auto-hide behaviour");
      check(mode.getModes().contains("Hide") && mode.getModes().contains("Keep"),
         "Hide and Keep are both selectable modes");
      BooleanSetting autoHide = (BooleanSetting) setting(module, "Auto hide");
      check(autoHide.get(), "Auto hide reproduces the original InvSaver tick");
      BooleanSetting keepInventory = (BooleanSetting) setting(module, "Keep inventory");
      check(keepInventory.get(), "the player's own inventory is not hidden");
      KeyBindSetting key = (KeyBindSetting) setting(module, "Key");
      check(key.get() == 82, "the visibility key defaults to R (GLFW key 82), rebindable in the ClickGUI");
      BooleanSetting manualPlace = (BooleanSetting) setting(module, "Manual place");
      check(!manualPlace.get(), "manual placement is opt-in so vanilla startUseItem keeps working");

      check(!ItemSaverModule.shouldSuppressContainerClose(null), "null packet is ignored");
      check(!ItemSaverModule.shouldSuppressContainerClose(new ServerboundContainerClosePacket(0)),
         "no saved screen: close packets are passed through");
      check(!ItemSaverModule.shouldSuppressContainerClose(new ServerboundContainerClosePacket(46)),
         "no saved screen: any container id is passed through");
      check(!ItemSaverModule.shouldConsumeKey(82),
         "a disabled module never swallows the Key binding");
      check(!ItemSaverModule.shouldDetachOnEsc(256),
         "a disabled module never hijacks Escape");
      check(!ItemSaverModule.shouldManualPlace(),
         "manual placement stays off until a screen is actually saved and the option is enabled");
      System.out.println("ItemSaverModuleTest passed");
   }
}

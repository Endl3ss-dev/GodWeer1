package net.skycore.client.module.misc;

import net.skycore.client.module.ClientModule;
import net.skycore.client.module.ModuleCategory;
import net.skycore.client.setting.BooleanSetting;

/**
 * UI-only placeholder for the requested BWHelper settings. The options intentionally do not run actions.
 */
public final class BWHelperModule extends ClientModule {
   public static final BWHelperModule INSTANCE = new BWHelperModule();

   private final BooleanSetting roomSelection = this.add(new BooleanSetting("Room selection", false));
   private final BooleanSetting stats = this.add(new BooleanSetting("Stats", false));
   private final BooleanSetting hubOnBind = this.add(new BooleanSetting("Hub by bind", false));
   private final BooleanSetting teamColor = this.add(new BooleanSetting("Auto team color", false));
   private final BooleanSetting resourceSelection = this.add(new BooleanSetting("Auto resource selection", false));

   private BWHelperModule() {
      super("BWHelper", "BWHelper options are placeholders; no actions are implemented.", ModuleCategory.MISC);
   }
}

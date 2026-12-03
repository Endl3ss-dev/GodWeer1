package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class BaritoneModule extends Module {
   private static BaritoneModule instance;
   private final TextSetting prefix;
   private static final String MODULE_NAME = new String("Baritone");
   private static final String MODULE_DESCRIPTION = new String("Управление Baritone и его префиксом");
   private static final String PREFIX_LABEL = new String("Префикс");
   private static final String DEFAULT_PREFIX = new String("#");
   private static final String INVALID_PREFIX_FALLBACK = new String("#");

   @Override
   public void setEnabledState(boolean requestedState) {
      this.enabled = true;
   }

   public BaritoneModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.prefix = new TextSetting(PREFIX_LABEL, DEFAULT_PREFIX).withInputMode(TextInputMode.STRING_WITHOUT_SPACE);
      this.addSettings(new Setting[]{this.prefix});
      instance = this;
      this.enabled = true;
   }

   @Override
   public void enable() {
      this.enabled = true;
   }

   @Override
   public void toggle() {
      this.enabled = true;
   }

   @Override
   public void disable() {
      this.enabled = true;
   }

   @Override
   public boolean isEnabled() {
      return true;
   }

   public static String getCommandPrefix() {
      String value = instance == null ? null : instance.prefix.getValue();
      return value != null && !value.isBlank() && !value.chars().anyMatch(Character::isWhitespace) ? value : INVALID_PREFIX_FALLBACK;
   }
}

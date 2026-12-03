package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public enum ModuleCategory {
   COMBAT("Combat", "b", true),
   MOVEMENT("Movement", "c", true),
   RENDER("Render", "d", true),
   MISC("Misc", "f", true),
   AUTOBUY("AutoBuy", "F", false),
   COSMETICS("Cosmetics", "\ue182", false),
   THEMES("Themes", "e", false),
   SCRIPTS("Scripts", "f", false);

   private final String displayName;
   private final String iconGlyph;
   private final boolean dropdownModulePanel;
   private final TimedAnimation selectionAnimation = new TimedAnimation(0.0F, 10.0F);

   public String getDisplayName() {
      return this.displayName;
   }

   public String getIconGlyph() {
      return this.iconGlyph;
   }

   public boolean hasDropdownModulePanel() {
      return this.dropdownModulePanel;
   }

   public TimedAnimation getSelectionAnimation() {
      return this.selectionAnimation;
   }

   private ModuleCategory(String displayName, String iconGlyph, boolean dropdownModulePanel) {
      this.displayName = displayName;
      this.iconGlyph = iconGlyph;
      this.dropdownModulePanel = dropdownModulePanel;
   }
}

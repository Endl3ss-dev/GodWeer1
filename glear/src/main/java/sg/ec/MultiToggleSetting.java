package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;

public class MultiToggleSetting extends Setting<List<SettingOption>> {
   private final Map<String, Boolean> defaultSelections = new LinkedHashMap<>();
   private final Map<String, SettingOption> optionIndex = new HashMap<>();
   private boolean hasDuplicateNames;

   public void resetSelections() {
      for (SettingOption option : this.getValue()) {
         option.setSelected(this.defaultSelections.getOrDefault(option.getName(), false));
         option.getBinding().setKeyCode(-1);
      }
   }

   public boolean isSelected(String name) {
      List options = this.getValue();
      if (options == this.getDefaultValue() && !this.hasDuplicateNames) {
         SettingOption indexedOption = this.optionIndex.get(name);
         return indexedOption != null && indexedOption.isSelected();
      } else {
         for (int index = 0; index < options.size(); index++) {
            SettingOption option = (SettingOption)options.get(index);
            if (option.getName().equals(name) && option.isSelected()) {
               return true;
            }
         }

         return false;
      }
   }

   public MultiToggleSetting visibleWhen(BooleanSupplier visibility) {
      this.setVisibility(visibility);
      return this;
   }

   public MultiToggleSetting(String name, SettingOption... options) {
      super(name, List.of(options));

      for (SettingOption option : options) {
         this.defaultSelections.put(option.getName(), option.isSelected());
         this.hasDuplicateNames = this.hasDuplicateNames | this.optionIndex.putIfAbsent(option.getName(), option) != null;
      }
   }
}

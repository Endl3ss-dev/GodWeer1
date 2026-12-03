package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;

public class ModeSetting extends Setting<List<SettingOption>> {
   private SettingOption selectedOption = null;
   private String pendingName;
   private final String defaultName;

   public String getPendingName() {
      return this.pendingName;
   }

   public void selectByName(String name) {
      if (name != null && !name.isEmpty()) {
         for (SettingOption option : this.getValue()) {
            if (option.getName().equals(name)) {
               this.selectedOption = option;
               this.pendingName = null;
               return;
            }
         }

         this.pendingName = name;
      }
   }

   public void setPendingName(String name) {
      this.pendingName = name;
   }

   public ModeSetting(String name, int selectedIndex, SettingOption... options) {
      super(name, new ArrayList<>(List.of(options)));
      if (!this.getValue().isEmpty()) {
         this.selectedOption = this.getValue().get(Math.min(selectedIndex, this.getValue().size() - 1));
      }

      this.defaultName = this.selectedOption == null ? null : this.selectedOption.getName();
   }

   public SettingOption getSelectedOption() {
      return this.selectedOption;
   }

   public ModeSetting visibleWhen(BooleanSupplier visibility) {
      this.setVisibility(visibility);
      return this;
   }

   public void replaceOptions(List<SettingOption> options) {
      String selectedName = this.pendingName != null ? this.pendingName : (this.selectedOption != null ? this.selectedOption.getName() : null);
      this.setValue(new ArrayList<>(options));
      if (selectedName != null) {
         this.selectByName(selectedName);
      } else if (!this.getValue().isEmpty()) {
         this.selectedOption = this.getValue().getFirst();
      } else {
         this.selectedOption = null;
      }
   }

   public String getDefaultName() {
      return this.defaultName;
   }

   public void resetSelection() {
      this.pendingName = null;
      this.selectedOption = null;

      for (SettingOption option : this.getValue()) {
         option.getBinding().setKeyCode(-1);
         if (this.defaultName != null && option.getName().equals(this.defaultName)) {
            this.selectedOption = option;
         }
      }

      if (this.selectedOption == null && !this.getValue().isEmpty()) {
         this.selectedOption = this.getValue().getFirst();
      }
   }

   public void select(SettingOption option) {
      this.selectedOption = option;
      this.pendingName = null;
   }

   public boolean is(String name) {
      return this.selectedOption != null && this.selectedOption.getName().equals(name);
   }

   public ModeSetting(String name, SettingOption... options) {
      this(name, 0, options);
   }
}

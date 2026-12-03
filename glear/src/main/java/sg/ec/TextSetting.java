package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.function.BooleanSupplier;

public class TextSetting extends Setting<String> {
   private TextInputMode inputMode;

   public TextInputMode getInputMode() {
      return this.inputMode;
   }

   public TextSetting visibleWhen(BooleanSupplier visibility) {
      this.setVisibility(visibility);
      return this;
   }

   public TextSetting withInputMode(TextInputMode inputMode) {
      this.inputMode = inputMode;
      return this;
   }

   public TextSetting(String name, String value) {
      super(name, value);
   }
}

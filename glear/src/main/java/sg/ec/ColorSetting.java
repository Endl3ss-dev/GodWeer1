package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.function.BooleanSupplier;

public class ColorSetting extends Setting<Integer> {
   private final int defaultColor;
   private final boolean alphaAllowed;

   public boolean allowsAlpha() {
      return this.alphaAllowed;
   }

   public ColorSetting visibleWhen(BooleanSupplier visibility) {
      this.setVisibility(visibility);
      return this;
   }

   public ColorSetting(String name, int value) {
      this(name, true, value);
   }

   public float getAlpha255() {
      return (float)(this.getValue() >>> 24 & 0xFF);
   }

   public int getDefaultColor() {
      return this.defaultColor;
   }

   public ColorSetting(String name, boolean alphaAllowed, int value) {
      super(name, value);
      this.defaultColor = value;
      this.alphaAllowed = alphaAllowed;
   }
}

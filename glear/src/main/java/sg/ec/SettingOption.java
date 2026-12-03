package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.function.BooleanSupplier;

public class SettingOption {
   private final TimedAnimation selectionAnimation = new TimedAnimation(0.0F, 10.0F);
   private final SmoothAnimation visibilityAnimation = new SmoothAnimation();
   private final KeyBinding binding = new KeyBinding(KeyBindMode.TOGGLE, -1);
   private final String name;
   private boolean selected;
   private BooleanSupplier visibility;
   private static final float DEFAULT_ANIMATION_SPEED = 10.0F;
   private static final float ANIMATION_SPEED = 10.0F;

   public SettingOption(String name) {
      this.visibility = () -> true;
      this.name = name;
   }

   public void setVisibility(BooleanSupplier visibility) {
      this.visibility = visibility;
   }

   public TimedAnimation getSelectionAnimation() {
      return this.selectionAnimation;
   }

   public String getName() {
      return this.name;
   }

   public SettingOption visibleWhen(BooleanSupplier visibility) {
      this.visibility = visibility;
      return this;
   }

   public BooleanSupplier getVisibility() {
      return this.visibility;
   }

   public SettingOption(String name, boolean selected) {
      this.visibility = () -> true;
      this.name = name;
      this.selected = selected;
   }

   public void setSelected(boolean selected) {
      this.selected = selected;
   }

   public boolean isSelected() {
      return this.selected;
   }

   public KeyBinding getBinding() {
      return this.binding;
   }

   public SmoothAnimation getVisibilityAnimation() {
      return this.visibilityAnimation;
   }
}

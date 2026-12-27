package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.function.BooleanSupplier;

public abstract class Setting<T> {
   private final String name;
   private T value;
   private final T defaultValue;
   private BooleanSupplier visibility = () -> true;

   public Setting(String name, T initialValue) {
      this.name = name;
      this.value = initialValue;
      this.defaultValue = initialValue;
   }

   public BooleanSupplier getVisibility() {
      return this.visibility;
   }

   public void setVisibility(BooleanSupplier visibility) {
      this.visibility = visibility;
   }

   public T getValue() {
      return this.value;
   }

   public void setValue(T value) {
      this.value = value;
   }

   public String getName() {
      return this.name;
   }

   public T getDefaultValue() {
      return this.defaultValue;
   }

   public abstract Setting<T> visibleWhen(BooleanSupplier var1);
}

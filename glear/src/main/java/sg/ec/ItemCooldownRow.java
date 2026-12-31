package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Objects;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
public class ItemCooldownRow {
   private final String П9;
   private final ItemStack Ж;
   private final String Пк;

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return var1 instanceof ItemCooldownRow var2 ? this.П9.equals(var2.П9) : false;
      }
   }

   public ItemCooldownRow(String var1, ItemStack var2, String var3) {
      this.П9 = var1;
      this.Ж = var2;
      this.Пк = var3;
   }

   public String мЯ() {
      return this.П9;
   }

   public ItemStack method_39__ItemStack_1batz4a() {
      return this.Ж;
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.П9);
   }

   public Component method_43c__Component_di5yuz() {
      return this.Ж.getHoverName();
   }

   public String м9() {
      return this.Пк;
   }
}

package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import baritone.api.utils.accessor.IItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ItemStack.class})
public abstract class ItemStackBaritoneHashMixin implements IItemStack {
   @Unique
   private int baritoneHash;

   @Shadow
   public abstract int getDamageValue();

   @Shadow
   public abstract Item getItem();

   private void recalculateHash() {
      Item item = this.getItem();
      this.baritoneHash = item == null ? -1 : item.hashCode() + this.getDamageValue();
   }

   @Inject(
      method = {"setDamageValue"},
      at = {@At("TAIL")}
   )
   private void onItemDamageSet(CallbackInfo callback) {
      this.recalculateHash();
   }

   @Override
   public int getBaritoneHash() {
      if (this.baritoneHash == 0) {
         this.recalculateHash();
      }

      return this.baritoneHash;
   }
}

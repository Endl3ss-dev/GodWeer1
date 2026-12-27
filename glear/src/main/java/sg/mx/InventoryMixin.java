package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.player.Inventory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import sg.ec.SpearLungeController;

@Mixin({Inventory.class})
public class InventoryMixin {
   @ModifyVariable(
      method = {"setSelectedSlot"},
      at = {@At("HEAD")},
      argsOnly = true
   )
   private int lockSpearSlot(int var1) {
      return SpearLungeController.Щ((Inventory)(Object)this, var1);
   }
}

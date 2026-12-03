package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.IdentityPairCache;

@Mixin({Entity.class})
public abstract class EntityNameCacheMixin {
   @Unique
   private volatile Object[] strippedName;

   @Shadow
   public abstract Component getCustomName();

   @Inject(
      method = {"getName"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void cachedName(CallbackInfoReturnable<Component> result) {
      IdentityPairCache.lookup(this.getCustomName(), this.strippedName, result);
   }

   @Inject(
      method = {"getName"},
      at = {@At("RETURN")}
   )
   private void storeName(CallbackInfoReturnable<Component> result) {
      this.strippedName = IdentityPairCache.store(this.getCustomName(), this.strippedName, result.getReturnValue());
   }
}

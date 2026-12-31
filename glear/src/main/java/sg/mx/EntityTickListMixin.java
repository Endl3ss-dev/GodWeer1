package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import it.unimi.dsi.fastutil.ints.Int2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.entity.EntityTickList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({EntityTickList.class})
public class EntityTickListMixin {
   @Shadow
   private Int2ObjectMap<Entity> active;

   @Inject(
      method = {"forEach"},
      at = {@At("HEAD")}
   )
   private void reorderLocalPlayerLast(Consumer<Entity> var1, CallbackInfo var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (var3.isSameThread()) {
         LocalPlayer var4 = var3.player;
         if (var4 != null && this.active instanceof Int2ObjectLinkedOpenHashMap var5) {
            int var9;
            try {
               var9 = var4.getId();
            } catch (IllegalStateException var8) {
               return;
            }

            if (this.active.get(var9) == var4) {
               var5.getAndMoveToLast(var9);
            }
         }
      }
   }
}

package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.BlockHitResult;

public class UseItemOnBlockEvent extends CancellableEvent implements Event {
   private final LocalPlayer player;
   private final InteractionHand hand;
   private final BlockHitResult hitResult;

   @Override
   public int hashCode() {
      int var1 = 59;
      int sx = 1;
      Object sxx = this.getPlayer();
      sx = sx * 59 + (sxx == null ? 43 : sxx.hashCode());
      Object sxxx = this.getHand();
      sx = sx * 59 + (sxxx == null ? 43 : sxxx.hashCode());
      Object sxxxx = this.getHitResult();
      return sx * 59 + (sxxxx == null ? 43 : sxxxx.hashCode());
   }

   @Override
   public boolean equals(Object other) {
      if (other == this) {
         return true;
      } else if (other instanceof UseItemOnBlockEvent var2) {
         if (!var2.canEqual(this)) {
            return false;
         } else {
            LocalPlayer var3 = this.getPlayer();
            LocalPlayer var4 = var2.getPlayer();
            if (var3 == null ? var4 == null : var3.equals(var4)) {
               InteractionHand var5 = this.getHand();
               InteractionHand var6 = var2.getHand();
               if (var5 == null ? var6 == null : var5.equals(var6)) {
                  BlockHitResult var7 = this.getHitResult();
                  BlockHitResult var8 = var2.getHitResult();
                  return var7 == null ? var8 == null : var7.equals(var8);
               } else {
                  return false;
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   protected boolean canEqual(Object other) {
      return other instanceof UseItemOnBlockEvent;
   }

   public InteractionHand getHand() {
      return this.hand;
   }

   public UseItemOnBlockEvent(LocalPlayer player, InteractionHand hand, BlockHitResult hitResult) {
      this.player = player;
      this.hand = hand;
      this.hitResult = hitResult;
   }

   public LocalPlayer getPlayer() {
      return this.player;
   }

   @Override
   public String toString() {
      return "EventRightClickBlock(player=" + this.getPlayer() + ", hand=" + this.getHand() + ", result=" + this.getHitResult() + ")";
   }

   public BlockHitResult getHitResult() {
      return this.hitResult;
   }
}

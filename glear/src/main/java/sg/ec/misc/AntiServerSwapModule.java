package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.world.item.ItemStack;

public class AntiServerSwapModule extends Module {
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener = this::method_33_8bf6;
   private final EventListener<PlayerTickEvent> playerTickEventListener = this::method_33_41c;
   private static final String MODULE_NAME = new String("AntiServerSwap");
   private static final String MODULE_DESCRIPTION = new String(
      "Эксперементальная функция для предотврашения визуальных несоответсвий между сервером и клиентом"
   );

   private boolean Ы(ItemStack var1, ItemStack var2) {
      return var1.isEmpty() || ItemStack.isSameItemSameComponents(var1, var2);
   }

   public void method_33_8bf6(PacketReceiveEvent var1) {
      if (!var1.isCancelled() && MC.player != null) {
         if (var1.getPacket() instanceof ClientboundContainerSetSlotPacket var2) {
            if (var2.getContainerId() != 0 || OffhandItemSession.и(var2.getSlot())) {
               return;
            }

            if (var2.getSlot() < 0 || var2.getSlot() >= MC.player.inventoryMenu.slots.size()) {
               return;
            }

            if (this.Ы(var2.getItem(), MC.player.inventoryMenu.getSlot(var2.getSlot()).getItem())) {
               return;
            }

            boolean var17 = false;

            for (ActionScheduler.ActionProgress var10 : ActionScheduler.method_412__CopyOnWriteArrayList_giui9w()) {
               if (var10.method_415__int() == var2.getSlot() || var10.method_425__int() == var2.getSlot()) {
                  var17 = true;
                  break;
               }
            }

            var1.setCancelled(var17);
         } else if (var1.getPacket() instanceof ClientboundContainerSetContentPacket var3) {
            ClientboundContainerSetContentPacket var10000 = var3;

            int var28;
            try {
               var28 = var10000.containerId();
            } catch (Throwable var201) {
               throw new MatchException(var201.toString(), var201);
            }

            var10000 = var3;

            int var30;
            try {
               var30 = var10000.stateId();
            } catch (Throwable var191) {
               throw new MatchException(var191.toString(), var191);
            }

            int var5 = var30;
            var10000 = var3;

            List<ItemStack> var32;
            try {
               var32 = var10000.items();
            } catch (Throwable var18) {
               throw new MatchException(var18.toString(), var18);
            }

            List<ItemStack> var6 = var32;
            var10000 = var3;

            try {
               var10000.carriedItem();
            } catch (Throwable var17) {
               throw new MatchException(var17.toString(), var17);
            }

            if (var28 != 0) {
               return;
            }

            boolean var19 = false;
            ArrayList<Integer> var23 = new ArrayList<>();

            for (ActionScheduler.ActionProgress var11 : ActionScheduler.method_412__CopyOnWriteArrayList_giui9w()) {
               for (int var12 = 0; var12 < var6.size(); var12++) {
                  if ((var12 == var11.method_425__int() || var12 == var11.method_415__int()) && !OffhandItemSession.и(var12)) {
                     var11.method_426__YvQ8YAKwP8VnKbHr_56h1e7().reset();
                     var19 = true;
                     var23.add(var12);
                  }
               }
            }

            for (int var25 = 0; var25 < var6.size(); var25++) {
               ItemStack var26 = var6.get(var25);
               ItemStack var27 = MC.player.inventoryMenu.getSlot(var25).getItem();
               if (!var23.contains(var25) || this.Ы(var26, var27)) {
                  MC.player.inventoryMenu.setItem(var25, var5, var26);
               }
            }

            var1.setCancelled(var19);
         }
      }
   }

   public AntiServerSwapModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
   }

   public void method_33_41c(PlayerTickEvent var1) {
      ActionScheduler.method_412__CopyOnWriteArrayList_giui9w().removeIf(var0 -> var0.method_426__YvQ8YAKwP8VnKbHr_56h1e7().hasElapsed(20));
   }

   @Override
   public void onEnable() {
      ActionScheduler.method_412__CopyOnWriteArrayList_giui9w().clear();
   }
}

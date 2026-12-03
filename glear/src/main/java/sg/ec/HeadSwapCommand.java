package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.world.item.ItemStack;

public final class HeadSwapCommand extends ClientCommand implements MinecraftAccess {
   private static final String сА5 = new String("hs");
   private static final String сАэ = new String("headswap");
   private static final String сА2 = new String("add");
   private static final String сА6 = new String("remove");
   private static final String сА8 = new String("clear");
   private static final String сАю = new String("list");
   private static final String сАм = new String("Возьми предмет в руку");
   private static final String сАь = new String("HeadSwap: список пуст");
   private static final String сАи = new String("HeadSwap: предмет не добавлен. .hs add");

   private int method_36_439() {
      HeadSwapModule var1 = this.method_418__HeadSwapModule_11g1j1d();
      if (!var1.шэ()) {
         ChatMessages.show(сАь);
         return 1;
      } else {
         String var2 = var1.дф();
         var1.вЬ();
         this.аO();
         ChatMessages.show("HeadSwap: удалён " + var2);
         return 1;
      }
   }

   private void аO() {
      DimasikClient.getInstance().getManagers().getConfigs().getHeadSwap().save();
   }

   private HeadSwapModule method_418__HeadSwapModule_11g1j1d() {
      return DimasikClient.getInstance().getManagers().getModules().getHeadSwap();
   }

   private int method_36_434() {
      if (MC.player == null) {
         return 1;
      } else {
         ItemStack var1 = MC.player.getMainHandItem();
         if (var1.isEmpty()) {
            ChatMessages.show(сАм);
            return 1;
         } else {
            HeadSwapModule var2 = this.method_418__HeadSwapModule_11g1j1d();
            String var3 = var2.шэ() ? var2.дф() : null;
            var2.э(var1);
            this.аO();
            if (var3 != null && !var3.equalsIgnoreCase(var1.getHoverName().getString())) {
               ChatMessages.show("HeadSwap: заменён " + var3 + " → " + var1.getHoverName().getString());
            } else {
               ChatMessages.show("HeadSwap: записан " + var1.getHoverName().getString());
            }

            return 1;
         }
      }
   }

   private int method_36_33() {
      HeadSwapModule var1 = this.method_418__HeadSwapModule_11g1j1d();
      if (!var1.шэ()) {
         ChatMessages.show(сАи);
         return 1;
      } else {
         ChatMessages.show("HeadSwap: " + var1.дф());
         return 1;
      }
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)var1.executes(var1x -> this.method_36_33()))
         .then(this.literal(сА2).executes(var1x -> this.method_36_434()))
         .then(this.literal(сА6).executes(var1x -> this.method_36_439()))
         .then(this.literal(сА8).executes(var1x -> this.method_36_439()))
         .then(this.literal(сАю).executes(var1x -> this.method_36_33()));
   }

   public HeadSwapCommand() {
      super(сА5, сАэ);
   }
}

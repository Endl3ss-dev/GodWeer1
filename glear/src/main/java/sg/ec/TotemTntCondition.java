package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.vehicle.minecart.MinecartTNT;

public class TotemTntCondition extends TotemCondition {
   private static final String TNT_OPTION = new String("Динамит");

   @Override
   public boolean shouldEquipTotem() {
      if (!this.module.getChecksSetting().isSelected(TNT_OPTION)) {
         return false;
      } else {
         for (Entity entity : MC.level.entitiesForRendering()) {
            if (entity instanceof PrimedTnt tnt && tnt.distanceTo(MC.player) <= this.module.getTntDistanceSetting().getValue()) {
               return true;
            }

            if (entity instanceof MinecartTNT minecart && minecart.distanceTo(MC.player) <= this.module.getTntDistanceSetting().getValue()) {
               return true;
            }
         }

         return false;
      }
   }
}

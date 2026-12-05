package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;

public final class EntityTargetQuery implements MinecraftAccess {
   private static final String ЩК4 = new String("This is a utility class and cannot be instantiated");

   public static List<LivingEntity> method_33__List_1wvunsu(EntityTargetQuery.TargetFilter var0) {
      ArrayList var1 = new ArrayList();

      for (Entity var3 : MC.level.entitiesForRendering()) {
         if (var3 instanceof LivingEntity) {
            LivingEntity var4 = (LivingEntity)var3;
            if (method_33(var0, var4) && var3 != MC.player) {
               if (var3 instanceof Player) {
                  Player var5 = (Player)var3;
                  if (SelectedPlayerHighlight.isSelected(var5)) {
                     var1.add(var5);
                     continue;
                  }
               }

               if (var4 instanceof Player) {
                  Player var7 = (Player)var4;
                  if (DimasikClient.getInstance().getManagers().getFriends().containsName(var7.getGameProfile().name())) {
                     if (var0.А) {
                        var1.add(var7);
                     }
                  } else if (var7.getArmorValue() == 0) {
                     if (var0.т) {
                        var1.add(var7);
                     }
                  } else if (var0.Г) {
                     var1.add(var7);
                  }
               } else if (var4 instanceof Mob) {
                  Mob var6 = (Mob)var4;
                  if (var0.г) {
                     var1.add(var6);
                  }
               }
            }
         }
      }

      return var1;
   }

   private static boolean method_33(EntityTargetQuery.TargetFilter var0, LivingEntity var1) {
      AntiBotModule var2 = DimasikClient.getInstance().getManagers().getModules().getAntiBot();
      boolean var3 = MC.player.distanceTo(var1) <= var0.р;
      boolean var4 = !var2.isEnabled() || !var2.Е2.contains(var1);
      boolean var5 = var1.isAlive();
      return var5 && var4 && var3 && var0.field_417__Predicate_z8g21s.test(var1);
   }

   private EntityTargetQuery() {
      throw new UnsupportedOperationException(ЩК4);
   }

   private static ToDoubleFunction<? super LivingEntity> method_33__ToDoubleFunction_fble1n(EntityTargetQuery.TargetFilter var0) {
      if (var0.field_417__cCSVaCuFLEOR5i6a_Xg01Sq9h78TTU7qD_163w5rk == EntityTargetQuery.SortMode.HEALTH) {
         return EntityHealthUtils::getHealth;
      } else if (var0.field_417__cCSVaCuFLEOR5i6a_Xg01Sq9h78TTU7qD_163w5rk == EntityTargetQuery.SortMode.ARMOR) {
         return LivingEntity::getArmorValue;
      } else {
         return var0.field_417__cCSVaCuFLEOR5i6a_Xg01Sq9h78TTU7qD_163w5rk == EntityTargetQuery.SortMode.DISTANCE
            ? MC.player::distanceToSqr
            : MC.player::distanceToSqr;
      }
   }

   public static LivingEntity method_33(LivingEntity var0, EntityTargetQuery.TargetFilter var1) {
      // Ported from sk 26.2 AttackAuraModule.targetOrder "All": armor, then health, then distance,
      // then entity id as the final tiebreak (sk appended thenComparingInt(Entity::getId) to every mode).
      Comparator<LivingEntity> base;
      if (var1.field_417__cCSVaCuFLEOR5i6a_Xg01Sq9h78TTU7qD_163w5rk == EntityTargetQuery.SortMode.ALL) {
         base = Comparator.<LivingEntity, Boolean>comparing(var1x -> var0 != var1x)
            .thenComparingDouble(LivingEntity::getArmorValue)
            .thenComparingDouble(EntityHealthUtils::getHealth)
            .thenComparingDouble(MC.player::distanceToSqr)
            .thenComparingInt(Entity::getId);
      } else {
         base = Comparator.<LivingEntity, Boolean>comparing(var1x -> var0 != var1x)
            .thenComparingDouble(method_33__ToDoubleFunction_fble1n(var1));
      }

      return method_33__List_1wvunsu(var1)
         .stream()
         .min(
            SelectedPlayerHighlight.prioritizeSelected(
               base,
               var0x -> var0x instanceof Player var1x ? var1x.getGameProfile().name() : null
            )
         )
         .orElse(null);
   }

   public static enum SortMode {
      AUTO,
      HEALTH,
      ARMOR,
      DISTANCE,
      ALL;
   }

   public static class TargetFilter {
      private Predicate<LivingEntity> field_417__Predicate_z8g21s = var0 -> true;
      private float р = 3.0F;
      private boolean Г = true;
      private boolean т = true;
      private boolean А = false;
      private boolean г = false;
      private EntityTargetQuery.SortMode field_417__cCSVaCuFLEOR5i6a_Xg01Sq9h78TTU7qD_163w5rk = EntityTargetQuery.SortMode.HEALTH;
      private static final float ЩНм = 3.0F;

      public boolean Ч() {
         return this.г;
      }

      public void Р(EntityTargetQuery.SortMode var1) {
         this.field_417__cCSVaCuFLEOR5i6a_Xg01Sq9h78TTU7qD_163w5rk = var1;
      }

      public boolean Ь() {
         return this.Г;
      }

      public void method_5f(boolean var1) {
         this.А = var1;
      }

      public void 衣(boolean var1) {
         this.Г = var1;
      }

      public void Н(boolean var1) {
         this.т = var1;
      }

      public void 衣(float var1) {
         this.р = var1;
      }

      public void Ы(boolean var1) {
         this.г = var1;
      }

      public EntityTargetQuery.SortMode method_420__cCSVaCuFLEOR5i6a_Xg01Sq9h78TTU7qD_163w5rk() {
         return this.field_417__cCSVaCuFLEOR5i6a_Xg01Sq9h78TTU7qD_163w5rk;
      }

      public boolean method_44e__boolean() {
         return this.А;
      }

      public boolean method_449__boolean() {
         return this.т;
      }

      public Predicate<LivingEntity> method_420__Predicate_z8g21s() {
         return this.field_417__Predicate_z8g21s;
      }

      public void Р(Predicate<LivingEntity> var1) {
         this.field_417__Predicate_z8g21s = var1;
      }

      public float method_440__float() {
         return this.р;
      }
   }
}

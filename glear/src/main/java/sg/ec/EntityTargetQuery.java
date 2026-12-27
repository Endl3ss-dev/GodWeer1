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

               // Category selection belongs to the Aura "Профиль целей" setting now: it already
               // decides players/bare/friends/mobs plus team, invisibility, creative and bot rules,
               // so the old friend/bare/mob switches would only contradict it. The profile is passed
               // in as the predicate from AttackAuraModule; only players and mobs stay reachable
               // here until this query is widened to other LivingEntity kinds.
               if (var4 instanceof Player || var4 instanceof Mob) {
                  var1.add(var4);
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

   /**
    * Distance used by the sorts, matching sk 26.2 {@code targetOrder}: the strict distance while on
    * the ground, the plain entity distance while gliding (Backtrack shifts hitboxes, so the strict
    * variant would rank targets by their past position).
    */
   private static Comparator<LivingEntity> distanceComparator(boolean flying) {
      return flying
         ? Comparator.comparingDouble(e -> MC.player.distanceTo(e))
         : Comparator.comparingDouble(CriticalHelper::getStrictDistance);
   }

   /**
    * Health used by the sorts, matching sk 26.2 {@code getEntityHealth}: the scoreboard-visible
    * health plus absorption, weighted by the target's armour for players. Sorting on raw
    * {@code getHealth()} ignores armour, so a fully armoured target would be picked over a nearly
    * dead one that dies sooner.
    */
   private static double sortHealth(LivingEntity entity) {
      float visibleHealth = EntityHealthUtils.getHealth(entity) + entity.getAbsorptionAmount();
      if (entity instanceof Player player) {
         return visibleHealth * ((double)player.getArmorValue() / 20.0);
      }
      return visibleHealth;
   }

   /**
    * Picks the best target, mirroring sk 26.2 {@code AttackAuraModule.findTarget} + {@code targetOrder}.
    *
    * <p>The previous implementation prefixed every comparator with
    * {@code comparing(candidate -> current != candidate)}, which pinned the module to its current
    * target until that target died: a nearer, healthier or lower-armour enemy never won the
    * comparison, so "Тип сортировки" had no visible effect. sk has no such rule - the current
    * target only keeps priority through {@code SelectedPlayerHighlight} - so the prefix is gone and
    * every mode now orders purely by its own keys, with the current target as a tiebreak instead.
    *
    * <p>Ground sorting uses the strict distance and the armour-weighted health of sk; sorting by
    * raw distance to the entity while gliding matches sk's {@code flying} branch.
    */
   public static LivingEntity method_33(LivingEntity var0, EntityTargetQuery.TargetFilter var1) {
      boolean flying = MC.player != null && MC.player.isFallFlying();
      Comparator<LivingEntity> distance = distanceComparator(flying);
      // sk: "All" ranks the highest armour first on the ground, lowest first in the other modes.
      boolean highestArmorFirst = !flying && var1.field_417__cCSVaCuFLEOR5i6a_Xg01Sq9h78TTU7qD_163w5rk == EntityTargetQuery.SortMode.ALL;
      Comparator<LivingEntity> armor = Comparator.comparingDouble(
         e -> highestArmorFirst ? -e.getArmorValue() : (double)e.getArmorValue()
      );
      Comparator<LivingEntity> health = Comparator.comparingDouble(EntityTargetQuery::sortHealth);

      Comparator<LivingEntity> base;
      if (var1.field_417__cCSVaCuFLEOR5i6a_Xg01Sq9h78TTU7qD_163w5rk == EntityTargetQuery.SortMode.ALL) {
         base = armor.thenComparing(health).thenComparing(distance);
      } else if (var1.field_417__cCSVaCuFLEOR5i6a_Xg01Sq9h78TTU7qD_163w5rk == EntityTargetQuery.SortMode.ARMOR) {
         base = armor.thenComparing(distance);
      } else if (var1.field_417__cCSVaCuFLEOR5i6a_Xg01Sq9h78TTU7qD_163w5rk == EntityTargetQuery.SortMode.HEALTH) {
         base = health.thenComparing(distance);
      } else {
         // DISTANCE, and AUTO's fallback: plain distance ordering.
         base = distance;
      }

      // The current target only breaks exact ties (sk: thenComparingInt(Entity::getId)); it never
      // outranks a genuinely better candidate.
      base = base.thenComparingInt(
         e -> e == var0 ? -1 : e.getId()
      );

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

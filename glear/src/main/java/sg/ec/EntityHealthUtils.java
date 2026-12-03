package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.ScoreAccess;
import net.minecraft.world.scores.ScoreHolder;

public final class EntityHealthUtils implements MinecraftAccess {
   private static final String сдВ = new String("This is a utility class and cannot be instantiated");

   private static float getScoreboardHealth(LivingEntity entity, float fallback) {
      if (!(entity instanceof Player)) {
         return fallback;
      } else {
         Level level = entity.level();
         if (level != null && level.getScoreboard() != null) {
            Objective objective = level.getScoreboard().getDisplayObjective(DisplaySlot.BELOW_NAME);
            if (objective == null) {
               return fallback;
            } else if (MC.level == null || MC.getConnection() == null) {
               return fallback;
            } else if (!DimasikClient.getInstance().getManagers().getModules().getScoreboardHP().isEnabled()) {
               return fallback;
            } else {
               ScoreHolder scoreHolder = ScoreHolder.forNameOnly(entity.getScoreboardName());
               ScoreAccess score = level.getScoreboard().getOrCreatePlayerScore(scoreHolder, objective);
               return (float)score.get();
            }
         } else {
            return fallback;
         }
      }
   }

   private EntityHealthUtils() {
      throw new UnsupportedOperationException(сдВ);
   }

   public static float getHealth(LivingEntity entity, float fallback) {
      return getScoreboardHealth(entity, fallback);
   }

   public static float getHealth(LivingEntity entity) {
      return getScoreboardHealth(entity, entity.getHealth());
   }
}

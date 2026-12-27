package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class CrystalMiningRules {
   private static final float MAX_AIRBORNE_OBSIDIAN_BREAK_TICKS = 30.0F;

   public static boolean allowsMining(boolean var0, boolean var1, boolean var2, float var3) {
      return !var0 || !var1 || !var2 || !(var3 > 30.0F);
   }

   private CrystalMiningRules() {
   }

   public static record CandidateCost(int blocks, float ticks, boolean current, boolean preferred, float score)
      implements Comparable<CrystalMiningRules.CandidateCost> {
      public int compareTo(CrystalMiningRules.CandidateCost var1) {
         if (this.blocks == 0 != (var1.blocks == 0)) {
            return this.blocks == 0 ? -1 : 1;
         } else {
            if (this.blocks > 0) {
               if (Float.compare(this.ticks, var1.ticks) != 0) {
                  return Float.compare(this.ticks, var1.ticks);
               }

               if (this.blocks != var1.blocks) {
                  return Integer.compare(this.blocks, var1.blocks);
               }

               if (this.current != var1.current) {
                  return this.current ? -1 : 1;
               }
            }

            if (this.preferred != var1.preferred) {
               return this.preferred ? -1 : 1;
            } else {
               return Float.compare(var1.score, this.score);
            }
         }
      }
   }
}

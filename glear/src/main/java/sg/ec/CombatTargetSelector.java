package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import java.util.UUID;
import net.minecraft.world.entity.player.Player;

public final class CombatTargetSelector {
   private static final CombatTargetSelector field_417__K8ZM572a0y2KUlwg_d2gr2o = new CombatTargetSelector();
   private static final int лч = 2;
   private static final float Дй = 0.0F;
   private UUID р;
   private int лп = -100;
   private UUID Г;
   private int лЫ = -100;
   private CombatTargetSelector.AttackKind field_417__K8ZM572a0y2KUlwg_KOmOA5gEsZce4Hb8_17m3rhb;
   private static final float НШэ = 1.25F;
   private static final float НШ2 = 0.05F;

   public Player 衣(List<Player> var1, int var2) {
      if (var1 != null && !var1.isEmpty()) {
         Player var3 = 衣(var1, this.р);
         if (var3 == null) {
            var3 = var1.getFirst();
         }

         this.р = var3.getUUID();
         this.лп = var2;
         return var3;
      } else {
         this.р = null;
         this.лп = var2;
         return null;
      }
   }

   private CombatTargetSelector.AttackKind 衣(CombatTargetSelector.Candidate var1, CombatTargetSelector.Candidate var2) {
      if (var1 == null) {
         return var2 == null ? null : CombatTargetSelector.AttackKind.ANCHOR;
      } else if (var2 == null) {
         return CombatTargetSelector.AttackKind.CRYSTAL;
      } else {
         if (var1.lethal() && var2.lethal()) {
            int var9 = Float.compare(var1.etaTicks(), var2.etaTicks());
            if (var9 != 0) {
               return var9 < 0 ? CombatTargetSelector.AttackKind.CRYSTAL : CombatTargetSelector.AttackKind.ANCHOR;
            }
         } else if (var1.lethal() != var2.lethal()) {
            CombatTargetSelector.Candidate var3 = var1.lethal() ? var1 : var2;
            CombatTargetSelector.Candidate var4 = var1.lethal() ? var2 : var1;
            if (var3.etaTicks() <= var4.etaTicks() * 1.25F) {
               return var3.owner();
            }
         }

         float var10 = var1.dps();
         float var11 = var2.dps();
         float var5 = Math.max(1.0F, Math.max(var10, var11));
         if (Math.abs(var10 - var11) > var5 * 0.05F) {
            return var10 > var11 ? CombatTargetSelector.AttackKind.CRYSTAL : CombatTargetSelector.AttackKind.ANCHOR;
         } else {
            int var6 = Float.compare(var1.etaTicks(), var2.etaTicks());
            if (var6 != 0) {
               return var6 < 0 ? CombatTargetSelector.AttackKind.CRYSTAL : CombatTargetSelector.AttackKind.ANCHOR;
            } else {
               int var7 = Float.compare(var1.enemyDamage(), var2.enemyDamage());
               if (var7 != 0) {
                  return var7 > 0 ? CombatTargetSelector.AttackKind.CRYSTAL : CombatTargetSelector.AttackKind.ANCHOR;
               } else {
                  int var8 = Float.compare(var1.selfDamage(), var2.selfDamage());
                  if (var8 != 0) {
                     return var8 < 0 ? CombatTargetSelector.AttackKind.CRYSTAL : CombatTargetSelector.AttackKind.ANCHOR;
                  } else {
                     return CombatTargetSelector.AttackKind.CRYSTAL;
                  }
               }
            }
         }
      }
   }

   private CombatTargetSelector() {
   }

   public static CombatTargetSelector method_8863__K8ZM572a0y2KUlwg_d2gr2o() {
      return field_417__K8ZM572a0y2KUlwg_d2gr2o;
   }

   private static Player 衣(List<Player> var0, UUID var1) {
      if (var1 == null) {
         return null;
      } else {
         for (Player var3 : var0) {
            if (var1.equals(var3.getUUID())) {
               return var3;
            }
         }

         return null;
      }
   }

   public CombatTargetSelector.AttackKind 衣(Player var1, int var2, CombatTargetSelector.Candidate var3, CombatTargetSelector.Candidate var4) {
      UUID var5 = var1 == null ? null : var1.getUUID();
      if (var5 != null && var5.equals(this.Г) && this.лЫ == var2 && this.field_417__K8ZM572a0y2KUlwg_KOmOA5gEsZce4Hb8_17m3rhb != null) {
         return this.field_417__K8ZM572a0y2KUlwg_KOmOA5gEsZce4Hb8_17m3rhb;
      } else {
         CombatTargetSelector.AttackKind var6 = this.衣(var3, var4);
         this.Г = var5;
         this.лЫ = var2;
         this.field_417__K8ZM572a0y2KUlwg_KOmOA5gEsZce4Hb8_17m3rhb = var6;
         return var6;
      }
   }

   public void йЯ() {
      this.р = null;
      this.лп = -100;
      this.Г = null;
      this.лЫ = -100;
      this.field_417__K8ZM572a0y2KUlwg_KOmOA5gEsZce4Hb8_17m3rhb = null;
   }

   public Player method_37(List<Player> var1, int var2) {
      if (var1 != null && !var1.isEmpty()) {
         if (this.р != null && var2 >= this.лп && var2 - this.лп <= 2) {
            return 衣(var1, this.р);
         } else if (this.р == null && this.лп == var2) {
            return null;
         } else {
            Player var3 = var1.getFirst();
            this.р = var3.getUUID();
            this.лп = var2;
            return var3;
         }
      } else {
         return null;
      }
   }

   public static enum ActionKind {
      CRYSTAL_EXPLODE,
      CRYSTAL_PLACE,
      CRYSTAL_OBSIDIAN,
      CRYSTAL_DIG,
      CRYSTAL_WAIT,
      ANCHOR_DETONATE,
      ANCHOR_CYCLE;
   }

   public static enum AttackKind {
      CRYSTAL,
      ANCHOR;
   }

   public static record Candidate(
      CombatTargetSelector.AttackKind owner,
      CombatTargetSelector.ActionKind kind,
      float enemyDamage,
      float selfDamage,
      float etaTicks,
      boolean lethal,
      boolean committed
   ) {
      public Candidate(
         CombatTargetSelector.AttackKind owner,
         CombatTargetSelector.ActionKind kind,
         float enemyDamage,
         float selfDamage,
         float etaTicks,
         boolean lethal,
         boolean committed
      ) {
         etaTicks = Math.max(1.0F, etaTicks);
         enemyDamage = Math.max(0.0F, enemyDamage);
         selfDamage = Math.max(0.0F, selfDamage);
         this.owner = owner;
         this.kind = kind;
         this.enemyDamage = enemyDamage;
         this.selfDamage = selfDamage;
         this.etaTicks = etaTicks;
         this.lethal = lethal;
         this.committed = committed;
      }

      public float dps() {
         float var1 = Math.max(0.0F, this.enemyDamage - this.selfDamage * 0.15F);
         float var2 = this.committed ? 1.08F : 1.0F;
         return var1 / this.etaTicks * var2;
      }
   }
}

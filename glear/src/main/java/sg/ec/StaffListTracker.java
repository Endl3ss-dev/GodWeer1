package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.GameType;
import net.minecraft.world.scores.PlayerTeam;

public class StaffListTracker implements MinecraftAccess {
   private final ArrayList<StaffListTracker.StaffEntry> х = new ArrayList<>();
   private final ArrayList<StaffListTracker.StaffEntry> 必 = new ArrayList<>();
   private final Map<String, Integer> Ъ = new HashMap<>();
   private static final String field_37_431 = new String("Персонал");
   private static final int field_37_421 = Integer.MIN_VALUE;
   private static final int field_37_434 = Integer.MIN_VALUE;
   private static final float field_37_418 = 0.1F;

   public ArrayList<StaffListTracker.StaffEntry> method_30__ArrayList_3992yf() {
      return this.必;
   }

   private int г(Component var1) {
      String var2 = var1.getString().toLowerCase(Locale.ROOT);
      Integer var3 = this.Ъ.get(var2);
      if (var3 != null) {
         return var3;
      } else {
         int var4 = ClientTextFormatting.isStaffRole(var2) ? ClientTextFormatting.staffPriority(var2) : -1;
         if (this.Ъ.size() >= 512) {
            this.Ъ.clear();
         }

         this.Ъ.put(var2, var4);
         return var4;
      }
   }

   public void method_30_41e() {
      if (MC.level != null
         && MC.player != null
         && MC.getConnection() != null
         && DimasikClient.getInstance().getManagers().getModules().getHud().getElementsSetting().isSelected(field_37_431)) {
         this.必.clear();
         HashSet var1 = new HashSet();
         HashSet var2 = new HashSet();

         for (PlayerInfo var4 : MC.player.connection.getListedOnlinePlayers()) {
            var1.add(var4.getProfile().name().toLowerCase(Locale.ROOT));
            var2.add(var4.getProfile().id());
         }

         for (VoiceChatPlayerLookup.PlayerInfo var15 : VoiceChatPlayerLookup.players()) {
            String var5 = var15.name();
            if (PlayerNamePatterns.username().matcher(var5).matches() && !var2.contains(var15.uuid()) && !var1.contains(var5.toLowerCase(Locale.ROOT))) {
               PlayerTeam var6 = this.method_433__PlayerTeam_63e3h7(var5);
               this.必
                  .add(
                     new StaffListTracker.StaffEntry(
                        var5,
                        (Component)(var6 == null ? Component.empty() : var6.getPlayerPrefix()),
                        StaffListHud.StaffState.VANISH,
                        System.currentTimeMillis(),
                        true
                     )
                  );
            }
         }

         for (PlayerInfo var16 : MC.player.connection.getListedOnlinePlayers()) {
            try {
               this.必.removeIf(var1x -> var1x.эу().equals(var16.getProfile().name()));
            } catch (Exception var11) {
            }

            if (var16.getTeam() != null && var16.getGameMode() == GameType.SPECTATOR) {
               this.必
                  .add(
                     new StaffListTracker.StaffEntry(
                        var16.getProfile().name(), var16.getTeam().getPlayerPrefix(), StaffListHud.StaffState.SPECTATOR, System.currentTimeMillis(), true
                     )
                  );
            }
         }

         HashSet var14 = new HashSet();

         for (StaffListTracker.StaffEntry var23 : this.必) {
            var14.add(var23.эу().toLowerCase(Locale.ROOT));
         }

         for (PlayerInfo var24 : MC.player.connection.getOnlinePlayers()) {
            if (!var2.contains(var24.getProfile().id())) {
               String var31 = var24.getProfile().name();
               if (PlayerNamePatterns.username().matcher(var31).matches()) {
                  boolean var7 = DimasikClient.getInstance().getManagers().getStaffNames().containsIgnoreCase(var31);
                  PlayerTeam var8 = var24.getTeam();
                  Component var9 = (Component)(var8 == null ? Component.empty() : var8.getPlayerPrefix());
                  if (var24.getGameMode() == GameType.SPECTATOR) {
                     if ((var8 != null || var7) && var14.add(var31.toLowerCase(Locale.ROOT))) {
                        this.必.add(new StaffListTracker.StaffEntry(var31, var9, StaffListHud.StaffState.SPECTATOR, System.currentTimeMillis(), true));
                     }
                  } else if ((var7 || var8 != null && !var8.getPlayerPrefix().getString().isBlank()) && var14.add(var31.toLowerCase(Locale.ROOT))) {
                     this.必.add(new StaffListTracker.StaffEntry(var31, var9, StaffListHud.StaffState.VANISH, System.currentTimeMillis(), true));
                  }
               }
            }
         }

         for (PlayerTeam var25 : MC.level.getScoreboard().getPlayerTeams()) {
            int var32 = Integer.MIN_VALUE;

            for (String var48 : var25.getPlayers()) {
               String var50 = var48.toLowerCase(Locale.ROOT);
               if (var1.contains(var50)) {
                  boolean var10 = DimasikClient.getInstance().getManagers().getStaffNames().containsIgnoreCase(var48);
                  if (!var10) {
                     if (var32 == Integer.MIN_VALUE) {
                        var32 = this.г(var25.getPlayerPrefix());
                     }

                     if (var32 < 0 || !PlayerNamePatterns.username().matcher(var48).matches()) {
                        continue;
                     }
                  }

                  if (var14.add(var50)) {
                     this.必
                        .add(new StaffListTracker.StaffEntry(var48, var25.getPlayerPrefix(), StaffListHud.StaffState.NONE, System.currentTimeMillis(), true));
                  }
               }
            }
         }

         for (String var26 : StaffSearcherModule.method_43d__Set_i9etj6()) {
            if (var14.add(var26.toLowerCase(Locale.ROOT))) {
               PlayerTeam var33 = this.method_433__PlayerTeam_63e3h7(var26);
               this.必
                  .add(
                     new StaffListTracker.StaffEntry(
                        var26,
                        (Component)(var33 == null ? Component.empty() : var33.getPlayerPrefix()),
                        var1.contains(var26.toLowerCase(Locale.ROOT)) ? StaffListHud.StaffState.NONE : StaffListHud.StaffState.VANISH,
                        System.currentTimeMillis(),
                        true
                     )
                  );
            }
         }

         for (String var27 : DimasikClient.getInstance().getManagers().getModules().getPulseEmu().method_43c__Set_i9etj6()) {
            String var34 = var27.toLowerCase(Locale.ROOT);
            if (!var1.contains(var34) && var14.add(var34)) {
               PlayerTeam var42 = this.method_433__PlayerTeam_63e3h7(var27);
               this.必
                  .add(
                     new StaffListTracker.StaffEntry(
                        var27,
                        (Component)(var42 == null ? Component.empty() : var42.getPlayerPrefix()),
                        StaffListHud.StaffState.VANISH,
                        System.currentTimeMillis(),
                        true
                     )
                  );
            }
         }

         HashMap var22 = new HashMap();

         for (StaffListTracker.StaffEntry var35 : this.х) {
            var22.put(var35.эу(), var35);
         }

         for (StaffListTracker.StaffEntry var36 : this.必) {
            StaffListTracker.StaffEntry var43 = (StaffListTracker.StaffEntry)var22.get(var36.эу());
            if (var43 == null) {
               this.х.add(var36);
            } else {
               if (var43.method_445__StaffListHud_tjZ5NjSZu7biFQhp_n37089() != var36.method_445__StaffListHud_tjZ5NjSZu7biFQhp_n37089()) {
                  var43.х(var36.method_445__StaffListHud_tjZ5NjSZu7biFQhp_n37089());
               }

               var43.ШГ(true);
            }
         }

         HashSet var30 = new HashSet();

         for (StaffListTracker.StaffEntry var44 : this.必) {
            var30.add(var44.эу());
         }

         for (StaffListTracker.StaffEntry var45 : this.х) {
            if (!var30.contains(var45.эу())) {
               var45.ШГ(false);
            }
         }

         for (StaffListTracker.StaffEntry var46 : this.х) {
            int var49 = Math.max(0, this.г(var46.method_44d__Component_di5yuz()));
            var46.Пд = var46.method_445__StaffListHud_tjZ5NjSZu7biFQhp_n37089() == StaffListHud.StaffState.NONE ? -var49 : -999 - var49;
         }

         this.х.sort(Comparator.comparingInt(var0 -> var0.Пд));
         this.х.removeIf(var0 -> var0.п().getValue() < 0.1F && !var0.ЖР());

         for (StaffListTracker.StaffEntry var47 : this.х) {
            var47.п().update(var47.ЖР() ? 1.0F : 0.0F);
         }
      } else {
         this.х.clear();
         this.必.clear();
         this.Ъ.clear();
      }
   }

   private PlayerTeam method_433__PlayerTeam_63e3h7(String var1) {
      for (PlayerTeam var3 : MC.level.getScoreboard().getPlayerTeams()) {
         for (String var5 : var3.getPlayers()) {
            if (var5.equalsIgnoreCase(var1)) {
               return var3;
            }
         }
      }

      return null;
   }

   public Map<String, Integer> method_43e__Map_i9eozg() {
      return this.Ъ;
   }

   public ArrayList<StaffListTracker.StaffEntry> method_422__ArrayList_3992yf() {
      return this.х;
   }

   public static class StaffEntry {
      private final String 必ы;
      private final Component Щ;
      private StaffListHud.StaffState З;
      private final long ЩД;
      private final TimedAnimation timedAnimation = new TimedAnimation(0.0F, 15.0F);
      private boolean аЬ;
      private int Пд;
      private static final float ЗВЩ = 15.0F;

      public TimedAnimation п() {
         return this.timedAnimation;
      }

      public boolean ЖР() {
         return this.аЬ;
      }

      public StaffListHud.StaffState method_445__StaffListHud_tjZ5NjSZu7biFQhp_n37089() {
         return this.З;
      }

      public void ШИ(int var1) {
         this.Пд = var1;
      }

      public String эу() {
         return this.必ы;
      }

      public long 西() {
         return this.ЩД;
      }

      public StaffEntry(String var1, Component var2, StaffListHud.StaffState var3, long var4, boolean var6) {
         this.必ы = var1;
         this.Щ = var2;
         this.З = var3;
         this.ЩД = var4;
         this.аЬ = var6;
      }

      public void х(StaffListHud.StaffState var1) {
         this.З = var1;
      }

      public int хт() {
         return this.Пд;
      }

      public Component method_44d__Component_di5yuz() {
         return this.Щ;
      }

      public void ШГ(boolean var1) {
         this.аЬ = var1;
      }
   }
}

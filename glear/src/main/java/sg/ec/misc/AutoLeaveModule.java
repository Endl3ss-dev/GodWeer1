package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.player.Player;

public final class AutoLeaveModule extends Module {
   private static final long Ще = 15000L;
   private final MultiToggleSetting leaveConditionsSetting;
   private final ModeSetting leaveModeSetting;
   private final BooleanSetting leaveAfterCombatOnlySetting;
   private final SliderSetting healthSetting;
   private final SliderSetting radiusSetting;
   private final BooleanSetting disableBaritoneSetting;
   private final StaffListTracker Н;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PlayerAttackEvent> playerAttackEventListener;
   private long ЩМ;
   private boolean съ;
   private String ПI;
   private static final String MODULE_NAME = new String("AutoLeave");
   private static final String MODULE_DESCRIPTION = new String("Уходит с сервера при опасных условиях выбранным способом");
   private static final String аУг = new String("Ливать если");
   private static final String аУЖ = new String("Мало здоровья");
   private static final String аУЭ = new String("Рядом игрок");
   private static final String аУЙ = new String("Администратор в ванише");
   private static final String аУФ = new String("Тип ухода");
   private static final String аУЮ = new String("Спавн");
   private static final String аУъ = new String("Домой");
   private static final String аУЛ = new String("Хаб");
   private static final String аУO = new String("Ливать только в конце PvP");
   private static final String аУТ = new String("Здоровье");
   private static final float аУЧ = 15.0F;
   private static final float аУв = 20.0F;
   private static final String аУж = new String("Радиус");
   private static final float аУщ = 10.0F;
   private static final float аУ7 = 50.0F;
   private static final String аУl = new String("Отключать Baritone");
   private static final String аУо = new String("Мало здоровья");
   private static final String аУЪ = new String("мало здоровья");
   private static final String аУй = new String("Рядом игрок");
   private static final String аУЯ = new String("Администратор в ванише");
   private static final String аУЦ = new String("Домой");
   private static final String аУ4 = new String("home");
   private static final String аУя = new String("Хаб");
   private static final String аУ5 = new String("hub");
   private static final String аУэ = new String("spawn");
   private static final String аУ2 = new String("Мало здоровья");
   private static final String аУ6 = new String("Рядом игрок");
   private static final String аУ8 = new String("Администратор в ванише");
   private static final long аУю = 15000L;
   private static final String аУм = new String("Рядом игрок");
   private static final String аУь = new String("Мало здоровья");

   private void method_36_418(String var1) {
      if (MC.player != null && MC.player.connection != null) {
         if (this.disableBaritoneSetting.getValue() && EmbeddedBaritoneAdapter.method_32_41f()) {
            EmbeddedBaritoneAdapter.жН();
         }

         String var2;
         if (this.leaveModeSetting.is(аУЦ)) {
            var2 = аУ4;
         } else if (this.leaveModeSetting.is(аУя)) {
            var2 = аУ5;
         } else {
            var2 = аУэ;
         }

         MC.player.connection.sendCommand(var2);
         ChatMessages.show("Auto Leave: /" + var2 + " — " + var1);
         this.disable();
      }
   }

   private void method_36_42f(PlayerTickEvent var1) {
      if (MC.player != null && MC.level != null && MC.player.connection != null) {
         if (MC.player.hurtTime > 0 && MC.player.getLastHurtByMob() instanceof Player var2 && !this.Р(var2)) {
            this.Ц2();
         }

         if (!this.съ) {
            if (this.leaveConditionsSetting.isSelected(аУо) && MC.player.getHealth() <= this.healthSetting.getValue()) {
               this.method_36_434(аУЪ);
            } else {
               if (this.leaveConditionsSetting.isSelected(аУй)) {
                  Player var4 = this.method_42b__Player_z1vgfo();
                  if (var4 != null) {
                     this.method_36_434("рядом игрок " + var4.getGameProfile().name());
                     return;
                  }
               }

               if (this.leaveConditionsSetting.isSelected(аУЯ)) {
                  this.Н.method_30_41e();
                  StaffListTracker.StaffEntry var5 = this.Н
                     .method_30__ArrayList_3992yf()
                     .stream()
                     .filter(var0 -> var0.method_445__StaffListHud_tjZ5NjSZu7biFQhp_n37089() == StaffListHud.StaffState.VANISH)
                     .findFirst()
                     .orElse(null);
                  if (var5 != null) {
                     this.method_36_434("администратор в ванише: " + var5.эу());
                  }
               }
            }
         } else if (!this.leaveAfterCombatOnlySetting.getValue() || !this.method_35_413()) {
            this.method_36_418(this.ПI);
         }
      }
   }

   private void Ц2() {
      this.ЩМ = System.currentTimeMillis();
   }

   private boolean Р(Player var1) {
      return DimasikClient.getInstance().getManagers().getFriends().containsName(var1.getGameProfile().name());
   }

   private boolean method_35_8863() {
      return this.leaveConditionsSetting.isSelected(аУ2) || this.leaveConditionsSetting.isSelected(аУ6) || this.leaveConditionsSetting.isSelected(аУ8);
   }

   public AutoLeaveModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.leaveConditionsSetting = new MultiToggleSetting(аУг, new SettingOption(аУЖ, true), new SettingOption(аУЭ, true), new SettingOption(аУЙ, true));
      this.leaveModeSetting = new ModeSetting(аУФ, new SettingOption(аУЮ), new SettingOption(аУъ), new SettingOption(аУЛ)).visibleWhen(this::method_35_8863);
      this.leaveAfterCombatOnlySetting = new BooleanSetting(аУO, false).visibleWhen(this::method_35_8863);
      this.healthSetting = new SliderSetting(аУТ, 15.0F, 1.0F, 20.0F).withStep(1.0F).visibleWhen(() -> this.leaveConditionsSetting.isSelected(аУь));
      this.radiusSetting = new SliderSetting(аУж, 10.0F, 1.0F, 50.0F).withStep(1.0F).visibleWhen(() -> this.leaveConditionsSetting.isSelected(аУм));
      this.disableBaritoneSetting = new BooleanSetting(аУl, true).visibleWhen(this::method_35_8863);
      this.Н = new StaffListTracker();
      this.playerTickEventListener = this::method_36_42f;
      this.playerAttackEventListener = this::弟;
      this.ПI = "";
      this.addSettings(
         new Setting[]{
            this.leaveConditionsSetting,
            this.leaveModeSetting,
            this.leaveAfterCombatOnlySetting,
            this.healthSetting,
            this.radiusSetting,
            this.disableBaritoneSetting
         }
      );
   }

   private Player method_42b__Player_z1vgfo() {
      double var1 = (double)(this.radiusSetting.getValue() * this.radiusSetting.getValue());

      for (Player var4 : MC.level.players()) {
         if (var4 != MC.player && var4.isAlive() && !var4.isSpectator() && !this.Р(var4) && MC.player.distanceToSqr(var4) <= var1) {
            return var4;
         }
      }

      return null;
   }

   private void 弟(PlayerAttackEvent var1) {
      if (MC.player != null && var1.getPlayer() == MC.player && var1.getTarget() instanceof Player var2 && !this.Р(var2)) {
         this.Ц2();
      }
   }

   @Override
   public void onEnable() {
      this.ЩМ = 0L;
      this.съ = false;
      this.ПI = "";
      super.onEnable();
   }

   @Override
   public void onDisable() {
      this.ЩМ = 0L;
      this.съ = false;
      this.ПI = "";
      super.onDisable();
   }

   private void method_36_434(String var1) {
      if (this.leaveAfterCombatOnlySetting.getValue() && this.method_35_413()) {
         this.съ = true;
         this.ПI = var1;
         ChatMessages.show("Auto Leave ждёт окончания PvP: " + var1);
      } else {
         this.method_36_418(var1);
      }
   }

   private boolean method_35_413() {
      return this.ЩМ > 0L && System.currentTimeMillis() - this.ЩМ < 15000L;
   }
}

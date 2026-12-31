package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.minecraft.core.UUIDUtil;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.player.Player;

public class AntiBotModule extends Module {
   private final ModeSetting modeSetting;
   private final BooleanSetting removeBotSetting;
   public final List<LivingEntity> Е2;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private static final String MODULE_NAME = new String("AntiBot");
   private static final String MODULE_DESCRIPTION = new String("Игнорирует ботов от античита");
   private static final String ЗЩГ = new String("Мод");
   private static final String ЗЩт = new String("Matrix");
   private static final String ЗЩА = new String("Sloth AC");
   private static final String ЗЩг = new String("Удалять бота");
   private static final String ЗЩЖ = new String("Matrix");
   private static final String ЗЩЭ = new String("Sloth AC");

   private void ЪЯ() {
      for (Player var2 : MC.level.players()) {
         if (this.л(var2)) {
            this.Е2.remove(var2);
         } else if (!this.Е2.contains(var2)) {
            String sx = this.ш(var2);
            if (sx != null) {
               boolean sxx = !var2.getUUID().equals(UUIDUtil.createOfflinePlayerUUID(sx));
               if (sxx) {
                  this.й(var2);
               }
            }
         }
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      if (!this.Е2.isEmpty()) {
         this.Е2.clear();
      }
   }

   private void Ъм() {
      for (Player var2 : MC.level.players()) {
         if (var2 != MC.player && var2.isInvisible() && !this.Е2.contains(var2) && PlayerTeamPrefix.getPrefix(var2).getString().isEmpty()) {
            this.й(var2);
         }
      }
   }

   public void 诶В(PlayerTickEvent var1) {
      if (this.modeSetting.is(ЗЩЖ)) {
         this.ЪЯ();
      } else if (this.modeSetting.is(ЗЩЭ)) {
         this.Ъм();
      }
   }

   public AntiBotModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.modeSetting = new ModeSetting(ЗЩГ, new SettingOption(ЗЩт), new SettingOption(ЗЩА));
      this.removeBotSetting = new BooleanSetting(ЗЩг, false);
      this.Е2 = new ArrayList<>();
      this.playerTickEventListener = new EventListener<PlayerTickEvent>() {
         {
            Objects.requireNonNull(AntiBotModule.this);
         }

         public void onEvent(PlayerTickEvent event) {
            this.handleEvent(event);
         }

         public void handleEvent(PlayerTickEvent event) {
            AntiBotModule.this.诶В(event);
         }

         @Override
         public int getPriority() {
            return -1000;
         }
      };
      this.addSettings(new Setting[]{this.modeSetting, this.removeBotSetting});
   }

   private String ш(Player var1) {
      return var1 != null && var1.getGameProfile() != null ? var1.getGameProfile().name() : null;
   }

   private boolean л(Player var1) {
      if (var1 != null && var1.getGameProfile() != null) {
         DimasikClient var2 = DimasikClient.getInstance();
         if (var2 != null && var2.getManagers() != null && var2.getManagers().getFriends() != null) {
            String var3 = var1.getGameProfile().name();
            return var3 != null && var2.getManagers().getFriends().containsName(var3);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void й(Player var1) {
      this.Е2.add(var1);
      if (this.removeBotSetting.getValue()) {
         var1.remove(RemovalReason.DISCARDED);
      }
   }

   @Override
   public void onEnable() {
      super.onEnable();
   }
}

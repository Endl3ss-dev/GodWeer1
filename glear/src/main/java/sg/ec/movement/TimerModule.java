package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.util.Mth;

public class TimerModule extends Module {
   private static final String MODULE_NAME = new String("Timer");
   private final SliderSetting speedSetting;
   private final BooleanSetting smartSetting;
   private final SliderSetting decaySpeedSetting;
   private static final String MODULE_DESCRIPTION = new String("Ускоряет вас на некоторое время");
   private static final String Згц = new String("Скорость");
   private float зЪ;
   private float зй;
   private float зЯ;
   private float зЦ;
   private float з4;
   private final EventListener<PlayerTickEvent.Post> postListener;
   private static final String ЗЖЩ = new String("Умный");
   private static final String ЗЖа = new String("Скорость убывания");
   private static final TimerModule.SyncBridge З = new TimerModule.SyncBridge();
   private static final float ЗЖЕ = 1.8F;
   private static final float ЗЖЗ = 5.0F;
   private static final float ЗЖН = 0.1F;
   public static float зl = 100.0F;
   public static float зо = 0.0F;
   private static final float ЗЖс = 0.5F;
   private static final float ЗЖх = 3.0F;
   private static final float ЗЖ必 = 0.1F;
   private static final float ЗЖП = 10.0F;
   private static final float ЗЖф = 10.0F;
   private static final float ЗЖл = 100.0F;

   private boolean л(float var1, float var2, float var3, float var4, float var5) {
      return var1 == this.зЪ && var2 == this.зй && var3 == this.зЯ && var4 == this.зЦ && var5 == this.з4;
   }

   public TimerModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.speedSetting = new SliderSetting(Згц, 1.8F, 1.0F, 5.0F).withStep(0.1F);
      this.smartSetting = new BooleanSetting(ЗЖЩ, true);
      this.decaySpeedSetting = new SliderSetting(ЗЖа, 1.0F, 0.5F, 3.0F).withStep(0.1F).visibleWhen(this.smartSetting::getValue);
      this.postListener = this::з;
      this.addSettings(new Setting[]{this.speedSetting, this.smartSetting, this.decaySpeedSetting});
      DimasikClient.getInstance().getEventBus().register(З);
   }

   public void щ(float var1, float var2, float var3, float var4, float var5) {
      if (this.л(var3, var4, var5, var1, var2)) {
         зо += 2.0F;
      } else if (this.isEnabled()) {
         зо = зо - this.speedSetting.getValue() * 2.0F * this.decaySpeedSetting.getValue();
      }

      зо = Mth.clamp(зо, 0.0F, зl);
      this.зЪ = var3;
      this.зй = var4;
      this.зЯ = var5;
      this.зЦ = var1;
      this.з4 = var2;
   }

   public void з(PlayerTickEvent.Post var1) {
      if (this.smartSetting.getValue()) {
         if (зо > 10.0F) {
            TickRateScale.setBaseScale(this.speedSetting.getValue());
         } else {
            TickRateScale.setBaseScale(1.0F);
         }

         if (зо < 10.0F) {
            this.toggle();
         }
      } else {
         TickRateScale.setBaseScale(this.speedSetting.getValue());
      }
   }

   @Override
   public void onDisable() {
      TickRateScale.setBaseScale(1.0F);
      super.onDisable();
   }

   public static class SyncBridge implements MinecraftAccess {
      private final EventListener<PlayerSyncEvent> playerSyncEventListener = this::诶;

      private void 诶(PlayerSyncEvent var1) {
         if (MC.player != null) {
            TimerModule var2 = DimasikClient.getInstance().getManagers().getModules().getTimer();
            if (var2 != null) {
               var2.щ(var1.getYaw(), var1.getPitch(), (float)var1.getPosition().x, (float)var1.getPosition().y, (float)var1.getPosition().z);
            }
         }
      }
   }
}

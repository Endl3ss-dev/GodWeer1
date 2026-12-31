package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.item.BowItem;

public class FastBowModule extends Module {
   private final SliderSetting drawTicks;
   private final EventListener<PlayerTickEvent> tickListener;
   private static final String MODULE_NAME = new String("FastBow");
   private static final String MODULE_DESCRIPTION = new String("Убирает задержку при стрельбе из лука");
   private static final String DELAY_LABEL = new String("Задержка");
   private static final float DEFAULT_DRAW_TICKS = 3.0F;
   private static final float MAX_DRAW_TICKS = 10.0F;

   public FastBowModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.drawTicks = new SliderSetting(DELAY_LABEL, 3.0F, 1.0F, 10.0F).withStep(1.0F);
      this.tickListener = this::onPlayerTick;
      this.addSettings(new Setting[]{this.drawTicks});
   }

   public void onPlayerTick(PlayerTickEvent event) {
      if (MC.player != null
         && MC.player.getInventory().getSelectedItem().getItem() instanceof BowItem
         && MC.player.isUsingItem()
         && (float)MC.player.getTicksUsingItem() >= this.drawTicks.getValue()
         && (float)MC.player.getTicksUsingItem() >= this.drawTicks.getValue()) {
         MC.gameMode.releaseUsingItem(MC.player);
      }
   }
}

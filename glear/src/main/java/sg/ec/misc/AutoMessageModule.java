package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class AutoMessageModule extends Module {
   private final TextSetting message;
   private final SliderSetting delaySeconds;
   private final ElapsedTimer timer;
   private final EventListener<PlayerTickEvent> tickListener;
   private static final String MODULE_NAME = new String("AutoMessage");
   private static final String MODULE_DESCRIPTION = new String("Отправляет сообщение");
   private static final String MESSAGE_LABEL = new String("Message");
   private static final String DEFAULT_MESSAGE = new String("Hello!");
   private static final String DELAY_LABEL = new String("Delay");
   private static final float DEFAULT_DELAY_SECONDS = 30.0F;
   private static final float MAX_DELAY_SECONDS = 120.0F;
   private static final long MILLIS_PER_SECOND = 1000L;

   public void onPlayerTick(PlayerTickEvent event) {
      if (this.timer.isFloatClockOffsetReached((float)(this.delaySeconds.getValue().longValue() * 1000L))) {
         ChatMessages.sendText(this.message.getValue());
         this.timer.reset();
      }
   }

   public AutoMessageModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.message = new TextSetting(MESSAGE_LABEL, DEFAULT_MESSAGE);
      this.delaySeconds = new SliderSetting(DELAY_LABEL, 30.0F, 1.0F, 120.0F).withStep(1.0F);
      this.timer = new ElapsedTimer();
      this.tickListener = this::onPlayerTick;
      this.addSettings(new Setting[]{this.message, this.delaySeconds});
   }
}

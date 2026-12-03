package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class PlayerEmotesModule extends Module {
   private final KeybindSetting emoteMenuKeybindSetting;
   private final BooleanSetting keepWhileMovingSetting;
   private final ModeSetting visibilitySetting;
   private final EventListener<InputKeyEvent> keyListener;
   private final EventListener<HudRenderEvent> hudRenderListener;
   private EmoteWheelScreen closingScreen;
   private static final String MODULE_NAME = new String("PlayerEmotes");
   private static final String MODULE_DESCRIPTION = new String("Колесо эмоций");
   private static final String MENU_KEY_LABEL = new String("Emote menu");
   private static final String KEEP_MOVING_LABEL = new String("Keep While Moving");
   private static final String VISIBILITY_LABEL = new String("Видимость");
   private static final String ALL_OPTION = new String("Все");
   private static final String PARTY_OPTION = new String("Только пати");
   private static final String PARTY_SELECTION = new String("Только пати");

   public void setClosingScreen(EmoteWheelScreen screen) {
      this.closingScreen = screen;
   }

   private void onInputKey(InputKeyEvent event) {
      if (event.getKeyCode() == this.emoteMenuKeybindSetting.getValue()) {
         if (event.getAction() == 1 && MC.gui.screen() == null && MC.player != null && MC.player == MC.getCameraEntity()) {
            MC.gui.setScreen(new EmoteWheelScreen(this, this.emoteMenuKeybindSetting.getValue()));
         } else if (event.getAction() == 0 && MC.gui.screen() instanceof EmoteWheelScreen screen) {
            screen.finish(true);
         }
      }
   }

   @Override
   public void onDisable() {
      EmotePartySync.method_418__C_781G7imWXPfUQrzq_13ehp0o().кЦ();
      if (MC.gui.screen() instanceof EmoteWheelScreen screen) {
         screen.finish(false);
      }

      this.closingScreen = null;
   }

   private void onHudRender(HudRenderEvent event) {
      if (this.closingScreen != null && event.getGraphics() != null && this.closingScreen.renderClosing(event.getGraphics())) {
         this.closingScreen = null;
      }
   }

   public PlayerEmotesModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.emoteMenuKeybindSetting = new KeybindSetting(MENU_KEY_LABEL, 66);
      this.keepWhileMovingSetting = new BooleanSetting(KEEP_MOVING_LABEL, false);
      this.visibilitySetting = new ModeSetting(VISIBILITY_LABEL, new SettingOption(ALL_OPTION), new SettingOption(PARTY_OPTION));
      this.keyListener = this::onInputKey;
      this.hudRenderListener = this::onHudRender;
      this.addSettings(new Setting[]{this.emoteMenuKeybindSetting, this.keepWhileMovingSetting, this.visibilitySetting});
      EmotePartySync.method_418__C_781G7imWXPfUQrzq_13ehp0o()
         .И(this::isEnabled, () -> this.visibilitySetting.is(PARTY_SELECTION), this.keepWhileMovingSetting::getValue);
   }
}

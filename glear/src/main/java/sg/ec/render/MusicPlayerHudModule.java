package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Locale;
import org.lwjgl.glfw.GLFW;

public final class MusicPlayerHudModule extends Module {
   private final ModeSetting appearanceSetting;
   private final KeybindSetting openKeybindSetting;
   private final EventListener<InputKeyEvent> keyListener;
   private static final String SECOND_APPEARANCE_SELECTION = new String("Второй");
   private static final String MODULE_NAME = new String("MusicPlayer");
   private static final String MODULE_DESCRIPTION = new String("Обложка, управление и текст текущего трека");
   private static final String APPEARANCE_LABEL = new String("Вид");
   private static final String FIRST_APPEARANCE_OPTION = new String("Первый");
   private static final String SECOND_APPEARANCE_OPTION = new String("Второй");
   private static final String OPEN_KEY_LABEL = new String("Клавиша открытия");

   @Override
   public void onEnable() {
      MusicPlaybackController.Д().ьУ();
   }

   public MusicPlayerHudModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.appearanceSetting = new ModeSetting(APPEARANCE_LABEL, new SettingOption(FIRST_APPEARANCE_OPTION), new SettingOption(SECOND_APPEARANCE_OPTION));
      this.openKeybindSetting = new KeybindSetting(OPEN_KEY_LABEL, 296);
      this.keyListener = event -> {
         if (!BotWorldContexts.isBackgroundContext() && event.getAction() == 1 && event.getKeyCode() == this.getOpenKey() && MC.gui.screen() == null) {
            MC.gui.setScreen(new MusicPlayerScreen(this));
         }
      };
      this.addSettings(new Setting[]{this.appearanceSetting, this.openKeybindSetting});
   }

   public String getOpenKeyName() {
      String keyName = GLFW.glfwGetKeyName(this.getOpenKey(), 0);
      return keyName != null
         ? keyName.toUpperCase(Locale.ROOT)
         : (this.getOpenKey() >= 290 && this.getOpenKey() <= 314 ? "F" + (this.getOpenKey() - 290 + 1) : Integer.toString(this.getOpenKey()));
   }

   public boolean usesSecondAppearance() {
      return this.appearanceSetting.is(SECOND_APPEARANCE_SELECTION);
   }

   @Override
   public void onDisable() {
      MusicPlaybackController.Д().ью();
      if (MC.gui.screen() instanceof MusicPlayerScreen screen) {
         screen.close();
      }

      MusicPlaybackController.Д().ьЗ();
   }

   public int getOpenKey() {
      return this.openKeybindSetting.getValue();
   }
}

package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;

public final class MainMenuScreenSelector {
   public static Screen select(Screen screen, boolean worldLoaded) {
      if (UnhookState.诶Б()) {
         return screen;
      } else {
         return (Screen)(screen instanceof TitleScreen || screen == null && !worldLoaded ? new DimasikMainMenuScreen() : screen);
      }
   }

   private MainMenuScreenSelector() {
   }
}

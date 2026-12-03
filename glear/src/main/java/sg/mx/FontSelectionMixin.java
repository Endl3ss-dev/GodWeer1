package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.FontDescription;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import sg.ec.render.CustomFontModule;

@Mixin({Font.class})
public class FontSelectionMixin {
   @ModifyVariable(
      method = {"getGlyphSource"},
      at = {@At("HEAD")},
      argsOnly = true
   )
   private FontDescription dimasik$customFont(FontDescription font) {
      return CustomFontModule.selectFont(font);
   }
}

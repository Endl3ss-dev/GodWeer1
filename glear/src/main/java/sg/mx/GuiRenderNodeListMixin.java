package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import sg.ec.GuiRenderListFactory;

@Mixin(
   targets = {"net.minecraft.client.renderer.state.gui.GuiRenderState$Node"}
)
public class GuiRenderNodeListMixin {
   @Redirect(
      method = {"addGlyph"},
      at = {@At(
         value = "NEW",
         target = "java/util/ArrayList"
      )},
      require = 0
   )
   private ArrayList presizeGlyphs() {
      return GuiRenderListFactory.createGlyphList();
   }

   @Redirect(
      method = {"addGuiElement"},
      at = {@At(
         value = "NEW",
         target = "java/util/ArrayList"
      )},
      require = 0
   )
   private ArrayList presizeElements() {
      return GuiRenderListFactory.createElementList();
   }

   @Redirect(
      method = {"addText"},
      at = {@At(
         value = "NEW",
         target = "java/util/ArrayList"
      )},
      require = 0
   )
   private ArrayList presizeText() {
      return GuiRenderListFactory.createTextList();
   }
}

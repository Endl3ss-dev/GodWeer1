package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import net.minecraft.client.renderer.state.gui.ScreenArea;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import sg.ec.GuiScreenAreaList;

@Mixin({GuiRenderState.class})
public class GuiRenderStateMixin {
   @Redirect(
      method = {"navigateToAboveHighestElementWithIntersectingBounds"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/state/gui/GuiRenderState;hasIntersection(Lnet/minecraft/client/gui/navigation/ScreenRectangle;Ljava/util/List;)Z"
      )}
   )
   private boolean indexedIntersection(GuiRenderState var1, ScreenRectangle var2, List<? extends ScreenArea> var3) {
      return GuiScreenAreaList.intersectsAny(var2, var3);
   }
}

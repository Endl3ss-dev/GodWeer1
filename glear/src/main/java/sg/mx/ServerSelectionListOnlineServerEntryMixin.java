package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.layouts.LayoutElement;
import net.minecraft.client.gui.screens.multiplayer.ServerSelectionList.OnlineServerEntry;
import net.minecraft.client.multiplayer.ServerData;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.PinnedServers;

@Mixin({OnlineServerEntry.class})
public abstract class ServerSelectionListOnlineServerEntryMixin {
   @Shadow
   @Final
   private ServerData serverData;

   @Inject(
      method = {"extractContent"},
      at = {@At("HEAD")}
   )
   private void dimasik$drawPinnedBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, boolean hovered, float partialTick, CallbackInfo callback) {
      PinnedServers.Background background = PinnedServers.getBackground(this.serverData);
      if (background != null) {
         LayoutElement layout = (LayoutElement)(Object)this;
         int minX = layout.getX();
         int minY = layout.getY();
         int maxX = minX + layout.getWidth();
         int maxY = minY + layout.getHeight();
         graphics.fill(minX, minY, maxX, maxY, background.fill(hovered));
      }
   }
}

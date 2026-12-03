package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.pip.PictureInPictureRenderer;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.AuctionCatalogPanel;
import sg.ec.BackpackPreviewRenderer;
import sg.ec.BackpackPreviewState;
import sg.ec.DimasikClient;
import sg.ec.GuiRenderContext;
import sg.ec.HatPreviewRenderer;
import sg.ec.HatPreviewState;
import sg.ec.HudRenderEvent;
import sg.ec.LoadingOverlayRenderer;
import sg.ec.MusicPlayerScreen;
import sg.ec.UnhookState;
import sg.ec.WingPreviewRenderer;
import sg.ec.WingPreviewState;

@Mixin({GuiRenderer.class})
public class GuiRendererHooksMixin {
   @Shadow
   @Final
   @Mutable
   private Map<Class<? extends PictureInPictureRenderState>, PictureInPictureRenderer<?>> pictureInPictureRenderers;

   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void addWingRenderer(CallbackInfo callback) {
      Map renderers = new HashMap<>(this.pictureInPictureRenderers);
      renderers.put(WingPreviewState.class, new WingPreviewRenderer());
      renderers.put(HatPreviewState.class, new HatPreviewRenderer());
      renderers.put(BackpackPreviewState.class, new BackpackPreviewRenderer());
      this.pictureInPictureRenderers = Map.copyOf(renderers);
   }

   @Inject(
      method = {"render()V"},
      at = {@At("TAIL")}
   )
   private void renders(CallbackInfo callback) {
      if (!UnhookState.诶Б()) {
         HudRenderEvent.AfterGui event = new HudRenderEvent.AfterGui(
            (float)Minecraft.getInstance().mouseHandler.xpos(), (float)Minecraft.getInstance().mouseHandler.ypos()
         );
         DimasikClient.getInstance().getEventBus().post(event);
         AuctionCatalogPanel.зO();
         LoadingOverlayRenderer.renderPending();
         if (Minecraft.getInstance().gui.screen() instanceof MusicPlayerScreen musicScreen) {
            musicScreen.renderAfterGui();
         }
      }

      GuiRenderContext.advanceItemFrame();
   }
}

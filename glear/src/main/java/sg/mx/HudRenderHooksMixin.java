package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.ChatFormatting;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.Team;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.ArrowWheelScreen;
import sg.ec.AutoSwapWheelScreen;
import sg.ec.DimasikClient;
import sg.ec.DisplayedItemQueryEvent;
import sg.ec.DropdownGuiScreen;
import sg.ec.HudRenderEvent;
import sg.ec.ModuleBrowserScreen;
import sg.ec.NameProtectText;
import sg.ec.PotionWheelScreen;
import sg.ec.ScoreboardHud;
import sg.ec.ScoreboardPanelRenderer;
import sg.ec.ScoreboardValueEditor;
import sg.ec.UnhookState;
import sg.ec.VisualEffectEvent;
import sg.ec.VisualEffectQueries;

@Mixin({Hud.class})
public class HudRenderHooksMixin {
   @Unique
   private final ScoreboardPanelRenderer dimas$scoreboardPanel = new ScoreboardPanelRenderer();
   @Shadow
   @Final
   private static Identifier POWDER_SNOW_OUTLINE_LOCATION;

   @Inject(
      method = {"extractItemHotbar"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void hideVanillaHotbar(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo callback) {
      if (!UnhookState.诶Б()) {
         // Объект события создаётся на каждый кадр; без подписчиков его можно не создавать.
         if (DimasikClient.getInstance().getEventBus().hasActiveListeners(HudRenderEvent.Hotbar.class)) {
            HudRenderEvent.Hotbar event = new HudRenderEvent.Hotbar(
               (float)Minecraft.getInstance().mouseHandler.xpos(), (float)Minecraft.getInstance().mouseHandler.ypos(), graphics
            );
            DimasikClient.getInstance().getEventBus().post(event);
            if (event.isCancelled()) {
               callback.cancel();
            }
         }
      }
   }

   @Inject(
      method = {"extractTextureOverlay"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void hidePowderSnowOverlay(GuiGraphicsExtractor graphics, Identifier texture, float alpha, CallbackInfo callback) {
      if (texture == POWDER_SNOW_OUTLINE_LOCATION && VisualEffectQueries.isSuppressed(VisualEffectEvent.Type.POWDER_SNOW)) {
         callback.cancel();
      }
   }

   @Inject(
      method = {"extractCrosshair"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void hideCrosshairInClickGui(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo callback) {
      if (!UnhookState.诶Б()) {
         // Объект события создаётся на каждый кадр; без подписчиков его можно не создавать.
         if (DimasikClient.getInstance().getEventBus().hasActiveListeners(HudRenderEvent.Crosshair.class)) {
            HudRenderEvent.Crosshair event = new HudRenderEvent.Crosshair(
               (float)Minecraft.getInstance().mouseHandler.xpos(), (float)Minecraft.getInstance().mouseHandler.ypos(), graphics
            );
            DimasikClient.getInstance().getEventBus().post(event);
            if (event.isCancelled()) {
               callback.cancel();
            }
         }

         if (Minecraft.getInstance().gui.screen() instanceof DropdownGuiScreen) {
            callback.cancel();
         }

         if (Minecraft.getInstance().gui.screen() instanceof ModuleBrowserScreen
            || Minecraft.getInstance().gui.screen() instanceof PotionWheelScreen
            || Minecraft.getInstance().gui.screen() instanceof AutoSwapWheelScreen
            || Minecraft.getInstance().gui.screen() instanceof ArrowWheelScreen) {
            callback.cancel();
         }
      }
   }

   @Inject(
      method = {"extractCameraOverlays"},
      at = {@At("HEAD")}
   )
   private void render(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo callback) {
      if (!UnhookState.诶Б()
         && DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getEventBus().hasActiveListeners(HudRenderEvent.class)) {
         // Объект события создаётся каждый кадр, поэтому при отсутствии подписчиков не создаём
         // его вовсе: это самая частая аллокация в кадровом пути HUD.
         HudRenderEvent event = new HudRenderEvent(
            (float)Minecraft.getInstance().mouseHandler.xpos(), (float)Minecraft.getInstance().mouseHandler.ypos(), graphics
         );
         DimasikClient.getInstance().getEventBus().post(event);
      }
   }

   @Inject(
      method = {"extractVignette"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderVignetteOverlay(GuiGraphicsExtractor graphics, Entity entity, CallbackInfo callback) {
      if (VisualEffectQueries.isSuppressed(VisualEffectEvent.Type.VIGNETTE)) {
         callback.cancel();
      }
   }

   @Inject(
      method = {"extractTitle"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderTitleAndSubtitle(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo callback) {
      if (VisualEffectQueries.isSuppressed(VisualEffectEvent.Type.TITLE)) {
         callback.cancel();
      }
   }

   @WrapOperation(
      method = {"lambda$displayScoreboardSidebar$1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/scores/PlayerTeam;formatNameForTeam(Lnet/minecraft/world/scores/Team;Lnet/minecraft/network/chat/Component;)Lnet/minecraft/network/chat/MutableComponent;"
      )}
   )
   private MutableComponent hideSidebarRowIdentifier(Team team, Component name, Operation<MutableComponent> original) {
      if (ScoreboardHud.т9() && team != null) {
         String text = ChatFormatting.stripFormatting(name.getString());
         if (text != null && !text.isEmpty() && text.chars().allMatch(var0 -> var0 >= 48 && var0 <= 57)) {
            return (MutableComponent)original.call(new Object[]{team, Component.empty()});
         }
      }

      return (MutableComponent)original.call(new Object[]{team, name});
   }

   @Inject(
      method = {"displayScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/scores/Objective;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderScoreboardSidebar(GuiGraphicsExtractor graphics, Objective objective, CallbackInfo callback) {
      NameProtectText.beginScoreboard();
      ScoreboardValueEditor.beginCapture();
      if (VisualEffectQueries.isSuppressed(VisualEffectEvent.Type.SCOREBOARD)) {
         ScoreboardHud hiddenScoreboard = ScoreboardHud.method_425__ScoreboardHud_h6vkhz();
         if (hiddenScoreboard != null) {
            hiddenScoreboard.method_34_42c();
         }

         ScoreboardValueEditor.endCapture();
         NameProtectText.endScoreboard();
         callback.cancel();
      } else {
         ScoreboardHud scoreboard = ScoreboardHud.method_425__ScoreboardHud_h6vkhz();
         this.dimas$scoreboardPanel.begin(objective);
         if (scoreboard != null) {
            scoreboard.я(graphics);
         }
      }
   }

   @Inject(
      method = {"displayScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/scores/Objective;)V"},
      at = {@At("RETURN")}
   )
   private void endScoreboardSidebar(GuiGraphicsExtractor graphics, Objective objective, CallbackInfo callback) {
      this.dimas$scoreboardPanel.end(graphics);
      ScoreboardHud scoreboard = ScoreboardHud.method_425__ScoreboardHud_h6vkhz();
      if (scoreboard != null) {
         scoreboard.l(graphics);
      }

      ScoreboardValueEditor.endCapture();
      NameProtectText.endScoreboard();
   }

   @WrapOperation(
      method = {"displayScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/scores/Objective;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fill(IIIII)V"
      )}
   )
   private void captureScoreboardFill(GuiGraphicsExtractor graphics, int left, int top, int right, int bottom, int color, Operation<Void> original) {
      ScoreboardHud scoreboard = ScoreboardHud.method_425__ScoreboardHud_h6vkhz();
      if (scoreboard != null) {
         scoreboard.я(left, top, right, bottom);
      }

      if (!this.dimas$scoreboardPanel.captureFill(left, top, right, bottom)) {
         original.call(new Object[]{graphics, left, top, right, bottom, color});
      }
   }

   @WrapOperation(
      method = {"displayScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/scores/Objective;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;text(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;IIIZ)V",
         ordinal = 0
      ), @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;text(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;IIIZ)V",
         ordinal = 1
      )}
   )
   private void decorateScoreboardText(
      GuiGraphicsExtractor graphics, Font font, Component component, int x, int y, int color, boolean shadow, Operation<Void> original
   ) {
      Component protectedComponent = NameProtectText.protectScoreboardComponent(component);
      Component editedComponent = ScoreboardValueEditor.protectComponent(protectedComponent);
      this.dimas$scoreboardPanel.deferOrRun(() -> {
         ScoreboardValueEditor.renderHighlights(graphics, font, protectedComponent, x, y);
         NameProtectText.beginProtectedDraw();

         try {
            if (!this.dimas$scoreboardPanel.drawText(graphics, editedComponent, x, y, color)) {
               original.call(new Object[]{graphics, font, editedComponent, x, y, color, shadow});
            }
         } finally {
            NameProtectText.endProtectedDraw();
         }
      });
   }

   @WrapOperation(
      method = {"displayScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/scores/Objective;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;text(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;IIIZ)V",
         ordinal = 2
      )}
   )
   private void hideCustomScoreboardScores(
      GuiGraphicsExtractor graphics, Font font, Component component, int x, int y, int color, boolean shadow, Operation<Void> original
   ) {
      if (!ScoreboardHud.т9()) {
         original.call(new Object[]{graphics, font, component, x, y, color, shadow});
      }
   }

   @ModifyExpressionValue(
      method = {"extractItemHotbar"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/player/Inventory;getSelectedSlot()I"
      )}
   )
   private int replaceRenderedHotbarSlot(int slot) {
      if (UnhookState.诶Б()) {
         return slot;
      } else {
         DisplayedItemQueryEvent event = DisplayedItemQueryEvent.INSTANCE.querySelectedSlot(slot);
         DimasikClient.getInstance().getEventBus().post(event);
         return event.getSlot();
      }
   }

   @ModifyExpressionValue(
      method = {"tick()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/player/Inventory;getSelectedItem()Lnet/minecraft/world/item/ItemStack;"
      )}
   )
   private ItemStack replaceHighlightedHotbarStack(ItemStack stack) {
      Minecraft client = Minecraft.getInstance();
      if (!UnhookState.诶Б() && client.player != null) {
         DisplayedItemQueryEvent event = DisplayedItemQueryEvent.INSTANCE.queryMainHandStack(client.player, stack);
         DimasikClient.getInstance().getEventBus().post(event);
         return event.getStack();
      } else {
         return stack;
      }
   }
}

package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.UUID;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.DimasikClient;
import sg.ec.FakeRekText;
import sg.ec.HudObstacleAvoidance;
import sg.ec.NameProtectText;
import sg.ec.VisualAnimationEvents;

@Mixin({PlayerTabOverlay.class})
public class PlayerTabOverlayDisplayMixin {
   @Shadow
   private Component footer;
   @Shadow
   private Component header;
   @Unique
   private Component dimas$originalFooter;
   @Unique
   private Component dimas$originalHeader;
   @Unique
   private Component dimas$sourceFooter;
   @Unique
   private Component dimas$sourceHeader;
   @Unique
   private Component dimas$protectedFooter;
   @Unique
   private Component dimas$protectedHeader;
   @Unique
   private boolean dimas$animationMatrixPushed;
   @Unique
   private final WeakHashMap<PlayerInfo, Component> dimas$sourceNameCache = new WeakHashMap<>();
   @Unique
   private final WeakHashMap<PlayerInfo, Component> dimas$protectedNameCache = new WeakHashMap<>();
   @Unique
   private int dimas$protectionSignature;
   @Unique
   private boolean dimas$nameProtectEnabled;
   @Unique
   private UUID dimas$localPlayerUuid;
   private static final float Ещш = 0.5F;
   private static final float Ещц = 10.0F;

   @Inject(
      method = {"extractRenderState"},
      at = {@At("HEAD")}
   )
   private void dimas$beginTabCapture(GuiGraphicsExtractor graphics, int screenWidth, Scoreboard scoreboard, Objective objective, CallbackInfo callback) {
      this.dimas$originalFooter = this.footer;
      this.dimas$originalHeader = this.header;
      Minecraft client = Minecraft.getInstance();
      this.dimas$nameProtectEnabled = NameProtectText.isEnabled();
      int protectionSignature = NameProtectText.getProtectionSignature();
      if (protectionSignature != this.dimas$protectionSignature) {
         this.dimas$protectionSignature = protectionSignature;
         this.dimas$sourceNameCache.clear();
         this.dimas$protectedNameCache.clear();
         this.dimas$sourceFooter = null;
         this.dimas$sourceHeader = null;
      }

      this.dimas$localPlayerUuid = client.player == null ? null : client.player.getUUID();
      if (this.dimas$sourceFooter != this.footer) {
         this.dimas$sourceFooter = this.footer;
         this.dimas$protectedFooter = NameProtectText.protectServerLinks(this.footer);
      }

      if (this.dimas$sourceHeader != this.header) {
         this.dimas$sourceHeader = this.header;
         this.dimas$protectedHeader = NameProtectText.protectServerLinks(this.header);
      }

      this.footer = this.dimas$protectedFooter;
      this.header = this.dimas$protectedHeader;
      boolean keyDown = client.options != null && client.options.keyPlayerList.isDown();
      VisualAnimationEvents.PlayerList animation = dimas$playerListAnimation(keyDown);
      this.dimas$animationMatrixPushed = animation.isEnabled();
      if (this.dimas$animationMatrixPushed) {
         float scale = animation.getScale();
         float pivotX = (float)screenWidth * 0.5F;
         float pivotY = 10.0F;
         graphics.pose().pushMatrix();
         graphics.pose().translate(pivotX, pivotY);
         graphics.pose().scale(scale, scale);
         graphics.pose().translate(-pivotX, -pivotY);
      }

      HudObstacleAvoidance.beginPlayerListCapture();
      NameProtectText.beginManualTransform();
      NameProtectText.beginTabList();
   }

   @Inject(
      method = {"getNameForDisplay"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void dimas$protectTabPlayerName(PlayerInfo playerInfo, CallbackInfoReturnable<Component> result) {
      Component displayName = (Component)result.getReturnValue();
      if (displayName != null) {
         if (FakeRekText.isEnabled()) {
            result.setReturnValue(
               FakeRekText.transformComponent(this.dimas$nameProtectEnabled ? NameProtectText.protectDisplayComponent(displayName) : displayName)
            );
         } else if (this.dimas$nameProtectEnabled) {
            Component sourceName = playerInfo.getTabListDisplayName();
            if (sourceName == null) {
               sourceName = PlayerTeam.formatNameForTeam(playerInfo.getTeam(), Component.literal(playerInfo.getProfile().name()));
            }

            Component var9 = sourceName.copy().withStyle(displayName.getStyle());
            Component cachedSourceName = this.dimas$sourceNameCache.get(playerInfo);
            Component cachedProtectedName = this.dimas$protectedNameCache.get(playerInfo);
            if (cachedProtectedName == null || cachedSourceName != var9 && (cachedSourceName == null || !cachedSourceName.equals(var9))) {
               boolean localPlayer = this.dimas$localPlayerUuid != null && playerInfo.getProfile().id().equals(this.dimas$localPlayerUuid);
               Component protectedName = localPlayer ? NameProtectText.protectSelfName(var9) : NameProtectText.К(var9);
               this.dimas$sourceNameCache.put(playerInfo, var9);
               this.dimas$protectedNameCache.put(playerInfo, protectedName);
               result.setReturnValue(protectedName);
            } else {
               result.setReturnValue(cachedProtectedName);
            }
         }
      }
   }

   @WrapOperation(
      method = {"extractRenderState"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fill(IIIII)V"
      )}
   )
   private void dimas$captureTabFill(GuiGraphicsExtractor graphics, int left, int top, int right, int bottom, int color, Operation<Void> original) {
      HudObstacleAvoidance.capturePlayerListFill(left, top, right, bottom);
      original.call(new Object[]{graphics, left, top, right, bottom, color});
   }

   @Inject(
      method = {"extractRenderState"},
      at = {@At("RETURN")}
   )
   private void dimas$endTabCapture(GuiGraphicsExtractor graphics, int screenWidth, Scoreboard scoreboard, Objective objective, CallbackInfo callback) {
      try {
         HudObstacleAvoidance.endPlayerListCapture();
      } finally {
         if (this.dimas$animationMatrixPushed) {
            graphics.pose().popMatrix();
            this.dimas$animationMatrixPushed = false;
         }

         this.footer = this.dimas$originalFooter;
         this.header = this.dimas$originalHeader;
         this.dimas$originalFooter = null;
         this.dimas$originalHeader = null;
         this.dimas$nameProtectEnabled = false;
         this.dimas$localPlayerUuid = null;
         NameProtectText.endTabList();
         NameProtectText.endManualTransform();
      }
   }

   @Unique
   private static VisualAnimationEvents.PlayerList dimas$playerListAnimation(boolean keyDown) {
      VisualAnimationEvents.PlayerList event = new VisualAnimationEvents.PlayerList(keyDown);
      if (DimasikClient.getInstance() != null && DimasikClient.getInstance().getEventBus() != null) {
         DimasikClient.getInstance().getEventBus().post(event);
      }

      return event;
   }
}

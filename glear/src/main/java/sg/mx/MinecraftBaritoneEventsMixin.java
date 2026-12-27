package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.event.events.PlayerUpdateEvent;
import baritone.api.event.events.TickEvent;
import baritone.api.event.events.WorldEvent;
import baritone.api.event.events.type.EventState;
import java.util.function.BiFunction;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Minecraft.class})
public class MinecraftBaritoneEventsMixin {
   @Shadow
   public LocalPlayer player;
   @Shadow
   public ClientLevel level;
   @Unique
   private BiFunction<EventState, TickEvent.Type, TickEvent> tickProvider;

   @Inject(
      method = {"<init>"},
      at = {@At("RETURN")}
   )
   private void postInit(CallbackInfo callback) {
      BaritoneAPI.getProvider().getPrimaryBaritone();
   }

   @Inject(
      method = {"tick"},
      at = {@At(
         value = "FIELD",
         opcode = 180,
         target = "net/minecraft/client/Minecraft.gui:Lnet/minecraft/client/gui/Gui;",
         ordinal = 0,
         shift = Shift.BEFORE
      )},
      slice = {@Slice(
         from = @At(
            value = "FIELD",
            opcode = 181,
            target = "net/minecraft/client/Minecraft.missTime:I"
         )
      )}
   )
   private void runTick(CallbackInfo callback) {
      this.tickProvider = TickEvent.createNextProvider();

      for (IBaritone baritone : BaritoneAPI.getProvider().getAllBaritones()) {
         TickEvent.Type tickType = baritone.getPlayerContext().player() != null && baritone.getPlayerContext().world() != null
            ? TickEvent.Type.IN
            : TickEvent.Type.OUT;
         baritone.getGameEventHandler().onTick(this.tickProvider.apply(EventState.PRE, tickType));
      }
   }

   @Inject(
      method = {"tick"},
      at = {@At("RETURN")}
   )
   private void postRunTick(CallbackInfo callback) {
      if (this.tickProvider != null) {
         for (IBaritone baritone : BaritoneAPI.getProvider().getAllBaritones()) {
            TickEvent.Type tickType = baritone.getPlayerContext().player() != null && baritone.getPlayerContext().world() != null
               ? TickEvent.Type.IN
               : TickEvent.Type.OUT;
            baritone.getGameEventHandler().onPostTick(this.tickProvider.apply(EventState.POST, tickType));
         }

         this.tickProvider = null;
      }
   }

   @Inject(
      method = {"tick"},
      at = {@At(
         value = "INVOKE",
         target = "net/minecraft/client/multiplayer/ClientLevel.tickEntities()V",
         shift = Shift.AFTER
      )}
   )
   private void postUpdateEntities(CallbackInfo callback) {
      IBaritone baritone = BaritoneAPI.getProvider().getBaritoneForPlayer(this.player);
      if (baritone != null) {
         baritone.getGameEventHandler().onPlayerUpdate(new PlayerUpdateEvent(EventState.POST));
      }
   }

   @Inject(
      method = {"setLevel"},
      at = {@At("HEAD")}
   )
   private void preLoadWorld(ClientLevel level, CallbackInfo callback) {
      if (this.level != null || level != null) {
         BaritoneAPI.getProvider().getPrimaryBaritone().getGameEventHandler().onWorldEvent(new WorldEvent(level, EventState.PRE));
      }
   }

   @Inject(
      method = {"setLevel"},
      at = {@At("RETURN")}
   )
   private void postLoadWorld(ClientLevel level, CallbackInfo callback) {
      BaritoneAPI.getProvider().getPrimaryBaritone().getGameEventHandler().onWorldEvent(new WorldEvent(level, EventState.POST));
   }

   @Redirect(
      method = {"tick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;screen()Lnet/minecraft/client/gui/screens/Screen;"
      )},
      slice = {@Slice(
         from = @At(
            value = "FIELD",
            opcode = 181,
            target = "net/minecraft/client/Minecraft.missTime:I"
         ),
         to = @At(
            value = "CONSTANT",
            args = {"stringValue=Keybindings"}
         )
      )}
   )
   private Screen passEvents(Gui gui) {
      return BaritoneAPI.getProvider().getPrimaryBaritone().getPathingBehavior().isPathing() && this.player != null ? null : gui.screen();
   }
}

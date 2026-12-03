package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.event.events.PlayerUpdateEvent;
import baritone.api.event.events.SprintStateEvent;
import baritone.api.event.events.type.EventState;
import baritone.behavior.LookBehavior;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Abilities;
import net.minecraft.world.entity.player.Input;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Group;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({LocalPlayer.class})
public class LocalPlayerBaritoneInputMixin {
   private static final String baritone$mayFlyMethodName = new String("mayFly");
   @Unique
   private static final MethodHandle MAY_FLY = baritone$resolveMayFly();

   @Unique
   private static MethodHandle baritone$resolveMayFly() {
      try {
         Lookup lookup = MethodHandles.publicLookup();
         return lookup.findVirtual(LocalPlayer.class, baritone$mayFlyMethodName, MethodType.methodType(boolean.class));
      } catch (NoSuchMethodException var1) {
         return null;
      } catch (IllegalAccessException var2) {
         throw new RuntimeException(var2);
      }
   }

   @Inject(
      method = {"tick"},
      at = {@At(
         value = "INVOKE",
         target = "net/minecraft/client/player/AbstractClientPlayer.tick()V",
         shift = Shift.AFTER
      )}
   )
   private void onPreUpdate(CallbackInfo callback) {
      IBaritone baritone = BaritoneAPI.getProvider().getBaritoneForPlayer((LocalPlayer)(Object)this);
      if (baritone != null) {
         baritone.getGameEventHandler().onPlayerUpdate(new PlayerUpdateEvent(EventState.PRE));
      }
   }

   @Redirect(
      method = {"aiStep"},
      at = {@At(
         value = "FIELD",
         target = "net/minecraft/world/entity/player/Abilities.mayfly:Z"
      )}
   )
   @Group(
      name = "mayFly",
      min = 1,
      max = 1
   )
   private boolean isAllowFlying(Abilities abilities) {
      IBaritone baritone = BaritoneAPI.getProvider().getBaritoneForPlayer((LocalPlayer)(Object)this);
      return baritone == null ? abilities.mayfly : !baritone.getPathingBehavior().isPathing() && abilities.mayfly;
   }

   @Redirect(
      method = {"aiStep"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;mayFly()Z"
      )}
   )
   @Group(
      name = "mayFly",
      min = 1,
      max = 1
   )
   private boolean onMayFlyNeoforge(LocalPlayer player) throws Throwable {
      IBaritone baritone = BaritoneAPI.getProvider().getBaritoneForPlayer((LocalPlayer)(Object)this);
      return baritone == null
         ? (boolean)MAY_FLY.invokeExact((LocalPlayer)player)
         : !baritone.getPathingBehavior().isPathing() && (boolean)MAY_FLY.invokeExact((LocalPlayer)player);
   }

   @Redirect(
      method = {"aiStep"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/player/Input;sprint()Z"
      )}
   )
   private boolean redirectSprintInput(Input input) {
      IBaritone baritone = BaritoneAPI.getProvider().getBaritoneForPlayer((LocalPlayer)(Object)this);
      if (baritone == null) {
         return input.sprint();
      } else {
         SprintStateEvent event = new SprintStateEvent();
         baritone.getGameEventHandler().onPlayerSprintState(event);
         if (event.getState() != null) {
            return event.getState();
         } else {
            return baritone != BaritoneAPI.getProvider().getPrimaryBaritone() ? false : input.sprint();
         }
      }
   }

   @Inject(
      method = {"rideTick"},
      at = {@At("HEAD")}
   )
   private void updateRidden(CallbackInfo callback) {
      IBaritone baritone = BaritoneAPI.getProvider().getBaritoneForPlayer((LocalPlayer)(Object)this);
      if (baritone != null) {
         ((LookBehavior)baritone.getLookBehavior()).pig();
      }
   }

   @Redirect(
      method = {"aiStep"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;tryToStartFallFlying()Z"
      )}
   )
   private boolean tryToStartFallFlying(LocalPlayer player) {
      IBaritone baritone = BaritoneAPI.getProvider().getBaritoneForPlayer(player);
      return baritone != null && baritone.getPathingBehavior().isPathing() ? false : player.tryToStartFallFlying();
   }
}

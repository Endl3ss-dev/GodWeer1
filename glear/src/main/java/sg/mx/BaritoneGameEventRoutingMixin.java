package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.BaritoneChatFilter;
import sg.ec.BaritoneClientControls;
import sg.ec.BotBaritone;
import sg.ec.UnhookState;

@Pseudo
@Mixin(
   targets = {"baritone.event.GameEventHandler"},
   remap = false
)
public abstract class BaritoneGameEventRoutingMixin {
   private static final String GET_MESSAGE_METHOD = new String("getMessage");
   private static final String BARITONE_PREFIX = new String("#");
   private static final String PREFIX_MEMBER = new String("prefix");
   private static final String PREFIX_FIELD = new String("prefix");
   private static final String CANCEL_METHOD = new String("cancel");

   @Inject(
      method = {"onTick", "onPostTick"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bot$tick(CallbackInfo callback) {
      BaritoneClientControls.applySettings();
      if (UnhookState.诶Б() || BotBaritone.shouldSkipTick(this)) {
         callback.cancel();
      }
   }

   @Inject(
      method = {"onRenderPass"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bot$render(CallbackInfo callback) {
      if (UnhookState.诶Б() || BotBaritone.ownsEventBus(this)) {
         callback.cancel();
      }
   }

   @Inject(
      method = {"onWorldEvent"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bot$world(CallbackInfo callback) {
      if (BotBaritone.shouldSkipPlayerUpdate(this)) {
         callback.cancel();
      }
   }

   @Inject(
      method = {"onSendChatMessage"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void unhook$suppressChatCommand(@Coerce Object event, CallbackInfo callback) {
      BaritoneClientControls.applySettings();
      String message = readString(event, GET_MESSAGE_METHOD);
      if (BaritoneChatFilter.shouldCancelChat(UnhookState.诶Б(), message)) {
         callback.cancel();
         if (!message.stripLeading().startsWith(BARITONE_PREFIX)) {
            cancelEvent(event);
         }
      }
   }

   @Inject(
      method = {"onPreTabComplete"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void unhook$suppressBaritoneCompletions(@Coerce Object event, CallbackInfo callback) {
      BaritoneClientControls.applySettings();
      if (BaritoneChatFilter.shouldCancelCommand(UnhookState.诶Б(), readString(event, PREFIX_MEMBER))) {
         callback.cancel();
         cancelEvent(event);
      }
   }

   private static String readString(Object event, String member) {
      if (event == null) {
         return null;
      } else {
         try {
            return member.equals(PREFIX_FIELD)
               ? (String)event.getClass().getField(member).get(event)
               : (String)event.getClass().getMethod(member).invoke(event);
         } catch (ClassCastException | ReflectiveOperationException var3) {
            return null;
         }
      }
   }

   private static void cancelEvent(Object event) {
      if (event != null) {
         try {
            event.getClass().getMethod(CANCEL_METHOD).invoke(event);
         } catch (ReflectiveOperationException var2) {
         }
      }
   }
}

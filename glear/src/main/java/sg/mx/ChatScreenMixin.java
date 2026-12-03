package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.input.InputQuirks;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import org.joml.Vector2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.BotWorldContexts;
import sg.ec.ChatMessageCopier;
import sg.ec.ChatMouseClickEvent;
import sg.ec.ChatScreenInitEvent;
import sg.ec.ChatScreenRemovedEvent;
import sg.ec.misc.CommandFixerModule;
import sg.ec.DimasikClient;
import sg.ec.FriendTeleportAliasRewriter;
import sg.ec.HudMouseScrollEvent;
import sg.ec.ScoreboardValueEditor;
import sg.ec.ScreenProjection;
import sg.ec.UnhookState;

@Mixin({ChatScreen.class})
public class ChatScreenMixin {
   @Shadow
   protected EditBox input;

   @ModifyVariable(
      method = {"handleChatInput"},
      at = {@At("HEAD")},
      argsOnly = true,
      ordinal = 0
   )
   private String replaceFriendAliasInServerTeleport(String var1) {
      if (UnhookState.诶Б()) {
         return var1;
      } else {
         if (DimasikClient.getInstance().getManagers().getModules().getCommandFixer().isEnabled()) {
            var1 = CommandFixerModule.normalizeCommand(var1);
         }

         return FriendTeleportAliasRewriter.rewrite(var1);
      }
   }

   @Inject(
      method = {"init"},
      at = {@At("TAIL")}
   )
   private void onInit(CallbackInfo var1) {
      if (!UnhookState.诶Б()) {
         ChatScreenInitEvent var2 = new ChatScreenInitEvent();
         DimasikClient.getInstance().getEventBus().post(var2);
      }
   }

   @Inject(
      method = {"handleChatInput"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/ChatScreen;normalizeChatMessage(Ljava/lang/String;)Ljava/lang/String;",
         shift = Shift.AFTER
      )},
      cancellable = true
   )
   private void sendMessage(String var1, boolean var2, CallbackInfo var3) {
      var1 = ((ChatScreen)(Object)this).normalizeChatMessage(var1);
      if (!var1.isEmpty()) {
         if (DimasikClient.getInstance().getManagers().method_445__L5T1QCCjVKEnCU1H_1uf0v18().Е(var1)) {
            var3.cancel();
         } else if (!DimasikClient.getInstance().getManagers().method_445__L5T1QCCjVKEnCU1H_1uf0v18().нл()) {
            if (var1.startsWith(DimasikClient.getInstance().getManagers().getCommands().getPrefix().toString())) {
               if (var2) {
                  Minecraft.getInstance().gui.hud.getChat().addRecentChat(var1);
               }

               DimasikClient.getInstance().getManagers().getCommands().execute(var1);
               var3.cancel();
            } else if (BotWorldContexts.sendVisibleText(var1)) {
               if (var2) {
                  Minecraft.getInstance().gui.hud.getChat().addRecentChat(var1);
               }

               var3.cancel();
            }
         }
      }
   }

   @Inject(
      method = {"mouseClicked"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mouseClicked(MouseButtonEvent var1, boolean var2, CallbackInfoReturnable<Boolean> var3) {
      if (!UnhookState.诶Б()) {
         Vector2f var4 = ScreenProjection.guiToPixels(var1.x(), var1.y());
         ChatMouseClickEvent var5 = new ChatMouseClickEvent(var4.x, var4.y, var1.button(), var2);
         DimasikClient.getInstance().getEventBus().post(var5);
         if (var5.isCancelled()) {
            var3.setReturnValue(true);
         } else {
            boolean var6 = var1.button() == 2;
            boolean var7 = var1.button() == 0 && (var1.buttonInfo().modifiers() & InputQuirks.EDIT_SHORTCUT_KEY_MODIFIER) != 0;
            if ((var6 || var7) && ChatMessageCopier.copyHoveredMessage()) {
               var3.setReturnValue(true);
            }
         }
      }
   }

   @Inject(
      method = {"mouseScrolled"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void scrollHud(double var1, double var3, double var5, double var7, CallbackInfoReturnable<Boolean> var9) {
      if (!UnhookState.诶Б()) {
         Vector2f var10 = ScreenProjection.guiToPixels(var1, var3);
         HudMouseScrollEvent var11 = new HudMouseScrollEvent(var10.x, var10.y, var7);
         DimasikClient.getInstance().getEventBus().post(var11);
         if (var11.isCancelled()) {
            var9.setReturnValue(true);
         }
      }
   }

   @Inject(
      method = {"keyPressed"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void keyPressed(KeyEvent var1, CallbackInfoReturnable<Boolean> var2) {
      if (!UnhookState.诶Б()) {
         if (ScoreboardValueEditor.keyPressed(var1.key())) {
            var2.setReturnValue(true);
         } else if (var1.isCopy() && !this.hasChatFieldSelection() && ChatMessageCopier.copyHoveredMessage()) {
            var2.setReturnValue(true);
         }
      }
   }

   private boolean hasChatFieldSelection() {
      EditBox var1 = this.input;
      if (var1 == null) {
         return false;
      } else {
         String var2 = var1.getHighlighted();
         return var2 != null && !var2.isEmpty();
      }
   }

   @Inject(
      method = {"removed"},
      at = {@At("HEAD")}
   )
   private void removed(CallbackInfo var1) {
      if (!UnhookState.诶Б()) {
         ChatScreenRemovedEvent var2 = new ChatScreenRemovedEvent();
         DimasikClient.getInstance().getEventBus().post(var2);
      }
   }
}

package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.suggestion.Suggestions;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.CommandSuggestions;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.CommandSuggestions.SuggestionsList;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.DimasikClient;
import sg.ec.UnhookState;

@Mixin({CommandSuggestions.class})
public class ClientCommandSuggestionsMixin {
   @Final
   @Shadow
   EditBox input;
   @Final
   @Shadow
   Minecraft minecraft;
   @Final
   @Shadow
   private boolean onlyShowIfCursorPastError;
   @Shadow
   boolean keepSuggestions;
   @Shadow
   @Nullable
   private ParseResults<ClientSuggestionProvider> currentParse;
   @Shadow
   @Nullable
   private CompletableFuture<Suggestions> pendingSuggestions;
   @Shadow
   private SuggestionsList suggestions;

   @Inject(
      method = {"updateCommandInfo"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/brigadier/StringReader;canRead()Z",
         shift = Shift.AFTER
      )}
   )
   private void refresh(CallbackInfo callback) {
      String text = this.input.getValue();
      StringReader reader = new StringReader(text);
      boolean clientCommand = reader.canRead() && reader.peek() == DimasikClient.getInstance().getManagers().getCommands().getPrefix() && !UnhookState.诶Б();
      int cursor = this.input.getCursorPosition();
      if (clientCommand) {
         reader.skip();
         CommandDispatcher dispatcher = DimasikClient.getInstance().getManagers().getCommands().getDispatcher();
         this.currentParse = dispatcher.parse(reader, this.minecraft.player.connection.getSuggestionsProvider());
         int minimumCursor = this.onlyShowIfCursorPastError ? reader.getCursor() : 1;
         if (cursor >= minimumCursor && (this.suggestions == null || !this.keepSuggestions)) {
            this.pendingSuggestions = dispatcher.getCompletionSuggestions(this.currentParse, cursor);
            CompletableFuture<Suggestions> pending = this.pendingSuggestions;
            pending.thenRun(() -> this.minecraft.execute(() -> {
                  if (this.input.getValue().equals(text) && this.input.getCursorPosition() == cursor) {
                     this.pendingSuggestions = pending;
                     ((CommandSuggestions)(Object)this).updateUsageInfo(this.currentParse, pending.join());
                  }
               }));
         }
      }
   }
}

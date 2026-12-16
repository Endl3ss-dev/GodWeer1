package sg.mx;

import net.minecraft.client.gui.screens.ChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import sg.ec.DimasikClient;

@Mixin(ChatScreen.class)
public abstract class ChatMessageDecorationMixin {
   // Decorate only manual chat, leaving history, commands and automated messages intact.
   @ModifyArg(method = "*", at = @At(value = "INVOKE",
      target = "Lnet/minecraft/client/multiplayer/ClientPacketListener;sendChat(Ljava/lang/String;)V"), index = 0)
   private String dimasik$decorateMessage(String message) {
      DimasikClient client = DimasikClient.getInstance();
      if (client == null || client.getManagers() == null || client.getManagers().getModules() == null
         || client.getManagers().getCommands() == null) {
         return message;
      }
      return client.getManagers().getModules().getCustomChat().decorate(
         message, client.getManagers().getCommands().getPrefix());
   }
}

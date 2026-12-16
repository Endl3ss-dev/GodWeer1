package sg.mx;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import sg.ec.DimasikClient;

@Mixin(EditBox.class)
public abstract class ChatInputSmallCapsMixin {
   @ModifyVariable(method = "insertText(Ljava/lang/String;)V", at = @At("HEAD"), argsOnly = true)
   private String dimasik$styleChatInput(String text) {
      EditBox box = (EditBox)(Object)this;
      if (!(Minecraft.getInstance().gui.screen() instanceof ChatScreen chat) || chat.getFocused() != box) {
         return text;
      }
      DimasikClient client = DimasikClient.getInstance();
      if (client == null || client.getManagers() == null || client.getManagers().getModules() == null
         || client.getManagers().getCommands() == null) {
         return text;
      }
      String current = box.getValue();
      boolean replacingAll = current.isEmpty() || box.getHighlighted().length() == current.length();
      return client.getManagers().getModules().getCustomChat().formatInput(
         text, current, replacingAll, client.getManagers().getCommands().getPrefix());
   }
}

package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.nio.file.Path;
import net.minecraft.client.gui.screens.packs.PackSelectionScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import sg.ec.UnhookFileManager;
import sg.ec.UnhookState;

@Mixin({PackSelectionScreen.class})
public abstract class PackSelectionScreenMixin {
   private static final String З6Б = new String("resourcepacks");

   @ModifyVariable(
      method = {"<init>"},
      at = {@At("HEAD")},
      argsOnly = true,
      ordinal = 0
   )
   private static Path dimasik$redirectResourcePackFolder(Path var0) {
      if (UnhookState.诶Б() && var0 != null) {
         Path var1 = var0.getFileName();
         if (var1 != null && З6Б.equalsIgnoreCase(var1.toString())) {
            Path var2 = UnhookFileManager.method_37__Path_cmjjww();
            return var2 == null ? var0 : var2;
         } else {
            return var0;
         }
      } else {
         return var0;
      }
   }
}

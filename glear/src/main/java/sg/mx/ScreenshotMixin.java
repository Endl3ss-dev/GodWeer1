package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.File;
import java.nio.file.Path;
import net.minecraft.client.Screenshot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import sg.ec.UnhookFileManager;
import sg.ec.UnhookState;

@Mixin({Screenshot.class})
public class ScreenshotMixin {
   @ModifyVariable(
      method = {"grab(Ljava/io/File;Ljava/lang/String;Lcom/mojang/blaze3d/pipeline/RenderTarget;ILjava/util/function/Consumer;)V"},
      at = {@At("HEAD")},
      argsOnly = true,
      ordinal = 0
   )
   private static File dimasik$redirectUnhookScreenshots(File var0) {
      if (!UnhookState.诶Б()) {
         return var0;
      } else {
         Path var1 = UnhookFileManager.method_432__Path_cmjjww();
         return var1 == null ? var0 : var1.toFile();
      }
   }
}

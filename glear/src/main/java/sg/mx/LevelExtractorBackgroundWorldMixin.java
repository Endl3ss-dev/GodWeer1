package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.extract.LevelExtractor;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.BotWorldContexts;

@Mixin({LevelExtractor.class})
public abstract class LevelExtractorBackgroundWorldMixin {
   @Shadow
   @Final
   private Minecraft minecraft;
   @Shadow
   private ClientLevel level;

   @Shadow
   public abstract void setLevel(ClientLevel var1);

   @Inject(
      method = {"setLevel"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void keepBackgroundLevelOutOfRenderer(CallbackInfo callback) {
      if (BotWorldContexts.isBackgroundContext()) {
         callback.cancel();
      }
   }

   @Inject(
      method = {"extract"},
      at = {@At("HEAD")}
   )
   private void repairVisibleWorldBinding(CallbackInfo callback) {
      if (!BotWorldContexts.isBackgroundContext() && this.level != this.minecraft.level) {
         this.setLevel(this.minecraft.level);
      }
   }

   @Inject(
      method = {"blockChanged", "setBlocksDirty", "setBlockDirty", "setSectionDirtyWithNeighbors", "setSectionRangeDirty", "setSectionDirty", "allChanged", "resetSampler"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void keepBackgroundWorldOutOfRenderer(CallbackInfo callback) {
      if (BotWorldContexts.isBackgroundContext()) {
         callback.cancel();
      }
   }
}

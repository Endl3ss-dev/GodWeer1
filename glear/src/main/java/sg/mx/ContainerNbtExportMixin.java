package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.ChestMenu;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.DimasikClient;
import sg.ec.UnhookState;

@Mixin({AbstractContainerScreen.class})
public abstract class ContainerNbtExportMixin extends Screen {
   @Shadow
   protected int leftPos;
   @Shadow
   protected int topPos;
   @Shadow
   @Final
   protected int imageWidth;
   @Unique
   private Button dimasik$saveNbtButton;
   private static final String ЩЭ_ = new String("Сохранить в файл");

   protected ContainerNbtExportMixin(Component title) {
      super(title);
   }

   @Inject(
      method = {"init"},
      at = {@At("TAIL")}
   )
   private void dimasik$initNbtExport(CallbackInfo callback) {
      this.dimasik$saveNbtButton = null;
      if (FabricLoader.getInstance().isDevelopmentEnvironment() && ((AbstractContainerScreen)(Object)this).getMenu() instanceof ChestMenu) {
         int buttonX = Math.max(4, Math.min(this.width - 104, this.leftPos + this.imageWidth + 4));
         int buttonY = Math.max(4, Math.min(this.height - 24, this.topPos + 88));
         this.dimasik$saveNbtButton = Button.builder(Component.literal(ЩЭ_), var1x -> {
            if (this.dimasik$nbtExportEnabled() && ((AbstractContainerScreen)(Object)this).getMenu() instanceof ChestMenu chestMenu) {
               DimasikClient.getInstance().getManagers().getModules().getNBTTooltips().exportChest(this.minecraft, chestMenu, this.title);
            }
         }).bounds(buttonX, buttonY, 100, 20).build();
         this.dimasik$saveNbtButton.visible = this.dimasik$saveNbtButton.active = this.dimasik$nbtExportEnabled();
         this.addRenderableWidget(this.dimasik$saveNbtButton);
      }
   }

   @Inject(
      method = {"containerTick"},
      at = {@At("TAIL")}
   )
   private void dimasik$updateNbtExport(CallbackInfo callback) {
      if (this.dimasik$saveNbtButton != null) {
         this.dimasik$saveNbtButton.visible = this.dimasik$saveNbtButton.active = this.dimasik$nbtExportEnabled();
      }
   }

   @Unique
   private boolean dimasik$nbtExportEnabled() {
      return FabricLoader.getInstance().isDevelopmentEnvironment()
         && !UnhookState.诶Б()
         && DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null
         && DimasikClient.getInstance().getManagers().getModules().getNBTTooltips().isEnabled();
   }
}

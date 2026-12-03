package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.ArrowItemPickerScreen;
import sg.ec.AutoSwapItemPickerScreen;
import sg.ec.DimasikClient;
import sg.ec.ElapsedTimer;
import sg.ec.render.ShulkerViewModule;
import sg.ec.UnhookState;
import sg.ec.VisualAnimationEvents;
import sg.ec.VisualAnimationEvents$InventoryPhase;

@Mixin({InventoryScreen.class})
public abstract class InventoryScreenMixin extends AbstractContainerScreen<InventoryMenu> {
   @Unique
   private Button dropAllButton;
   @Unique
   private boolean shouldDropItems;
   @Unique
   private final ElapsedTimer dropTimer = new ElapsedTimer();
   @Unique
   private boolean animationMatrixPushed;
   @Unique
   private boolean backgroundAnimationMatrixPushed;
   @Unique
   private float inventoryAnimationScale = 1.0F;
   private static final String Щшя = new String("Drop All");
   private static final long Щш5 = 50L;
   private static final float Щшэ = 0.5F;
   private static final float Щш2 = 0.5F;
   private static final float Щш6 = 0.5F;
   private static final float Щш8 = 0.5F;
   private static final float Щшю = 0.5F;
   private static final float Щшм = 0.5F;

   protected InventoryScreenMixin(InventoryMenu var1, Inventory var2, Component var3) {
      super(var1, var2, var3);
   }

   @Inject(
      method = {"init"},
      at = {@At("TAIL")}
   )
   private void addDropAllButton(CallbackInfo var1) {
      if (!UnhookState.诶Б() && !((Object)this instanceof AutoSwapItemPickerScreen) && !((Object)this instanceof ArrowItemPickerScreen)) {
         this.dropAllButton = Button.builder(Component.literal(Щшя), var1x -> {
            this.shouldDropItems = true;
            this.dropTimer.reset();
         }).bounds(this.width / 2 - 35, this.height / 2 - 105, 70, 20).build();
         this.addRenderableWidget(this.dropAllButton);
         this.updateButtonState();
         dispatchInventoryAnimation(VisualAnimationEvents$InventoryPhase.START);
      }
   }

   @Inject(
      method = {"containerTick"},
      at = {@At("TAIL")}
   )
   private void tickDrop(CallbackInfo var1) {
      this.updateButtonState();
      if (this.shouldDropItems && this.menu != null && this.dropTimer.hasElapsed(50L)) {
         boolean var2 = false;

         for (int var3 = 0; var3 < 5; var3++) {
            Slot var4 = null;

            for (Slot var6 : ((InventoryMenu)(Object)this.menu).slots) {
               if (var6.hasItem()) {
                  var4 = var6;
                  break;
               }
            }

            if (var4 == null) {
               break;
            }

            this.minecraft
               .gameMode
               .handleContainerInput(
                  ((InventoryMenu)(Object)this.menu).containerId, var4.index, var4.getItem().getCount() > 1 ? 1 : 0, ContainerInput.THROW, this.minecraft.player
               );
            var2 = true;
         }

         if (!var2) {
            this.shouldDropItems = false;
            this.onClose();
         }

         this.dropTimer.reset();
      }
   }

   @Unique
   private void updateButtonState() {
      if (this.dropAllButton != null) {
         boolean var1 = UnhookState.诶Б();
         this.dropAllButton.visible = !var1;
         this.dropAllButton.active = !var1 && this.minecraft != null && this.minecraft.player != null && !this.minecraft.player.getInventory().isEmpty();
         if (var1) {
            this.shouldDropItems = false;
         }
      }
   }

   @Inject(
      method = {"extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V"},
      at = {@At("HEAD")}
   )
   public void render(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      VisualAnimationEvents.Inventory var6 = dispatchInventoryAnimation(VisualAnimationEvents$InventoryPhase.UPDATE);
      this.animationMatrixPushed = var6.isEnabled();
      if (this.animationMatrixPushed) {
         this.pushInventoryScale(var1, var6.getScale());
      }
   }

   @Inject(
      method = {"extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V"},
      at = {@At("RETURN")}
   )
   private void finishInventoryAnimation(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (this.animationMatrixPushed) {
         var1.pose().popMatrix();
         this.animationMatrixPushed = false;
      }

      ShulkerViewModule.O(var1, this.getHoveredSlot((double)var2, (double)var3), var2, var3);
   }

   @Inject(
      method = {"extractBackground"},
      at = {@At("HEAD")}
   )
   private void animateInventoryBackground(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      VisualAnimationEvents.Inventory var6 = dispatchInventoryAnimation(VisualAnimationEvents$InventoryPhase.UPDATE);
      this.backgroundAnimationMatrixPushed = var6.isEnabled();
      if (this.backgroundAnimationMatrixPushed) {
         this.inventoryAnimationScale = var6.getScale();
         this.pushInventoryScale(var1, this.inventoryAnimationScale);
      } else {
         this.inventoryAnimationScale = 1.0F;
      }
   }

   @Inject(
      method = {"extractBackground"},
      at = {@At("RETURN")}
   )
   private void finishInventoryBackgroundAnimation(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (this.backgroundAnimationMatrixPushed) {
         var1.pose().popMatrix();
         this.backgroundAnimationMatrixPushed = false;
      }
   }

   public void extractTransparentBackground(GuiGraphicsExtractor var1) {
      if (!this.animationMatrixPushed && !this.backgroundAnimationMatrixPushed) {
         super.extractTransparentBackground(var1);
      } else {
         var1.pose().pushMatrix();

         try {
            var1.pose().identity();
            super.extractTransparentBackground(var1);
         } finally {
            var1.pose().popMatrix();
         }
      }
   }

   @Redirect(
      method = {"extractBackground"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/inventory/InventoryScreen;extractEntityInInventoryFollowsMouse(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIIFFFLnet/minecraft/world/entity/LivingEntity;)V"
      )}
   )
   private void animateInventoryPlayer(
      GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6, float var7, float var8, float var9, LivingEntity var10
   ) {
      float var11 = this.inventoryAnimationScale;
      float var12 = (float)this.width * 0.5F;
      float var13 = (float)this.height * 0.5F;
      int var14 = Math.round(var12 + ((float)var2 - var12) * var11);
      int var15 = Math.round(var13 + ((float)var3 - var13) * var11);
      int var16 = Math.round(var12 + ((float)var4 - var12) * var11);
      int var17 = Math.round(var13 + ((float)var5 - var13) * var11);
      int var18 = Math.max(1, Math.round((float)var6 * var11));
      InventoryScreen.extractEntityInInventoryFollowsMouse(var1, var14, var15, var16, var17, var18, var7, var8, var9, var10);
   }

   @Unique
   private void pushInventoryScale(GuiGraphicsExtractor var1, float var2) {
      var1.pose().pushMatrix();
      var1.pose().translate((float)this.width * 0.5F, (float)this.height * 0.5F);
      var1.pose().scale(var2, var2);
      var1.pose().translate((float)(-this.width) * 0.5F, (float)(-this.height) * 0.5F);
   }

   @Unique
   private static VisualAnimationEvents.Inventory dispatchInventoryAnimation(VisualAnimationEvents$InventoryPhase var0) {
      VisualAnimationEvents.Inventory var1 = new VisualAnimationEvents.Inventory(var0);
      if (DimasikClient.getInstance() != null && DimasikClient.getInstance().getEventBus() != null) {
         DimasikClient.getInstance().getEventBus().post(var1);
      }

      return var1;
   }
}

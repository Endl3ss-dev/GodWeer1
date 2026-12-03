package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public class SpiderModule extends Module {
   private final ModeSetting modeSetting;
   private final BooleanSetting preventSwapSetting;
   private final BooleanSetting field_32;
   private final ElapsedTimer х;
   private final EventListener<PlayerSyncEvent> н;
   private final EventListener<PlayerTickEvent> field_5f;
   private int З_;
   private int З0;
   private int Зу;
   private boolean Ее;
   private boolean ЕМ;
   private int ЗI;
   private static final String MODULE_NAME = new String("Spider");
   private static final String MODULE_DESCRIPTION = new String("Лазит по стенам");
   private static final String ЪЧ = new String("Mode");
   private static final String Ъв = new String("FunTimeV4");
   private static final String Ъж = new String("WhiteFlags");
   private static final String Ъщ = new String("FunTime Прыжки");
   private static final String Ъ7 = new String("Water");
   private static final String Ъl = new String("No Swap");
   private static final String Ъо = new String("Matrix Bypass");
   private static final String ЪЪ = new String("FunTimeV4");
   private static final String Ъй = new String("Нужен сахарный тростник!");
   private static final String ЪЯ = new String("WhiteFlags");
   private static final String ЪЦ = new String("Нужен белый флаг!");
   private static final String Ъ4 = new String("Water");
   private static final String Ъя = new String("FunTime Прыжки");
   private static final String Ъ5 = new String("FunTimeV4");
   private static final String Ъэ = new String("WhiteFlags");
   private static final String Ъ2 = new String("Water");
   private static final double Ъ6 = 0.3;
   private static final double Ъ8 = 0.4;
   private static final float Ъю = 130.0F;
   private static final String Ъм = new String("Нужен сахарный тростник!");
   private static final float Ъь = 50.0F;
   private static final String Ъи = new String("Нужен белый флаг!");
   private static final float Ъе = 50.0F;
   private static final float ЪМ = 90.0F;
   private static final float Ъч = 90.0F;
   private static final double Ъп = 0.03;
   private static final double ЪЫ = 0.01;
   private static final double Ъ诶 = 0.01;
   private static final double ЪБ = 0.01;
   private static final double Ъ西 = 0.01;
   private static final double ЪК = 0.9;
   private static final double Ъ弟 = 0.01;
   private static final double ЪО = 0.5;
   private static final double ЪВ = 0.5;
   private static final float ЪЬ = 90.0F;
   private static final String ЪУ = new String("Water");
   private static final String Ъб = new String("Water");
   private static final String ЪС = new String("Water");

   private void рц() {
      this.Ее = false;
      this.З0 = -1;
      this.Зу = -1;
   }

   private void д(PlayerSyncEvent var1) {
      if (this.ЕМ) {
         this.ы(var1);
      } else {
         int var2 = this.Д();
         if (var2 == -1) {
            ChatMessages.show(Ъи);
            this.disable();
         } else {
            boolean var3 = MC.player.horizontalCollision || this.о_();
            if (this.х.isFloatClockOffsetReached(50.0F) && var3) {
               if (var2 >= 9) {
                  var1.setPitch(90.0F);
                  this.衣(var2);
               } else {
                  this.у(var1, var2, SpiderModule.PlacementMode.WHITE_FLAG);
               }

               this.х.reset();
            }
         }
      }
   }

   @Override
   public void onDisable() {
      this.рф();
      this.рж();
      if (MC.options != null) {
         MC.options.keyUse.setDown(false);
      }

      super.onDisable();
   }

   private void рф() {
      if (MC.player != null && MC.gameMode != null) {
         Inventory var1 = MC.player.getInventory();
         if (this.Ее && this.З0 != -1 && this.Зу != -1) {
            MC.gameMode.handleContainerInput(MC.player.inventoryMenu.containerId, this.З0, this.Зу, ContainerInput.SWAP, MC.player);
         }

         if (this.З_ >= 0 && this.З_ < 9 && (!this.modeSetting.is(ЪУ) || !this.preventSwapSetting.getValue())) {
            var1.setSelectedSlot(this.З_);
         }

         this.рц();
      } else {
         this.рц();
      }
   }

   private void method_33(PlayerTickEvent var1) {
      if (this.modeSetting.is(Ъ2) && MC.player != null && MC.level != null && MC.gameMode != null) {
         int var2 = InventoryActions.findLastItemSlot(Items.WATER_BUCKET, 0, 8);
         if (var2 != -1) {
            Inventory var3 = MC.player.getInventory();
            if (this.З_ == -1) {
               this.З_ = var3.getSelectedSlot();
            }

            var3.setSelectedSlot(var2);

            try {
               if (MC.player.getMainHandItem().is(Items.WATER_BUCKET)) {
                  MC.player.connection.send(new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
                  MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
                  if (MC.player.isInWater()) {
                     if (MC.options.keyJump.isDown()) {
                        MC.player.setDeltaMovement(0.0, 0.3, 0.0);
                     } else if (!this.field_32.getValue()) {
                        MC.player.setDeltaMovement(0.0, 0.4, 0.0);
                     }
                  }
               }
            } finally {
               if (this.preventSwapSetting.getValue()) {
                  var3.setSelectedSlot(this.З_);
               }
            }
         }
      }
   }

   private int method_422__int() {
      if (MC.player == null) {
         return -1;
      } else {
         Inventory var1 = MC.player.getInventory();

         for (int var2 = 0; var2 < 36; var2++) {
            ItemStack var3 = var1.getItem(var2);
            if (!var3.isEmpty() && var3.is(Items.SUGAR_CANE)) {
               return var2;
            }
         }

         return -1;
      }
   }

   public void Ц(PlayerSyncEvent var1) {
      if (MC.player != null && MC.level != null && MC.gameMode != null && !this.modeSetting.is(Ъ4)) {
         MC.options.keyUse.setDown(false);
         if (this.modeSetting.is(Ъя)) {
            this.п(var1);
         } else if (this.modeSetting.is(Ъ5)) {
            this.Ю(var1);
         } else if (this.modeSetting.is(Ъэ)) {
            this.д(var1);
         }
      }
   }

   private boolean ы(BlockPos var1) {
      Block var2 = MC.level.getBlockState(var1).getBlock();
      return var2 == Blocks.BANNER.white() || var2 == Blocks.WALL_BANNER.white();
   }

   private void у(PlayerSyncEvent var1, int var2, SpiderModule.PlacementMode var3) {
      var1.setPitch(90.0F);
      var1.setOnGround(true);
      MC.player.setOnGround(true);
      MC.player.verticalCollision = true;
      MC.player.needsSync = true;
      MC.player.jumpFromGround();
      this.А(var2);
      switch (var3) {
         case REED:
            this.рЭ();
            break;
         case WHITE_FLAG:
            this.рш();
      }
   }

   private int Д() {
      if (MC.player == null) {
         return -1;
      } else {
         Inventory var1 = MC.player.getInventory();

         for (int var2 = 0; var2 < 36; var2++) {
            ItemStack var3 = var1.getItem(var2);
            if (!var3.isEmpty() && var3.is((Item)Items.BANNER.white())) {
               return var2;
            }
         }

         return -1;
      }
   }

   private void п(PlayerSyncEvent var1) {
      if (this.х.isFloatClockOffsetReached(130.0F) && this.оа() && MC.options.keyJump.isDown()) {
         var1.setOnGround(true);
         MC.player.setOnGround(true);
         MC.player.jumpFromGround();
      }
   }

   private void рO() {
      for (KeyMapping var4 : this.у()) {
         var4.setDown(false);
      }

      DimasikClient.getInstance().getManagers().getModules().getGuiMove().з(true);
   }

   private void д(BlockPos var1) {
      if (MC.player != null && MC.gameMode != null) {
         Vec3 var2 = new Vec3((double)var1.getX() + 0.5, (double)var1.getY() + 1.0, (double)var1.getZ() + 0.5);
         BlockHitResult var3 = new BlockHitResult(var2, Direction.UP, var1, false);
         InteractionResult var4 = MC.gameMode.useItemOn(MC.player, InteractionHand.MAIN_HAND, var3);
         if (var4.consumesAction()) {
            MC.player.swing(InteractionHand.MAIN_HAND);
         }
      }
   }

   private void рш() {
      BlockPos var1 = BlockPos.containing(MC.player.getX(), MC.player.getY() - 0.01, MC.player.getZ());
      this.д(var1);
   }

   private void рЭ() {
      BlockPos var1 = MC.player.blockPosition().below();

      for (int var2 = 0; var2 < 10; var2++) {
         BlockPos var3 = var1.above(var2);
         Block var4 = MC.level.getBlockState(var3).getBlock();
         if (var4 != Blocks.SUGAR_CANE) {
            break;
         }

         var1 = var3;
      }

      BlockPos var5 = var1.above();
      if (MC.level.getBlockState(var5).isAir()) {
         this.д(var1);
      }
   }

   private void Ю(PlayerSyncEvent var1) {
      int var2 = this.method_422__int();
      if (var2 == -1) {
         ChatMessages.show(Ъм);
         this.disable();
      } else if (this.х.isFloatClockOffsetReached(50.0F) && MC.player.horizontalCollision) {
         this.у(var1, var2, SpiderModule.PlacementMode.REED);
         this.х.reset();
      }
   }

   private boolean о_() {
      BlockPos var1 = MC.player.blockPosition();
      BlockPos var2 = var1.above();
      return this.ы(var1) || this.ы(var2);
   }

   private void рж() {
      this.ЕМ = false;
      DimasikClient.getInstance().getManagers().getModules().getGuiMove().з(false);
      if (MC.gui.screen() == null && MC.options != null) {
         for (KeyMapping var4 : this.у()) {
            var4.setDown(InputConstants.isKeyDown(MC.getWindow(), var4.key.getValue()));
         }
      }
   }

   @Override
   public void onEnable() {
      this.рц();
      this.З_ = -1;
      this.ЕМ = false;
      if (MC.player != null) {
         this.З_ = MC.player.getInventory().getSelectedSlot();
         if (this.modeSetting.is(ЪЪ) && this.method_422__int() == -1) {
            ChatMessages.show(Ъй);
            this.toggle();
            return;
         }

         if (this.modeSetting.is(ЪЯ) && this.Д() == -1) {
            ChatMessages.show(ЪЦ);
            this.toggle();
            return;
         }
      }

      super.onEnable();
   }

   private boolean оа() {
      AABB var1 = MC.player.getBoundingBox().inflate(0.03);
      int var2 = Mth.floor(var1.minX - 0.01);
      int var3 = Mth.floor(var1.maxX + 0.01);
      int var4 = Mth.floor(var1.minY);
      int var5 = Mth.floor(var1.maxY);
      int var6 = Mth.floor(var1.minZ - 0.01);
      int var7 = Mth.floor(var1.maxZ + 0.01);

      for (int var8 = var2; var8 <= var3; var8++) {
         for (int var9 = var4; var9 <= var5; var9++) {
            for (int var10 = var6; var10 <= var7; var10++) {
               BlockPos var11 = new BlockPos(var8, var9, var10);
               BlockState var12 = MC.level.getBlockState(var11);
               if (!var12.isAir()) {
                  VoxelShape var13 = var12.getCollisionShape(MC.level, var11);
                  if (!var13.isEmpty()) {
                     AABB var14 = var13.bounds().move(var11);
                     double var15 = var14.getXsize();
                     double var17 = var14.getYsize();
                     double var19 = var14.getZsize();
                     boolean var21 = (var15 < 1.0 || var19 < 1.0) && var17 >= 0.9;
                     if (var21) {
                        AABB var22 = new AABB(
                           (double)var11.getX(),
                           (double)var11.getY(),
                           (double)var11.getZ(),
                           (double)var11.getX() + 1.0,
                           (double)var11.getY() + 1.0,
                           (double)var11.getZ() + 1.0
                        );
                        if (var1.intersects(var14) || var1.intersects(var22)) {
                           return true;
                        }
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   private void ы(PlayerSyncEvent var1) {
      this.рO();
      var1.setPitch(90.0F);
      int var2 = DimasikClient.getInstance().getManagers().getModules().getGuiMove().getStopTicksSetting().getValue().intValue();
      if (MC.player.tickCount - this.ЗI > var2) {
         int var3 = MC.player.getInventory().getSelectedSlot();
         this.у(var1, var3, SpiderModule.PlacementMode.WHITE_FLAG);
         this.рж();
         this.х.reset();
      }
   }

   private void 衣(int var1) {
      this.рO();
      this.А(var1);
      this.ЗI = MC.player.tickCount;
      this.ЕМ = true;
   }

   public SpiderModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.modeSetting = new ModeSetting(ЪЧ, new SettingOption(Ъв), new SettingOption(Ъж), new SettingOption(Ъщ), new SettingOption(Ъ7));
      this.preventSwapSetting = new BooleanSetting(Ъl, false).visibleWhen(() -> this.modeSetting.is(ЪС));
      this.field_32 = new BooleanSetting(Ъо, false).visibleWhen(() -> this.modeSetting.is(Ъб));
      this.х = new ElapsedTimer();
      this.н = this::Ц;
      this.field_5f = this::method_33;
      this.З_ = -1;
      this.З0 = -1;
      this.Зу = -1;
      this.Ее = false;
      this.addSettings(new Setting[]{this.modeSetting, this.preventSwapSetting, this.field_32});
   }

   private KeyMapping[] у() {
      return new KeyMapping[]{MC.options.keyUp, MC.options.keyDown, MC.options.keyLeft, MC.options.keyRight, MC.options.keyJump, MC.options.keySprint};
   }

   private void А(int var1) {
      if (MC.player != null && MC.gameMode != null) {
         Inventory var2 = MC.player.getInventory();
         int var3 = var2.getSelectedSlot();
         if (var1 != var3) {
            if (this.Ее) {
               this.рф();
               var3 = var2.getSelectedSlot();
            }

            this.З_ = var3;
            if (var1 < 9) {
               var2.setSelectedSlot(var1);
            } else {
               MC.gameMode.handleContainerInput(MC.player.inventoryMenu.containerId, var1, var3, ContainerInput.SWAP, MC.player);
               this.З0 = var1;
               this.Зу = var3;
               this.Ее = true;
            }
         }
      }
   }

   private static enum PlacementMode {
      REED,
      WHITE_FLAG;
   }
}

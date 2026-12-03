package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public final class AppleFarmerModule extends Module {
   private final RateLimitedRotationStrategy rateLimitedRotationStrategy = new RateLimitedRotationStrategy();
   private final EventListener<PlayerTickEvent> playerTickEventListener = this::Р;
   private static final String MODULE_NAME = new String("Apple Farmer");
   private static final String MODULE_DESCRIPTION = new String("Автоматически фармит яблоки");
   private static final double Щъц = 5.0;
   private static final double ЩЛЕ = 5.0;
   private static final double ЩЛЗ = 16.0;
   private static final float ЩЛН = 0.15F;
   private static final double ЩЛЩ = 0.5;
   private static final double ЩЛа = 0.5;
   private static final double ЩЛс = 5.0;
   private static final String ЩЛх = new String("chest");
   private static final float ЩЛ必 = 10.0F;
   private static final float ЩЛП = 4.0F;
   private static final float ЩЛф = -30.0F;
   private static final float ЩЛл = 30.0F;
   private static final double ЩЛД = -1.0;
   private static final float ЩЛШ = 4.0F;
   private static final float ЩЛР = -90.0F;
   private static final float ЩЛз = 90.0F;
   private static final double ЩЛр = 20.0;
   private static final float ЩЛГ = 0.31F;
   private static final double ЩЛт = 0.5;
   private static final float ЩЛА = 0.73F;
   private static final float ЩЛг = 1.1F;
   private static final double ЩЛЖ = 0.3;
   private static final float ЩЛЭ = 1.7F;
   private static final float ЩЛЙ = 2.6F;
   private static final double ЩЛФ = 0.2;
   private static final double ЩЛЮ = 8.0;
   private static final double ЩЛъ = Double.MAX_VALUE;
   private static final double ЩЛЛ = Double.MAX_VALUE;

   private BlockPos Ь(double var1, Predicate<BlockState> var3, ToDoubleFunction<BlockPos> var4) {
      BlockPos var5 = MC.player.blockPosition();
      BlockPos sx = null;
      double sxx = Double.MAX_VALUE;
      double sxxx = var1 * var1;
      int sxxxx = (int)Math.ceil(var1);
      MutableBlockPos sxxxxx = new MutableBlockPos();

      for (int sxxxxxx = -sxxxx; sxxxxxx <= sxxxx; sxxxxxx++) {
         for (int sxxxxxxx = -sxxxx; sxxxxxxx <= sxxxx; sxxxxxxx++) {
            for (int sxxxxxxxx = -sxxxx; sxxxxxxxx <= sxxxx; sxxxxxxxx++) {
               sxxxxx.set(var5.getX() + sxxxxxx, var5.getY() + sxxxxxxx, var5.getZ() + sxxxxxxxx);
               if (var3.test(MC.level.getBlockState(sxxxxx)) && !(this.Ь(sxxxxx) > sxxx)) {
                  double sxxxxxxxxx = var4.applyAsDouble(sxxxxx);
                  if (sxxxxxxxxx < sxx) {
                     sxx = sxxxxxxxxx;
                     sx = sxxxxx.immutable();
                  }
               }
            }
         }
      }

      return sx;
   }

   private boolean цА() {
      return InventoryActions.countItems(Items.APPLE) > 128 || InventoryActions.countItems(Items.OAK_LOG) > 192;
   }

   private int Ь(AbstractContainerMenu var1, boolean var2, int var3, Predicate<ItemStack> var4) {
      int var5 = 0;

      for (Slot var7 : var1.slots) {
         if (var5 >= var3) {
            break;
         }

         if (this.Ь(var7) != var2 && var4.test(var7.getItem())) {
            this.ф(var1, var7.index, 0, ContainerInput.QUICK_MOVE);
            var5++;
         }
      }

      return var5;
   }

   private boolean Ь(Predicate<ItemStack> var1) {
      int var2 = -1;

      for (int var3 = 0; var3 < 36; var3++) {
         if (var1.test(MC.player.getInventory().getItem(var3))) {
            var2 = var3;
            break;
         }
      }

      if (var2 < 0) {
         return false;
      } else if (var2 < 9) {
         MC.player.getInventory().selected = var2;
         return true;
      } else if (MC.player.tickCount % 4 != 0) {
         return true;
      } else {
         int var5 = MC.player.getInventory().selected;

         for (int var4 = 0; var4 < 9; var4++) {
            if (MC.player.getInventory().getItem(var4).isEmpty()) {
               var5 = var4;
               break;
            }
         }

         int var6 = var2 < 9 ? var2 + 36 : var2;
         MC.gameMode.handleContainerInput(MC.player.inventoryMenu.containerId, var6, var5, ContainerInput.SWAP, MC.player);
         MC.player.getInventory().selected = var5;
         return true;
      }
   }

   private boolean ф(Vec3 var1) {
      Vec3 var2 = MC.player.getEyePosition();
      Vec3 var3 = var1.subtract(var2).normalize();
      float var4 = (float)Math.toDegrees(Math.atan2(-var3.x, var3.z));
      float var5 = (float)Math.toDegrees(-Math.asin(Mth.clamp(var3.y, -1.0, 1.0)));
      float var6 = this.цц();
      this.ф(var4 + var6 / 2.0F, Mth.clamp(var5 + var6 / 4.0F, -90.0F, 90.0F));
      float var7 = Mth.wrapDegrees(var4 - MC.player.getYRot());
      float var8 = var5 - MC.player.getXRot();
      return Math.hypot((double)var7, (double)var8) < 20.0;
   }

   @Override
   public void onDisable() {
      DimasikClient.getInstance().getManagers().getRotationRequests().cancel(this.rateLimitedRotationStrategy);
      super.onDisable();
   }

   private float цц() {
      float var1 = (float)MC.player.tickCount + MC.getDeltaTracker().getGameTimeDeltaPartialTick(false);
      return (float)(
         (Math.sin((double)(var1 * 0.31F)) * 0.5 + Math.sin((double)(var1 * 0.73F + 1.1F)) * 0.3 + Math.sin((double)(var1 * 1.7F + 2.6F)) * 0.2) * 8.0
      );
   }

   private int method_31(Item var1) {
      for (Slot var3 : MC.player.inventoryMenu.slots) {
         if (this.Ь(var3) && var3.getItem().is(var1)) {
            return var3.index;
         }
      }

      return -1;
   }

   private void Р(PlayerTickEvent var1) {
      if (MC.player != null && MC.level != null && MC.gameMode != null) {
         if (MC.player.tickCount % 600 < 10) {
            if (MC.player.getMainHandItem().getItem() instanceof AxeItem) {
               MC.player.getInventory().selected = ThreadLocalRandom.current().nextInt(9);
            }
         } else {
            BlockPos var2 = this.Ь(5.0, var0 -> var0.is(BlockTags.LEAVES), this::Г);
            if (var2 != null) {
               this.Ь(var2, var0 -> var0.getItem() instanceof ShearsItem);
            } else {
               BlockPos var3 = this.Ь(5.0, var0 -> var0.is(BlockTags.LOGS), var0 -> (double)var0.getY());
               if (var3 != null) {
                  this.Ь(var3, var0 -> var0.getItem() instanceof AxeItem);
               } else if (MC.gui.screen() instanceof ContainerScreen) {
                  this.ГЯ();
               } else if (InventoryActions.countItems(Items.BONE) > 0 && InventoryActions.countItems(Items.BONE_MEAL) == 0) {
                  this.Г4();
               } else if (!this.цА() && !this.цЪ()) {
                  BlockPos var4 = this.Ь(16.0, var0 -> var0.is(BlockTags.DIRT), this::Ь);
                  if (var4 != null) {
                     if (InventoryActions.countItems(Items.STICK) <= 128 && InventoryActions.countItems(Items.OAK_SAPLING) <= 128) {
                        this.method_31(var4);
                     } else {
                        this.Го();
                     }
                  }
               } else {
                  this.ГЯ();
               }
            }
         }
      }
   }

   private boolean цЪ() {
      return InventoryActions.countItems(Items.OAK_SAPLING) == 0 || InventoryActions.countItems(Items.BONE_MEAL) == 0;
   }

   private void ф(AbstractContainerMenu var1, int var2, int var3, ContainerInput var4) {
      MC.gameMode.handleContainerInput(var1.containerId, var2, var3, var4, MC.player);
   }

   private double Г(BlockPos var1) {
      Vec3 var2 = MC.player.getEyePosition();
      Vec3 var3 = MC.player.getViewVector(1.0F);
      Vec3 var4 = Vec3.atCenterOf(var1).subtract(var2);
      double var5 = var4.dot(var3);
      return var5 <= 0.0 ? Double.MAX_VALUE : var4.subtract(var3.scale(var5)).lengthSqr();
   }

   private void ГЯ() {
      if (MC.gui.screen() instanceof ContainerScreen var1) {
         if (MC.player.tickCount % 50 == 0) {
            MC.player.closeContainer();
         } else if (MC.player.tickCount % 2 == 0) {
            AbstractContainerMenu var6;
            boolean var10000;
            label29: {
               var6 = var1.getMenu();
               if (var1.getTitle().getContents() instanceof TranslatableContents var4 && var4.getKey().contains(ЩЛх)) {
                  var10000 = true;
                  break label29;
               }

               var10000 = false;
            }

            boolean var3 = var10000;
            int var7 = var3 ? this.Ь(var6, false, 5, var0 -> var0.is(Items.APPLE) || var0.is(Items.OAK_LOG)) : (this.цЪ() ? this.Ь(var6, true, 3, this::Ь) : 0);
            if (var7 == 0) {
               MC.player.closeContainer();
            }
         }
      } else {
         this.в(this.Ь(5.0, var1x -> var1x.is(this.цА() ? Blocks.CHEST : Blocks.BARREL), this::Ь));
      }
   }

   private boolean Ь(ItemStack var1) {
      if (var1.getItem() instanceof BlockItem var2 && var2.getBlock() instanceof SaplingBlock) {
         return true;
      }

      return var1.is(Items.BONE_MEAL);
   }

   private void method_31(BlockPos var1) {
      boolean var2 = MC.level.getBlockState(var1.above()).getBlock() instanceof SaplingBlock;
      Predicate<ItemStack> var3 = var2
         ? var0 -> var0.is(Items.BONE_MEAL)
         : var0 -> var0.getItem() instanceof BlockItem var1x ? var1x.getBlock() instanceof SaplingBlock : false;
      if (!var3.test(MC.player.getMainHandItem())) {
         this.Ь(var3);
      } else {
         Vec3 var4 = new Vec3((double)var1.getX() + 0.5, (double)(var1.getY() + 1), (double)var1.getZ() + 0.5);
         if (this.ф(var4) && MC.player.tickCount % 4 == 0) {
            BlockPos var5 = var2 ? var1.above() : var1;
            MC.gameMode.useItemOn(MC.player, InteractionHand.MAIN_HAND, new BlockHitResult(var4, Direction.UP, var5, false));
            MC.player.swing(InteractionHand.MAIN_HAND);
         }
      }
   }

   private void в(BlockPos var1) {
      if (var1 != null && this.ф(Vec3.atCenterOf(var1)) && MC.player.tickCount % 4 == 0) {
         Vec3 var2 = Vec3.atCenterOf(var1);
         Vec3 var3 = new AABB(var1).clip(MC.player.getEyePosition(), var2).orElse(var2);
         MC.gameMode
            .useItemOn(MC.player, InteractionHand.MAIN_HAND, new BlockHitResult(var3, Direction.getApproximateNearest(var3.subtract(var2)), var1, false));
      }
   }

   private void ф(float var1, float var2) {
      this.rateLimitedRotationStrategy.setAngles(var1, var2);
      DimasikClient.getInstance().getManagers().getRotationRequests().request(this.rateLimitedRotationStrategy, 3, 1);
   }

   public AppleFarmerModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
   }

   private double Ь(BlockPos var1) {
      return MC.player.getEyePosition().distanceToSqr(Vec3.atCenterOf(var1));
   }

   private void Г4() {
      if (MC.player.tickCount % 2 == 0) {
         InventoryMenu var1 = MC.player.inventoryMenu;
         if (var1.getSlot(0).getItem().is(Items.BONE_MEAL)) {
            this.ф(var1, 0, 0, ContainerInput.QUICK_MOVE);
            MC.player.closeContainer();
         } else {
            int var2 = this.method_31(Items.BONE);
            if (var2 >= 0) {
               this.ф(var1, var2, 0, ContainerInput.PICKUP);
               this.ф(var1, 1, 0, ContainerInput.PICKUP);
            }
         }
      }
   }

   private void Ь(BlockPos var1, Predicate<ItemStack> var2) {
      if (!var2.test(MC.player.getMainHandItem())) {
         this.Ь(var2);
      } else if (!(MC.player.getMainHandItem().getItem() instanceof AxeItem) || !(MC.player.getAttackStrengthScale(0.0F) <= 0.15F)) {
         Vec3 var3 = Vec3.atCenterOf(var1);
         if (this.ф(var3)) {
            Vec3 var4 = new AABB(var1).clip(MC.player.getEyePosition(), var3).orElse(var3);
            MC.gameMode.continueDestroyBlock(var1, Direction.getApproximateNearest(var4.subtract(var3)));
            MC.player.swing(InteractionHand.MAIN_HAND);
         }
      }
   }

   private void Го() {
      float var1 = this.цц();
      this.ф(var1 * 10.0F, Mth.clamp(var1 / 4.0F, -30.0F, 30.0F));
      if (MC.player.tickCount % 5 == 0) {
         InventoryMenu var2 = MC.player.inventoryMenu;
         int var3 = -1;
         int var4 = -1;

         for (Slot var6 : var2.slots) {
            if (this.Ь(var6) && var6.getItem().is(Items.OAK_SAPLING) && var6.getItem().getCount() > var4) {
               var4 = var6.getItem().getCount();
               var3 = var6.index;
            }
         }

         for (Slot var9 : var2.slots) {
            if (this.Ь(var9)) {
               ItemStack var7 = var9.getItem();
               if (var7.is(Items.STICK) || var7.is(Items.OAK_SAPLING) && var9.index != var3) {
                  this.ф(var2, var9.index, 1, ContainerInput.THROW);
               }
            }
         }
      }
   }

   private boolean Ь(Slot var1) {
      return var1.container == MC.player.getInventory();
   }
}

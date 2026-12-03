package baritone.process;


import baritone.Baritone;
import baritone.api.BaritoneAPI;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.pathing.goals.GoalComposite;
import baritone.api.pathing.goals.GoalGetToBlock;
import baritone.api.process.IFarmProcess;
import baritone.api.process.PathingCommand;
import baritone.api.process.PathingCommandType;
import baritone.api.selection.ISelection;
import baritone.api.utils.BetterBlockPos;
import baritone.api.utils.RayTraceUtils;
import baritone.api.utils.Rotation;
import baritone.api.utils.RotationUtils;
import baritone.api.utils.input.Input;
import baritone.pathing.movement.MovementHelper;
import baritone.utils.BaritoneProcessHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Plane;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AirBlock;
import net.minecraft.world.level.block.BambooStalkBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.CactusBlock;
import net.minecraft.world.level.block.CocoaBlock;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.NetherWartBlock;
import net.minecraft.world.level.block.SugarCaneBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public final class FarmProcess extends BaritoneProcessHelper implements IFarmProcess {
   private boolean active;
   private List<BlockPos> locations;
   private int tickCount;
   private int range;
   private BlockPos center;
   private static final List<Item> FARMLAND_PLANTABLE = Arrays.asList(
      Items.BEETROOT_SEEDS, Items.MELON_SEEDS, Items.WHEAT_SEEDS, Items.PUMPKIN_SEEDS, Items.POTATO, Items.CARROT
   );
   private static final List<Item> PICKUP_DROPPED = Arrays.asList(
      Items.BEETROOT_SEEDS,
      Items.BEETROOT,
      Items.MELON_SEEDS,
      Items.MELON_SLICE,
      Blocks.MELON.asItem(),
      Items.WHEAT_SEEDS,
      Items.WHEAT,
      Items.PUMPKIN_SEEDS,
      Blocks.PUMPKIN.asItem(),
      Items.POTATO,
      Items.CARROT,
      Items.NETHER_WART,
      Items.COCOA_BEANS,
      Blocks.SUGAR_CANE.asItem(),
      Blocks.BAMBOO.asItem(),
      Blocks.CACTUS.asItem()
   );

   private boolean isBoneMeal(ItemStack var1) {
      return !var1.isEmpty() && var1.getItem().equals(Items.BONE_MEAL);
   }

   @Override
   public String displayName0() {
      return "Farming";
   }

   private boolean isNetherWart(ItemStack var1) {
      return !var1.isEmpty() && var1.getItem().equals(Items.NETHER_WART);
   }

   @Override
   public PathingCommand onTick(boolean var1, boolean var2) {
      if (Baritone.settings().mineGoalUpdateInterval.value != 0 && this.tickCount++ % Baritone.settings().mineGoalUpdateInterval.value == 0) {
         ArrayList var3 = new ArrayList();

         for (FarmProcess.Harvest sx : FarmProcess.Harvest.values()) {
            var3.add(sx.block);
         }

         if (Baritone.settings().replantCrops.value) {
            var3.add(Blocks.FARMLAND);
            var3.add(Blocks.JUNGLE_LOG);
            if (Baritone.settings().replantNetherWart.value) {
               var3.add(Blocks.SOUL_SAND);
            }
         }

         Baritone.getExecutor()
            .execute(
               () -> this.locations = BaritoneAPI.getProvider()
                     .getWorldScanner()
                     .scanChunkRadius(this.ctx, var3, Baritone.settings().farmMaxScanSize.value, 10, 10)
            );
      }

      if (this.locations == null) {
         return new PathingCommand(null, PathingCommandType.REQUEST_PAUSE);
      } else {
         if (Baritone.settings().farmUsingSelection.value) {
            ISelection var19 = this.baritone.getSelectionManager().getLastSelection();
            if (var19 != null) {
               this.locations.removeIf(var1x -> !var19.aabb().contains((double)var1x.getX() + 0.5, (double)var1x.getY() + 0.5, (double)var1x.getZ() + 0.5));
            }
         }

         List<BlockPos> var20 = new ArrayList<>();
         List<BlockPos> sx = new ArrayList<>();
         List<BlockPos> sxx = new ArrayList<>();
         List<BlockPos> sxxx = new ArrayList<>();
         List<BlockPos> sxxxx = new ArrayList<>();

         for (BlockPos sxxxxx : this.locations) {
            if (this.range == 0 || !(sxxxxx.distSqr(this.center) > (double)(this.range * this.range))) {
               BlockState sxxxxxx = this.ctx.world().getBlockState(sxxxxx);
               boolean sxxxxxxx = this.ctx.world().getBlockState(sxxxxx.above()).getBlock() instanceof AirBlock;
               if (sxxxxxx.getBlock() == Blocks.FARMLAND) {
                  if (sxxxxxxx) {
                     sx.add(sxxxxx);
                  }
               } else if (sxxxxxx.getBlock() == Blocks.SOUL_SAND) {
                  if (sxxxxxxx) {
                     sxxx.add(sxxxxx);
                  }
               } else if (sxxxxxx.getBlock() == Blocks.JUNGLE_LOG) {
                  for (Direction sxxxxxxxx : Plane.HORIZONTAL) {
                     if (this.ctx.world().getBlockState(sxxxxx.relative(sxxxxxxxx)).getBlock() instanceof AirBlock) {
                        sxxxx.add(sxxxxx);
                        break;
                     }
                  }
               } else if (this.readyForHarvest(this.ctx.world(), sxxxxx, sxxxxxx)) {
                  var20.add(sxxxxx);
               } else if (sxxxxxx.getBlock() instanceof BonemealableBlock) {
                  BonemealableBlock sxxxxxxxxx = (BonemealableBlock)sxxxxxx.getBlock();
                  if (sxxxxxxxxx.isValidBonemealTarget(this.ctx.world(), sxxxxx, sxxxxxx)
                     && sxxxxxxxxx.isBonemealSuccess(this.ctx.world(), this.ctx.world().getRandom(), sxxxxx, sxxxxxx)) {
                     sxx.add(sxxxxx);
                  }
               }
            }
         }

         this.baritone.getInputOverrideHandler().clearAllKeys();
         BetterBlockPos sxxxxxx = this.ctx.playerFeet();
         double sxxxxxxx = this.ctx.playerController().getBlockReachDistance();

         for (BlockPos sxxxxxxxxx : var20) {
            if (!(sxxxxxx.distSqr(sxxxxxxxxx) > sxxxxxxx * sxxxxxxx)) {
               Optional<Rotation> sxxxxxxxxxx = RotationUtils.reachable(this.ctx, sxxxxxxxxx);
               if (sxxxxxxxxxx.isPresent() && var2) {
                  this.baritone.getLookBehavior().updateTarget(sxxxxxxxxxx.get(), true);
                  MovementHelper.switchToBestToolFor(this.ctx, this.ctx.world().getBlockState(sxxxxxxxxx));
                  if (this.ctx.isLookingAt(sxxxxxxxxx)) {
                     this.baritone.getInputOverrideHandler().setInputForceState(Input.CLICK_LEFT, true);
                  }

                  return new PathingCommand(null, PathingCommandType.REQUEST_PAUSE);
               }
            }
         }

         ArrayList<BlockPos> sxxxxxxxxxx = new ArrayList<>(sx);
         sxxxxxxxxxx.addAll(sxxx);

         for (BlockPos sxxxxxxxxxxx : sxxxxxxxxxx) {
            if (!(sxxxxxx.distSqr(sxxxxxxxxxxx) > sxxxxxxx * sxxxxxxx)) {
               boolean sxxxxxxxxxxxx = sxxx.contains(sxxxxxxxxxxx);
               Optional<Rotation> sxxxxxxxxxxxxx = RotationUtils.reachableOffset(
                  this.ctx,
                  sxxxxxxxxxxx,
                  new Vec3((double)sxxxxxxxxxxx.getX() + 0.5, (double)(sxxxxxxxxxxx.getY() + 1), (double)sxxxxxxxxxxx.getZ() + 0.5),
                  sxxxxxxx,
                  false
               );
               if (sxxxxxxxxxxxxx.isPresent()
                  && var2
                  && this.baritone.getInventoryBehavior().throwaway(true, sxxxxxxxxxxxx ? this::isNetherWart : this::isPlantable)) {
                  HitResult sxxxxxxxxxxxxxx = RayTraceUtils.rayTraceTowards(this.ctx.player(), sxxxxxxxxxxxxx.get(), sxxxxxxx);
                  if (sxxxxxxxxxxxxxx instanceof BlockHitResult && ((BlockHitResult)sxxxxxxxxxxxxxx).getDirection() == Direction.UP) {
                     this.baritone.getLookBehavior().updateTarget(sxxxxxxxxxxxxx.get(), true);
                     if (this.ctx.isLookingAt(sxxxxxxxxxxx)) {
                        this.baritone.getInputOverrideHandler().setInputForceState(Input.CLICK_RIGHT, true);
                     }

                     return new PathingCommand(null, PathingCommandType.REQUEST_PAUSE);
                  }
               }
            }
         }

         for (BlockPos sxxxxxxxxxxxx : sxxxx) {
            if (!(sxxxxxx.distSqr(sxxxxxxxxxxxx) > sxxxxxxx * sxxxxxxx)) {
               for (Direction sxxxxxxxxxxxxx : Plane.HORIZONTAL) {
                  if (this.ctx.world().getBlockState(sxxxxxxxxxxxx.relative(sxxxxxxxxxxxxx)).getBlock() instanceof AirBlock) {
                     Vec3 sxxxxxxxxxxxxxx = Vec3.atCenterOf(sxxxxxxxxxxxx).add(Vec3.atLowerCornerOf(sxxxxxxxxxxxxx.getUnitVec3i()).scale(0.5));
                     Optional<Rotation> sxxxxxxxxxxxxxxx = RotationUtils.reachableOffset(this.ctx, sxxxxxxxxxxxx, sxxxxxxxxxxxxxx, sxxxxxxx, false);
                     if (sxxxxxxxxxxxxxxx.isPresent() && var2 && this.baritone.getInventoryBehavior().throwaway(true, this::isCocoa)) {
                        HitResult sxxxxxxxxxxxxxxxx = RayTraceUtils.rayTraceTowards(this.ctx.player(), sxxxxxxxxxxxxxxx.get(), sxxxxxxx);
                        if (sxxxxxxxxxxxxxxxx instanceof BlockHitResult && ((BlockHitResult)sxxxxxxxxxxxxxxxx).getDirection() == sxxxxxxxxxxxxx) {
                           this.baritone.getLookBehavior().updateTarget(sxxxxxxxxxxxxxxx.get(), true);
                           if (this.ctx.isLookingAt(sxxxxxxxxxxxx)) {
                              this.baritone.getInputOverrideHandler().setInputForceState(Input.CLICK_RIGHT, true);
                           }

                           return new PathingCommand(null, PathingCommandType.REQUEST_PAUSE);
                        }
                     }
                  }
               }
            }
         }

         for (BlockPos sxxxxxxxxxxxxxx : sxx) {
            if (!(sxxxxxx.distSqr(sxxxxxxxxxxxxxx) > sxxxxxxx * sxxxxxxx)) {
               Optional<Rotation> sxxxxxxxxxxxxxxx = RotationUtils.reachable(this.ctx, sxxxxxxxxxxxxxx);
               if (sxxxxxxxxxxxxxxx.isPresent() && var2 && this.baritone.getInventoryBehavior().throwaway(true, this::isBoneMeal)) {
                  this.baritone.getLookBehavior().updateTarget(sxxxxxxxxxxxxxxx.get(), true);
                  if (this.ctx.isLookingAt(sxxxxxxxxxxxxxx)) {
                     this.baritone.getInputOverrideHandler().setInputForceState(Input.CLICK_RIGHT, true);
                  }

                  return new PathingCommand(null, PathingCommandType.REQUEST_PAUSE);
               }
            }
         }

         if (var1) {
            this.logDirect("Farm failed");
            if (Baritone.settings().notificationOnFarmFail.value) {
               this.logNotification("Farm failed", true);
            }

            this.onLostControl();
            return new PathingCommand(null, PathingCommandType.REQUEST_PAUSE);
         } else {
            List<Goal> sxxxxxxxxxxxxxxx = new ArrayList<>();

            for (BlockPos sxxxxxxxxxxxxxxxx : var20) {
               sxxxxxxxxxxxxxxx.add(new BuilderProcess.GoalBreak(sxxxxxxxxxxxxxxxx));
            }

            if (this.baritone.getInventoryBehavior().throwaway(false, this::isPlantable)) {
               for (BlockPos sxxxxxxxxxxxxxxxx : sx) {
                  sxxxxxxxxxxxxxxx.add(new GoalBlock(sxxxxxxxxxxxxxxxx.above()));
               }
            }

            if (this.baritone.getInventoryBehavior().throwaway(false, this::isNetherWart)) {
               for (BlockPos sxxxxxxxxxxxxxxxx : sxxx) {
                  sxxxxxxxxxxxxxxx.add(new GoalBlock(sxxxxxxxxxxxxxxxx.above()));
               }
            }

            if (this.baritone.getInventoryBehavior().throwaway(false, this::isCocoa)) {
               for (BlockPos sxxxxxxxxxxxxxxxx : sxxxx) {
                  for (Direction sxxxxxxxxxxxxxxxxx : Plane.HORIZONTAL) {
                     if (this.ctx.world().getBlockState(sxxxxxxxxxxxxxxxx.relative(sxxxxxxxxxxxxxxxxx)).getBlock() instanceof AirBlock) {
                        sxxxxxxxxxxxxxxx.add(new GoalGetToBlock(sxxxxxxxxxxxxxxxx.relative(sxxxxxxxxxxxxxxxxx)));
                     }
                  }
               }
            }

            if (this.baritone.getInventoryBehavior().throwaway(false, this::isBoneMeal)) {
               for (BlockPos sxxxxxxxxxxxxxxxx : sxx) {
                  sxxxxxxxxxxxxxxx.add(new GoalBlock(sxxxxxxxxxxxxxxxx));
               }
            }

            for (Entity sxxxxxxxxxxxxxxxx : this.ctx.entities()) {
               if (sxxxxxxxxxxxxxxxx instanceof ItemEntity && sxxxxxxxxxxxxxxxx.onGround()) {
                  ItemEntity sxxxxxxxxxxxxxxxxxx = (ItemEntity)sxxxxxxxxxxxxxxxx;
                  if (PICKUP_DROPPED.contains(sxxxxxxxxxxxxxxxxxx.getItem().getItem())) {
                     sxxxxxxxxxxxxxxx.add(
                        new GoalBlock(new BetterBlockPos(sxxxxxxxxxxxxxxxx.position().x, sxxxxxxxxxxxxxxxx.position().y + 0.1, sxxxxxxxxxxxxxxxx.position().z))
                     );
                  }
               }
            }

            if (sxxxxxxxxxxxxxxx.isEmpty()) {
               this.logDirect("Farm failed");
               if (Baritone.settings().notificationOnFarmFail.value) {
                  this.logNotification("Farm failed", true);
               }

               this.onLostControl();
               return new PathingCommand(null, PathingCommandType.REQUEST_PAUSE);
            } else {
               return new PathingCommand(new GoalComposite(sxxxxxxxxxxxxxxx.toArray(new Goal[0])), PathingCommandType.SET_GOAL_AND_PATH);
            }
         }
      }
   }

   @Override
   public boolean isActive() {
      return this.active;
   }

   @Override
   public void onLostControl() {
      this.active = false;
   }

   private boolean isCocoa(ItemStack var1) {
      return !var1.isEmpty() && var1.getItem().equals(Items.COCOA_BEANS);
   }

   private boolean readyForHarvest(Level var1, BlockPos var2, BlockState var3) {
      for (FarmProcess.Harvest var7 : FarmProcess.Harvest.values()) {
         if (var7.block == var3.getBlock()) {
            return var7.readyToHarvest(var1, var2, var3);
         }
      }

      return false;
   }

   public FarmProcess(baritone.Baritone var1) {
      super(var1);
   }

   private boolean isPlantable(ItemStack var1) {
      return FARMLAND_PLANTABLE.contains(var1.getItem());
   }

   @Override
   public void farm(int var1, BlockPos var2) {
      if (var2 == null) {
         this.center = this.baritone.getPlayerContext().playerFeet();
      } else {
         this.center = var2;
      }

      this.range = var1;
      this.active = true;
      this.locations = null;
   }

   private static enum Harvest {
      WHEAT((CropBlock)Blocks.WHEAT),
      CARROTS((CropBlock)Blocks.CARROTS),
      POTATOES((CropBlock)Blocks.POTATOES),
      BEETROOT((CropBlock)Blocks.BEETROOTS),
      PUMPKIN(Blocks.PUMPKIN, var0 -> true),
      MELON(Blocks.MELON, var0 -> true),
      NETHERWART(Blocks.NETHER_WART, var0 -> (Integer)var0.getValue(NetherWartBlock.AGE) >= 3),
      COCOA(Blocks.COCOA, var0 -> (Integer)var0.getValue(CocoaBlock.AGE) >= 2),
      SUGARCANE(Blocks.SUGAR_CANE, null) {
         @Override
         public boolean readyToHarvest(Level var1, BlockPos var2, BlockState var3) {
            return Baritone.settings().replantCrops.value ? var1.getBlockState(var2.below()).getBlock() instanceof SugarCaneBlock : true;
         }
      },
      BAMBOO(Blocks.BAMBOO, null) {
         @Override
         public boolean readyToHarvest(Level var1, BlockPos var2, BlockState var3) {
            return Baritone.settings().replantCrops.value ? var1.getBlockState(var2.below()).getBlock() instanceof BambooStalkBlock : true;
         }
      },
      CACTUS(Blocks.CACTUS, null) {
         @Override
         public boolean readyToHarvest(Level var1, BlockPos var2, BlockState var3) {
            return Baritone.settings().replantCrops.value ? var1.getBlockState(var2.below()).getBlock() instanceof CactusBlock : true;
         }
      };

      public final Block block;
      public final Predicate<BlockState> readyToHarvest;

      private Harvest(CropBlock var3) {
         this(var3, var3::isMaxAge);
      }

      private Harvest(Block var3, Predicate<BlockState> var4) {
         this.block = var3;
         this.readyToHarvest = var4;
      }

      public boolean readyToHarvest(Level var1, BlockPos var2, BlockState var3) {
         return this.readyToHarvest.test(var3);
      }
   }
}

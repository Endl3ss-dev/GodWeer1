package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Rot;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
public final class BotWorldActions {
   private final BotClientWorld world;
   private BlockPos breakingBlock;
   private int breakingTicks;
   private static final String SLOT_COMMAND = new String("slot");
   private static final String USE_COMMAND = new String("use");
   private static final String DROP_COMMAND = new String("drop");
   private static final String CLOSE_COMMAND = new String("close");
   private static final String CLICK_COMMAND = new String("click");
   private static final String QUICK_MOVE_COMMAND = new String("quickmove");
   private static final String MOVE_COMMAND = new String("move");
   private static final String INTERACT_COMMAND = new String("interact");
   private static final String BREAK_COMMAND = new String("break");
   private static final String STOP_COMMAND = new String("stop");
   private static final String HOTBAR_RANGE_MESSAGE = new String("Слот панели: 1–9");
   private static final String SAME_SLOT_MESSAGE = new String("Выбери разные слоты");
   private static final String CURSOR_NOT_EMPTY_MESSAGE = new String("Сначала освободи предмет на курсоре");
   private static final String SOURCE_EMPTY_MESSAGE = new String("Исходный слот пуст");
   private static final String BLOCK_RANGE_MESSAGE = new String("Блок вне досягаемости бота или не загружен");
   private static final String INTERACT_OPERATION = new String("interact");
   private static final double TOP_FACE_OFFSET = 0.5;
   private static final String UNKNOWN_ACTION_MESSAGE = new String("Неизвестное действие бота");

   void stopBreaking() {
      if (this.breakingBlock != null && this.world.gameMode != null && !this.world.session.isClosed()) {
         this.world.gameMode.stopDestroyBlock();
      }

      this.breakingBlock = null;
   }

   void tickBreaking() {
      if (this.breakingBlock != null) {
         if (++this.breakingTicks <= 600
            && !this.world.level.getBlockState(this.breakingBlock).isAir()
            && this.world.player.isWithinBlockInteractionRange(this.breakingBlock, 0.0)) {
            this.world.gameMode.continueDestroyBlock(this.breakingBlock, Direction.UP);
            this.world.player.swing(InteractionHand.MAIN_HAND);
         } else {
            this.stopBreaking();
         }
      }
   }

   private void validateSlot(int slot) {
      if (slot < 0 || slot >= this.world.player.containerMenu.slots.size()) {
         throw new IllegalArgumentException("Слот контейнера: 0–" + (this.world.player.containerMenu.slots.size() - 1));
      }
   }

   BotWorldActions(BotClientWorld world) {
      this.world = world;
   }

   void execute(String action, int first, int second, int third) {
      switch (action) {
         case "slot":
            if (first < 1 || first > 9) {
               throw new IllegalArgumentException(HOTBAR_RANGE_MESSAGE);
            }

            this.world.player.getInventory().setSelectedSlot(first - 1);
            this.world.session.sendGamePacket(new ServerboundSetCarriedItemPacket(first - 1));
            break;
         case "use":
            this.world.gameMode.useItem(this.world.player, InteractionHand.MAIN_HAND);
            break;
         case "drop":
            this.world.player.drop(first != 0);
            break;
         case "close":
            this.world.player.closeContainer();
            break;
         case "click":
            this.validateSlot(first);
            this.world.gameMode.handleContainerInput(this.world.player.containerMenu.containerId, first, 0, ContainerInput.PICKUP, this.world.player);
            break;
         case "quickmove":
            this.validateSlot(first);
            this.world.gameMode.handleContainerInput(this.world.player.containerMenu.containerId, first, 0, ContainerInput.QUICK_MOVE, this.world.player);
            break;
         case "move":
            this.validateSlot(first);
            this.validateSlot(second);
            if (first == second) {
               throw new IllegalArgumentException(SAME_SLOT_MESSAGE);
            }

            if (!this.world.player.containerMenu.getCarried().isEmpty()) {
               throw new IllegalArgumentException(CURSOR_NOT_EMPTY_MESSAGE);
            }

            if (!this.world.player.containerMenu.getSlot(first).hasItem()) {
               throw new IllegalArgumentException(SOURCE_EMPTY_MESSAGE);
            }

            this.world.gameMode.handleContainerInput(this.world.player.containerMenu.containerId, first, 0, ContainerInput.PICKUP, this.world.player);
            this.world.gameMode.handleContainerInput(this.world.player.containerMenu.containerId, second, 0, ContainerInput.PICKUP, this.world.player);
            if (!this.world.player.containerMenu.getCarried().isEmpty()) {
               this.world.gameMode.handleContainerInput(this.world.player.containerMenu.containerId, first, 0, ContainerInput.PICKUP, this.world.player);
            }
            break;
         case "interact":
         case "break":
            BlockPos position = new BlockPos(first, second, third);
            if (!this.world.level.hasChunkAt(position) || !this.world.player.isWithinBlockInteractionRange(position, 0.0)) {
               throw new IllegalArgumentException(BLOCK_RANGE_MESSAGE);
            }

            this.world.input.stop();
            this.stopBreaking();
            Vec3 center = Vec3.atCenterOf(position);
            Vec3 delta = center.subtract(this.world.player.getEyePosition());
            this.world.player.setYRot((float)Math.toDegrees(Math.atan2(-delta.x, delta.z)));
            this.world.player.setXRot((float)(-Math.toDegrees(Math.atan2(delta.y, Math.hypot(delta.x, delta.z)))));
            this.world
               .session
               .sendGamePacket(
                  new Rot(this.world.player.getYRot(), this.world.player.getXRot(), this.world.player.onGround(), this.world.player.horizontalCollision)
               );
            if (action.equals(INTERACT_OPERATION)) {
               this.world
                  .gameMode
                  .useItemOn(this.world.player, InteractionHand.MAIN_HAND, new BlockHitResult(center.add(0.0, 0.5, 0.0), Direction.UP, position, false));
               this.world.player.swing(InteractionHand.MAIN_HAND);
            } else {
               this.breakingBlock = position;
               this.breakingTicks = 0;
               this.world.gameMode.startDestroyBlock(position, Direction.UP);
            }
            break;
         case "stop":
            this.stopBreaking();
            this.world.input.stop();
            break;
         default:
            throw new IllegalArgumentException(UNKNOWN_ACTION_MESSAGE);
      }
   }
}

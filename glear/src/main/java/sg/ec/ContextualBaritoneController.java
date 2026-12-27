package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import baritone.api.utils.IPlayerController;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
public final class ContextualBaritoneController implements IPlayerController {
   private final BotClientWorld world;
   private final IPlayerController delegate;
   private static final String CLIENT_THREAD_MESSAGE = new String("Baritone controller requires the client thread");

   @Override
   public void setHittingBlock(boolean hitting) {
      this.runInWorld(() -> this.delegate.setHittingBlock(hitting));
   }

   private <T> T callInWorld(Supplier<T> action) {
      AtomicReference result = new AtomicReference();
      this.runInWorld(() -> result.set(action.get()));
      return (T)result.get();
   }

   @Override
   public boolean hasBrokenBlock() {
      return this.callInWorld(this.delegate::hasBrokenBlock);
   }

   @Override
   public InteractionResult processRightClick(LocalPlayer player, Level level, InteractionHand hand) {
      return this.callInWorld(() -> this.delegate.processRightClick(player, level, hand));
   }

   private void runInWorld(Runnable action) {
      if (!Minecraft.getInstance().isSameThread()) {
         throw new IllegalStateException(CLIENT_THREAD_MESSAGE);
      } else {
         BotWorldContexts.run(this.world, action);
      }
   }

   @Override
   public void syncHeldItem() {
      this.runInWorld(this.delegate::syncHeldItem);
   }

   @Override
   public InteractionResult processRightClickBlock(LocalPlayer player, Level level, InteractionHand hand, BlockHitResult hit) {
      return this.callInWorld(() -> this.delegate.processRightClickBlock(player, level, hand, hit));
   }

   ContextualBaritoneController(BotClientWorld world, IPlayerController delegate) {
      this.world = world;
      this.delegate = delegate;
   }

   @Override
   public boolean onPlayerDamageBlock(BlockPos position, Direction side) {
      return this.callInWorld(() -> this.delegate.onPlayerDamageBlock(position, side));
   }

   @Override
   public GameType getGameType() {
      return this.world.gameMode.getPlayerMode();
   }

   @Override
   public boolean clickBlock(BlockPos position, Direction side) {
      return this.callInWorld(() -> this.delegate.clickBlock(position, side));
   }

   @Override
   public void resetBlockRemoving() {
      this.runInWorld(this.delegate::resetBlockRemoving);
   }

   @Override
   public void windowClick(int windowId, int slot, int button, ContainerInput input, Player player) {
      this.runInWorld(() -> this.delegate.windowClick(windowId, slot, button, input, player));
   }
}

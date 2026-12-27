package sg.ec.misc;

import sg.ec.ActionSetting;
import sg.ec.ChatMessages;
import sg.ec.EventListener;
import sg.ec.InputKeyEvent;
import sg.ec.KeybindSetting;
import sg.ec.Module;
import sg.ec.ModuleCategory;
import sg.ec.Setting;
import sg.ec.UseItemOnBlockEvent;
import sg.ec.BotWorldContexts;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.Container;
import net.minecraft.world.level.block.EnderChestBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Remembers one clicked storage block and replays one ordinary client block-use action on a bind.
 * The target is deliberately transient, world-scoped, and consumed before the request is sent.
 * Server-side distance, permissions, and menu validity checks remain authoritative.
 */
public final class ContainerOpenerModule extends Module {
   private static final String MODULE_NAME = "ContainerOpener";
   private static final String MODULE_DESCRIPTION = "Запоминает выбранный контейнер и отправляет одну попытку открыть его по отдельной клавише";
   private static final String OPEN_BIND_LABEL = "Открыть выбранный контейнер";
   private static final String FORGET_LABEL = "Забыть выбранный контейнер";
   private static final String NO_TARGET_MESSAGE = "ContainerOpener: сначала кликни по сундуку или другому контейнеру";
   private static final String WRONG_WORLD_MESSAGE = "ContainerOpener: мир сменился — цель сброшена, выбери контейнер заново";
   private static final String TARGET_CLEARED_MESSAGE = "ContainerOpener: цель забыта";
   private static final String REQUEST_MESSAGE = "ContainerOpener: одноразовая попытка выполнена; клиентские правила или сервер могут отказать, особенно на расстоянии";

   private final KeybindSetting openBind = new KeybindSetting(OPEN_BIND_LABEL, -1);
   private final ActionSetting forgetTarget = new ActionSetting(FORGET_LABEL).onAction(this::forgetTarget);
   private final EventListener<UseItemOnBlockEvent> blockUseListener = this::onBlockUse;
   private final EventListener<InputKeyEvent> keyListener = this::onInputKey;

   private BlockPos rememberedPosition;
   private ClientLevel rememberedLevel;
   private InteractionHand rememberedHand;
   private boolean sendingRequest;

   public ContainerOpenerModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.addSettings(new Setting[]{this.openBind, this.forgetTarget});
   }

   private void onBlockUse(UseItemOnBlockEvent event) {
      if (!this.isEnabled()
         || this.sendingRequest
         || BotWorldContexts.isBackgroundContext()
         || MC.player == null
         || MC.level == null
         || event.getPlayer() != MC.player
         || event.getHitResult() == null) {
         return;
      }

      BlockPos position = event.getHitResult().getBlockPos();
      BlockState state = MC.level.getBlockState(position);
      if (!this.isStorageContainer(position, state)) {
         return;
      }

      this.rememberedPosition = position.immutable();
      this.rememberedLevel = MC.level;
      this.rememberedHand = event.getHand();
      ChatMessages.show("ContainerOpener: контейнер запомнен на " + position.getX() + " " + position.getY() + " " + position.getZ() + "; нажми bind один раз");
   }

   /**
    * Accepts world blocks that actually expose a menu and contain storage, not the player's
    * InventoryMenu. Container block entities cover chests (including both halves), barrels,
    * furnaces, hoppers, dispensers, droppers, shulker boxes, and modded storage containers.
    */
   private boolean isStorageContainer(BlockPos position, BlockState state) {
      if (state.getBlock() instanceof EnderChestBlock) {
         return true;
      }

      return state.getMenuProvider(MC.level, position) != null && MC.level.getBlockEntity(position) instanceof Container;
   }

   private void onInputKey(InputKeyEvent event) {
      Integer configuredKey = this.openBind.getValue();
      if (event.getAction() != 1 || configuredKey == null || configuredKey < 0 || event.getKeyCode() != configuredKey) {
         return;
      }

      if (this.rememberedPosition == null) {
         ChatMessages.show(NO_TARGET_MESSAGE);
         return;
      }

      BlockPos target = this.rememberedPosition;
      ClientLevel targetLevel = this.rememberedLevel;
      InteractionHand hand = this.rememberedHand == null ? InteractionHand.MAIN_HAND : this.rememberedHand;
      this.clearRememberedTarget();

      if (MC.player == null || MC.level == null || MC.gameMode == null || MC.level != targetLevel) {
         ChatMessages.show(WRONG_WORLD_MESSAGE);
         return;
      }

      // Use the normal Minecraft interaction path so the selected hand, sequence number,
      // client hooks, and server response all follow the same protocol as an ordinary click.
      BlockHitResult hit = new BlockHitResult(Vec3.atCenterOf(target), Direction.UP, target, false);
      this.sendingRequest = true;
      try {
         MC.gameMode.useItemOn(MC.player, hand, hit);
         ChatMessages.show(REQUEST_MESSAGE);
      } finally {
         this.sendingRequest = false;
      }
   }

   private void forgetTarget() {
      this.clearRememberedTarget();
      ChatMessages.show(TARGET_CLEARED_MESSAGE);
   }

   private void clearRememberedTarget() {
      this.rememberedPosition = null;
      this.rememberedLevel = null;
      this.rememberedHand = null;
   }

   @Override
   public void onDisable() {
      this.clearRememberedTarget();
      this.sendingRequest = false;
   }
}

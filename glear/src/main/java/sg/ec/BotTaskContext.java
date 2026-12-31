package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public final class BotTaskContext implements MinecraftAccess {
   private static final String MISSING_COMMAND_CONTEXT = new String("Нет контекста задания БП");
   private final BotSession bot;
   private final List<BotTaskContext.ScheduledAction> scheduledActions = new ArrayList<>();
   private int tickCount;
   private long balance = -1L;
   private static final long INITIAL_BALANCE = -1L;
   private static final long UNKNOWN_BALANCE = -1L;
   private static final String COMMAND_PREFIX = new String("/");
   private static final String MISSING_SCHEDULE_CONTEXT = new String("Нет контекста задания БП");
   private static final float YAW_OFFSET = 90.0F;
   private static final ThreadLocal<BotTaskContext> current = new ThreadLocal<>();

   public static void stopNavigation(int unused) {
      BotContextOperations.stopNavigation();
   }

   public void tick() {
      this.tickCount++;
      List<BotTaskContext.ScheduledAction> due = this.scheduledActions.stream().filter(var1x -> var1x.at <= this.tickCount).toList();
      this.scheduledActions.removeAll(due);

      for (BotTaskContext.ScheduledAction scheduled : due) {
         scheduled.action.run();
      }
   }

   public static void setRotation(Vec2 rotation) {
      MC.player.setYRot(rotation.x);
      MC.player.setXRot(rotation.y);
   }

   public static Block getBlock(BlockPos position) {
      return MC.level.getBlockState(position).getBlock();
   }

   public static void runNow(Runnable action) {
      action.run();
   }

   public static void schedule(int delayTicks, Runnable action) {
      BotTaskContext context = current.get();
      if (context == null) {
         throw new IllegalStateException(MISSING_SCHEDULE_CONTEXT);
      } else {
         context.scheduledActions.add(new BotTaskContext.ScheduledAction(context.tickCount + Math.max(1, delayTicks), action));
      }
   }

   public static Vec2 rotationsTo(Vec3 position) {
      Vec3 delta = position.subtract(MC.player.getEyePosition());
      return new Vec2((float)Math.toDegrees(Math.atan2(delta.z, delta.x)) - 90.0F, (float)(-Math.toDegrees(Math.atan2(delta.y, delta.horizontalDistance()))));
   }

   public void clearScheduled() {
      this.scheduledActions.clear();
   }

   public static List<Component> getTooltip(ItemStack stack) {
      ArrayList lines = new ArrayList();
      lines.add(stack.getHoverName());
      ItemLore lore = (ItemLore)stack.get(DataComponents.LORE);
      if (lore != null) {
         lines.addAll(lore.lines());
      }

      return lines;
   }

   public BotTaskContext(BotSession bot) {
      this.bot = bot;
   }

   public static void log(String text) {
      BotTaskContext context = current.get();
      ChatMessages.show("AutoBotFarm" + (context == null ? "" : " [" + context.bot.nickname() + "]") + ": " + text);
   }

   public void runInContext(Runnable action) {
      BotContextOperations.runInWorld(this.bot, () -> {
         BotTaskContext var2 = current.get();
         current.set(this);

         try {
            action.run();
         } finally {
            if (var2 == null) {
               current.remove();
            } else {
               current.set(var2);
            }
         }
      });
   }

   public static long getBalance() {
      BotTaskContext context = current.get();
      return context == null ? -1L : context.balance;
   }

   public void updateBalance(String text) {
      long value = ReallyWorldText.parseBalance(text);
      if (value >= 0L) {
         this.balance = value;
      }
   }

   public static void sendCommand(String command) {
      BotTaskContext context = current.get();
      if (context == null) {
         throw new IllegalStateException(MISSING_COMMAND_CONTEXT);
      } else {
         BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().Ф(context.bot.nickname(), command.startsWith(COMMAND_PREFIX) ? command : "/" + command);
      }
   }

   public static BlockPos findNearestBlock(float range, Block block) {
      BlockPos origin = MC.player.blockPosition();
      BlockPos nearest = null;
      double nearestDistanceSquared = (double)(range * range);
      int radius = (int)Math.ceil((double)range);

      for (BlockPos position : BlockPos.betweenClosed(origin.offset(-radius, -radius, -radius), origin.offset(radius, radius, radius))) {
         if (MC.level.hasChunkAt(position) && MC.level.getBlockState(position).is(block)) {
            double distanceSquared = MC.player.position().distanceToSqr(Vec3.atCenterOf(position));
            if (distanceSquared < nearestDistanceSquared) {
               nearest = position.immutable();
               nearestDistanceSquared = distanceSquared;
            }
         }
      }

      return nearest;
   }

   public static boolean comeWithin(BlockPos position, double radius) {
      BotContextOperations.comeWithin(position, radius);
      return true;
   }

   public static boolean stop() {
      BotContextOperations.stopNavigation();
      return true;
   }

   public static int stopAndReturnStatus() {
      stopNavigation(2);
      return 2;
   }

   private static record ScheduledAction(int at, Runnable action) {
   }
}

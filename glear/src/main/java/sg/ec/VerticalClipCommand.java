package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.apache.commons.lang3.math.NumberUtils;

public class VerticalClipCommand extends ClientCommand {
   private static final String COMMAND_NAME = new String("vclip");
   private static final String хАб = new String("up");
   private static final String хАС = new String("down");
   private static final float PACKET_DISTANCE_DIVISOR = 1000.0F;
   private static final String UP_SUBCOMMAND = new String("up");
   private static final String DOWN_SUBCOMMAND = new String("down");
   private static final String VALUE_ARGUMENT = new String("value");
   private static final String VALUE_PARAMETER = new String("value");
   private static final String DOWN_DIRECTION = new String("down");
   private static final String UP_DIRECTION = new String("up");

   private void applyVerticalOffset(float distance, boolean unused) {
      int unusedPacketCount = this.calculatePacketCount(distance);

      for (int initialPacket = 0; initialPacket < 10; initialPacket++) {
         MinecraftAccess.MC
            .player
            .connection
            .send(
               new Pos(
                  MinecraftAccess.MC.player.getX(),
                  MinecraftAccess.MC.player.getY(),
                  MinecraftAccess.MC.player.getZ(),
                  MinecraftAccess.MC.player.onGround(),
                  MinecraftAccess.MC.player.horizontalCollision
               )
            );
      }

      double targetY = MinecraftAccess.MC.player.getY() + (double)distance;

      for (int movementPacket = 0; movementPacket < 10; movementPacket++) {
         MinecraftAccess.MC.player.setDeltaMovement(Vec3.ZERO);
         MinecraftAccess.MC
            .player
            .connection
            .send(
               new Pos(
                  MinecraftAccess.MC.player.getX(),
                  targetY,
                  MinecraftAccess.MC.player.getZ(),
                  MinecraftAccess.MC.player.onGround(),
                  MinecraftAccess.MC.player.horizontalCollision
               )
            );
         MinecraftAccess.MC.player.setPos(MinecraftAccess.MC.player.getX(), targetY, MinecraftAccess.MC.player.getZ());
      }
   }

   public VerticalClipCommand() {
      super(COMMAND_NAME);
   }

   private int calculatePacketCount(float distance) {
      return Math.max((int)(Math.abs(distance) / 1000.0F), 3);
   }

   private float parseDistance(String text) {
      return NumberUtils.isParsable(text) ? Float.parseFloat(text) : 0.0F;
   }

   private void clip(String direction, float distance) {
      if (MinecraftAccess.MC.player != null && MinecraftAccess.MC.level != null) {
         BlockPos origin = MinecraftAccess.MC.player.blockPosition();

         float offset = switch (direction) {
            case "up" -> this.findVerticalOffset(origin, true);
            case "down" -> this.findVerticalOffset(origin, false);
            default -> distance;
         };
         if (offset != 0.0F) {
            this.applyVerticalOffset(offset, false);
         }
      }
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> root) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)root.then(this.literal(UP_SUBCOMMAND).executes(var1x -> {
         this.clip(UP_DIRECTION, 0.0F);
         return 1;
      }))).then(this.literal(DOWN_SUBCOMMAND).executes(var1x -> {
         this.clip(DOWN_DIRECTION, 0.0F);
         return 1;
      }))).then(this.argument(VALUE_ARGUMENT, IntegerArgumentType.integer()).executes(var1x -> {
         int var2 = (Integer)var1x.getArgument(VALUE_PARAMETER, Integer.class);
         this.clip("", (float)var2);
         return 1;
      }));
   }

   private float findVerticalOffset(BlockPos origin, boolean upward) {
      int start = upward ? 1 : -1;
      int limit = upward ? MinecraftAccess.MC.level.getMaxY() - origin.getY() : MinecraftAccess.MC.level.getMinY() - origin.getY();
      int step = upward ? 1 : -1;
      boolean encounteredBlock = false;

      for (int offset = start; upward ? offset < limit : offset > limit; offset += step) {
         BlockPos position = origin.offset(0, offset, 0);
         BlockPos above = position.above();
         BlockState state = MinecraftAccess.MC.level.getBlockState(position);
         BlockState stateAbove = MinecraftAccess.MC.level.getBlockState(above);
         if (!upward && state.is(Blocks.BEDROCK)) {
            return 0.0F;
         }

         boolean air = state.isAir();
         boolean airAbove = stateAbove.isAir();
         if (!air) {
            encounteredBlock = true;
         } else if (!airAbove) {
            encounteredBlock = true;
         } else if (encounteredBlock) {
            return (float)offset;
         }
      }

      return 0.0F;
   }
}

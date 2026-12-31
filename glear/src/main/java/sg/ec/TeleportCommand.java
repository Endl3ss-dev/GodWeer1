package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public final class TeleportCommand extends ClientCommand {
   private static final int р必 = 29999984;
   private final ReallyWorldSurfaceRoute field_417__pwtTPQecPr5M3nP3_1c4ekz8;
   private final TeleportTargetResolver field_417__WfwZ8ZY5M80TheVS_7ij3bj;
   private final EventListener<ClientWorldTickEvent> clientWorldTickEventListener;
   private final EventListener<PlayerPositionCorrectionEvent> playerPositionCorrectionEventListener;
   private final EventListener<PacketSendEvent> packetSendEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private static final String НЪй = new String("tp");
   private static final String НЪЯ = new String("stop");
   private static final String НЪЦ = new String("rwnew");
   private static final String НЪ4 = new String("name");
   private static final String НЪя = new String("x");
   private static final String НЪ5 = new String("y");
   private static final String НЪэ = new String("z");
   private static final String НЪ2 = new String("rw");
   private static final String НЪ6 = new String("name");
   private static final String НЪ8 = new String("x");
   private static final String НЪю = new String("z");
   private static final String НЪм = new String("name");
   private static final String НЪь = new String("x");
   private static final String НЪи = new String("y");
   private static final String НЪе = new String("z");
   private static final int НЪМ = -29999984;
   private static final int НЪч = 29999984;
   private static final double НЪп = -2.9999984E7;
   private static final double НЪЫ = 2.9999984E7;
   private static final String НЪ诶 = new String("x");
   private static final String НЪБ = new String("y");
   private static final String НЪ西 = new String("z");
   private static final String НЪК = new String("name");
   private static final String НЪ弟 = new String("x");
   private static final String НЪО = new String("z");
   private static final String НЪВ = new String("name");
   private static final String НЪЬ = new String("x");
   private static final String НЪУ = new String("y");
   private static final String НЪб = new String("z");
   private static final String НЪС = new String("name");

   public TeleportCommand() {
      super(НЪй);
      Minecraft var1 = Minecraft.getInstance();
      this.field_417__pwtTPQecPr5M3nP3_1c4ekz8 = new ReallyWorldSurfaceRoute(var1);
      this.field_417__WfwZ8ZY5M80TheVS_7ij3bj = new TeleportTargetResolver(var1);
      this.clientWorldTickEventListener = var1x -> {
         this.field_417__pwtTPQecPr5M3nP3_1c4ekz8.method_38_425();
         ReallyWorldTeleportController.method_422__VFTyill376m0VGe7_1wos0e2().тЦ();
      };
      this.playerPositionCorrectionEventListener = var1x -> this.field_417__pwtTPQecPr5M3nP3_1c4ekz8.method_38_35();
      this.packetSendEventListener = var0 -> {
         if (ReallyWorldTeleportController.method_422__VFTyill376m0VGe7_1wos0e2().Н(var0.getPacket())) {
            var0.setCancelled(true);
         }
      };
      this.packetReceiveEventListener = var0 -> {
      };
   }

   private int В(int var1, int var2) {
      this.field_417__pwtTPQecPr5M3nP3_1c4ekz8.з(var1, var2);
      return 1;
   }

   private int и(Optional<Vec3> var1) {
      if (var1.isEmpty()) {
         return 0;
      } else {
         Vec3 var2 = var1.get();
         if (!this.field_417__WfwZ8ZY5M80TheVS_7ij3bj.method_36(var2)) {
            return 0;
         } else {
            this.field_417__pwtTPQecPr5M3nP3_1c4ekz8.method_38_41b();
            this.field_417__WfwZ8ZY5M80TheVS_7ij3bj.Ф(var2);
            return 1;
         }
      }
   }

   private int method_32(String var1) {
      return this.и(this.field_417__WfwZ8ZY5M80TheVS_7ij3bj.О(var1));
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.then(
                     this.literal(НЪЯ).executes(var1x -> this.Я2())
                  ))
                  .then(
                     ((LiteralArgumentBuilder)this.literal(НЪЦ)
                           .then(
                              this.argument(НЪ4, StringArgumentType.word())
                                 .suggests((var1x, var2) -> this.field_417__WfwZ8ZY5M80TheVS_7ij3bj.Ю(var2))
                                 .executes(var1x -> this.Е(StringArgumentType.getString(var1x, НЪС)))
                           ))
                        .then(
                           this.argument(НЪя, this.method_438__DoubleArgumentType_1oashdm())
                              .then(
                                 this.argument(НЪ5, DoubleArgumentType.doubleArg())
                                    .then(
                                       this.argument(НЪэ, this.method_438__DoubleArgumentType_1oashdm())
                                          .executes(
                                             var1x -> this.и(
                                                   DoubleArgumentType.getDouble(var1x, НЪЬ),
                                                   DoubleArgumentType.getDouble(var1x, НЪУ),
                                                   DoubleArgumentType.getDouble(var1x, НЪб)
                                                )
                                          )
                                    )
                              )
                        )
                  ))
               .then(
                  ((LiteralArgumentBuilder)this.literal(НЪ2)
                        .then(
                           this.argument(НЪ6, StringArgumentType.word())
                              .suggests((var1x, var2) -> this.field_417__WfwZ8ZY5M80TheVS_7ij3bj.Ю(var2))
                              .executes(var1x -> this.method_32(StringArgumentType.getString(var1x, НЪВ)))
                        ))
                     .then(
                        this.argument(НЪ8, this.method_438__IntegerArgumentType_oeynur())
                           .then(
                              this.argument(НЪю, this.method_438__IntegerArgumentType_oeynur())
                                 .executes(var1x -> this.В(IntegerArgumentType.getInteger(var1x, НЪ弟), IntegerArgumentType.getInteger(var1x, НЪО)))
                           )
                     )
               ))
            .then(
               this.argument(НЪм, StringArgumentType.word())
                  .suggests((var1x, var2) -> this.field_417__WfwZ8ZY5M80TheVS_7ij3bj.Ю(var2))
                  .executes(var1x -> this.ч(StringArgumentType.getString(var1x, НЪК)))
            ))
         .then(
            this.argument(НЪь, this.method_438__DoubleArgumentType_1oashdm())
               .then(
                  this.argument(НЪи, DoubleArgumentType.doubleArg())
                     .then(
                        this.argument(НЪе, this.method_438__DoubleArgumentType_1oashdm())
                           .executes(
                              var1x -> this.Я(
                                    DoubleArgumentType.getDouble(var1x, НЪ诶),
                                    DoubleArgumentType.getDouble(var1x, НЪБ),
                                    DoubleArgumentType.getDouble(var1x, НЪ西)
                                 )
                           )
                     )
               )
         );
   }

   private int Е(String var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var2.player != null && var2.level != null) {
         Player var3 = null;

         for (Player var5 : var2.level.players()) {
            if (var5.getGameProfile().name().equalsIgnoreCase(var1)) {
               var3 = var5;
               break;
            }
         }

         if (var3 == null) {
            return 0;
         } else {
            Vec3 var6 = var3.position();
            this.field_417__pwtTPQecPr5M3nP3_1c4ekz8.method_38_41b();
            ReallyWorldTeleportController.method_422__VFTyill376m0VGe7_1wos0e2().б(var2.player, var2.level, var6.x, var6.y, var6.z);
            return 1;
         }
      } else {
         return 0;
      }
   }

   private int Я(double var1, double var3, double var5) {
      return this.и(Optional.of(new Vec3(var1, var3, var5)));
   }

   private int ч(String var1) {
      Player var2 = null;

      for (Player var4 : Minecraft.getInstance().level.players()) {
         if (var4.getGameProfile().name().equalsIgnoreCase(var1)) {
            var2 = var4;
         }
      }

      if (var2 != null) {
         for (int var5 = 0; var5 < 10; var5++) {
            SilentPacketSender.sendSilently(
               new Pos(
                  Minecraft.getInstance().player.getX(),
                  Minecraft.getInstance().player.getY(),
                  Minecraft.getInstance().player.getZ(),
                  Minecraft.getInstance().player.onGround(),
                  Minecraft.getInstance().player.horizontalCollision
               )
            );
         }

         Vec3 var6 = var2.position();

         for (int var7 = 0; var7 < 10; var7++) {
            SilentPacketSender.sendSilently(
               new Pos(var6.x, var6.y, var6.z, Minecraft.getInstance().player.onGround(), Minecraft.getInstance().player.horizontalCollision)
            );
            Minecraft.getInstance().player.setPos(var6.x, var6.y, var6.z);
         }
      }

      return 1;
   }

   private IntegerArgumentType method_438__IntegerArgumentType_oeynur() {
      return IntegerArgumentType.integer(-29999984, 29999984);
   }

   private DoubleArgumentType method_438__DoubleArgumentType_1oashdm() {
      return DoubleArgumentType.doubleArg(-2.9999984E7, 2.9999984E7);
   }

   private int Я2() {
      ReallyWorldTeleportController.method_422__VFTyill376m0VGe7_1wos0e2().тА();
      this.field_417__pwtTPQecPr5M3nP3_1c4ekz8.method_38_414();
      return 1;
   }

   private int и(double var1, double var3, double var5) {
      Minecraft var7 = Minecraft.getInstance();
      if (var7.player != null && var7.level != null) {
         this.field_417__pwtTPQecPr5M3nP3_1c4ekz8.method_38_41b();
         ReallyWorldTeleportController.method_422__VFTyill376m0VGe7_1wos0e2().б(var7.player, var7.level, var1, var3, var5);
         return 1;
      } else {
         return 0;
      }
   }
}

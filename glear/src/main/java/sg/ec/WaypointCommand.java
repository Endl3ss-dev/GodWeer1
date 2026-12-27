package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;

public final class WaypointCommand extends ClientCommand implements MinecraftAccess {
   private static final String Зйр = new String("way");
   private static final String ЗйГ = new String("waypoint");
   private static final String Зйт = new String("wp");
   private static final String ЗйА = new String("add");
   private static final String Зйг = new String("name");
   private static final String ЗйЖ = new String("x");
   private static final String ЗйЭ = new String("y");
   private static final String ЗйЙ = new String("z");
   private static final String ЗйФ = new String("remove");
   private static final String ЗйЮ = new String("name");
   private static final String Зйъ = new String("delete");
   private static final String ЗйЛ = new String("name");
   private static final String ЗйO = new String("list");
   private static final String ЗйТ = new String("clear");
   private static final String ЗйЧ = new String("clearall");
   private static final String Зйв = new String("Список точек пуст");
   private static final String Зйж = new String("Точки:");
   private static final String Зйщ = new String("name");
   private static final String Зй7 = new String("name");
   private static final String Зйl = new String("name");
   private static final String Зйо = new String("x");
   private static final String ЗйЪ = new String("y");
   private static final String Зйй = new String("z");
   private static final String ЗйЯ = new String("name");

   private int listWaypoints() {
      if (MC.player == null) {
         return 0;
      } else if (WaypointManager.getInstance().getWaypoints().isEmpty()) {
         ChatMessages.show(Зйв);
         return 1;
      } else {
         ChatMessages.show(Зйж);

         for (Waypoint waypoint : WaypointManager.getInstance().getWaypoints()) {
            BlockPos position = waypoint.pos();
            long distance = Math.round(MC.player.position().distanceTo(Vec3.atCenterOf(position)));
            ChatMessages.show(waypoint.name() + " — " + position.getX() + " " + position.getY() + " " + position.getZ() + " — " + distance + "м");
         }

         return 1;
      }
   }

   private int clearWaypoints() {
      ChatMessages.show("Удалено точек: " + WaypointManager.getInstance().clear());
      return 1;
   }

   private int addWaypoint(String name, BlockPos position) {
      if (MC.player == null) {
         return 0;
      } else if (!WaypointManager.getInstance().add(name, position)) {
         ChatMessages.show("Точка " + name + " уже существует");
         return 1;
      } else {
         ChatMessages.show("Точка " + name + " добавлена: " + position.getX() + " " + position.getY() + " " + position.getZ());
         return 1;
      }
   }

   private int removeWaypoint(String name) {
      ChatMessages.show(WaypointManager.getInstance().remove(name) ? "Точка " + name + " удалена" : "Точка " + name + " не найдена");
      return 1;
   }

   public WaypointCommand() {
      super(Зйр, ЗйГ, Зйт);
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> builder) {
      ((LiteralArgumentBuilder)builder.executes(var1x -> this.listWaypoints()))
         .then(
            this.literal(ЗйА)
               .then(
                  ((RequiredArgumentBuilder)this.argument(Зйг, StringArgumentType.word())
                        .executes(var1x -> this.addWaypoint(StringArgumentType.getString(var1x, ЗйЯ), MC.player.blockPosition())))
                     .then(
                        this.argument(ЗйЖ, IntegerArgumentType.integer())
                           .then(
                              this.argument(ЗйЭ, IntegerArgumentType.integer())
                                 .then(
                                    this.argument(ЗйЙ, IntegerArgumentType.integer())
                                       .executes(
                                          var1x -> this.addWaypoint(
                                                StringArgumentType.getString(var1x, Зйl),
                                                new BlockPos(
                                                   IntegerArgumentType.getInteger(var1x, Зйо),
                                                   IntegerArgumentType.getInteger(var1x, ЗйЪ),
                                                   IntegerArgumentType.getInteger(var1x, Зйй)
                                                )
                                             )
                                       )
                                 )
                           )
                     )
               )
         )
         .then(
            this.literal(ЗйФ)
               .then(this.argument(ЗйЮ, StringArgumentType.word()).executes(var1x -> this.removeWaypoint(StringArgumentType.getString(var1x, Зй7))))
         )
         .then(
            this.literal(Зйъ)
               .then(this.argument(ЗйЛ, StringArgumentType.word()).executes(var1x -> this.removeWaypoint(StringArgumentType.getString(var1x, Зйщ))))
         )
         .then(this.literal(ЗйO).executes(var1x -> this.listWaypoints()))
         .then(this.literal(ЗйТ).executes(var1x -> this.clearWaypoints()))
         .then(this.literal(ЗйЧ).executes(var1x -> this.clearWaypoints()));
   }
}

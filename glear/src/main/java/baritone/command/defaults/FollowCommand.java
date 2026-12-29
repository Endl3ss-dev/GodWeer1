package baritone.command.defaults;

import baritone.api.IBaritone;
import baritone.api.command.Command;
import baritone.api.command.argument.IArgConsumer;
import baritone.api.command.datatypes.EntityClassById;
import baritone.api.command.datatypes.IDatatypeFor;
import baritone.api.command.datatypes.NearbyPlayer;
import baritone.api.command.exception.CommandErrorMessageException;
import baritone.api.command.exception.CommandException;
import baritone.api.command.helpers.TabCompleteHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class FollowCommand extends Command {
   @Override
   public String getShortDesc() {
      return "Follow entity things";
   }

   @Override
   public List<String> getLongDesc() {
      return Arrays.asList(
         "The follow command tells Baritone to follow certain kinds of entities.",
         "",
         "Usage:",
         "> follow entities - Follows all entities.",
         "> follow entity <entity1> <entity2> <...> - Follow certain entities (for example 'skeleton', 'horse' etc.)",
         "> follow players - Follow players",
         "> follow player <username1> <username2> <...> - Follow certain players"
      );
   }

   @Override
   public void execute(String var1, IArgConsumer var2) throws CommandException {
      var2.requireMin(1);
      ArrayList<Entity> var5 = new ArrayList<>();
      ArrayList<EntityType<?>> var6 = new ArrayList<>();
      FollowCommand.FollowGroup var3;
      if (var2.hasExactlyOne()) {
         this.baritone.getFollowProcess().follow((var3 = var2.getEnum(FollowCommand.FollowGroup.class)).filter);
      } else {
         var2.requireMin(2);
         var3 = null;
         FollowCommand.FollowList var4 = var2.getEnum(FollowCommand.FollowList.class);

         while (var2.hasAny()) {
            Object var7 = var2.getDatatypeFor(var4.datatype);
            if (var7 instanceof EntityType) {
               var6.add((EntityType<?>)var7);
            } else if (var7 != null) {
               var5.add((Entity)var7);
            }
         }

         this.baritone.getFollowProcess().follow(var6.isEmpty() ? var5::contains : var1x -> var6.stream().anyMatch(var1xxx -> var1x.getType().equals(var1xxx)));
      }

      if (var3 != null) {
         this.logDirect(String.format("Following all %s", var3.name().toLowerCase(Locale.US)));
      } else if (var6.isEmpty()) {
         if (var5.isEmpty()) {
            throw new FollowCommand.NoEntitiesException();
         }

         this.logDirect("Following these entities:");
         var5.stream().<String>map(Entity::toString).forEach(this::logDirect);
      } else {
         this.logDirect("Following these types of entities:");
         var6.stream().map(BuiltInRegistries.ENTITY_TYPE::getKey).map(Objects::requireNonNull).<String>map(ResourceLocation::toString).forEach(this::logDirect);
      }
   }

   @Override
   public Stream<String> tabComplete(String var1, IArgConsumer var2) throws CommandException {
      if (var2.hasExactlyOne()) {
         return new TabCompleteHelper().append(FollowCommand.FollowGroup.class).append(FollowCommand.FollowList.class).filterPrefix(var2.getString()).stream();
      } else {
         IDatatypeFor var3;
         try {
            var3 = var2.getEnum(FollowCommand.FollowList.class).datatype;
         } catch (NullPointerException var5) {
            return Stream.empty();
         }

         while (var2.has(2)) {
            if (var2.peekDatatypeOrNull(var3) == null) {
               return Stream.empty();
            }

            var2.get();
         }

         return var2.tabCompleteDatatype(var3);
      }
   }

   public FollowCommand(IBaritone var1) {
      super(var1, "follow");
   }

   @baritone.KeepName
   private static enum FollowGroup {
      ENTITIES(LivingEntity.class::isInstance),
      PLAYERS(Player.class::isInstance);

      final Predicate<Entity> filter;

      private FollowGroup(Predicate<Entity> var3) {
         this.filter = var3;
      }
   }

   @baritone.KeepName
   private static enum FollowList {
      ENTITY(EntityClassById.INSTANCE),
      PLAYER(NearbyPlayer.INSTANCE);

      final IDatatypeFor datatype;

      private FollowList(IDatatypeFor var3) {
         this.datatype = var3;
      }
   }

   public static class NoEntitiesException extends CommandErrorMessageException {
      protected NoEntitiesException() {
         super("No valid entities in range!");
      }
   }
}

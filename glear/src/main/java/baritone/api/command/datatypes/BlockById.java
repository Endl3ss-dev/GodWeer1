package baritone.api.command.datatypes;

import baritone.api.command.exception.CommandException;
import baritone.api.command.helpers.TabCompleteHelper;
import java.util.stream.Stream;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;

public enum BlockById implements IDatatypeFor<Block> {
   INSTANCE;

   public Block get(IDatatypeContext var1) throws CommandException {
      ResourceLocation var2 = ResourceLocation.parse(var1.getConsumer().getString());
      Block sx;
      if ((sx = (Block)BuiltInRegistries.BLOCK.getOptional(var2).orElse(null)) == null) {
         throw new IllegalArgumentException("no block found by that id");
      } else {
         return sx;
      }
   }

   @Override
   public Stream<String> tabComplete(IDatatypeContext var1) throws CommandException {
      String var2 = var1.getConsumer().getString();
      return new TabCompleteHelper()
         .append(BuiltInRegistries.BLOCK.keySet().stream().map(Object::toString))
         .filterPrefixNamespaced(var2)
         .sortAlphabetically()
         .stream();
   }
}

package baritone.api.command.datatypes;

import baritone.api.command.exception.CommandException;
import baritone.api.command.helpers.TabCompleteHelper;
import java.util.stream.Stream;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

public enum ItemById implements IDatatypeFor<Item> {
   INSTANCE;

   public Item get(IDatatypeContext var1) throws CommandException {
      ResourceLocation var2 = ResourceLocation.parse(var1.getConsumer().getString());
      Item sx;
      if ((sx = (Item)BuiltInRegistries.ITEM.getOptional(var2).orElse(null)) == null) {
         throw new IllegalArgumentException("No item found by that id");
      } else {
         return sx;
      }
   }

   @Override
   public Stream<String> tabComplete(IDatatypeContext var1) throws CommandException {
      return new TabCompleteHelper()
         .append(BuiltInRegistries.ITEM.keySet().stream().map(ResourceLocation::toString))
         .filterPrefixNamespaced(var1.getConsumer().getString())
         .sortAlphabetically()
         .stream();
   }
}

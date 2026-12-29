package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.fabricmc.fabric.impl.tag.convention.v2.TagRegistration;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ScriptItemTags {
   @ScriptMemberName("getVanillaTag")
   public TagKey<Item> getVanillaTag(String path) {
      return TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace(path));
   }

   @ScriptMemberName("getFabricTag")
   public TagKey<Item> getFabricTag(String path) {
      return TagRegistration.ITEM_TAG.registerC(path);
   }
}

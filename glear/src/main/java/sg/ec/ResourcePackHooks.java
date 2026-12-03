package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.metadata.MetadataSectionType;
import net.minecraft.server.packs.metadata.pack.PackFormat;

public final class ResourcePackHooks {
   public static PackResources wrapResources(PackResources resources) {
      return ResourcePackMetadataHooks.wrapResources(resources);
   }

   public static Object readOptionalMetadata(PackResources resources, MetadataSectionType<?> sectionType, Operation<Object> original) {
      return ResourcePackMetadataHooks.readOptionalMetadata(resources, sectionType, original);
   }

   public static Object readCompatiblePackMetadata(
      PackResources resources, MetadataSectionType<?> sectionType, Operation<Object> original, PackLocationInfo location, PackFormat currentFormat
   ) {
      PackFormatCompatibility.setEnabled(LegacyResourcePackCompatibility.isEnabled());
      return ResourcePackMetadataHooks.readCompatiblePackMetadata(resources, sectionType, original, location, currentFormat);
   }

   private ResourcePackHooks() {
   }

   public static Object readOverlayMetadata(PackResources resources, MetadataSectionType<?> sectionType, Operation<Object> original) {
      return ResourcePackMetadataHooks.readOverlayMetadata(resources, sectionType, original);
   }
}

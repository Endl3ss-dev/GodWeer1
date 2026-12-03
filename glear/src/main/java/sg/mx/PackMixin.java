package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.metadata.MetadataSectionType;
import net.minecraft.server.packs.metadata.pack.PackFormat;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.Pack.ResourcesSupplier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import sg.ec.ResourcePackHooks;

@Mixin({Pack.class})
public abstract class PackMixin {
   @ModifyReturnValue(
      method = {"open"},
      at = {@At("RETURN")}
   )
   private PackResources wrapForLegacyPaths(PackResources resources) {
      return ResourcePackHooks.wrapResources(resources);
   }

   @WrapOperation(
      method = {"readPackMetadata"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/server/packs/PackResources;getMetadataSection(Lnet/minecraft/server/packs/metadata/MetadataSectionType;)Ljava/lang/Object;",
         ordinal = 0
      )}
   )
   private static Object patchPackMetadata(
      PackResources resources,
      MetadataSectionType<?> sectionType,
      Operation<Object> original,
      PackLocationInfo location,
      ResourcesSupplier resourcesSupplier,
      PackFormat currentFormat,
      PackType packType
   ) {
      return ResourcePackHooks.readCompatiblePackMetadata(resources, sectionType, original, location, currentFormat);
   }

   @WrapOperation(
      method = {"readPackMetadata"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/server/packs/PackResources;getMetadataSection(Lnet/minecraft/server/packs/metadata/MetadataSectionType;)Ljava/lang/Object;",
         ordinal = 2
      )}
   )
   private static Object patchFeatureFlagsMetadata(
      PackResources resources,
      MetadataSectionType<?> sectionType,
      Operation<Object> original,
      PackLocationInfo location,
      ResourcesSupplier resourcesSupplier,
      PackFormat currentFormat,
      PackType packType
   ) {
      return ResourcePackHooks.readOptionalMetadata(resources, sectionType, original);
   }

   @WrapOperation(
      method = {"readPackMetadata"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/server/packs/PackResources;getMetadataSection(Lnet/minecraft/server/packs/metadata/MetadataSectionType;)Ljava/lang/Object;",
         ordinal = 3
      )}
   )
   private static Object patchOverlayMetadata(
      PackResources resources,
      MetadataSectionType<?> sectionType,
      Operation<Object> original,
      PackLocationInfo location,
      ResourcesSupplier resourcesSupplier,
      PackFormat currentFormat,
      PackType packType
   ) {
      return ResourcePackHooks.readOverlayMetadata(resources, sectionType, original);
   }
}

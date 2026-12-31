package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.serialization.JsonOps;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.metadata.MetadataSectionType;
import net.minecraft.server.packs.metadata.pack.PackFormat;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;
import net.minecraft.server.packs.resources.IoSupplier;

public final class ResourcePackMetadataHooks {
   private static final String METADATA_FILE = "pack.mcmeta";
   private static final String Зщ = null;
   private static final String З7 = null;
   private static final String Зl = null;
   private static final String Зо = null;
   private static final String DESCRIPTION_METADATA_FILE = new String("pack.mcmeta");
   private static final String PACK_SECTION = new String("pack");
   private static final String DESCRIPTION_MEMBER = new String("description");
   private static final String FALLBACK_METADATA_FILE = new String("pack.mcmeta");
   private static final String MISSING_METADATA_TEXT = new String("<missing pack.mcmeta>");

   private static String readMetadataText(PackResources resources) {
      IoSupplier metadataSupplier = resources.getRootResource(new String[]{FALLBACK_METADATA_FILE});
      if (metadataSupplier == null) {
         return MISSING_METADATA_TEXT;
      } else {
         try {
            String var3;
            try (InputStream stream = (InputStream)metadataSupplier.get()) {
               var3 = new String(stream.readAllBytes(), StandardCharsets.UTF_8);
            }

            return var3;
         } catch (Exception var7) {
            return "<unreadable: " + var7 + ">";
         }
      }
   }

   public static PackResources wrapResources(PackResources resources) {
      return (PackResources)(resources != null && !(resources instanceof LegacyTexturePackResources) ? new LegacyTexturePackResources(resources) : resources);
   }

   public static Object readOverlayMetadata(PackResources resources, MetadataSectionType<?> sectionType, Operation<Object> original) {
      try {
         return original.call(new Object[]{resources, sectionType});
      } catch (Exception var4) {
         return OverlayMetadataParser.parse(readMetadataText(resources));
      }
   }

   public static Object readCompatiblePackMetadata(
      PackResources resources, MetadataSectionType<?> sectionType, Operation<Object> original, PackLocationInfo location, PackFormat currentFormat
   ) {
      try {
         PackMetadataSection metadata = (PackMetadataSection)original.call(new Object[]{resources, sectionType});
         if (metadata != null) {
            return PackFormatCompatibility.extendMetadata(metadata, currentFormat);
         }
      } catch (Exception var6) {
      }

      return PackFormatCompatibility.createFallbackMetadata(currentFormat, readDescription(resources, location));
   }

   private ResourcePackMetadataHooks() {
   }

   public static Object readOptionalMetadata(PackResources resources, MetadataSectionType<?> sectionType, Operation<Object> original) {
      try {
         return original.call(new Object[]{resources, sectionType});
      } catch (Exception var4) {
         return null;
      }
   }

   private static Component readDescription(PackResources resources, PackLocationInfo location) {
      IoSupplier metadataSupplier = resources.getRootResource(new String[]{DESCRIPTION_METADATA_FILE});
      if (metadataSupplier == null) {
         return location.title();
      } else {
         try {
            Component var7;
            try (InputStream stream = (InputStream)metadataSupplier.get()) {
               JsonElement root = JsonParser.parseString(new String(stream.readAllBytes(), StandardCharsets.UTF_8));
               JsonObject packSection = root.getAsJsonObject().getAsJsonObject(PACK_SECTION);
               JsonElement description = packSection == null ? null : packSection.get(DESCRIPTION_MEMBER);
               var7 = description == null
                  ? location.title()
                  : ComponentSerialization.CODEC.parse(JsonOps.INSTANCE, description).result().orElse(location.title());
            }

            return var7;
         } catch (Exception var10) {
            return location.title();
         }
      }
   }
}

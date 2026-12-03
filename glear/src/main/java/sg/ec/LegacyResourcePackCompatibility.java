package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.metadata.pack.PackFormat;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;
import net.minecraft.util.InclusiveRange;
import org.slf4j.LoggerFactory;

public final class LegacyResourcePackCompatibility {
   public static final int LEGACY_PACK_FORMAT = 6;
   private static final String UTILITY_CONSTRUCTOR_MESSAGE = new String("This is a utility class and cannot be instantiated");
   private static final String INVALID_METADATA_LOGGER = new String("Dimasik/ResourcePacks");
   private static final String INVALID_METADATA_MESSAGE = new String("Failed to read metadata for {}, generated legacy 1.16.5 compatibility metadata");
   private static final String MISSING_METADATA_LOGGER = new String("Dimasik/ResourcePacks");
   private static final String MISSING_METADATA_MESSAGE = new String("Missing pack metadata for {}, generated legacy 1.16.5 compatibility metadata");
   private static final String FALLBACK_DESCRIPTION = new String("Legacy resource pack metadata");
   private static final String EXTENDED_PACK_LOGGER = new String("Dimasik/ResourcePacks");
   private static final String EXTENDED_PACK_MESSAGE = new String("Enabled 1.16.5 resource pack compatibility for {}");
   private static final Set<String> loggedExtendedPacks = ConcurrentHashMap.newKeySet();
   private static final Set<String> loggedMissingMetadataPacks = ConcurrentHashMap.newKeySet();
   private static final Set<String> loggedInvalidMetadataPacks = ConcurrentHashMap.newKeySet();
   private static volatile boolean enabled = true;

   public static PackMetadataSection extendMetadata(PackMetadataSection metadata, int currentFormat, String packName) {
      if (!enabled) {
         return metadata;
      } else if (metadata == null) {
         return createFallbackMetadata(currentFormat, packName);
      } else {
         InclusiveRange supportedFormats = metadata.supportedFormats();
         int minFormat = ((PackFormat)supportedFormats.minInclusive()).major();
         InclusiveRange integerFormats = new InclusiveRange(minFormat, ((PackFormat)supportedFormats.maxInclusive()).major());
         InclusiveRange extendedFormats = extendSupportedFormats(integerFormats, currentFormat, packName);
         if (extendedFormats.equals(integerFormats)) {
            return metadata;
         } else {
            InclusiveRange packFormats = new InclusiveRange(
               PackFormat.of((Integer)extendedFormats.minInclusive()), PackFormat.of((Integer)extendedFormats.maxInclusive())
            );
            return new PackMetadataSection(metadata.description(), packFormats);
         }
      }
   }

   private static PackMetadataSection createFallbackMetadata(int currentFormat, String packName, boolean logMissing) {
      if (packName != null && loggedMissingMetadataPacks.add(packName) && logMissing) {
         LoggerFactory.getLogger(MISSING_METADATA_LOGGER).warn(MISSING_METADATA_MESSAGE, packName);
      }

      int maxFormat = Math.max(currentFormat, 6);
      InclusiveRange supportedFormats = new InclusiveRange(PackFormat.of(6), PackFormat.of(maxFormat));
      return new PackMetadataSection(Component.literal(FALLBACK_DESCRIPTION), supportedFormats);
   }

   public static void setEnabled(boolean compatibilityEnabled) {
      enabled = compatibilityEnabled;
   }

   private LegacyResourcePackCompatibility() {
      throw new UnsupportedOperationException(UTILITY_CONSTRUCTOR_MESSAGE);
   }

   public static PackMetadataSection createFallbackMetadata(int currentFormat, String packName) {
      return createFallbackMetadata(currentFormat, packName, true);
   }

   public static boolean isLegacyRange(InclusiveRange<Integer> supportedFormats) {
      return (Integer)supportedFormats.minInclusive() <= 6 && (Integer)supportedFormats.maxInclusive() <= 6;
   }

   public static InclusiveRange<Integer> extendSupportedFormats(InclusiveRange<Integer> supportedFormats, int currentFormat, String packName) {
      if (enabled && supportedFormats != null && isLegacyRange(supportedFormats) && currentFormat > (Integer)supportedFormats.maxInclusive()) {
         if (packName != null && loggedExtendedPacks.add(packName)) {
            LoggerFactory.getLogger(EXTENDED_PACK_LOGGER).info(EXTENDED_PACK_MESSAGE, packName);
         }

         return new InclusiveRange((Integer)supportedFormats.minInclusive(), currentFormat);
      } else {
         return supportedFormats;
      }
   }

   public static PackMetadataSection createFallbackMetadata(int currentFormat, String packName, Exception failure) {
      if (packName != null && loggedInvalidMetadataPacks.add(packName)) {
         LoggerFactory.getLogger(INVALID_METADATA_LOGGER).warn(INVALID_METADATA_MESSAGE, packName, failure);
      }

      return createFallbackMetadata(currentFormat, packName, false);
   }

   public static boolean isEnabled() {
      return enabled;
   }
}

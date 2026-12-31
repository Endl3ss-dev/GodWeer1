package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.metadata.pack.PackFormat;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;
import net.minecraft.util.InclusiveRange;

public final class PackFormatCompatibility {
   public static final int LEGACY_PACK_FORMAT = 6;
   private static final String UTILITY_CONSTRUCTOR_MESSAGE = new String("This is a utility class and cannot be instantiated");
   private static final String Ь = null;
   private static volatile boolean enabled = true;

   public static void setEnabled(boolean compatibilityEnabled) {
      enabled = compatibilityEnabled;
   }

   public static PackMetadataSection createFallbackMetadata(PackFormat currentFormat, Component description) {
      PackFormat legacyFormat = PackFormat.of(6);
      PackFormat maxFormat = currentFormat.compareTo(legacyFormat) < 0 ? legacyFormat : currentFormat;
      return new PackMetadataSection(description, new InclusiveRange(legacyFormat, maxFormat));
   }

   private PackFormatCompatibility() {
      throw new UnsupportedOperationException(UTILITY_CONSTRUCTOR_MESSAGE);
   }

   public static InclusiveRange<PackFormat> extendSupportedFormats(InclusiveRange<PackFormat> supportedFormats, PackFormat currentFormat) {
      return enabled
            && ((PackFormat)supportedFormats.minInclusive()).compareTo(currentFormat) <= 0
            && ((PackFormat)supportedFormats.maxInclusive()).compareTo(currentFormat) < 0
         ? new InclusiveRange((PackFormat)supportedFormats.minInclusive(), currentFormat)
         : supportedFormats;
   }

   public static boolean isEnabled() {
      return enabled;
   }

   public static PackMetadataSection extendMetadata(PackMetadataSection metadata, PackFormat currentFormat) {
      InclusiveRange supportedFormats = metadata.supportedFormats();
      InclusiveRange extendedFormats = extendSupportedFormats(supportedFormats, currentFormat);
      return extendedFormats.equals(supportedFormats) ? metadata : new PackMetadataSection(metadata.description(), extendedFormats);
   }
}

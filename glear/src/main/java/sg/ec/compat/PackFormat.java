package sg.ec.compat;

import net.minecraft.server.packs.PackType;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 net.minecraft.server.packs.metadata.pack.PackFormat
 * (в 1.21.4 формат пака — голый int в PackMetadataSection.packFormat()).
 */
public record PackFormat(int major, int minor) implements Comparable<PackFormat> {
   public PackFormat(int major) {
      this(major, 0);
   }

   public static PackFormat of(int major) {
      return new PackFormat(major, 0);
   }

   public static PackFormat of(int major, int minor) {
      return new PackFormat(major, minor);
   }

   /** Последний формат без минорной части для целевой версии (1.21.4: ресурсы — 46). */
   public static PackFormat lastPreMinorVersion(PackType packType) {
      return new PackFormat(packType == PackType.CLIENT_RESOURCES ? 46 : 15, 0);
   }

   @Override
   public int compareTo(PackFormat other) {
      int byMajor = Integer.compare(this.major, other.major);
      return byMajor != 0 ? byMajor : Integer.compare(this.minor, other.minor);
   }

   @Override
   public String toString() {
      return this.minor == 0 ? Integer.toString(this.major) : this.major + "." + this.minor;
   }
}

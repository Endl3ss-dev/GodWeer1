package baritone.utils.schematic.format.defaults;

import baritone.api.schematic.CompositeSchematic;
import baritone.api.schematic.IStaticSchematic;
import baritone.utils.schematic.StaticSchematic;
import java.util.Collection;
import java.util.Collections;
import java.util.Optional;
import net.minecraft.core.Vec3i;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import org.apache.commons.lang3.Validate;
import sg.ec.UnknownNullability;

public final class LitematicaSchematic extends CompositeSchematic implements IStaticSchematic {
   private static int getMinOfSchematic(CompoundTag var0, String var1) {
      int var2 = Integer.MAX_VALUE;

      for (CompoundTag sx : getRegions(var0)) {
         var2 = Math.min(var2, getMinOfSubregion(sx, var1));
      }

      return var2;
   }

   private static long getVolume(CompoundTag var0) {
      CompoundTag var1 = var0.getCompound("Size").orElse(new CompoundTag());
      return (long)Math.abs(var1.getInt("x").orElse(0) * var1.getInt("y").orElse(0) * var1.getInt("z").orElse(0));
   }

   private static BlockState[] getBlockList(ListTag var0) {
      BlockState[] var1 = new BlockState[var0.size()];

      for (int sx = 0; sx < var0.size(); sx++) {
         CompoundTag sxx = (CompoundTag)var0.get(sx);
         ResourceLocation sxxx = ResourceLocation.tryParse(sxx.getString("Name").orElse(""));
         Block sxxxx = sxxx == null ? Blocks.AIR : BuiltInRegistries.BLOCK.get(sxxx).<Block>map(Reference::value).orElse(Blocks.AIR);
         CompoundTag sxxxxx = sxx.getCompound("Properties").orElse(new CompoundTag());
         var1[sx] = getBlockState(sxxxx, sxxxxx);
      }

      return var1;
   }

   private void fillInSchematic(CompoundTag var1) {
      Vec3i var2 = new Vec3i(getMinOfSchematic(var1, "x"), getMinOfSchematic(var1, "y"), getMinOfSchematic(var1, "z"));

      for (CompoundTag sx : getRegions(var1)) {
         ListTag sxx = sx.getListOrEmpty("BlockStatePalette");
         BlockState[] sxxx = getBlockList(sxx);
         int sxxxx = getBitsPerBlock(sxx.size());
         long sxxxxx = getVolume(sx);
         long[] sxxxxxx = sx.getLongArray("BlockStates").orElse(new long[0]);
         LitematicaSchematic.LitematicaBitArray sxxxxxxx = new LitematicaSchematic.LitematicaBitArray(sxxxx, sxxxxx, sxxxxxx);
         this.writeSubregionIntoSchematic(sx, var2, sxxx, sxxxxxxx);
      }
   }

   private static <T extends Comparable<T>> BlockState setPropertyValue(BlockState var0, Property<T> var1, String var2) {
      Optional<T> var3 = var1.getValue(var2);
      if (var3.isPresent()) {
         return (BlockState)var0.setValue(var1, var3.get());
      } else {
         throw new IllegalArgumentException("Invalid value for property " + var1);
      }
   }

   private static int getMinOfSubregion(CompoundTag var0, String var1) {
      int var2 = var0.getCompound("Position").flatMap(var1xx -> var1xx.getInt(var1)).orElse(0);
      int sx = var0.getCompound("Size").flatMap(var1xx -> var1xx.getInt(var1)).orElse(0);
      return Math.min(var2, var2 + sx + 1);
   }

   private void writeSubregionIntoSchematic(CompoundTag var1, Vec3i var2, BlockState[] var3, LitematicaSchematic.LitematicaBitArray var4) {
      int var5 = getMinOfSubregion(var1, "x") - var2.getX();
      int sx = getMinOfSubregion(var1, "y") - var2.getY();
      int sxx = getMinOfSubregion(var1, "z") - var2.getZ();
      CompoundTag sxxx = var1.getCompound("Size").orElse(new CompoundTag());
      int sxxxx = Math.abs(sxxx.getInt("x").orElse(0));
      int sxxxxx = Math.abs(sxxx.getInt("y").orElse(0));
      int sxxxxxx = Math.abs(sxxx.getInt("z").orElse(0));
      BlockState[][][] sxxxxxxx = new BlockState[sxxxx][sxxxxxx][sxxxxx];
      int sxxxxxxxx = 0;

      for (int sxxxxxxxxx = 0; sxxxxxxxxx < sxxxxx; sxxxxxxxxx++) {
         for (int sxxxxxxxxxx = 0; sxxxxxxxxxx < sxxxxxx; sxxxxxxxxxx++) {
            for (int sxxxxxxxxxxx = 0; sxxxxxxxxxxx < sxxxx; sxxxxxxxxxxx++) {
               sxxxxxxx[sxxxxxxxxxxx][sxxxxxxxxxx][sxxxxxxxxx] = var3[var4.getAt((long)sxxxxxxxx)];
               sxxxxxxxx++;
            }
         }
      }

      this.put(new StaticSchematic(sxxxxxxx), var5, sx, sxx);
   }

   private static BlockState getBlockState(Block var0, CompoundTag var1) {
      BlockState var2 = var0.defaultBlockState();

      for (String sx : var1.keySet()) {
         Property sxx = var0.getStateDefinition().getProperty(sx);
         String sxxx = (String)var1.getString(sx).orElse(null);
         if (sxx != null) {
            var2 = setPropertyValue(var2, sxx, sxxx);
         }
      }

      return var2;
   }

   @Override
   public BlockState getDirect(int var1, int var2, int var3) {
      return this.desiredState(var1, var2, var3, null, Collections.emptyList());
   }

   private static int getBitsPerBlock(int var0) {
      return (int)Math.max(2.0, Math.ceil(Math.log((double)var0) / Math.log(2.0)));
   }

   private static CompoundTag[] getRegions(CompoundTag var0) {
      return var0.getCompound("Regions")
         .map(CompoundTag::values)
         .map(var0x -> var0x.stream().filter(var0xx -> var0xx instanceof CompoundTag).map(CompoundTag.class::cast).toArray(CompoundTag[]::new))
         .orElse(new CompoundTag[0]);
   }

   public LitematicaSchematic(CompoundTag var1) {
      super(0, 0, 0);
      this.fillInSchematic(var1);
   }

   private static class LitematicaBitArray {
      private final long[] longArray;
      private final int bitsPerEntry;
      private final long maxEntryValue;
      private final long arraySize;

      public static long roundUp(long var0, long var2) {
         int var4 = 1;
         if (var2 == 0L) {
            return 0L;
         } else if (var0 == 0L) {
            return var2;
         } else {
            if (var0 < 0L) {
               var4 = -1;
            }

            long sx = var0 % (var2 * (long)var4);
            return sx == 0L ? var0 : var0 + var2 * (long)var4 - sx;
         }
      }

      public long size() {
         return this.arraySize;
      }

      public LitematicaBitArray(int var1, long var2, @UnknownNullability long[] var4) {
         Validate.inclusiveBetween(1L, 32L, (long)var1);
         this.arraySize = var2;
         this.bitsPerEntry = var1;
         this.maxEntryValue = (1L << var1) - 1L;
         if (var4 != null) {
            this.longArray = var4;
         } else {
            this.longArray = new long[(int)(roundUp(var2 * (long)var1, 64L) / 64L)];
         }
      }

      public int getAt(long var1) {
         Validate.inclusiveBetween(0L, this.arraySize - 1L, var1);
         long var3 = var1 * (long)this.bitsPerEntry;
         int sx = (int)(var3 >> 6);
         int sxx = (int)((var1 + 1L) * (long)this.bitsPerEntry - 1L >> 6);
         int sxxx = (int)(var3 & 63L);
         if (sx == sxx) {
            return (int)(this.longArray[sx] >>> sxxx & this.maxEntryValue);
         } else {
            int sxxxx = 64 - sxxx;
            return (int)((this.longArray[sx] >>> sxxx | this.longArray[sxx] << sxxxx) & this.maxEntryValue);
         }
      }
   }
}

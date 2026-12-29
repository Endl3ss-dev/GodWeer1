package baritone.utils.schematic.format.defaults;

import baritone.utils.schematic.StaticSchematic;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.datafix.fixes.ItemIdFix;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public final class MCEditSchematic extends StaticSchematic {
   public MCEditSchematic(CompoundTag var1) {
      String var2 = (String)var1.getString("Materials").orElseThrow();
      if (!var2.equals("Alpha")) {
         throw new IllegalStateException("bad schematic " + var2);
      } else {
         this.x = var1.getInt("Width").orElse(0);
         this.y = var1.getInt("Height").orElse(0);
         this.z = var1.getInt("Length").orElse(0);
         byte[] sx = (byte[])var1.getByteArray("Blocks").orElseThrow();
         byte[] sxx = null;
         if (var1.contains("AddBlocks")) {
            byte[] sxxx = (byte[])var1.getByteArray("AddBlocks").orElseThrow();
            sxx = new byte[sxxx.length * 2];

            for (int sxxxx = 0; sxxxx < sxxx.length; sxxxx++) {
               sxx[sxxxx * 2 + 0] = (byte)(sxxx[sxxxx] >> 4 & 15);
               sxx[sxxxx * 2 + 1] = (byte)(sxxx[sxxxx] >> 0 & 15);
            }
         }

         this.states = new BlockState[this.x][this.z][this.y];

         for (int sxxx = 0; sxxx < this.y; sxxx++) {
            for (int sxxxx = 0; sxxxx < this.z; sxxxx++) {
               for (int sxxxxx = 0; sxxxxx < this.x; sxxxxx++) {
                  int sxxxxxx = (sxxx * this.z + sxxxx) * this.x + sxxxxx;
                  int sxxxxxxx = sx[sxxxxxx] & 255;
                  if (sxx != null) {
                     sxxxxxxx |= sxx[sxxxxxx] << 8;
                  }

                  ResourceLocation sxxxxxxxx = ResourceLocation.tryParse(ItemIdFix.getItem(sxxxxxxx));
                  Block sxxxxxxxxx = sxxxxxxxx == null ? Blocks.AIR : BuiltInRegistries.BLOCK.get(sxxxxxxxx).<Block>map(Reference::value).orElse(Blocks.AIR);
                  this.states[sxxxxx][sxxxx][sxxx] = sxxxxxxxxx.defaultBlockState();
               }
            }
         }
      }
   }
}

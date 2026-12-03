package baritone.process.elytra;

import baritone.api.utils.BetterBlockPos;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import net.minecraft.world.phys.Vec3;

public final class NetherPath extends AbstractList<BetterBlockPos> {
   private static final NetherPath EMPTY_PATH = new NetherPath(Collections.emptyList());
   private final List<BetterBlockPos> backing;

   public static NetherPath emptyPath() {
      return EMPTY_PATH;
   }

   public Vec3 getVec(int var1) {
      BetterBlockPos var2 = this.get(var1);
      return new Vec3((double)var2.x, (double)var2.y, (double)var2.z);
   }

   public BetterBlockPos getLast() {
      return this.isEmpty() ? null : this.backing.get(this.backing.size() - 1);
   }

   public BetterBlockPos get(int var1) {
      return this.backing.get(var1);
   }

   @Override
   public int size() {
      return this.backing.size();
   }

   NetherPath(List<BetterBlockPos> var1) {
      this.backing = var1;
   }
}

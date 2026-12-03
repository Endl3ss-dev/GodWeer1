package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.BlockPos;

public final class NoClipBlockOverrides {
   public static final Set<BlockPos> POSITIONS = ConcurrentHashMap.newKeySet();

   public static boolean contains(BlockPos position) {
      return position != null && POSITIONS.contains(position);
   }

   private NoClipBlockOverrides() {
   }
}

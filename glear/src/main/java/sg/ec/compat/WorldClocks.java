package sg.ec.compat;

import net.minecraft.core.Holder;

/** Порт 1.21.4: в 1.21.4 WorldClocks отсутствует; OVERWORLD — standalone Holder, как требует ClientClockManagerMixin. */
public final class WorldClocks {
   public static final Holder<WorldClock> OVERWORLD = new Holder.Direct<>(new WorldClock());

   private WorldClocks() {
   }
}

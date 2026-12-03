package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public final class HitMarkerState {
   public final Vec3 position;
   public final long createdAtMillis;
   public final long lifetimeMillis;
   public final boolean critical;
   public final float initialHealth;
   public final int entityId;
   public float damage;
   public boolean damageResolved;

   public HitMarkerState(Vec3 position, long createdAtMillis, long lifetimeMillis, boolean critical, float initialHealth, int entityId) {
      this.position = position;
      this.createdAtMillis = createdAtMillis;
      this.lifetimeMillis = lifetimeMillis;
      this.critical = critical;
      this.initialHealth = initialHealth;
      this.entityId = entityId;
   }

   public boolean isExpired(long nowMillis) {
      return nowMillis - this.createdAtMillis > this.lifetimeMillis;
   }

   public float progress(long nowMillis) {
      return Mth.clamp((float)(nowMillis - this.createdAtMillis) / (float)this.lifetimeMillis, 0.0F, 1.0F);
   }
}

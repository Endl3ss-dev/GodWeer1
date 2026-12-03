package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Objects;
import net.minecraft.world.item.Item;
import net.minecraft.world.phys.Vec3;

public final class TimedItemMarker {
   private final Item item;
   private final Vec3 position;
   private final String worldPath;
   private final int anarchy;
   private final double expiresAtMillis;

   @Override
   public String toString() {
      return this.getClass().getSimpleName()
         + "[item="
         + this.item
         + ", vec="
         + this.position
         + ", world="
         + this.worldPath
         + ", anarchy="
         + this.anarchy
         + ", time="
         + this.expiresAtMillis
         + "]";
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.item, this.position, this.worldPath, this.anarchy, this.expiresAtMillis);
   }

   @Override
   public boolean equals(Object other) {
      if (this == other) {
         return true;
      } else {
         return other instanceof TimedItemMarker marker
            ? this.anarchy == marker.anarchy
               && Double.compare(this.expiresAtMillis, marker.expiresAtMillis) == 0
               && Objects.equals(this.item, marker.item)
               && Objects.equals(this.position, marker.position)
               && Objects.equals(this.worldPath, marker.worldPath)
            : false;
      }
   }

   public double getExpiresAtMillis() {
      return this.expiresAtMillis;
   }

   public TimedItemMarker(Item item, Vec3 position, String worldPath, int anarchy, double expiresAtMillis) {
      this.item = item;
      this.position = position;
      this.worldPath = worldPath;
      this.anarchy = anarchy;
      this.expiresAtMillis = expiresAtMillis;
   }

   public int getAnarchy() {
      return this.anarchy;
   }

   public Vec3 getPosition() {
      return this.position;
   }

   public Item getItem() {
      return this.item;
   }

   public String getWorldPath() {
      return this.worldPath;
   }
}

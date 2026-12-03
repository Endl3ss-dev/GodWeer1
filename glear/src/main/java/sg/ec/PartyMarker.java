package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.UUID;

public record PartyMarker(
   UUID id,
   String name,
   String server,
   String dimension,
   double x,
   double y,
   double z,
   int remainingMillis,
   UUID entityUuid,
   String entityType,
   String entityName
) {
   public static final int MAX_LIFETIME_MILLIS = 180000;

   public PartyMarker(UUID id, String name, String server, String dimension, double x, double y, double z, int remainingMillis) {
      this(id, name, server, dimension, x, y, z, remainingMillis, null, null, null);
   }

   public PartyMarker remaining(int remainingMillis) {
      return new PartyMarker(
         this.id, this.name, this.server, this.dimension, this.x, this.y, this.z, remainingMillis, this.entityUuid, this.entityType, this.entityName
      );
   }

   public PartyMarker position(double x, double y, double z) {
      return new PartyMarker(this.id, this.name, this.server, this.dimension, x, y, z, this.remainingMillis, this.entityUuid, this.entityType, this.entityName);
   }

   public boolean valid() {
      return this.id != null
         && this.name != null
         && !this.name.isBlank()
         && this.name.length() <= 32
         && this.name.codePoints().noneMatch(var0 -> Character.isISOControl(var0) || var0 == 167)
         && this.server != null
         && !this.server.isBlank()
         && this.server.length() <= 255
         && this.dimension != null
         && !this.dimension.isBlank()
         && this.dimension.length() <= 128
         && Double.isFinite(this.x)
         && Double.isFinite(this.y)
         && Double.isFinite(this.z)
         && Math.abs(this.x) <= 3.0E7
         && Math.abs(this.y) <= 3.0E7
         && Math.abs(this.z) <= 3.0E7
         && this.remainingMillis > 0
         && this.remainingMillis <= 180000
         && (
            this.entityUuid == null
               ? this.entityType == null && this.entityName == null
               : this.entityType != null
                  && this.entityType.length() <= 128
                  && this.entityType.matches("[a-z0-9_.-]+:[a-z0-9_./-]+")
                  && this.entityName != null
                  && !this.entityName.isBlank()
                  && this.entityName.length() <= 64
                  && this.entityName.codePoints().noneMatch(Character::isISOControl)
         );
   }
}

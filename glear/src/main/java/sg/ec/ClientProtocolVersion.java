package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.viaversion.viafabricplus.ViaFabricPlus;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;

public final class ClientProtocolVersion {
   private static final String UTILITY_CONSTRUCTOR_MESSAGE = new String("This is a utility class and cannot be instantiated");

   public static ProtocolVersion getTargetVersion() {
      return DimasikClient.getInstance().getManagers().getOptionalMods().isViaFabricPlusLoaded() ? ViaFabricPlus.getImpl().getTargetVersion() : null;
   }

   private ClientProtocolVersion() {
      throw new UnsupportedOperationException(UTILITY_CONSTRUCTOR_MESSAGE);
   }
}

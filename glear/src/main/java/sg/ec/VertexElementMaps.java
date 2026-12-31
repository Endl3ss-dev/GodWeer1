package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.VertexFormatElement;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.Map;

public final class VertexElementMaps {
   public static Map<String, VertexFormatElement> asFastMap(Map<String, VertexFormatElement> elements) {
      return (Map<String, VertexFormatElement>)(elements instanceof Object2ObjectOpenHashMap ? elements : new Object2ObjectOpenHashMap(elements));
   }

   private VertexElementMaps() {
   }
}

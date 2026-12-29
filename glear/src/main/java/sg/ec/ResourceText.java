package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;

public final class ResourceText {
   private static final String аO衣 = new String("\n");
   private static final String аOХ = new String("This is a utility class and cannot be instantiated");
   private static final String аO1 = new String("dimasik");
   private static final String аOн = new String("fonts/icons.json");
   private static final ResourceLocation ICONS_JSON = ResourceLocation.fromNamespaceAndPath(аO1, аOн);
   private static final Gson GSON = new Gson();

   private static InputStream openBundled(ResourceLocation id) throws IOException {
      String var1 = "/assets/" + id.getNamespace() + "/" + id.getPath();
      InputStream sx = ResourceText.class.getResourceAsStream(var1);
      if (sx == null) {
         throw new IOException(var1);
      } else {
         return sx;
      }
   }

   private static InputStream open(ResourceLocation id) throws IOException {
      if (id.equals(ICONS_JSON)) {
         return openBundled(id);
      } else {
         ResourceManager var1 = Minecraft.getInstance().getResourceManager();
         return var1.getResource(id).isPresent() ? var1.open(id) : openBundled(id);
      }
   }

   public static String readString(ResourceLocation id) {
      return readString(id, аO衣);
   }

   public static String readString(ResourceLocation id, String separator) {
      try {
         String var4;
         try (
            InputStream var2 = open(id);
            BufferedReader var3 = new BufferedReader(new InputStreamReader(var2, StandardCharsets.UTF_8));
         ) {
            var4 = var3.lines().collect(Collectors.joining(separator));
         }

         return var4;
      } catch (IOException var101) {
         throw new RuntimeException(var101);
      }
   }

   public static JsonObject readJson(ResourceLocation id) {
      return JsonParser.parseString(readString(id)).getAsJsonObject();
   }

   private ResourceText() {
      throw new UnsupportedOperationException(аOХ);
   }

   public static <T> T readJson(ResourceLocation id, Class<T> type) {
      return (T)GSON.fromJson(readString(id), type);
   }
}

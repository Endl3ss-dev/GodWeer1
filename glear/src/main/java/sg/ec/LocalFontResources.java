package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.Comparator;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Stream;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class LocalFontResources {
   private static final String FONTS_DIRECTORY = new String("dimasik/fonts");
   private static final String OPENTYPE_SIGNATURE = new String("OTTO");
   private static final String APPLE_TRUETYPE_SIGNATURE = new String("true");
   private static final String COLLECTION_SIGNATURE = new String("ttcf");
   private static final String INVALID_FILE_MESSAGE = new String("Ignoring invalid CustomFont file: {}");
   private static final String UNREADABLE_FILE_MESSAGE = new String("Cannot read CustomFont file: {}");
   private static final String LOCAL_FONT_NAMESPACE = new String("dimasik");
   private static final String FILE_NAME_DIGEST = new String("SHA-256");
   private static final String FILE_LOOKUP_NAMESPACE = new String("dimasik");
   private static final String SCAN_FAILURE_MESSAGE = new String("Cannot scan CustomFont folder");
   private static final String DEFINITION_NAMESPACE = new String("dimasik");
   private static final String PROVIDER_TYPE_KEY = new String("type");
   private static final String TRUETYPE_PROVIDER_TYPE = new String("ttf");
   private static final String PROVIDER_FILE_KEY = new String("file");
   private static final String PROVIDER_SIZE_KEY = new String("size");
   private static final String PROVIDER_OVERSAMPLE_KEY = new String("oversample");
   private static final String PROVIDER_SHIFT_KEY = new String("shift");
   private static final String FALLBACK_TYPE_KEY = new String("type");
   private static final String REFERENCE_PROVIDER_TYPE = new String("reference");
   private static final String FALLBACK_ID_KEY = new String("id");
   private static final String FALLBACK_FONT_ID = new String("minecraft:default");
   private static final String PROVIDERS_KEY = new String("providers");
   private static final String PACK_NAMESPACE = new String("dimasik");
   private static final String TRUETYPE_EXTENSION = new String(".ttf");
   private static final String OPENTYPE_EXTENSION = new String(".otf");
   private static final Logger LOGGER = LoggerFactory.getLogger(LocalFontResources.class);
   private static volatile Map<String, LocalFontResources.LocalFont> localFonts = Map.of();

   public static Map<ResourceLocation, List<Resource>> addFontDefinitions(Map<ResourceLocation, List<Resource>> resources) {
      try {
         scan(getFontsDirectory());
      } catch (IOException var7) {
         LOGGER.warn(SCAN_FAILURE_MESSAGE, var7);
         localFonts = Map.of();
      }

      if (localFonts.isEmpty()) {
         return resources;
      } else {
         Resource packResource = resources.entrySet()
            .stream()
            .filter(var0x -> PACK_NAMESPACE.equals(var0x.getKey().getNamespace()))
            .flatMap(var0x -> var0x.getValue().stream())
            .findFirst()
            .orElse(null);
         if (packResource == null) {
            return resources;
         } else {
            LinkedHashMap overlaidResources = new LinkedHashMap<>(resources);

            for (LocalFontResources.LocalFont localFont : localFonts.values()) {
               byte[] definition = createFontDefinition(localFont.font());
               ResourceLocation definitionId = ResourceLocation.fromNamespaceAndPath(DEFINITION_NAMESPACE, "font/" + localFont.font().getPath() + ".json");
               overlaidResources.put(definitionId, List.of(new Resource(packResource.source(), () -> new ByteArrayInputStream(definition))));
            }

            return overlaidResources;
         }
      }
   }

   public static Map<String, LocalFontResources.LocalFont> scan(Path directory) throws IOException {
      Files.createDirectories(directory);

      List<Path> files;
      try (Stream<Path> paths = Files.list(directory)) {
         files = paths.filter(var0x -> Files.isRegularFile(var0x)).filter(var0x -> {
            String var1x = var0x.getFileName().toString().toLowerCase(Locale.ROOT);
            return var1x.endsWith(TRUETYPE_EXTENSION) || var1x.endsWith(OPENTYPE_EXTENSION);
         }).sorted(Comparator.comparing(var0x -> var0x.getFileName().toString(), String.CASE_INSENSITIVE_ORDER)).toList();
      }

      LinkedHashMap discoveredFonts = new LinkedHashMap();

      for (Path file : files) {
         try (InputStream input = Files.newInputStream(file)) {
            byte[] header = input.readNBytes(4);
            boolean trueType = header.length == 4 && header[0] == 0 && header[1] == 1 && header[2] == 0 && header[3] == 0;
            String signature = new String(header, StandardCharsets.US_ASCII);
            if (!trueType && !OPENTYPE_SIGNATURE.equals(signature) && !APPLE_TRUETYPE_SIGNATURE.equals(signature) && !COLLECTION_SIGNATURE.equals(signature)) {
               LOGGER.warn(INVALID_FILE_MESSAGE, file.getFileName());
               continue;
            }
         } catch (IOException var13) {
            LOGGER.warn(UNREADABLE_FILE_MESSAGE, file.getFileName(), var13);
            continue;
         }

         String fileName = file.getFileName().toString();
         String fileHash = hashFileName(fileName);
         discoveredFonts.put(
            "Свой: " + fileName,
            new LocalFontResources.LocalFont(file.toAbsolutePath(), ResourceLocation.fromNamespaceAndPath(LOCAL_FONT_NAMESPACE, "custom/user/" + fileHash))
         );
      }

      localFonts = Collections.unmodifiableMap(discoveredFonts);
      return localFonts;
   }

   private static String hashFileName(String fileName) {
      try {
         return HexFormat.of().formatHex(MessageDigest.getInstance(FILE_NAME_DIGEST).digest(fileName.getBytes(StandardCharsets.UTF_8)));
      } catch (NoSuchAlgorithmException var2) {
         throw new IllegalStateException(var2);
      }
   }

   public static Map<String, LocalFontResources.LocalFont> getLocalFonts() {
      return localFonts;
   }

   public static Path findFontFile(ResourceLocation resourceId) {
      if (!FILE_LOOKUP_NAMESPACE.equals(resourceId.getNamespace())) {
         return null;
      } else {
         for (LocalFontResources.LocalFont localFont : localFonts.values()) {
            if (("font/" + localFont.font().getPath() + ".ttf").equals(resourceId.getPath())) {
               return localFont.file();
            }
         }

         return null;
      }
   }

   public static Path getFontsDirectory() {
      return FabricLoader.getInstance().getGameDir().resolve(FONTS_DIRECTORY);
   }

   private LocalFontResources() {
   }

   public static byte[] createFontDefinition(ResourceLocation fontId) {
      JsonObject trueTypeProvider = new JsonObject();
      trueTypeProvider.addProperty(PROVIDER_TYPE_KEY, TRUETYPE_PROVIDER_TYPE);
      trueTypeProvider.addProperty(PROVIDER_FILE_KEY, fontId + ".ttf");
      trueTypeProvider.addProperty(PROVIDER_SIZE_KEY, 9);
      trueTypeProvider.addProperty(PROVIDER_OVERSAMPLE_KEY, 3);
      JsonArray shift = new JsonArray();
      shift.add(0);
      shift.add(0);
      trueTypeProvider.add(PROVIDER_SHIFT_KEY, shift);
      JsonObject fallbackProvider = new JsonObject();
      fallbackProvider.addProperty(FALLBACK_TYPE_KEY, REFERENCE_PROVIDER_TYPE);
      fallbackProvider.addProperty(FALLBACK_ID_KEY, FALLBACK_FONT_ID);
      JsonArray providers = new JsonArray();
      providers.add(trueTypeProvider);
      providers.add(fallbackProvider);
      JsonObject definition = new JsonObject();
      definition.add(PROVIDERS_KEY, providers);
      return definition.toString().getBytes(StandardCharsets.UTF_8);
   }

   public static record LocalFont(Path file, ResourceLocation font) {
   }
}

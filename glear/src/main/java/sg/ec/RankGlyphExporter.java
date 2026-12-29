package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.imageio.ImageIO;
import net.minecraft.resources.ResourceLocation;

public final class RankGlyphExporter {
   private static final String FONT_DEFINITION_ENTRY = new String("assets/minecraft/font/default.json");
   private static final String PROVIDERS_KEY = new String("providers");
   private static final String BITMAP_PROVIDER_TYPE = new String("bitmap");
   private static final String TYPE_PRESENT_KEY = new String("type");
   private static final String TYPE_VALUE_KEY = new String("type");
   private static final String CHARS_KEY = new String("chars");
   private static final String FILE_KEY = new String("file");
   private static final String PNG_FORMAT = new String("png");
   private static final int MAX_EXPORT_CODE_POINT = 65535;
   private static final String TEXTURE_NAMESPACE = new String("dimasik");
   private static final int MAX_TEXTURE_CODE_POINT = 65535;
   private static final String FILENAME_SEPARATOR_PATTERN = new String("[^a-z0-9]+");
   private static final int PLAYER_GLYPH = 42240;
   private static final float PLAYER_WIDTH_SCALE = 4.0F;
   private static final float OTHER_RANK_WIDTH_SCALE = 3.9375F;
   private static final String FILENAME_SEPARATOR = new String("_");
   private static final String FILENAME_EDGE_SEPARATOR_PATTERN = new String("^_+|_+$");
   private static final String DEVELOPMENT_ASSET_ROOT = new String("src/client/resources/assets/dimasik");
   private static final String RANK_TEXTURE_SUBDIRECTORY = new String("textures/reallyworld/ranks");
   private static final String FALLBACK_OUTPUT_DIRECTORY = new String("src/client/resources/assets/dimasik/textures/reallyworld/ranks");
   private static final String DEFAULT_TEXTURE_NAMESPACE = new String("minecraft");
   private static final int MAX_PROVIDER_CODE_POINT = 65535;
   public static final Path OUTPUT_DIRECTORY = findOutputDirectory();

   private static Path findOutputDirectory() {
      Path directory = Path.of("").toAbsolutePath().normalize();

      for (int parentDepth = 0; parentDepth < 4 && directory != null; directory = directory.getParent()) {
         Path assetRoot = directory.resolve(DEVELOPMENT_ASSET_ROOT);
         if (Files.isDirectory(assetRoot)) {
            return assetRoot.resolve(RANK_TEXTURE_SUBDIRECTORY);
         }

         parentDepth++;
      }

      return Path.of(FALLBACK_OUTPUT_DIRECTORY).toAbsolutePath().normalize();
   }

   private static BufferedImage upscaleGlyph(BufferedImage source) {
      BufferedImage scaled = new BufferedImage(source.getWidth() * 4, source.getHeight() * 4, 2);
      Graphics2D graphics = scaled.createGraphics();
      graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
      graphics.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
      graphics.setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION, RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
      graphics.drawImage(source, 0, 0, scaled.getWidth(), scaled.getHeight(), null);
      graphics.dispose();
      return scaled;
   }

   private static boolean containsNamedRank(JsonArray rows) {
      for (JsonElement row : rows) {
         for (int codePoint : row.getAsString().codePoints().toArray()) {
            if (codePoint <= 65535 && FontGlyphAliases.isNamedRank((char)codePoint)) {
               return true;
            }
         }
      }

      return false;
   }

   public static void exportFromResourcePack(Path resourcePack) throws Exception {
      Files.createDirectories(OUTPUT_DIRECTORY);
      HashMap imageCache = new HashMap();

      try (ZipFile zip = new ZipFile(resourcePack.toFile())) {
         ZipEntry fontEntry = zip.getEntry(FONT_DEFINITION_ENTRY);
         if (fontEntry == null) {
            return;
         }

         InputStreamReader jsonReader = new InputStreamReader(zip.getInputStream(fontEntry), StandardCharsets.UTF_8);

         JsonObject fontJson;
         try {
            fontJson = JsonParser.parseReader(jsonReader).getAsJsonObject();
         } catch (Throwable var28) {
            try {
               jsonReader.close();
            } catch (Throwable var27) {
               var28.addSuppressed(var27);
            }

            throw var28;
         }

         jsonReader.close();
         JsonArray providers = fontJson.getAsJsonArray(PROVIDERS_KEY);
         if (providers == null) {
            return;
         }

         for (JsonElement providerElement : providers) {
            if (providerElement.isJsonObject()) {
               JsonObject provider = providerElement.getAsJsonObject();
               if (BITMAP_PROVIDER_TYPE.equals(provider.has(TYPE_PRESENT_KEY) ? provider.get(TYPE_VALUE_KEY).getAsString() : "")) {
                  JsonArray rows = provider.getAsJsonArray(CHARS_KEY);
                  if (rows != null && containsNamedRank(rows)) {
                     String imageLocation = provider.get(FILE_KEY).getAsString();
                     BufferedImage atlas = (BufferedImage)imageCache.get(imageLocation);
                     if (atlas == null) {
                        ZipEntry imageEntry = zip.getEntry(getTextureEntry(imageLocation));
                        if (imageEntry == null) {
                           continue;
                        }

                        try (InputStream imageInput = zip.getInputStream(imageEntry)) {
                           atlas = ImageIO.read(imageInput);
                        }

                        if (atlas == null) {
                           continue;
                        }

                        imageCache.put(imageLocation, atlas);
                     }

                     int rowCount = rows.size();
                     int columnCount = 0;

                     for (JsonElement rowElement : rows) {
                        String rowText = rowElement.getAsString();
                        columnCount = Math.max(columnCount, rowText.codePointCount(0, rowText.length()));
                     }

                     if (rowCount > 0 && columnCount > 0) {
                        int cellWidth = atlas.getWidth() / columnCount;
                        int cellHeight = atlas.getHeight() / rowCount;

                        for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
                           int[] codePoints = rows.get(rowIndex).getAsString().codePoints().toArray();

                           for (int columnIndex = 0; columnIndex < codePoints.length; columnIndex++) {
                              int codePoint = codePoints[columnIndex];
                              if (codePoint <= 65535 && FontGlyphAliases.isNamedRank((char)codePoint)) {
                                 int glyphWidth = measureVisibleWidth(atlas, columnIndex * cellWidth, rowIndex * cellHeight, cellWidth, cellHeight);
                                 if (glyphWidth > 0) {
                                    int glyphHeight = measureVisibleHeight(atlas, columnIndex * cellWidth, rowIndex * cellHeight, glyphWidth, cellHeight);
                                    if (glyphHeight > 0) {
                                       BufferedImage scaledGlyph = upscaleGlyph(
                                          atlas.getSubimage(columnIndex * cellWidth, rowIndex * cellHeight, glyphWidth, glyphHeight)
                                       );
                                       String filename = getFileBase(codePoint);
                                       ImageIO.write(scaledGlyph, PNG_FORMAT, OUTPUT_DIRECTORY.resolve(filename + ".png").toFile());
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static ResourceLocation getTexture(int codePoint) {
      return codePoint <= 65535 && FontGlyphAliases.isNamedRank((char)codePoint)
         ? ResourceLocation.fromNamespaceAndPath(TEXTURE_NAMESPACE, "textures/reallyworld/ranks/" + getFileBase(codePoint) + ".png")
         : null;
   }

   private RankGlyphExporter() {
   }

   private static int measureVisibleWidth(BufferedImage image, int x, int y, int width, int height) {
      for (int column = width - 1; column >= 0; column--) {
         for (int row = 0; row < height; row++) {
            if (image.getRGB(x + column, y + row) >>> 24 != 0) {
               return column + 1;
            }
         }
      }

      return 0;
   }

   public static float getDisplayWidth(int codePoint, float size) {
      return size * ((char)codePoint == 'ꔀ' ? 4.0F : 3.9375F);
   }

   private static String getFileBase(int codePoint) {
      return FontGlyphAliases.getRankName(codePoint)
         .toLowerCase(Locale.ROOT)
         .replaceAll(FILENAME_SEPARATOR_PATTERN, FILENAME_SEPARATOR)
         .replaceAll(FILENAME_EDGE_SEPARATOR_PATTERN, "");
   }

   private static String getTextureEntry(String location) {
      int separator = location.indexOf(58);
      String namespace = separator >= 0 ? location.substring(0, separator) : DEFAULT_TEXTURE_NAMESPACE;
      String path = separator >= 0 ? location.substring(separator + 1) : location;
      return "assets/" + namespace + "/textures/" + path;
   }

   private static int measureVisibleHeight(BufferedImage image, int x, int y, int width, int height) {
      for (int row = height - 1; row >= 0; row--) {
         for (int column = 0; column < width; column++) {
            if (image.getRGB(x + column, y + row) >>> 24 != 0) {
               return row + 1;
            }
         }
      }

      return 0;
   }
}

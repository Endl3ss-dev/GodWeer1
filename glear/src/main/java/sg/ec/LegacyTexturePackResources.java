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
import com.mojang.blaze3d.platform.NativeImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PackResources.ResourceOutput;
import net.minecraft.server.packs.metadata.MetadataSectionType;
import net.minecraft.server.packs.resources.IoSupplier;

public final class LegacyTexturePackResources implements PackResources {
   private static final String Е3 = "textures/entity/";
   private static final String Е衣 = null;
   private static final int Нд = 0;
   private final PackResources З;
   private final Map<String, Map<String, byte[]>> Ц = new ConcurrentHashMap<>();
   private final Map<ResourceLocation, Boolean> field_34 = new ConcurrentHashMap<>();
   private static final String ЕХ = null;
   private static final String Е1 = null;
   private static final String Ен = null;
   private static final String Е_ = null;
   private static final String Е0 = null;
   private static final String Еу = null;
   private static final String ЕI = null;
   private static final String Еы = null;
   private static final String Еш = null;
   private static final String Ец = null;
   private static final String ЗЕ = null;
   private static final String ЗЗ = null;
   private static final String ЗН = null;
   private static final String ЗЩ = null;
   private static final String За = null;
   private static final String Зс = null;
   private static final String Зх = null;
   private static final String З必 = null;
   private static final String ЗП = null;
   private static final String Зф = null;
   private static final String Зл = null;
   private static final String ЗД = null;
   private static final String ЗШ = null;
   private static final String ЗР = null;
   private static final String Зз = null;
   private static final String Зр = null;
   private static final String ЗГ = null;
   private static final String Зт = null;
   private static final String ЗА = null;
   private static final String Зг = null;
   private static final String ЗЖ = null;
   private static final String ЗЭ = null;
   private static final String ЗЙ = null;
   private static final String ЗФ = null;
   private static final String ЗЮ = null;
   private static final String Зъ = null;
   private static final String ЗЛ = null;
   private static final String ЗO = null;
   private static final String ЗТ = null;
   private static final String ЗЧ = null;
   private static final String Зв = null;
   private static final String сос = new String("minecraft");
   private static final String сох = new String("font/default.json");
   private static final String со必 = new String("vanilla");
   private static final String соП = new String("font/");
   private static final String соф = new String("type");
   private static final String сол = new String("reference");
   private static final String соД = new String("id");
   private static final String соШ = new String("uniform");
   private static final String соР = new String("filter");
   private static final String соз = new String("shaders/post/");
   private static final String сор = new String(".json");
   private static final String соГ = new String("providers");
   private static final String сот = new String("type");
   private static final String соА = new String("reference");
   private static final String сог = new String("id");
   private static final String соЖ = new String("legacy_unicode");
   private static final String соЭ = new String("ttf");
   private static final String соЙ = new String("file");
   private static final String соФ = new String("minecraft:include/unifont");
   private static final String соЮ = new String("minecraft:include/unifont");
   private static final String соъ = new String("minecraft:include/unifont");
   private static final String соЛ = new String("minecraft:include/space");
   private static final String соO = new String("minecraft:include/default");
   private static final String соТ = new String("minecraft:include/unifont");
   private static final String соЧ = new String("minecraft:include/unifont");
   private static final String сов = new String("providers");
   private static final String сож = new String(".png.mcmeta");
   private static final String сощ = new String("textures/item/");
   private static final String со7 = new String("textures/block/");
   private static final String соl = new String(".mcmeta");
   private static final String соо = new String("{\"animation\":{\"frametime\":1}}");
   private static final String соЪ = new String("unknown");
   private static final String сой = new String("minecraft");
   private static final String соЯ = new String("font/uniform.json");
   private static final String соЦ = new String("models/item");
   private static final String со4 = new String("textures/entity/");
   private static final String соя = new String("font/");
   private static final String со5 = new String(".json");
   private static final String соэ = new String("items");
   private static final String со2 = new String("models/");
   private static final String со6 = new String(".json");

   private void appendProviders(JsonArray var1, JsonArray var2) {
      for (JsonElement var4 : var2) {
         var1.add(var4);
      }
   }

   private String getPackId() {
      PackLocationInfo var1 = this.З.location();
      return var1 == null ? соЪ : var1.id();
   }

   private void acceptDirect(PackType var1, ResourceLocation var2, IoSupplier<InputStream> var3, Set<ResourceLocation> var4, ResourceOutput var5) {
      if (var4.add(var2)) {
         IoSupplier var6 = this.wrapPatchedJsonIfNeeded(var1, var2, var3);
         if (var6 != null && (var1 != PackType.CLIENT_RESOURCES || this.hasVanillaShape(var2, var2, var6))) {
            this.emit(var5, var2, var6);
         }
      }
   }

   public IoSupplier<InputStream> getResource(PackType var1, ResourceLocation var2) {
      try {
         return this.resolveResource(var1, var2);
      } catch (Throwable var4) {
         return this.getDelegateResource(var1, var2);
      }
   }

   private Map<String, byte[]> sliceSheet(String var1, String var2) {
      HashMap var3 = new HashMap();
      ResourceLocation var4 = this.identifierOrNull(var1, var2);
      IoSupplier var5 = var4 == null ? null : this.getDelegateResource(PackType.CLIENT_RESOURCES, var4);
      if (var5 == null) {
         return var3;
      } else {
         try {
            HashMap var21;
            try (InputStream var6 = (InputStream)var5.get()) {
               NativeImage var7 = LegacyGuiSpriteAtlas.е(var6);

               label135: {
                  try {
                     if (var7 != null) {
                        for (String var9 : LegacyGuiSpriteAtlas.О) {
                           for (String var11 : LegacyGuiSpriteAtlas.method_5fc5__List_1wvunsu(var9)) {
                              ResourceLocation var12 = this.identifierOrNull(var1, var11);
                              LegacyGuiSpriteAtlas.SpriteRegion var13 = var12 == null ? null : LegacyGuiSpriteAtlas.е(var12);
                              if (var13 != null && var13.ЖК().equals(var2)) {
                                 byte[] var14 = LegacyGuiSpriteAtlas.е(var7, var13);
                                 if (var14 != null) {
                                    var3.put(var11, var14);
                                 }
                              }
                           }
                        }

                        var21 = var3;
                        break label135;
                     }

                     var21 = var3;
                  } catch (Throwable var17) {
                     if (var7 != null) {
                        try {
                           var7.close();
                        } catch (Throwable var16) {
                           var17.addSuppressed(var16);
                        }
                     }

                     throw var17;
                  }

                  if (var7 != null) {
                     var7.close();
                  }

                  return var21;
               }

               if (var7 != null) {
                  var7.close();
               }
            }

            return var21;
         } catch (Throwable var191) {
            var3.clear();
            return var3;
         }
      }
   }

   private IoSupplier<InputStream> sliceLegacySprite(ResourceLocation var1) {
      LegacyGuiSpriteAtlas.SpriteRegion var2 = LegacyGuiSpriteAtlas.е(var1);
      if (var2 == null) {
         return null;
      } else {
         byte[] var3 = this.Ц
            .computeIfAbsent(var1.getNamespace() + "|" + var2.ЖК(), var3x -> this.sliceSheet(var1.getNamespace(), var2.ЖК()))
            .get(var1.getPath());
         return var3 == null ? null : () -> new ByteArrayInputStream(var3);
      }
   }

   private String getString(JsonObject var1, String var2) {
      return var1.has(var2) && var1.get(var2).isJsonPrimitive() && var1.get(var2).getAsJsonPrimitive().isString() ? var1.get(var2).getAsString() : null;
   }

   public IoSupplier<InputStream> getRootResource(String... var1) {
      try {
         return this.З.getRootResource(var1);
      } catch (Throwable var3) {
         return null;
      }
   }

   private boolean readCffHeader(ResourceLocation var1) {
      IoSupplier var2 = this.getDelegateResource(PackType.CLIENT_RESOURCES, var1);
      if (var2 == null) {
         return false;
      } else {
         try {
            boolean var5;
            try (InputStream var3 = (InputStream)var2.get()) {
               byte[] var4 = var3.readNBytes(4);
               var5 = var4.length == 4 && var4[0] == 79 && var4[1] == 84 && var4[2] == 84 && var4[3] == 79;
            }

            return var5;
         } catch (Throwable var81) {
            return false;
         }
      }
   }

   public Set<String> getNamespaces(PackType var1) {
      try {
         return this.З.getNamespaces(var1);
      } catch (Throwable var3) {
         return Set.of();
      }
   }

   private IoSupplier<InputStream> synthesizeLegacyAnimationMcmeta(ResourceLocation var1) {
      String var2 = var1.getPath();
      if (!var2.endsWith(сож)) {
         return null;
      } else if (!var2.startsWith(сощ) && !var2.startsWith(со7)) {
         return null;
      } else {
         String var3 = var2.substring(0, var2.length() - соl.length());
         ResourceLocation var4 = this.identifierOrNull(var1.getNamespace(), var3);
         if (var4 == null) {
            return null;
         } else {
            IoSupplier var5 = this.getDelegateResource(PackType.CLIENT_RESOURCES, var4);
            if (var5 == null) {
               for (ResourceLocation var7 : TexturePathCompatibility.aliasesFor(var4)) {
                  var5 = this.getDelegateResource(PackType.CLIENT_RESOURCES, var7);
                  if (var5 != null) {
                     break;
                  }
               }
            }

            if (var5 == null) {
               return null;
            } else {
               int var14;
               int var15;
               try {
                  label94: {
                     Object var10;
                     try (InputStream var8 = (InputStream)var5.get()) {
                        byte[] var9 = var8.readNBytes(24);
                        if (var9.length >= 24) {
                           var14 = this.readInt(var9, 16);
                           var15 = this.readInt(var9, 20);
                           break label94;
                        }

                        var10 = null;
                     }

                     return (IoSupplier<InputStream>)var10;
                  }
               } catch (Throwable var13) {
                  return null;
               }

               if (var14 > 0 && var15 > 0 && var15 != var14 && var15 % var14 == 0) {
                  byte[] var16 = соо.getBytes(StandardCharsets.UTF_8);
                  return () -> new ByteArrayInputStream(var16);
               } else {
                  return null;
               }
            }
         }
      }
   }

   private boolean isModelJson(ResourceLocation var1) {
      String var2 = var1.getPath();
      return var2.startsWith(со2) && var2.endsWith(со6);
   }

   private void listSlicedSprites(String var1, String var2, Set<ResourceLocation> var3, ResourceOutput var4) {
      for (String var6 : LegacyGuiSpriteAtlas.method_5fc5__List_1wvunsu(var2)) {
         ResourceLocation var7 = this.identifierOrNull(var1, var6);
         if (var7 != null && var3.add(var7)) {
            IoSupplier var8 = this.sliceLegacySprite(var7);
            if (var8 != null) {
               this.emit(var4, var7, var8);
            }
         }
      }
   }

   private boolean isDefaultMinecraftFont(ResourceLocation var1) {
      return сос.equals(var1.getNamespace()) && сох.equals(var1.getPath());
   }

   private boolean isFontJson(ResourceLocation var1) {
      String var2 = var1.getPath();
      return var2.startsWith(соя) && var2.endsWith(со5);
   }

   private IoSupplier<InputStream> getDelegateResource(PackType var1, ResourceLocation var2) {
      try {
         return this.З.getResource(var1, var2);
      } catch (Throwable var4) {
         return null;
      }
   }

   private ResourceLocation identifierOrNull(String var1, String var2) {
      try {
         return ResourceLocation.fromNamespaceAndPath(var1, var2);
      } catch (Exception var4) {
         return null;
      }
   }

   private int readInt(byte[] var1, int var2) {
      return (var1[var2] & 0xFF) << 24 | (var1[var2 + 1] & 0xFF) << 16 | (var1[var2 + 2] & 0xFF) << 8 | var1[var2 + 3] & 0xFF;
   }

   private void addReferenceIfMissing(JsonArray var1, Set<String> var2, String var3, boolean var4) {
      if (!var2.contains(var3)) {
         var1.add(this.createReferenceProvider(var3, var4));
         var2.add(var3);
      }
   }

   private JsonObject createReferenceProvider(String var1, boolean var2) {
      JsonObject var3 = new JsonObject();
      var3.addProperty(соф, сол);
      var3.addProperty(соД, var1);
      if (var2) {
         JsonObject var4 = new JsonObject();
         var4.addProperty(соШ, false);
         var3.add(соР, var4);
      }

      return var3;
   }

   private IoSupplier<InputStream> convertLegacyLanguage(ResourceLocation var1) {
      if (!LegacyLanguageConverter.isLanguageJson(var1)) {
         return null;
      } else {
         for (ResourceLocation var3 : LegacyLanguageConverter.legacyCandidates(var1)) {
            IoSupplier var4 = this.getDelegateResource(PackType.CLIENT_RESOURCES, var3);
            if (var4 != null) {
               try (InputStream var5 = (InputStream)var4.get()) {
                  String var6 = LegacyLanguageConverter.toJson(new String(var5.readAllBytes(), StandardCharsets.UTF_8));
                  if (var6 != null) {
                     byte[] var7 = var6.getBytes(StandardCharsets.UTF_8);
                     return () -> new ByteArrayInputStream(var7);
                  }
               } catch (Throwable var11) {
               }
            }
         }

         return null;
      }
   }

   public void listResources(PackType var1, String var2, String var3, ResourceOutput var4) {
      HashSet var5 = new HashSet();

      try {
         this.З.listResources(var1, var2, var3, (var4xx, var5xx) -> this.acceptDirect(var1, var4xx, var5xx, var5, var4));
      } catch (Throwable var11) {
      }

      if (var1 == PackType.CLIENT_RESOURCES) {
         for (String var7 : TexturePathCompatibility.prefixAliases(var3)) {
            try {
               this.З.listResources(var1, var2, var7, (var4xx, var5xx) -> this.acceptLegacy(var3, var4xx, var5xx, var5, var4));
            } catch (Throwable var10) {
            }
         }

         try {
            if (соэ.equals(var3)) {
               this.listMigratedItemDefinitions(var1, var2, var5, var4);
            }

            if (LegacyGuiSpriteAtlas.О.contains(var3)) {
               this.listSlicedSprites(var2, var3, var5, var4);
            }
         } catch (Throwable var9) {
         }
      }
   }

   private String decodeUtf8(byte[] var1) {
      try {
         return StandardCharsets.UTF_8
            .newDecoder()
            .onMalformedInput(CodingErrorAction.REPORT)
            .onUnmappableCharacter(CodingErrorAction.REPORT)
            .decode(ByteBuffer.wrap(var1))
            .toString();
      } catch (CharacterCodingException var3) {
         return null;
      }
   }

   private boolean isLegacyPostShaderJson(ResourceLocation var1) {
      String var2 = var1.getPath();
      return var2.startsWith(соз) && var2.endsWith(сор);
   }

   private IoSupplier<InputStream> wrapItemDefinition(ResourceLocation var1, IoSupplier<InputStream> var2) {
      try {
         IoSupplier var8;
         try (InputStream var3 = (InputStream)var2.get()) {
            byte[] var4 = var3.readAllBytes();
            String var5 = new String(var4, StandardCharsets.UTF_8);
            String var6 = LegacySpecialItemModels.Це(var5);
            if (var6.equals(var5)) {
               return () -> new ByteArrayInputStream(var4);
            }

            byte[] var7 = var6.getBytes(StandardCharsets.UTF_8);
            var8 = () -> new ByteArrayInputStream(var7);
         }

         return var8;
      } catch (Throwable var111) {
         return var2;
      }
   }

   public LegacyTexturePackResources(PackResources var1) {
      this.З = var1;
   }

   private boolean hasVanillaShape(ResourceLocation var1, ResourceLocation var2, IoSupplier<InputStream> var3) {
      if (!var1.getPath().startsWith(со4)) {
         return true;
      } else {
         ResourceLocation var4 = this.identifierOrNull(var2.getNamespace(), var2.getPath() + ".mcmeta");
         if (var4 != null && this.getDelegateResource(PackType.CLIENT_RESOURCES, var4) != null) {
            return true;
         } else {
            try {
               boolean var7;
               try (InputStream var5 = (InputStream)var3.get()) {
                  byte[] var6 = var5.readNBytes(24);
                  var7 = var6.length < 24
                     ? true
                     : EntityTextureAspectRatios.matchesKnownAspectRatio(var1.getPath(), this.readInt(var6, 16), this.readInt(var6, 20));
               }

               return var7;
            } catch (Throwable var101) {
               return true;
            }
         }
      }
   }

   private boolean isUniformMinecraftFont(ResourceLocation var1) {
      return сой.equals(var1.getNamespace()) && соЯ.equals(var1.getPath());
   }

   public void close() {
      this.Ц.clear();
      this.field_34.clear();

      try {
         this.З.close();
      } catch (Throwable var2) {
      }
   }

   private void emit(ResourceOutput var1, ResourceLocation var2, IoSupplier<InputStream> var3) {
      try {
         var1.accept(var2, var3);
      } catch (Throwable var5) {
      }
   }

   private IoSupplier<InputStream> patchJson(PackType var1, ResourceLocation var2, IoSupplier<InputStream> var3) {
      if (var3 == null || var1 != PackType.CLIENT_RESOURCES) {
         return var3;
      } else if (CustomModelDataCompatibility.Н(var2)) {
         return this.wrapItemDefinition(var2, var3);
      } else {
         boolean var4 = this.isModelJson(var2);
         boolean var5 = this.isFontJson(var2);
         boolean var6 = this.isLegacyPostShaderJson(var2);
         if (!var4 && !var5 && !var6) {
            return var3;
         } else if (var6 && !this.isVanillaPack()) {
            return null;
         } else if (var5) {
            return this.wrapFontJson(var2, var3);
         } else {
            return !var4 ? var3 : () -> {
               ByteArrayInputStream var6x;
               try (InputStream var2x = (InputStream)var3.get()) {
                  byte[] var3x = var2x.readAllBytes();
                  String var4x = this.decodeUtf8(var3x);
                  if (var4x == null) {
                     return new ByteArrayInputStream(var3x);
                  }

                  String var5x = TexturePathCompatibility.upgradeLegacyReferences(var4x);
                  var6x = new ByteArrayInputStream(var5x.equals(var4x) ? var3x : var5x.getBytes(StandardCharsets.UTF_8));
               }

               return var6x;
            };
         }
      }
   }

   public PackLocationInfo location() {
      return this.З.location();
   }

   private IoSupplier<InputStream> resolveResource(PackType var1, ResourceLocation var2) {
      IoSupplier var3 = this.wrapPatchedJsonIfNeeded(var1, var2, this.getDelegateResource(var1, var2));
      if (var1 != PackType.CLIENT_RESOURCES) {
         return var3;
      } else if (var3 != null) {
         return this.hasVanillaShape(var2, var2, var3) ? var3 : null;
      } else {
         for (ResourceLocation var5 : TexturePathCompatibility.aliasesFor(var2)) {
            IoSupplier var6 = this.wrapPatchedJsonIfNeeded(var1, var2, this.getDelegateResource(var1, var5));
            if (var6 != null && this.hasVanillaShape(var2, var5, var6)) {
               return var6;
            }
         }

         IoSupplier var8 = this.sliceLegacySprite(var2);
         if (var8 != null) {
            return var8;
         } else {
            IoSupplier var9 = this.convertLegacyLanguage(var2);
            if (var9 != null) {
               return var9;
            } else {
               IoSupplier var10 = this.synthesizeLegacyAnimationMcmeta(var2);
               if (var10 != null) {
                  return var10;
               } else if (!CustomModelDataCompatibility.Н(var2)) {
                  return null;
               } else {
                  ResourceLocation var7 = CustomModelDataCompatibility.method_31(var2);
                  return this.migrateItemDefinition(var7, this.getDelegateResource(var1, var7));
               }
            }
         }
      }
   }

   private IoSupplier<InputStream> migrateItemDefinition(ResourceLocation var1, IoSupplier<InputStream> var2) {
      if (var2 == null) {
         return null;
      } else {
         String var3;
         try (InputStream var4 = (InputStream)var2.get()) {
            var3 = CustomModelDataCompatibility.Л(var1, new String(var4.readAllBytes(), StandardCharsets.UTF_8));
         } catch (Throwable var9) {
            return null;
         }

         if (var3 == null) {
            return null;
         } else {
            byte[] var10 = var3.getBytes(StandardCharsets.UTF_8);
            return () -> new ByteArrayInputStream(var10);
         }
      }
   }

   private boolean isCffFontProvider(String var1) {
      ResourceLocation var2;
      try {
         var2 = ResourceLocation.parse(var1);
      } catch (Exception var6) {
         return false;
      }

      LinkedHashSet<ResourceLocation> var3 = new LinkedHashSet<>();
      if (var2.getPath().startsWith(соП)) {
         var3.add(var2);
      } else {
         var3.add(ResourceLocation.fromNamespaceAndPath(var2.getNamespace(), "font/" + var2.getPath()));
         var3.add(var2);
      }

      for (ResourceLocation var5 : var3) {
         if (this.isCffFont(var5)) {
            return true;
         }
      }

      return false;
   }

   private void listMigratedItemDefinitions(PackType var1, String var2, Set<ResourceLocation> var3, ResourceOutput var4) {
      this.З.listResources(var1, var2, соЦ, (var3xx, var4xx) -> {
         ResourceLocation var5 = CustomModelDataCompatibility.Т(var3xx);
         if (var5 != null && var3.add(var5)) {
            IoSupplier var6 = this.migrateItemDefinition(var3xx, var4xx);
            if (var6 != null) {
               this.emit(var4, var5, var6);
            }
         }
      });
   }

   private boolean isCffFont(ResourceLocation var1) {
      return this.field_34.computeIfAbsent(var1, this::readCffHeader);
   }

   private String patchLegacyFontJson(ResourceLocation var1, String var2) {
      JsonElement var3;
      try {
         var3 = JsonParser.parseString(var2);
      } catch (Exception var15) {
         return var2;
      }

      if (!var3.isJsonObject()) {
         return var2;
      } else {
         JsonObject var4 = var3.getAsJsonObject();
         JsonArray var5 = var4.getAsJsonArray(соГ);
         if (var5 != null && !var5.isEmpty()) {
            JsonArray var6 = new JsonArray();
            HashSet var7 = new HashSet();
            boolean var8 = false;
            boolean var9 = false;

            for (JsonElement var11 : var5) {
               if (!var11.isJsonObject()) {
                  var6.add(var11);
               } else {
                  JsonObject var12 = var11.getAsJsonObject();
                  String var13 = this.getString(var12, сот);
                  if (соА.equals(var13)) {
                     String var14 = this.getString(var12, сог);
                     if (var14 != null) {
                        var7.add(var14);
                     }
                  }

                  if (соЖ.equals(var13)) {
                     var9 = true;
                  } else {
                     if (соЭ.equals(var13)) {
                        String var20 = this.getString(var12, соЙ);
                        if (var20 != null && this.isCffFontProvider(var20)) {
                           var8 = true;
                           continue;
                        }
                     }

                     var6.add(var11);
                  }
               }
            }

            boolean var16 = false;
            boolean var17 = false;
            if (var9 && !var7.contains(соФ)) {
               var6.add(this.createReferenceProvider(соЮ, false));
               var7.add(соъ);
               var17 = true;
            }

            if ((var8 || var9) && this.isDefaultMinecraftFont(var1)) {
               JsonArray var18 = new JsonArray();
               this.addReferenceIfMissing(var18, var7, соЛ, false);
               this.addReferenceIfMissing(var18, var7, соO, true);
               this.addReferenceIfMissing(var18, var7, соТ, false);
               this.appendProviders(var18, var6);
               var6 = var18;
               var16 = true;
            }

            if ((var8 || var9) && this.isUniformMinecraftFont(var1)) {
               JsonArray var19 = new JsonArray();
               this.addReferenceIfMissing(var19, var7, соЧ, false);
               this.appendProviders(var19, var6);
               var6 = var19;
               var16 = true;
            }

            if (!var8 && !var9 && !var17 && !var16) {
               return var2;
            } else {
               var4.add(сов, var6);
               return var4.toString();
            }
         } else {
            return var2;
         }
      }
   }

   private IoSupplier<InputStream> wrapFontJson(ResourceLocation var1, IoSupplier<InputStream> var2) {
      try {
         IoSupplier var8;
         try (InputStream var3 = (InputStream)var2.get()) {
            byte[] var4 = var3.readAllBytes();
            String var5 = new String(var4, StandardCharsets.UTF_8);
            String var6 = this.patchLegacyFontJson(var1, var5);
            byte[] var7 = var6.equals(var5) ? var4 : var6.getBytes(StandardCharsets.UTF_8);
            var8 = () -> new ByteArrayInputStream(var7);
         }

         return var8;
      } catch (Throwable var111) {
         return var2;
      }
   }

   private IoSupplier<InputStream> wrapPatchedJsonIfNeeded(PackType var1, ResourceLocation var2, IoSupplier<InputStream> var3) {
      try {
         return this.patchJson(var1, var2, var3);
      } catch (Throwable var5) {
         return var3;
      }
   }

   public <T> T getMetadataSection(MetadataSectionType<T> var1) throws IOException {
      return (T)this.З.getMetadataSection(var1);
   }

   private void acceptLegacy(String var1, ResourceLocation var2, IoSupplier<InputStream> var3, Set<ResourceLocation> var4, ResourceOutput var5) {
      ResourceLocation var6;
      try {
         var6 = TexturePathCompatibility.upgradeLegacyPath(var2);
      } catch (Throwable var8) {
         return;
      }

      if (var6 != null && var6.getPath().startsWith(var1) && var4.add(var6)) {
         IoSupplier var7 = this.wrapPatchedJsonIfNeeded(PackType.CLIENT_RESOURCES, var6, var3);
         if (var7 != null) {
            this.emit(var5, var6, var7);
         }
      }
   }

   private boolean isVanillaPack() {
      return со必.equals(this.getPackId());
   }
}

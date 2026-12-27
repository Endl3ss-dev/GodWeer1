package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.CodeSource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.stream.Stream;
import java.util.zip.ZipFile;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.Packet;

public final class ScriptObjectInspector {
   private final LinkedHashMap<String, Object> л = new LinkedHashMap<>();
   private long хТ;
   private List<String> Зд;
   private static final String Еб3 = new String("$ref");
   private static final String Еб衣 = new String("class");
   private static final String ЕбХ = new String("size");
   private static final String Еб1 = new String("size");
   private static final String Ебн = new String("size");
   private static final String Еб_ = new String("boolean");
   private static final String Еб0 = new String("byte");
   private static final String Ебу = new String("short");
   private static final String ЕбI = new String("int");
   private static final String Ебы = new String("long");
   private static final String Ебш = new String("float");
   private static final String Ебц = new String("double");
   private static final String ЕСЕ = new String("char");
   private static final String ЕСЗ = new String("[]");
   private static final String ЕСН = new String("dimasik.");
   private static final String ЕСЩ = new String("net.minecraft.");
   private static final String ЕСа = new String("com.mojang.");
   private static final String ЕСс = new String("baritone.");
   private static final String ЕСх = new String("org.joml.");
   private static final String ЕС必 = new String("io.netty.");
   private static final String ЕСП = new String("com.google.gson.");
   private static final String ЕСф = new String("java.util.");
   private static final String ЕСл = new String("java.lang.Object");
   private static final String ЕСД = new String("java.lang.CharSequence");
   private static final String ЕСШ = new String("java.lang.String");
   private static final String ЕСР = new String("java.lang.Integer");
   private static final String ЕСз = new String("java.lang.Boolean");
   private static final String ЕСр = new String("java.lang.Float");
   private static final String ЕСГ = new String("java.lang.Double");
   private static final String ЕСт = new String("java.lang.Long");
   private static final String ЕСА = new String("java.lang.Short");
   private static final String ЕСг = new String("java.lang.Byte");
   private static final String ЕСЖ = new String("java.lang.Character");
   private static final String ЕСЭ = new String("$ref");
   private static final String ЕСЙ = new String("$ref");
   private static final String ЕСФ = new String("Expected one character");
   private static final String ЕСЮ = new String("Argument count does not match parameterTypes");
   private static final String ЕСъ = new String("Constructor inaccessible");
   private static final String ЕСЛ = new String("Method inaccessible");
   private static final String ЕСO = new String("Field inaccessible");
   private static final String ЕСТ = new String("class");
   private static final String ЕСЧ = new String("object");
   private static final String ЕСв = new String("name");
   private static final String ЕСж = new String("owner");
   private static final String ЕСщ = new String("type");
   private static final String ЕС7 = new String("modifiers");
   private static final String ЕСl = new String("<init>");
   private static final String ЕСо = new String("enumValues");
   private static final String ЕСЪ = new String("fieldCount");
   private static final String ЕСй = new String("methodCount");
   private static final String ЕСЯ = new String("fields");
   private static final String ЕСЦ = new String("methods");
   private static final String ЕС4 = new String("constructors");
   private static final String ЕСя = new String("name");
   private static final String ЕС5 = new String("owner");
   private static final String ЕСэ = new String("returns");
   private static final String ЕС2 = new String("modifiers");
   private static final String ЕС6 = new String("parameterTypes");
   private static final String ЕС8 = new String("key");
   private static final String ЕСю = new String("value");
   private static final String ЕСм = new String("total");
   private static final String ЕСь = new String("total");
   private static final String ЕСи = new String("total");
   private static final String ЕСе = new String("Expected a collection, map or array");
   private static final String ЕСМ = new String("items");
   private static final String ЕСч = new String("total");
   private static final String ЕСп = new String("classes");
   private static final String ЕСЫ = new String(".class");
   private static final String ЕС诶 = new String("dimasik/");
   private static final String ЕСБ = new String("net/minecraft/");
   private static final String ЕС西 = new String("baritone/");
   private static final String ЕСК = new String(".class");

   public JsonObject method_34(Object var1, String var2, int var3, int var4) {
      Class var5 = var1 instanceof Class sx ? sx : var1.getClass();
      JsonObject sxx = new JsonObject();
      sxx.addProperty(ЕСТ, var5.getName());
      sxx.add(ЕСЧ, this.з(var1));
      JsonArray sxxx = new JsonArray();
      JsonArray sxxxx = new JsonArray();
      JsonArray sxxxxx = new JsonArray();

      for (Class sxxxxxx = var5; sxxxxxx != null; sxxxxxx = sxxxxxx.getSuperclass()) {
         for (Field sxxxxxxx : sxxxxxx.getDeclaredFields()) {
            if (sxxxxxxx.getName().toLowerCase(Locale.ROOT).contains(var2)) {
               JsonObject sxxxxxxxx = new JsonObject();
               sxxxxxxxx.addProperty(ЕСв, sxxxxxxx.getName());
               sxxxxxxxx.addProperty(ЕСж, sxxxxxx.getName());
               sxxxxxxxx.addProperty(ЕСщ, sxxxxxxx.getType().getTypeName());
               sxxxxxxxx.addProperty(ЕС7, Modifier.toString(sxxxxxxx.getModifiers()));
               sxxx.add(sxxxxxxxx);
            }
         }

         for (Method sxxxxxxxx : sxxxxxx.getDeclaredMethods()) {
            if (sxxxxxxxx.getName().toLowerCase(Locale.ROOT).contains(var2) && !sxxxxxxxx.isSynthetic()) {
               sxxxx.add(method_34(sxxxxxxxx.getName(), sxxxxxx, sxxxxxxxx.getReturnType(), sxxxxxxxx.getParameterTypes(), sxxxxxxxx.getModifiers()));
            }
         }
      }

      for (Constructor sxxxxxx : var5.getDeclaredConstructors()) {
         sxxxxx.add(method_34(ЕСl, var5, var5, sxxxxxx.getParameterTypes(), sxxxxxx.getModifiers()));
      }

      if (var5.isEnum()) {
         JsonArray sxxxxxx = new JsonArray();

         for (Object sxxxxxxxxx : var5.getEnumConstants()) {
            sxxxxxx.add(((Enum)sxxxxxxxxx).name());
         }

         sxx.add(ЕСо, sxxxxxx);
      }

      sxx.addProperty(ЕСЪ, sxxx.size());
      sxx.addProperty(ЕСй, sxxxx.size());
      sxx.add(ЕСЯ, method_34(sxxx, var3, var4));
      sxx.add(ЕСЦ, method_34(sxxxx, var3, var4));
      sxx.add(ЕС4, sxxxxx);
      return sxx;
   }

   private static Field method_34__Field_1awz7p0(Object var0, String var1, String var2) throws Exception {
      Class var3 = var2.isEmpty() ? (var0 instanceof Class var4 ? var4 : var0.getClass()) : method_34(var2);

      for (Class var7 = var3; var7 != null; var7 = var7.getSuperclass()) {
         try {
            Field var5 = var7.getDeclaredField(var1);
            if (!var5.trySetAccessible()) {
               throw new IllegalAccessException(ЕСO);
            }

            return var5;
         } catch (NoSuchFieldException var6) {
         }
      }

      throw new NoSuchFieldException(var1);
   }

   public Object method_34(String var1, JsonArray var2, JsonArray var3) throws Exception {
      Class[] var4 = this.method_34(var2);
      Constructor var5 = method_34(var1).getDeclaredConstructor(var4);
      if (!var5.trySetAccessible()) {
         throw new IllegalAccessException(ЕСъ);
      } else {
         return var5.newInstance(this.method_34(var3, var4));
      }
   }

   private static JsonObject method_34(String var0, Class<?> var1, Class<?> var2, Class<?>[] var3, int var4) {
      JsonObject var5 = new JsonObject();
      var5.addProperty(ЕСя, var0);
      var5.addProperty(ЕС5, var1.getName());
      var5.addProperty(ЕСэ, var2.getTypeName());
      var5.addProperty(ЕС2, Modifier.toString(var4));
      JsonArray var6 = new JsonArray();

      for (Class var10 : var3) {
         var6.add(var10.getTypeName());
      }

      var5.add(ЕС6, var6);
      return var5;
   }

   public void method_34_43d(String var1) {
      this.л.remove(var1);
   }

   public Object method_34__Object_yenjub(Object var1, String var2, String var3) throws Exception {
      Field var4 = method_34__Field_1awz7p0(var1, var2, var3);
      return var4.get(Modifier.isStatic(var4.getModifiers()) ? null : var1);
   }

   public void СЦ() {
      this.л.clear();
   }

   public JsonElement з(Object var1) {
      if (var1 == null) {
         return JsonNull.INSTANCE;
      } else if (var1 instanceof JsonElement) {
         return (JsonElement)var1;
      } else if (var1 instanceof String var10) {
         return new JsonPrimitive(var10);
      } else if (var1 instanceof Character var9) {
         return new JsonPrimitive(var9);
      } else if (var1 instanceof Boolean var8) {
         return new JsonPrimitive(var8);
      } else if (var1 instanceof Number var7) {
         return (var7 instanceof Double || var7 instanceof Float) && !Double.isFinite(var7.doubleValue())
            ? new JsonPrimitive(var7.toString())
            : new JsonPrimitive(var7);
      } else if (var1 instanceof Enum var6) {
         return new JsonPrimitive(var6.name());
      } else if (var1 instanceof UUID var5) {
         return new JsonPrimitive(var5.toString());
      } else {
         String var2 = null;

         for (Entry var4 : this.л.entrySet()) {
            if (var4.getValue() == var1) {
               var2 = (String)var4.getKey();
               break;
            }
         }

         if (var2 == null) {
            var2 = "o" + ++this.хТ;
            this.л.put(var2, var1);
         }

         JsonObject var12 = new JsonObject();
         var12.addProperty(Еб3, var2);
         var12.addProperty(Еб衣, var1 instanceof Class var13 ? var13.getName() : var1.getClass().getName());
         if (var1 instanceof Collection var14) {
            var12.addProperty(ЕбХ, var14.size());
         }

         if (var1 instanceof Map var15) {
            var12.addProperty(Еб1, var15.size());
         }

         if (var1.getClass().isArray()) {
            var12.addProperty(Ебн, Array.getLength(var1));
         }

         return var12;
      }
   }

   public Object method_34(JsonElement var1, Class<?> var2) {
      if (var1 != null && !var1.isJsonNull()) {
         if (var1.isJsonObject() && var1.getAsJsonObject().has(ЕСЭ)) {
            Object var10 = this.з(var1.getAsJsonObject().get(ЕСЙ).getAsString());
            if (!var2.isInstance(var10)) {
               throw new IllegalArgumentException("Reference is not a " + var2.getName());
            } else {
               return var10;
            }
         } else if (var2 == JsonObject.class) {
            return var1.getAsJsonObject();
         } else if (var2 == JsonArray.class) {
            return var1.getAsJsonArray();
         } else if (var2 == JsonElement.class) {
            return var1;
         } else if (var2 == String.class || var2 == CharSequence.class) {
            return var1.getAsString();
         } else if (var2 == boolean.class || var2 == Boolean.class) {
            return var1.getAsBoolean();
         } else if (var2 == int.class || var2 == Integer.class) {
            return var1.getAsInt();
         } else if (var2 == long.class || var2 == Long.class) {
            return var1.getAsLong();
         } else if (var2 == double.class || var2 == Double.class) {
            return var1.getAsDouble();
         } else if (var2 == float.class || var2 == Float.class) {
            return var1.getAsFloat();
         } else if (var2 == short.class || var2 == Short.class) {
            return var1.getAsShort();
         } else if (var2 == byte.class || var2 == Byte.class) {
            return var1.getAsByte();
         } else if (var2 == char.class || var2 == Character.class) {
            String var9 = var1.getAsString();
            if (var9.length() != 1) {
               throw new IllegalArgumentException(ЕСФ);
            } else {
               return var9.charAt(0);
            }
         } else if (var2 == UUID.class) {
            return UUID.fromString(var1.getAsString());
         } else if (var2.isEnum()) {
            return Enum.valueOf(var2.asSubclass(Enum.class), var1.getAsString());
         } else if (var2.isArray()) {
            JsonArray var8 = var1.getAsJsonArray();
            Object var11 = Array.newInstance(var2.getComponentType(), var8.size());

            for (int var12 = 0; var12 < var8.size(); var12++) {
               Array.set(var11, var12, this.method_34(var8.get(var12), var2.getComponentType()));
            }

            return var11;
         } else if (var2 != Object.class) {
            if (var2 == List.class || var2 == Collection.class) {
               return this.method_34(var1, Object.class);
            } else if (var2 == Map.class) {
               return this.method_34(var1, Object.class);
            } else {
               throw new IllegalArgumentException("Use an object handle for " + var2.getName());
            }
         } else if (var1.isJsonPrimitive()) {
            JsonPrimitive var7 = var1.getAsJsonPrimitive();
            return var7.isBoolean() ? var7.getAsBoolean() : (var7.isNumber() ? var7.getAsDouble() : var7.getAsString());
         } else if (!var1.isJsonArray()) {
            LinkedHashMap var6 = new LinkedHashMap();
            var1.getAsJsonObject().entrySet().forEach(var2x -> var6.put(var2x.getKey(), this.method_34((JsonElement)var2x.getValue(), Object.class)));
            return var6;
         } else {
            ArrayList var3 = new ArrayList();

            for (JsonElement var5 : var1.getAsJsonArray()) {
               var3.add(this.method_34(var5, Object.class));
            }

            return var3;
         }
      } else if (var2.isPrimitive()) {
         throw new IllegalArgumentException("Null for primitive " + var2);
      } else {
         return null;
      }
   }

   public JsonObject method_34(Object var1, int var2, int var3) {
      JsonObject var4 = new JsonObject();
      JsonArray var5 = new JsonArray();
      if (var1 instanceof Map<?, ?> var6) {
         int var8 = 0;

         for (Entry<?, ?> var10 : var6.entrySet()) {
            if (var8++ >= var2) {
               if (var5.size() >= var3) {
                  break;
               }

               JsonObject var11 = new JsonObject();
               var11.add(ЕС8, this.з(var10.getKey()));
               var11.add(ЕСю, this.з(var10.getValue()));
               var5.add(var11);
            }
         }

         var4.addProperty(ЕСм, var6.size());
      } else if (var1 instanceof Collection var7) {
         int var12 = 0;

         for (Object var16 : var7) {
            if (var12++ >= var2) {
               if (var5.size() >= var3) {
                  break;
               }

               var5.add(this.з(var16));
            }
         }

         var4.addProperty(ЕСь, var7.size());
      } else {
         if (!var1.getClass().isArray()) {
            throw new IllegalArgumentException(ЕСе);
         }

         int var13 = Array.getLength(var1);

         for (int var15 = var2; var15 < Math.min(var13, var2 + var3); var15++) {
            var5.add(this.з(Array.get(var1, var15)));
         }

         var4.addProperty(ЕСи, var13);
      }

      var4.add(ЕСМ, var5);
      return var4;
   }

   private Object[] method_34(JsonArray var1, Class<?>[] var2) {
      if (var1.size() != var2.length) {
         throw new IllegalArgumentException(ЕСЮ);
      } else {
         Object[] var3 = new Object[var2.length];

         for (int var4 = 0; var4 < var3.length; var4++) {
            var3[var4] = this.method_34(var1.get(var4), var2[var4]);
         }

         return var3;
      }
   }

   public static Class<?> method_34(String var0) throws ClassNotFoundException {
      return switch (var0) {
         case "boolean" -> boolean.class;
         case "byte" -> byte.class;
         case "short" -> short.class;
         case "int" -> int.class;
         case "long" -> long.class;
         case "float" -> float.class;
         case "double" -> double.class;
         case "char" -> char.class;
         default -> {
            if (var0.endsWith(ЕСЗ)) {
               yield Array.newInstance(method_34(var0.substring(0, var0.length() - 2)), 0).getClass();
            } else {
               if (!var0.startsWith(ЕСН)
                  && !var0.startsWith(ЕСЩ)
                  && !var0.startsWith(ЕСа)
                  && !var0.startsWith(ЕСс)
                  && !var0.startsWith(ЕСх)
                  && !var0.startsWith(ЕС必)
                  && !var0.startsWith(ЕСП)
                  && !var0.startsWith(ЕСф)
                  && !Set.of(ЕСл, ЕСД, ЕСШ, ЕСР, ЕСз, ЕСр, ЕСГ, ЕСт, ЕСА, ЕСг, ЕСЖ).contains(var0)) {
                  throw new IllegalArgumentException("Class must belong to the client API: " + var0);
               }

               yield Class.forName(var0, false, ScriptObjectInspector.class.getClassLoader());
            }
         }
      };
   }

   public JsonObject method_34(String var1, int var2, int var3) throws Exception {
      if (this.Зд == null) {
         TreeSet var4 = new TreeSet();

         for (Class var6 : List.of(DimasikClient.class, Minecraft.class, Packet.class)) {
            CodeSource var7 = var6.getProtectionDomain().getCodeSource();
            if (var7 != null) {
               Path var8 = Paths.get(var7.getLocation().toURI());
               if (Files.isDirectory(var8)) {
                  try (Stream<Path> var9 = Files.walk(var8)) {
                     var9.filter(var0 -> var0.toString().endsWith(ЕСК)).forEach(var2x -> Я(var4, var8.relativize(var2x).toString()));
                  }
               } else {
                  try (ZipFile var19 = new ZipFile(var8.toFile())) {
                     var19.stream().forEach(var1x -> Я(var4, var1x.getName()));
                  }
               }
            }
         }

         this.Зд = List.copyOf(var4);
      }

      List<String> var16 = this.Зд.stream().filter(var1xx -> var1xx.toLowerCase(Locale.ROOT).contains(var1)).toList();
      JsonObject var17 = new JsonObject();
      var17.addProperty(ЕСч, var16.size());
      JsonArray var18 = new JsonArray();
      var16.stream().skip((long)var2).limit((long)var3).forEach(var18::add);
      var17.add(ЕСп, var18);
      return var17;
   }

   private static JsonArray method_34(JsonArray var0, int var1, int var2) {
      JsonArray var3 = new JsonArray();

      for (int var4 = var1; var4 < Math.min(var0.size(), var1 + var2); var4++) {
         var3.add(var0.get(var4));
      }

      return var3;
   }

   private Class<?>[] method_34(JsonArray var1) throws ClassNotFoundException {
      Class[] var2 = new Class[var1.size()];

      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = method_34(var1.get(var3).getAsString());
      }

      return var2;
   }

   public Object з(String var1) {
      Object var2 = this.л.get(var1);
      if (var2 == null) {
         throw new IllegalArgumentException("Unknown/expired handle: " + var1);
      } else {
         return var2;
      }
   }

   private static void Я(Set<String> var0, String var1) {
      String var2 = var1.replace('\\', '/');
      if (var2.endsWith(ЕСЫ) && (var2.startsWith(ЕС诶) || var2.startsWith(ЕСБ) || var2.startsWith(ЕС西))) {
         var0.add(var2.substring(0, var2.length() - 6).replace('/', '.'));
      }
   }

   public Object method_34(Object var1, String var2, JsonArray var3, JsonArray var4) throws Exception {
      Class var5 = var1 instanceof Class var6 ? var6 : var1.getClass();
      Class[] var11 = this.method_34(var3);
      Method var7 = null;

      for (Class var8 = var5; var8 != null && var7 == null; var8 = var8.getSuperclass()) {
         try {
            var7 = var8.getDeclaredMethod(var2, var11);
         } catch (NoSuchMethodException var10) {
         }
      }

      if (var7 == null) {
         var7 = var5.getMethod(var2, var11);
      }

      if (!var7.trySetAccessible()) {
         throw new IllegalAccessException(ЕСЛ);
      } else {
         Object var12 = Modifier.isStatic(var7.getModifiers()) ? null : var1;
         return var7.invoke(var12, this.method_34(var4, var11));
      }
   }

   public void method_34(Object var1, String var2, String var3, JsonElement var4) throws Exception {
      Field var5 = method_34__Field_1awz7p0(var1, var2, var3);
      var5.set(Modifier.isStatic(var5.getModifiers()) ? null : var1, this.method_34(var4, var5.getType()));
   }
}

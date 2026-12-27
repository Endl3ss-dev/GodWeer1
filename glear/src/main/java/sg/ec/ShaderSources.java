package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.preprocessor.GlslPreprocessor;
import com.mojang.blaze3d.shaders.ShaderSource;
import com.mojang.blaze3d.shaders.ShaderType;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.resources.Identifier;

public final class ShaderSources {
   private static final String ЗOш = new String(".vsh");
   private static final String ЗOц = new String(".fsh");
   private static final String ЗТЕ = new String("/");
   private static final String ЗТЗ = new String(".");
   private static final String ЗТН = new String("..");
   private static final String ЗТЩ = new String("Shader path escapes its namespace");
   private static final String ЗТа = new String("/");
   private static final ShaderSource SOURCE = ShaderSources::loadSource;

   private static String normalizePath(String path) {
      Deque var1 = new ArrayDeque();

      for (String sx : path.replace('\\', '/').split(ЗТЕ)) {
         if (!sx.isEmpty() && !sx.equals(ЗТЗ)) {
            if (sx.equals(ЗТН)) {
               if (var1.isEmpty()) {
                  throw new IllegalArgumentException(ЗТЩ);
               }

               var1.removeLast();
            } else {
               var1.addLast(sx);
            }
         }
      }

      return String.join(ЗТа, var1);
   }

   public static ShaderSource get() {
      return SOURCE;
   }

   private ShaderSources() {
   }

   private static String readSource(String namespace, String path) {
      String var2 = "/assets/" + namespace + "/shaders/" + path;

      try {
         String var5;
         try (InputStream var3 = ShaderSources.class.getResourceAsStream(var2)) {
            if (var3 == null) {
               return null;
            }

            try (InputStream var4 = HasherUtils.openResource(var3, namespace + ":shaders/" + path)) {
               var5 = new String(var4.readAllBytes(), StandardCharsets.UTF_8);
            }
         }

         return var5;
      } catch (GeneralSecurityException | IOException var111) {
         return null;
      }
   }

   private static String loadSource(final Identifier shaderId, ShaderType shaderType) {
      String var2 = shaderType == ShaderType.VERTEX ? ЗOш : ЗOц;
      String var3 = normalizePath(shaderId.getPath() + var2);
      String var4 = readSource(shaderId.getNamespace(), var3);
      if (var4 == null) {
         return null;
      } else {
         int var5 = var3.lastIndexOf(47);
         final String var6 = var5 < 0 ? "" : var3.substring(0, var5 + 1);
         GlslPreprocessor var7 = new GlslPreprocessor() {
            private final Set<String> Ел = new HashSet<>();

            public String applyImport(boolean relative, String path) {
               Identifier var3;
               String sx;
               try {
                  if (relative) {
                     var3 = shaderId;
                     sx = ShaderSources.normalizePath(var6 + path);
                  } else {
                     var3 = Identifier.parse(path);
                     sx = ShaderSources.normalizePath("include/" + var3.getPath());
                  }
               } catch (RuntimeException var7) {
                  return "#error " + var7.getMessage();
               }

               String sxx = var3.getNamespace() + ":" + sx;
               if (!this.Ел.add(sxx)) {
                  return null;
               } else {
                  String sxxx = ShaderSources.readSource(var3.getNamespace(), sx);
                  return sxxx == null ? "#error Missing GLSL import " + sxx : sxxx;
               }
            }
         };
         return ShaderDepthCompatibility.injectDepthMacro(shaderId, String.join("", var7.process(var4)));
      }
   }
}

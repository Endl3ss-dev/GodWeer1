package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.security.CodeSource;

public final class CodeSourceResourceLoader {
   private static final ClassValue<URL> З = new ClassValue<URL>() {
      private static final String аИъ = new String("/");

      protected URL computeValue(Class<?> var1) {
         CodeSource var2 = var1.getProtectionDomain().getCodeSource();
         if (var2 != null && var2.getLocation() != null) {
            URL sx = var2.getLocation();

            try {
               return sx.toExternalForm().endsWith(аИъ) ? sx : URI.create("jar:" + sx.toExternalForm() + "!/").toURL();
            } catch (MalformedURLException var5) {
               throw new IllegalStateException("Invalid code source for " + var1.getName(), var5);
            }
         } else {
            throw new IllegalStateException("No code source for " + var1.getName());
         }
      }
   };

   public static InputStream openResource(Class<?> var0, String var1) {
      try {
         URL var2 = new URL(З.get(var0), var1);
         URLConnection sx = var2.openConnection();
         sx.setUseCaches(false);
         return sx.getInputStream();
      } catch (FileNotFoundException var4) {
         return null;
      } catch (IOException var51) {
         throw new UncheckedIOException("Cannot read " + var1 + " from " + var0.getName(), var51);
      }
   }

   private CodeSourceResourceLoader() {
   }
}

package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import dimasik.script.api.Script;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.lang.reflect.Constructor;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import javax.lang.model.SourceVersion;
import org.objectweb.asm.ClassReader;

public final class ScriptSourceFiles {
   private static final String SCRIPT_TYPE = "dimasik/script/api/Script";

   private ScriptSourceFiles() {
      throw new UnsupportedOperationException("Utility class");
   }

   public static boolean isJavaSourceName(String name) {
      if (name != null && name.endsWith(".java")) {
         String simple = name.substring(0, name.length() - 5);
         return SourceVersion.isIdentifier(simple) && !SourceVersion.isKeyword(simple);
      } else {
         return false;
      }
   }

   public static Path resolveSourceFile(Path directory, String name) {
      Objects.requireNonNull(directory, "directory");
      if (!isJavaSourceName(name)) {
         throw new IllegalArgumentException("Invalid Java source filename: " + name);
      } else {
         Path root = directory.toAbsolutePath().normalize();
         Path result = root.resolve(name).normalize();
         if (!result.getParent().equals(root)) {
            throw new IllegalArgumentException("Source filename escapes directory: " + name);
         } else {
            return result;
         }
      }
   }

   public static String readSource(Path source) {
      try {
         return Files.readString(source, StandardCharsets.UTF_8);
      } catch (IOException var2) {
         throw new UncheckedIOException("Cannot read script source: " + source, var2);
      }
   }

   public static String findEntryPoint(String sourceName, Map<String, byte[]> classes) {
      if (!isJavaSourceName(sourceName)) {
         throw new IllegalArgumentException("Invalid Java source filename: " + sourceName);
      } else {
         Objects.requireNonNull(classes, "classes");
         Map<String, ClassReader> headers = new HashMap<>();

         for (Entry<String, byte[]> entry : classes.entrySet()) {
            ClassReader header = new ClassReader(entry.getValue());
            if (!header.getClassName().replace('/', '.').equals(entry.getKey())) {
               throw new IllegalArgumentException("Class name differs from bytecode: " + entry.getKey());
            }

            headers.put(header.getClassName(), header);
         }

         String preferred = sourceName.substring(0, sourceName.length() - 5);
         ArrayList<String> candidates = new ArrayList<>();

         for (ClassReader header : headers.values()) {
            if ((header.getAccess() & 1536) == 0 && extendsScript(header.getClassName(), headers, new HashSet<>())) {
               String binaryName = header.getClassName().replace('/', '.');
               if (binaryName.substring(binaryName.lastIndexOf(46) + 1).equals(preferred)) {
                  return binaryName;
               }

               candidates.add(binaryName);
            }
         }

         if (candidates.size() != 1) {
            candidates.sort(String::compareTo);
            throw new IllegalArgumentException("Expected one Script entry point for " + sourceName + ": " + candidates);
         } else {
            return candidates.getFirst();
         }
      }
   }

   private static boolean extendsScript(String name, Map<String, ClassReader> headers, Set<String> visited) {
      if ("dimasik/script/api/Script".equals(name)) {
         return true;
      } else if (name != null && visited.add(name)) {
         ClassReader header = headers.get(name);
         return header != null && extendsScript(header.getSuperName(), headers, visited);
      } else {
         return false;
      }
   }

   public static Constructor<? extends Script> constructorOf(String entry, Map<String, byte[]> classes) throws ReflectiveOperationException {
      if (!classes.containsKey(entry)) {
         throw new ClassNotFoundException("Script entry not present in compiled classes: " + entry);
      } else {
         ClassLoader loader = ScriptBytecodeSandbox.createClassLoader(classes);
         Class<? extends Script> type = Class.forName(entry, false, loader).asSubclass(Script.class);
         return type.getConstructor();
      }
   }
}

package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

public final class ScriptArchive {
   public static final int MAX_ENTRY_BYTES = 4194304;
   public static final int Па = 0;
   private static final String MIXIN_PREFIX = new String("mixin/");
   private static final String MIXIN_DISABLED_MESSAGE = new String("User mixins are disabled; use built-in client hooks and the script API");
   private static final String PATH_PATTERN = new String("[a-zA-Z0-9_./-]+");
   private static final String PARENT_MARKER = new String("..");
   private static final String EMPTY_SEGMENT = new String("//");
   private static final String JAVA_PREFIX = new String("java/");
   private static final String RESOURCES_PREFIX = new String("resources/");
   private static final String JAVA_PATH_PREFIX = new String("java/");
   private static final String JAVA_EXTENSION = new String(".java");
   private static final String JAVA_ONLY_MESSAGE = new String("Only Java sources are loaded");
   private static final long MAX_ARCHIVE_FILE_BYTES = 16777216L;
   private static final String ARCHIVE_FILE_LIMIT_MESSAGE = new String("Jar is larger than 16 MiB");
   private static final String ENTRY_COUNT_MESSAGE = new String("Too many archive entries");
   private static final int ENTRY_PROBE_BYTES = 4194305;
   private static final int MAX_READ_ENTRY_BYTES = 4194304;
   private static final int MAX_READ_TOTAL_BYTES = 16777216;
   private static final String READ_LIMIT_MESSAGE = new String("Archive limit exceeded");
   private static final String METADATA_PREFIX = new String("META-INF/");
   private static final String WRITE_ENTRY_COUNT_MESSAGE = new String("Too many files");
   private static final int MAX_WRITE_ENTRY_BYTES = 4194304;
   private static final int MAX_WRITE_TOTAL_BYTES = 16777216;
   private static final String WRITE_LIMIT_MESSAGE = new String("Archive limit exceeded");
   private static final String TEMP_PREFIX = new String(".script-");
   private static final String TEMP_SUFFIX = new String(".tmp");
   private static final String SOURCE_EXTENSION = new String(".java");

   public static Map<String, String> extractJavaSources(Map<String, byte[]> entries, String prefix) {
      Map sources = new LinkedHashMap();
      entries.forEach((name, bytes) -> {
         if (name.startsWith(prefix) && name.endsWith(SOURCE_EXTENSION)) {
            sources.put(name.substring(prefix.length()), new String(bytes, StandardCharsets.UTF_8));
         }
      });
      return sources;
   }

   public static void write(Path target, Map<String, byte[]> entries) throws IOException {
      int totalBytes = 0;
      if (entries.size() > 256) {
         throw new IOException(WRITE_ENTRY_COUNT_MESSAGE);
      } else {
         for (Entry validationEntry : entries.entrySet()) {
            validatePath((String)validationEntry.getKey());
            totalBytes += ((byte[])validationEntry.getValue()).length;
            if (((byte[])validationEntry.getValue()).length > 4194304 || totalBytes > 16777216) {
               throw new IOException(WRITE_LIMIT_MESSAGE);
            }
         }

         Path temporary = Files.createTempFile(target.getParent(), TEMP_PREFIX, TEMP_SUFFIX);

         try {
            try (ZipOutputStream zip = new ZipOutputStream(Files.newOutputStream(temporary))) {
               for (Entry writeEntry : entries.entrySet()) {
                  zip.putNextEntry(new ZipEntry((String)writeEntry.getKey()));
                  zip.write((byte[])writeEntry.getValue());
                  zip.closeEntry();
               }
            }

            try {
               Files.move(temporary, target, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException var13) {
               Files.move(temporary, target, StandardCopyOption.REPLACE_EXISTING);
            }
         } finally {
            Files.deleteIfExists(temporary);
         }
      }
   }

   public static Map<String, byte[]> read(Path path) throws IOException {
      if (Files.size(path) > 16777216L) {
         throw new IOException(ARCHIVE_FILE_LIMIT_MESSAGE);
      } else {
         LinkedHashMap entries = new LinkedHashMap();
         int totalBytes = 0;
         int entryCount = 0;

         ZipEntry entry;
         try (ZipInputStream zip = new ZipInputStream(Files.newInputStream(path))) {
            while ((entry = zip.getNextEntry()) != null) {
               if (++entryCount > 256) {
                  throw new IOException(ENTRY_COUNT_MESSAGE);
               }

               if (!entry.isDirectory()) {
                  String name = entry.getName();
                  byte[] bytes = zip.readNBytes(4194305);
                  totalBytes += bytes.length;
                  if (bytes.length > 4194304 || totalBytes > 16777216 || entries.size() >= 256) {
                     throw new IOException(READ_LIMIT_MESSAGE);
                  }

                  if (!name.startsWith(METADATA_PREFIX)) {
                     validatePath(name);
                     if (entries.put(name, bytes) != null) {
                        throw new IOException("Duplicate entry: " + name);
                     }
                  }
               }
            }
         }

         return entries;
      }
   }

   public static String validatePath(String name) {
      if (name != null && name.startsWith(MIXIN_PREFIX)) {
         throw new IllegalArgumentException(MIXIN_DISABLED_MESSAGE);
      } else if (name != null
         && name.length() <= 240
         && name.matches(PATH_PATTERN)
         && !name.contains(PARENT_MARKER)
         && !name.contains(EMPTY_SEGMENT)
         && (name.startsWith(JAVA_PREFIX) || name.startsWith(RESOURCES_PREFIX))) {
         if (name.startsWith(JAVA_PATH_PREFIX) && !name.endsWith(JAVA_EXTENSION)) {
            throw new IllegalArgumentException(JAVA_ONLY_MESSAGE);
         } else {
            return name;
         }
      } else {
         throw new IllegalArgumentException("Invalid jar path: " + name);
      }
   }
}

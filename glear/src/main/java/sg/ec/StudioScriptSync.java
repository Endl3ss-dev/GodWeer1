package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.util.HexFormat;
public final class StudioScriptSync {
   private static final String UPLOAD_SCRIPT_KEY = new String("script");
   private static final String UPLOAD_ID_KEY = new String("id");
   private static final String DELIVERY_ID_KEY = new String("id");
   private static final String FILENAME_KEY = new String("filename");
   private static final String SCRIPT_KEY = new String("script");
   private static final String SOURCE_KEY = new String("source");
   private static final String DELIVERY_ID_PATTERN = new String("[a-f0-9]{32}");
   private static final String SCRIPT_ID_PATTERN = new String("[a-f0-9]{32}");
   private static final String INVALID_DELIVERY_MESSAGE = new String("Некорректное имя доставки");
   private static final int MAX_SOURCE_BYTES = 524288;
   private static final String SOURCE_TOO_LARGE_MESSAGE = new String("Исходник превышает 512 КиБ");
   private static final String STUDIO_DIRECTORY = new String(".studio");
   private static final String STUDIO_LINK_MESSAGE = new String("Папка синхронизации не может быть ссылкой");
   private static final String INDEX_FILENAME = new String("files.json");
   private static final String INDEX_LINK_MESSAGE = new String("Индекс синхронизации не может быть ссылкой");
   private static final long MAX_INDEX_BYTES = 262144L;
   private static final String INVALID_INDEX_MESSAGE = new String("Индекс синхронизации повреждён");
   private static final String UPLOAD_CONFLICT_STATE = new String("conflict");
   private static final String UPLOAD_CONFLICT_MESSAGE = new String("Локальный файл уже изменён");
   private static final String OWNER_PRESENT_KEY = new String("owner");
   private static final String OWNER_VALUE_KEY = new String("owner");
   private static final String SCRIPT_PRESENT_KEY = new String("script");
   private static final String SCRIPT_VALUE_KEY = new String("script");
   private static final String REVISION_PRESENT_KEY = new String("revision");
   private static final String CURRENT_REVISION_KEY = new String("revision");
   private static final String INCOMING_REVISION_KEY = new String("revision");
   private static final String NEWER_APPLIED_STATE = new String("applied");
   private static final String NEWER_APPLIED_MESSAGE = new String("Более новая версия уже доставлена");
   private static final String HASH_PRESENT_KEY = new String("sha256");
   private static final String HASH_VALUE_KEY = new String("sha256");
   private static final String CONFLICTS_DIRECTORY = new String("conflicts");
   private static final String CONFLICTS_LINK_MESSAGE = new String("Папка конфликтов не может быть ссылкой");
   private static final String DELIVERY_CONFLICT_STATE = new String("conflict");
   private static final String CONFLICT_MESSAGE_PREFIX = new String("Локальные правки сохранены; версия сайта: .studio/conflicts/Incoming_");
   private static final String CONFLICT_MESSAGE_CLASS_PREFIX = new String(".java (класс ");
   private static final String INDEX_OWNER_KEY = new String("owner");
   private static final String INDEX_SCRIPT_KEY = new String("script");
   private static final String INDEX_HASH_KEY = new String("sha256");
   private static final String INDEX_REVISION_KEY = new String("revision");
   private static final String DELIVERY_REVISION_KEY = new String("revision");
   private static final String INDEX_TEMP_PREFIX = new String("index-");
   private static final String TEMP_SUFFIX = new String(".tmp");
   private static final String APPLIED_STATE = new String("applied");
   private static final String APPLIED_MESSAGE = new String("Исходник доставлен. Включение — в клиенте.");
   private static final String RESULT_ID_KEY = new String("id");
   private static final String RESULT_STATE_KEY = new String("state");
   private static final String RESULT_DETAIL_KEY = new String("detail");
   private static final String HASH_ALGORITHM = new String("SHA-256");
   private static final String UPLOAD_MUTATION_ERROR = new String("Upload cannot modify local source");

   static void recordUpload(String owner, JsonObject upload) throws Exception {
      JsonObject delivery = upload.deepCopy();
      delivery.add(UPLOAD_SCRIPT_KEY, upload.get(UPLOAD_ID_KEY));
      processDelivery(owner, delivery, () -> {
         throw new IllegalStateException(UPLOAD_MUTATION_ERROR);
      }, true);
   }

   private static String sha256(String source) throws Exception {
      return HexFormat.of().formatHex(MessageDigest.getInstance(HASH_ALGORITHM).digest(source.getBytes(StandardCharsets.UTF_8)));
   }

   private static JsonObject processDelivery(String owner, JsonObject delivery, Runnable writeSource, boolean uploadOnly) throws Exception {
      String deliveryId = delivery.get(DELIVERY_ID_KEY).getAsString();
      String filename = delivery.get(FILENAME_KEY).getAsString();
      String scriptId = delivery.get(SCRIPT_KEY).getAsString();
      String incomingSource = delivery.get(SOURCE_KEY).getAsString();
      if (deliveryId.matches(DELIVERY_ID_PATTERN) && scriptId.matches(SCRIPT_ID_PATTERN) && ScriptSourceFiles.isJavaSourceName(filename)) {
         if (incomingSource.getBytes(StandardCharsets.UTF_8).length > 524288) {
            throw new IOException(Localization.translate(SOURCE_TOO_LARGE_MESSAGE));
         } else {
            Path studioDirectory = ScriptSourcePaths.getDirectory().resolve(STUDIO_DIRECTORY);
            if (Files.isSymbolicLink(studioDirectory)) {
               throw new IOException(Localization.translate(STUDIO_LINK_MESSAGE));
            } else {
               Files.createDirectories(studioDirectory);
               Path indexFile = studioDirectory.resolve(INDEX_FILENAME);
               if (Files.isSymbolicLink(indexFile)) {
                  throw new IOException(Localization.translate(INDEX_LINK_MESSAGE));
               } else {
                  JsonObject index = new JsonObject();
                  if (Files.exists(indexFile)) {
                     if (Files.size(indexFile) > 262144L) {
                        throw new IOException(Localization.translate(INVALID_INDEX_MESSAGE));
                     }

                     index = JsonParser.parseString(Files.readString(indexFile)).getAsJsonObject();
                  }

                  JsonObject previousEntry = index.has(filename) ? index.getAsJsonObject(filename) : new JsonObject();
                  Path sourceFile = ScriptSourcePaths.resolve(filename);
                  String localSource = Files.exists(sourceFile, LinkOption.NOFOLLOW_LINKS) ? ScriptSourceFiles.readSource(sourceFile) : null;
                  if (uploadOnly && !incomingSource.equals(localSource)) {
                     return result(deliveryId, UPLOAD_CONFLICT_STATE, Localization.translate(UPLOAD_CONFLICT_MESSAGE));
                  } else {
                     boolean sameOwnerAndScript = previousEntry.has(OWNER_PRESENT_KEY)
                        && previousEntry.get(OWNER_VALUE_KEY).getAsString().equals(owner)
                        && previousEntry.has(SCRIPT_PRESENT_KEY)
                        && previousEntry.get(SCRIPT_VALUE_KEY).getAsString().equals(scriptId);
                     if (uploadOnly) {
                        sameOwnerAndScript = true;
                     }

                     if (!uploadOnly
                        && sameOwnerAndScript
                        && previousEntry.has(REVISION_PRESENT_KEY)
                        && previousEntry.get(CURRENT_REVISION_KEY).getAsLong() > delivery.get(INCOMING_REVISION_KEY).getAsLong()) {
                        return result(deliveryId, NEWER_APPLIED_STATE, Localization.translate(NEWER_APPLIED_MESSAGE));
                     } else if (localSource == null
                        || sameOwnerAndScript
                           && (
                              localSource.equals(incomingSource)
                                 || previousEntry.has(HASH_PRESENT_KEY) && sha256(localSource).equals(previousEntry.get(HASH_VALUE_KEY).getAsString())
                           )) {
                        if (localSource == null || !localSource.equals(incomingSource)) {
                           writeSource.run();
                        }

                        JsonObject entry = new JsonObject();
                        entry.addProperty(INDEX_OWNER_KEY, owner);
                        entry.addProperty(INDEX_SCRIPT_KEY, scriptId);
                        entry.addProperty(INDEX_HASH_KEY, sha256(incomingSource));
                        entry.add(INDEX_REVISION_KEY, delivery.get(DELIVERY_REVISION_KEY));
                        index.add(filename, entry);
                        Path temporaryIndex = Files.createTempFile(studioDirectory, INDEX_TEMP_PREFIX, TEMP_SUFFIX);

                        try {
                           Files.writeString(temporaryIndex, index.toString());

                           try {
                              Files.move(temporaryIndex, indexFile, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                           } catch (AtomicMoveNotSupportedException var21) {
                              Files.move(temporaryIndex, indexFile, StandardCopyOption.REPLACE_EXISTING);
                           }
                        } finally {
                           Files.deleteIfExists(temporaryIndex);
                        }

                        return result(deliveryId, APPLIED_STATE, Localization.translate(APPLIED_MESSAGE));
                     } else {
                        Path conflictsDirectory = studioDirectory.resolve(CONFLICTS_DIRECTORY);
                        if (Files.isSymbolicLink(conflictsDirectory)) {
                           throw new IOException(Localization.translate(CONFLICTS_LINK_MESSAGE));
                        } else {
                           Files.createDirectories(conflictsDirectory);
                           ScriptSourceFiles.resolveSourceFile(conflictsDirectory, "Incoming_" + deliveryId + ".java");
                           return result(
                              deliveryId,
                              DELIVERY_CONFLICT_STATE,
                              Localization.translate(CONFLICT_MESSAGE_PREFIX)
                                 + deliveryId
                                 + Localization.translate(CONFLICT_MESSAGE_CLASS_PREFIX)
                                 + filename
                                 + ")"
                           );
                        }
                     }
                  }
               }
            }
         }
      } else {
         throw new IOException(Localization.translate(INVALID_DELIVERY_MESSAGE));
      }
   }

   static JsonObject result(String deliveryId, String state, String detail) {
      JsonObject response = new JsonObject();
      response.addProperty(RESULT_ID_KEY, deliveryId);
      response.addProperty(RESULT_STATE_KEY, state);
      response.addProperty(RESULT_DETAIL_KEY, detail);
      return response;
   }

   static JsonObject receive(String owner, JsonObject delivery, Runnable writeSource) throws Exception {
      return processDelivery(owner, delivery, writeSource, false);
   }
}

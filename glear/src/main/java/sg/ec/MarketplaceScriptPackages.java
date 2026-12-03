package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Stream;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.crypto.spec.PSource.PSpecified;
import org.objectweb.asm.ClassReader;
public final class MarketplaceScriptPackages {
   private static final int MAX_PACKAGE_BYTES = 9437184;
   private static final String UNUSED_NULL_STRING = null;
   private static final String PACKAGE_NAME_PATTERN = new String("(?:Market_[a-f0-9]{32}|[A-Za-z_][A-Za-z0-9_]{0,95})\\.dscript");
   private static final String USER_NAME_PATTERN = new String("[A-Za-z_][A-Za-z0-9_]{0,63}\\.dscript");
   private static final String LEGACY_NAME_PATTERN = new String("Market_[a-f0-9]{32}\\.dscript");
   private static final String INVALID_FILENAME_ERROR = new String("Invalid marketplace filename");
   private static final String SYMLINK_ERROR = new String("Symbolic links are not accepted");
   private static final String STUDIO_DIRECTORY = new String(".studio");
   private static final String INVALID_STUDIO_ERROR = new String("Invalid Studio directory");
   private static final String DEVICE_KEY_FILENAME = new String("market-device.json");
   private static final String INVALID_DEVICE_KEY_ERROR = new String("Invalid device key file");
   private static final String KEY_FACTORY_ALGORITHM = new String("RSA");
   private static final String PUBLIC_KEY_FIELD = new String("public");
   private static final String PRIVATE_KEY_FIELD = new String("private");
   private static final String KEY_GENERATOR_ALGORITHM = new String("RSA");
   private static final String STORED_PUBLIC_KEY_FIELD = new String("public");
   private static final String STORED_PRIVATE_KEY_FIELD = new String("private");
   private static final String ENCRYPT_TRANSFORMATION = new String("RSA/ECB/OAEPPadding");
   private static final String DECRYPT_TRANSFORMATION = new String("RSA/ECB/OAEPPadding");
   private static final String DELIVERY_ID_KEY = new String("id");
   private static final String DELIVERY_SCRIPT_KEY = new String("script");
   private static final String DELIVERY_FILENAME_KEY = new String("filename");
   private static final String DELIVERY_ID_PATTERN = new String("[a-f0-9]{32}");
   private static final String DELIVERY_SCRIPT_PATTERN = new String("[a-f0-9]{32}");
   private static final String INVALID_DELIVERY_ERROR = new String("Invalid delivery");
   private static final String COPIED_FORMAT_KEY = new String("format");
   private static final String COPIED_SCRIPT_KEY = new String("script");
   private static final String COPIED_REVISION_KEY = new String("revision");
   private static final String COPIED_NONCE_KEY = new String("nonce");
   private static final String COPIED_PAYLOAD_KEY = new String("payload");
   private static final String COPIED_WRAPPED_KEY_KEY = new String("wrappedKey");
   private static final String PACKAGE_OWNER_KEY = new String("owner");
   private static final String CURRENT_REVISION_KEY = new String("revision");
   private static final int MAX_INSTALLED_PACKAGE_BYTES = 9437184;
   private static final String INCOMING_REVISION_KEY = new String("revision");
   private static final String NEWER_APPLIED_STATE = new String("applied");
   private static final String NEWER_APPLIED_MESSAGE = new String("Установлена более новая версия");
   private static final String EXISTING_REVISION_KEY = new String("revision");
   private static final String STORED_REVISION_KEY = new String("revision");
   private static final String EXISTING_PAYLOAD_KEY = new String("payload");
   private static final String STORED_PAYLOAD_KEY = new String("payload");
   private static final String IDENTICAL_APPLIED_STATE = new String("applied");
   private static final String IDENTICAL_APPLIED_MESSAGE = new String("Версия уже установлена");
   private static final String APPLIED_STATE = new String("applied");
   private static final String INSTALLED_MESSAGE = new String("Защищённый скрипт установлен. Включите его в клиенте.");
   private static final String RENAMED_FROM_KEY = new String("renamedFrom");
   private static final String RENAMED_TO_KEY = new String("renamedTo");
   private static final String INVALID_MARKETPLACE_ERROR = new String("Invalid marketplace package");
   private static final String SIMPLE_CLASS_NAME_PATTERN = new String("[A-Za-z_][A-Za-z0-9_]{0,63}");
   private static final int MAX_OPEN_BYTES = 9437184;
   private static final long MAX_LEGACY_SCRIPTS = 64L;
   private static final int MAX_MIGRATION_BYTES = 9437184;
   private static final String FALLBACK_CLASS_NAME = new String("Script");
   private static final String SEARCH_SCRIPT_KEY = new String("script");
   private static final long MAX_SEARCH_PACKAGES = 128L;
   private static final int MAX_SEARCH_BYTES = 9437184;
   private static final String SEARCH_OWNER_KEY = new String("owner");
   private static final String INVALID_USER_FILENAME_ERROR = new String("Invalid marketplace filename");
   private static final String PACKAGE_EXTENSION = new String(".dscript");
   private static final String TOO_MANY_NAMES_ERROR = new String("Too many scripts with the same name");
   private static final String RENAME_ID_KEY = new String("id");
   private static final String RENAME_SCRIPT_KEY = new String("script");
   private static final String RENAME_LEGACY_KEY = new String("legacy");
   private static final String RENAME_FILENAME_KEY = new String("filename");
   private static final String RENAME_ID_PATTERN = new String("[a-f0-9]{32}");
   private static final String INVALID_RENAME_ERROR = new String("Invalid rename delivery");
   private static final String ALREADY_RENAMED_STATE = new String("applied");
   private static final String ALREADY_RENAMED_MESSAGE = new String("Старое имя уже обновлено");
   private static final String LEGACY_SCRIPT_KEY = new String("script");
   private static final int MAX_RENAME_BYTES = 9437184;
   private static final String LEGACY_OWNER_KEY = new String("owner");
   private static final String LEGACY_IDENTITY_ERROR = new String("Legacy package identity mismatch");
   private static final String RENAMED_STATE = new String("applied");
   private static final String RENAMED_MESSAGE = new String("Имя marketplace-скрипта обновлено");
   private static final String RENAME_FROM_KEY = new String("renamedFrom");
   private static final String RENAME_TO_KEY = new String("renamedTo");
   private static final String FORMAT_KEY = new String("format");
   private static final String CURRENT_FORMAT = new String("dimasik-market-v3");
   private static final String LEGACY_FORMAT_ERROR = new String(
      "Старый пакет без привязки к аккаунту. Установите скрипт заново с сайта после обновления сервера."
   );
   private static final String LOGIN_PREFIX = new String("login:");
   private static final String OWNER_KEY = new String("owner");
   private static final String OWNER_MISMATCH_MESSAGE = new String("Скрипт установлен другим профилем. Установите его с сайта под своим логином.");
   private static final String SCRIPT_KEY = new String("script");
   private static final String REVISION_KEY = new String("revision");
   private static final String SCRIPT_ID_PATTERN = new String("[a-f0-9]{32}");
   private static final String INVALID_PACKAGE_ERROR = new String("Invalid package");
   private static final int MAX_JSON_CHARACTERS = 9437184;
   private static final String NONCE_KEY = new String("nonce");
   private static final String WRAPPED_KEY_KEY = new String("wrappedKey");
   private static final String PAYLOAD_KEY = new String("payload");
   private static final String PACKAGE_SIZE_ERROR = new String("Package size limit");
   private static final int MAX_CIPHERTEXT_BYTES = 6291472;
   private static final String UNWRAP_TRANSFORMATION = new String("RSA/ECB/OAEPPadding");
   private static final String INVALID_KEY_ERROR = new String("Invalid package key");
   private static final String PAYLOAD_TRANSFORMATION = new String("AES/GCM/NoPadding");
   private static final String PAYLOAD_KEY_ALGORITHM = new String("AES");
   private static final String RECIPIENT_KEY = new String("recipient");
   private static final String RECIPIENT_MISMATCH_MESSAGE = new String("Этот скрипт выдан другому аккаунту. Копирование файла не переносит доступ.");
   private static final String ACCESS_EXPIRY_KEY = new String("accessExpires");
   private static final String INVALID_EXPIRY_ERROR = new String("Invalid access expiry");
   private static final String EXPIRED_ACCESS_MESSAGE = new String("Срок доступа к скрипту истёк. Активируйте новый код и установите скрипт с сайта заново.");
   private static final long MILLIS_PER_SECOND = 1000L;
   private static final String ENTRY_KEY = new String("entry");
   private static final String CLASSES_KEY = new String("classes");
   private static final String INVALID_ENTRYPOINT_ERROR = new String("Invalid entrypoint");
   private static final String BYTECODE_CLASS_NAME_PATTERN = new String("market\\.[A-Za-z0-9_$.]+");
   private static final String INVALID_BYTECODE_ERROR = new String("Invalid bytecode");
   private static final int MAX_CLASS_BYTES = 1048576;
   private static final int MAX_TOTAL_CLASS_BYTES = 4194304;
   private static final String REGULAR_FILE_ERROR = new String("Expected regular file");
   private static final String FILE_SIZE_ERROR = new String("File size limit");
   private static final String TEMP_PREFIX = new String(".market-");
   private static final String TEMP_SUFFIX = new String(".tmp");
   private static final String INVALID_TARGET_ERROR = new String("Invalid target");
   private static final String OAEP_DIGEST = new String("SHA-256");
   private static final String OAEP_MASK_GENERATOR = new String("MGF1");
   private static final OAEPParameterSpec OAEP_PARAMETERS = new OAEPParameterSpec(
      OAEP_DIGEST, OAEP_MASK_GENERATOR, MGF1ParameterSpec.SHA256, PSpecified.DEFAULT
   );

   static MarketplaceScriptPackages.ValidatedPackage open(Path directory, Path file, String owner) throws Exception {
      if (!isPackageFilename(file.getFileName().toString())) {
         throw new IOException(INVALID_MARKETPLACE_ERROR);
      } else {
         return validatePackage(directory, owner, readJson(file, 9437184));
      }
   }

   private static Path findInstalled(Path directory, String scriptId, String owner) {
      if (!Files.isDirectory(directory, LinkOption.NOFOLLOW_LINKS)) {
         return null;
      } else {
         try (Stream<Path> files = Files.list(directory)) {
            for (Path file : files.filter(var0x -> isPackageFilename(var0x.getFileName().toString()) && Files.isRegularFile(var0x, LinkOption.NOFOLLOW_LINKS))
               .sorted()
               .limit(128L)
               .toList()) {
               try {
                  JsonObject metadata = readJson(file, 9437184);
                  if (scriptId.equals(metadata.get(SEARCH_SCRIPT_KEY).getAsString()) && owner.equals(metadata.get(SEARCH_OWNER_KEY).getAsString())) {
                     return file;
                  }
               } catch (Exception var9) {
               }
            }
         } catch (IOException var11) {
         }

         return null;
      }
   }

   static String decryptDeviceValue(Path directory, String ciphertext) throws Exception {
      Cipher cipher = Cipher.getInstance(DECRYPT_TRANSFORMATION);
      cipher.init(2, deviceKeyPair(directory).getPrivate(), OAEP_PARAMETERS);
      return new String(cipher.doFinal(Base64.getDecoder().decode(ciphertext)), StandardCharsets.US_ASCII);
   }

   private static boolean isUserFilename(String filename) {
      return filename != null && filename.matches(USER_NAME_PATTERN);
   }

   private static boolean isLegacyFilename(String filename) {
      return filename != null && filename.matches(LEGACY_NAME_PATTERN);
   }

   static String publicKey(Path directory) throws Exception {
      return Base64.getEncoder().encodeToString(deviceKeyPair(directory).getPublic().getEncoded());
   }

   static Map<String, String> migrateLegacyNames(Path directory, String owner) {
      LinkedHashMap renamed = new LinkedHashMap();
      if (owner != null && !owner.isBlank() && Files.isDirectory(directory, LinkOption.NOFOLLOW_LINKS)) {
         List<Path> legacyFiles;
         try (Stream<Path> files = Files.list(directory)) {
            legacyFiles = files.filter(var0x -> isLegacyFilename(var0x.getFileName().toString()) && Files.isRegularFile(var0x, LinkOption.NOFOLLOW_LINKS))
               .sorted()
               .limit(64L)
               .toList();
         } catch (IOException var15) {
            return renamed;
         }

         for (Path file : legacyFiles) {
            try {
               MarketplaceScriptPackages.ValidatedPackage verified = validatePackage(directory, owner, readJson(file, 9437184));
               String entry = verified.entry();
               String simpleName = entry.substring(entry.lastIndexOf(46) + 1);
               if (!simpleName.matches(SIMPLE_CLASS_NAME_PATTERN)) {
                  simpleName = FALLBACK_CLASS_NAME;
               }

               Path target = availableFilename(directory, simpleName + ".dscript", file);
               if (!target.equals(file)) {
                  try {
                     Files.move(file, target, StandardCopyOption.ATOMIC_MOVE);
                  } catch (AtomicMoveNotSupportedException var12) {
                     Files.move(file, target);
                  }

                  renamed.put(file.getFileName().toString(), target.getFileName().toString());
               }
            } catch (Exception var13) {
            }
         }

         return renamed;
      } else {
         return renamed;
      }
   }

   private static Path availableFilename(Path directory, String filename, Path existing) throws IOException {
      if (!isUserFilename(filename)) {
         throw new IOException(INVALID_USER_FILENAME_ERROR);
      } else {
         String stem = filename.substring(0, filename.length() - PACKAGE_EXTENSION.length());

         for (int suffix = 1; suffix <= 9999; suffix++) {
            String candidate = suffix == 1 ? filename : stem + "_" + suffix + ".dscript";
            Path file = resolve(directory, candidate);
            if (file.equals(existing) || !Files.exists(file, LinkOption.NOFOLLOW_LINKS)) {
               return file;
            }
         }

         throw new IOException(TOO_MANY_NAMES_ERROR);
      }
   }

   static JsonObject receive(Path directory, String owner, JsonObject delivery, Runnable beforeInstall) throws Exception {
      String deliveryId = delivery.get(DELIVERY_ID_KEY).getAsString();
      String scriptId = delivery.get(DELIVERY_SCRIPT_KEY).getAsString();
      String filename = delivery.get(DELIVERY_FILENAME_KEY).getAsString();
      if (deliveryId.matches(DELIVERY_ID_PATTERN) && scriptId.matches(DELIVERY_SCRIPT_PATTERN) && isUserFilename(filename)) {
         Path existingFile = findInstalled(directory, scriptId, owner);
         Path target = existingFile != null && !isLegacyFilename(existingFile.getFileName().toString())
            ? existingFile
            : availableFilename(directory, filename, existingFile);
         JsonObject metadata = new JsonObject();

         for (String key : List.of(COPIED_FORMAT_KEY, COPIED_SCRIPT_KEY, COPIED_REVISION_KEY, COPIED_NONCE_KEY, COPIED_PAYLOAD_KEY, COPIED_WRAPPED_KEY_KEY)) {
            metadata.add(key, delivery.get(key));
         }

         metadata.addProperty(PACKAGE_OWNER_KEY, owner);
         validatePackage(directory, owner, metadata);
         if (existingFile != null) {
            JsonObject existingMetadata = readJson(existingFile, 9437184);

            boolean existingValid;
            try {
               validatePackage(directory, owner, existingMetadata);
               existingValid = true;
            } catch (GeneralSecurityException | IOException var13) {
               existingValid = false;
            }

            if (existingValid && existingMetadata.get(CURRENT_REVISION_KEY).getAsLong() > delivery.get(INCOMING_REVISION_KEY).getAsLong()) {
               return StudioScriptSync.result(deliveryId, NEWER_APPLIED_STATE, Localization.translate(NEWER_APPLIED_MESSAGE));
            }

            if (existingValid
               && existingMetadata.get(EXISTING_REVISION_KEY).equals(metadata.get(STORED_REVISION_KEY))
               && existingMetadata.get(EXISTING_PAYLOAD_KEY).equals(metadata.get(STORED_PAYLOAD_KEY))
               && existingFile.equals(target)) {
               return StudioScriptSync.result(deliveryId, IDENTICAL_APPLIED_STATE, Localization.translate(IDENTICAL_APPLIED_MESSAGE));
            }
         }

         beforeInstall.run();
         writeAtomically(target, metadata.toString());
         JsonObject response = StudioScriptSync.result(deliveryId, APPLIED_STATE, Localization.translate(INSTALLED_MESSAGE));
         if (existingFile != null && !existingFile.equals(target)) {
            Files.deleteIfExists(existingFile);
            response.addProperty(RENAMED_FROM_KEY, existingFile.getFileName().toString());
            response.addProperty(RENAMED_TO_KEY, target.getFileName().toString());
         }

         return response;
      } else {
         throw new IOException(INVALID_DELIVERY_ERROR);
      }
   }

   private static void writeAtomically(Path target, String source) throws IOException {
      Path temporaryFile = Files.createTempFile(target.getParent(), TEMP_PREFIX, TEMP_SUFFIX);

      try {
         Files.writeString(temporaryFile, source);
         if (Files.isSymbolicLink(target)) {
            throw new IOException(INVALID_TARGET_ERROR);
         }

         try {
            Files.move(temporaryFile, target, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } catch (AtomicMoveNotSupportedException var7) {
            Files.move(temporaryFile, target, StandardCopyOption.REPLACE_EXISTING);
         }
      } finally {
         Files.deleteIfExists(temporaryFile);
      }
   }

   private static synchronized KeyPair deviceKeyPair(Path directory) throws Exception {
      Path studioDirectory = directory.resolve(STUDIO_DIRECTORY);
      if (Files.isSymbolicLink(studioDirectory)) {
         throw new IOException(INVALID_STUDIO_ERROR);
      } else {
         Files.createDirectories(studioDirectory);
         Path keyFile = studioDirectory.resolve(DEVICE_KEY_FILENAME);
         if (Files.isSymbolicLink(keyFile)) {
            throw new IOException(INVALID_DEVICE_KEY_ERROR);
         } else {
            KeyFactory factory = KeyFactory.getInstance(KEY_FACTORY_ALGORITHM);
            if (Files.exists(keyFile)) {
               JsonObject stored = readJson(keyFile, 4096);
               return new KeyPair(
                  factory.generatePublic(new X509EncodedKeySpec(decodeBase64(stored, PUBLIC_KEY_FIELD))),
                  factory.generatePrivate(new PKCS8EncodedKeySpec(decodeBase64(stored, PRIVATE_KEY_FIELD)))
               );
            } else {
               KeyPairGenerator generator = KeyPairGenerator.getInstance(KEY_GENERATOR_ALGORITHM);
               generator.initialize(2048);
               KeyPair pair = generator.generateKeyPair();
               JsonObject metadata = new JsonObject();
               metadata.addProperty(STORED_PUBLIC_KEY_FIELD, Base64.getEncoder().encodeToString(pair.getPublic().getEncoded()));
               metadata.addProperty(STORED_PRIVATE_KEY_FIELD, Base64.getEncoder().encodeToString(pair.getPrivate().getEncoded()));
               writeAtomically(keyFile, metadata.toString());
               return pair;
            }
         }
      }
   }

   private static byte[] decodeBase64(JsonObject object, String key) {
      return Base64.getDecoder().decode(object.get(key).getAsString());
   }

   static String encryptDeviceValue(Path directory, String plaintext) throws Exception {
      Cipher cipher = Cipher.getInstance(ENCRYPT_TRANSFORMATION);
      cipher.init(1, deviceKeyPair(directory).getPublic(), OAEP_PARAMETERS);
      return Base64.getEncoder().encodeToString(cipher.doFinal(plaintext.getBytes(StandardCharsets.US_ASCII)));
   }

   static JsonObject renameLegacy(Path directory, String owner, JsonObject delivery) throws Exception {
      String deliveryId = delivery.get(RENAME_ID_KEY).getAsString();
      String scriptId = delivery.get(RENAME_SCRIPT_KEY).getAsString();
      String legacyFilename = delivery.get(RENAME_LEGACY_KEY).getAsString();
      String filename = delivery.get(RENAME_FILENAME_KEY).getAsString();
      if (deliveryId.matches(RENAME_ID_PATTERN)
         && scriptId.equals(deliveryId)
         && legacyFilename.equals("Market_" + scriptId + ".dscript")
         && isUserFilename(filename)) {
         Path existingFile = resolve(directory, legacyFilename);
         if (!Files.isRegularFile(existingFile, LinkOption.NOFOLLOW_LINKS)) {
            return StudioScriptSync.result(deliveryId, ALREADY_RENAMED_STATE, Localization.translate(ALREADY_RENAMED_MESSAGE));
         } else {
            JsonObject metadata = readJson(existingFile, 9437184);
            if (scriptId.equals(metadata.get(LEGACY_SCRIPT_KEY).getAsString()) && owner.equals(metadata.get(LEGACY_OWNER_KEY).getAsString())) {
               Path target = availableFilename(directory, filename, existingFile);

               try {
                  Files.move(existingFile, target, StandardCopyOption.ATOMIC_MOVE);
               } catch (AtomicMoveNotSupportedException var11) {
                  Files.move(existingFile, target);
               }

               JsonObject response = StudioScriptSync.result(deliveryId, RENAMED_STATE, Localization.translate(RENAMED_MESSAGE));
               response.addProperty(RENAME_FROM_KEY, legacyFilename);
               response.addProperty(RENAME_TO_KEY, target.getFileName().toString());
               return response;
            } else {
               throw new IOException(LEGACY_IDENTITY_ERROR);
            }
         }
      } else {
         throw new IOException(INVALID_RENAME_ERROR);
      }
   }

   static boolean isPackageFilename(String filename) {
      return filename != null && filename.matches(PACKAGE_NAME_PATTERN);
   }

   private static MarketplaceScriptPackages.ValidatedPackage validatePackage(Path directory, String owner, JsonObject metadata) throws Exception {
      String format = metadata.get(FORMAT_KEY).getAsString();
      if (!CURRENT_FORMAT.equals(format)) {
         throw new IOException(Localization.translate(LEGACY_FORMAT_ERROR));
      } else if (owner != null && owner.startsWith(LOGIN_PREFIX) && owner.length() > 6 && owner.equals(metadata.get(OWNER_KEY).getAsString())) {
         String scriptId = metadata.get(SCRIPT_KEY).getAsString();
         long revision = metadata.get(REVISION_KEY).getAsLong();
         if (scriptId.matches(SCRIPT_ID_PATTERN) && revision >= 1L && metadata.toString().length() <= 9437184) {
            byte[] nonce = decodeBase64(metadata, NONCE_KEY);
            byte[] wrappedKey = decodeBase64(metadata, WRAPPED_KEY_KEY);
            byte[] ciphertext = decodeBase64(metadata, PAYLOAD_KEY);
            if (nonce.length == 12 && wrappedKey.length == 256 && ciphertext.length <= 6291472) {
               Cipher unwrapCipher = Cipher.getInstance(UNWRAP_TRANSFORMATION);
               unwrapCipher.init(2, deviceKeyPair(directory).getPrivate(), OAEP_PARAMETERS);
               byte[] contentKey = unwrapCipher.doFinal(wrappedKey);
               if (contentKey.length != 32) {
                  throw new IOException(INVALID_KEY_ERROR);
               } else {
                  Cipher payloadCipher = Cipher.getInstance(PAYLOAD_TRANSFORMATION);
                  payloadCipher.init(2, new SecretKeySpec(contentKey, PAYLOAD_KEY_ALGORITHM), new GCMParameterSpec(128, nonce));
                  Arrays.fill(contentKey, (byte)0);
                  payloadCipher.updateAAD((format + ":" + scriptId + ":" + revision).getBytes(StandardCharsets.US_ASCII));
                  JsonObject payload = JsonParser.parseString(new String(payloadCipher.doFinal(ciphertext), StandardCharsets.UTF_8)).getAsJsonObject();
                  String recipient = payload.get(RECIPIENT_KEY).getAsString();
                  if (!owner.equals(recipient)) {
                     throw new IOException(Localization.translate(RECIPIENT_MISMATCH_MESSAGE));
                  } else {
                     long accessExpires = payload.get(ACCESS_EXPIRY_KEY).getAsLong();
                     if (accessExpires < 0L) {
                        throw new IOException(INVALID_EXPIRY_ERROR);
                     } else if (accessExpires > 0L && accessExpires <= System.currentTimeMillis() / 1000L) {
                        throw new IOException(Localization.translate(EXPIRED_ACCESS_MESSAGE));
                     } else {
                        String entry = payload.get(ENTRY_KEY).getAsString();
                        JsonObject encodedClasses = payload.getAsJsonObject(CLASSES_KEY);
                        if (!encodedClasses.isEmpty() && encodedClasses.size() <= 128 && encodedClasses.has(entry)) {
                           LinkedHashMap classes = new LinkedHashMap();
                           int totalBytes = 0;

                           for (Entry classEntry : encodedClasses.entrySet()) {
                              String className = (String)classEntry.getKey();
                              byte[] bytecode = Base64.getDecoder().decode(((JsonElement)classEntry.getValue()).getAsString());
                              totalBytes += bytecode.length;
                              if (!className.matches(BYTECODE_CLASS_NAME_PATTERN)
                                 || bytecode.length < 8
                                 || bytecode.length > 1048576
                                 || totalBytes > 4194304
                                 || !new ClassReader(bytecode).getClassName().replace('/', '.').equals(className)) {
                                 throw new IOException(INVALID_BYTECODE_ERROR);
                              }

                              classes.put(className, bytecode);
                           }

                           return new MarketplaceScriptPackages.ValidatedPackage(entry, classes, accessExpires, recipient);
                        } else {
                           throw new IOException(INVALID_ENTRYPOINT_ERROR);
                        }
                     }
                  }
               }
            } else {
               throw new IOException(PACKAGE_SIZE_ERROR);
            }
         } else {
            throw new IOException(INVALID_PACKAGE_ERROR);
         }
      } else {
         throw new IOException(Localization.translate(OWNER_MISMATCH_MESSAGE));
      }
   }

   static Path resolve(Path directory, String filename) throws IOException {
      if (!isPackageFilename(filename)) {
         throw new IOException(INVALID_FILENAME_ERROR);
      } else {
         Path file = directory.resolve(filename);
         if (Files.isSymbolicLink(file)) {
            throw new IOException(SYMLINK_ERROR);
         } else {
            return file;
         }
      }
   }

   private static JsonObject readJson(Path file, int maxBytes) throws IOException {
      if (!Files.isRegularFile(file, LinkOption.NOFOLLOW_LINKS)) {
         throw new IOException(REGULAR_FILE_ERROR);
      } else {
         JsonObject var4;
         try (InputStream input = Files.newInputStream(file, LinkOption.NOFOLLOW_LINKS)) {
            byte[] bytes = input.readNBytes(maxBytes + 1);
            if (bytes.length > maxBytes) {
               throw new IOException(FILE_SIZE_ERROR);
            }

            var4 = JsonParser.parseString(new String(bytes, StandardCharsets.UTF_8)).getAsJsonObject();
         }

         return var4;
      }
   }

   static record ValidatedPackage(String entry, Map<String, byte[]> classes, long accessExpires, String recipient) {
   }
}

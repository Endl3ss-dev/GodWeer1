package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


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
import java.security.MessageDigest;
import java.util.HexFormat;
public final class StudioSessionStore {
   private static final String LOGIN_PREFIX = new String("login:");
   private static final String PROFILE_UNAVAILABLE_ERROR = new String("Profile is unavailable");
   private static final String STUDIO_DIRECTORY = new String(".studio");
   private static final String INVALID_STUDIO_ERROR = new String("Invalid Studio directory");
   private static final String HASH_ALGORITHM = new String("SHA-256");
   private static final String INVALID_SESSION_PATH_ERROR = new String("Invalid session file");
   private static final String TOKEN_PATTERN = new String("[A-Za-z0-9_-]{40,100}");
   private static final String INVALID_SESSION_ERROR = new String("Invalid session");
   private static final String IDENTITY_KEY = new String("identity");
   private static final String EXPIRY_KEY = new String("expires");
   private static final String CREDENTIAL_KEY = new String("credential");
   private static final String TEMP_PREFIX = new String(".session-");
   private static final String TEMP_SUFFIX = new String(".tmp");
   private static final String INVALID_SESSION_FILE_ERROR = new String("Invalid session file");
   private static final String SESSION_TOO_LARGE_ERROR = new String("Session file too large");
   private static final String STORED_EXPIRY_KEY = new String("expires");
   private static final long MAX_LIFETIME_SECONDS = 28800L;
   private static final long CLOCK_SKEW_SECONDS = 60L;
   private static final String STORED_IDENTITY_KEY = new String("identity");
   private static final String STORED_CREDENTIAL_KEY = new String("credential");
   private static final String STORED_TOKEN_PATTERN = new String("[A-Za-z0-9_-]{40,100}");
   private static final String INVALID_SAVED_TOKEN_ERROR = new String("Invalid saved token");

   static StudioSessionStore.SavedSession read(Path directory, String profile, String identity, long nowSeconds) throws Exception {
      Path file = resolve(directory, profile);
      if (!Files.exists(file, LinkOption.NOFOLLOW_LINKS)) {
         return null;
      } else if (!Files.isRegularFile(file, LinkOption.NOFOLLOW_LINKS)) {
         throw new IOException(INVALID_SESSION_FILE_ERROR);
      } else {
         JsonObject metadata;
         try (InputStream input = Files.newInputStream(file, LinkOption.NOFOLLOW_LINKS)) {
            byte[] bytes = input.readNBytes(4097);
            if (bytes.length > 4096) {
               throw new IOException(SESSION_TOO_LARGE_ERROR);
            }

            metadata = JsonParser.parseString(new String(bytes, StandardCharsets.UTF_8)).getAsJsonObject();
         }

         long expires = metadata.get(STORED_EXPIRY_KEY).getAsLong();
         if (expires > nowSeconds && expires <= nowSeconds + 28800L + 60L && identity.equals(metadata.get(STORED_IDENTITY_KEY).getAsString())) {
            String token = MarketplaceScriptPackages.decryptDeviceValue(directory, metadata.get(STORED_CREDENTIAL_KEY).getAsString());
            if (!token.matches(STORED_TOKEN_PATTERN)) {
               throw new IOException(INVALID_SAVED_TOKEN_ERROR);
            } else {
               return new StudioSessionStore.SavedSession(token, expires);
            }
         } else {
            return null;
         }
      }
   }

   static void write(Path directory, String profile, String identity, String token, long expires) throws Exception {
      if (token.matches(TOKEN_PATTERN) && !identity.isBlank()) {
         Path file = resolve(directory, profile);
         JsonObject metadata = new JsonObject();
         metadata.addProperty(IDENTITY_KEY, identity);
         metadata.addProperty(EXPIRY_KEY, expires);
         metadata.addProperty(CREDENTIAL_KEY, MarketplaceScriptPackages.encryptDeviceValue(directory, token));
         Path temporaryFile = Files.createTempFile(file.getParent(), TEMP_PREFIX, TEMP_SUFFIX);

         try {
            Files.writeString(temporaryFile, metadata.toString());
            resolve(directory, profile);

            try {
               Files.move(temporaryFile, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException var13) {
               Files.move(temporaryFile, file, StandardCopyOption.REPLACE_EXISTING);
            }
         } finally {
            Files.deleteIfExists(temporaryFile);
         }
      } else {
         throw new IOException(INVALID_SESSION_ERROR);
      }
   }

   private static Path resolve(Path directory, String profile) throws Exception {
      if (profile != null && profile.startsWith(LOGIN_PREFIX) && profile.length() > 6 && profile.length() <= 256) {
         Path studioDirectory = directory.resolve(STUDIO_DIRECTORY);
         if (Files.isSymbolicLink(studioDirectory)) {
            throw new IOException(INVALID_STUDIO_ERROR);
         } else {
            String profileHash = HexFormat.of().formatHex(MessageDigest.getInstance(HASH_ALGORITHM).digest(profile.getBytes(StandardCharsets.UTF_8)));
            Path file = studioDirectory.resolve("session-" + profileHash + ".json");
            if (Files.isSymbolicLink(file)) {
               throw new IOException(INVALID_SESSION_PATH_ERROR);
            } else {
               return file;
            }
         }
      } else {
         throw new IllegalArgumentException(PROFILE_UNAVAILABLE_ERROR);
      }
   }

   static void delete(Path directory, String profile) throws Exception {
      Files.deleteIfExists(resolve(directory, profile));
   }

   static record SavedSession(String token, long expires) {
   }
}

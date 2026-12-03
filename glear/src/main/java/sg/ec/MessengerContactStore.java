package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;

public final class MessengerContactStore {
   private final Path path;
   private JsonObject accounts = new JsonObject();
   private static final String HAS_ACCOUNTS_KEY = new String("accounts");
   private static final String CHECK_ACCOUNTS_KEY = new String("accounts");
   private static final String INVALID_DOCUMENT_MESSAGE = new String("Invalid messenger contacts file");
   private static final String READ_ACCOUNTS_KEY = new String("accounts");
   private static final String INVALID_LIST_MESSAGE = new String("Invalid contact list");
   private static final String HAS_ID_KEY = new String("id");
   private static final String CHECK_ID_KEY = new String("id");
   private static final String CHECK_ID_STRING_KEY = new String("id");
   private static final String INVALID_ID_MESSAGE = new String("Invalid contact identity");
   private static final String READ_ID_KEY = new String("id");
   private static final String HAS_NAME_KEY = new String("name");
   private static final String CHECK_NAME_KEY = new String("name");
   private static final String CHECK_NAME_STRING_KEY = new String("name");
   private static final String INVALID_NAME_MESSAGE = new String("Invalid contact name");
   private static final String READ_ERROR_MESSAGE = new String("Invalid messenger contacts file");
   private static final String NOT_CONNECTED_MESSAGE = new String("Дождитесь подключения к мессенджеру");
   private static final String SELF_CONTACT_MESSAGE = new String("Нельзя добавить себя в контакты");
   private static final String DUPLICATE_ID_KEY = new String("id");
   private static final String WRITE_ID_KEY = new String("id");
   private static final String WRITE_NAME_KEY = new String("name");
   private static final String VERSION_KEY = new String("v");
   private static final String WRITE_ACCOUNTS_KEY = new String("accounts");
   private static final String ACCOUNT_PREFIX = new String("@");
   private static final String ACCOUNT_ID_REGEX = new String("[\\p{L}\\p{N}_.-]{1,64}");
   private static final String GLOBAL_ACCOUNT_ID = new String("global");
   private static final String INVALID_ACCOUNT_MESSAGE = new String("Введите корректное имя аккаунта");

   public boolean addContact(String accountId, String contactId, String displayName) throws IOException {
      contactId = normalizeAccountId(contactId);
      if (accountId.isBlank()) {
         throw new IllegalArgumentException(NOT_CONNECTED_MESSAGE);
      } else if (contactId.equalsIgnoreCase(accountId)) {
         throw new IllegalArgumentException(SELF_CONTACT_MESSAGE);
      } else {
         JsonObject updatedAccounts = this.accounts.deepCopy();
         JsonArray contacts = updatedAccounts.has(accountId) ? updatedAccounts.getAsJsonArray(accountId) : new JsonArray();

         for (JsonElement entry : contacts) {
            if (entry.getAsJsonObject().get(DUPLICATE_ID_KEY).getAsString().equals(contactId)) {
               return false;
            }
         }

         JsonObject contact = new JsonObject();
         contact.addProperty(WRITE_ID_KEY, contactId);
         contact.addProperty(WRITE_NAME_KEY, displayName.isBlank() ? contactId : displayName);
         contacts.add(contact);
         updatedAccounts.add(accountId, contacts);
         JsonObject document = new JsonObject();
         document.addProperty(VERSION_KEY, 1);
         document.add(WRITE_ACCOUNTS_KEY, updatedAccounts);
         Files.createDirectories(this.path.toAbsolutePath().getParent());
         Path temporaryPath = this.path.resolveSibling(this.path.getFileName() + ".tmp");
         Files.writeString(temporaryPath, new GsonBuilder().setPrettyPrinting().create().toJson(document));

         try {
            Files.move(temporaryPath, this.path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } catch (AtomicMoveNotSupportedException var10) {
            Files.move(temporaryPath, this.path, StandardCopyOption.REPLACE_EXISTING);
         }

         this.accounts = updatedAccounts;
         return true;
      }
   }

   public List<JsonObject> listContacts(String accountId) {
      JsonArray contacts = this.accounts.has(accountId) && this.accounts.get(accountId).isJsonArray()
         ? this.accounts.getAsJsonArray(accountId)
         : new JsonArray();
      ArrayList result = new ArrayList();

      for (JsonElement entry : contacts) {
         if (entry.isJsonObject()) {
            result.add(entry.getAsJsonObject().deepCopy());
         }
      }

      return List.copyOf(result);
   }

   public MessengerContactStore(Path path) throws IOException {
      this.path = path;
      if (Files.exists(path)) {
         try {
            JsonObject document = JsonParser.parseString(Files.readString(path)).getAsJsonObject();
            if (!document.has(HAS_ACCOUNTS_KEY) || !document.get(CHECK_ACCOUNTS_KEY).isJsonObject()) {
               throw new IOException(INVALID_DOCUMENT_MESSAGE);
            }

            JsonObject loadedAccounts = document.getAsJsonObject(READ_ACCOUNTS_KEY);

            for (Entry account : loadedAccounts.entrySet()) {
               if (!((JsonElement)account.getValue()).isJsonArray()) {
                  throw new IOException(INVALID_LIST_MESSAGE);
               }

               for (JsonElement entry : ((JsonElement)account.getValue()).getAsJsonArray()) {
                  JsonObject contact = entry.getAsJsonObject();
                  if (contact.has(HAS_ID_KEY) && contact.get(CHECK_ID_KEY).isJsonPrimitive() && contact.getAsJsonPrimitive(CHECK_ID_STRING_KEY).isString()) {
                     normalizeAccountId(contact.get(READ_ID_KEY).getAsString());
                     if (!contact.has(HAS_NAME_KEY)
                        || contact.get(CHECK_NAME_KEY).isJsonPrimitive() && contact.getAsJsonPrimitive(CHECK_NAME_STRING_KEY).isString()) {
                        continue;
                     }

                     throw new IOException(INVALID_NAME_MESSAGE);
                  }

                  throw new IOException(INVALID_ID_MESSAGE);
               }
            }

            this.accounts = loadedAccounts;
         } catch (RuntimeException var9) {
            throw new IOException(READ_ERROR_MESSAGE, var9);
         }
      }
   }

   public static String normalizeAccountId(String text) {
      String accountId = text.strip();
      if (accountId.startsWith(ACCOUNT_PREFIX)) {
         accountId = accountId.substring(1);
      }

      if (accountId.matches(ACCOUNT_ID_REGEX) && !accountId.equalsIgnoreCase(GLOBAL_ACCOUNT_ID)) {
         return accountId.toLowerCase(Locale.ROOT);
      } else {
         throw new IllegalArgumentException(INVALID_ACCOUNT_MESSAGE);
      }
   }
}

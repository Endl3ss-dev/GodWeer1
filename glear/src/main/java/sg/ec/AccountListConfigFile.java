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
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccountListConfigFile extends ConfigFile {
   private static final int MAX_RECENT_SERVERS = 12;
   private final List<AccountListConfigFile.AccountEntry> accounts = new ArrayList<>();
   private String lastUsedName = "";
   private boolean classicLayout;
   private static final String CONFIG_DIRECTORY = new String("dimasik/client");
   private static final String ACCOUNTS = new String("accounts");
   private static final String ACCOUNTS_2 = new String("accounts");
   private static final String USERNAME_PATTERN = new String("[A-Za-z0-9_]{3,16}");
   private static final String LAST_USED_NAME = new String("lastUsedName");
   private static final String LAYOUT = new String("layout");
   private static final String CLASSIC = new String("classic");
   private static final String CAROUSEL = new String("carousel");
   private static final String NAME = new String("name");
   private static final String DATE = new String("date");
   private static final String FAVORITE = new String("favorite");
   private static final String LICENSED = new String("licensed");
   private static final String NAME_2 = new String("name");
   private static final String ADDRESS = new String("address");
   private static final String ICON = new String("icon");
   private static final String SERVERS = new String("servers");
   private static final String ACCOUNTS_3 = new String("accounts");
   private static final String CLASSIC_2 = new String("classic");
   private static final String LAYOUT_2 = new String("layout");
   private static final String LAST_USED_NAME_2 = new String("lastUsedName");
   private static final String USERNAME_PATTERN_2 = new String("[A-Za-z0-9_]{3,16}");
   private static final String ACCOUNTS_4 = new String("accounts");
   private static final String ACCOUNTS_5 = new String("accounts");
   private static final String ACCOUNTS_6 = new String("accounts");
   private static final String NAME_3 = new String("name");
   private static final String DATE_2 = new String("date");
   private static final String NAME_4 = new String("name");
   private static final String DATE_3 = new String("date");
   private static final String FAVORITE_2 = new String("favorite");
   private static final String FAVORITE_3 = new String("favorite");
   private static final String LICENSED_2 = new String("licensed");
   private static final String LICENSED_3 = new String("licensed");
   private static final String SERVERS_2 = new String("servers");
   private static final String SERVERS_3 = new String("servers");
   private static final String SERVERS_4 = new String("servers");
   private static final String NAME_5 = new String("name");
   private static final String ADDRESS_2 = new String("address");
   private static final String ICON_2 = new String("icon");
   private static final String DATE_PATTERN = new String("dd.MM.yyyy");
   private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern(DATE_PATTERN);

   public void setClassicLayout(boolean classic) {
      this.classicLayout = classic;
      this.save();
   }

   public AccountListConfigFile() {
      super(CONFIG_DIRECTORY, ACCOUNTS);
   }

   public void setAccounts(List<AccountListConfigFile.AccountEntry> accounts) {
      this.accounts.clear();
      this.accounts.addAll(accounts);
      if (this.accounts.stream().noneMatch(var1x -> var1x.name().equalsIgnoreCase(this.lastUsedName))) {
         this.lastUsedName = "";
      }

      this.save();
   }

   @Override
   protected void readContent() {
      this.accounts.clear();
      this.lastUsedName = "";
      this.classicLayout = false;
      if (this.accounts.isEmpty()) {
         this.accounts.add(new AccountListConfigFile.AccountEntry("tmereadysrs", DATE_FORMAT.format(LocalDate.now()), true));
         this.lastUsedName = "tmereadysrs";
      }
      String text = this.readText();
      if (text != null && !text.isBlank()) {
         JsonObject json = JsonParser.parseString(text).getAsJsonObject();
         this.classicLayout = CLASSIC_2.equals(readTrimmedString(json, LAYOUT_2));
         String lastUsed = readTrimmedString(json, LAST_USED_NAME_2);
         if (lastUsed.matches(USERNAME_PATTERN_2)) {
            this.lastUsedName = lastUsed;
         }

         if (json.has(ACCOUNTS_4) && json.get(ACCOUNTS_5).isJsonArray()) {
            for (JsonElement entry : json.getAsJsonArray(ACCOUNTS_6)) {
               if (entry.isJsonObject()) {
                  JsonObject accountJson = entry.getAsJsonObject();
                  if (accountJson.has(NAME_3) && accountJson.has(DATE_2)) {
                     String name = accountJson.get(NAME_4).getAsString();
                     String date = accountJson.get(DATE_3).getAsString();
                     boolean favorite = accountJson.has(FAVORITE_2) && accountJson.get(FAVORITE_3).getAsBoolean();
                     boolean licensed = accountJson.has(LICENSED_2) && accountJson.get(LICENSED_3).getAsBoolean();
                     ArrayList servers = new ArrayList();
                     if (accountJson.has(SERVERS_2) && accountJson.get(SERVERS_3).isJsonArray()) {
                        for (JsonElement serverJson : accountJson.getAsJsonArray(SERVERS_4)) {
                           if (servers.size() >= 12) {
                              break;
                           }

                           AccountListConfigFile.ServerEntry server = parseServer(serverJson);
                           if (server != null) {
                              servers.add(server);
                           }
                        }
                     }

                     if (!name.isBlank()) {
                        this.accounts.add(new AccountListConfigFile.AccountEntry(name, date, favorite, licensed, List.copyOf(servers)));
                     }
                  }
               }
            }
         }
      }
   }

   private static String readTrimmedString(JsonObject json, String key) {
      if (json.has(key) && json.get(key).isJsonPrimitive()) {
         String text = json.get(key).getAsString();
         return text == null ? "" : text.trim();
      } else {
         return "";
      }
   }

   public boolean isClassicLayout() {
      return this.classicLayout;
   }

   AccountListConfigFile(Path directory) {
      super(directory, ACCOUNTS_2);
   }

   public String getLastUsedName() {
      return this.lastUsedName;
   }

   private static AccountListConfigFile.ServerEntry parseServer(JsonElement json) {
      if (json.isJsonPrimitive()) {
         String name = json.getAsString().trim();
         return name.isBlank() ? null : new AccountListConfigFile.ServerEntry(name, "", "");
      } else if (!json.isJsonObject()) {
         return null;
      } else {
         JsonObject object = json.getAsJsonObject();
         String label = readTrimmedString(object, NAME_5);
         String address = readTrimmedString(object, ADDRESS_2);
         String icon = readTrimmedString(object, ICON_2);
         AccountListConfigFile.ServerEntry server = AccountListConfigFile.ServerEntry.of(label, address, icon);
         return server.title().isBlank() ? null : server;
      }
   }

   public static void rememberServer(String accountName, String name, String address, String icon) {
      AccountListConfigFile.ServerEntry server = AccountListConfigFile.ServerEntry.of(name, address, icon);
      if (accountName != null && !accountName.isBlank() && !server.title().isBlank()) {
         AccountListConfigFile config = new AccountListConfigFile();
         config.load();
         ArrayList updated = new ArrayList();
         boolean found = false;

         for (AccountListConfigFile.AccountEntry account : config.accounts) {
            if (!account.name().equalsIgnoreCase(accountName)) {
               updated.add(account);
            } else {
               found = true;
               updated.add(
                  new AccountListConfigFile.AccountEntry(
                     account.name(), account.date(), account.favorite(), account.licensed(), prependServer(account.servers(), server)
                  )
               );
            }
         }

         if (!found) {
            updated.add(new AccountListConfigFile.AccountEntry(accountName, LocalDate.now().format(DATE_FORMAT), false, false, List.of(server)));
         }

         config.setAccounts(updated);
      }
   }

   public void setLastUsedName(String name) {
      if (name != null && name.matches(USERNAME_PATTERN)) {
         this.lastUsedName = name;
         this.save();
      }
   }

   private static List<AccountListConfigFile.ServerEntry> prependServer(
      List<AccountListConfigFile.ServerEntry> servers, AccountListConfigFile.ServerEntry server
   ) {
      ArrayList updated = new ArrayList();
      updated.add(server);

      for (AccountListConfigFile.ServerEntry previous : servers) {
         if (updated.size() >= 12) {
            break;
         }

         if (server.same(previous)) {
            updated.set(0, server.merge(previous));
         } else {
            updated.add(previous);
         }
      }

      return List.copyOf(updated);
   }

   public List<AccountListConfigFile.AccountEntry> getAccounts() {
      return List.copyOf(this.accounts);
   }

   @Override
   protected void writeContent() {
      JsonObject json = new JsonObject();
      json.addProperty(LAST_USED_NAME, this.lastUsedName);
      json.addProperty(LAYOUT, this.classicLayout ? CLASSIC : CAROUSEL);
      JsonArray accountArray = new JsonArray();

      for (AccountListConfigFile.AccountEntry account : this.accounts) {
         JsonObject accountJson = new JsonObject();
         accountJson.addProperty(NAME, account.name());
         accountJson.addProperty(DATE, account.date());
         accountJson.addProperty(FAVORITE, account.favorite());
         accountJson.addProperty(LICENSED, account.licensed());
         JsonArray servers = new JsonArray();

         for (AccountListConfigFile.ServerEntry server : account.servers()) {
            JsonObject serverJson = new JsonObject();
            serverJson.addProperty(NAME_2, server.name());
            serverJson.addProperty(ADDRESS, server.address());
            if (!server.icon().isBlank()) {
               serverJson.addProperty(ICON, server.icon());
            }

            servers.add(serverJson);
         }

         accountJson.add(SERVERS, servers);
         accountArray.add(accountJson);
      }

      json.add(ACCOUNTS_3, accountArray);
      this.writeJson(json);
   }

   public static record AccountEntry(String name, String date, boolean favorite, boolean licensed, List<AccountListConfigFile.ServerEntry> servers) {
      public AccountEntry(String name, String date, boolean favorite, List<AccountListConfigFile.ServerEntry> servers) {
         this(name, date, favorite, false, servers);
      }

      public AccountEntry(String name, String date, boolean favorite, boolean licensed, List<AccountListConfigFile.ServerEntry> servers) {
         servers = servers == null ? List.of() : List.copyOf(servers);
         this.name = name;
         this.date = date;
         this.favorite = favorite;
         this.licensed = licensed;
         this.servers = servers;
      }

      public AccountEntry(String name, String date, boolean favorite) {
         this(name, date, favorite, false, List.of());
      }
   }

   public static record ServerEntry(String name, String address, String icon) {
      public ServerEntry(String name, String address, String icon) {
         name = name == null ? "" : name.trim();
         address = address == null ? "" : address.trim();
         icon = icon == null ? "" : icon.trim();
         this.name = name;
         this.address = address;
         this.icon = icon;
      }

      public AccountListConfigFile.ServerEntry merge(AccountListConfigFile.ServerEntry previous) {
         return previous == null
            ? this
            : new AccountListConfigFile.ServerEntry(
               !this.name.isBlank() ? this.name : previous.name,
               !this.address.isBlank() ? this.address : previous.address,
               !this.icon.isBlank() ? this.icon : previous.icon
            );
      }

      public String title() {
         return !this.name.isBlank() ? this.name : this.address;
      }

      private String key() {
         return (this.address.isBlank() ? this.name : this.address).toLowerCase(Locale.ROOT);
      }

      public boolean same(AccountListConfigFile.ServerEntry other) {
         if (other == null) {
            return false;
         } else {
            String key = this.key();
            String otherKey = other.key();
            return !key.isBlank() && key.equals(otherKey)
               ? true
               : !this.name.isBlank() && this.name.equalsIgnoreCase(other.name) && (this.address.isBlank() || other.address.isBlank());
         }
      }

      public static AccountListConfigFile.ServerEntry of(String name, String address, String icon) {
         AccountListConfigFile.ServerEntry server = new AccountListConfigFile.ServerEntry(name, address, icon);
         return !server.name().isBlank() ? server : new AccountListConfigFile.ServerEntry(server.address(), server.address(), server.icon());
      }
   }
}

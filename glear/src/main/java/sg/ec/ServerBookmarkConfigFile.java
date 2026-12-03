package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

public final class ServerBookmarkConfigFile extends ConfigFile {
   private final Map<BookmarkServer, ServerBookmarkConfigFile.Bookmark> bookmarks = new EnumMap<>(BookmarkServer.class);
   private static final String CONFIG_DIRECTORY = new String("dimasik/client");
   private static final String CONFIG_NAME = new String("servers");
   private static final String WRITE_GRIEF_KEY = new String("grief");
   private static final String WRITE_CATEGORY_KEY = new String("category");
   private static final String WRITE_NUMBER_KEY = new String("number");
   private static final String READ_GRIEF_KEY = new String("grief");
   private static final String READ_CATEGORY_KEY = new String("category");
   private static final String READ_NUMBER_KEY = new String("number");

   public ServerBookmarkConfigFile.Bookmark getBookmark(BookmarkServer server) {
      return this.bookmarks.getOrDefault(server, ServerBookmarkConfigFile.Bookmark.EMPTY);
   }

   @Override
   protected void readContent() {
      this.bookmarks.clear();
      String text = this.readText();
      if (text != null && !text.isBlank()) {
         JsonObject root = JsonParser.parseString(text).getAsJsonObject();

         for (BookmarkServer server : BookmarkServer.values()) {
            String key = server.name().toLowerCase(Locale.ROOT);
            if (root.has(key) && root.get(key).isJsonObject()) {
               JsonObject entry = root.getAsJsonObject(key);
               int grief = readInt(entry, READ_GRIEF_KEY);
               String category = readString(entry, READ_CATEGORY_KEY);
               int number = readInt(entry, READ_NUMBER_KEY);
               ServerBookmarkConfigFile.Bookmark bookmark = new ServerBookmarkConfigFile.Bookmark(grief, category, number);
               if (bookmark.hasAny()) {
                  this.bookmarks.put(server, bookmark);
               }
            }
         }
      }
   }

   @Override
   protected void writeContent() {
      JsonObject root = new JsonObject();

      for (Entry entry : this.bookmarks.entrySet()) {
         ServerBookmarkConfigFile.Bookmark bookmark = (ServerBookmarkConfigFile.Bookmark)entry.getValue();
         if (bookmark.hasAny()) {
            JsonObject value = new JsonObject();
            if (bookmark.hasGrief()) {
               value.addProperty(WRITE_GRIEF_KEY, bookmark.grief());
            }

            if (bookmark.hasHoly()) {
               value.addProperty(WRITE_CATEGORY_KEY, bookmark.holyCategory());
               value.addProperty(WRITE_NUMBER_KEY, bookmark.holyNumber());
            }

            root.add(((BookmarkServer)entry.getKey()).name().toLowerCase(Locale.ROOT), value);
         }
      }

      this.writeJson(root);
   }

   public ServerBookmarkConfigFile() {
      super(CONFIG_DIRECTORY, CONFIG_NAME);
   }

   private static String readString(JsonObject object, String key) {
      if (object.has(key) && !object.get(key).isJsonNull()) {
         String value = object.get(key).getAsString();
         return value != null && !value.isBlank() ? value : null;
      } else {
         return null;
      }
   }

   public void rememberGrief(BookmarkServer server, int number) {
      if (server != null && number >= 1) {
         ServerBookmarkConfigFile.Bookmark previous = this.getBookmark(server);
         if (previous.grief() != number || previous.holyCategory() != null) {
            this.bookmarks.put(server, new ServerBookmarkConfigFile.Bookmark(number, null, 0));
            this.save();
         }
      }
   }

   private static int readInt(JsonObject object, String key) {
      if (object.has(key) && !object.get(key).isJsonNull()) {
         JsonElement element = object.get(key);

         try {
            return element.getAsInt();
         } catch (Exception var4) {
            return 0;
         }
      } else {
         return 0;
      }
   }

   public void rememberHoly(BookmarkServer server, AutoJoinerModule.HolyWorldTarget target) {
      if (server != null && target != null && target.number() >= 1) {
         ServerBookmarkConfigFile.Bookmark previous = this.getBookmark(server);
         if (!target.category().name().equals(previous.holyCategory()) || previous.holyNumber() != target.number()) {
            this.bookmarks.put(server, new ServerBookmarkConfigFile.Bookmark(0, target.category().name(), target.number()));
            this.save();
         }
      }
   }

   public static record Bookmark(int grief, String holyCategory, int holyNumber) {
      public static final ServerBookmarkConfigFile.Bookmark EMPTY = new ServerBookmarkConfigFile.Bookmark(0, null, 0);

      public String label() {
         if (this.hasHoly()) {
            return holyLabel(this.holyCategory) + " #" + this.holyNumber;
         } else {
            return this.hasGrief() ? "Гриф #" + this.grief : "Пока не заходили";
         }
      }

      private static String holyLabel(String category) {
         String var1 = category.toUpperCase(Locale.ROOT);

         return switch (var1) {
            case "SOLO" -> "Соло";
            case "DUO" -> "Дуо";
            case "TRIO" -> "Трио";
            case "CLAN" -> "Клан";
            default -> category;
         };
      }

      public boolean hasHoly() {
         return this.holyCategory != null && !this.holyCategory.isBlank() && this.holyNumber > 0;
      }

      public boolean hasGrief() {
         return this.grief > 0;
      }

      public boolean hasAny() {
         return this.hasGrief() || this.hasHoly();
      }
   }
}

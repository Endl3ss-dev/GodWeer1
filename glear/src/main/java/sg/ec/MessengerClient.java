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
import io.netty.channel.Channel;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;

public final class MessengerClient {
   private static final String а衣Ч = new String("global");
   private Channel field_417__Channel_13hedfl;
   private boolean field_41f__boolean;
   private boolean ф;
   private boolean л;
   private JsonObject field_417__JsonObject_76xh9f = new JsonObject();
   private JsonObject field_41d__JsonObject_76xh9f;
   private JsonObject field_429__JsonObject_76xh9f;
   final Map<String, String> field_430__Map_i9eozg = new HashMap<>();
   private Runnable field_417__Runnable_1c18r9t;
   private long field_41d__long;
   private long field_429__long;
   private long field_430__long;
   private String field_430__String_10kvj7p = "";
   private String field_441__String_10kvj7p = а衣Ч;
   private String field_445__String_10kvj7p = "";
   private String field_5fc5__String_10kvj7p = "";
   private String field_41f__String_10kvj7p = "";
   private long field_441__long;
   private long field_445__long;
   private long field_5fc5__long;
   private long field_41f__long;
   private static final String а衣в = new String("nonce");
   private static final String а衣ж = new String("self");
   private static final String а衣щ = new String("self");
   private static final String а衣7 = new String("id");
   private static final String а衣l = new String("chats");
   private static final String а衣о = new String("unread");
   private static final String а衣Ъ = new String("messages");
   private static final String а衣й = new String("hasMore");
   private static final String а衣Я = new String("id");
   private static final String а衣Ц = new String("Нет соединения с мессенджером");
   private static final String а衣4 = new String("Дождитесь ответа сервера");
   private static final String а衣я = new String("action");
   private static final String а衣5 = new String("chat");
   private static final String а衣э = new String("chat");
   private static final String а衣2 = new String("action");
   private static final String а衣6 = new String("chat");
   private static final String а衣8 = new String("text");
   private static final String а衣ю = new String("id");
   private static final String а衣м = new String("reply");
   private static final String а衣ь = new String("sourceChat");
   private static final String а衣и = new String("nonce");
   private static final String а衣е = new String("nonce");
   private static final String а衣М = new String("send");
   private static final String а衣ч = new String("forward");
   private static final String а衣п = new String("admin_list");
   private static final String а衣Ы = new String("adminList");
   private static final String а衣诶 = new String("IRC: no connected users.");
   private static final String а衣Б = new String("game");
   private static final String а衣西 = new String("server");
   private static final String а衣К = new String("name");
   private static final String а衣弟 = new String("?");
   private static final String а衣О = new String("-");
   private static final String а衣В = new String("-");
   private static final String а衣Ь = new String("v");
   private static final String а衣У = new String("request");
   private static final String а衣б = new String("role");
   private static final String а衣С = new String("chat");
   private static final String а衣д = new String("chat");
   private static final String а衣И = new String("before");
   private static final String а衣9 = new String("query");
   private static final String а衣к = new String("game");
   private static final String а衣3 = new String(":25565");
   private static final String а衣衣 = new String("server");
   private static final String а衣Х = new String("chat");
   private static final String а衣1 = new String("read");
   private static final String а衣0 = new String("event");
   private static final int а衣н = 1000000;
   private static final int а衣_ = 1000000;
   private static final String а衣у = new String("timeout");
   private static final String а衣I = new String("banned");
   private static final String а衣ы = new String("until");
   private static final String а衣ш = new String("notice");
   private static final String а衣ц = new String("Доступ к IRC заблокирован");
   private static final String аХЕ = new String("notice");
   private static final String аХЗ = new String("notice");
   private static final String аХН = new String("request");
   private static final String аХЩ = new String("request");
   private static final String аХа = new String("!");
   private static final String аХс = new String("nonce");
   private static final String аХх = new String("nonce");
   private static final String аХ必 = new String("error");
   private static final String аХП = new String("error");
   private static final String аХф = new String("Ошибка сервера");
   private static final String аХД = new String("messages");
   private static final long аХл = 4000L;
   private static final String аХШ = new String("self");
   private static final String аХР = new String("Несовместимая версия сервера");
   private static final String аХз = new String("notice");
   private static final String аХр = new String("notice");
   private static final String аХГ = new String("Некорректный ответ сервера");
   private static final String аХг = new String("Сервер не ответил. Нужна новая сборка Netty-сервера");
   private static final long аХт = 8000L;
   private static final long аХА = 12000L;
   private static final String аХЭ = new String("action");
   private static final long аХЖ = 8000L;
   private static final String аХЙ = new String("profile");
   private static final String аХФ = new String("skin");
   private static final String аХЮ = new String("action");
   private static final String аХъ = new String("sync");
   private static final String аХЛ = new String("Не удалось отправить. Текст сохранён в поле ввода");
   private static final MessengerClient field_417__os5yWULlFNfJ5be1_7e4ht = new MessengerClient();

   public boolean method_416__boolean() {
      return this.ф
         && this.field_417__Channel_13hedfl != null
         && this.field_417__Channel_13hedfl.isActive()
         && IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj().е7();
   }

   public void Ъ(String var1) {
      this.field_445__String_10kvj7p = var1;
      this.field_429__long = 0L;
   }

   public void method_43d__void() {
      this.field_5fc5__long = 0L;
      this.field_429__long = 0L;
   }

   public String method_416__String_10kvj7p() {
      return this.field_430__String_10kvj7p;
   }

   public String method_445__String_10kvj7p() {
      return this.field_441__String_10kvj7p;
   }

   private void з(Channel var1, String var2) {
      if (var1 != null && var1.isActive() && var2 != null && var2.length() <= 1000000) {
         Minecraft.getInstance().execute(() -> this.Й(var1, var2));
      }
   }

   public void method_428__void() {
      if (!this.field_41f__boolean) {
         this.field_41f__boolean = true;
         ClientTickEvents.END_CLIENT_TICK.register(this::з);
      }
   }

   public long method_437__long() {
      return this.field_430__long;
   }

   public int method_437__int() {
      int var1 = 0;

      for (JsonElement var3 : method_437__JsonArray_p8b051(this.field_417__JsonObject_76xh9f, а衣l)) {
         var1 += (int)method_437__long(var3.getAsJsonObject(), а衣о);
      }

      return var1;
   }

   public static MessengerClient method_437__os5yWULlFNfJ5be1_7e4ht() {
      return field_417__os5yWULlFNfJ5be1_7e4ht;
   }

   public static boolean method_437__boolean(JsonObject var0, String var1) {
      return var0.has(var1) && var0.get(var1).getAsBoolean();
   }

   private void Й(Channel var1, String var2) {
      if (this.field_417__Channel_13hedfl == var1 && var1.isActive() && var2 != null && var2.length() <= 1000000) {
         try {
            JsonObject var3 = JsonParser.parseString(var2).getAsJsonObject();
            String var4 = з(var3, а衣0, "");
            if (var4.equals(а衣у)) {
               return;
            }

            if (var4.equals(а衣I)) {
               this.field_445__long = method_437__long(var3, а衣ы);
               this.field_41f__String_10kvj7p = з(var3, а衣ш, Localization.translate(а衣ц));
               this.field_41d__JsonObject_76xh9f = null;
               this.field_417__Runnable_1c18r9t = null;
               this.field_430__String_10kvj7p = this.field_41f__String_10kvj7p;
               this.field_417__JsonObject_76xh9f = new JsonObject();
               this.field_430__long++;
               ChatMessages.show(this.field_41f__String_10kvj7p);
               return;
            }

            if (var4.equals(аХЕ)) {
               this.х(з(var3, аХЗ, ""));
               ChatMessages.show(this.field_5fc5__String_10kvj7p);
               return;
            }

            if (this.field_41d__JsonObject_76xh9f != null && з(this.field_41d__JsonObject_76xh9f, аХН, "").equals(з(var3, аХЩ, аХа))) {
               Runnable var5 = this.field_417__Runnable_1c18r9t;
               if (this.field_429__JsonObject_76xh9f != null
                  && Objects.equals(this.field_41d__JsonObject_76xh9f.get(аХс), this.field_429__JsonObject_76xh9f.get(аХх))) {
                  this.field_429__JsonObject_76xh9f = null;
               }

               this.field_41d__JsonObject_76xh9f = null;
               this.field_417__Runnable_1c18r9t = null;
               if (var3.has(аХ必)) {
                  this.field_430__String_10kvj7p = з(var3, аХП, Localization.translate(аХф));
                  this.field_429__long = System.currentTimeMillis() + 4000L;
                  return;
               }

               if (var3.has(аХД) && var3.has(аХШ)) {
                  this.field_417__JsonObject_76xh9f = var3;
                  this.field_430__long++;
                  this.field_430__String_10kvj7p = "";
                  if (var3.has(аХз)) {
                     this.х(з(var3, аХр, ""));
                  }

                  if (var5 != null) {
                     var5.run();
                  }

                  return;
               }

               this.field_430__String_10kvj7p = Localization.translate(аХР);
               return;
            }

            return;
         } catch (RuntimeException var61) {
            this.field_41d__JsonObject_76xh9f = null;
            this.field_417__Runnable_1c18r9t = null;
            this.field_430__String_10kvj7p = Localization.translate(аХГ);
         }
      }
   }

   private void method_30__void() {
      JsonArray var1 = method_437__JsonArray_p8b051(this.field_417__JsonObject_76xh9f, а衣Ы);
      if (var1.isEmpty()) {
         ChatMessages.show(а衣诶);
      } else {
         ChatMessages.show("IRC connected (" + var1.size() + "):");

         for (JsonElement var3 : var1) {
            if (var3.isJsonObject()) {
               JsonObject var4 = var3.getAsJsonObject();
               String var5 = з(var4, а衣Б, "");
               String var6 = з(var4, а衣西, "");
               ChatMessages.show(з(var4, а衣К, а衣弟) + " | " + (var5.isBlank() ? а衣О : var5) + " | " + (var6.isBlank() ? а衣В : var6));
            }
         }
      }
   }

   public void method_439__void() {
      this.method_428__void();
      this.field_429__long = 0L;
      IrcConnection var1 = IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj();
      if (var1 != null && !var1.е7() && System.currentTimeMillis() >= this.field_445__long) {
         var1.тЕ();
      }
   }

   public void method_5f__void(String var1) {
      this.field_441__String_10kvj7p = var1;
      this.field_5fc5__long = this.field_41f__long = 0L;
      this.field_429__long = 0L;
      this.field_430__String_10kvj7p = "";
   }

   public void Й(String var1) {
      this.field_430__String_10kvj7p = var1;
   }

   public boolean method_42f__boolean() {
      return this.method_416__boolean() && this.field_417__JsonObject_76xh9f.has(а衣ж);
   }

   public void method_4f__void() {
      JsonArray var1 = method_437__JsonArray_p8b051(this.field_417__JsonObject_76xh9f, а衣Ъ);
      if (!var1.isEmpty() && method_437__boolean(this.field_417__JsonObject_76xh9f, а衣й)) {
         this.field_5fc5__long = method_437__long(var1.get(0).getAsJsonObject(), а衣Я);
         this.field_429__long = 0L;
      }
   }

   public static JsonObject method_437__JsonObject_76xh9f(JsonObject var0, String var1) {
      return var0.has(var1) && var0.get(var1).isJsonObject() ? var0.getAsJsonObject(var1) : new JsonObject();
   }

   public static JsonArray method_437__JsonArray_p8b051(JsonObject var0, String var1) {
      return var0.has(var1) && var0.get(var1).isJsonArray() ? var0.getAsJsonArray(var1) : new JsonArray();
   }

   public void з(long var1) {
      if (this.field_5fc5__long == 0L && var1 > this.field_41f__long) {
         this.field_41f__long = var1;
         this.field_429__long = 0L;
      }
   }

   public String method_44b__String_10kvj7p() {
      return з(method_437__JsonObject_76xh9f(this.field_417__JsonObject_76xh9f, а衣щ), а衣7, "");
   }

   public boolean 必() {
      return this.з(а衣п, new JsonObject(), this::method_30__void);
   }

   public static long method_437__long(JsonObject var0, String var1) {
      return var0.has(var1) ? var0.get(var1).getAsLong() : 0L;
   }

   private void х(String var1) {
      this.field_5fc5__String_10kvj7p = var1;
      this.field_441__long = System.currentTimeMillis() + 8000L;
   }

   public boolean method_5f__boolean(String var1) {
      return this.field_41d__JsonObject_76xh9f != null && var1.equals(з(this.field_41d__JsonObject_76xh9f, а衣в, ""));
   }

   public boolean method_445__boolean() {
      return this.field_41d__JsonObject_76xh9f != null;
   }

   public boolean з(String var1, JsonObject var2, Runnable var3) {
      if (System.currentTimeMillis() < this.field_445__long) {
         this.field_430__String_10kvj7p = this.field_41f__String_10kvj7p;
         return false;
      } else if (!this.method_416__boolean()) {
         this.field_430__String_10kvj7p = Localization.translate(а衣Ц);
         return false;
      } else if (this.field_41d__JsonObject_76xh9f != null) {
         this.field_430__String_10kvj7p = Localization.translate(а衣4);
         return false;
      } else {
         var2.addProperty(а衣я, var1);
         if (!var2.has(а衣5)) {
            var2.addProperty(а衣э, this.field_441__String_10kvj7p);
         }

         boolean var4 = this.field_429__JsonObject_76xh9f != null;

         for (String var6 : List.of(а衣2, а衣6, а衣8, а衣ю, а衣м, а衣ь)) {
            if (var4 && !Objects.equals(var2.get(var6), this.field_429__JsonObject_76xh9f.get(var6))) {
               var4 = false;
            }
         }

         var2.addProperty(а衣и, var4 ? з(this.field_429__JsonObject_76xh9f, а衣е, UUID.randomUUID().toString()) : UUID.randomUUID().toString());
         if (var1.equals(а衣М) || var1.equals(а衣ч)) {
            this.field_429__JsonObject_76xh9f = var2.deepCopy();
            this.field_5fc5__long = 0L;
         }

         this.з(var2, var3);
         return true;
      }
   }

   public String method_42f__String_10kvj7p() {
      return System.currentTimeMillis() < this.field_441__long ? this.field_5fc5__String_10kvj7p : "";
   }

   public static String з(JsonObject var0, String var1, String var2) {
      return var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsString() : var2;
   }

   private void з(JsonObject var1, Runnable var2) {
      var1.addProperty(а衣Ь, 1);
      var1.addProperty(а衣У, UUID.randomUUID().toString());
      var1.addProperty(а衣б, ChatRoleFormatter.getLocalRole());
      if (!var1.has(а衣С)) {
         var1.addProperty(а衣д, this.field_441__String_10kvj7p);
      }

      var1.addProperty(а衣И, this.field_5fc5__long);
      var1.addProperty(а衣9, this.field_445__String_10kvj7p);
      Minecraft var3 = Minecraft.getInstance();
      var1.addProperty(а衣к, var3.player == null ? "" : var3.player.getGameProfile().name());
      String var4 = "";
      if (var3.getConnection() != null && var3.getConnection().getServerData() != null) {
         var4 = var3.getConnection().getServerData().ip.trim().toLowerCase(Locale.ROOT);
         if (var4.endsWith(а衣3)) {
            var4 = var4.substring(0, var4.length() - 6);
         }
      }

      var1.addProperty(а衣衣, var4);
      if (Minecraft.getInstance().gui.screen() instanceof MessengerScreen
         && this.field_41f__long > 0L
         && this.field_441__String_10kvj7p.equals(з(var1, а衣Х, ""))) {
         var1.addProperty(а衣1, this.field_41f__long);
      }

      this.field_41d__JsonObject_76xh9f = var1;
      this.field_417__Runnable_1c18r9t = var2;
      this.field_41d__long = System.currentTimeMillis();
      this.field_430__String_10kvj7p = "";
      Channel var5 = this.field_417__Channel_13hedfl;
      var5.writeAndFlush(new MessengerClient.PendingRequest(var1.toString(), null)).addListener(var3x -> {
         if (!var3x.isSuccess()) {
            Minecraft.getInstance().execute(() -> {
               if (this.field_417__Channel_13hedfl == var5 && this.field_41d__JsonObject_76xh9f == var1) {
                  this.field_41d__JsonObject_76xh9f = null;
                  this.field_417__Runnable_1c18r9t = null;
                  this.field_430__String_10kvj7p = Localization.translate(аХЛ);
               }
            });
         }
      });
   }

   public JsonObject method_437__JsonObject_76xh9f() {
      return this.field_417__JsonObject_76xh9f;
   }

   private void з(Minecraft var1) {
      IrcConnection var2 = IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj();
      Channel var3 = var2 == null ? null : var2.method_431__Channel_13hedfl();
      if (var3 != null && !var3.isActive()) {
         var3 = null;
      }

      if (var3 != this.field_417__Channel_13hedfl) {
         this.field_417__Channel_13hedfl = var3;
         this.ф = this.л = false;
         this.field_41d__JsonObject_76xh9f = null;
         this.field_417__Runnable_1c18r9t = null;
         this.field_417__JsonObject_76xh9f = new JsonObject();
         this.field_430__long++;
         this.field_41f__long = this.field_5fc5__long = 0L;
         if (var3 != null) {
            Channel var4 = var3;
            var4.eventLoop().execute(() -> {
               if (var2.method_431__Channel_13hedfl() == var4) {
                  CustomIrcPacketList var4x = var2.method_34__qlmoHdirG78xlsAM_cmpk9n().getCustomPackets();
                  var4x.removeIf(var0 -> var0 instanceof MessengerClient.PendingRequest);
                  var4x.add(new MessengerClient.PendingRequest("", var2xx -> this.з(var4, var2xx)));
                  var1.execute(() -> {
                     if (this.field_417__Channel_13hedfl == var4) {
                        this.ф = true;
                        this.field_429__long = 0L;
                     }
                  });
               }
            });
         }
      }

      long var7 = System.currentTimeMillis();
      if (var7 < this.field_445__long) {
         this.field_430__String_10kvj7p = this.field_41f__String_10kvj7p;
      } else {
         if (this.field_445__long > 0L) {
            this.field_445__long = 0L;
            this.field_41f__String_10kvj7p = "";
            this.field_430__String_10kvj7p = "";
            this.field_429__long = 0L;
         }

         if (this.field_41d__JsonObject_76xh9f != null && var7 - this.field_41d__long > 12000L) {
            this.field_41d__JsonObject_76xh9f = null;
            this.field_417__Runnable_1c18r9t = null;
            this.field_430__String_10kvj7p = Localization.translate(аХг);
            this.field_429__long = var7 + 8000L;
         }

         if (this.method_416__boolean() && this.field_41d__JsonObject_76xh9f == null && var7 >= this.field_429__long) {
            this.field_429__long = var7 + (long)(var1.gui.screen() instanceof MessengerScreen ? 2000 : 10000);
            JsonObject var6 = new JsonObject();
            if (!this.л) {
               this.л = true;
               var6.addProperty(аХЭ, аХЙ);
               var6.addProperty(аХФ, var1.getUser().getProfileId().toString());
            } else {
               var6.addProperty(аХЮ, аХъ);
            }

            this.з(var6, null);
         }
      }
   }

   public boolean method_44b__boolean() {
      return this.field_5fc5__long > 0L;
   }

   private static final class PendingRequest extends CustomIrcPacket {
      private final Consumer<String> Ф;
      private static final String сЯз = new String("dimasik_messenger_v1");

      PendingRequest(String var1, Consumer<String> var2) {
         super(new CustomIrcPacketType(сЯз, CustomIrcAudience.USER_ONLY, var1));
         this.Ф = var2;
      }

      @Override
      public void process() {
         if (this.Ф != null) {
            this.Ф.accept(this.getType().getData());
         }
      }
   }
}

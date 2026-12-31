package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.Packet;

public final class PacketRuleController {
   private final ArrayDeque<PacketRuleController.CapturedPacket> л = new ArrayDeque<>();
   private final PriorityQueue<PacketRuleController.DelayedPacket> З = new PriorityQueue<>(Comparator.comparingLong(PacketRuleController.DelayedPacket::due));
   private final LinkedHashMap<String, PacketRuleController.PacketRule> 必 = new LinkedHashMap<>();
   private final ThreadLocal<Boolean> П = ThreadLocal.withInitial(() -> false);
   private long Н0;
   private long Ну;
   private boolean аэ = true;
   private boolean а2;
   private static final String хOЫ = new String("both");
   private static final String хO诶 = new String("pass");
   private static final String хOБ = new String("delay");
   private static final long хO西 = Long.MAX_VALUE;
   private static final String хOК = new String("direction");
   private static final String хO弟 = new String("direction");
   private static final String хOО = new String("both");
   private static final String хOВ = new String("action");
   private static final String хOЬ = new String("send");
   private static final String хOУ = new String("receive");
   private static final String хOб = new String("both");
   private static final String хOС = new String("direction: send, receive, both");
   private static final String хOд = new String("cancel");
   private static final String хOИ = new String("delay");
   private static final String хO9 = new String("pass");
   private static final String хOк = new String("action: cancel, delay, pass");
   private static final String хO3 = new String("delayMs");
   private static final String хO衣 = new String("delayMs");
   private static final String хOХ = new String("delayMs must be >= 0");
   private static final String хO1 = new String("count");
   private static final String хOн = new String("count");
   private static final String хO_ = new String("count must be >= 0 (0 means unlimited)");
   private static final String хO0 = new String("class");
   private static final String хOу = new String("class");
   private static final String хOI = new String("*");
   private static final String хOы = new String("*");
   private static final String хOш = new String("\\E.*\\Q");
   private static final String хOц = new String("match");
   private static final String хТЕ = new String("match");
   private static final String хТЗ = new String("patch");
   private static final String хТН = new String("patch");
   private static final String хТЩ = new String("id");
   private static final String хТа = new String("capture");
   private static final String хТс = new String("cursor");
   private static final String хТх = new String("queued");
   private static final String хТ必 = new String("id");
   private static final String хТП = new String("direction");
   private static final String хТф = new String("pattern");
   private static final String хТл = new String("action");
   private static final String хТД = new String("delayMs");
   private static final String хТШ = new String("remaining");
   private static final String хТР = new String("match");
   private static final String хТз = new String("patch");
   private static final String хТр = new String("rules");
   private static final String хТГ = new String("cursor");
   private static final String хТт = new String("oldest");
   private static final String хТА = new String("id");
   private static final String хТг = new String("time");
   private static final String хТЖ = new String("direction");
   private static final String хТЭ = new String("cancelled");
   private static final String хТЙ = new String("rule");
   private static final String хТФ = new String("error");
   private static final String хТЮ = new String("packet");
   private static final String хТъ = new String("nextCursor");
   private static final String хТЛ = new String("packets");
   private static final String хТO = new String("MCP");
   private static final String хТТ = new String("error");
   private static final String хТЧ = new String("Not connected");
   private static final String хТв = new String("send");
   private static final String хТж = new String("receive");
   private static final String хТщ = new String("direction: send or receive");
   private static final String хТ7 = new String("send");

   private static boolean и(Packet<?> var0, JsonObject var1) throws Exception {
      for (Entry<String, JsonElement> var3 : var1.entrySet()) {
         Object sx = Ж(var0.getClass(), var3.getKey()).get(var0);
         if (!new Gson().toJsonTree(sx).equals(var3.getValue())) {
            return false;
         }
      }

      return true;
   }

   public synchronized void IП() {
      this.а2 = true;
      this.л.clear();
      this.З.clear();
      this.必.clear();
   }

   private static Field Ж(Class<?> var0, String var1) throws Exception {
      for (Class var2 = var0; var2 != null; var2 = var2.getSuperclass()) {
         try {
            Field var3 = var2.getDeclaredField(var1);
            if (!var3.trySetAccessible()) {
               throw new IllegalAccessException(var1);
            }

            return var3;
         } catch (NoSuchFieldException var4) {
         }
      }

      throw new NoSuchFieldException(var1);
   }

   public void и(String var1, Packet<?> var2, boolean var3) {
      ClientPacketListener var4 = Minecraft.getInstance().getConnection();
      if (var4 == null) {
         throw new IllegalStateException(хТЧ);
      } else if (!Set.of(хТв, хТж).contains(var1)) {
         throw new IllegalArgumentException(хТщ);
      } else {
         boolean var5 = this.П.get();
         this.П.set(var3);

         try {
            if (var1.equals(хТ7)) {
               var4.send(var2);
            } else {
               if (!var3) {
                  PacketReceiveEvent var6 = new PacketReceiveEvent(var2);
                  DimasikClient.getInstance().getEventBus().post(var6);
                  if (var6.isCancelled()) {
                     return;
                  }
               }

               ((net.minecraft.network.protocol.Packet)var2).handle(var4);
            }
         } finally {
            this.П.set(var5);
         }
      }
   }

   public int и(boolean var1) throws Exception {
      ArrayList<PacketRuleController.DelayedPacket> var2;
      synchronized (this) {
         var2 = new ArrayList<>();

         while (!this.З.isEmpty()) {
            var2.add(this.З.remove());
         }
      }

      int var3 = 0;

      for (PacketRuleController.DelayedPacket var5 : var2) {
         if (!var1 && var5.connection == Minecraft.getInstance().getConnection()) {
            this.и(var5.direction, var5.packet, true);
            var3++;
         }
      }

      return var3;
   }

   public synchronized JsonObject Г(JsonObject var1) {
      String var2 = var1.has(хOК) ? var1.get(хO弟).getAsString() : хOО;
      String var3 = var1.get(хOВ).getAsString();
      if (!Set.of(хOЬ, хOУ, хOб).contains(var2)) {
         throw new IllegalArgumentException(хOС);
      } else if (!Set.of(хOд, хOИ, хO9).contains(var3)) {
         throw new IllegalArgumentException(хOк);
      } else {
         long var4 = var1.has(хO3) ? var1.get(хO衣).getAsLong() : 0L;
         if (var4 < 0L) {
            throw new IllegalArgumentException(хOХ);
         } else {
            int var6 = var1.has(хO1) ? var1.get(хOн).getAsInt() : 0;
            if (var6 < 0) {
               throw new IllegalArgumentException(хO_);
            } else {
               String var7 = var1.has(хO0) ? var1.get(хOу).getAsString() : хOI;
               String var8 = "r" + ++this.Ну;
               this.必
                  .put(
                     var8,
                     new PacketRuleController.PacketRule(
                        var8,
                        var2,
                        Pattern.compile("\\Q" + var7.replace(хOы, хOш) + "\\E"),
                        var3,
                        var4,
                        var1.has(хOц) ? var1.getAsJsonObject(хТЕ).deepCopy() : new JsonObject(),
                        var1.has(хТЗ) ? var1.getAsJsonObject(хТН).deepCopy() : new JsonObject(),
                        var6
                     )
                  );
               JsonObject var9 = new JsonObject();
               var9.addProperty(хТЩ, var8);
               return var9;
            }
         }
      }
   }

   public synchronized void и(String var1, Packet<?> var2, CancellableEvent var3) {
      if (!this.а2 && !this.П.get()) {
         String var4 = "";
         String var5 = "";

         for (PacketRuleController.PacketRule var7 : List.copyOf(this.必.values())) {
            if ((var7.direction.equals(хOЫ) || var7.direction.equals(var1))
               && (var7.pattern.matcher(var2.getClass().getName()).matches() || var7.pattern.matcher(var2.getClass().getSimpleName()).matches())) {
               try {
                  if (и(var2, var7.match)) {
                     var4 = var7.id;

                     for (Entry var9 : var7.patch.entrySet()) {
                        Field var10 = Ж(var2.getClass(), (String)var9.getKey());
                        var10.set(var2, new Gson().fromJson((JsonElement)var9.getValue(), var10.getType()));
                     }

                     if (!var7.action.equals(хO诶)) {
                        if (var7.action.equals(хOБ) && !var3.isCancelled()) {
                           long var13 = System.nanoTime();
                           long var14 = TimeUnit.MILLISECONDS.toNanos(var7.delayMs);
                           this.З
                              .add(
                                 new PacketRuleController.DelayedPacket(
                                    var13 + Math.min(var14, Long.MAX_VALUE - Math.max(0L, var13)), var1, var2, Minecraft.getInstance().getConnection()
                                 )
                              );
                        }

                        var3.setCancelled(true);
                     }

                     if (var7.count == 1) {
                        this.必.remove(var7.id);
                     } else if (var7.count > 1) {
                        this.必
                           .put(
                              var7.id,
                              new PacketRuleController.PacketRule(
                                 var7.id, var7.direction, var7.pattern, var7.action, var7.delayMs, var7.match, var7.patch, var7.count - 1
                              )
                           );
                     }
                     break;
                  }
               } catch (Exception var12) {
                  var5 = var12.toString();
                  break;
               }
            }
         }

         if (this.аэ) {
            this.л.addLast(new PacketRuleController.CapturedPacket(++this.Н0, System.currentTimeMillis(), var1, var2, var3.isCancelled(), var4, var5));
         }
      }
   }

   public synchronized void АФ(boolean var1) {
      this.аэ = var1;
   }

   public synchronized void АМ(String var1) {
      if (this.必.remove(var1) == null) {
         throw new IllegalArgumentException("Unknown rule: " + var1);
      }
   }

   public synchronized JsonObject и(ScriptObjectInspector var1, long var2, int var4) {
      JsonObject var5 = new JsonObject();
      var5.addProperty(хТГ, this.Н0);
      var5.addProperty(хТт, this.л.isEmpty() ? this.Н0 : this.л.getFirst().id);
      JsonArray var6 = new JsonArray();
      long var7 = var2;

      for (PacketRuleController.CapturedPacket var10 : this.л) {
         if (var10.id > var2) {
            if (var6.size() >= var4) {
               break;
            }

            JsonObject var11 = new JsonObject();
            var11.addProperty(хТА, var10.id);
            var11.addProperty(хТг, var10.time);
            var11.addProperty(хТЖ, var10.direction);
            var11.addProperty(хТЭ, var10.cancelled);
            var11.addProperty(хТЙ, var10.rule);
            var11.addProperty(хТФ, var10.error);
            var11.add(хТЮ, var1.з(var10.packet));
            var6.add(var11);
            var7 = var10.id;
         }
      }

      var5.addProperty(хТъ, var7);
      var5.add(хТЛ, var6);
      return var5;
   }

   public synchronized void АК(boolean var1) {
      this.л.clear();
      if (var1) {
         this.必.clear();
         this.З.clear();
      }
   }

   public synchronized JsonObject method_424__JsonObject_76xh9f() {
      JsonObject var1 = new JsonObject();
      var1.addProperty(хТа, this.аэ);
      var1.addProperty(хТс, this.Н0);
      var1.addProperty(хТх, this.З.size());
      JsonArray var2 = new JsonArray();

      for (PacketRuleController.PacketRule var4 : this.必.values()) {
         JsonObject var5 = new JsonObject();
         var5.addProperty(хТ必, var4.id);
         var5.addProperty(хТП, var4.direction);
         var5.addProperty(хТф, var4.pattern.pattern());
         var5.addProperty(хТл, var4.action);
         var5.addProperty(хТД, var4.delayMs);
         var5.addProperty(хТШ, var4.count);
         var5.add(хТР, var4.match);
         var5.add(хТз, var4.patch);
         var2.add(var5);
      }

      var1.add(хТр, var2);
      return var1;
   }

   public void IЗ() {
      while (true) {
         PacketRuleController.DelayedPacket var1;
         synchronized (this) {
            if (this.а2 || this.З.isEmpty() || this.З.peek().due > System.nanoTime()) {
               return;
            }

            var1 = this.З.remove();
         }

         if (var1.connection == Minecraft.getInstance().getConnection()) {
            try {
               this.и(var1.direction, var1.packet, true);
            } catch (Exception var4) {
               ScriptManager var3 = ScriptManager.getInstance();
               if (var3 != null) {
                  var3.logs.append(хТO, хТТ, var4.toString());
               }
            }
         }
      }
   }

   private static record CapturedPacket(long id, long time, String direction, Packet<?> packet, boolean cancelled, String rule, String error) {
   }

   private static record DelayedPacket(long due, String direction, Packet<?> packet, Object connection) {
   }

   private static record PacketRule(String id, String direction, Pattern pattern, String action, long delayMs, JsonObject match, JsonObject patch, int count) {
   }
}

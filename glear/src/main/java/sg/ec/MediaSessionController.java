package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
import com.mojang.blaze3d.platform.NativeImage;
import java.io.InputStream;
import java.net.URI;
import java.net.URLConnection;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MediaSessionController implements MinecraftAccess {
   private final ExecutorService ф = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, ЩГА);
      var1.setDaemon(true);
      return var1;
   });
   private final ExecutorService л = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, ЩГт);
      var1.setDaemon(true);
      return var1;
   });
   private final AtomicInteger х = new AtomicInteger();
   private volatile String лУ = "";
   private JsonObject з;
   private volatile boolean Пе;
   private int рН;
   private volatile MediaSessionController.MediaSessionState sessionState = MediaSessionController.MediaSessionState.EMPTY;
   private volatile MediaSessionController.PlaybackSnapshot playbackSnapshot = MediaSessionController.PlaybackSnapshot.EMPTY;
   private volatile String лб = "";
   private volatile String лС = "";
   private volatile ResourceLocation ш;
   private volatile ResourceLocation ц;
   private volatile String лд = "";
   private volatile String лИ = "";
   private volatile int рЩ;
   private volatile long хЦ = -1L;
   private volatile long х4 = -1L;
   private static final long Щрж = -1L;
   private static final long Щрщ = -1L;
   private static final long Щр7 = -1L;
   private static final long Щрl = -1L;
   private static final String Щро = new String("ack");
   private static final String ЩрЪ = new String("type");
   private static final String Щрй = new String("ok");
   private static final String ЩрЯ = new String("ok");
   private static final String ЩрЦ = new String("session");
   private static final String Щр4 = new String("session");
   private static final String Щря = new String("ok");
   private static final String Щр5 = new String("reason");
   private static final String Щрэ = new String("reason");
   private static final String Щр2 = new String("volume");
   private static final long Щр6 = -1L;
   private static final long Щр8 = -1L;
   private static final String Щрю = new String("no-session");
   private static final String Щрм = new String("media-bridge-unavailable");
   private static final String Щрь = new String("media-session-unavailable");
   private static final String Щри = new String("Не удалось подключиться к медиаплееру");
   private static final String Щре = new String("Медиаплеер временно недоступен");
   private static final String ЩрМ = new String("thumbId");
   private static final String Щрч = new String("thumb");
   private static final String Щрп = new String("Playing");
   private static final String ЩрЫ = new String("status");
   private static final String Щр诶 = new String("position");
   private static final String ЩрБ = new String("age");
   private static final long Щр西 = 2000L;
   private static final String ЩрК = new String("title");
   private static final String Щр弟 = new String("artist");
   private static final String ЩрО = new String("session");
   private static final String ЩрВ = new String("duration");
   private static final long ЩрЬ = 1000000L;
   private static final String ЩрУ = new String("duration");
   private static final String Щрб = new String("app");
   private static final String ЩрС = new String("canSeek");
   private static final String Щрд = new String("canNext");
   private static final String ЩрИ = new String("canPrev");
   private static final String Щр9 = new String("volume");
   private static final String Щрк = new String("Медиаплеер: не разобрал строку состояния: {}");
   private static final long Щр3 = 80L;
   private static final long Щр衣 = -1L;
   private static final long ЩрХ = -1L;
   private static final long Щр1 = 400L;
   private static final long Щрн = -1L;
   private static final long Щр_ = 350L;
   private static final long Щр0 = -1L;
   private static final long Щру = 200L;
   private static final long ЩрI = 2500L;
   private static final long Щры = -1L;
   private static final long Щрш = 5000L;
   private static final String Щрц = new String("dimasik");
   private static final String ЩГЕ = new String("pause");
   private static final String ЩГЗ = new String("play");
   private static final String ЩГН = new String("next");
   private static final String ЩГЩ = new String("previous");
   private static final String ЩГа = new String("seek");
   private static final String ЩГс = new String("volume");
   private static final String ЩГх = new String(".exe");
   private static final long ЩГ必 = 1000000L;
   private static final String ЩГП = new String("Media command {} has no active target");
   private static final String ЩГф = new String("dimasik-artwork");
   private static final String ЩГл = new String("data:image/");
   private static final String ЩГД = new String(";base64,");
   private static final String ЩГШ = new String("https://");
   private static final String ЩГР = new String("http://");
   private static final int ЩГз = 4194305;
   private static final int ЩГр = 4194304;
   private static final String ЩГГ = new String("Медиаплеер: обложка не прочитана: {}");
   private static final String ЩГт = new String("Dimasik-Media-Artwork");
   private static final String ЩГА = new String("Dimasik-Media-Command");
   private static final String ЩГг = new String("Dimasik/Music");
   private static final Logger Ш = LoggerFactory.getLogger(ЩГг);
   private static final MediaSessionController INSTANCE = new MediaSessionController();

   public MediaSessionController.PlaybackSnapshot getPlaybackSnapshot() {
      return this.playbackSnapshot;
   }

   public String ФЕ() {
      return Localization.translate(this.лб);
   }

   public boolean method_39_897f() {
      return this.sessionState.present() && !this.sessionState.playing();
   }

   private void Л(String var1, String var2) {
      this.л.execute(() -> {
         try {
            byte[] var3;
            if (var1.startsWith(ЩГл) && var1.contains(ЩГД)) {
               var3 = Base64.getDecoder().decode(var1.substring(var1.indexOf(44) + 1));
            } else if (!var1.startsWith(ЩГШ) && !var1.startsWith(ЩГР)) {
               var3 = Files.readAllBytes(Path.of(var1));
            } else {
               URLConnection var4 = URI.create(var1).toURL().openConnection();
               var4.setConnectTimeout(4000);
               var4.setReadTimeout(4000);

               try (InputStream var5 = var4.getInputStream()) {
                  var3 = var5.readNBytes(4194305);
               }
            }

            if (var3.length > 4194304) {
               return;
            }

            NativeImage var11 = NativeImage.read(var3);
            String var12 = "data:image/png;base64," + Base64.getEncoder().encodeToString(var3);
            MC.execute(() -> this.Е(var2, var11, var12));
         } catch (Exception var101) {
            Ш.warn(ЩГГ, var101.getMessage());
         }
      });
   }

   public String Фх() {
      String var1 = this.sessionState.app();
      if (var1.isBlank()) {
         return "";
      } else {
         String var2 = var1.endsWith(ЩГх) ? var1.substring(0, var1.length() - 4) : var1;
         int var3 = Math.max(var2.lastIndexOf(92), var2.lastIndexOf(33));
         if (var3 >= 0 && var3 + 1 < var2.length()) {
            var2 = var2.substring(var3 + 1);
         }

         return var2;
      }
   }

   public synchronized void э西() {
      if (this.method_39_444()) {
         this.эл();
      }
   }

   public synchronized void эД() {
      this.и(ЩГН, 0L);
   }

   private static String Щ(String var0, String var1) {
      return (var0 == null ? "" : var0.trim().toLowerCase(Locale.ROOT)) + (var1 == null ? "" : var1.trim().toLowerCase(Locale.ROOT));
   }

   public void э弟() {
      synchronized (this) {
         this.рН = 0;
         this.эя();
      }

      this.ф.shutdownNow();
      this.л.shutdownNow();
   }

   public boolean method_39_433() {
      return this.sessionState.volume() >= 0;
   }

   public String иж() {
      return this.sessionState.artist();
   }

   public boolean method_39_49() {
      return this.sessionState.present() && !this.sessionState.title().isBlank();
   }

   public synchronized void эЦ() {
      if (this.рН++ == 0) {
         Ш.info("System media integration disabled: its bridge implementation is missing from the recovered sources");
      }

      this.Пе = false;
      this.лб = "Системный медиаплеер отключён в восстановленной сборке";
   }

   private void э5() {
      ResourceLocation var1 = this.ш;
      ResourceLocation var2 = this.ц;
      this.ш = null;
      this.лд = "";
      this.ц = null;
      if (var1 != null) {
         MC.execute(() -> MC.getTextureManager().release(var1));
      }

      if (var2 != null) {
         MC.execute(() -> MC.getTextureManager().release(var2));
      }
   }

   private long Е(boolean var1, boolean var2, long var3, long var5) {
      boolean var7 = this.х4 < 0L || var3 > this.х4 + 80L;
      if (!var2) {
         this.рЩ = 0;
         this.хЦ = -1L;
         return var3;
      } else if (!var1) {
         this.рЩ = 0;
         this.хЦ = -1L;
         return var3;
      } else if (var7 && var5 > var3 + 400L) {
         this.рЩ = 0;
         this.хЦ = -1L;
         return var3;
      } else if (var3 >= var5 - 350L) {
         this.рЩ = 0;
         this.хЦ = -1L;
         return Math.max(var5, var3);
      } else {
         boolean var8 = this.хЦ >= 0L && var3 > this.хЦ + 200L;
         int var9 = var3 < 2500L ? 3 : 2;
         if (var8) {
            this.рЩ++;
            this.хЦ = var3;
            if (this.рЩ >= var9) {
               this.рЩ = 0;
               this.хЦ = -1L;
               return var3;
            } else {
               return var5;
            }
         } else {
            this.рЩ = 0;
            this.хЦ = var3;
            return var5;
         }
      }
   }

   public int ШО() {
      return Math.max(0, this.sessionState.volume());
   }

   private void р(JsonObject var1) {
      try {
         if (!var1.get(Щря).getAsBoolean()) {
            String var22 = var1.has(Щр5) ? var1.get(Щрэ).getAsString() : "";
            this.sessionState = new MediaSessionController.MediaSessionState(
               false, "", "", "", false, 0L, 0L, false, false, false, и(var1, Щр2, -1), System.nanoTime()
            );
            this.playbackSnapshot = MediaSessionController.PlaybackSnapshot.EMPTY;
            this.лИ = "";
            this.рЩ = 0;
            this.хЦ = -1L;
            this.х4 = -1L;

            this.лб = switch (var22) {
               case "no-session" -> "";
               case "media-bridge-unavailable" -> Щри;
               case "media-session-unavailable" -> Щре;
               default -> var22;
            };
            this.лС = "";
            this.э5();
            return;
         }

         this.лб = "";
         String var2 = т(var1, ЩрМ);
         String var3 = т(var1, Щрч);
         boolean var4 = Щрп.equalsIgnoreCase(т(var1, ЩрЫ));
         long var5 = Math.max(0L, var1.get(Щр诶).getAsLong());
         long var7 = var4 ? Math.clamp(Е(var1, ЩрБ, 0L), 0L, 2000L) : 0L;
         long var9 = var5 + var7;
         String var11 = т(var1, ЩрК);
         String var12 = т(var1, Щр弟);
         String var13 = т(var1, ЩрО) + Щ(var11, var12);
         this.playbackSnapshot = new MediaSessionController.PlaybackSnapshot(
            var13, var4, var9, Math.max(0L, var1.get(ЩрВ).getAsLong()), System.nanoTime() / 1000000L
         );
         long var14 = this.method_44a__long();
         boolean var16 = this.sessionState.present() && var13.equals(this.лИ);
         long var17 = this.Е(Math.max(0L, var1.get(ЩрУ).getAsLong()), var14, var16);
         long var19 = this.Е(var4, var16, var9, var14);
         this.лИ = var13;
         this.х4 = var9;
         this.sessionState = new MediaSessionController.MediaSessionState(
            true,
            var11,
            var12,
            т(var1, Щрб),
            var4,
            var19,
            var17,
            var1.get(ЩрС).getAsBoolean(),
            var1.get(Щрд).getAsBoolean(),
            var1.get(ЩрИ).getAsBoolean(),
            и(var1, Щр9, -1),
            System.nanoTime()
         );
         if (!var2.equals(this.лС)) {
            this.лС = var2;
            if (var3.isBlank()) {
               this.э5();
            } else {
               this.Л(var3, var2);
            }
         }
      } catch (Exception var211) {
         Ш.warn(Щрк, var211.getMessage());
      }
   }

   public synchronized void эИ() {
      if (!this.method_39_444()) {
         this.эл();
      }
   }

   public static MediaSessionController getInstance() {
      return INSTANCE;
   }

   public boolean method_39_418() {
      return this.sessionState.present() && this.sessionState.seekable() && this.sessionState.durationMs() > 0L;
   }

   public long method_420__long() {
      return this.sessionState.durationMs();
   }

   private void эь() {
      this.sessionState = MediaSessionController.MediaSessionState.EMPTY;
      this.playbackSnapshot = MediaSessionController.PlaybackSnapshot.EMPTY;
      this.лИ = "";
      this.рЩ = 0;
      this.хЦ = -1L;
      this.х4 = -1L;
      this.лб = "";
      this.лС = "";
      this.э5();
   }

   public ResourceLocation method_429__Identifier_1cexznr() {
      return this.ш;
   }

   public boolean method_39_5f1f() {
      return this.sessionState.canNext() || this.sessionState.canPrevious();
   }

   public String ип() {
      return this.лд;
   }

   public synchronized void хЕ(long var1) {
      long var3 = this.method_420__long();
      long var5 = Math.max(0L, var3 > 0L ? Math.min(var1, var3) : var1);
      MediaSessionController.MediaSessionState var7 = this.sessionState;
      this.sessionState = new MediaSessionController.MediaSessionState(
         var7.present(),
         var7.title(),
         var7.artist(),
         var7.app(),
         var7.playing(),
         var5,
         var7.durationMs(),
         var7.seekable(),
         var7.canNext(),
         var7.canPrevious(),
         var7.volume(),
         System.nanoTime()
      );
      this.и(ЩГа, var5);
   }

   private void Е(String var1, NativeImage var2, String var3) {
      if (this.Пе && var1.equals(this.лС)) {
         ResourceLocation var4 = this.ш;
         ResourceLocation var5 = this.ц;
         ResourceLocation var6 = ResourceLocation.fromNamespaceAndPath(Щрц, "music/artwork_" + this.х.incrementAndGet());
         MC.getTextureManager().register(var6, new DynamicTexture(() -> ЩГф, var2));
         this.ш = var6;
         this.лд = var3;
         this.ц = var4;
         if (var5 != null) {
            MC.getTextureManager().release(var5);
         }
      } else {
         var2.close();
      }
   }

   private long Е(long var1, long var3, boolean var5) {
      if (var1 > 0L) {
         return var1;
      } else {
         long var6 = this.sessionState.durationMs();
         return var5 && var6 > 0L && var3 < var6 + 5000L ? var6 : 0L;
      }
   }

   private static int и(JsonObject var0, String var1, int var2) {
      return var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsInt() : var2;
   }

   public synchronized void эI() {
      this.и(ЩГЩ, 0L);
   }

   private static long Е(JsonObject var0, String var1, long var2) {
      return var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsLong() : var2;
   }

   public synchronized void эл() {
      boolean var1 = this.method_39_444();
      MediaSessionController.MediaSessionState var2 = this.sessionState;
      this.sessionState = new MediaSessionController.MediaSessionState(
         var2.present(),
         var2.title(),
         var2.artist(),
         var2.app(),
         !var1,
         this.method_44a__long(),
         var2.durationMs(),
         var2.seekable(),
         var2.canNext(),
         var2.canPrevious(),
         var2.volume(),
         System.nanoTime()
      );
      this.и(var1 ? ЩГЕ : ЩГЗ, 0L);
   }

   public boolean method_39_444() {
      return this.sessionState.playing();
   }

   private void и(String var1, long var2) {
      Ш.debug("System media command {} unavailable in recovered build", var1);
   }

   public String иЖ() {
      return this.sessionState.title();
   }

   public synchronized void эя() {
      if (this.рН > 0) {
         this.рН--;
      }

      if (this.рН <= 0) {
         this.Пе = false;
         this.лУ = "";
         this.з = null;
         this.эь();
      }
   }

   public ResourceLocation method_412__Identifier_1cexznr() {
      return this.ц;
   }

   private static String т(JsonObject var0, String var1) {
      return var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsString() : "";
   }

   public synchronized void хТ(int var1) {
      int var2 = Math.max(0, Math.min(100, var1));
      MediaSessionController.MediaSessionState var3 = this.sessionState;
      this.sessionState = new MediaSessionController.MediaSessionState(
         var3.present(),
         var3.title(),
         var3.artist(),
         var3.app(),
         var3.playing(),
         var3.basePositionMs(),
         var3.durationMs(),
         var3.seekable(),
         var3.canNext(),
         var3.canPrevious(),
         var2,
         var3.receivedAt()
      );
      this.и(ЩГс, (long)var2);
   }

   private MediaSessionController() {
   }

   public long method_44a__long() {
      MediaSessionController.MediaSessionState var1 = this.sessionState;
      if (!var1.present()) {
         return 0L;
      } else {
         long var2 = var1.basePositionMs();
         if (var1.playing()) {
            var2 += Math.max(0L, (System.nanoTime() - var1.receivedAt()) / 1000000L);
         }

         long var4 = var1.durationMs();
         return var4 > 0L && var2 > var4 ? var4 : Math.max(0L, var2);
      }
   }

   private static record MediaSessionState(
      boolean present,
      String title,
      String artist,
      String app,
      boolean playing,
      long basePositionMs,
      long durationMs,
      boolean seekable,
      boolean canNext,
      boolean canPrevious,
      int volume,
      long receivedAt
   ) {
      private static final MediaSessionController.MediaSessionState EMPTY = new MediaSessionController.MediaSessionState(
         false, "", "", "", false, 0L, 0L, false, false, false, -1, 0L
      );
   }

   public static record PlaybackSnapshot(String track, boolean playing, long positionMs, long durationMs, long receivedAtMs) {
      private static final MediaSessionController.PlaybackSnapshot EMPTY = new MediaSessionController.PlaybackSnapshot("", false, 0L, 0L, 0L);
   }
}

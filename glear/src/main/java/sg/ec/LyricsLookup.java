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
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LyricsLookup {
   private static final String фю = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/128.0.0.0 Safari/537.36";
   private final AtomicInteger а = new AtomicInteger();
   private final ExecutorService х = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, ащЗ);
      var1.setDaemon(true);
      return var1;
   });
   private final ExecutorService 必 = Executors.newFixedThreadPool(2, var0 -> {
      Thread var1 = new Thread(var0, ащЕ);
      var1.setDaemon(true);
      return var1;
   });
   private final Object 诶 = new Object();
   private final Map<String, LyricsLookup.CachedLyrics> Зя = new LinkedHashMap<>(32, 0.75F, true);
   private volatile String фм = "";
   private volatile List<String> ЗЙ = List.of();
   private volatile List<LyricsLookup.TimelineWord> ЗФ = List.of();
   private volatile int Дб = 1;
   private volatile String фь;
   private volatile boolean хб;
   private volatile boolean хС;
   private volatile long съ;
   private static final float авй = 0.75F;
   private static final String авЯ = new String("Текст не найден");
   private static final String авЦ = new String("Ищем текст...");
   private static final String ав4 = new String("Текст не найден");
   private static final float авя = 1000000.0F;
   private static final long ав5 = 1000000L;
   private static final long авэ = 20000L;
   private static final long ав2 = 5000L;
   private static final long ав6 = 9000L;
   private static final float ав8 = 0.08F;
   private static final long авю = 20000L;
   private static final long авм = 5000L;
   private static final float авь = 0.9999F;
   private static final long ави = 3500L;
   private static final long аве = 5000L;
   private static final String авМ = new String("https://genius.com/");
   private static final String авч = new String("Текст не найден");
   private static final String авп = new String("Текст не найден");
   private static final String авЫ = new String("\\s+");
   private static final long ав诶 = -1L;
   private static final long авБ = -1L;
   private static final String ав西 = new String("\\s+");
   private static final long авК = 4000L;
   private static final long ав弟 = 2000L;
   private static final long авО = 80L;
   private static final float авВ = 1000.0F;
   private static final String авЬ = new String("syncedLyrics");
   private static final long авУ = Long.MAX_VALUE;
   private static final String авб = new String("syncedLyrics");
   private static final String авС = new String("duration");
   private static final long авд = 1000L;
   private static final long авИ = 12000L;
   private static final long ав9 = 4000L;
   private static final long авк = 15000L;
   private static final String ав3 = new String("chorus");
   private static final String ав衣 = new String("pre-chorus");
   private static final String авХ = new String("prechorus");
   private static final String ав1 = new String("bridge");
   private static final String авн = new String("verse");
   private static final String ав_ = new String("intro");
   private static final String ав0 = new String("припев");
   private static final String аву = new String("предприпев");
   private static final String авI = new String("куплет");
   private static final String авы = new String("бридж");
   private static final String авш = new String("проигрыш");
   private static final String авц = new String("pre-chorus");
   private static final String ажЕ = new String("prechorus");
   private static final String ажЗ = new String("предприпев");
   private static final String ажН = new String("chorus");
   private static final String ажЩ = new String("припев");
   private static final String ажа = new String("bridge");
   private static final String ажс = new String("бридж");
   private static final String ажх = new String("проигрыш");
   private static final String аж必 = new String("\\R");
   private static final String ажП = new String("instrumental");
   private static final String ажф = new String("♪");
   private static final long ажл = 60000L;
   private static final double ажД = 1000.0;
   private static final String ажШ = new String("https://genius.com/");
   private static final String ажР = new String("response");
   private static final String ажз = new String("sections");
   private static final String ажр = new String("hits");
   private static final String ажГ = new String("result");
   private static final String ажт = new String("url");
   private static final String ажА = new String("title");
   private static final String ажг = new String("artist_names");
   private static final String ажЖ = new String("primary_artist_names");
   private static final String ажЭ = new String("data-lyrics-container=\"true\"");
   private static final String ажЙ = new String("<div");
   private static final String ажФ = new String("ContributorsCredit");
   private static final String ажЮ = new String("div-gpt-ad");
   private static final String ажъ = new String("data-exclude-from-selection");
   private static final String ажЛ = new String("<br");
   private static final String ажO = new String("[");
   private static final String ажТ = new String("\n");
   private static final String ажЧ = new String("\n");
   private static final String ажв = new String("You might also like");
   private static final String ажж = new String("Embed");
   private static final String ажщ = new String("contributors");
   private static final String аж7 = new String("data-exclude-from-selection=\"true\"");
   private static final String ажl = new String("<div");
   private static final String ажо = new String("</div>");
   private static final String ажЪ = new String("<div");
   private static final String ажй = new String("</div>");
   private static final String ажЯ = new String("GET");
   private static final String ажЦ = new String("lrclib.net");
   private static final String аж4 = new String("User-Agent");
   private static final String ажя = new String("lrclib.net");
   private static final String аж5 = new String("Dimasik/3.0 (lyrics)");
   private static final String ажэ = new String(
      "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/128.0.0.0 Safari/537.36"
   );
   private static final String аж2 = new String("Accept");
   private static final String аж6 = new String("application/json,text/plain,*/*");
   private static final String аж8 = new String("Referer");
   private static final String ажю = new String("lrclib.net");
   private static final String ажм = new String(
      "(?i)\\s*[\\(\\[{][^\\)\\]\\}]*\\b(official|lyrics|audio|video|visualizer|remaster(?:ed)?|hd|4k|slowed|reverb|topic|performance|live)\\b[^\\)\\]\\}]*[\\)\\]}]"
   );
   private static final String ажь = new String("(?i)\\s*-\\s*topic\\b");
   private static final String ажи = new String("\\s+");
   private static final String аже = new String(" ");
   private static final String ажМ = new String("&#(x[0-9a-fA-F]+|[0-9]+);");
   private static final String ажч = new String("x");
   private static final String ажп = new String("x");
   private static final String ажЫ = new String("&nbsp;");
   private static final String аж诶 = new String(" ");
   private static final String ажБ = new String("&ZeroWidthSpace;");
   private static final String аж西 = new String("&shy;");
   private static final String ажК = new String("&rsquo;");
   private static final String аж弟 = new String("’");
   private static final String ажО = new String("&lsquo;");
   private static final String ажВ = new String("‘");
   private static final String ажЬ = new String("&ldquo;");
   private static final String ажУ = new String("“");
   private static final String ажб = new String("&rdquo;");
   private static final String ажС = new String("”");
   private static final String ажд = new String("&amp;");
   private static final String ажИ = new String("&");
   private static final String аж9 = new String("&quot;");
   private static final String ажк = new String("\"");
   private static final String аж3 = new String("&#39;");
   private static final String аж衣 = new String("'");
   private static final String ажХ = new String("&apos;");
   private static final String аж1 = new String("'");
   private static final String ажн = new String("&#x27;");
   private static final String аж_ = new String("'");
   private static final String аж0 = new String("&lt;");
   private static final String ажу = new String("<");
   private static final String ажI = new String("&gt;");
   private static final String ажы = new String(">");
   private static final String ажш = new String("&nbsp;");
   private static final String ажц = new String(" ");
   private static final String ащЕ = new String("dimasik-lyrics-net");
   private static final String ащЗ = new String("dimasik-lyrics");
   private static final String ащН = new String("(?i)<br\\s*/?>");
   private static final String ащЩ = new String("<[^>]+>");
   private static final String аща = new String("\\[(\\d{1,2}):(\\d{2}(?:[:.]\\d{1,3})?)]\\s*(.*)");
   private static final String ащс = new String("(?i)\\[offset:\\s*([+-]?\\d+)]");
   private static final String ащх = new String("^\\[.*]$");
   private static final LyricsLookup З = new LyricsLookup();
   private static final Pattern К = Pattern.compile(ащН);
   private static final Pattern 弟 = Pattern.compile(ащЩ);
   private static final Pattern О = Pattern.compile(аща);
   private static final Pattern В = Pattern.compile(ащс);
   private static final Pattern Ь = Pattern.compile(ащх);

   private static String о弟(String var0) {
      Matcher var1 = Pattern.compile(ажМ).matcher(var0);
      StringBuilder sx = new StringBuilder();

      while (var1.find()) {
         try {
            String sxx = var1.group(1);
            int sxxx = Integer.parseInt(sxx.startsWith(ажч) ? sxx.substring(1) : sxx, sxx.startsWith(ажп) ? 16 : 10);
            var1.appendReplacement(sx, Matcher.quoteReplacement(Character.isValidCodePoint(sxxx) ? new String(Character.toChars(sxxx)) : ""));
         } catch (IllegalArgumentException var5) {
            var1.appendReplacement(sx, "");
         }
      }

      var1.appendTail(sx);
      return sx.toString()
         .replace(ажЫ, аж诶)
         .replace(ажБ, "")
         .replace(аж西, "")
         .replace(ажК, аж弟)
         .replace(ажО, ажВ)
         .replace(ажЬ, ажУ)
         .replace(ажб, ажС)
         .replace(ажд, ажИ)
         .replace(аж9, ажк)
         .replace(аж3, аж衣)
         .replace(ажХ, аж1)
         .replace(ажн, аж_)
         .replace(аж0, ажу)
         .replace(ажI, ажы)
         .replace(ажш, ажц);
   }

   private List<LyricsLookup.TimedLine> а(List<LyricsLookup.TimedLine> var1) {
      if (var1.size() < 2) {
         return var1;
      } else {
         int var2;
         for (var2 = 0; var2 + 1 < var1.size(); var2++) {
            long var3 = var1.get(var2).startMs();
            long var5 = var1.get(var2 + 1).startMs() - var3;
            if (var3 > 4000L || var5 < 15000L) {
               break;
            }
         }

         return var2 == 0 ? var1 : var1.subList(var2, var1.size());
      }
   }

   public void Ма() {
      this.а.incrementAndGet();
      this.фм = "";
      this.ЗЙ = List.of();
      this.ЗФ = List.of();
      this.Дб = 1;
      this.хС = false;
      this.хб = false;
      this.съ = 0L;
      this.фь = ав4;
   }

   private void Ы(List<LyricsLookup.TimedLine> var1) {
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();
      int var4 = 0;

      for (int var5 = 0; var5 < var1.size(); var5++) {
         LyricsLookup.TimedLine var6 = var1.get(var5);
         if (!оЕ(var6.text()) && !var6.text().isBlank()) {
            String[] var7 = var6.text().split(ав西);
            long var8 = var6.startMs();
            long var10 = var5 + 1 < var1.size() ? var1.get(var5 + 1).startMs() : var8 + 4000L;
            if (var10 <= var8) {
               var10 = var8 + 2000L;
            }

            int var12 = 0;

            for (String var16 : var7) {
               if (!var16.isBlank()) {
                  var12++;
               }
            }

            var12 = Math.max(1, var12);
            long var31 = var10 - var8;
            long var32 = var8 + var31;
            long var17 = var8;
            int var19 = 0;
            int var20 = var2.size();
            var2.add(var6.text());

            for (String var24 : var7) {
               if (!var24.isBlank()) {
                  int var25 = Math.max(2, var24.length());
                  long var26 = Math.max(80L, var31 / (long)var12);
                  long var28 = var19 + 1 == var12 ? var32 : Math.min(var32, var17 + var26);
                  var3.add(new LyricsLookup.TimelineWord(var20, var19, var25, var17, var28));
                  var4 += var25;
                  var17 = var28;
                  var19++;
               }
            }
         }
      }

      this.ЗЙ = var2;
      this.ЗФ = var3;
      this.Дб = Math.max(1, var4);
   }

   private LyricsLookup.PlaybackFrame с(long var1, long var3) {
      if (var3 < 20000L) {
         return new LyricsLookup.PlaybackFrame(0, -1, this.ЗЙ, "", false);
      } else {
         long var5 = Math.max(5000L, Math.min(9000L, (long)((float)var3 * 0.08F)));
         long var7 = Math.max(var5 + 20000L, var3 - 5000L);
         if (var1 < var5) {
            return new LyricsLookup.PlaybackFrame(0, -1, this.ЗЙ, "", false);
         } else {
            float var9 = Math.max(0.0F, Math.min(0.9999F, (float)(var1 - var5) / (float)(var7 - var5)));
            float var10 = var9 * (float)this.Дб;
            int var11 = 0;
            LyricsLookup.TimelineWord var12 = this.ЗФ.getFirst();

            for (LyricsLookup.TimelineWord var14 : this.ЗФ) {
               var11 += var14.weight();
               var12 = var14;
               if (var10 < (float)var11) {
                  break;
               }
            }

            return new LyricsLookup.PlaybackFrame(
               var12.line(), var12.word(), this.ЗЙ, "", true, Math.clamp((var10 - (float)var11 + (float)var12.weight()) / (float)var12.weight(), 0.0F, 1.0F)
            );
         }
      }
   }

   public boolean Iг() {
      return this.хб && !this.ЗЙ.isEmpty();
   }

   public void method_441__void(String var1, String var2, long var3) {
      String var5 = (оя(var1) + "\n" + оя(var2)).toLowerCase(Locale.ROOT);
      if (!var5.isBlank()) {
         if (var5.equals(this.фм)) {
            if (var3 > 0L && this.съ <= 0L) {
               this.съ = var3;
               int var8 = this.а.incrementAndGet();
               this.х.execute(() -> this.ъ(var8, var1, var2, var3));
            }
         } else {
            LyricsLookup.CachedLyrics var6 = this.ъ(var5);
            this.фм = var5;
            this.съ = var3;
            int var7 = this.а.incrementAndGet();
            if (var6 != null) {
               this.ъ(var6);
               if (var3 > 0L && !var6.timed()) {
                  this.х.execute(() -> this.ъ(var7, var1, var2, var3));
               }
            } else {
               this.хб = false;
               this.ЗЙ = List.of();
               this.ЗФ = List.of();
               this.Дб = 1;
               this.хС = false;
               this.фь = авЦ;
               this.х.execute(() -> this.ъ(var7, var1, var2, var3));
            }
         }
      }
   }

   private void о_(int var1) {
      if (!this.п(var1)) {
         this.ЗЙ = List.of();
         this.ЗФ = List.of();
         this.Дб = 1;
         this.хС = false;
         this.хб = false;
         this.фь = авп;
      }
   }

   private static int l(String var0) {
      String var1 = var0.toLowerCase(Locale.ROOT);
      if (var1.contains(авц) || var1.contains(ажЕ) || var1.contains(ажЗ)) {
         return 180;
      } else if (!var1.contains(ажН) && !var1.contains(ажЩ)) {
         return !var1.contains(ажа) && !var1.contains(ажс) && !var1.contains(ажх) ? 80 : 130;
      } else {
         return 150;
      }
   }

   private List<LyricsLookup.TimedLine> ъ(String var1, long var2) {
      try {
         String var4 = this.I(var1, "");
         if (var4.isBlank()) {
            return List.of();
         } else {
            JsonElement var5 = JsonParser.parseString(var4);
            if (!var5.isJsonArray()) {
               return List.of();
            } else {
               List var6 = List.of();
               List var7 = List.of();
               long var8 = Long.MAX_VALUE;
               int var10 = 0;

               for (JsonElement var12 : var5.getAsJsonArray()) {
                  if (var12.isJsonObject()) {
                     JsonObject var13 = var12.getAsJsonObject();
                     List<LyricsLookup.TimedLine> var14 = this.parseLrc(а(var13, авб));
                     if (!var14.isEmpty()) {
                        if (var6.isEmpty()) {
                           var6 = var14;
                        }

                        long var15 = method_35(var13, авС) * 1000L;
                        if (var2 > 0L && var15 > 0L) {
                           long var17 = Math.abs(var15 - var2);
                           if (var17 < var8) {
                              var8 = var17;
                              var7 = var14;
                           }
                        }

                        if (++var10 >= 8) {
                           break;
                        }
                     }
                  }
               }

               return !var7.isEmpty() && var8 <= 12000L ? var7 : var6;
            }
         }
      } catch (Throwable var191) {
         return List.of();
      }
   }

   private boolean п(int var1) {
      return var1 != this.а.get();
   }

   private void ъ(LyricsLookup.CachedLyrics var1) {
      this.ЗЙ = var1.lines();
      this.ЗФ = var1.timeline();
      this.Дб = var1.totalWeight();
      this.хС = var1.timed();
      this.хб = !var1.lines().isEmpty();
      this.фь = this.хб ? "" : авч;
   }

   private List<LyricsLookup.TimedLine> method_34(List<LyricsLookup.TimedLine> var1) {
      ArrayList var2 = new ArrayList();
      long var3 = 0L;

      for (LyricsLookup.TimedLine var6 : var1) {
         if (!оЕ(var6.text()) && !var6.text().isBlank()) {
            long var7 = var6.startMs();
            if (var3 > var7) {
               var7 = var3;
            }

            var3 = 0L;
            var2.add(var7 == var6.startMs() ? var6 : new LyricsLookup.TimedLine(var7, var6.text()));
         } else {
            var3 = Math.max(var3, var6.startMs());
         }
      }

      return var2;
   }

   private List<LyricsLookup.TimedLine> parseLrc(String var1) {
      if (var1 != null && !var1.isBlank()) {
         ArrayList<LyricsLookup.TimedLine> var2 = new ArrayList<>();
         long var3 = 0L;

         for (String var8 : var1.split(аж必)) {
            String var9 = var8.trim();
            if (!var9.isBlank()) {
               Matcher var10 = В.matcher(var9);
               if (var10.find()) {
                  try {
                     var3 = Long.parseLong(var10.group(1));
                  } catch (NumberFormatException var14) {
                  }
               } else {
                  Matcher var11 = О.matcher(var9);
                  if (var11.find()) {
                     String var12 = LyricTextNormalizer.normalize(о弟(var11.group(3)));
                     if (!var12.isBlank()) {
                        String var13 = var12.toLowerCase(Locale.ROOT);
                        if (!var13.contains(ажП) && !var13.equals(ажф)) {
                           var2.add(new LyricsLookup.TimedLine(ъ(var11.group(1), var11.group(2)) + var3, var12));
                        }
                     }
                  }
               }
            }
         }

         var2.sort((var0, var1x) -> Long.compare(var0.startMs(), var1x.startMs()));
         return var2;
      } else {
         return List.of();
      }
   }

   private static String о2(String var0) {
      return URLEncoder.encode(var0, StandardCharsets.UTF_8);
   }

   public void М4() {
      this.а.incrementAndGet();
      this.х.shutdownNow();
      this.必.shutdownNow();
   }

   private <T> List<T> ъ(CompletableFuture<List<T>> var1, long var2) {
      try {
         List var4 = var1.get(var2, TimeUnit.MILLISECONDS);
         return var4 == null ? List.of() : var4;
      } catch (Throwable var51) {
         var1.cancel(true);
         return List.of();
      }
   }

   private LyricsLookup.PlaybackFrame ъ(long var1) {
      LyricsLookup.TimelineWord var3 = this.ЗФ.getFirst();
      if (var1 < var3.startMs()) {
         return new LyricsLookup.PlaybackFrame(0, -1, this.ЗЙ, "", false);
      } else {
         LyricsLookup.TimelineWord var4 = var3;

         for (LyricsLookup.TimelineWord var6 : this.ЗФ) {
            if (var6.startMs() > var1) {
               break;
            }

            var4 = var6;
         }

         float var7 = Math.clamp((float)(var1 - var4.startMs()) / (float)Math.max(1L, var4.endMs() - var4.startMs()), 0.0F, 1.0F);
         return new LyricsLookup.PlaybackFrame(var4.line(), var4.word(), this.ЗЙ, "", true, var7);
      }
   }

   private static boolean оЕ(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = var0.trim();
         if (Ь.matcher(var1).matches()) {
            return true;
         } else {
            String var2 = var1.toLowerCase(Locale.ROOT);
            return var2.equals(ав3)
               || var2.equals(ав衣)
               || var2.equals(авХ)
               || var2.equals(ав1)
               || var2.equals(авн)
               || var2.equals(ав_)
               || var2.equals(ав0)
               || var2.equals(аву)
               || var2.equals(авI)
               || var2.equals(авы)
               || var2.equals(авш);
         }
      } else {
         return false;
      }
   }

   private LyricsLookup.CachedLyrics ъ(String var1) {
      synchronized (this.诶) {
         return this.Зя.get(var1);
      }
   }

   private void ъ(int var1, String var2, String var3, long var4) {
      try {
         String var6 = Г(var2, var3);
         if (var6.isBlank()) {
            this.о_(var1);
            return;
         }

         CompletableFuture<List<LyricsLookup.TimedLine>> var7 = CompletableFuture.supplyAsync(() -> this.method_34(this.а(this.ъ(var2, var3, var4))), this.必);
         CompletableFuture<List<String>> var8 = CompletableFuture.supplyAsync(() -> this.ъ(var6, var2, var3), this.必);
         List<LyricsLookup.TimedLine> var9 = this.ъ(var7, 3500L);
         if (this.п(var1)) {
            return;
         }

         if (var9 != null && !var9.isEmpty()) {
            this.Ы(var9);
            if (!this.ЗЙ.isEmpty() && !this.ЗФ.isEmpty()) {
               var8.cancel(true);
               this.хС = true;
               this.хб = true;
               this.фь = "";
               this.МI();
               return;
            }
         }

         List<String> var10 = this.ъ(var8, 5000L);
         if (this.п(var1)) {
            return;
         }

         if (var10 == null || var10.isEmpty()) {
            this.о_(var1);
            return;
         }

         this.Г(var10);
         this.хС = false;
         this.хб = true;
         this.фь = "";
         this.МI();
      } catch (Throwable var111) {
         if (!this.п(var1)) {
            this.о_(var1);
         }
      }
   }

   public String method_35_43d() {
      return this.фь;
   }

   private String method_441__String_10kvj7p(String var1, String var2, String var3) throws Exception {
      String var4 = this.I("https://genius.com/api/search/song?q=" + URLEncoder.encode(var1, StandardCharsets.UTF_8), ажШ);
      JsonObject var5 = JsonParser.parseString(var4).getAsJsonObject();
      JsonArray var6 = var5.getAsJsonObject(ажР).getAsJsonArray(ажз);
      String var7 = оя(var2).toLowerCase(Locale.ROOT);
      String var8 = оя(var3).toLowerCase(Locale.ROOT);
      String var9 = "";

      for (JsonElement var11 : var6) {
         JsonArray var12 = var11.getAsJsonObject().getAsJsonArray(ажр);
         if (var12 != null) {
            for (JsonElement var14 : var12) {
               JsonObject var15 = var14.getAsJsonObject().getAsJsonObject(ажГ);
               if (var15 != null) {
                  String var16 = а(var15, ажт);
                  if (!var16.isBlank()) {
                     if (var9.isEmpty()) {
                        var9 = var16;
                     }

                     String var17 = а(var15, ажА).toLowerCase(Locale.ROOT);
                     String var18 = а(var15, ажг);
                     if (var18.isBlank()) {
                        var18 = а(var15, ажЖ);
                     }

                     var18 = var18.toLowerCase(Locale.ROOT);
                     boolean var19 = var8.isBlank() || var17.contains(var8) || var8.contains(var17);
                     boolean var20 = var7.isBlank() || var18.contains(var7) || var7.contains(var18);
                     if (var19 && var20) {
                        return var16;
                     }
                  }
               }
            }
         }
      }

      return var9;
   }

   public LyricsLookup.PlaybackFrame frameAtSeconds(float var1) {
      return this.ъ((long)(Math.max(0.0F, var1) * 1000000.0F), 1000000L);
   }

   private static String Г(String var0, String var1) {
      String var2 = оя(var1);
      String var3 = оя(var0);
      if (var2.isBlank() && var3.isBlank()) {
         return "";
      } else if (var3.isBlank()) {
         return var2;
      } else {
         return var2.isBlank() ? var3 : var3 + " " + var2;
      }
   }

   private static long ъ(String var0, String var1) {
      String var2 = var1.replace(':', '.');
      return (long)Integer.parseInt(var0) * 60000L + (long)(Double.parseDouble(var2) * 1000.0);
   }

   private static String а(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      return var2 != null && !var2.isJsonNull() ? var2.getAsString() : "";
   }

   private String Р(String var1, int var2) {
      if (var2 < 0) {
         return null;
      } else {
         int var3 = var1.indexOf(62, var2);
         if (var3 < 0) {
            return null;
         } else {
            int var4 = 1;
            int var5 = var3 + 1;

            while (var5 < var1.length() && var4 > 0) {
               int var6 = var1.indexOf(ажЪ, var5);
               int var7 = var1.indexOf(ажй, var5);
               if (var7 < 0) {
                  return var1.substring(var3 + 1);
               }

               if (var6 >= 0 && var6 < var7) {
                  var4++;
                  var5 = var6 + 4;
               } else {
                  if (--var4 == 0) {
                     return var1.substring(var3 + 1, var7);
                  }

                  var5 = var7 + 6;
               }
            }

            return var1.substring(var3 + 1);
         }
      }
   }

   private void МI() {
      if (!this.фм.isBlank() && !this.ЗЙ.isEmpty() && !this.ЗФ.isEmpty()) {
         synchronized (this.诶) {
            this.Зя.put(this.фм, new LyricsLookup.CachedLyrics(this.ЗЙ, this.ЗФ, this.Дб, this.хС));

            while (this.Зя.size() > 24) {
               Iterator<String> var2 = this.Зя.keySet().iterator();
               if (!var2.hasNext()) {
                  break;
               }

               this.Зя.remove(var2.next());
            }
         }
      }
   }

   private List<LyricsLookup.TimedLine> ъ(String var1, String var2, int var3) {
      try {
         String var4 = "https://lrclib.net/api/get?track_name=" + о2(var2) + "&artist_name=" + о2(var1);
         if (var3 > 0) {
            var4 = var4 + "&duration=" + var3;
         }

         String var5 = this.I(var4, "");
         if (var5.isBlank()) {
            return List.of();
         } else {
            JsonElement var6 = JsonParser.parseString(var5);
            return !var6.isJsonObject() ? List.of() : this.parseLrc(а(var6.getAsJsonObject(), авЬ));
         }
      } catch (Throwable var71) {
         return List.of();
      }
   }

   private static String оя(String var0) {
      if (var0 == null) {
         return "";
      } else {
         String var1 = var0.replace('—', '-').replace('–', '-');
         var1 = var1.replaceAll(ажм, "");
         var1 = var1.replaceAll(ажь, "");
         return var1.replaceAll(ажи, аже).trim();
      }
   }

   public LyricsLookup() {
      this.фь = авЯ;
   }

   public static LyricsLookup getInstance() {
      return З;
   }

   public LyricsLookup.PlaybackFrame ъ(long var1, long var3) {
      if (this.хб && !this.ЗЙ.isEmpty() && !this.ЗФ.isEmpty()) {
         long var5 = Math.max(0L, var1);
         return this.хС ? this.ъ(var5) : this.с(var5, var3);
      } else {
         return new LyricsLookup.PlaybackFrame(-1, -1, List.of(), this.фь, false);
      }
   }

   private String I(String var1, String var2) throws Exception {
      HttpURLConnection var3 = (HttpURLConnection)URI.create(var1).toURL().openConnection();
      var3.setRequestMethod(ажЯ);
      boolean var4 = var1.contains(ажЦ);
      var3.setConnectTimeout(var4 ? 1800 : 2500);
      var3.setReadTimeout(var4 ? 2800 : 5000);
      var3.setInstanceFollowRedirects(true);
      var3.setRequestProperty(аж4, var1.contains(ажя) ? аж5 : ажэ);
      var3.setRequestProperty(аж2, аж6);
      if (var2 != null && !var2.isBlank()) {
         var3.setRequestProperty(аж8, var2);
      }

      int var5 = var3.getResponseCode();
      InputStream var6 = var5 >= 200 && var5 < 300 ? var3.getInputStream() : var3.getErrorStream();
      StringBuilder var7 = new StringBuilder();
      BufferedReader var8 = new BufferedReader(new InputStreamReader(var6 == null ? InputStream.nullInputStream() : var6, StandardCharsets.UTF_8));

      String var9;
      try {
         while ((var9 = var8.readLine()) != null) {
            var7.append(var9).append('\n');
         }
      } catch (Throwable var13) {
         try {
            var8.close();
         } catch (Throwable var12) {
            var13.addSuppressed(var12);
         }

         throw var13;
      }

      var8.close();
      if (var5 >= 200 && var5 < 300) {
         return var7.toString();
      } else if (var1.contains(ажю)) {
         return "";
      } else {
         throw new IllegalStateException("lyrics " + var5);
      }
   }

   private List<String> д(String var1) {
      ArrayList var2 = new ArrayList();
      int var3 = 0;

      while (true) {
         int var4 = var1.indexOf(ажЭ, var3);
         if (var4 < 0) {
            return var2;
         }

         String var5 = this.Р(var1, var1.lastIndexOf(ажЙ, var4));
         var3 = var4 + 28;
         if (var5 != null && !var5.isBlank()) {
            if (var5.contains(ажФ) || var5.contains(ажЮ) || var5.contains(ажъ)) {
               var5 = this.оЙ(var5);
            }

            if (var5.contains(ажЛ) || var5.contains(ажO)) {
               var5 = К.matcher(var5).replaceAll(ажТ);
               var5 = 弟.matcher(var5).replaceAll("");
               var5 = о弟(var5);

               for (String var9 : var5.split(ажЧ)) {
                  String var10 = LyricTextNormalizer.normalize(var9);
                  if (!var10.isBlank() && !var10.equalsIgnoreCase(ажв) && !var10.equalsIgnoreCase(ажж) && !var10.toLowerCase(Locale.ROOT).contains(ажщ)) {
                     var2.add(var10);
                  }
               }
            }
         }
      }
   }

   private static long method_35(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      if (var2 != null && !var2.isJsonNull() && var2.isJsonPrimitive()) {
         try {
            return Math.round(var2.getAsDouble());
         } catch (Throwable var4) {
            return 0L;
         }
      } else {
         return 0L;
      }
   }

   public void ж(String var1, String var2) {
      this.method_441__void(var1, var2, 0L);
   }

   public String[] method_44a__String_10kvj7pArray1(float var1) {
      LyricsLookup.PlaybackFrame var2 = this.frameAtSeconds(var1);
      return !var2.ok()
         ? new String[]{"", this.фь, ""}
         : new String[]{
            var2.line() > 0 ? this.ЗЙ.get(var2.line() - 1) : "", this.ЗЙ.get(var2.line()), var2.line() < this.ЗЙ.size() - 1 ? this.ЗЙ.get(var2.line() + 1) : ""
         };
   }

   private void Г(List<String> var1) {
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();
      int var4 = 0;
      int var5 = 0;

      for (String var7 : var1) {
         if (оЕ(var7)) {
            var5 += l(var7);
         } else {
            int var8 = var2.size();
            var2.add(var7);
            String[] var9 = var7.split(авЫ);
            boolean var10 = true;

            for (int var11 = 0; var11 < var9.length; var11++) {
               if (!var9[var11].isBlank()) {
                  int var12 = 3 + Math.min(4, var9[var11].length() / 4);
                  if (var10) {
                     var12 += var5;
                     var5 = 0;
                     var10 = false;
                  }

                  var3.add(new LyricsLookup.TimelineWord(var8, var11, var12, -1L, -1L));
                  var4 += var12;
               }
            }
         }
      }

      this.ЗЙ = var2;
      this.ЗФ = var3;
      this.Дб = Math.max(1, var4);
   }

   private String оЙ(String var1) {
      StringBuilder var2 = new StringBuilder();
      int var3 = 0;

      while (true) {
         int var4 = var1.indexOf(аж7, var3);
         if (var4 < 0) {
            var2.append(var1.substring(var3));
            return var2.toString();
         }

         int var5 = var1.lastIndexOf(ажl, var4);
         if (var5 < var3) {
            var5 = var4;
         }

         var2.append(var1, var3, var5);
         String var6 = this.Р(var1, var5);
         var3 = var6 == null ? var4 + 34 : var1.indexOf(var6, var5) + var6.length();
         int var7 = var1.indexOf(ажо, var3);
         if (var7 >= 0) {
            var3 = var7 + 6;
         }
      }
   }

   private List<String> ъ(String var1, String var2, String var3) {
      try {
         String var4 = this.method_441__String_10kvj7p(var1, var2, var3);
         return var4 != null && !var4.isBlank() ? this.д(this.I(var4, авМ)) : List.of();
      } catch (Throwable var51) {
         return List.of();
      }
   }

   private List<LyricsLookup.TimedLine> ъ(String var1, String var2, long var3) {
      String var5 = оя(var1);
      String var6 = оя(var2);
      int var7 = var3 > 0L ? Math.round((float)var3 / 1000.0F) : 0;
      if (var7 > 0) {
         List<LyricsLookup.TimedLine> var8 = this.ъ(var5, var6, var7);
         if (!var8.isEmpty()) {
            return var8;
         }
      }

      List<LyricsLookup.TimedLine> var9 = this.ъ("https://lrclib.net/api/search?track_name=" + о2(var6) + "&artist_name=" + о2(var5), var3);
      if (!var9.isEmpty()) {
         return var9;
      } else {
         var9 = this.ъ("https://lrclib.net/api/search?q=" + о2(Г(var1, var2)), var3);
         return !var9.isEmpty() ? var9 : this.ъ(var5, var6, 0);
      }
   }

   private static record CachedLyrics(List<String> lines, List<LyricsLookup.TimelineWord> timeline, int totalWeight, boolean timed) {
   }

   public static record PlaybackFrame(int line, int word, List<String> lines, String message, boolean singing, float wordProgress) {
      public PlaybackFrame(int var1, int var2, List<String> var3, String var4, boolean var5) {
         this(var1, var2, var3, var4, var5, 0.0F);
      }

      public boolean ok() {
         return this.lines != null && !this.lines.isEmpty();
      }

      public String[] words(int var1) {
         if (var1 >= 0 && var1 < this.lines.size()) {
            String var2 = this.lines.get(var1);
            return var2 != null && !var2.isBlank() ? var2.split("\\s+") : new String[0];
         } else {
            return new String[0];
         }
      }
   }

   private static record TimedLine(long startMs, String text) {
   }

   private static record TimelineWord(int line, int word, int weight, long startMs, long endMs) {
   }
}

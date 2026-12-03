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
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.StringReader;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.time.Duration;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.text.MutableAttributeSet;
import javax.swing.text.html.HTML.Tag;
import javax.swing.text.html.HTMLEditorKit.ParserCallback;
import javax.swing.text.html.parser.ParserDelegator;

public final class MusicLyricsService {
   private static final String Е6я = new String("SHA-256");
   private static final String Е62 = new String("\\s+[-–—]\\s+");
   private static final String Е66 = new String("\\s*[-–—]\\s*");
   private static final String Е6ю = new String("[A-Za-z0-9_. ]{3,40}");
   private static final String Е6м = new String(".*[А-Яа-яЁё].*");
   private static final String Е6ь = new String("\\s*\\([^)]*\\)");
   private static final String Е6е = new String("instrumental");
   private static final String Е6М = new String("id");
   private static final String Е6ч = new String("trackName");
   private static final String Е6п = new String("artistName");
   private static final String Е6Ы = new String("duration");
   private static long хУ;
   private static long хб;
   private static long хС;
   private static long хд;
   private static long хИ;
   private static long х9;
   private static final long хк = 60000L;
   private static final String Е6弟 = new String("trackName");
   private static final String Е6О = new String("artistName");
   private static final double Е64 = 1000.0;
   private static final String Е6衣 = new String(" ");
   private static final long Е65 = 2000000L;
   private static final long Е6э = 60000L;
   private static final String Е61 = new String("artistName");
   private static final String Е6у = new String("duration");
   private static final double Е68 = 0.9;
   private static final String Е6I = new String("duration");
   private static final String Е6ш = new String("duration");
   private static final String Е8а = new String("%.3f");
   private static final double Е6и = -1.0;
   private static final String Е8х = new String("get");
   private static final String Е8必 = new String("Invalid lyrics response");
   private static final String Е8П = new String("search");
   private static final String Е8ф = new String("Invalid lyrics response");
   private static final String Е8л = new String("search");
   private static final double Е6诶 = -1.0;
   private static final double Е6Б = -1.0;
   private static final double Е6西 = 0.04;
   private static final double Е6К = -1.0;
   private static final String Е8Р = new String("User-Agent");
   private static final String Е8з = new String("Dimasik-MusicPlayer/1.0");
   private static final double Е6В = 0.85;
   private static final double Е6Ь = 0.7;
   private static final double Е6У = 4.0;
   private static final double Е6б = 8.0;
   private static final double Е6С = 1000.0;
   private static final double Е6д = 0.03;
   private static final double Е6И = 0.65;
   private static final double Е69 = 0.25;
   private static final double Е6к = 0.1;
   private static final double Е63 = 3.0;
   private static final String Е8р = new String("Accept");
   private static final double Е6Х = 3.5;
   private static final String Е8Г = new String("application/json");
   private static final double Е6н = 0.75;
   private static final double Е6_ = 0.1;
   private static final double Е60 = 3.0;
   private static final String Е8т = new String("search");
   private static final String Е8Й = new String("Retry-After");
   private static final double Е6ы = -1.0;
   private static final String Е8Ю = new String("search");
   private static final double Е6ц = 1000.0;
   private static final double Е8Е = -1.0;
   private static final double Е8З = -1.0;
   private static final long Е8Н = 1000L;
   private static final long Е8Щ = 3600000L;
   private static final String Е8Л = new String("Lyrics response too large");
   private static final double Е8с = 1000.0;
   private static final String Е8Т = new String("result");
   private static final String Е8Ч = new String("result");
   private static final String Е8в = new String("result");
   private static final String Е8ж = new String("songs");
   private static final String Е8щ = new String("songs");
   private static final long Е8Д = 250L;
   private static final long Е8Ш = 8L;
   private static final String Е87 = new String("songs");
   private static final String Е8l = new String("id");
   private static final String Е8о = new String("[0-9]+");
   private static final String Е8Ъ = new String("artists");
   private static final String Е8й = new String("artists");
   private static final long Е8А = 5000L;
   private static final long Е8г = 5000L;
   private static final long Е8Ж = 60000L;
   private static final long Е8Э = 5000L;
   private static final String Е8Я = new String("artists");
   private static final long Е8Ф = 1000L;
   private static final String Е8Ц = new String("name");
   private static final int Е8ъ = 4000000;
   private static final String Е84 = new String(", ");
   private static final double Е8O = -1.0;
   private static final String Е8я = new String("id");
   private static final String Е85 = new String("trackName");
   private static final String Е8э = new String("name");
   private static final String Е82 = new String("artistName");
   private static final String Е86 = new String("duration");
   private static final String Е88 = new String("duration");
   private static final String Е8ю = new String("duration");
   private static final String Е8м = new String("duration");
   private static final String Е8и = new String("id");
   private static final String Е8е = new String("nolyric");
   private static final String Е8М = new String("uncollected");
   private static final String Е8ч = new String("lrc");
   private static final String Е8п = new String("lrc");
   private static final String Е8Ы = new String("lrc");
   private static final String Е8诶 = new String("lyric");
   private static final String Е8К = new String("User-Agent");
   private static final String Е8弟 = new String("Dimasik-MusicPlayer/1.0");
   private static final String Е8О = new String("Referer");
   private static final String Е8В = new String("https://music.163.com/");
   private static final String Е8Ь = new String("Accept");
   private static final String Е8У = new String("application/json");
   private static final double Е8ь = 1000.0;
   private static final String Е8И = new String("Lyrics response too large");
   private static final String Е89 = new String("code");
   private static final String Е8к = new String("code");
   private static final String Е8衣 = new String("+");
   private static final String Е8Х = new String("%20");
   private static final String Е81 = new String("+");
   private static final String Е8н = new String("%20");
   private static final long Е8Б = 250L;
   private static final long Е8西 = 6L;
   private static final String Е80 = new String("User-Agent");
   private static final String Е8у = new String("Dimasik-MusicPlayer/1.0");
   private static final String Е8ы = new String("lyrics");
   private static final String Е8ш = new String("lyricsfile");
   private static final String Е8ц = new String("syncedLyrics");
   private static final String ЕюЕ = new String("plainLyrics");
   private static final long Е8б = 5000L;
   private static final long Е8С = 60000L;
   private static final int Е8д = 2000000;
   private static final String ЕюН = new String("User-Agent");
   private static final String ЕюЩ = new String("Dimasik-MusicPlayer/1.0");
   private static final String ЕюП = new String("\\R");
   private static final long Е83 = 60000L;
   private static final String ЕюД = new String("\\R");
   private static final String ЕюШ = new String("#");
   private static final String ЕюР = new String("lines:");
   private static final String Еюз = new String("- ");
   private static final long Е8_ = 6L;
   private static final String Еюр = new String("words:");
   private static final String ЕюГ = new String("text");
   private static final int Е8I = 1000000;
   private static final String Еют = new String("start_ms");
   private static final String ЕюА = new String("end_ms");
   private static final String Еюг = new String("null");
   private static final String ЕюЭ = new String("|");
   private static final long ЕюЗ = 10L;
   private static final String ЕюЙ = new String(">");
   private static final String ЕюФ = new String("&");
   private static final int Еюа = 2000000;
   private static final double Еюс = 0.9;
   private static final double Еюх = 0.9;
   private static final long Ею必 = -1L;
   private static final String ЕюЮ = new String("*");
   private static final long Еюф = -1L;
   private static final int Еюл = 1000000;
   private static final String Еюъ = new String("Unsupported lyric scalar");
   private static final String ЕюЛ = new String("\"");
   private static final String ЕюO = new String("'");
   private static final String ЕюТ = new String("'");
   private static final String ЕюЧ = new String("''");
   private static final String Еюв = new String("'");
   private static final String Еюж = new String("null");
   private static final String Ею4 = new String(
      "(?iu)[\\[(][^\\])]*(?:official|lyrics?|audio|video|клип|текст|prod\\.?|remaster|описани|площадк|ссылк|explicit)[^\\])]*[\\])]"
   );
   private static final String Еюя = new String(" ");
   private static final long ЕюЖ = -1L;
   private static final String Ею5 = new String("(?iu)\\s*[-|]\\s*(?:official\\s+)?(?:music\\s+)?(?:video|audio|lyrics?|клип|текст).*$");
   private static final String Еюэ = new String("\\s+");
   private static final String Ею2 = new String(" ");
   private static final String Ею6 = new String("[_\\p{Pd}]+");
   private static final String Ею8 = new String(" ");
   private static final String Еюю = new String("\\s+");
   private static final String Еюм = new String(" ");
   private static final String Еюь = new String("slowed");
   private static final String Еюи = new String("sped up");
   private static final String Еюе = new String("speed up");
   private static final String ЕюМ = new String("speedup");
   private static final long Еющ = -1L;
   private static final long Ею7 = -1L;
   private static final long Еюl = 6000L;
   private static final long Еюо = 8000L;
   private static final long ЕюЪ = 350L;
   private static final double Еюй = 0.12;
   private static final long ЕюЯ = 60L;
   private static final long ЕюЦ = 1000L;
   private static final String Еюч = new String("nightcore");
   private static final String Еюп = new String("remix");
   private static final String ЕюЫ = new String("live");
   private static final String Ею诶 = new String("cover");
   private static final String ЕюБ = new String("instrumental");
   private static final String Ею西 = new String("acoustic");
   private static final String ЕюК = new String("kaver");
   private static final String Ею弟 = new String("remiks");
   private static final String ЕюО = new String("(?iu)\\s*[-–—]?\\s*(?:topic|vevo|official)$");
   private static final String ЕюВ = new String("-\\d{5,}$");
   private static final String ЕюЬ = new String("(?iu)\\s+(?:feat\\.?|ft\\.?)\\s+|[,;&]");
   private static final String ЕюУ = new String("\\p{M}");
   private static final String Еюб = new String("[^\\p{L}\\p{N}]+");
   private static final String ЕюС = new String(" ");
   private static final String Еюд = new String("абвгдеёжзийклмнопрстуфхцчшщъыьэюя");
   private static final String ЕюИ = new String("a");
   private static final String Ею9 = new String("b");
   private static final String Еюк = new String("v");
   private static final String Ею3 = new String("g");
   private static final String Ею衣 = new String("d");
   private static final String ЕюХ = new String("e");
   private static final String Ею1 = new String("e");
   private static final String Еюн = new String("zh");
   private static final String Ею_ = new String("z");
   private static final String Ею0 = new String("i");
   private static final String Еюу = new String("y");
   private static final String ЕюI = new String("k");
   private static final String Еюы = new String("l");
   private static final String Еюш = new String("m");
   private static final String Еюц = new String("n");
   private static final String ЕмЕ = new String("o");
   private static final String ЕмЗ = new String("p");
   private static final String ЕмН = new String("r");
   private static final String ЕмЩ = new String("s");
   private static final String Ема = new String("t");
   private static final String Емс = new String("u");
   private static final String Емх = new String("f");
   private static final String Ем必 = new String("h");
   private static final String ЕмП = new String("ts");
   private static final String Емф = new String("ch");
   private static final String Емл = new String("sh");
   private static final String ЕмД = new String("sch");
   private static final String ЕмШ = new String("y");
   private static final String ЕмР = new String("e");
   private static final String Емз = new String("yu");
   private static final String Емр = new String("ya");
   private static final String Емт = new String(" ");
   private static final String ЕмА = new String(" ");
   private static final String ЕмЖ = new String("\\[[^]]*]");
   private static final String Емъ = new String("Dimasik-Music-Lyrics");
   private static final String ЕмЛ = new String("\\[(\\d+):(\\d{2})(?:[.:](\\d{1,3}))?]");
   private static final String ЕмO = new String("<(\\d+):(\\d{2})(?:[.:](\\d{1,3}))?>");
   private static final String ЕмТ = new String("(?i)\\[offset:([+-]?\\d+)]");
   private static final String ЕмЧ = new String("^(?:\\s*(?:\\[\\d+:\\d{2}(?:[.:]\\d{1,3})?(?:-\\d+)?]|<\\d+:\\d{2}(?:[.:]\\d{1,3})?>))+\\s*");
   private static final String Емв = new String(
      "(?iu)^(?:(?:作[词詞曲]|[词詞]曲|[词詞]|曲|[编編]曲|[制製]作人|混音|[录錄]音|母[带帶]|监制|監製|演唱|发行|發行|出品|lyric(?:s|ist)?|composer|composition|music|arrang(?:er|ement)|producer|текст|музыка|автор(?:ы)?|композитор|аранжировка|продюсер)\\s*[:：]|(?:lyrics?|words|music|composed|written|produced|arranged|mixed|mastered)\\s+by\\b|\\(c\\)|\\(p\\)|©|℗).*"
   );
   private static final String Емж = new String("\\S+");
   private static final String Ем7 = new String("java.io.tmpdir");
   private static final String Емl = new String(".");
   private static final String Емо = new String("dimasik-lyrics-cache-v2");
   private static final double ЕмГ = 0.94;
   private static final MusicLyricsService.LyricsDocument а = new MusicLyricsService.LyricsDocument(List.of());
   private static final Pattern field_31 = Pattern.compile(ЕмЛ);
   private static final double Емг = 2.0;
   private static final Pattern н = Pattern.compile(ЕмO);
   private static final long ЕмЭ = 5000L;
   private static final long ЕмЙ = 60000L;
   private static final long ЕмФ = 60000L;
   private static final long ЕмЮ = 60000L;
   private static final Pattern field_5f = Pattern.compile(ЕмТ);
   private static final Pattern field_30 = Pattern.compile(ЕмЧ);
   private static final Pattern у = Pattern.compile(Емв);
   private static final Pattern I = Pattern.compile(Емж);
   private static final Map<String, MusicLyricsService.CacheEntry> НЖ = new LinkedHashMap<>();
   private static final ExecutorService Д = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, Емъ);
      var1.setDaemon(true);
      return var1;
   });
   private static final HttpClient field_441__HttpClient_1oq8syj = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5L)).build();
   private static final long Емщ = 5L;
   private static volatile String ДД = "";
   private static final Gson field_441__Gson_1eimxpj = new Gson();
   private static final Path А = Path.of(System.getProperty(Ем7, Емl), Емо);

   private static String ll(String var0) {
      String var1 = Еюд;
      String[] sx = new String[]{
         ЕюИ,
         Ею9,
         Еюк,
         Ею3,
         Ею衣,
         ЕюХ,
         Ею1,
         Еюн,
         Ею_,
         Ею0,
         Еюу,
         ЕюI,
         Еюы,
         Еюш,
         Еюц,
         ЕмЕ,
         ЕмЗ,
         ЕмН,
         ЕмЩ,
         Ема,
         Емс,
         Емх,
         Ем必,
         ЕмП,
         Емф,
         Емл,
         ЕмД,
         "",
         ЕмШ,
         "",
         ЕмР,
         Емз,
         Емр
      };
      StringBuilder sxx = new StringBuilder();

      for (int sxxx = 0; sxxx < var0.length(); sxxx++) {
         char sxxxx = var0.charAt(sxxx);
         int sxxxxx = var1.indexOf(sxxxx);
         if (sxxxxx >= 0) {
            sxx.append(sx[sxxxxx]);
         } else {
            sxx.append(sxxxx);
         }
      }

      return sxx.toString();
   }

   private static MusicLyricsService.LyricsDocument l(String var0) {
      try {
         Path var1 = ы(var0);
         if (Files.isRegularFile(var1) && Files.size(var1) <= 2000000L) {
            MusicLyricsService.LyricsDocument var2 = (MusicLyricsService.LyricsDocument)field_441__Gson_1eimxpj.fromJson(
               Files.readString(var1, StandardCharsets.UTF_8), MusicLyricsService.LyricsDocument.class
            );
            if (var2 != null && var2.lines() != null && !var2.lines().isEmpty()) {
               for (MusicLyricsService.LyricLine var4 : var2.lines()) {
                  if (var4 == null || var4.text() == null || var4.words() == null || var4.timeMs() < 0L) {
                     return а;
                  }

                  for (MusicLyricsService.TimedWord var6 : var4.words()) {
                     if (var6 == null || var6.startChar() < 0 || var6.endChar() < var6.startChar() || var6.endChar() > var4.text().length()) {
                        return а;
                     }
                  }
               }

               if (var2.estimatedLines()) {
                  return l(var2, 0L);
               } else if (var2.lines().stream().anyMatch(var0x -> field_30.matcher(var0x.text()).find())) {
                  return а;
               } else {
                  List<MusicLyricsService.LyricLine> var8 = var2.lines().stream().filter(var0x -> !УИ(var0x.text())).toList();
                  return var8.stream().anyMatch(var0x -> !var0x.text().isBlank()) ? new MusicLyricsService.LyricsDocument(var8) : а;
               }
            } else {
               return а;
            }
         } else {
            return а;
         }
      } catch (Exception var71) {
         return а;
      }
   }

   private static Set<String> method_35__Set_i9etj6(String var0) {
      LinkedHashSet var1 = new LinkedHashSet();
      String var2 = " " + lУ(var0) + " ";

      for (String var4 : List.of(Еюь, Еюи, Еюе, ЕюМ, Еюч, Еюп, ЕюЫ, Ею诶, ЕюБ, Ею西, ЕюК, Ею弟)) {
         if (var2.contains(" " + var4 + " ")) {
            var1.add(var4);
         }
      }

      return var1;
   }

   private MusicLyricsService() {
   }

   private static String lУ(String var0) {
      return ll(Normalizer.normalize(var0, Form.NFKD).toLowerCase(Locale.ROOT)).replace('ё', 'е').replaceAll(ЕюУ, "").replaceAll(Еюб, ЕюС).strip();
   }

   private static void л(String var0, MusicLyricsService.LyricsDocument var1) {
      try {
         Files.createDirectories(А);
         Path var2 = ы(var0);
         Path var3 = var2.resolveSibling(var2.getFileName() + ".tmp");
         Files.writeString(var3, field_441__Gson_1eimxpj.toJson(var1), StandardCharsets.UTF_8);
         Files.move(var3, var2, StandardCopyOption.REPLACE_EXISTING);
      } catch (Exception var4) {
      }
   }

   private static MusicLyricsService.LyricsDocument l(String var0, String var1, long var2) throws InterruptedException {
      if (!var0.isBlank() && !var1.isBlank()) {
         try {
            HttpRequest var4 = HttpRequest.newBuilder(URI.create("https://api.lyrics.ovh/v1/" + l5(var1).replace(Е8衣, Е8Х) + "/" + l5(var0).replace(Е81, Е8н)))
               .timeout(Duration.ofSeconds(6L))
               .header(Е80, Е8у)
               .GET()
               .build();
            HttpResponse var5 = field_441__HttpClient_1oq8syj.send(var4, BodyHandlers.ofString(StandardCharsets.UTF_8));
            return var5.statusCode() == 200 && ((String)var5.body()).length() <= 1000000
               ? method_6c__C_90KJBEUtUQW1eQZu_SLBSsZwL2quijrox_1gvne1v(Б(JsonParser.parseString((String)var5.body()).getAsJsonObject(), Е8ы), var2)
               : а;
         } catch (RuntimeException | IOException var61) {
            return а;
         }
      } else {
         return а;
      }
   }

   private static void l(Map<String, JsonObject> var0, JsonObject var1) {
      if (!в(var1, Е6е)) {
         String var2 = Б(var1, Е6М);
         if (var2.isBlank()) {
            var2 = Б(var1, Е6ч) + "\u0000" + Б(var1, Е6п) + "\u0000" + Б(var1, Е6Ы);
         }

         var0.put(var2, var1);
      }
   }

   private static List<MusicLyricsService.TimedWord> l(String var0, List<MusicLyricsService.TimedText> var1, long var2) {
      ArrayList var4 = new ArrayList();
      int var5 = 0;
      long var6 = -1L;

      for (MusicLyricsService.TimedText var9 : var1) {
         if (!var9.ъТ.isEmpty()) {
            int var10 = var0.indexOf(var9.ъТ, var5);
            if (var10 < 0 || var9.必7 < 0L || var9.必7 < var6) {
               return List.of();
            }

            int var11 = var10 + var9.ъТ.length();
            var4.add(new MusicLyricsService.TimedWord(Math.max(0L, var9.必7 + var2), var9.必l < 0L ? -1L : var9.必l + var2, var10, var11));
            var5 = var11;
            var6 = var9.必7;
         }
      }

      return List.copyOf(var4);
   }

   private static MusicLyricsService.ScoredLyrics method_6c__C_90KJBEUtUQW1eQZu_kQGv31AS1k97PgDs_pzlndo(
      Map<String, JsonObject> var0, List<MusicLyricsService.TrackIdentity> var1, long var2, boolean var4
   ) {
      MusicLyricsService.ScoredLyrics var5 = new MusicLyricsService.ScoredLyrics(а, -1.0);
      MusicLyricsService.ScoredLyrics var6 = new MusicLyricsService.ScoredLyrics(а, -1.0);

      for (MusicLyricsService.SearchMatch var8 : method_6c__List_1wvunsu(var0, var1, var2, var4)) {
         MusicLyricsService.LyricsDocument var9 = method_6c__C_90KJBEUtUQW1eQZu_SLBSsZwL2quijrox_1gvne1v(var8.data(), var2);
         if (!var9.lines().stream().noneMatch(var0x -> !var0x.text().isBlank())) {
            if (!var8.synchronizedMatch()) {
               var9 = l(var9, var2);
            }

            double var10 = var8.score() + (var9.lines().stream().anyMatch(MusicLyricsService.LyricLine::exactWords) ? 0.04 : 0.0);
            if (var9.estimatedLines()) {
               if (var10 > var6.score()) {
                  var6 = new MusicLyricsService.ScoredLyrics(var9, var10);
               }
            } else if (var10 > var5.score()) {
               var5 = new MusicLyricsService.ScoredLyrics(var9, var10);
            }
         }
      }

      return var5.lyrics().lines().isEmpty() ? var6 : var5;
   }

   private static List<MusicLyricsService.SearchMatch> method_6c__List_1wvunsu(
      Map<String, JsonObject> var0, List<MusicLyricsService.TrackIdentity> var1, long var2, boolean var4
   ) {
      ArrayList var5 = new ArrayList();
      ArrayList var6 = new ArrayList();
      LinkedHashSet var7 = new LinkedHashSet();

      for (JsonObject var9 : var0.values()) {
         double var10 = -1.0;
         boolean var12 = false;
         boolean var13 = false;
         double var14 = method_6c__double(var9, var2);

         for (MusicLyricsService.TrackIdentity var17 : var1) {
            String var18 = У西(Б(var9, Е6弟));
            double var19 = method_6c__double(var17.title(), var18);
            double var21 = method_6c__double(Уп(var17.artist()), Уп(Б(var9, Е6О)));
            boolean var23 = method_35__Set_i9etj6(var17.title()).equals(method_35__Set_i9etj6(var18));
            if (var19 >= 0.85 && var21 >= 0.7) {
               boolean var24 = var23 && (var14 < 0.0 || var14 <= Math.max(4.0, Math.min(8.0, (double)var2 / 1000.0 * 0.03)));
               double var25 = var19 * 0.65 + var21 * 0.25 + (var14 < 0.0 ? 0.0 : 0.1 / (1.0 + var14 / 3.0));
               if (var25 > var10 || var25 == var10 && var24) {
                  var10 = var25;
                  var12 = var24;
               }
            }

            String var28 = lУ(var17.title());
            if (var4 && var28.length() >= 8 && var28.contains(Е6衣) && var28.equals(lУ(var18)) && var23 && var14 >= 0.0 && var14 <= 3.5) {
               var13 = true;
            }
         }

         if (var10 >= 0.0) {
            var5.add(new MusicLyricsService.SearchMatch(var9, var10, var12));
         }

         if (var13) {
            String var27 = lУ(Уп(Б(var9, Е61)));
            if (!var27.isBlank()) {
               var7.add(var27);
               if (var10 < 0.0) {
                  var6.add(new MusicLyricsService.SearchMatch(var9, 0.75 + 0.1 / (1.0 + var14 / 3.0), true));
               }
            }
         }
      }

      if (var5.isEmpty() && var7.size() == 1) {
         var5.addAll(var6);
      }

      var5.sort(Comparator.comparingDouble(MusicLyricsService.SearchMatch::score).reversed());
      return var5;
   }

   private static long l(Matcher var0) {
      String var1 = var0.group(3);
      long var2 = var1 == null ? 0L : Long.parseLong((var1 + "000").substring(0, 3));
      return (Long.parseLong(var0.group(1)) * 60L + Long.parseLong(var0.group(2))) * 1000L + var2;
   }

   private static boolean УЩ(String var0) {
      try {
         return System.currentTimeMillis() - Files.getLastModifiedTime(ы(var0)).toMillis() < 60000L;
      } catch (Exception var2) {
         return false;
      }
   }

   private static String Уп(String var0) {
      return var0.replaceAll(ЕюО, "").replaceAll(ЕюВ, "").split(ЕюЬ, 2)[0].strip();
   }

   private static HttpResponse<String> method_6c__HttpResponse_nk3ea9(String var0, String var1) throws IOException, InterruptedException {
      long var2 = System.currentTimeMillis();
      if (var2 < хУ) {
         throw new MusicLyricsService.LyricsHttpFailure(429);
      } else if (var2 < (var0.equals(Е8л) ? хС : хб)) {
         throw new MusicLyricsService.LyricsHttpFailure(503);
      } else {
         long var4 = 250L - (var2 - хд);
         if (var4 > 0L) {
            Thread.sleep(var4);
         }

         HttpRequest var6 = HttpRequest.newBuilder(URI.create("https://lrclib.net/api/" + var0 + "?" + var1))
            .timeout(Duration.ofSeconds(8L))
            .header(Е8Р, Е8з)
            .header(Е8р, Е8Г)
            .GET()
            .build();
         хд = System.currentTimeMillis();

         HttpResponse var7;
         try {
            var7 = field_441__HttpClient_1oq8syj.send(var6, BodyHandlers.ofString(StandardCharsets.UTF_8));
         } catch (IOException var15) {
            if (var0.equals(Е8т)) {
               хС = System.currentTimeMillis() + 5000L;
            } else {
               хб = System.currentTimeMillis() + 5000L;
            }

            throw var15;
         }

         if (var7.statusCode() == 429 || var7.statusCode() == 503) {
            long var8 = var7.statusCode() == 429 ? 60000L : 5000L;
            String var10 = var7.headers().firstValue(Е8Й).orElse("");

            try {
               var8 = Math.max(var8, Long.parseLong(var10) * 1000L);
            } catch (NumberFormatException var14) {
               try {
                  var8 = Math.max(
                     var8, ZonedDateTime.parse(var10, DateTimeFormatter.RFC_1123_DATE_TIME).toInstant().toEpochMilli() - System.currentTimeMillis()
                  );
               } catch (RuntimeException var13) {
               }
            }

            if (var7.statusCode() == 429) {
               хУ = System.currentTimeMillis() + var8;
            } else if (var0.equals(Е8Ю)) {
               хС = System.currentTimeMillis() + var8;
            } else {
               хб = System.currentTimeMillis() + var8;
            }

            throw new MusicLyricsService.LyricsHttpFailure(var7.statusCode());
         } else if (((String)var7.body()).length() > 4000000) {
            throw new IOException(Е8Л);
         } else {
            return var7;
         }
      }
   }

   private static JsonObject method_6c__JsonObject_76xh9f(String var0, long var1) throws IOException, InterruptedException {
      if (var1 >= 1000L && var1 <= 3600000L) {
         var0 = var0 + "&duration=" + String.format(Locale.ROOT, Е8а, (double)var1 / 1000.0);
      }

      HttpResponse var3 = method_6c__HttpResponse_nk3ea9(Е8х, var0);
      if (var3.statusCode() == 200) {
         try {
            return JsonParser.parseString((String)var3.body()).getAsJsonObject();
         } catch (RuntimeException var5) {
            throw new IOException(Е8必, var5);
         }
      } else if (var3.statusCode() != 404) {
         throw new IOException("Lyrics HTTP " + var3.statusCode());
      } else {
         return null;
      }
   }

   private static String lл(String var0) {
      return lУ(var0).replace(' ', '-');
   }

   private static double method_6c__double(JsonObject var0, long var1) {
      if (var1 > 0L && var0.has(Е6у) && !var0.get(Е6I).isJsonNull()) {
         try {
            double var3 = var0.get(Е6ш).getAsDouble();
            return var3 > 0.0 && Double.isFinite(var3) ? Math.abs(var3 - (double)var1 / 1000.0) : -1.0;
         } catch (RuntimeException var51) {
            return -1.0;
         }
      } else {
         return -1.0;
      }
   }

   private static MusicLyricsService.LyricsDocument л(String var0, String var1, long var2) throws InterruptedException {
      String var4 = lл(var1 + " " + var0);
      if (!var4.isBlank() && !var1.isBlank() && !var0.isBlank()) {
         try {
            HttpRequest var5 = HttpRequest.newBuilder(URI.create("https://www.mogtext.com/song/" + var4 + "/"))
               .timeout(Duration.ofSeconds(10L))
               .header(ЕюН, ЕюЩ)
               .GET()
               .build();
            HttpResponse var6 = field_441__HttpClient_1oq8syj.send(var5, BodyHandlers.ofString(StandardCharsets.UTF_8));
            if (var6.statusCode() == 200 && ((String)var6.body()).length() <= 2000000) {
               final StringBuilder var7 = new StringBuilder();
               final StringBuilder var8 = new StringBuilder();
               new ParserDelegator().parse(new StringReader((String)var6.body()), new ParserCallback() {
                  private boolean Н必;
                  private boolean НП;
                  private boolean Нф;

                  @Override
                  public void handleSimpleTag(Tag var1, MutableAttributeSet var2x, int var3) {
                     if (this.НП && var1 == Tag.BR) {
                        var8.append('\n');
                     }
                  }

                  @Override
                  public void handleText(char[] var1, int var2x) {
                     if (this.Н必) {
                        var7.append(var1);
                     }

                     if (this.НП) {
                        var8.append(var1);
                     }
                  }

                  @Override
                  public void handleStartTag(Tag var1, MutableAttributeSet var2x, int var3) {
                     if (var1 == Tag.TITLE) {
                        this.Н必 = true;
                     }

                     if (var1 == Tag.PRE && !this.Нф) {
                        this.НП = true;
                     }

                     if (this.НП && var1 == Tag.P) {
                        var8.append('\n');
                     }
                  }

                  @Override
                  public void handleEndTag(Tag var1, int var2x) {
                     if (var1 == Tag.TITLE) {
                        this.Н必 = false;
                     }

                     if (var1 == Tag.PRE && this.НП) {
                        this.НП = false;
                        this.Нф = true;
                     }
                  }
               }, true);
               return !(method_6c__double(var0, var7.toString()) < 0.9) && !(method_6c__double(var1, var7.toString()) < 0.9)
                  ? method_6c__C_90KJBEUtUQW1eQZu_SLBSsZwL2quijrox_1gvne1v(var8.toString(), var2)
                  : а;
            } else {
               return а;
            }
         } catch (RuntimeException | IOException var91) {
            return а;
         }
      } else {
         return а;
      }
   }

   private static MusicLyricsService.LyricsDocument l(MusicLyricsService.LyricsDocument var0, long var1) {
      StringBuilder var3 = new StringBuilder();

      for (MusicLyricsService.LyricLine var5 : var0.lines()) {
         var3.append(var5.text()).append('\n');
      }

      return method_6c__C_90KJBEUtUQW1eQZu_SLBSsZwL2quijrox_1gvne1v(var3.toString(), var1);
   }

   private static MusicLyricsService.LyricsDocument l(List<MusicLyricsService.LyricLine> var0, long var1) {
      ArrayList<MusicLyricsService.LyricLine> var3 = new ArrayList<>(var0.stream().filter(var0x -> !УИ(var0x.text())).toList());
      var3.sort(Comparator.comparingLong(MusicLyricsService.LyricLine::timeMs));
      ArrayList var4 = new ArrayList();

      for (int var5 = 0; var5 < var3.size(); var5++) {
         MusicLyricsService.LyricLine var6 = var3.get(var5);
         long var7 = var5 + 1 < var3.size() ? var3.get(var5 + 1).timeMs() : (var1 > var6.timeMs() ? var1 : var6.timeMs() + 6000L);
         long var9 = var6.endMs() >= var6.timeMs() ? var6.endMs() : Math.min(var7, var6.timeMs() + 8000L);
         ArrayList var11 = new ArrayList();
         if (var6.exactWords()) {
            for (int var24 = 0; var24 < var6.words().size(); var24++) {
               MusicLyricsService.TimedWord var25 = var6.words().get(var24);
               long var26 = var25.endMs() >= var25.startMs() ? var25.endMs() : (var24 + 1 < var6.words().size() ? var6.words().get(var24 + 1).startMs() : var9);
               var11.add(new MusicLyricsService.TimedWord(var25.startMs(), Math.max(var25.startMs() + 1L, var26), var25.startChar(), var25.endChar()));
            }
         } else {
            Matcher var12 = I.matcher(var6.text());
            ArrayList<int[]> var13 = new ArrayList<>();
            int var14 = 0;

            while (var12.find()) {
               int var15 = Math.max(1, var6.text().codePointCount(var12.start(), var12.end()));
               var13.add(new int[]{var12.start(), var12.end(), var15});
               var14 += var15;
            }

            int var27 = 0;
            long var16 = Math.max(0L, var9 - var6.timeMs());
            var16 -= Math.min(350L, Math.round((double)var16 * 0.12));

            for (int[] var19 : var13) {
               long var20 = var6.timeMs() + var16 * (long)var27 / (long)Math.max(1, var14);
               var27 += var19[2];
               long var22 = var6.timeMs() + var16 * (long)var27 / (long)Math.max(1, var14);
               var11.add(new MusicLyricsService.TimedWord(var20, Math.max(var20 + 1L, var22), var19[0], var19[1]));
            }
         }

         var4.add(new MusicLyricsService.LyricLine(var6.timeMs(), var9, var6.text(), List.copyOf(var11), var6.exactWords()));
      }

      return new MusicLyricsService.LyricsDocument(List.copyOf(var4));
   }

   static MusicLyricsService.LyricsDocument method_43b__C_90KJBEUtUQW1eQZu_SLBSsZwL2quijrox_1gvne1v(String var0) {
      ArrayList var1 = new ArrayList();
      Matcher var2 = field_5f.matcher(var0);
      long var3 = var2.find() ? Long.parseLong(var2.group(1)) : 0L;

      for (String var8 : var0.split(ЕюП)) {
         Matcher var9 = field_31.matcher(var8);
         ArrayList<Long> var10 = new ArrayList<>();

         int var11;
         for (var11 = 0; var9.find(); var11 = var9.end()) {
            var10.add(Math.max(0L, l(var9) + var3));
         }

         if (!var10.isEmpty()) {
            String var12 = var8.substring(var11).strip();
            if (!УИ(var12)) {
               Matcher var13 = н.matcher(var12);
               ArrayList var14 = new ArrayList();
               StringBuilder var15 = new StringBuilder();
               MusicLyricsService.TimedText var16 = null;

               int var17;
               for (var17 = 0; var13.find(); var17 = var13.end()) {
                  String var18 = var12.substring(var17, var13.start());
                  var15.append(var18);
                  long var19 = Math.max(0L, l(var13) + var3);
                  if (var16 != null) {
                     var16.ъТ = var18;
                     var16.必l = var19;
                  }

                  var16 = new MusicLyricsService.TimedText();
                  var16.必7 = var19;
                  var14.add(var16);
               }

               String var25 = var12.substring(var17);
               var15.append(var25);
               if (var16 != null) {
                  var16.ъТ = var25;
               }

               for (long var20 : var10) {
                  long var22 = var20 - var10.getFirst();
                  List var24 = l(var15.toString(), var14, var22);
                  var1.add(new MusicLyricsService.LyricLine(var20, -1L, var15.toString(), var24, !var24.isEmpty()));
               }
            }
         }
      }

      return l(var1, 0L);
   }

   private static Path ы(String var0) throws Exception {
      byte[] var1 = MessageDigest.getInstance(Е6я).digest(var0.getBytes(StandardCharsets.UTF_8));
      return А.resolve(HexFormat.of().formatHex(var1) + ".json");
   }

   public static synchronized MusicLyricsService.LyricsDocument l(String var0, String var1, String var2, long var3) {
      String var5 = var0 + Math.round((double)var3 / 1000.0);
      ДД = var5;
      MusicLyricsService.CacheEntry var6 = НЖ.get(var5);
      if (var6 == null) {
         if (НЖ.size() >= 128) {
            НЖ.remove(НЖ.keySet().iterator().next());
         }

         var6 = new MusicLyricsService.CacheEntry();
         НЖ.put(var5, var6);
      }

      if (!var6.Нъ && System.currentTimeMillis() >= var6.ЗЦ && (var6.З.lines().isEmpty() || var6.З.estimatedLines())) {
         var6.Нъ = true;
         MusicLyricsService.CacheEntry var7 = var6;
         int var8 = ++var7.ая;
         MusicLyricsService.LyricsDocument var9 = var7.З;
         Д.execute(() -> {
            MusicLyricsService.LyricsDocument var8x = var8 == 1 ? l(var5) : var9;
            long var9x = var8 <= 3 ? 5000L : 60000L;

            try {
               if (!var8x.lines().isEmpty()) {
                  synchronized (MusicLyricsService.class) {
                     var7.З = var8x;
                  }
               }

               if (var5.equals(ДД) && (var8x.lines().isEmpty() || var8x.estimatedLines() && (var8 > 1 || !УЩ(var5)))) {
                  MusicLyricsService.LyricsDocument var18 = л(var5, var1, var2, var3);
                  if (!var18.lines().isEmpty()) {
                     var8x = var18;
                  } else {
                     var9x = 60000L;
                  }

                  if (!var8x.lines().isEmpty()) {
                     л(var5, var8x);
                  }
               }

               if (!var8x.lines().isEmpty()) {
                  var9x = 60000L;
               }
            } catch (InterruptedException var16) {
               Thread.currentThread().interrupt();
            } catch (Exception var17) {
            }

            synchronized (MusicLyricsService.class) {
               if (!var8x.lines().isEmpty() && (!var8x.estimatedLines() || var7.З.lines().isEmpty() || var7.З.estimatedLines())) {
                  var7.З = var8x;
               }

               var7.Нъ = false;
               var7.ЗЦ = System.currentTimeMillis() + var9x;
            }
         });
      }

      return var6.З;
   }

   private static MusicLyricsService.LyricsDocument л(String var0, String var1, String var2, long var3) throws InterruptedException, IOException {
      String var5 = У西(var1);
      String var6 = Уп(var2);
      String var7 = var5;
      String var8 = var6;
      String[] var9 = var5.split(Е62, 2);
      if (var9.length != 2) {
         String[] var10 = var5.split(Е66, 2);
         if (var10.length == 2 && (method_6c__double(var10[0], var6) >= 0.9 || var10[0].matches(Е6ю) && var10[1].matches(Е6м))) {
            var9 = var10;
         }
      }

      if (var9.length == 2) {
         var8 = var9[0].strip();
         var7 = var9[1].strip();
      }

      ArrayList<MusicLyricsService.TrackIdentity> var27 = new ArrayList<>();
      var27.add(new MusicLyricsService.TrackIdentity(var7, var8));
      if (!var7.equals(var5) || !var8.equals(var6)) {
         var27.add(new MusicLyricsService.TrackIdentity(var5, var6));
      }

      String var11 = var8.replaceAll(Е6ь, "").strip();
      if (!var11.isBlank() && !var11.equals(var8)) {
         var27.add(new MusicLyricsService.TrackIdentity(var7, var11));
      }

      LinkedHashMap var12 = new LinkedHashMap();
      MusicLyricsService.ScoredLyrics var13 = new MusicLyricsService.ScoredLyrics(а, -1.0);
      IOException var14 = null;
      boolean var15 = false;
      LinkedHashSet<String> var16 = new LinkedHashSet<>();

      for (MusicLyricsService.TrackIdentity var18 : var27) {
         if (!var18.artist().isBlank()) {
            var16.add("track_name=" + l5(var18.title()) + "&artist_name=" + l5(var18.artist()));
         }
      }

      for (String var30 : var16) {
         if (!var0.equals(ДД)) {
            return а;
         }

         try {
            JsonObject var36 = method_6c__JsonObject_76xh9f(var30, var3);
            var15 = true;
            if (var36 != null) {
               l(var12, var36);
               MusicLyricsService.ScoredLyrics var39 = method_6c__C_90KJBEUtUQW1eQZu_kQGv31AS1k97PgDs_pzlndo(var12, var27, var3, false);
               if (!var39.lyrics().estimatedLines() && !var39.lyrics().lines().isEmpty()) {
                  return var39.lyrics();
               }

               if (var39.score() > var13.score()) {
                  var13 = var39;
                  l(var0, var39.lyrics());
               }
            }
         } catch (IOException var26) {
            var14 = var26;
            if (!(var26 instanceof MusicLyricsService.LyricsHttpFailure)) {
               continue;
            }
            break;
         }
      }

      LinkedHashSet<String> var29 = new LinkedHashSet<>();
      var29.addAll(var16);

      for (MusicLyricsService.TrackIdentity var19 : var27) {
         var29.add("track_name=" + l5(var19.title()));
         String var20 = Ую(var19.title());
         if (!var20.equalsIgnoreCase(var19.title())) {
            var29.add("track_name=" + l5(var20));
         }
      }

      var29.add("q=" + l5(var8 + " " + Ую(var7)));

      for (String var34 : var29) {
         if (!var0.equals(ДД)) {
            return а;
         }

         try {
            JsonArray var38 = method_35__JsonArray_p8b051(var34);
            var15 = true;

            for (JsonElement var42 : var38) {
               if (var42.isJsonObject()) {
                  l(var12, var42.getAsJsonObject());
               }
            }

            MusicLyricsService.ScoredLyrics var41 = method_6c__C_90KJBEUtUQW1eQZu_kQGv31AS1k97PgDs_pzlndo(var12, var27, var3, false);
            if (!var41.lyrics().estimatedLines() && !var41.lyrics().lines().isEmpty()) {
               return var41.lyrics();
            }

            if (var41.score() > var13.score()) {
               var13 = var41;
               l(var0, var41.lyrics());
            }
         } catch (IOException var25) {
            if (var25 instanceof MusicLyricsService.LyricsHttpFailure) {
               var14 = var25;
               break;
            }

            var14 = var25;
         }
      }

      boolean var33 = var13.lyrics().lines().isEmpty();
      MusicLyricsService.ScoredLyrics var35 = method_6c__C_90KJBEUtUQW1eQZu_kQGv31AS1k97PgDs_pzlndo(var12, var27, var3, var33);
      if (!var35.lyrics().estimatedLines() && !var35.lyrics().lines().isEmpty()) {
         return var35.lyrics();
      } else {
         if (var35.score() > var13.score()) {
            var13 = var35;
            l(var0, var35.lyrics());
         }

         if (!var0.equals(ДД)) {
            return а;
         } else {
            MusicLyricsService.ScoredLyrics var37 = l(var0, var27, var3, var33);
            if (!var37.lyrics().estimatedLines() && !var37.lyrics().lines().isEmpty()) {
               return var37.lyrics();
            } else {
               if (var37.score() > var13.score()) {
                  var13 = var37;
               }

               if (!var13.lyrics().lines().isEmpty()) {
                  return var13.lyrics();
               } else {
                  for (MusicLyricsService.TrackIdentity var22 : var27) {
                     if (!var0.equals(ДД)) {
                        return а;
                     }

                     MusicLyricsService.LyricsDocument var23 = l(var22.title(), var22.artist(), var3);
                     if (!var23.lines().isEmpty()) {
                        return var23;
                     }

                     if (!var0.equals(ДД)) {
                        return а;
                     }

                     MusicLyricsService.LyricsDocument var24 = л(var22.title(), var22.artist(), var3);
                     if (!var24.lines().isEmpty()) {
                        return var24;
                     }
                  }

                  if (!var15 && var14 != null) {
                     throw var14;
                  } else {
                     return а;
                  }
               }
            }
         }
      }
   }

   private static String Б(JsonObject var0, String var1) {
      return var0.has(var1) && var0.get(var1).isJsonPrimitive() ? var0.get(var1).getAsString() : "";
   }

   private static boolean УИ(String var0) {
      return у.matcher(field_30.matcher(var0).replaceFirst("").strip()).matches();
   }

   private static String l5(String var0) {
      return URLEncoder.encode(var0, StandardCharsets.UTF_8);
   }

   private static String Уш(String var0) {
      if (var0.equals(ЕюЭ) || var0.equals(ЕюЙ) || var0.startsWith(ЕюФ) || var0.startsWith(ЕюЮ)) {
         throw new IllegalArgumentException(Еюъ);
      } else if (var0.startsWith(ЕюЛ)) {
         return JsonParser.parseString(var0).getAsString();
      } else if (var0.startsWith(ЕюO) && var0.endsWith(ЕюТ)) {
         return var0.substring(1, var0.length() - 1).replace(ЕюЧ, Еюв);
      } else {
         return var0.equals(Еюж) ? "" : var0;
      }
   }

   private static boolean в(JsonObject var0, String var1) {
      return var0.has(var1) && var0.get(var1).isJsonPrimitive() && var0.get(var1).getAsBoolean();
   }

   private static synchronized void l(String var0, MusicLyricsService.LyricsDocument var1) {
      MusicLyricsService.CacheEntry var2 = НЖ.get(var0);
      if (var2 != null && !var1.lines().isEmpty() && (var2.З.lines().isEmpty() || var2.З.estimatedLines())) {
         var2.З = var1;
      }
   }

   private static JsonArray method_35__JsonArray_p8b051(String var0) throws IOException, InterruptedException {
      HttpResponse var1 = method_6c__HttpResponse_nk3ea9(Е8П, var0);
      if (var1.statusCode() != 200) {
         throw new IOException("Lyrics HTTP " + var1.statusCode());
      } else {
         try {
            return JsonParser.parseString((String)var1.body()).getAsJsonArray();
         } catch (RuntimeException var3) {
            throw new IOException(Е8ф, var3);
         }
      }
   }

   static MusicLyricsService.LyricsDocument л(String var0, long var1) {
      if (var0.length() > 1000000) {
         return а;
      } else {
         ArrayList var3 = new ArrayList();
         MusicLyricsService.TimedText var4 = null;
         MusicLyricsService.TimedText var5 = null;
         boolean var6 = false;
         boolean var7 = false;
         int var8 = -1;
         int var9 = -1;

         for (String var13 : var0.split(ЕюД)) {
            String var14 = var13.strip();
            if (!var14.isEmpty() && !var14.startsWith(ЕюШ)) {
               int var15 = var13.length() - var13.stripLeading().length();
               if (!var6) {
                  if (var14.equals(ЕюР)) {
                     var6 = true;
                  }
               } else {
                  boolean var16 = var14.startsWith(Еюз);
                  if (!var16 || var8 >= 0 && var15 != var8) {
                     if (var16 && var7 && var15 > var8) {
                        if (var5 != null) {
                           var4.НЙ.add(var5);
                        }

                        var5 = new MusicLyricsService.TimedText();
                        var9 = var15;
                        var14 = var14.substring(2).stripLeading();
                     } else {
                        if (var15 <= var8 && !var16) {
                           break;
                        }

                        if (var7 && var5 != null && var15 <= var9) {
                           var4.НЙ.add(var5);
                           var5 = null;
                           var7 = false;
                        }
                     }
                  } else {
                     if (var4 != null) {
                        if (var5 != null) {
                           var4.НЙ.add(var5);
                        }

                        l(var3, var4);
                     }

                     var8 = var15;
                     var4 = new MusicLyricsService.TimedText();
                     var5 = null;
                     var7 = false;
                     var9 = -1;
                     var14 = var14.substring(2).stripLeading();
                  }

                  if (var4 != null) {
                     if (var14.equals(Еюр)) {
                        var7 = true;
                     } else {
                        int var17 = var14.indexOf(58);
                        if (var17 >= 0) {
                           String var18 = var14.substring(0, var17);
                           String var19 = var14.substring(var17 + 1).strip();
                           MusicLyricsService.TimedText var20 = var7 && var5 != null ? var5 : var4;
                           switch (var18) {
                              case "text":
                                 var20.ъТ = Уш(var19);
                                 break;
                              case "start_ms":
                                 var20.必7 = Long.parseLong(var19);
                                 break;
                              case "end_ms":
                                 var20.必l = var19.equals(Еюг) ? -1L : Long.parseLong(var19);
                           }
                        }
                     }
                  }
               }
            }
         }

         if (var4 != null) {
            if (var5 != null) {
               var4.НЙ.add(var5);
            }

            l(var3, var4);
         }

         return l(var3, var1);
      }
   }

   private static String У西(String var0) {
      return var0.replaceAll(Ею4, Еюя).replaceAll(Ею5, "").replaceAll(Еюэ, Ею2).strip();
   }

   private static MusicLyricsService.LyricsDocument method_6c__C_90KJBEUtUQW1eQZu_SLBSsZwL2quijrox_1gvne1v(String var0, long var1) {
      List<String> var3 = var0.lines().map(MusicLyricsService::Уц).filter(var0x -> !var0x.isBlank() && !var0x.matches(ЕмЖ)).toList();
      if (var3.isEmpty()) {
         return а;
      } else {
         ArrayList var4 = new ArrayList();

         for (String var6 : var3) {
            var4.add(new MusicLyricsService.LyricLine(0L, -1L, var6, List.of(), false));
         }

         return new MusicLyricsService.LyricsDocument(List.copyOf(var4), true);
      }
   }

   private static double method_6c__double(String var0, String var1) {
      String var2 = lУ(var0);
      String var3 = lУ(var1);
      if (var2.isEmpty() || var3.isEmpty()) {
         return 0.0;
      } else if (var2.equals(var3)) {
         return 1.0;
      } else if (!(" " + var2 + " ").contains(" " + var3 + " ") && !(" " + var3 + " ").contains(" " + var2 + " ")) {
         LinkedHashSet<String> var4 = new LinkedHashSet<>(List.of(var2.split(Емт)));
         LinkedHashSet<String> var5 = new LinkedHashSet<>(List.of(var3.split(ЕмА)));
         long var6 = var4.stream().filter(var5::contains).count();
         return (double)var6 * 2.0 / (double)(var4.size() + var5.size());
      } else {
         return 0.94;
      }
   }

   private static MusicLyricsService.ScoredLyrics l(String var0, List<MusicLyricsService.TrackIdentity> var1, long var2, boolean var4) throws InterruptedException {
      MusicLyricsService.ScoredLyrics var5 = new MusicLyricsService.ScoredLyrics(а, -1.0);
      LinkedHashMap<String, JsonObject> var6 = new LinkedHashMap<>();
      LinkedHashSet<String> var7 = new LinkedHashSet<>();

      for (MusicLyricsService.TrackIdentity var9 : var1) {
         if (!var9.artist().isBlank()) {
            var7.add(var9.artist() + " " + Ую(var9.title()));
         }

         var7.add(Ую(var9.title()));
      }

      for (String var24 : var7) {
         if (!var0.equals(ДД)) {
            return var5;
         }

         try {
            JsonObject var10 = М("search/get?s=" + l5(var24) + "&type=1&limit=20");
            if (var10 == null) {
               break;
            }

            if (var10.has(Е8Т) && var10.get(Е8Ч).isJsonObject()) {
               JsonObject var11 = var10.getAsJsonObject(Е8в);
               if (var11.has(Е8ж) && var11.get(Е8щ).isJsonArray()) {
                  for (JsonElement var13 : var11.getAsJsonArray(Е87)) {
                     if (var13.isJsonObject()) {
                        JsonObject var14 = var13.getAsJsonObject();
                        String var15 = Б(var14, Е8l);
                        if (var15.matches(Е8о)) {
                           StringBuilder var16 = new StringBuilder();
                           if (var14.has(Е8Ъ) && var14.get(Е8й).isJsonArray()) {
                              for (JsonElement var18 : var14.getAsJsonArray(Е8Я)) {
                                 if (var18.isJsonObject()) {
                                    String var19 = Б(var18.getAsJsonObject(), Е8Ц);
                                    if (!var19.isBlank()) {
                                       if (!var16.isEmpty()) {
                                          var16.append(Е84);
                                       }

                                       var16.append(var19);
                                    }
                                 }
                              }
                           }

                           JsonObject var31 = new JsonObject();
                           var31.addProperty(Е8я, var15);
                           var31.addProperty(Е85, Б(var14, Е8э));
                           var31.addProperty(Е82, var16.toString());
                           if (var14.has(Е86) && !var14.get(Е88).isJsonNull()) {
                              var31.addProperty(Е8ю, var14.get(Е8м).getAsDouble() / 1000.0);
                           }

                           l(var6, var31);
                        }
                     }
                  }
               }
            }
         } catch (RuntimeException | IOException var21) {
            break;
         }
      }

      int var23 = 0;

      for (MusicLyricsService.SearchMatch var26 : method_6c__List_1wvunsu(var6, var1, var2, var4)) {
         if (!var0.equals(ДД) || var23++ >= 3) {
            break;
         }

         try {
            JsonObject var27 = М("song/lyric?os=pc&id=" + l5(Б(var26.data(), Е8и)) + "&lv=-1&kv=-1&tv=-1");
            if (var27 == null) {
               break;
            }

            if (!в(var27, Е8е) && !в(var27, Е8М) && var27.has(Е8ч) && var27.get(Е8п).isJsonObject()) {
               String var28 = Б(var27.getAsJsonObject(Е8Ы), Е8诶);
               MusicLyricsService.LyricsDocument var29 = l(method_43b__C_90KJBEUtUQW1eQZu_SLBSsZwL2quijrox_1gvne1v(var28).lines(), var2);
               if (!var29.lines().isEmpty() && var29.lines().stream().anyMatch(var0x -> !var0x.text().isBlank())) {
                  if (var26.synchronizedMatch()) {
                     return new MusicLyricsService.ScoredLyrics(var29, var26.score());
                  }

                  var29 = l(var29, var2);
               } else {
                  var29 = method_6c__C_90KJBEUtUQW1eQZu_SLBSsZwL2quijrox_1gvne1v(var28, var2);
               }

               if (!var29.lines().isEmpty() && var26.score() > var5.score()) {
                  var5 = new MusicLyricsService.ScoredLyrics(var29, var26.score());
               }
            }
         } catch (RuntimeException | IOException var20) {
         }
      }

      return var5;
   }

   private static JsonObject М(String var0) throws InterruptedException, IOException {
      long var1 = System.currentTimeMillis();
      if (var1 < хИ) {
         return null;
      } else {
         long var3 = 250L - (var1 - х9);
         if (var3 > 0L) {
            Thread.sleep(var3);
         }

         HttpRequest var5 = HttpRequest.newBuilder(URI.create("https://music.163.com/api/" + var0))
            .timeout(Duration.ofSeconds(6L))
            .header(Е8К, Е8弟)
            .header(Е8О, Е8В)
            .header(Е8Ь, Е8У)
            .GET()
            .build();
         х9 = System.currentTimeMillis();

         HttpResponse var6;
         try {
            var6 = field_441__HttpClient_1oq8syj.send(var5, BodyHandlers.ofString(StandardCharsets.UTF_8));
         } catch (IOException var8) {
            хИ = System.currentTimeMillis() + 5000L;
            throw var8;
         }

         if (var6.statusCode() != 200) {
            хИ = System.currentTimeMillis() + 60000L;
            return null;
         } else if (((String)var6.body()).length() > 2000000) {
            throw new IOException(Е8И);
         } else {
            JsonObject var7 = JsonParser.parseString((String)var6.body()).getAsJsonObject();
            if (var7.has(Е89) && var7.get(Е8к).getAsInt() == 200) {
               return var7;
            } else {
               хИ = System.currentTimeMillis() + 60000L;
               return null;
            }
         }
      }
   }

   private static MusicLyricsService.LyricsDocument method_6c__C_90KJBEUtUQW1eQZu_SLBSsZwL2quijrox_1gvne1v(JsonObject var0, long var1) {
      String var3 = Б(var0, Е8ш);
      MusicLyricsService.LyricsDocument var4 = а;
      if (!var3.isBlank()) {
         try {
            var4 = л(var3, var1);
            if (var4.lines().stream().anyMatch(MusicLyricsService.LyricLine::exactWords)) {
               return var4;
            }
         } catch (RuntimeException var61) {
         }
      }

      try {
         MusicLyricsService.LyricsDocument var5 = l(method_43b__C_90KJBEUtUQW1eQZu_SLBSsZwL2quijrox_1gvne1v(Б(var0, Е8ц)).lines(), var1);
         if (var5.lines().isEmpty() && var4.lines().isEmpty()) {
            return method_6c__C_90KJBEUtUQW1eQZu_SLBSsZwL2quijrox_1gvne1v(Б(var0, ЕюЕ), var1);
         } else {
            return !var5.lines().stream().anyMatch(MusicLyricsService.LyricLine::exactWords) && !var4.lines().isEmpty() ? var4 : var5;
         }
      } catch (RuntimeException var7) {
         return var4;
      }
   }

   private static String Уц(String var0) {
      String var1 = field_30.matcher(var0).replaceFirst("").strip();
      return у.matcher(var1).matches() ? "" : var1;
   }

   private static void l(List<MusicLyricsService.LyricLine> var0, MusicLyricsService.TimedText var1) {
      if (var1.必7 >= 0L) {
         List<MusicLyricsService.TimedWord> var2 = l(var1.ъТ, var1.НЙ, 0L);
         var0.add(new MusicLyricsService.LyricLine(var1.必7, var1.必l, var1.ъТ, var2, !var2.isEmpty()));
      }
   }

   private static String Ую(String var0) {
      return var0.replaceAll(Ею6, Ею8).replaceAll(Еюю, Еюм).strip();
   }

   private static final class CacheEntry {
      MusicLyricsService.LyricsDocument З = MusicLyricsService.а;
      boolean Нъ;
      long ЗЦ;
      int ая;
   }

   public static record LyricLine(long timeMs, long endMs, String text, List<MusicLyricsService.TimedWord> words, boolean exactWords) {
      public LyricLine(long var1, String var3) {
         this(var1, -1L, var3, List.of(), false);
      }

      public MusicLyricsService.WordProgress highlight(long var1) {
         int var3 = 0;

         for (MusicLyricsService.TimedWord var5 : this.words) {
            if (var1 < var5.startMs()) {
               break;
            }

            if (var1 < var5.endMs()) {
               float var6 = Math.max(1.0F, Math.min(160.0F, (float)(var5.endMs() - var5.startMs()) * 0.65F));
               float var7 = Math.clamp((float)(var1 - var5.startMs()) / var6, 0.0F, 1.0F);
               return new MusicLyricsService.WordProgress(var5.startChar(), var5.endChar(), var7 * var7 * (3.0F - 2.0F * var7));
            }

            var3 = var5.endChar();
         }

         return new MusicLyricsService.WordProgress(var3, var3, 1.0F);
      }
   }

   public static record LyricsDocument(List<MusicLyricsService.LyricLine> lines, boolean estimatedLines) {
      public LyricsDocument(List<MusicLyricsService.LyricLine> var1) {
         this(var1, false);
      }

      public int lineAt(long var1) {
         int var3 = 0;
         int var4 = this.lines.size() - 1;
         int var5 = -1;

         while (var3 <= var4) {
            int var6 = var3 + var4 >>> 1;
            if (this.lines.get(var6).timeMs() <= var1) {
               var5 = var6;
               var3 = var6 + 1;
            } else {
               var4 = var6 - 1;
            }
         }

         return var5;
      }
   }

   private static final class LyricsHttpFailure extends IOException {
      LyricsHttpFailure(int var1) {
         super("Lyrics service busy: " + var1);
      }
   }

   private static record ScoredLyrics(MusicLyricsService.LyricsDocument lyrics, double score) {
   }

   private static record SearchMatch(JsonObject data, double score, boolean synchronizedMatch) {
   }

   private static final class TimedText {
      long 必7 = -1L;
      long 必l = -1L;
      String ъТ = "";
      final List<MusicLyricsService.TimedText> НЙ = new ArrayList<>();
      private static final long Лв = -1L;
      private static final long Лж = -1L;
   }

   public static record TimedWord(long startMs, long endMs, int startChar, int endChar) {
   }

   private static record TrackIdentity(String title, String artist) {
   }

   public static record WordProgress(int startChar, int endChar, float progress) {
   }
}

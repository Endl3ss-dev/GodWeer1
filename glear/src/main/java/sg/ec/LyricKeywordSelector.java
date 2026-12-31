package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class LyricKeywordSelector {
   private static final double З诶1 = 0.12;
   private static final double З诶н = 0.5;
   private static final double З诶_ = 0.4;
   private static final double З诶0 = 1.2;
   private final Map<String, Integer> З西 = new HashMap<>();
   private List<String> З4 = List.of();
   private static final double З诶у = 0.8;
   private static final long З诶I = 2L;
   private static final String З诶ы = new String("(?:иями|ями|ами|ого|ому|ах|ях|ов|ев|ы|и|а|я|у|ю|е|о)$");
   private static final String З诶ш = new String("[\\p{L}\\p{M}]+(?:['’‑-][\\p{L}\\p{M}]+)*");
   private static final String З诶ц = new String(
      "а и но да или либо что чтоб чтобы как так это эта эти этот тот та те то я ты он она оно мы вы они меня тебе тебя мне нам нас вас вам их им его ее наш ваша ваши наши мой моя мое мои твой твоя твое твои свой своя свои сам сама все весь вся всего кто кого кому где куда откуда когда пока почему зачем который которая которые в во на по за из от до к ко с со у о об обо про для при без над под между через не ни нет ли же бы ведь вот вон лишь еще уже опять снова только просто даже очень там тут здесь тогда теперь всегда никогда есть был была было были быть буду будет будешь будем будут бывай прости скажи сказал говорит хочу хочешь знаю знаешь подойди уйди иди ближе дальше давай давайте могу можешь может надо нужно пусть ну ой ах эй the a an and or but if then than that this these those to of in on at by with from for as is are am was were be been being i you he she it we they me my your his her our their its mine yours them us who what when where why how not no yes so just very really do does did have has had will would can could should may might oh yeah hey"
   );
   private static final String ЗБЕ = new String("\\s+");
   private static final String ЗБЗ = new String(".*(?:ешь|ишь|ете|ите|ают|яют|ует|юет|еют|уют|ит|ет|ать|ять|ить|ться|тся|лся|лась|лось|лись|аем|яем|ing|ed)$");
   private static final String ЗБН = new String(".*(?:ный|ная|ное|ные|ной|ний|няя|нее|ние|ский|ская|ское|ские|ого|ему|ому|ую|юю)$");
   private static final Pattern И = Pattern.compile(З诶ш);
   private static final Set<String> Ех = Set.of(З诶ц.split(ЗБЕ));
   private static final Pattern field_39 = Pattern.compile(ЗБЗ);
   private static final Pattern к = Pattern.compile(ЗБН);

   void setLyrics(List<String> var1) {
      if (!this.З4.equals(var1)) {
         this.З4 = List.copyOf(var1);
         this.З西.clear();

         for (String var3 : var1) {
            HashSet<String> sx = new HashSet<>();
            Matcher sxx = И.matcher(var3);

            while (sxx.find()) {
               sx.add(normalizeWord(sxx.group()));
            }

            for (String sxxx : sx) {
               this.З西.merge(sxxx, 1, Integer::sum);
            }
         }
      }
   }

   List<String> selectKeywords(String var1) {
      ArrayList<LyricKeywordSelector.ScoredWord> var2 = new ArrayList<>();
      HashSet var3 = new HashSet();
      Matcher var4 = И.matcher(var1);

      while (var4.find()) {
         String var5 = var4.group();
         String var6 = var5.toLowerCase(Locale.ROOT).replace('ё', 'е');
         String var7 = normalizeWord(var5);
         if (var6.codePointCount(0, var6.length()) >= 3 && !Ех.contains(var6) && var3.add(var7)) {
            double var8 = 1.0
               + (double)Math.min(var6.length(), 12) * 0.12
               + 0.5 * Math.log(((double)this.З4.size() + 1.0) / ((double)this.З西.getOrDefault(var7, 0).intValue() + 1.0))
               + 0.4 / (double)(var2.size() + 1);
            if (field_39.matcher(var6).matches()) {
               var8--;
            }

            if (к.matcher(var6).matches()) {
               var8 -= 0.8;
            }

            var2.add(new LyricKeywordSelector.ScoredWord(var5, var4.start(), var8));
         }
      }

      return var2.stream()
         .sorted(Comparator.comparingDouble(LyricKeywordSelector.ScoredWord::score).reversed().thenComparingInt(LyricKeywordSelector.ScoredWord::order))
         .limit(2L)
         .sorted(Comparator.comparingInt(LyricKeywordSelector.ScoredWord::order))
         .map(LyricKeywordSelector.ScoredWord::text)
         .toList();
   }

   private static String normalizeWord(String var0) {
      String var1 = var0.toLowerCase(Locale.ROOT).replace('ё', 'е');
      return var1.length() > 5 ? var1.replaceFirst(З诶ы, "") : var1;
   }

   private static record ScoredWord(String text, int order, double score) {
   }
}

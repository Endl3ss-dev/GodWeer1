package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public final class MultilingualSearch {
   private static final String Еещ = new String("\\s+");
   private static final String Ее7 = new String("([a-z])([A-Z])");
   private static final String Ееl = new String("$1 $2");
   private static final String Еео = new String("([A-Z]+)([A-Z][a-z])");
   private static final String ЕеЪ = new String("$1 $2");
   private static final String Еей = new String("([\\p{L}])(\\d)");
   private static final String ЕеЯ = new String("$1 $2");
   private static final String ЕеЦ = new String("(\\d)([\\p{L}])");
   private static final String Ее4 = new String("$1 $2");
   private static final String Еея = new String("[^\\p{L}\\p{N}]+");
   private static final String Ее5 = new String(" ");
   private static final String Ееэ = new String(" ");
   private static final String Ее2 = new String("zh");
   private static final String Ее6 = new String("ts");
   private static final String Ее8 = new String("ch");
   private static final String Еею = new String("sh");
   private static final String Еем = new String("sch");
   private static final String Ееь = new String("yu");
   private static final String Ееи = new String("ya");
   private static final String Еее = new String("\\s+");
   private static final String ЕеМ = new String("sch");
   private static final String Ееч = new String("tch");
   private static final String Ееп = new String("aut");
   private static final String ЕеЫ = new String("авт");
   private static final String Ее诶 = new String("кв");
   private static final String ЕеБ = new String("джа");
   private static final String Ее西 = new String("ау");
   private static final String ЕеК = new String("оу");
   private static final String Ее弟 = new String("дж");
   private static final String ЕеО = new String("кс");
   private static final String ЕеВ = new String("\\s+");
   private static final String ЕеЬ = new String(" ");
   private static final String ЕеУ = new String("accept");
   private static final String Ееб = new String("акцепт");
   private static final String ЕеС = new String("aim");
   private static final String Еед = new String("аим");
   private static final String ЕеИ = new String("aimbot");
   private static final String Ее9 = new String("аимбот");
   private static final String Еек = new String("alert");
   private static final String Ее3 = new String("алерт");
   private static final String Ее衣 = new String("ambience");
   private static final String ЕеХ = new String("амбиенс");
   private static final String Ее1 = new String("animation");
   private static final String Еен = new String("анимация");
   private static final String Ее_ = new String("animations");
   private static final String Ее0 = new String("анимации");
   private static final String Ееу = new String("anti");
   private static final String ЕеI = new String("анти");
   private static final String Ееы = new String("armor");
   private static final String Ееш = new String("армор");
   private static final String Еец = new String("arrow");
   private static final String ЕМЕ = new String("арроу");
   private static final String ЕМЗ = new String("arrows");
   private static final String ЕМН = new String("арроус");
   private static final String ЕМЩ = new String("atmosphere");
   private static final String ЕМа = new String("атмосфера");
   private static final String ЕМс = new String("aura");
   private static final String ЕМх = new String("аура");
   private static final String ЕМ必 = new String("auto");
   private static final String ЕМП = new String("авто");
   private static final String ЕМф = new String("block");
   private static final String ЕМл = new String("блок");
   private static final String ЕМД = new String("boost");
   private static final String ЕМШ = new String("буст");
   private static final String ЕМР = new String("booster");
   private static final String ЕМз = new String("бустер");
   private static final String ЕМр = new String("box");
   private static final String ЕМГ = new String("бокс");
   private static final String ЕМт = new String("break");
   private static final String ЕМА = new String("брейк");
   private static final String ЕМг = new String("buy");
   private static final String ЕМЖ = new String("бай");
   private static final String ЕМЭ = new String("chat");
   private static final String ЕМЙ = new String("чат");
   private static final String ЕМФ = new String("china");
   private static final String ЕМЮ = new String("чайна");
   private static final String ЕМъ = new String("circle");
   private static final String ЕМЛ = new String("серкл");
   private static final String ЕМO = new String("click");
   private static final String ЕМТ = new String("клик");
   private static final String ЕМЧ = new String("client");
   private static final String ЕМв = new String("клиент");
   private static final String ЕМж = new String("contract");
   private static final String ЕМщ = new String("контракт");
   private static final String ЕМ7 = new String("controller");
   private static final String ЕМl = new String("контроллер");
   private static final String ЕМо = new String("criticals");
   private static final String ЕМЪ = new String("критикалс");
   private static final String ЕМй = new String("crosshair");
   private static final String ЕМЯ = new String("кроссхаир");
   private static final String ЕМЦ = new String("crystal");
   private static final String ЕМ4 = new String("кристалл");
   private static final String ЕМя = new String("cube");
   private static final String ЕМ5 = new String("куб");
   private static final String ЕМэ = new String("cursor");
   private static final String ЕМ2 = new String("курсор");
   private static final String ЕМ6 = new String("custom");
   private static final String ЕМ8 = new String("кастом");
   private static final String ЕМю = new String("down");
   private static final String ЕМм = new String("даун");
   private static final String ЕМь = new String("downloader");
   private static final String ЕМи = new String("даунлоадер");
   private static final String ЕМе = new String("duel");
   private static final String ЕММ = new String("дуэль");
   private static final String ЕМч = new String("durability");
   private static final String ЕМп = new String("дюрабилити");
   private static final String ЕМЫ = new String("effect");
   private static final String ЕМ诶 = new String("эффект");
   private static final String ЕМБ = new String("effects");
   private static final String ЕМ西 = new String("эффекты");
   private static final String ЕМК = new String("elytra");
   private static final String ЕМ弟 = new String("элитра");
   private static final String ЕМО = new String("emotes");
   private static final String ЕМВ = new String("эмоутс");
   private static final String ЕМЬ = new String("entity");
   private static final String ЕМУ = new String("энтити");
   private static final String ЕМб = new String("esp");
   private static final String ЕМС = new String("есп");
   private static final String ЕМд = new String("event");
   private static final String ЕМИ = new String("ивент");
   private static final String ЕМ9 = new String("exploit");
   private static final String ЕМк = new String("эксплоит");
   private static final String ЕМ3 = new String("fake");
   private static final String ЕМ衣 = new String("фейк");
   private static final String ЕМХ = new String("fast");
   private static final String ЕМ1 = new String("фаст");
   private static final String ЕМн = new String("field");
   private static final String ЕМ_ = new String("филд");
   private static final String ЕМ0 = new String("fire");
   private static final String ЕМу = new String("фаер");
   private static final String ЕМI = new String("firework");
   private static final String ЕМы = new String("фаерворк");
   private static final String ЕМш = new String("fish");
   private static final String ЕМц = new String("фиш");
   private static final String ЕчЕ = new String("fly");
   private static final String ЕчЗ = new String("флай");
   private static final String ЕчН = new String("fog");
   private static final String ЕчЩ = new String("фог");
   private static final String Еча = new String("fun");
   private static final String Ечс = new String("фан");
   private static final String Ечх = new String("funtime");
   private static final String Еч必 = new String("фантайм");
   private static final String ЕчП = new String("ghost");
   private static final String Ечф = new String("гост");
   private static final String Ечл = new String("ghoul");
   private static final String ЕчД = new String("гуль");
   private static final String ЕчШ = new String("glide");
   private static final String ЕчР = new String("глайд");
   private static final String Ечз = new String("gui");
   private static final String Ечр = new String("гуи");
   private static final String ЕчГ = new String("hat");
   private static final String Ечт = new String("хэт");
   private static final String ЕчА = new String("head");
   private static final String Ечг = new String("хед");
   private static final String ЕчЖ = new String("helper");
   private static final String ЕчЭ = new String("хелпер");
   private static final String ЕчЙ = new String("hit");
   private static final String ЕчФ = new String("хит");
   private static final String ЕчЮ = new String("holy");
   private static final String Ечъ = new String("холи");
   private static final String ЕчЛ = new String("hud");
   private static final String ЕчO = new String("худ");
   private static final String ЕчТ = new String("impact");
   private static final String ЕчЧ = new String("импакт");
   private static final String Ечв = new String("invisible");
   private static final String Ечж = new String("инвизибл");
   private static final String Ечщ = new String("item");
   private static final String Еч7 = new String("айтем");
   private static final String Ечl = new String("joiner");
   private static final String Ечо = new String("джойнер");
   private static final String ЕчЪ = new String("jump");
   private static final String Ечй = new String("джамп");
   private static final String ЕчЯ = new String("key");
   private static final String ЕчЦ = new String("кей");
   private static final String Еч4 = new String("kill");
   private static final String Ечя = new String("килл");
   private static final String Еч5 = new String("lag");
   private static final String Ечэ = new String("лаг");
   private static final String Еч2 = new String("leave");
   private static final String Еч6 = new String("лив");
   private static final String Еч8 = new String("loot");
   private static final String Ечю = new String("лут");
   private static final String Ечм = new String("markers");
   private static final String Ечь = new String("маркеры");
   private static final String Ечи = new String("mist");
   private static final String Ече = new String("мист");
   private static final String ЕчМ = new String("mode");
   private static final String Ечч = new String("мод");
   private static final String Ечп = new String("model");
   private static final String ЕчЫ = new String("модель");
   private static final String Еч诶 = new String("motion");
   private static final String ЕчБ = new String("моушн");
   private static final String Еч西 = new String("move");
   private static final String ЕчК = new String("мув");
   private static final String Еч弟 = new String("name");
   private static final String ЕчО = new String("нейм");
   private static final String ЕчВ = new String("no");
   private static final String ЕчЬ = new String("ноу");
   private static final String ЕчУ = new String("nova");
   private static final String Ечб = new String("нова");
   private static final String ЕчС = new String("optimizer");
   private static final String Ечд = new String("оптимизер");
   private static final String ЕчИ = new String("overlay");
   private static final String Еч9 = new String("оверлей");
   private static final String Ечк = new String("particle");
   private static final String Еч3 = new String("партикл");
   private static final String Еч衣 = new String("particles");
   private static final String ЕчХ = new String("партиклы");
   private static final String Еч1 = new String("pearl");
   private static final String Ечн = new String("перл");
   private static final String Еч_ = new String("picture");
   private static final String Еч0 = new String("пикча");
   private static final String Ечу = new String("player");
   private static final String ЕчI = new String("плеер");
   private static final String Ечы = new String("potion");
   private static final String Ечш = new String("поушн");
   private static final String Ечц = new String("prediction");
   private static final String ЕпЕ = new String("предикт");
   private static final String ЕпЗ = new String("protect");
   private static final String ЕпН = new String("протект");
   private static final String ЕпЩ = new String("push");
   private static final String Епа = new String("пуш");
   private static final String Епс = new String("saturation");
   private static final String Епх = new String("сатурация");
   private static final String Еп必 = new String("scroller");
   private static final String ЕпП = new String("скроллер");
   private static final String Епф = new String("see");
   private static final String Епл = new String("си");
   private static final String ЕпД = new String("shader");
   private static final String ЕпШ = new String("шейдер");
   private static final String ЕпР = new String("skeleton");
   private static final String Епз = new String("скелетон");
   private static final String Епр = new String("slow");
   private static final String ЕпГ = new String("слоу");
   private static final String Епт = new String("sound");
   private static final String ЕпА = new String("саунд");
   private static final String Епг = new String("sounds");
   private static final String ЕпЖ = new String("саундс");
   private static final String ЕпЭ = new String("speed");
   private static final String ЕпЙ = new String("спид");
   private static final String ЕпФ = new String("spider");
   private static final String ЕпЮ = new String("спайдер");
   private static final String Епъ = new String("swap");
   private static final String ЕпЛ = new String("свап");
   private static final String ЕпO = new String("swing");
   private static final String ЕпТ = new String("свинг");
   private static final String ЕпЧ = new String("tag");
   private static final String Епв = new String("тег");
   private static final String Епж = new String("tags");
   private static final String Епщ = new String("теги");
   private static final String Еп7 = new String("target");
   private static final String Епl = new String("таргет");
   private static final String Епо = new String("tester");
   private static final String ЕпЪ = new String("тестер");
   private static final String Епй = new String("thors");
   private static final String ЕпЯ = new String("торс");
   private static final String ЕпЦ = new String("time");
   private static final String Еп4 = new String("тайм");
   private static final String Епя = new String("timer");
   private static final String Еп5 = new String("таймер");
   private static final String Епэ = new String("tool");
   private static final String Еп2 = new String("тул");
   private static final String Еп6 = new String("totem");
   private static final String Еп8 = new String("тотем");
   private static final String Епю = new String("tracer");
   private static final String Епм = new String("трейсер");
   private static final String Епь = new String("tracers");
   private static final String Епи = new String("трейсеры");
   private static final String Епе = new String("tracker");
   private static final String ЕпМ = new String("трекер");
   private static final String Епч = new String("trail");
   private static final String Епп = new String("трейл");
   private static final String ЕпЫ = new String("trails");
   private static final String Еп诶 = new String("трейлы");
   private static final String ЕпБ = new String("trap");
   private static final String Еп西 = new String("трап");
   private static final String ЕпК = new String("velocity");
   private static final String Еп弟 = new String("велосити");
   private static final String ЕпО = new String("view");
   private static final String ЕпВ = new String("вью");
   private static final String ЕпЬ = new String("voice");
   private static final String ЕпУ = new String("войс");
   private static final String Епб = new String("web");
   private static final String ЕпС = new String("веб");
   private static final String Епд = new String("world");
   private static final String ЕпИ = new String("ворлд");
   private static final Map<String, String> phoneticDictionary = Map.ofEntries(
      Map.entry(ЕеУ, Ееб),
      Map.entry(ЕеС, Еед),
      Map.entry(ЕеИ, Ее9),
      Map.entry(Еек, Ее3),
      Map.entry(Ее衣, ЕеХ),
      Map.entry(Ее1, Еен),
      Map.entry(Ее_, Ее0),
      Map.entry(Ееу, ЕеI),
      Map.entry(Ееы, Ееш),
      Map.entry(Еец, ЕМЕ),
      Map.entry(ЕМЗ, ЕМН),
      Map.entry(ЕМЩ, ЕМа),
      Map.entry(ЕМс, ЕМх),
      Map.entry(ЕМ必, ЕМП),
      Map.entry(ЕМф, ЕМл),
      Map.entry(ЕМД, ЕМШ),
      Map.entry(ЕМР, ЕМз),
      Map.entry(ЕМр, ЕМГ),
      Map.entry(ЕМт, ЕМА),
      Map.entry(ЕМг, ЕМЖ),
      Map.entry(ЕМЭ, ЕМЙ),
      Map.entry(ЕМФ, ЕМЮ),
      Map.entry(ЕМъ, ЕМЛ),
      Map.entry(ЕМO, ЕМТ),
      Map.entry(ЕМЧ, ЕМв),
      Map.entry(ЕМж, ЕМщ),
      Map.entry(ЕМ7, ЕМl),
      Map.entry(ЕМо, ЕМЪ),
      Map.entry(ЕМй, ЕМЯ),
      Map.entry(ЕМЦ, ЕМ4),
      Map.entry(ЕМя, ЕМ5),
      Map.entry(ЕМэ, ЕМ2),
      Map.entry(ЕМ6, ЕМ8),
      Map.entry(ЕМю, ЕМм),
      Map.entry(ЕМь, ЕМи),
      Map.entry(ЕМе, ЕММ),
      Map.entry(ЕМч, ЕМп),
      Map.entry(ЕМЫ, ЕМ诶),
      Map.entry(ЕМБ, ЕМ西),
      Map.entry(ЕМК, ЕМ弟),
      Map.entry(ЕМО, ЕМВ),
      Map.entry(ЕМЬ, ЕМУ),
      Map.entry(ЕМб, ЕМС),
      Map.entry(ЕМд, ЕМИ),
      Map.entry(ЕМ9, ЕМк),
      Map.entry(ЕМ3, ЕМ衣),
      Map.entry(ЕМХ, ЕМ1),
      Map.entry(ЕМн, ЕМ_),
      Map.entry(ЕМ0, ЕМу),
      Map.entry(ЕМI, ЕМы),
      Map.entry(ЕМш, ЕМц),
      Map.entry(ЕчЕ, ЕчЗ),
      Map.entry(ЕчН, ЕчЩ),
      Map.entry(Еча, Ечс),
      Map.entry(Ечх, Еч必),
      Map.entry(ЕчП, Ечф),
      Map.entry(Ечл, ЕчД),
      Map.entry(ЕчШ, ЕчР),
      Map.entry(Ечз, Ечр),
      Map.entry(ЕчГ, Ечт),
      Map.entry(ЕчА, Ечг),
      Map.entry(ЕчЖ, ЕчЭ),
      Map.entry(ЕчЙ, ЕчФ),
      Map.entry(ЕчЮ, Ечъ),
      Map.entry(ЕчЛ, ЕчO),
      Map.entry(ЕчТ, ЕчЧ),
      Map.entry(Ечв, Ечж),
      Map.entry(Ечщ, Еч7),
      Map.entry(Ечl, Ечо),
      Map.entry(ЕчЪ, Ечй),
      Map.entry(ЕчЯ, ЕчЦ),
      Map.entry(Еч4, Ечя),
      Map.entry(Еч5, Ечэ),
      Map.entry(Еч2, Еч6),
      Map.entry(Еч8, Ечю),
      Map.entry(Ечм, Ечь),
      Map.entry(Ечи, Ече),
      Map.entry(ЕчМ, Ечч),
      Map.entry(Ечп, ЕчЫ),
      Map.entry(Еч诶, ЕчБ),
      Map.entry(Еч西, ЕчК),
      Map.entry(Еч弟, ЕчО),
      Map.entry(ЕчВ, ЕчЬ),
      Map.entry(ЕчУ, Ечб),
      Map.entry(ЕчС, Ечд),
      Map.entry(ЕчИ, Еч9),
      Map.entry(Ечк, Еч3),
      Map.entry(Еч衣, ЕчХ),
      Map.entry(Еч1, Ечн),
      Map.entry(Еч_, Еч0),
      Map.entry(Ечу, ЕчI),
      Map.entry(Ечы, Ечш),
      Map.entry(Ечц, ЕпЕ),
      Map.entry(ЕпЗ, ЕпН),
      Map.entry(ЕпЩ, Епа),
      Map.entry(Епс, Епх),
      Map.entry(Еп必, ЕпП),
      Map.entry(Епф, Епл),
      Map.entry(ЕпД, ЕпШ),
      Map.entry(ЕпР, Епз),
      Map.entry(Епр, ЕпГ),
      Map.entry(Епт, ЕпА),
      Map.entry(Епг, ЕпЖ),
      Map.entry(ЕпЭ, ЕпЙ),
      Map.entry(ЕпФ, ЕпЮ),
      Map.entry(Епъ, ЕпЛ),
      Map.entry(ЕпO, ЕпТ),
      Map.entry(ЕпЧ, Епв),
      Map.entry(Епж, Епщ),
      Map.entry(Еп7, Епl),
      Map.entry(Епо, ЕпЪ),
      Map.entry(Епй, ЕпЯ),
      Map.entry(ЕпЦ, Еп4),
      Map.entry(Епя, Еп5),
      Map.entry(Епэ, Еп2),
      Map.entry(Еп6, Еп8),
      Map.entry(Епю, Епм),
      Map.entry(Епь, Епи),
      Map.entry(Епе, ЕпМ),
      Map.entry(Епч, Епп),
      Map.entry(ЕпЫ, Еп诶),
      Map.entry(ЕпБ, Еп西),
      Map.entry(ЕпК, Еп弟),
      Map.entry(ЕпО, ЕпВ),
      Map.entry(ЕпЬ, ЕпУ),
      Map.entry(Епб, ЕпС),
      Map.entry(Епд, ЕпИ)
   );

   private MultilingualSearch() {
   }

   private static boolean isLatinLetter(char character) {
      return character >= 'a' && character <= 'z';
   }

   static Set<String> collectVariants(String text) {
      return collectVariants(text, true);
   }

   private static boolean isWordEnd(String text, int index) {
      int nextIndex = index + 1;
      return nextIndex >= text.length() || !Character.isLetter(text.charAt(nextIndex));
   }

   public static boolean matches(String query, String candidate) {
      return score(query, candidate) >= 0;
   }

   static String normalize(String text) {
      return text != null && !text.isEmpty() ? text.toLowerCase(Locale.ROOT).replace('ё', 'е').trim() : "";
   }

   private static boolean matchesVariant(String candidate, String query) {
      if (!candidate.equals(query) && !candidate.startsWith(query)) {
         for (String word : candidate.split(ЕеВ)) {
            if (word.startsWith(query)) {
               return true;
            }

            if (query.length() >= 3 && word.contains(query)) {
               return true;
            }
         }

         String joined = candidate.replace(ЕеЬ, "");
         return joined.startsWith(query) ? true : query.length() >= 3 && joined.contains(query);
      } else {
         return true;
      }
   }

   private static boolean startsWithAt(String text, int index, String prefix) {
      return index + prefix.length() <= text.length() && text.regionMatches(index, prefix, 0, prefix.length());
   }

   private static int appendLatinSound(StringBuilder output, String text, int index, boolean wordStart, boolean softInitialE) {
      int remaining = text.length() - index;
      char current = text.charAt(index);
      char next = remaining > 1 ? text.charAt(index + 1) : 0;
      if (startsWithAt(text, index, ЕеМ)) {
         output.append('щ');
         return 3;
      } else if (startsWithAt(text, index, Ееч)) {
         output.append('ч');
         return 3;
      } else if (startsWithAt(text, index, Ееп)) {
         output.append(ЕеЫ);
         return 3;
      } else if (current == 'p' && next == 'h') {
         output.append('ф');
         return 2;
      } else if (current == 't' && next == 'h') {
         output.append('т');
         return 2;
      } else if (current == 'c' && next == 'h') {
         output.append('ч');
         return 2;
      } else if (current == 's' && next == 'h') {
         output.append('ш');
         return 2;
      } else if (current == 'c' && next == 'k') {
         output.append('к');
         return 2;
      } else if (current == 'q' && next == 'u') {
         output.append(Ее诶);
         return 2;
      } else if (current == 'w' && next == 'h') {
         output.append('в');
         return 2;
      } else if (current == 'k' && next == 'h') {
         output.append('х');
         return 2;
      } else if (current == 'z' && next == 'h') {
         output.append('ж');
         return 2;
      } else if (current == 'g' && next == 'h') {
         output.append('г');
         return 2;
      } else if (current == 'j' && next == 'u') {
         output.append(ЕеБ);
         return 2;
      } else if (current == 'e' && next == 'e') {
         output.append('и');
         return 2;
      } else if (current == 'o' && next == 'o') {
         output.append('у');
         return 2;
      } else if (current == 'o' && next == 'u') {
         output.append(Ее西);
         return 2;
      } else if (current == 'e' && next == 'a') {
         output.append('е');
         return 2;
      } else if (current == 'o' && next == 'w') {
         output.append(ЕеК);
         return 2;
      } else if (current == 'y' && next == 'o') {
         output.append('е');
         return 2;
      } else if (current == 'y' && next == 'u') {
         output.append('ю');
         return 2;
      } else if (current == 'y' && next == 'a') {
         output.append('я');
         return 2;
      } else if (current == 'y' && next == 'e') {
         output.append('е');
         return 2;
      } else {
         switch (current) {
            case 'a':
               output.append('а');
               break;
            case 'b':
               output.append('б');
               break;
            case 'c':
               output.append((char)(next != 'e' && next != 'i' && next != 'y' ? 'к' : 'с'));
               break;
            case 'd':
               output.append('д');
               break;
            case 'e':
               output.append((char)(wordStart && !softInitialE ? 'э' : 'е'));
               break;
            case 'f':
               output.append('ф');
               break;
            case 'g':
               output.append('г');
               break;
            case 'h':
               output.append('х');
               break;
            case 'i':
               output.append('и');
               break;
            case 'j':
               output.append(Ее弟);
               break;
            case 'k':
               output.append('к');
               break;
            case 'l':
               output.append('л');
               break;
            case 'm':
               output.append('м');
               break;
            case 'n':
               output.append('н');
               break;
            case 'o':
               output.append('о');
               break;
            case 'p':
               output.append('п');
               break;
            case 'q':
               output.append('к');
               break;
            case 'r':
               output.append('р');
               break;
            case 's':
               output.append('с');
               break;
            case 't':
               output.append('т');
               break;
            case 'u':
               output.append('у');
               break;
            case 'v':
               output.append('в');
               break;
            case 'w':
               output.append((char)(isWordEnd(text, index) ? 'у' : 'в'));
               break;
            case 'x':
               output.append(ЕеО);
               break;
            case 'y':
               output.append('и');
               break;
            case 'z':
               output.append('з');
               break;
            default:
               output.append(current);
         }

         return 1;
      }
   }

   private static int scorePrimaryVariant(String query, String candidate) {
      if (candidate.equals(query)) {
         return 1000;
      } else if (candidate.startsWith(query)) {
         return 800 - Math.min(candidate.length(), 80);
      } else {
         int matchIndex = candidate.indexOf(query);
         return matchIndex >= 0 ? 600 - matchIndex : 0;
      }
   }

   static String transliterateToLatin(String text) {
      if (text != null && !text.isEmpty()) {
         StringBuilder output = new StringBuilder(text.length());

         for (int index = 0; index < text.length(); index++) {
            char character = text.charAt(index);
            switch (character) {
               case 'а':
                  output.append('a');
                  break;
               case 'б':
                  output.append('b');
                  break;
               case 'в':
                  output.append('v');
                  break;
               case 'г':
                  output.append('g');
                  break;
               case 'д':
                  output.append('d');
                  break;
               case 'е':
               case 'э':
               case 'ё':
                  output.append('e');
                  break;
               case 'ж':
                  output.append(Ее2);
                  break;
               case 'з':
                  output.append('z');
                  break;
               case 'и':
               case 'й':
               case 'ы':
                  output.append('i');
                  break;
               case 'к':
                  output.append('k');
                  break;
               case 'л':
                  output.append('l');
                  break;
               case 'м':
                  output.append('m');
                  break;
               case 'н':
                  output.append('n');
                  break;
               case 'о':
                  output.append('o');
                  break;
               case 'п':
                  output.append('p');
                  break;
               case 'р':
                  output.append('r');
                  break;
               case 'с':
                  output.append('s');
                  break;
               case 'т':
                  output.append('t');
                  break;
               case 'у':
                  output.append('u');
                  break;
               case 'ф':
                  output.append('f');
                  break;
               case 'х':
                  output.append('h');
                  break;
               case 'ц':
                  output.append(Ее6);
                  break;
               case 'ч':
                  output.append(Ее8);
                  break;
               case 'ш':
                  output.append(Еею);
                  break;
               case 'щ':
                  output.append(Еем);
               case 'ъ':
               case 'ь':
                  break;
               case 'ю':
                  output.append(Ееь);
                  break;
               case 'я':
                  output.append(Ееи);
                  break;
               case 'ѐ':
               default:
                  output.append(character);
            }
         }

         return output.toString();
      } else {
         return "";
      }
   }

   public static int score(String query, String... candidates) {
      if (query != null && !query.isEmpty() && candidates != null && candidates.length != 0) {
         String normalizedQuery = normalize(query);
         if (normalizedQuery.isEmpty()) {
            return -1;
         } else {
            int queryLength = compact(normalizedQuery).length();
            boolean includeTransliteration = queryLength >= 2;
            boolean includeAliases = queryLength >= 3;
            LinkedHashSet allVariants = new LinkedHashSet();
            LinkedHashSet<String> primaryVariants = new LinkedHashSet<>();
            boolean hasCandidate = false;

            for (int candidateIndex = 0; candidateIndex < candidates.length; candidateIndex++) {
               if (candidateIndex <= 0 || includeAliases) {
                  String candidate = candidates[candidateIndex];
                  if (candidate != null && !candidate.isEmpty()) {
                     hasCandidate = true;
                     Set<String> candidateVariants = collectVariants(candidate, includeTransliteration);
                     allVariants.addAll(candidateVariants);
                     if (candidateIndex == 0) {
                        primaryVariants.addAll(candidateVariants);
                     }

                     String translated = Localization.translate(candidate);
                     if (translated != null && !translated.isEmpty() && !translated.equals(candidate)) {
                        Set<String> translatedVariants = collectVariants(translated, includeTransliteration);
                        allVariants.addAll(translatedVariants);
                        if (candidateIndex == 0) {
                           primaryVariants.addAll(translatedVariants);
                        }
                     }
                  }
               }
            }

            if (!hasCandidate) {
               return -1;
            } else {
               for (String token : normalizedQuery.split(Еещ)) {
                  if (!token.isEmpty() && !matchesToken(allVariants, token)) {
                     return -1;
                  }
               }

               int bestScore = 0;

               for (String primaryVariant : primaryVariants) {
                  bestScore = Math.max(bestScore, scorePrimaryVariant(normalizedQuery, primaryVariant));
               }

               return bestScore > 0 ? bestScore : 300;
            }
         }
      } else {
         return -1;
      }
   }

   static Set<String> collectVariants(String text, boolean includeTransliteration) {
      LinkedHashSet variants = new LinkedHashSet();
      if (text != null && !text.isEmpty()) {
         String words = splitWords(text);
         addNormalized(variants, text);
         addNormalized(variants, words);
         addNormalized(variants, compact(text));
         addNormalized(variants, compact(words));
         if (!includeTransliteration) {
            return variants;
         } else {
            for (boolean softInitialE : new boolean[]{false, true}) {
               String phoneticText = transliterateToCyrillic(normalize(text), softInitialE);
               String phoneticWords = transliterateToCyrillic(normalize(words), softInitialE);
               addNormalized(variants, phoneticText);
               addNormalized(variants, phoneticWords);
               addNormalized(variants, compact(phoneticText));
               addNormalized(variants, compact(phoneticWords));
            }

            addDictionaryVariant(variants, normalize(words));
            addNormalized(variants, transliterateToLatin(normalize(text)));
            addNormalized(variants, transliterateToLatin(normalize(words)));
            return variants;
         }
      } else {
         return variants;
      }
   }

   private static void addNormalized(Set<String> variants, String text) {
      String normalized = normalize(text);
      if (!normalized.isEmpty()) {
         variants.add(normalized);
      }
   }

   private static void addDictionaryVariant(Set<String> variants, String text) {
      if (!text.isEmpty()) {
         String[] words = text.split(Еее);
         StringBuilder output = new StringBuilder();
         boolean hasDictionaryWord = false;

         for (String word : words) {
            if (!word.isEmpty()) {
               if (!output.isEmpty()) {
                  output.append(' ');
               }

               String phonetic = phoneticDictionary.get(word);
               if (phonetic != null) {
                  output.append(phonetic);
                  hasDictionaryWord = true;
               } else {
                  output.append(transliterateToCyrillic(word, false));
               }
            }
         }

         if (hasDictionaryWord) {
            addNormalized(variants, output.toString());
            addNormalized(variants, compact(output.toString()));
         }
      }
   }

   static String splitWords(String text) {
      return text != null && !text.isEmpty()
         ? text.replaceAll(Ее7, Ееl).replaceAll(Еео, ЕеЪ).replaceAll(Еей, ЕеЯ).replaceAll(ЕеЦ, Ее4).replaceAll(Еея, Ее5).trim()
         : "";
   }

   private static Set<String> queryVariants(String query) {
      LinkedHashSet variants = new LinkedHashSet();
      addNormalized(variants, query);
      if (query.length() < 2) {
         return variants;
      } else {
         addNormalized(variants, transliterateToCyrillic(query, false));
         addNormalized(variants, transliterateToCyrillic(query, true));
         addNormalized(variants, transliterateToLatin(query));
         String phonetic = phoneticDictionary.get(query);
         if (phonetic != null) {
            addNormalized(variants, phonetic);
         }

         return variants;
      }
   }

   private static boolean matchesToken(Set<String> variants, String token) {
      for (String queryVariant : queryVariants(token)) {
         for (String candidateVariant : variants) {
            if (matchesVariant(candidateVariant, queryVariant)) {
               return true;
            }
         }
      }

      return false;
   }

   static String compact(String text) {
      return normalize(text).replace(Ееэ, "");
   }

   static String transliterateToCyrillic(String text, boolean softInitialE) {
      if (text != null && !text.isEmpty()) {
         StringBuilder output = new StringBuilder(text.length());
         boolean wordStart = true;
         int index = 0;

         while (index < text.length()) {
            char character = text.charAt(index);
            if (!isLatinLetter(character)) {
               if (character >= 1072 && character <= 1103) {
                  output.append(character);
                  wordStart = false;
               } else if (character == 1105) {
                  output.append('е');
                  wordStart = false;
               } else {
                  output.append(character);
                  wordStart = Character.isWhitespace(character);
               }

               index++;
            } else {
               int consumed = appendLatinSound(output, text, index, wordStart, softInitialE);
               index += consumed;
               wordStart = false;
            }
         }

         return output.toString();
      } else {
         return "";
      }
   }
}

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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.player.Player;

public final class NameProtectText {
   private static final String ъц = "Protected";
   private static final long ЗяЯ = Long.MIN_VALUE;
   private static final String ЗяЦ = new String("^[\\p{L}\\p{N}_-]+");
   private static final String Зя4 = new String("[");
   private static final String Зяя = new String("0123456789abcdefklmnor");
   private static final String Зя5 = new String("[");
   private static final String Зяэ = new String("]");
   private static final String Зя2 = new String("???");
   private static final String Зя6 = new String("mc.ReallyWorld.me");
   private static final String Зя8 = new String("dimasclient.fun");
   private static final String Зяю = new String("ReallyWorld.ru");
   private static final String Зям = new String("dimasclient.fun");
   private static final String Зяь = new String("vk.com/reallyworlds");
   private static final String Зяи = new String("t.me/dimasikdlc");
   private static final int Зяе = Integer.MIN_VALUE;
   private static final String ЗяМ = new String("Protected");
   private static final String Зяч = new String("Protected");
   private static final String Зяп = new String("0123456789abcdefklmnor");
   private static final String ЗяЫ = new String("|");
   private static final long Зя诶 = Long.MIN_VALUE;
   private static final String ЗяБ = new String("Protected");
   private static final String Зя西 = new String("(?iu)ГРИФ\\s*#\\s*(\\d+)");
   private static final String ЗяК = new String("(?iu)Клан\\s*:\\s*(.+)");
   private static final int Зя弟 = Integer.MIN_VALUE;
   private static final Pattern griefPattern = Pattern.compile(Зя西);
   private static final Pattern clanPattern = Pattern.compile(ЗяК);
   private static final String ЛЕ = null;
   private static final String ЛЗ = null;
   private static final String ЛН = null;
   private static final String ЛЩ = null;
   private static final String Ла = null;
   private static final String Лс = null;
   private static final Object tableLock = new Object();
   private static final ThreadLocal<Integer> rawTextDepth = ThreadLocal.withInitial(() -> 0);
   private static final ThreadLocal<Integer> tabListDepth = ThreadLocal.withInitial(() -> 0);
   private static final ThreadLocal<Integer> scoreboardDepth = ThreadLocal.withInitial(() -> 0);
   private static final ThreadLocal<Integer> protectedDrawDepth = ThreadLocal.withInitial(() -> 0);
   private static int manualTransformDepth;
   private static volatile String cachedPlayerName = "";
   private static volatile String cachedAlias = "";
   private static volatile int cachedFriendRevision = Integer.MIN_VALUE;
   private static volatile Map<String, String> cachedPartyAliases = Map.of();
   private static volatile NameProtectText.ReplacementTable replacementTable = NameProtectText.ReplacementTable.empty();
   private static final ThreadLocal<NameProtectText.TransformCache> transformCaches = ThreadLocal.withInitial(NameProtectText.TransformCache::new);
   private static final ThreadLocal<NameProtectText.MetadataCache> metadataCaches = ThreadLocal.withInitial(NameProtectText.MetadataCache::new);

   private static Component applyRanges(Component component, String text, List<NameProtectText.ReplacementRange> ranges) {
      if (ranges.isEmpty()) {
         return component;
      } else {
         List styles = new ArrayList(text.length());
         component.visit((var1x, var2x) -> {
            for (int var3x = 0; var3x < var2x.length(); var3x++) {
               styles.add(var1x);
            }

            return Optional.empty();
         }, Style.EMPTY);
         if (styles.size() != text.length()) {
            return component;
         } else {
            MutableComponent output = Component.empty();
            int cursor = 0;

            for (NameProtectText.ReplacementRange range : ranges) {
               if (range.start() >= cursor && range.end() <= text.length()) {
                  appendOriginal(output, text, styles, cursor, range.start());
                  appendReplacement(output, range.value(), styles, range.start(), range.end());
                  cursor = range.end();
               }
            }

            appendOriginal(output, text, styles, cursor, text.length());
            return output;
         }
      }
   }

   private static String getLocalDisplayName() {
      Minecraft var0 = Minecraft.getInstance();
      return var0 != null && var0.player != null ? getRawText(var0.player.getDisplayName()) : null;
   }

   public static Component protectComponent(Component component) {
      return transformComponent(component, true);
   }

   private static String resolveReplacement(String name, NameProtectText.ReplacementTable table) {
      String key = name.toLowerCase(Locale.ROOT);
      String direct = table.replacements().get(key);
      if (direct != null) {
         return direct;
      } else {
         int suffixIndex = key.lastIndexOf(95);
         if (suffixIndex > 0 && suffixIndex + 1 < key.length()) {
            boolean numericSuffix = true;

            for (int index = suffixIndex + 1; index < key.length(); index++) {
               if (!Character.isDigit(key.charAt(index))) {
                  numericSuffix = false;
                  break;
               }
            }

            if (numericSuffix) {
               direct = table.replacements().get(key.substring(0, suffixIndex));
               if (direct != null) {
                  return direct;
               }
            }
         }

         return ЗяБ;
      }
   }

   public static Component protectScoreboardComponent(Component component) {
      component = FakeRekText.transformComponent(component);
      if (component != null && isEnabled()) {
         NameProtectText.TransformCache cache = getTransformCache(getReplacementTable());
         NameProtectText.TransformResult result = cache.scoreboardComponents.getOrCompute(component, var0x -> {
            Component var1x = transformScoreboard(var0x);
            return new NameProtectText.TransformResult(var1x == var0x ? null : var1x);
         });
         return result.value == null ? component : result.value;
      } else {
         return component;
      }
   }

   public static String protectLegacyText(String text) {
      return protectText(text);
   }

   static Pattern buildRankNamePattern(Set<String> names, Map<String, String> replacements) {
      if (names.isEmpty()) {
         return null;
      } else {
         HashSet<String> aliases = new HashSet<>(names);

         for (String name : names) {
            String alias = replacements.get(name);
            if (alias != null
               && !alias.isBlank()
               && replacements.entrySet().stream().noneMatch(var2x -> !names.contains(var2x.getKey()) && alias.equalsIgnoreCase(var2x.getValue()))) {
               aliases.add(alias.toLowerCase(Locale.ROOT));
            }
         }

         String alternatives = aliases.stream().sorted(Comparator.comparingInt(String::length).reversed()).map(Pattern::quote).collect(Collectors.joining(ЗяЫ));
         return Pattern.compile("(?iu)(?:(?<![a-z0-9_])|(?<=§[0-9a-fklmnor]))(?:" + alternatives + ")(?:_[0-9]+)?(?![a-z0-9_])");
      }
   }

   private static Component replaceClanLine(Component component, String replacement) {
      String text = getRawText(component);
      Matcher matcher = clanPattern.matcher(text);
      return !matcher.find()
         ? component
         : replaceStyledRange(component, matcher.start(1), matcher.end(1), replacement, Style.EMPTY.withColor(ChatFormatting.DARK_GRAY));
   }

   private NameProtectText() {
   }

   public static Component protectSelfName(Component component) {
      component = FakeRekText.transformComponent(component);
      if (component != null && isEnabled()) {
         Component rankAdjusted = DimasikClient.getInstance().getManagers().getModules().getNameProtect().isSelfRankReplacementEnabled()
            ? replaceAllRankGlyphs(component)
            : component;
         return transformComponent(rankAdjusted, false);
      } else {
         return component;
      }
   }

   private static Component replaceLiteral(Component component, String search, String replacement) {
      if (component != null && search != null && !search.isEmpty()) {
         String text = getRawText(component);
         ArrayList ranges = new ArrayList();
         int cursor = 0;

         while (cursor <= text.length() - search.length()) {
            int index = indexOfIgnoreCase(text, search, cursor);
            if (index < 0) {
               break;
            }

            ranges.add(new NameProtectText.ReplacementRange(index, index + search.length(), replacement));
            cursor = index + search.length();
         }

         return applyRanges(component, text, ranges);
      } else {
         return component;
      }
   }

   private static void appendStyledSpans(MutableComponent output, List<NameProtectText.StyledSpan> spans, int start, int end, String text) {
      if (start < end) {
         for (NameProtectText.StyledSpan span : spans) {
            int overlapStart = Math.max(start, span.start());
            int overlapEnd = Math.min(end, span.end());
            if (overlapStart < overlapEnd) {
               output.append(Component.literal(text.substring(overlapStart, overlapEnd)).setStyle(span.style()));
            }
         }
      }
   }

   public static FormattedCharSequence protectOrderedRanks(FormattedCharSequence sequence) {
      sequence = FakeRekText.transformSequence(sequence);
      if (sequence == null || !isEnabled()) {
         return sequence;
      } else if (!DimasikClient.getInstance().getManagers().getModules().getNameProtect().isRankReplacementEnabled()) {
         return sequence;
      } else {
         boolean[] mask = findOrderedRankMask(sequence);
         if (mask == null) {
            return sequence;
         } else {
            char rankGlyph = DimasikClient.getInstance().getManagers().getModules().getNameProtect().getRankGlyph();
            final FormattedCharSequence finalSequence = sequence;
            return var3x -> finalSequence.accept((var3xxx, var4x, var5) -> {
                  if (var3xxx >= 0 && var3xxx < mask.length && mask[var3xxx] && FontGlyphAliases.isRankCode(var5)) {
                     var5 = rankGlyph;
                  }

                  return var3x.accept(var3xxx, var4x, var5);
               });
         }
      }
   }

   private static Component protectRankAndClan(Component component) {
      NameProtectModule module = DimasikClient.getInstance().getManagers().getModules().getNameProtect();
      if (!module.isClanReplacementEnabled() && !module.isRankReplacementEnabled()) {
         return component;
      } else {
         NameProtectText.ReplacementTable table = getReplacementTable();
         if (table.isEmpty()) {
            return component;
         } else {
            String text = getRawText(component);
            Matcher matcher = table.pattern().matcher(text);
            ArrayList ranges = new ArrayList();

            while (matcher.find()) {
               NameProtectText.PlayerMetadata metadata = null;

               for (Entry entry : getPlayerMetadata().entrySet()) {
                  if (matchesName(matcher.group(), (String)entry.getKey())) {
                     metadata = (NameProtectText.PlayerMetadata)entry.getValue();
                     break;
                  }
               }

               if (metadata != null) {
                  if (module.isRankReplacementEnabled() && module.getRankTargetNames().stream().anyMatch(var1x -> matchesName(matcher.group(), var1x))) {
                     int rankStart = matcher.start();

                     while (rankStart > 0) {
                        if (rankStart >= 2 && text.charAt(rankStart - 2) == 167 && Зяя.indexOf(Character.toLowerCase(text.charAt(rankStart - 1))) >= 0) {
                           rankStart -= 2;
                        } else {
                           if (!Character.isWhitespace(text.charAt(rankStart - 1)) && !Character.isSpaceChar(text.charAt(rankStart - 1))) {
                              break;
                           }

                           rankStart--;
                        }
                     }

                     if (rankStart > 0) {
                        int rankCodePoint = text.codePointBefore(rankStart);
                        if (FontGlyphAliases.isRankCode(rankCodePoint) || rankCodePoint == metadata.donor()) {
                           ranges.add(
                              new NameProtectText.ReplacementRange(
                                 rankStart - Character.charCount(rankCodePoint), rankStart, String.valueOf(module.getRankGlyph())
                              )
                           );
                        }
                     }
                  }

                  if (module.isClanReplacementEnabled()) {
                     int clanStart = matcher.end();

                     while (clanStart < text.length() && (Character.isWhitespace(text.charAt(clanStart)) || Character.isSpaceChar(text.charAt(clanStart)))) {
                        clanStart++;
                     }

                     if (clanStart < text.length()) {
                        short closingBracket = switch (text.charAt(clanStart)) {
                           case '(' -> 41;
                           case '<' -> 62;
                           case '[' -> 93;
                           case '{' -> 125;
                           case '«' -> 187;
                           case '【' -> 12305;
                           case '〔' -> 12309;
                           default -> 0;
                        };
                        int clanEnd = closingBracket == 0 ? -1 : text.indexOf(closingBracket, clanStart + 1);
                        if (clanEnd > clanStart + 1) {
                           ranges.add(new NameProtectText.ReplacementRange(clanStart + 1, clanEnd, module.getClanAlias()));
                           continue;
                        }
                     }

                     if (!metadata.clan().isEmpty()) {
                        int suffixEnd = clanStart + metadata.clan().length();
                        if (text.regionMatches(true, clanStart, metadata.clan(), 0, metadata.clan().length())
                           && (
                              suffixEnd == text.length()
                                 || suffixEnd < text.length() && !Character.isLetterOrDigit(text.charAt(suffixEnd)) && text.charAt(suffixEnd) != '_'
                           )) {
                           if (metadata.clan().startsWith(Зя5) && metadata.clan().endsWith(Зяэ)) {
                              clanStart++;
                              suffixEnd--;
                           }

                           ranges.add(new NameProtectText.ReplacementRange(clanStart, suffixEnd, module.getClanAlias()));
                        }
                     }
                  }
               }
            }

            if (module.isRankReplacementEnabled()) {
               boolean[] mask = getRankMask(text);
               if (mask != null) {
                  for (int index = 0; index < mask.length; index++) {
                     if (mask[index] && FontGlyphAliases.isRankCode(text.charAt(index))) {
                        ranges.add(new NameProtectText.ReplacementRange(index, index + 1, String.valueOf(module.getRankGlyph())));
                     }
                  }
               }
            }

            ranges.sort(Comparator.comparingInt(NameProtectText.ReplacementRange::start));
            return applyRanges(component, text, ranges);
         }
      }
   }

   public static void endManualTransform() {
      if (manualTransformDepth > 0) {
         manualTransformDepth--;
      }
   }

   private static Style getStyleAt(List<NameProtectText.StyledSpan> spans, int index) {
      for (NameProtectText.StyledSpan span : spans) {
         if (index >= span.start() && index < span.end()) {
            return span.style();
         }
      }

      return Style.EMPTY;
   }

   private static boolean matchesName(String name, String lowerCaseBase) {
      String lowerCaseName = name.toLowerCase(Locale.ROOT);
      if (lowerCaseName.equals(lowerCaseBase)) {
         return true;
      } else if (!lowerCaseName.startsWith(lowerCaseBase + "_")) {
         return false;
      } else {
         for (int index = lowerCaseBase.length() + 1; index < lowerCaseName.length(); index++) {
            if (!Character.isDigit(lowerCaseName.charAt(index))) {
               return false;
            }
         }

         return true;
      }
   }

   private static Component replacePatternGroup(Component component, Pattern pattern, int group, String replacement) {
      if (component != null && pattern != null) {
         String text = getRawText(component);
         Matcher matcher = pattern.matcher(text);
         ArrayList ranges = new ArrayList();

         while (matcher.find()) {
            ranges.add(new NameProtectText.ReplacementRange(matcher.start(group), matcher.end(group), replacement));
         }

         return applyRanges(component, text, ranges);
      } else {
         return component;
      }
   }

   public static void beginManualTransform() {
      manualTransformDepth++;
   }

   public static Component protectDisplayComponent(Component component) {
      return transformComponent(component, true);
   }

   private static String replaceNames(String text, NameProtectText.ReplacementTable table) {
      Matcher matcher = table.pattern().matcher(text);
      if (!matcher.find()) {
         return text;
      } else {
         StringBuffer output = new StringBuffer(text.length());

         do {
            String replacement = resolveReplacement(matcher.group(), table);
            matcher.appendReplacement(output, Matcher.quoteReplacement(replacement));
         } while (matcher.find());

         matcher.appendTail(output);
         return output.toString();
      }
   }

   private static void appendOriginal(MutableComponent output, String text, List<Style> styles, int start, int end) {
      int cursor = start;

      while (cursor < end) {
         Style style = styles.get(cursor);
         int runEnd = cursor + 1;

         while (runEnd < end && Objects.equals(styles.get(runEnd), style)) {
            runEnd++;
         }

         output.append(Component.literal(text.substring(cursor, runEnd)).setStyle(style));
         cursor = runEnd;
      }
   }

   public static void beginProtectedDraw() {
      protectedDrawDepth.set(protectedDrawDepth.get() + 1);
   }

   private static NameProtectText.TransformCache getTransformCache(NameProtectText.ReplacementTable table) {
      NameProtectText.TransformCache cache = transformCaches.get();
      Minecraft client = Minecraft.getInstance();
      NameProtectModule module = DimasikClient.getInstance().getManagers().getModules().getNameProtect();
      char rankGlyph = module.isRankReplacementEnabled() ? module.getRankGlyph() : 0;
      Set rankNames = rankGlyph == 0 ? Set.of() : module.getRankTargetNames();
      String clan = module.isClanReplacementEnabled() ? module.getClanAlias() : null;
      Map metadata = !module.isClanReplacementEnabled() && rankGlyph == 0 ? Map.of() : getPlayerMetadata();
      boolean hideGrief = module.isGriefHidden();
      boolean hideLinks = module.isLinkReplacementEnabled();
      Language language = Language.getInstance();
      String localDisplayName = cache.localDisplayName;
      long gameTime = client.level == null ? Long.MIN_VALUE : client.level.getGameTime();
      if (rankGlyph != 0 && (gameTime != cache.displayNameTick || cache.level != client.level || cache.table != table || cache.rankGlyph != rankGlyph)) {
         localDisplayName = getLocalDisplayName();
         cache.displayNameTick = gameTime;
      }

      if (cache.table != table
         || cache.level != client.level
         || cache.language != language
         || cache.rankGlyph != rankGlyph
         || !cache.rankNames.equals(rankNames)
         || !Objects.equals(cache.localDisplayName, localDisplayName)
         || !Objects.equals(cache.clan, clan)
         || !cache.metadata.equals(metadata)
         || cache.hideGrief != hideGrief
         || cache.hideLinks != hideLinks) {
         cache.strings.clear();
         cache.displayComponents.clear();
         cache.nameComponents.clear();
         cache.scoreboardComponents.clear();
         cache.table = table;
         cache.level = client.level;
         cache.language = language;
         cache.rankGlyph = rankGlyph;
         cache.rankNames = rankNames;
         cache.rankPattern = buildRankNamePattern(rankNames, table.replacements());
         cache.localDisplayName = localDisplayName;
         cache.clan = clan;
         cache.metadata = Map.copyOf(metadata);
         cache.hideGrief = hideGrief;
         cache.hideLinks = hideLinks;
      }

      return cache;
   }

   public static void beginScoreboard() {
      scoreboardDepth.set(scoreboardDepth.get() + 1);
   }

   public static Component protectPlayerComponent(Component component, String name) {
      component = FakeRekText.transformComponent(component);
      if (component == null) {
         return Component.literal(protectExactName(name));
      } else if (!isEnabled()) {
         return component;
      } else {
         String replacement = protectExactName(name);
         return replacement != null && !replacement.equals(name) ? К(component) : component;
      }
   }

   private static Map<String, NameProtectText.PlayerMetadata> getPlayerMetadata() {
      Minecraft client = Minecraft.getInstance();
      NameProtectText.MetadataCache cache = metadataCaches.get();
      long gameTime = client.level == null ? Long.MIN_VALUE : client.level.getGameTime();
      int friendRevision = DimasikClient.getInstance().getManagers().getFriends().getRevision();
      int playerListRevision = TeamFormatRevision.revision;
      if (cache.level == client.level && cache.gameTime == gameTime && cache.friendRevision == friendRevision && cache.playerListRevision == playerListRevision
         )
       {
         return cache.entries;
      } else {
         cache.level = client.level;
         cache.gameTime = gameTime;
         cache.friendRevision = friendRevision;
         cache.playerListRevision = playerListRevision;
         cache.entries.clear();

         for (FriendEntry friend : DimasikClient.getInstance().getManagers().getFriends()) {
            String prefix = "";
            String suffix = "";
            String displayName = "";
            if (client.getConnection() != null) {
               for (PlayerInfo playerInfo : client.getConnection().getOnlinePlayers()) {
                  if (playerInfo.getProfile().name().equalsIgnoreCase(friend.getName())) {
                     if (playerInfo.getTeam() != null) {
                        prefix = getPlainText(playerInfo.getTeam().getPlayerPrefix());
                        suffix = getPlainText(playerInfo.getTeam().getPlayerSuffix());
                     }

                     if (playerInfo.getTabListDisplayName() != null) {
                        displayName = getPlainText(playerInfo.getTabListDisplayName());
                     }
                     break;
                  }
               }
            }

            if (client.level != null && (prefix.isEmpty() || suffix.isEmpty())) {
               for (Player player : client.level.players()) {
                  if (player.getGameProfile().name().equalsIgnoreCase(friend.getName())) {
                     if (player.getTeam() != null) {
                        if (prefix.isEmpty()) {
                           prefix = getPlainText(player.getTeam().getPlayerPrefix());
                        }

                        if (suffix.isEmpty()) {
                           suffix = getPlainText(player.getTeam().getPlayerSuffix());
                        }
                     }

                     if (displayName.isEmpty()) {
                        displayName = getPlainText(player.getDisplayName());
                     }
                     break;
                  }
               }
            }

            Matcher matcher = Pattern.compile("(?iu)(?<![\\p{L}\\p{N}_])" + Pattern.quote(friend.getName()) + "(?:_\\d+)?(?![\\p{L}\\p{N}_])")
               .matcher(displayName);
            if (matcher.find()) {
               if (prefix.isEmpty()) {
                  prefix = displayName.substring(0, matcher.start()).strip();
               }

               if (suffix.isEmpty()) {
                  String remaining = displayName.substring(matcher.end()).strip();
                  Matcher clanMatcher = Pattern.compile(ЗяЦ).matcher(remaining);
                  if (remaining.startsWith(Зя4) && remaining.indexOf(93) > 1) {
                     suffix = remaining.substring(0, remaining.indexOf(93) + 1);
                  } else if (clanMatcher.find()) {
                     suffix = clanMatcher.group();
                  }
               }
            }

            int donorGlyph = prefix.codePointCount(0, prefix.length()) == 1 && prefix.codePointAt(0) > 127 ? prefix.codePointAt(0) : -1;
            cache.entries.put(friend.getName().toLowerCase(Locale.ROOT), new NameProtectText.PlayerMetadata(suffix, donorGlyph));
         }

         return cache.entries;
      }
   }

   private static void appendReplacement(MutableComponent output, String replacement, List<Style> styles, int start, int end) {
      appendStyledReplacement(output, replacement, styles, start, end, null);
   }

   public static boolean isManualTransform() {
      return manualTransformDepth > 0;
   }

   private static Component replaceStyledRange(Component component, int start, int end, String replacement, Style style) {
      String text = getRawText(component);
      if (start >= 0 && end >= start && end <= text.length()) {
         ArrayList styles = new ArrayList(text.length());
         component.visit((var1x, var2x) -> {
            for (int var3x = 0; var3x < var2x.length(); var3x++) {
               styles.add(var1x);
            }

            return Optional.empty();
         }, Style.EMPTY);
         if (styles.size() != text.length()) {
            return component;
         } else {
            MutableComponent output = Component.empty();
            appendOriginal(output, text, styles, 0, start);
            appendStyledReplacement(output, replacement, styles, start, end, style);
            appendOriginal(output, text, styles, end, text.length());
            return output;
         }
      } else {
         return component;
      }
   }

   private static void appendStyledReplacement(MutableComponent output, String replacement, List<Style> styles, int start, int end, Style overrideStyle) {
      if (replacement != null && !replacement.isEmpty()) {
         int sourceLength = Math.max(1, end - start);
         int replacementLength = replacement.length();
         int runStart = 0;
         Style previousStyle = null;

         for (int index = 0; index < replacementLength; index++) {
            Style currentStyle = overrideStyle;
            if (overrideStyle == null) {
               int relativeIndex = Math.min(sourceLength - 1, (int)((long)index * (long)sourceLength / (long)replacementLength));
               int styleIndex = Math.min(styles.size() - 1, start + relativeIndex);
               currentStyle = styleIndex >= 0 ? styles.get(styleIndex) : Style.EMPTY;
            }

            if (index > 0 && !Objects.equals(previousStyle, currentStyle)) {
               output.append(Component.literal(replacement.substring(runStart, index)).setStyle(previousStyle));
               runStart = index;
            }

            previousStyle = currentStyle;
         }

         output.append(Component.literal(replacement.substring(runStart)).setStyle(previousStyle));
      }
   }

   private static Component replaceComponentNames(Component component, boolean replaceRanks) {
      NameProtectText.ReplacementTable table = getReplacementTable();
      if (table.isEmpty()) {
         return component;
      } else {
         String original = getRawText(component);
         String text = replaceRanks ? replaceRankGlyphs(original) : original;
         Matcher matcher = table.pattern().matcher(text);
         if (!matcher.find()) {
            return component;
         } else {
            ArrayList spans = new ArrayList();
            int[] offset = new int[]{0};
            component.visit((var2x, var3x) -> {
               if (!var3x.isEmpty()) {
                  int var4x = offset[0];
                  offset[0] += var3x.length();
                  spans.add(new NameProtectText.StyledSpan(var4x, offset[0], var3x, var2x));
               }

               return Optional.empty();
            }, Style.EMPTY);
            MutableComponent output = Component.empty();
            int cursor = 0;

            do {
               appendStyledSpans(output, spans, cursor, matcher.start(), text);
               String replacement = resolveReplacement(matcher.group(), table);
               output.append(Component.literal(replacement).setStyle(getStyleAt(spans, matcher.start())));
               cursor = matcher.end();
            } while (matcher.find());

            appendStyledSpans(output, spans, cursor, text.length(), text);
            return output;
         }
      }
   }

   private static NameProtectText.ReplacementTable buildReplacementTable(Map<String, String> partyAliases) {
      LinkedHashMap replacements = new LinkedHashMap();
      Minecraft client = Minecraft.getInstance();
      if (client != null && client.player != null) {
         putReplacement(
            replacements, client.player.getGameProfile().name(), DimasikClient.getInstance().getManagers().getModules().getNameProtect().getSelfAlias()
         );

         for (FriendEntry friend : DimasikClient.getInstance().getManagers().getFriends()) {
            String alias = friend.hasAlias() ? friend.getAlias() : partyAliases.getOrDefault(friend.getName().toLowerCase(Locale.ROOT), ЗяМ);
            putReplacement(replacements, friend.getName(), alias);
         }

         if (replacements.isEmpty()) {
            return NameProtectText.ReplacementTable.empty();
         } else {
            ArrayList<String> names = new ArrayList<>(replacements.keySet());
            names.sort(Comparator.comparingInt(String::length).reversed());
            String alternatives = names.stream().map(var0x -> Pattern.quote(var0x) + "(?:_\\d+)?").reduce((var0x, var1x) -> var0x + "|" + var1x).orElse("");
            Pattern pattern = Pattern.compile("(?iu)(?:(?<![\\p{L}\\p{N}_])|(?<=§[0-9a-fk-or]))(?:" + alternatives + ")(?![\\p{L}\\p{N}_])");
            return new NameProtectText.ReplacementTable(pattern, Map.copyOf(replacements));
         }
      } else {
         return NameProtectText.ReplacementTable.empty();
      }
   }

   private static int indexOfIgnoreCase(String text, String search, int fromIndex) {
      int lastIndex = text.length() - search.length();

      for (int index = Math.max(0, fromIndex); index <= lastIndex; index++) {
         if (text.regionMatches(true, index, search, 0, search.length())) {
            return index;
         }
      }

      return -1;
   }

   public static void endScoreboard() {
      int var0 = scoreboardDepth.get() - 1;
      if (var0 <= 0) {
         scoreboardDepth.remove();
      } else {
         scoreboardDepth.set(var0);
      }
   }

   private static String getPlainText(Component component) {
      String text = ChatFormatting.stripFormatting(getRawText(component));
      return text == null ? "" : text.strip();
   }

   private static Component transformScoreboard(Component component) {
      NameProtectModule module = DimasikClient.getInstance().getManagers().getModules().getNameProtect();
      Component protectedComponent = protectComponent(module.isSelfRankReplacementEnabled() ? replaceAllRankGlyphs(component) : component);
      NameProtectModule settings = DimasikClient.getInstance().getManagers().getModules().getNameProtect();
      if (settings.isClanReplacementEnabled()) {
         protectedComponent = replaceClanLine(protectedComponent, settings.getClanAlias());
      }

      if (settings.isGriefHidden()) {
         protectedComponent = replacePatternGroup(protectedComponent, griefPattern, 1, Зя2);
      }

      if (settings.isLinkReplacementEnabled()) {
         protectedComponent = replaceLiteral(protectedComponent, Зя6, Зя8);
      }

      return protectedComponent;
   }

   private static boolean[] findOrderedRankMask(FormattedCharSequence sequence) {
      StringBuilder text = new StringBuilder();
      sequence.accept((var1x, var2, var3) -> {
         text.appendCodePoint(var3);
         return true;
      });
      return getRankMask(text.toString());
   }

   private static String getRawText(Component component) {
      beginRawText();

      String var1;
      try {
         var1 = component.getString();
      } finally {
         endRawText();
      }

      return var1;
   }

   public static boolean isTabList() {
      return tabListDepth.get() > 0;
   }

   private static Map<String, String> getPartyAliases() {
      PartyController party = PartyController.method_418__lPc430LIkyo22MjR_waxm6x();
      if (!party.И5()) {
         return Map.of();
      } else {
         LinkedHashMap aliases = new LinkedHashMap();

         for (FriendEntry friend : DimasikClient.getInstance().getManagers().getFriends()) {
            if (!friend.hasAlias()) {
               String alias = party.method_418__String_10kvj7p(null, friend.getName());
               if (alias != null && !alias.isBlank()) {
                  aliases.put(friend.getName().toLowerCase(Locale.ROOT), alias);
               }
            }
         }

         return Map.copyOf(aliases);
      }
   }

   private static String transformString(String text, NameProtectText.ReplacementTable table) {
      if (table.isEmpty()) {
         return text;
      } else {
         NameProtectText.TransformCache cache = getTransformCache(table);
         String cached = cache.strings.get(text);
         if (cached != null) {
            return cached;
         } else {
            String rankAdjusted = getRawText(protectRankAndClan(Component.literal(text)));
            String protectedText = replaceNames(replaceRankGlyphs(rankAdjusted), table);
            if (text.length() <= 4096) {
               if (cache.strings.size() >= 512) {
                  cache.strings.clear();
               }

               cache.strings.put(text, protectedText);
            }

            return protectedText;
         }
      }
   }

   private static String replaceRankGlyphs(String text) {
      if (text != null && !text.isEmpty()) {
         boolean containsRank = false;

         for (int index = 0; index < text.length(); index++) {
            if (FontGlyphAliases.isRankCode(text.charAt(index))) {
               containsRank = true;
               break;
            }
         }

         if (!containsRank) {
            return text;
         } else if (!DimasikClient.getInstance().getManagers().getModules().getNameProtect().isRankReplacementEnabled()) {
            return text;
         } else {
            boolean[] mask = getRankMask(text);
            if (mask == null) {
               return text;
            } else {
               char rankGlyph = DimasikClient.getInstance().getManagers().getModules().getNameProtect().getRankGlyph();
               char[] characters = text.toCharArray();
               boolean changed = false;

               for (int rankIndex = 0; rankIndex < characters.length; rankIndex++) {
                  if (mask[rankIndex] && FontGlyphAliases.isRankCode(characters[rankIndex])) {
                     characters[rankIndex] = rankGlyph;
                     changed = true;
                  }
               }

               return changed ? new String(characters) : text;
            }
         }
      } else {
         return text;
      }
   }

   public static boolean isProtectedDraw() {
      return protectedDrawDepth.get() > 0;
   }

   public static String protectDisplayText(String text) {
      return protectText(text);
   }

   private static NameProtectText.ReplacementTable getReplacementTable() {
      if (!isEnabled()) {
         return NameProtectText.ReplacementTable.empty();
      } else {
         Minecraft client = Minecraft.getInstance();
         if (client != null && client.player != null) {
            String playerName = client.player.getGameProfile().name();
            String replacement = DimasikClient.getInstance().getManagers().getModules().getNameProtect().getSelfAlias();
            int friendRevision = DimasikClient.getInstance().getManagers().getFriends().getRevision();
            Map<String, String> partyAliases = getPartyAliases();
            if (playerName.equalsIgnoreCase(cachedPlayerName)
               && replacement.equals(cachedAlias)
               && friendRevision == cachedFriendRevision
               && partyAliases.equals(cachedPartyAliases)) {
               return replacementTable;
            } else {
               synchronized (tableLock) {
                  if (playerName.equalsIgnoreCase(cachedPlayerName)
                     && replacement.equals(cachedAlias)
                     && friendRevision == cachedFriendRevision
                     && partyAliases.equals(cachedPartyAliases)) {
                     return replacementTable;
                  } else {
                     replacementTable = buildReplacementTable(partyAliases);
                     cachedPlayerName = playerName;
                     cachedAlias = replacement;
                     cachedFriendRevision = friendRevision;
                     cachedPartyAliases = partyAliases;
                     return replacementTable;
                  }
               }
            }
         } else {
            return NameProtectText.ReplacementTable.empty();
         }
      }
   }

   public static void invalidateReplacementTable() {
      cachedPlayerName = "";
      cachedAlias = "";
      cachedFriendRevision = Integer.MIN_VALUE;
      cachedPartyAliases = Map.of();
      replacementTable = NameProtectText.ReplacementTable.empty();
   }

   public static Component protectServerLinks(Component component) {
      component = FakeRekText.transformComponent(component);
      if (component != null && isEnabled()) {
         NameProtectModule module = DimasikClient.getInstance().getManagers().getModules().getNameProtect();
         if (!module.isLinkReplacementEnabled()) {
            return component;
         } else {
            Component replaced = replaceLiteral(component, Зяю, Зям);
            return replaceLiteral(replaced, Зяь, Зяи);
         }
      } else {
         return component;
      }
   }

   public static boolean isEnabled() {
      Minecraft client = Minecraft.getInstance();
      return client != null
         && client.player != null
         && DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null
         && DimasikClient.getInstance().getManagers().getModules().getNameProtect() != null
         && DimasikClient.getInstance().getManagers().getModules().getNameProtect().isEnabled();
   }

   public static void endProtectedDraw() {
      int var0 = protectedDrawDepth.get() - 1;
      if (var0 <= 0) {
         protectedDrawDepth.remove();
      } else {
         protectedDrawDepth.set(var0);
      }
   }

   public static Component К(Component var0) {
      return transformComponent(var0, false);
   }

   public static void beginTabList() {
      tabListDepth.set(tabListDepth.get() + 1);
   }

   public static int getProtectionSignature() {
      if (!isEnabled()) {
         return 0;
      } else {
         Minecraft client = Minecraft.getInstance();
         NameProtectModule module = DimasikClient.getInstance().getManagers().getModules().getNameProtect();
         int hash = 1;
         hash = 31 * hash + client.player.getGameProfile().name().hashCode();
         hash = 31 * hash + module.getSelfAlias().hashCode();
         hash = 31 * hash + DimasikClient.getInstance().getManagers().getFriends().getRevision();
         hash = 31 * hash + getPartyAliases().hashCode();
         hash = 31 * hash + module.getRankTargetNames().hashCode();
         hash = 31 * hash + (module.isRankReplacementEnabled() ? module.getRankGlyph() : 0);
         hash = 31 * hash + (module.isLinkReplacementEnabled() ? 1 : 0);
         hash = 31 * hash + (module.isClanReplacementEnabled() ? module.getClanAlias().hashCode() : 0);
         hash = 31 * hash + TeamFormatRevision.revision;
         if (module.isClanReplacementEnabled() || module.isRankReplacementEnabled()) {
            hash = 31 * hash + getPlayerMetadata().hashCode();
         }

         return hash;
      }
   }

   public static String getProtectedPlayerName(Player player) {
      return player == null ? "" : protectExactName(player.getGameProfile().name());
   }

   static boolean[] findRankMask(String text, Pattern pattern) {
      if (pattern == null) {
         return null;
      } else {
         Matcher matcher = pattern.matcher(text);
         boolean[] mask = null;

         while (matcher.find()) {
            int prefixEnd = matcher.start();

            while (prefixEnd > 0) {
               if (prefixEnd >= 2 && text.charAt(prefixEnd - 2) == 167 && Зяп.indexOf(Character.toLowerCase(text.charAt(prefixEnd - 1))) >= 0) {
                  prefixEnd -= 2;
               } else {
                  if (!Character.isWhitespace(text.charAt(prefixEnd - 1)) && !Character.isSpaceChar(text.charAt(prefixEnd - 1))) {
                     break;
                  }

                  prefixEnd--;
               }
            }

            if (prefixEnd > 0 && FontGlyphAliases.isRankCode(text.charAt(prefixEnd - 1))) {
               if (mask == null) {
                  mask = new boolean[text.length()];
               }

               mask[prefixEnd - 1] = true;
            }
         }

         return mask;
      }
   }

   private static void putReplacement(Map<String, String> replacements, String name, String alias) {
      if (name != null && !name.isBlank()) {
         replacements.putIfAbsent(name.toLowerCase(Locale.ROOT), alias != null && !alias.isBlank() ? alias : Зяч);
      }
   }

   public static boolean isRawText() {
      return rawTextDepth.get() > 0;
   }

   private static boolean[] getRankMask(String text) {
      NameProtectText.TransformCache cache = getTransformCache(getReplacementTable());
      return findRankMask(text, cache.rankPattern);
   }

   public static void beginRawText() {
      rawTextDepth.set(rawTextDepth.get() + 1);
   }

   public static String protectText(String text) {
      text = FakeRekText.transformText(text);
      return text != null && !text.isEmpty() && isEnabled() ? transformString(text, getReplacementTable()) : text;
   }

   private static Component replaceAllRankGlyphs(Component component) {
      if (!DimasikClient.getInstance().getManagers().getModules().getNameProtect().isRankReplacementEnabled()) {
         return component;
      } else {
         MutableComponent output = Component.empty();
         boolean[] changed = new boolean[]{false};
         component.visit((var2x, var3) -> {
            if (!var3.isEmpty()) {
               String var4 = DimasikClient.getInstance().getManagers().getModules().getNameProtect().replaceRankGlyphs(var3);
               if (!var4.equals(var3)) {
                  changed[0] = true;
               }

               output.append(Component.literal(var4).setStyle(var2x));
            }

            return Optional.empty();
         }, Style.EMPTY);
         return (Component)(changed[0] ? output : component);
      }
   }

   public static void endRawText() {
      int var0 = rawTextDepth.get() - 1;
      if (var0 <= 0) {
         rawTextDepth.remove();
      } else {
         rawTextDepth.set(var0);
      }
   }

   public static String protectExactName(String name) {
      name = FakeRekText.transformText(name);
      if (name != null && !name.isBlank() && isEnabled()) {
         String alias = getReplacementTable().replacements().get(name.toLowerCase(Locale.ROOT));
         return alias == null ? name : alias;
      } else {
         return name;
      }
   }

   private static Component transformComponent(Component component, boolean replaceRanks) {
      component = FakeRekText.transformComponent(component);
      if (component != null && isEnabled()) {
         NameProtectText.TransformCache cache = getTransformCache(getReplacementTable());
         ComponentTransformCache<NameProtectText.TransformResult> components = replaceRanks ? cache.displayComponents : cache.nameComponents;
         NameProtectText.TransformResult result = components.getOrCompute(component, var1x -> {
            Component var2x = replaceComponentNames(protectRankAndClan(var1x), replaceRanks);
            return new NameProtectText.TransformResult(var2x == var1x ? null : var2x);
         });
         return result.value == null ? component : result.value;
      } else {
         return component;
      }
   }

   public static void endTabList() {
      int var0 = tabListDepth.get() - 1;
      if (var0 <= 0) {
         tabListDepth.remove();
      } else {
         tabListDepth.set(var0);
      }
   }

   private static String getLocalPlayerName() {
      Minecraft client = Minecraft.getInstance();
      return client != null && client.player != null ? client.player.getGameProfile().name() : null;
   }

   public static boolean isScoreboard() {
      return scoreboardDepth.get() > 0;
   }

   private static final class MetadataCache {
      private Object level;
      private long gameTime = Long.MIN_VALUE;
      private int friendRevision;
      private int playerListRevision;
      private final Map<String, NameProtectText.PlayerMetadata> entries = new LinkedHashMap<>();
      private static final long а衣Т = Long.MIN_VALUE;
   }

   private static record PlayerMetadata(String clan, int donor) {
   }

   private static record ReplacementRange(int start, int end, String value) {
   }

   private static record ReplacementTable(Pattern pattern, Map<String, String> replacements) {
      private boolean isEmpty() {
         return this.pattern == null || this.replacements.isEmpty();
      }

      private static NameProtectText.ReplacementTable empty() {
         return new NameProtectText.ReplacementTable(null, Map.of());
      }
   }

   private static record StyledSpan(int start, int end, String value, Style style) {
   }

   private static final class TransformCache {
      private NameProtectText.ReplacementTable table;
      private Object level;
      private Object language;
      private int rankGlyph;
      private String localDisplayName = "";
      private long displayNameTick = Long.MIN_VALUE;
      private String clan;
      private boolean hideGrief;
      private boolean hideLinks;
      private Map<String, NameProtectText.PlayerMetadata> metadata = Map.of();
      private Set<String> rankNames = Set.of();
      private Pattern rankPattern;
      private final Map<String, String> strings = new HashMap<>();
      private final ComponentTransformCache<NameProtectText.TransformResult> displayComponents = new ComponentTransformCache<>(256);
      private final ComponentTransformCache<NameProtectText.TransformResult> nameComponents = new ComponentTransformCache<>(256);
      private final ComponentTransformCache<NameProtectText.TransformResult> scoreboardComponents = new ComponentTransformCache<>(128);
      private static final long оы = Long.MIN_VALUE;
   }

   private static record TransformResult(Component value) {
   }
}

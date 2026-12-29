package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URI;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;

public final class ReallyWorldText {
   public static final int DEFAULT_MENU_SLOT = 49;
   private static final String FORMAT_CODES_REGEX = new String("§[0-9a-fk-orxA-FK-ORX]");
   private static final String ESCAPED_NEWLINE = new String("\\n");
   private static final String NEWLINE = new String("\n");
   private static final String WHITESPACE_REGEX = new String("\\s+");
   private static final String SPACE = new String(" ");
   private static final String NICKNAME_CASE_ERROR = new String("неверный регистр ника");
   private static final String AUTHORIZATION_SCHEME = new String("https");
   private static final String AUTHORIZATION_HOST = new String("captcha.reallyworld.me");
   private static final String AUTHORIZATION_PATH_REGEX = new String("/authorize/[a-fA-F0-9-]{36}");
   private static final String AUTHORIZATION_PATH_PREFIX = new String("/authorize/");
   private static final String PRICE_WORD = new String("цен");
   private static final String COST_WORD = new String("стоим");
   private static final String DAISY_WORD = new String("ромаш");
   private static final String ENGLISH_PRICE_WORD = new String("price");
   private static final String PRICE_NUMBER_REGEX = new String("\\d(?:[\\d\\s,_\\.]*\\d)?");
   private static final String NONDIGITS_REGEX = new String("[^0-9]");
   private static final String EXPECTED_PRICE_DIGITS = new String("149");
   private static final String PLAYER_NAME_REGEX = new String("[A-Za-z0-9_]{1,16}");
   private static final String COMMAND_WORD = new String("команд");
   private static final String REPEAT_WORD = new String("повторн");
   private static final String COOLDOWN_REGEX = new String("(?iu)подождите\\s+(\\d{1,4})\\s*сек");
   private static final String BALANCE_WHITESPACE_REGEX = new String("[\\s\\u202f]");
   private static final String GROUPED_INTEGER_REGEX = new String("[0-9]{1,3}(?:[,.][0-9]{3})+");
   private static final String GROUP_COMMA = new String(",");
   private static final String GROUP_DOT = new String(".");
   private static final long NO_BALANCE_MATCH = -1L;
   private static final String DOT_DECIMAL_REGEX = new String("(?:[0-9]+|[0-9]{1,3}(?:,[0-9]{3})+)(?:\\.[0-9]{1,2})?");
   private static final String DECIMAL_GROUP_COMMA = new String(",");
   private static final String COMMA_DECIMAL_REGEX = new String("[0-9]+,[0-9]{1,2}");
   private static final String LOGIN_PROMPT_REGEX = new String("(?<![a-z0-9/])/login\\s+пароль(?![а-яёa-z0-9])");
   private static final String INVALID_PASSWORD_WORDS = new String("неверный пароль");
   private static final String WRONG_PASSWORD_WORDS = new String("неправильный пароль");
   private static final String PASSWORD_INVALID_WORDS = new String("пароль невер");
   private static final long INVALID_BALANCE_FORMAT = -1L;
   private static final long INVALID_BALANCE_VALUE = -1L;
   private static final String PASSWORD_REJECTED_WORDS = new String("пароль не подош");
   private static final String INCORRECT_PASSWORD_ENGLISH = new String("incorrect password");
   private static final String WRONG_PASSWORD_ENGLISH = new String("wrong password");
   private static final String GRIEF_NUMBER_REGEX = new String("(?iu)гриф\\s*#\\s*(\\d{1,5})");
   private static final String AUTHORIZATION_LINK_REGEX = new String("https://captcha\\.reallyworld\\.me/authorize/[a-fA-F0-9-]{36}");
   private static final String WELCOME_MESSAGE_REGEX = new String("(?imu)^\\h*добро\\h+пожаловать\\h+на\\h+сервер\\h+reallyworld!\\h*(?:$|\\R)");
   private static final String BALANCE_MESSAGE_REGEX = new String("(?imu)^\\s*баланс\\s*»\\s*ваш баланс\\s*:\\s*([0-9][0-9\\s,.\\u202f]*)₪\\s*$");
   private static final Pattern GRIEF_NUMBER = Pattern.compile(GRIEF_NUMBER_REGEX);
   private static final Pattern AUTHORIZATION_LINK = Pattern.compile(AUTHORIZATION_LINK_REGEX);
   private static final Pattern WELCOME_MESSAGE = Pattern.compile(WELCOME_MESSAGE_REGEX);
   private static final Pattern BALANCE_MESSAGE = Pattern.compile(BALANCE_MESSAGE_REGEX);

   public static String stripFormatting(String text) {
      return text == null ? "" : text.replaceAll(FORMAT_CODES_REGEX, "").replace(' ', ' ');
   }

   public static boolean isWelcomeMessage(String text) {
      return WELCOME_MESSAGE.matcher(stripFormatting(text).replace(ESCAPED_NEWLINE, NEWLINE)).find();
   }

   private ReallyWorldText() {
   }

   public static boolean passedSlotBoundary(int value, int boundary) {
      return boundary == 79 ? value >= 79 : value > boundary;
   }

   public static boolean isPasswordError(String text) {
      String plain = stripFormatting(text).toLowerCase(Locale.ROOT);
      return plain.contains(INVALID_PASSWORD_WORDS)
         || plain.contains(WRONG_PASSWORD_WORDS)
         || plain.contains(PASSWORD_INVALID_WORDS)
         || plain.contains(PASSWORD_REJECTED_WORDS)
         || plain.contains(INCORRECT_PASSWORD_ENGLISH)
         || plain.contains(WRONG_PASSWORD_ENGLISH);
   }

   public static Optional<URI> findAuthorizationLink(String text) {
      Matcher matcher = AUTHORIZATION_LINK.matcher(stripFormatting(text));
      return matcher.find() ? validateAuthorizationUri(matcher.group()) : Optional.empty();
   }

   public static boolean isLoginPrompt(String text) {
      String plain = stripFormatting(text).toLowerCase(Locale.ROOT);
      return Pattern.compile(LOGIN_PROMPT_REGEX).matcher(plain).find();
   }

   public static boolean isNicknameCaseError(String text) {
      String plain = stripFormatting(text).toLowerCase(Locale.ROOT).replaceAll(WHITESPACE_REGEX, SPACE);
      return plain.contains(NICKNAME_CASE_ERROR);
   }

   public static int griefNumber(String text) {
      Matcher matcher = GRIEF_NUMBER.matcher(stripFormatting(text));
      if (!matcher.find()) {
         return -1;
      } else {
         int number = Integer.parseInt(matcher.group(1));
         return number > 0 ? number : -1;
      }
   }

   public static Optional<URI> findAuthorizationLink(Component component) {
      if (component == null) {
         return Optional.empty();
      } else {
         Optional clicked = component.visit(
            (var0x, var1x) -> var0x.getClickEvent() != null && var0x.getClickEvent().getAction() == net.minecraft.network.chat.ClickEvent.Action.OPEN_URL ? validateAuthorizationUri(var0x.getClickEvent().getValue()) : Optional.empty(), Style.EMPTY
         );
         return clicked.isPresent() ? clicked : findAuthorizationLink(component.getString());
      }
   }

   public static long parseBalance(String text) {
      Matcher matcher = BALANCE_MESSAGE.matcher(stripFormatting(text));
      if (!matcher.find()) {
         return -1L;
      } else {
         String number = matcher.group(1).replaceAll(BALANCE_WHITESPACE_REGEX, "");
         if (number.matches(GROUPED_INTEGER_REGEX)) {
            number = number.replace(GROUP_COMMA, "").replace(GROUP_DOT, "");
         } else if (number.matches(DOT_DECIMAL_REGEX)) {
            number = number.replace(DECIMAL_GROUP_COMMA, "");
         } else {
            if (!number.matches(COMMA_DECIMAL_REGEX)) {
               return -1L;
            }

            number = number.replace(',', '.');
         }

         try {
            return new BigDecimal(number).setScale(0, RoundingMode.DOWN).longValueExact();
         } catch (NumberFormatException | ArithmeticException var4) {
            return -1L;
         }
      }
   }

   public static boolean isRequestSentTo(String text, String playerName) {
      return playerName != null && playerName.matches(PLAYER_NAME_REGEX)
         ? Pattern.compile("(?iu)запрос\\s+отправлен\\s+игроку\\s+" + Pattern.quote(playerName) + "(?![a-z0-9_])").matcher(stripFormatting(text)).find()
         : false;
   }

   public static int menuActionSlot(int marker) {
      return marker == 79 ? 46 : 49;
   }

   public static int commandCooldownSeconds(String text) {
      String plain = stripFormatting(text).toLowerCase(Locale.ROOT);
      if (plain.contains(COMMAND_WORD) && plain.contains(REPEAT_WORD)) {
         Matcher matcher = Pattern.compile(COOLDOWN_REGEX).matcher(plain);
         return matcher.find() ? Integer.parseInt(matcher.group(1)) : -1;
      } else {
         return -1;
      }
   }

   public static boolean isGriefMenuPage(String text, int griefNumber) {
      if (griefNumber >= 1 && griefNumber <= 96) {
         int page = (griefNumber - 1) / 32 + 1;
         String plain = stripFormatting(text).toLowerCase(Locale.ROOT).replace('ё', 'е');
         return plain.contains("выбор мира грифа " + page + "/3");
      } else {
         return false;
      }
   }

   public static boolean hasExpectedPrice(List<String> lines) {
      for (String line : lines) {
         String plain = stripFormatting(line).toLowerCase(Locale.ROOT);
         if (plain.contains(PRICE_WORD) || plain.contains(COST_WORD) || plain.contains(DAISY_WORD) || plain.contains(ENGLISH_PRICE_WORD)) {
            Matcher matcher = Pattern.compile(PRICE_NUMBER_REGEX).matcher(plain);
            if (matcher.find() && matcher.group().replaceAll(NONDIGITS_REGEX, "").equals(EXPECTED_PRICE_DIGITS)) {
               return true;
            }
         }
      }

      return false;
   }

   public static Optional<URI> validateAuthorizationUri(String text) {
      try {
         URI uri = URI.create(text);
         if (AUTHORIZATION_SCHEME.equalsIgnoreCase(uri.getScheme())
            && AUTHORIZATION_HOST.equalsIgnoreCase(uri.getHost())
            && uri.getUserInfo() == null
            && uri.getPort() == -1
            && uri.getQuery() == null
            && uri.getFragment() == null
            && uri.getPath().matches(AUTHORIZATION_PATH_REGEX)) {
            UUID.fromString(uri.getPath().substring(AUTHORIZATION_PATH_PREFIX.length()));
            return Optional.of(uri);
         } else {
            return Optional.empty();
         }
      } catch (RuntimeException var21) {
         return Optional.empty();
      }
   }

   public static long remainingPositive(long target, long current) {
      return target > 0L && current >= 0L && target > current ? target - current : 0L;
   }
}

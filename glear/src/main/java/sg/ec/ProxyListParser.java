package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProxyListParser {
   private static final String COMMENT_PREFIX = new String("#");
   private static final String SCHEME_SEPARATOR = new String("://");
   private static final String SOCKS5_SCHEME = new String("socks5");
   private static final String HTTP_SCHEME = new String("http");
   private static final String USER_INFO_SEPARATOR = new String(":");
   private static final String ROOT_PATH = new String("/");
   private static final String PLAIN_SEPARATOR = new String(":");
   private static final String EMPTY_LIST_MESSAGE = new String("Список прокси пуст");
   private static final String LITERAL_PLUS = new String("+");
   private static final String ENCODED_PLUS = new String("%2B");

   private static String decodeUserInfo(String value) {
      return URLDecoder.decode(value.replace(LITERAL_PLUS, ENCODED_PLUS), StandardCharsets.UTF_8);
   }

   private ProxyListParser() {
   }

   public static List<BotProxySettings> parse(String text) {
      ArrayList proxies = new ArrayList();
      int lineNumber = 0;

      for (String line : text.lines().toList()) {
         lineNumber++;
         String trimmed = line.trim();
         if (!trimmed.isEmpty() && !trimmed.startsWith(COMMENT_PREFIX)) {
            try {
               if (trimmed.contains(SCHEME_SEPARATOR)) {
                  URI uri = URI.create(trimmed);
                  String scheme = uri.getScheme().toLowerCase(Locale.ROOT);

                  BotProxySettings.Type type = switch (scheme) {
                     case "socks5" -> BotProxySettings.Type.SOCKS5;
                     case "http" -> BotProxySettings.Type.HTTP;
                     default -> throw new IllegalArgumentException();
                  };
                  String[] userInfo = uri.getRawUserInfo() == null ? new String[]{"", ""} : uri.getRawUserInfo().split(USER_INFO_SEPARATOR, 2);
                  if (uri.getRawQuery() != null || uri.getRawFragment() != null || !uri.getPath().isEmpty() && !uri.getPath().equals(ROOT_PATH)) {
                     throw new IllegalArgumentException();
                  }

                  proxies.add(
                     new BotProxySettings(
                        type, uri.getHost(), uri.getPort(), decodeUserInfo(userInfo[0]), userInfo.length > 1 ? decodeUserInfo(userInfo[1]) : ""
                     )
                  );
               } else {
                  String[] parts = trimmed.split(PLAIN_SEPARATOR, 4);
                  if (parts.length != 2 && parts.length != 4) {
                     throw new IllegalArgumentException();
                  }

                  proxies.add(
                     new BotProxySettings(
                        BotProxySettings.Type.SOCKS5,
                        parts[0],
                        Integer.parseInt(parts[1]),
                        parts.length == 4 ? parts[2] : "",
                        parts.length == 4 ? parts[3] : ""
                     )
                  );
               }
            } catch (RuntimeException var10) {
               throw new IllegalArgumentException("Некорректный прокси в строке " + lineNumber);
            }
         }
      }

      if (proxies.isEmpty()) {
         throw new IllegalArgumentException(EMPTY_LIST_MESSAGE);
      } else {
         return List.copyOf(proxies);
      }
   }
}

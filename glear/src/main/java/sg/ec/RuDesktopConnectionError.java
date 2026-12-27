package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public enum RuDesktopConnectionError {
   NONE("Без ошибки", 0, ""),
   WAYLAND("Wayland", 18, "display_server_not_supported"),
   REJECTED("Подключение отклонено", 6, "desk_rt_rejected"),
   AUTH_FAILED("Ошибка авторизации", 3, "desk_rt_auth_failed"),
   ACL_DENIED("Доступ запрещён", 14, "desk_rt_acl_denied"),
   NO_CAPTURE_PERMISSIONS("Нет разрешения на захват экрана", 21, "desk_rt_no_capture_permissions"),
   INVALID_VERSION("Несовместимая версия", 5, "desk_rt_invalid_ver"),
   LOGON_DISABLED("Удалённый вход отключён", 7, "desk_rt_logon_disabled"),
   TWO_FACTOR_FAILED("Ошибка двухфакторной авторизации", 23, "desk_rt_two_factor_auth_failed"),
   TWO_FACTOR_UNSUPPORTED("Двухфакторная авторизация не поддерживается", 24, "desk_rt_two_factor_auth_not_supported"),
   RESTARTING("Удалённый клиент перезапускается", 13, "desk_rt_restarting"),
   USER_CLOSE("Сеанс завершён пользователем", 4, "desk_rt_user_close"),
   PROTOCOL_ERROR("Ошибка протокола", 25, "desk_rt_protocol_error"),
   INTERNAL_ERROR("Внутренняя ошибка", 26, "desk_rt_internal_error"),
   FREEZE("Freeze", -1, "freeze"),
   CRASH_ANYDESK("Краш аника", -2, "crash_anydesk");

   private final String ъЦ;
   private final int т6;
   private final String ъ4;

   private RuDesktopConnectionError(String var3, int var4, String var5) {
      this.ъЦ = var3;
      this.т6 = var4;
      this.ъ4 = var5;
   }

   public String дб() {
      return this.ъЦ;
   }

   public int вй() {
      return this.т6;
   }

   public String ду() {
      return this.ъ4;
   }

   public static RuDesktopConnectionError Л(String var0) {
      for (RuDesktopConnectionError var4 : values()) {
         if (var4.ъЦ.equals(var0)) {
            return var4;
         }
      }

      return NONE;
   }

   public static RuDesktopConnectionError method_432__C_7Y6FSnMI1Rph9MM5_r3ded0(String var0) {
      for (RuDesktopConnectionError var4 : values()) {
         if (var4.ъ4.equals(var0)) {
            return var4;
         }
      }

      return NONE;
   }
}

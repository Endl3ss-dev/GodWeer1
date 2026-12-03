package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public enum RustDeskConnectionError {
   NONE("Без ошибки", ""),
   WAYLAND("Wayland", "Wayland login screen is not supported"),
   NO_DISPLAYS("Нет дисплеев", "No displays"),
   REJECTED("Подключение запрещено", "Connection not allowed"),
   IP_BLOCKED("IP заблокирован", "Your ip is blocked by the peer"),
   OFFLINE("Не в сети", "Offline"),
   PASSWORD("Неверный пароль", "Wrong Password"),
   NO_PASSWORD("Нет доступа по паролю", "No Password Access"),
   TWO_FACTOR("Неверный код 2FA", "Wrong 2FA Code"),
   TOO_MANY_ATTEMPTS("Слишком много попыток", "Too many wrong attempts"),
   TRY_LATER("Повторите через минуту", "Please try 1 minute later"),
   DESKTOP_NOT_READY("Рабочий стол не готов", "Desktop session not ready"),
   DESKTOP_NOT_INITIALIZED("Рабочий стол не инициализирован", "Desktop env is not inited"),
   PRIVACY("Режим приватности", "Someone turns on privacy mode, exit"),
   WINDOW_CLOSED("Главное окно закрыто", "The main window is not open"),
   CUSTOM("Своя ошибка", ""),
   FREEZE("Freeze", "freeze");

   private final String ЕУ;
   private final String Еб;

   private RustDeskConnectionError(String var3, String var4) {
      this.ЕУ = var3;
      this.Еб = var4;
   }

   public String Нэ() {
      return this.ЕУ;
   }

   public String Нв() {
      return this.Еб;
   }

   public static RustDeskConnectionError ц(String var0) {
      for (RustDeskConnectionError var4 : values()) {
         if (var4.ЕУ.equals(var0)) {
            return var4;
         }
      }

      return NONE;
   }
}

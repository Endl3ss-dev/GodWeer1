package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class BackgroundClientOptions {
   public volatile boolean hideChat;
   public volatile boolean hideBossbar = true;
   public volatile boolean hideScoreboard;
   public volatile boolean hideTitles = true;
   public volatile boolean hideActionbar = true;
   public volatile boolean hideTab;
   public volatile boolean hideSounds = true;
   public volatile boolean hideParticles = true;
   public volatile boolean autoReconnect = true;
   public volatile boolean checkProxy = true;
   public volatile int reconnectDelaySeconds = 5;
   public volatile int reconnectAttempts = 5;
   public volatile String loginTriggers;
   public volatile String registerTriggers;
   private static final String DEFAULT_LOGIN_TRIGGERS = new String("/login;авторизуй;введите пароль;введи пароль");
   private static final String DEFAULT_REGISTER_TRIGGERS = new String("/register;зарегистрируй");
   private static final String FALLBACK_LOGIN_TRIGGER = new String("/login");
   private static final String FALLBACK_REGISTER_TRIGGER = new String("/register");

   public BackgroundClientOptions copy() {
      return (BackgroundClientOptions)AtomicJsonWriter.GSON.fromJson(AtomicJsonWriter.GSON.toJson(this), BackgroundClientOptions.class);
   }

   public BackgroundClientOptions() {
      this.loginTriggers = DEFAULT_LOGIN_TRIGGERS;
      this.registerTriggers = DEFAULT_REGISTER_TRIGGERS;
   }

   void normalize() {
      this.reconnectDelaySeconds = Math.clamp((long)this.reconnectDelaySeconds, 1, 300);
      this.reconnectAttempts = Math.clamp((long)this.reconnectAttempts, 1, 100);
      if (this.loginTriggers == null) {
         this.loginTriggers = FALLBACK_LOGIN_TRIGGER;
      }

      if (this.registerTriggers == null) {
         this.registerTriggers = FALLBACK_REGISTER_TRIGGER;
      }
   }
}

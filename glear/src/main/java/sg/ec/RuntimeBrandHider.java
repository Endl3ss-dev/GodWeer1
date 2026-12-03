package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.lang.System.Logger;
import java.lang.System.Logger.Level;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.lwjgl.glfw.GLFW;
import sg.mx.ChatComponentAccessor;

public final class RuntimeBrandHider {
   private static final String З2 = "0123456789";
   private static final int ЩР = Integer.valueOf(0);
   private static final Logger field_417__System_Logger_lj3qkx = System.getLogger(RuntimeBrandHider.class.getName());
   private final SecureRandom Н = new SecureRandom();
   private final UnhookFileManager field_417__M6SP9k0g4t7HFY2Q_tkyu7c = new UnhookFileManager();
   private final ClientWindowBranding field_417__TUlXgs5DGGuLKG0Y_nygiey = new ClientWindowBranding();
   private final Executor field_417__Executor_ynl5vv = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, ЕДХ);
      var1.setDaemon(true);
      return var1;
   });
   private final Set<Module> г = Collections.newSetFromMap(new IdentityHashMap<>());
   private final Map<Module, Integer> field_38 = new IdentityHashMap<>();
   private final Map<KeybindSetting, Integer> ю = new IdentityHashMap<>();
   private final Map<BooleanSetting, Integer> м = new IdentityHashMap<>();
   private final Map<SettingOption, Integer> ь = new IdentityHashMap<>();
   private List<KeybindMacro> Ы = List.of();
   private Map<String, Integer> и = Map.of();
   private boolean ЗЖ;
   private float Н弟;
   private volatile boolean ЗЭ;
   private volatile boolean ЗЙ;
   private volatile String З6;
   private KeyChord field_417__ALv3QpBJS5rZS67S_s0cc32;
   private final List<Component> 诶 = new ArrayList<>();
   private static final String ЕДп = new String("dimasik-unhook-restore");
   private static final String ЕДЫ = new String("Unable to register unhook shutdown restoration");
   private static final String ЕД诶 = new String("Failed to restore unhook files during shutdown");
   private static final String ЕДБ = new String("не назначена");
   private static final String ЕД西 = new String("Unhook visual hiding failed; the restore code remains available");
   private static final String ЕДК = new String("Failed to prepare unhook files");
   private static final String ЕД弟 = new String("Unable to show Unhook HUD recovery code");
   private static final long ЕДО = 20L;
   private static final String ЕДВ = new String("Unable to show Unhook chat recovery code");
   private static final String ЕДЬ = new String("Восстановление клиента...");
   private static final long ЕДУ = 10000L;
   private static final String ЕДб = new String("Не удалось восстановить файлы. Введи код восстановления ещё раз, чтобы повторить.");
   private static final long ЕДС = 10000L;
   private static final String ЕДд = new String("Unhook отключён. Клиент восстановлен.");
   private static final String ЕДИ = new String("0123456789");
   private static final String ЕД9 = new String("0123456789");
   private static final String ЕДк = new String("Failed to restore unhook files");
   private static final String ЕД3 = new String("Не удалось подготовить файлы для Unhook. Восстанавливаем клиент.");
   private static final long ЕД衣 = 10000L;
   private static final String ЕДХ = new String("dimasik-unhook-files");

   public synchronized String нЛ() {
      if (this.ЗЭ) {
         return this.З6;
      } else {
         ClientManagers var1 = DimasikClient.getInstance().getManagers();
         this.зЛ();

         for (Module var3 : var1.getModules()) {
            this.field_38.put(var3, var3.getKeyBinding().getKeyCode());
            if (var3.isEnabled()) {
               this.г.add(var3);
            }

            for (Setting var5 : var3.getMutableSettings()) {
               this.н(var5);
            }
         }

         this.Ы = new ArrayList<>(var1.getMacros());
         SoundpadController var11 = var1.getSoundpad();
         this.и = new LinkedHashMap<>(var11.copyBindings());
         this.ЗЖ = var11.isLocalMonitoringEnabled();
         this.Н弟 = var11.getLocalVolume();
         this.З6 = this.нн();
         this.ЗЭ = true;
         UnhookState.method_37(true);
         BaritoneClientControls.cancelAll();
         this.гЧ();

         for (Module var14 : this.г) {
            if (var14.isEnabled()) {
               var14.disable();
            }
         }

         for (Module var15 : var1.getModules()) {
            var15.getKeyBinding().setKeyCode(-1);
            this.н(var15);
         }

         var1.getMacros().clear();
         var11.applyConfig(Map.of(), this.ЗЖ, this.Н弟);
         var11.stop();

         try {
            this.field_417__TUlXgs5DGGuLKG0Y_nygiey.ц();
         } catch (RuntimeException var91) {
            field_417__System_Logger_lj3qkx.log(Level.WARNING, ЕД西, var91);
         } finally {
            this.гЧ();
         }

         this.field_417__Executor_ynl5vv.execute(this::гс);
         return this.З6;
      }
   }

   private void зЛ() {
      this.г.clear();
      this.诶.clear();
      this.field_38.clear();
      this.ю.clear();
      this.м.clear();
      this.ь.clear();
      this.Ы = List.of();
      this.и = Map.of();
   }

   private void н(Module var1) {
      for (Setting var3 : var1.getMutableSettings()) {
         if (var3 instanceof KeybindSetting var9) {
            var9.setValue(Integer.valueOf(-1));
         } else if (var3 instanceof BooleanSetting var8) {
            var8.getBinding().setKeyCode(-1);
         } else if (var3 instanceof ModeSetting var7) {
            for (SettingOption var11 : var7.getValue()) {
               var11.getBinding().setKeyCode(-1);
            }
         } else if (var3 instanceof MultiToggleSetting var4) {
            for (SettingOption var6 : var4.getValue()) {
               var6.getBinding().setKeyCode(-1);
            }
         }
      }
   }

   private synchronized void гЗ() {
      ClientManagers var1 = DimasikClient.getInstance().getManagers();
      this.field_38.forEach((var0, var1x) -> var0.getKeyBinding().setKeyCode(var1x));
      this.ю.forEach(Setting::setValue);
      this.м.forEach((var0, var1x) -> var0.getBinding().setKeyCode(var1x));
      this.ь.forEach((var0, var1x) -> var0.getBinding().setKeyCode(var1x));
      var1.getMacros().clear();
      var1.getMacros().addAll(this.Ы);
      var1.getSoundpad().applyConfig(this.и, this.ЗЖ, this.Н弟);
      this.гт();
      this.З6 = null;

      for (Module var3 : this.г) {
         if (!var3.isEnabled()) {
            var3.enable();
         }
      }

      this.зЛ();
      this.ЗЙ = false;
      this.ЗЭ = false;
      UnhookState.method_37(false);
      BaritoneClientControls.applySettings();
      this.field_417__TUlXgs5DGGuLKG0Y_nygiey.method_41a__void();
      ChatMessages.show(ЕДд);
   }

   public boolean нл() {
      return this.ЗЭ;
   }

   public boolean н(long var1, int var3, int var4) {
      if (this.ЗЭ && var3 == 1 && this.field_417__ALv3QpBJS5rZS67S_s0cc32 != null) {
         if (!this.field_417__ALv3QpBJS5rZS67S_s0cc32.matches(var4, var2 -> GLFW.glfwGetKey(var1, var2) == 1)) {
            return false;
         } else {
            this.гд();
            return true;
         }
      } else {
         return false;
      }
   }

   private void гЧ() {
      String var1 = this.З6;
      if (var1 != null && !var1.isBlank()) {
         Minecraft var2 = Minecraft.getInstance();
         if (!var2.isSameThread()) {
            var2.execute(this::гЧ);
         } else if (var2.gui != null && var2.gui.hud != null) {
            try {
               var2.gui.hud.setTimes(0, 240, 20);
               var2.gui.hud.setTitle(Component.literal("Код восстановления: " + var1));
               var2.gui.hud.setSubtitle(Component.literal("Код в чат или клавиша: " + this.Лд()));
               var2.gui.hud.setOverlayMessage(Component.literal("Unhook: " + var1), false);
            } catch (RuntimeException var8) {
               field_417__System_Logger_lj3qkx.log(Level.WARNING, ЕД弟, var8);
            }

            try {
               this.гт();
               ChatComponent var3 = var2.gui.hud.getChat();
               MutableComponent var4 = Component.literal("Код восстановления: " + var1 + ". Введи код в чат или нажми: " + this.Лд() + ".");
               var3.addClientSystemMessage(var4);
               if (var3 instanceof ChatComponentAccessor var5 && !var5.getMessages().isEmpty()) {
                  Component var6 = var5.getMessages().getFirst().content();
                  this.诶.add(var6);
                  CompletableFuture.delayedExecutor(20L, TimeUnit.SECONDS).execute(() -> var2.execute(() -> this.г(var6)));
               }
            } catch (RuntimeException var71) {
               field_417__System_Logger_lj3qkx.log(Level.WARNING, ЕДВ, var71);
            }
         }
      }
   }

   public RuntimeBrandHider() {
      this.field_417__Executor_ynl5vv.execute(UnhookFileManager::сЭ);

      try {
         Runtime.getRuntime().addShutdownHook(new Thread(this::гЬ, ЕДп));
      } catch (SecurityException | IllegalStateException var2) {
         field_417__System_Logger_lj3qkx.log(Level.WARNING, ЕДЫ, var2);
      }
   }

   public void гы() {
      if (this.ЗЭ) {
         this.field_417__TUlXgs5DGGuLKG0Y_nygiey.method_415__void();
      }
   }

   public String Лд() {
      return this.field_417__ALv3QpBJS5rZS67S_s0cc32 == null ? ЕДБ : this.field_417__ALv3QpBJS5rZS67S_s0cc32.getDisplayName();
   }

   public void гщ() {
      if (this.ЗЭ) {
         this.field_417__TUlXgs5DGGuLKG0Y_nygiey.method_423__void();
      }
   }

   private String нн() {
      StringBuilder var1 = new StringBuilder(4);

      for (int var2 = 0; var2 < 4; var2++) {
         var1.append(ЕДИ.charAt(this.Н.nextInt(ЕД9.length())));
      }

      return var1.toString();
   }

   public String ЛЗ() {
      return this.З6;
   }

   private void гт() {
      Minecraft var1 = Minecraft.getInstance();
      if (var1.gui != null
         && var1.gui.hud != null
         && var1.gui.hud.getChat() instanceof ChatComponentAccessor var2
         && !this.诶.isEmpty()
         && var2.getMessages().removeIf(var1x -> this.诶.stream().anyMatch(var1xxx -> var1xxx == var1x.content()))) {
         var2.invokeRefreshTrimmedMessages();
      }

      this.诶.clear();
   }

   private synchronized void г(Component var1) {
      if (this.诶.removeIf(var1xx -> var1xx == var1)) {
         Minecraft var2 = Minecraft.getInstance();
         if (var2.gui != null
            && var2.gui.hud != null
            && var2.gui.hud.getChat() instanceof ChatComponentAccessor var3
            && var3.getMessages().removeIf(var1xx -> var1xx.content() == var1)) {
            var3.invokeRefreshTrimmedMessages();
         }
      }
   }

   private synchronized void гЮ() {
      this.ЗЙ = false;
      ChatMessages.showTemporaryPrefixed(ЕДб, 10000L);
   }

   public synchronized void гд() {
      if (this.ЗЭ && !this.ЗЙ) {
         this.ЗЙ = true;
         ChatMessages.showTemporaryPrefixed(ЕДЬ, 10000L);
         this.field_417__Executor_ynl5vv.execute(() -> {
            try {
               this.field_417__M6SP9k0g4t7HFY2Q_tkyu7c.ж4();
            } catch (RuntimeException var2) {
               field_417__System_Logger_lj3qkx.log(Level.ERROR, ЕДк, var2);
               Minecraft.getInstance().execute(this::гЮ);
               return;
            }

            Minecraft.getInstance().execute(this::гЗ);
         });
      }
   }

   public synchronized boolean Е(String var1) {
      if (this.ЗЭ && var1 != null) {
         String var2 = var1.trim();
         if (this.З6 != null && this.З6.equalsIgnoreCase(var2)) {
            this.гд();
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void ч(String var1) {
      this.field_417__ALv3QpBJS5rZS67S_s0cc32 = KeyChord.parse(var1);
      ChatMessages.show("Аварийное восстановление: " + this.field_417__ALv3QpBJS5rZS67S_s0cc32.getDisplayName());
   }

   private void гЬ() {
      try {
         this.field_417__M6SP9k0g4t7HFY2Q_tkyu7c.ж4();
      } catch (RuntimeException var2) {
         field_417__System_Logger_lj3qkx.log(Level.WARNING, ЕД诶, var2);
      }
   }

   private void гс() {
      try {
         this.field_417__M6SP9k0g4t7HFY2Q_tkyu7c.н(() -> this.ЗЙ, DimasikClient.getInstance().getManagers().getCommands().getPrefix().toString());
      } catch (RuntimeException var2) {
         field_417__System_Logger_lj3qkx.log(Level.ERROR, ЕДК, var2);
         Minecraft.getInstance().execute(() -> {
            ChatMessages.showTemporaryPrefixed(ЕД3, 10000L);
            this.гд();
         });
      }
   }

   private void н(Setting<?> var1) {
      if (var1 instanceof KeybindSetting var7) {
         this.ю.put(var7, var7.getValue());
      } else if (var1 instanceof BooleanSetting var6) {
         this.м.put(var6, var6.getBinding().getKeyCode());
      } else if (var1 instanceof ModeSetting var5) {
         for (SettingOption var9 : var5.getValue()) {
            this.ь.put(var9, var9.getBinding().getKeyCode());
         }
      } else if (var1 instanceof MultiToggleSetting var2) {
         for (SettingOption var4 : var2.getValue()) {
            this.ь.put(var4, var4.getBinding().getKeyCode());
         }
      }
   }
}

package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import dimasik.script.api.Hook;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;

public final class BuiltinScriptHooks {
   private static final String REENTRANT_BEFORE_ATTACK = new String("player:before_attack");
   private static final String REENTRANT_BEFORE_USE_ITEM = new String("player:before_use_item");
   private final Set<String> activeHooks = new HashSet<>();
   private static final String REENTRANT_BEFORE_USE_BLOCK = new String("player:before_use_block");
   private static final String REENTRANT_BEFORE_BREAK_BLOCK = new String("player:before_break_block");
   private static final String BEFORE_TICK = new String("client:before_tick");
   private static final String AFTER_TICK = new String("client:after_tick");
   private static final String SCREEN_CHANGED = new String("client:screen_changed");
   private static final String KEY_INPUT = new String("input:key");
   private static final String MOUSE_INPUT = new String("input:mouse");
   private static final String WORLD_JOIN = new String("world:join");
   private static final String WORLD_LEAVE = new String("world:leave");
   private static final String OPEN_CLICKGUI = new String("gui:open_clickgui");
   private static final String GUI_SCENE = new String("gui:scene");
   private static final String GUI_MOUSE = new String("gui:mouse");
   private static final String GUI_SOUNDS = new String("gui:sounds");
   private static final String BEFORE_2D = new String("render:before_2d");
   private static final String AFTER_2D = new String("render:after_2d");
   private static final String BEFORE_3D = new String("render:before_3d");
   private static final String AFTER_3D = new String("render:after_3d");
   private static final String HUD_FRAME = new String("hud:frame");
   private static final String BEFORE_ATTACK = new String("player:before_attack");
   private static final String BEFORE_USE_ITEM = new String("player:before_use_item");
   private static final String BEFORE_USE_BLOCK = new String("player:before_use_block");
   private static final String BEFORE_BREAK_BLOCK = new String("player:before_break_block");
   public static final Set<String> REENTRANT_CANCEL_HOOKS = Set.of(
      REENTRANT_BEFORE_ATTACK, REENTRANT_BEFORE_USE_ITEM, REENTRANT_BEFORE_USE_BLOCK, REENTRANT_BEFORE_BREAK_BLOCK
   );
   public static final Set<String> KNOWN_HOOKS = Set.of(
      BEFORE_TICK,
      AFTER_TICK,
      SCREEN_CHANGED,
      KEY_INPUT,
      MOUSE_INPUT,
      WORLD_JOIN,
      WORLD_LEAVE,
      OPEN_CLICKGUI,
      GUI_SCENE,
      GUI_MOUSE,
      GUI_SOUNDS,
      BEFORE_2D,
      AFTER_2D,
      BEFORE_3D,
      AFTER_3D,
      HUD_FRAME,
      BEFORE_ATTACK,
      BEFORE_USE_ITEM,
      BEFORE_USE_BLOCK,
      BEFORE_BREAK_BLOCK
   );

   public Hook dispatch(String name, Object[] arguments, Consumer<Hook> callback) {
      if (!KNOWN_HOOKS.contains(name)) {
         throw new IllegalArgumentException("Unknown built-in hook: " + name);
      } else {
         Hook hook = new Hook(Arrays.asList(arguments));
         if (!this.activeHooks.add(name)) {
            if (REENTRANT_CANCEL_HOOKS.contains(name)) {
               hook.cancel();
            }

            return hook;
         } else {
            Hook var5;
            try {
               callback.accept(hook);
               var5 = hook;
            } finally {
               this.activeHooks.remove(name);
            }

            return var5;
         }
      }
   }
}

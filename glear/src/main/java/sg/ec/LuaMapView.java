package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaUserdata;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.ThreeArgFunction;
import org.luaj.vm2.lib.TwoArgFunction;
import org.luaj.vm2.lib.jse.CoerceJavaToLua;
import org.luaj.vm2.lib.jse.CoerceLuaToJava;
public final class LuaMapView extends LuaUserdata {
   private final LuaValue delegate;
   private final LuaTable methods = new LuaTable();
   private final Map<LuaValue, String> stringKeys = new HashMap<>();
   private static final String хьХ = new String("get");
   private static final String хь1 = new String("getOrDefault");
   private static final String хьн = new String("put");

   private String key(LuaValue key) {
      String text = this.stringKeys.get(key);
      if (text == null) {
         text = key.tojstring();
         if (this.stringKeys.size() >= 2048) {
            this.stringKeys.clear();
         }

         this.stringKeys.put(key, text);
      }

      return text;
   }

   static LuaValue of(Map<?, ?> map) {
      return new LuaMapView(map);
   }

   public void set(LuaValue key, LuaValue value) {
      this.delegate.set(key, value);
   }

   public LuaValue get(LuaValue key) {
      LuaValue method = this.methods.rawget(key);
      return method.isnil() ? this.delegate.get(key) : method;
   }

   private LuaMapView(final Map<?, ?> map) {
      super(map);
      this.delegate = CoerceJavaToLua.coerce(map);
      this.methods
         .set(
            хьХ,
            new TwoArgFunction() {
               private static final String ЗяО = new String("get");

               {
                  Objects.requireNonNull(LuaMapView.this);
               }

               public LuaValue call(LuaValue var1x, LuaValue var2x) {
                  return var1x.touserdata() == map && var2x.type() == 4
                     ? CoerceJavaToLua.coerce(map.get(LuaMapView.this.key(var2x)))
                     : LuaMapView.this.delegate.get(ЗяО).call(var1x, var2x);
               }
            }
         );
      this.methods.set(хь1, new ThreeArgFunction() {
         private static final String НН7 = new String("getOrDefault");

         {
            Objects.requireNonNull(LuaMapView.this);
         }

         public LuaValue call(LuaValue var1x, LuaValue var2x, LuaValue var3) {
            if (var1x.touserdata() == map && var2x.type() == 4) {
               String var4 = LuaMapView.this.key(var2x);
               Object var5 = map.get(var4);
               if (var5 == null && !map.containsKey(var4)) {
                  var5 = CoerceLuaToJava.coerce(var3, Object.class);
               }

               return CoerceJavaToLua.coerce(var5);
            } else {
               return LuaMapView.this.delegate.get(НН7).call(var1x, var2x, var3);
            }
         }
      });
      this.methods
         .set(
            хьн,
            new ThreeArgFunction() {
               private static final String хЩ衣 = new String("put");

               {
                  Objects.requireNonNull(LuaMapView.this);
               }

               public LuaValue call(LuaValue var1x, LuaValue var2x, LuaValue var3) {
                  return var1x.touserdata() == map && var2x.type() == 4
                     ? CoerceJavaToLua.coerce(((Map)map).put(LuaMapView.this.key(var2x), CoerceLuaToJava.coerce(var3, Object.class)))
                     : LuaMapView.this.delegate.get(хЩ衣).call(var1x, var2x, var3);
               }
            }
         );
   }
}

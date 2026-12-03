package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.function.Consumer;
import org.luaj.vm2.LuaFunction;
import org.luaj.vm2.lib.jse.CoerceJavaToLua;

public class LuaParticleCallback implements Consumer<ScriptParticle> {
   private final LuaFunction callback;

   public LuaParticleCallback(LuaFunction callback) {
      this.callback = callback;
   }

   public void accept(ScriptParticle particle) {
      try {
         this.callback.call(CoerceJavaToLua.coerce(particle));
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }
}

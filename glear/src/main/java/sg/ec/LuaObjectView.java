package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleUnaryOperator;
import java.util.function.Function;
import net.minecraft.client.player.AbstractClientPlayer;
import org.luaj.vm2.LuaError;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaUserdata;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;
import org.luaj.vm2.lib.ThreeArgFunction;
import org.luaj.vm2.lib.TwoArgFunction;
import org.luaj.vm2.lib.VarArgFunction;
import org.luaj.vm2.lib.jse.CoerceJavaToLua;
public final class LuaObjectView extends LuaUserdata {
   private final LuaValue delegate;
   private final LuaTable methods = new LuaTable();
   private final Map<LuaValue, LuaValue> cachedFunctions = new HashMap<>();
   private static final String Нтэ = new String("get");
   private static final String Нт2 = new String("get");
   private static final String Нт6 = new String("sin");
   private static final String Нт8 = new String("cos");
   private static final String Нтю = new String("floor");
   private static final String Нтм = new String("abs");
   private static final String Нть = new String("ceil");
   private static final String Нти = new String("round");
   private static final String Нте = new String("pow");
   private static final String НтМ = new String("clamp");
   private static final String Нтч = new String("lerp");
   private static final String Нтп = new String("easeInOutBack");
   private static final String НтЫ = new String("easeInSine");
   private static final String Нт诶 = new String("easeOutSine");
   private static final String НтБ = new String("easeInOutSine");
   private static final String Нт西 = new String("easeInQuad");
   private static final String НтК = new String("easeOutQuad");
   private static final String Нт弟 = new String("easeInOutQuad");
   private static final String НтО = new String("easeInCubic");
   private static final String НтВ = new String("easeOutCubic");
   private static final String НтЬ = new String("easeInOutCubic");
   private static final String НтУ = new String("easeInQuart");
   private static final String Нтб = new String("easeOutQuart");
   private static final String НтС = new String("easeInOutQuart");
   private static final String Нтд = new String("easeInQuint");
   private static final String НтИ = new String("easeOutQuint");
   private static final String Нт9 = new String("easeInOutQuint");
   private static final String Нтк = new String("easeInExpo");
   private static final String Нт3 = new String("easeOutExpo");
   private static final String Нт衣 = new String("easeInOutExpo");
   private static final String НтХ = new String("easeInCirc");
   private static final String Нт1 = new String("easeOutCirc");
   private static final String Нтн = new String("easeInOutCirc");
   private static final String Нт_ = new String("easeInBack");
   private static final String Нт0 = new String("easeOutBack");
   private static final String Нту = new String("easeInElastic");
   private static final String НтI = new String("easeOutElastic");
   private static final String Нты = new String("easeInOutElastic");
   private static final String Нтш = new String("easeOutBounce");
   private static final String Нтц = new String("easeInBounce");
   private static final String НАЕ = new String("easeInOutBounce");
   private static final String НАЗ = new String("cubicEase");
   private static final String НАН = new String("getHealth");
   private static final String НАЩ = new String("isSneaking");
   private static final String НАа = new String("isOnGround");
   private static final String НАс = new String("isSwimming");
   private static final String НАх = new String("isClimbing");
   private static final String НА必 = new String("isCrawling");
   private static final String НАП = new String("isSubmergedInWater");
   private static final String НАф = new String("isTouchingWater");
   private static final String НАл = new String("isUsingSpyglass");
   private static final String НАД = new String("isUsingRiptide");
   private static final String НАШ = new String("getX");
   private static final String НАР = new String("getY");
   private static final String НАз = new String("getZ");
   private static final String НАр = new String("getXSpeed");
   private static final String НАГ = new String("getYSpeed");
   private static final String НАт = new String("getZSpeed");
   private static final String НАА = new String("getSpeed");
   private static final String НАг = new String("isUsingItem");
   private static final String НАЖ = new String("getYaw");
   private static final String НАЭ = new String("getPitch");
   private static final String НАЙ = new String("getMainItem");
   private static final String НАФ = new String("getOffhandItem");
   private static final String НАЮ = new String("getActiveHand");
   private static final String НАъ = new String("getAge");
   private static final String НАЛ = new String("getSwingCount");

   public LuaValue get(LuaValue key) {
      LuaValue cached = this.methods.rawget(key);
      if (!cached.isnil()) {
         return cached;
      } else {
         cached = this.cachedFunctions.get(key);
         if (cached != null) {
            return cached;
         } else {
            LuaValue resolved = this.delegate.get(key);
            if (resolved.isfunction()) {
               if (this.cachedFunctions.size() >= 256) {
                  this.cachedFunctions.clear();
               }

               this.cachedFunctions.put(key, resolved);
            }

            return resolved;
         }
      }
   }

   static LuaValue of(Object instance) {
      return new LuaObjectView(instance);
   }

   public void set(LuaValue key, LuaValue value) {
      this.delegate.set(key, value);
      this.cachedFunctions.remove(key);
   }

   private void player(String name, final Function<AbstractClientPlayer, Object> query) {
      final LuaValue fallback = this.delegate.get(name);
      this.methods.set(name, new TwoArgFunction() {
         {
            Objects.requireNonNull(LuaObjectView.this);
         }

         public LuaValue call(LuaValue var1, LuaValue var2x) {
            if (var1.touserdata() == LuaObjectView.this.m_instance && var2x.isuserdata(AbstractClientPlayer.class)) {
               try {
                  return CoerceJavaToLua.coerce(query.apply((AbstractClientPlayer)var2x.touserdata()));
               } catch (RuntimeException var4) {
                  throw new LuaError(var4);
               }
            } else {
               return fallback.call(var1, var2x);
            }
         }
      });
   }

   private LuaObjectView(Object instance) {
      super(instance);
      this.delegate = CoerceJavaToLua.coerce(instance);
      if (instance instanceof ScriptItemRegistry var2) {
         final LuaValue var3 = this.delegate.get(Нтэ);
         final HashMap var4 = new HashMap();
         this.methods.set(Нт2, new TwoArgFunction() {
            {
               Objects.requireNonNull(LuaObjectView.this);
            }

            public LuaValue call(LuaValue var1, LuaValue var2x) {
               if (var1.touserdata() == LuaObjectView.this.m_instance && var2x.type() == 4) {
                  LuaValue var3x = (LuaValue)var4.get(var2x);
                  if (var3x != null) {
                     return var3x;
                  } else {
                     try {
                        var3x = CoerceJavaToLua.coerce(var2.get(var2x.tojstring()));
                     } catch (RuntimeException var5) {
                        throw new LuaError(var5);
                     }

                     if (var4.size() >= 2048) {
                        var4.clear();
                     }

                     var4.put(var2x, var3x);
                     return var3x;
                  }
               } else {
                  return var3.call(var1, var2x);
               }
            }
         });
      }

      if (instance instanceof ScriptMath var5) {
         this.unary(Нт6, var5::sin);
         this.unary(Нт8, var5::cos);
         this.unary(Нтю, var5::вв);
         this.unary(Нтм, var5::abs);
         this.unary(Нть, var5::в6);
         this.unary(Нти, var5::вб);
         this.binary(Нте, var5::pow);
         this.ternary(НтМ, var5::clamp);
         this.ternary(Нтч, var5::lerp);
      }

      if (instance instanceof ScriptEasings var6) {
         this.unary(Нтп, var6::easeInOutBack);
         this.unary(НтЫ, var6::easeInSine);
         this.unary(Нт诶, var6::Г);
         this.unary(НтБ, var6::easeInOutSine);
         this.unary(Нт西, var6::о);
         this.unary(НтК, var6::I);
         this.unary(Нт弟, var6::method_32);
         this.unary(НтО, var6::Е);
         this.unary(НтВ, var6::О);
         this.unary(НтЬ, var6::я);
         this.unary(НтУ, var6::easeInQuart);
         this.unary(Нтб, var6::easeOutQuart);
         this.unary(НтС, var6::и);
         this.unary(Нтд, var6::ф);
         this.unary(НтИ, var6::ц);
         this.unary(Нт9, var6::Я);
         this.unary(Нтк, var6::诶);
         this.unary(Нт3, var6::Э);
         this.unary(Нт衣, var6::easeInOutExpo);
         this.unary(НтХ, var6::Щ);
         this.unary(Нт1, var6::Ю);
         this.unary(Нтн, var6::ч);
         this.unary(Нт_, var6::easeInBack);
         this.unary(Нт0, var6::easeOutBack);
         this.unary(Нту, var6::т);
         this.unary(НтI, var6::ш);
         this.unary(Нты, var6::必);
         this.unary(Нтш, var6::М);
         this.unary(Нтц, var6::Ц);
         this.unary(НАЕ, var6::ы);
         this.unary(НАЗ, var6::cubicEase);
      }

      if (instance instanceof ScriptPlayerQueries var7) {
         this.player(НАН, var7::method_42f__double);
         this.player(НАЩ, var7::isSneaking);
         this.player(НАа, var7::isOnGround);
         this.player(НАс, var7::isSwimming);
         this.player(НАх, var7::isClimbing);
         this.player(НА必, var7::isCrawling);
         this.player(НАП, var7::method_43c__boolean);
         this.player(НАф, var7::isTouchingWater);
         this.player(НАл, var7::method_414__boolean);
         this.player(НАД, var7::isUsingRiptide);
         this.player(НАШ, var7::method_433__double);
         this.player(НАР, var7::method_41d__double);
         this.player(НАз, var7::method_43b__double);
         this.player(НАр, var7::method_41e__double);
         this.player(НАГ, var7::getYSpeed);
         this.player(НАт, var7::method_32__double);
         this.player(НАА, var7::getSpeed);
         this.player(НАг, var7::isUsingItem);
         this.player(НАЖ, var7::getYaw);
         this.player(НАЭ, var7::getPitch);
         this.player(НАЙ, var7::getMainItem);
         this.player(НАФ, var7::getOffhandItem);
         this.player(НАЮ, var7::getActiveHand);
         this.player(НАъ, var7::getAge);
         this.player(НАЛ, var7::getSwingCount);
      }
   }

   private void unary(String var1, final DoubleUnaryOperator var2) {
      final LuaValue var3 = this.delegate.get(var1);
      this.methods
         .set(
            var1,
            new TwoArgFunction() {
               {
                  Objects.requireNonNull(LuaObjectView.this);
               }

               public LuaValue call(LuaValue var1, LuaValue var2x) {
                  return (LuaValue)(var1.touserdata() == LuaObjectView.this.m_instance && var2x.isnumber()
                     ? valueOf(var2.applyAsDouble(var2x.todouble()))
                     : var3.call(var1, var2x));
               }
            }
         );
   }

   private void binary(String var1, final DoubleBinaryOperator var2) {
      final LuaValue var3 = this.delegate.get(var1);
      this.methods
         .set(
            var1,
            new ThreeArgFunction() {
               {
                  Objects.requireNonNull(LuaObjectView.this);
               }

               public LuaValue call(LuaValue var1, LuaValue var2x, LuaValue var3x) {
                  return (LuaValue)(var1.touserdata() == LuaObjectView.this.m_instance && var2x.isnumber() && var3x.isnumber()
                     ? valueOf(var2.applyAsDouble(var2x.todouble(), var3x.todouble()))
                     : var3.call(var1, var2x, var3x));
               }
            }
         );
   }

   private void ternary(String var1, final LuaObjectView.NumberReader var2) {
      final LuaValue var3 = this.delegate.get(var1);
      this.methods
         .set(
            var1,
            new VarArgFunction() {
               {
                  Objects.requireNonNull(LuaObjectView.this);
               }

               public Varargs invoke(Varargs var1) {
                  if (var1.arg1().touserdata() == LuaObjectView.this.m_instance
                     && var1.narg() == 4
                     && var1.arg(2).isnumber()
                     && var1.arg(3).isnumber()
                     && var1.arg(4).isnumber()) {
                     try {
                        return valueOf(var2.ю(var1.arg(2).todouble(), var1.arg(3).todouble(), var1.arg(4).todouble()));
                     } catch (RuntimeException var3x) {
                        throw new LuaError(var3x);
                     }
                  } else {
                     return var3.invoke(var1);
                  }
               }
            }
         );
   }

   private interface NumberReader {
      double ю(double var1, double var3, double var5);
   }
}

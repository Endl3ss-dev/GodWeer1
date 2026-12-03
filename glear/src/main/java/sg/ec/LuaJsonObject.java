package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

public class LuaJsonObject {
   private final JsonObject value;

   public LuaJsonObject(JsonObject value) {
      this.value = value;
   }

   @ScriptMemberName
   public LuaJsonObject method_36(String key) {
      JsonElement child = this.value.get(key);
      return child != null && child.isJsonObject() ? new LuaJsonObject(child.getAsJsonObject()) : null;
   }

   @ScriptMemberName
   public Object Я(String key) {
      JsonElement element = this.value.get(key);
      if (element != null && !element.isJsonNull()) {
         if (element.isJsonPrimitive()) {
            JsonPrimitive primitive = element.getAsJsonPrimitive();
            if (primitive.isBoolean()) {
               return primitive.getAsBoolean();
            }

            if (primitive.isNumber()) {
               Number number = primitive.getAsNumber();
               double value = number.doubleValue();
               if (value == (double)((int)value)) {
                  return (int)value;
               }

               if (value == (double)((long)value)) {
                  return (long)value;
               }

               return value;
            }

            if (primitive.isString()) {
               return primitive.getAsString();
            }
         }

         return null;
      } else {
         return null;
      }
   }
}

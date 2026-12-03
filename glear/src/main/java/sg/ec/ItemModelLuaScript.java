package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.client.gui.components.toasts.SystemToast.SystemToastId;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import org.luaj.vm2.Globals;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.jse.CoerceJavaToLua;

public class ItemModelLuaScript {
   private static final String Нрщ = new String("M");
   private final Globals globals;
   private final LuaValue chunk;
   private boolean enabled = true;
   private final ScriptMath math = new ScriptMath();
   private final ScriptItemQueries items = new ScriptItemQueries();
   private final ScriptItemRegistry itemRegistry = new ScriptItemRegistry();
   private final ScriptItemTags tags = new ScriptItemTags();
   private final ScriptPlayerQueries playerQueries = new ScriptPlayerQueries();
   private final ScriptEasings easings = new ScriptEasings();
   private final ScriptKeyBindings keyBindings = new ScriptKeyBindings();
   private static final String Нр7 = new String("I");
   private static final String Нрl = new String("Items");
   private static final String Нро = new String("Tags");
   private static final String НрЪ = new String("P");
   private static final String Нрй = new String("Easings");
   private static final String НрЯ = new String("KeyBindManager");
   private static final String НрЦ = new String("registry");
   private static final String Нр4 = new String("animator");
   private static final String Нря = new String("debugger");
   private static final String Нр5 = new String("data");
   private static final String Нрэ = new String("HMI Lua Runtime error!");
   private static ItemModelScriptContext context = new ItemModelScriptContext(
      false,
      0.0F,
      Minecraft.getInstance().player,
      InteractionHand.MAIN_HAND,
      false,
      HoldMyItemsClient.deltaTime,
      0.0F,
      0.0F,
      0.0F,
      false,
      false,
      false,
      false,
      false,
      false,
      ItemStack.EMPTY
   );

   public ItemModelLuaScript(String source) throws IOException {
      this.globals = LuaRuntimeGlobals.getInstance().globals;
      this.globals.set(Нрщ, LuaObjectView.of(this.math));
      this.globals.set(Нр7, LuaObjectView.of(this.items));
      this.globals.set(Нрl, LuaObjectView.of(this.itemRegistry));
      this.globals.set(Нро, LuaObjectView.of(this.tags));
      this.globals.set(НрЪ, LuaObjectView.of(this.playerQueries));
      this.globals.set(Нрй, LuaObjectView.of(this.easings));
      this.globals.set(НрЯ, LuaObjectView.of(this.keyBindings));
      this.globals.set(НрЦ, LuaMapView.of(ItemScriptRegistry.registry));
      this.globals.set(Нр4, CoerceJavaToLua.coerce(ItemScriptRegistry.animator));
      this.globals.set(Нря, CoerceJavaToLua.coerce(ItemScriptRegistry.debugger));
      this.globals.set(Нр5, CoerceJavaToLua.coerce(context));
      this.chunk = this.globals.load(source);
   }

   public void execute(ItemModelScriptContext data, ItemStack item, AbstractClientPlayer player, ScriptQuadAnimator animator) {
      if (this.enabled) {
         context.copyFrom(data);

         try {
            this.chunk.call();
         } catch (Exception var6) {
            System.err.println("HMI Lua Runtime error! " + var6.getMessage());
            SystemToast.addOrUpdate(
               Minecraft.getInstance().gui.toastManager(), SystemToastId.PACK_LOAD_FAILURE, Component.literal(Нрэ), Component.literal(var6.getMessage())
            );
            this.enabled = false;
         }
      }
   }
}

package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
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

public class ItemLuaScript {
   private static final String ЩбЩ = new String("M");
   private final Globals globals;
   private final LuaValue chunk;
   private boolean enabled = true;
   private static final String Щба = new String("I");
   private final ScriptMath math = new ScriptMath();
   private final ScriptItemQueries items = new ScriptItemQueries();
   private final ScriptIdentifierFactory identifiers = new ScriptIdentifierFactory();
   private final ScriptItemRegistry itemRegistry = new ScriptItemRegistry();
   private final ScriptItemTags tags = new ScriptItemTags();
   private final ScriptPlayerQueries playerQueries = new ScriptPlayerQueries();
   private final ScriptEasings easings = new ScriptEasings();
   private final ScriptKeyBindings keyBindings = new ScriptKeyBindings();
   private final ScriptSoundPlayer sounds = new ScriptSoundPlayer();
   private final ScriptCameraControls camera = new ScriptCameraControls();
   private final ScriptParticleFactory particleManager = new ScriptParticleFactory();
   private static final String Щбс = new String("Texture");
   private static final String Щбх = new String("Items");
   private static final String Щб必 = new String("Tags");
   private static final String ЩбП = new String("P");
   private static final String Щбф = new String("Easings");
   private static final String Щбл = new String("KeyBindManager");
   private static final String ЩбД = new String("S");
   private static final String ЩбШ = new String("C");
   private static final String ЩбР = new String("particleManager");
   private static final String Щбз = new String("swingSpeed");
   private static final String Щбр = new String("registry");
   private static final String ЩбГ = new String("renderAsBlock");
   private static final String Щбт = new String("translateItem");
   private static final String ЩбА = new String("itemSwingSpeed");
   private static final String Щбг = new String("animator");
   private static final String ЩбЖ = new String("renderAsBlock");
   private static final String ЩбЭ = new String("translateItem");
   private static final String ЩбЙ = new String("itemSwingSpeed");
   private static final String ЩбФ = new String("useDuration");
   private static final String ЩбЮ = new String("usingItem");
   private static final String Щбъ = new String("debugger");
   private static final String ЩбЛ = new String("applyBlockRotation");
   private static final String ЩбO = new String("context");
   private static final String ЩбТ = new String("HMI Lua Runtime error!");
   public static int swingSpeed = 9;
   private static final ItemScriptContext context = new ItemScriptContext();

   public ItemLuaScript(String source) throws IOException {
      this.globals = LuaRuntimeGlobals.getInstance().globals;
      this.globals.set(ЩбЩ, LuaObjectView.of(this.math));
      this.globals.set(Щба, LuaObjectView.of(this.items));
      this.globals.set(Щбс, LuaObjectView.of(this.identifiers));
      this.globals.set(Щбх, LuaObjectView.of(this.itemRegistry));
      this.globals.set(Щб必, LuaObjectView.of(this.tags));
      this.globals.set(ЩбП, LuaObjectView.of(this.playerQueries));
      this.globals.set(Щбф, LuaObjectView.of(this.easings));
      this.globals.set(Щбл, LuaObjectView.of(this.keyBindings));
      this.globals.set(ЩбД, LuaObjectView.of(this.sounds));
      this.globals.set(ЩбШ, LuaObjectView.of(this.camera));
      this.globals.set(ЩбР, LuaObjectView.of(this.particleManager));
      this.globals.set(Щбз, LuaValue.valueOf(swingSpeed));
      this.globals.set(Щбр, LuaMapView.of(ItemScriptRegistry.registry));
      this.globals.set(ЩбГ, LuaMapView.of(ItemScriptRegistry.renderAsBlock));
      this.globals.set(Щбт, LuaMapView.of(ItemScriptRegistry.translateItem));
      this.globals.set(ЩбА, LuaMapView.of(ItemScriptRegistry.itemSwingSpeed));
      this.globals.set(Щбг, CoerceJavaToLua.coerce(ItemScriptRegistry.animator));
      this.globals.set(ЩбЖ, LuaMapView.of(ItemScriptRegistry.renderAsBlock));
      this.globals.set(ЩбЭ, LuaMapView.of(ItemScriptRegistry.translateItem));
      this.globals.set(ЩбЙ, LuaMapView.of(ItemScriptRegistry.itemSwingSpeed));
      this.globals.set(ЩбФ, LuaMapView.of(ItemScriptRegistry.useDuration));
      this.globals.set(ЩбЮ, LuaMapView.of(ItemScriptRegistry.usingItem));
      this.globals.set(Щбъ, CoerceJavaToLua.coerce(ItemScriptRegistry.debugger));
      this.globals.set(ЩбЛ, LuaMapView.of(ItemScriptRegistry.applyBlockRotation));
      this.globals.set(ЩбO, CoerceJavaToLua.coerce(context));
      this.chunk = this.globals.load(source);
   }

   public void execute(
      PoseStack matrices,
      boolean rightHand,
      HashMap<String, Object> registry,
      float swingProgress,
      ItemStack item,
      AbstractClientPlayer player,
      InteractionHand hand,
      boolean mainHand,
      float deltaTime,
      float equipProgress,
      float mainHandSwingProgress,
      float offHandSwingProgress,
      boolean mainHandSwitchEvent,
      boolean offHandSwitchEvent,
      boolean swingMHand,
      boolean swingOHand,
      boolean interact,
      boolean blockBreaking,
      List<ScriptParticle> particles
   ) {
      if (this.enabled) {
         context.update(
            matrices,
            rightHand,
            swingProgress,
            item,
            player,
            hand,
            mainHand,
            deltaTime,
            equipProgress,
            mainHandSwingProgress,
            offHandSwingProgress,
            mainHandSwitchEvent,
            offHandSwitchEvent,
            swingMHand,
            swingOHand,
            interact,
            blockBreaking,
            particles
         );

         try {
            this.chunk.invoke();
         } catch (Exception var21) {
            System.err.println("HMI Lua Runtime error! " + var21.getMessage());
            SystemToast.addOrUpdate(
               Minecraft.getInstance().gui.toastManager(), SystemToastId.PACK_LOAD_FAILURE, Component.literal(ЩбТ), Component.literal(var21.getMessage())
            );
            this.enabled = false;
         }
      }
   }
}

package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.minecraft.world.item.ItemStack;

public class ItemScriptRegistry {
   public static HashMap<String, Boolean> renderAsBlock = new HashMap<>();
   public static HashMap<String, Boolean> translateItem = new HashMap<>();
   public static HashMap<String, Boolean> applyBlockRotation = new HashMap<>();
   public static HashMap<String, Integer> itemSwingSpeed = new HashMap<>();
   public static HashMap<String, Object> useDuration = new HashMap<>();
   public static HashMap<String, Boolean> usingItem = new HashMap<>();
   public static final HashMap<String, Object> registry = new HashMap<>();
   public static final List<ScriptParticle> particles = new ArrayList<>();
   public static final ScriptQuadAnimator animator = new ScriptQuadAnimator();
   public static final ScriptOutputBuffer debugger = new ScriptOutputBuffer();
   public static ItemStack mainHandItem = ItemStack.EMPTY;
   public static ItemStack offHandItem = ItemStack.EMPTY;
   public static ItemStack field_429__ItemStack_1batz4a = ItemStack.EMPTY;
}

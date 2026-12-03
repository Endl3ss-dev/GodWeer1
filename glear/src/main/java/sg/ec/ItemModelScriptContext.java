package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;

public class ItemModelScriptContext {
   @ScriptMemberName("bl")
   public boolean rightHand;
   @ScriptMemberName("swingProgress")
   public float swingProgress;
   @ScriptMemberName("item")
   public ItemStack item;
   @ScriptMemberName("player")
   public AbstractClientPlayer player;
   @ScriptMemberName("hand")
   public InteractionHand hand;
   @ScriptMemberName("mainHand")
   public boolean mainHand;
   @ScriptMemberName("deltaTime")
   public float deltaTime;
   @ScriptMemberName("equipProgress")
   public float equipProgress;
   @ScriptMemberName("mainHandSwingProgress")
   public float mainHandSwingProgress;
   @ScriptMemberName("offHandSwingProgress")
   public float offHandSwingProgress;
   @ScriptMemberName("mainHandSwitchEvent")
   public boolean mainHandSwitchEvent;
   @ScriptMemberName("offHandSwitchEvent")
   public boolean offHandSwitchEvent;
   @ScriptMemberName("swingMHand")
   public boolean swingMHand;
   @ScriptMemberName("swingOHand")
   public boolean swingOHand;
   @ScriptMemberName("interact")
   public boolean interact;
   @ScriptMemberName("blockBreaking")
   public boolean blockBreaking;

   public void copyFrom(ItemModelScriptContext source) {
      this.rightHand = source.rightHand;
      this.swingProgress = source.swingProgress;
      this.player = source.player;
      this.hand = source.hand;
      this.mainHand = source.mainHand;
      this.deltaTime = source.deltaTime;
      this.equipProgress = source.equipProgress;
      this.mainHandSwingProgress = source.mainHandSwingProgress;
      this.offHandSwingProgress = source.offHandSwingProgress;
      this.mainHandSwitchEvent = source.mainHandSwitchEvent;
      this.offHandSwitchEvent = source.offHandSwitchEvent;
      this.swingMHand = source.swingMHand;
      this.swingOHand = source.swingOHand;
      this.interact = source.interact;
      this.blockBreaking = source.blockBreaking;
      this.item = source.item;
   }

   public ItemModelScriptContext(
      boolean rightHand,
      float swingProgress,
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
      ItemStack item
   ) {
      this.rightHand = rightHand;
      this.swingProgress = swingProgress;
      this.player = player;
      this.hand = hand;
      this.mainHand = mainHand;
      this.deltaTime = deltaTime;
      this.equipProgress = equipProgress;
      this.mainHandSwingProgress = mainHandSwingProgress;
      this.offHandSwingProgress = offHandSwingProgress;
      this.mainHandSwitchEvent = mainHandSwitchEvent;
      this.offHandSwitchEvent = offHandSwitchEvent;
      this.swingMHand = swingMHand;
      this.swingOHand = swingOHand;
      this.interact = interact;
      this.blockBreaking = blockBreaking;
      this.item = item;
   }
}

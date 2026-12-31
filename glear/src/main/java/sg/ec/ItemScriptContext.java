package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;

public class ItemScriptContext {
   @ScriptMemberName("matrices")
   public PoseStack matrices;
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
   @ScriptMemberName("particles")
   public List<ScriptParticle> particles;

   public void update(
      PoseStack matrices,
      boolean rightHand,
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
      this.matrices = matrices;
      this.rightHand = rightHand;
      this.swingProgress = swingProgress;
      this.item = item;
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
      this.particles = particles;
   }
}

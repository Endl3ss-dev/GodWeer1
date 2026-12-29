package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

public class ScriptSoundPlayer {
   @ScriptMemberName("playSound")
   public void playSound(String sound, double volume) {
      Minecraft.getInstance().player.playSound(SoundEvent.createVariableRangeEvent(ResourceLocation.withDefaultNamespace(sound)), (float)volume, 1.0F);
   }
}

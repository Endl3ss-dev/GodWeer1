package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Random;
import net.minecraft.client.Minecraft;

public interface MinecraftAccess {
   Minecraft MC = Minecraft.getInstance();

   default float randomSignedOffset(float magnitude) {
      return (new Random().nextFloat() * 2.0F - 1.0F) * magnitude;
   }
}

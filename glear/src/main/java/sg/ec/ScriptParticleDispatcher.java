package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.InteractionHand;

public class ScriptParticleDispatcher {
   public static void renderAndUpdate(
      ArrayList<ScriptParticle> particles,
      PoseStack matrices,
      SubmitNodeCollector collector,
      String metadata,
      InteractionHand hand,
      int light,
      AbstractClientPlayer player,
      float partialTick
   ) {
      Iterator iterator = particles.iterator();

      while (iterator.hasNext()) {
         ScriptParticle particle = (ScriptParticle)iterator.next();
         if (particle.ЕО) {
            iterator.remove();
         } else if (particle.Ею == metadata && particle.field_417__InteractionHand_mvgtrk == hand) {
            if (particle.field_417__PoseStack_o5inhz != null) {
               particle.Я(particle.field_417__PoseStack_o5inhz, collector, light, player, partialTick);
            } else {
               particle.Я(matrices, collector, light, player, partialTick);
            }

            particle.ь弟();
         }
      }
   }
}

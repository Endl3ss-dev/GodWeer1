package baritone.utils;

import baritone.api.utils.input.Input;
import net.minecraft.client.player.ClientInput;
import net.minecraft.world.phys.Vec2;

public class PlayerMovementInput extends ClientInput {
   private final InputOverrideHandler handler;

   public void tick() {
      float var1 = 0.0F;
      float sx = 0.0F;
      boolean sxx = this.handler.isInputForcedDown(Input.JUMP);
      boolean sxxx = this.handler.isInputForcedDown(Input.MOVE_FORWARD);
      if (sxxx) {
         sx++;
      }

      boolean sxxxx = this.handler.isInputForcedDown(Input.MOVE_BACK);
      if (sxxxx) {
         sx--;
      }

      boolean sxxxxx = this.handler.isInputForcedDown(Input.MOVE_LEFT);
      if (sxxxxx) {
         var1++;
      }

      boolean sxxxxxx = this.handler.isInputForcedDown(Input.MOVE_RIGHT);
      if (sxxxxxx) {
         var1--;
      }

      boolean sxxxxxxx = this.handler.isInputForcedDown(Input.SNEAK);
      if (sxxxxxxx) {
         var1 = (float)((double)var1 * 0.3);
         sx = (float)((double)sx * 0.3);
      }

      this.moveVector = new Vec2(var1, sx);
      boolean sxxxxxxxx = this.handler.isInputForcedDown(Input.SPRINT);
      this.keyPresses = new net.minecraft.world.entity.player.Input(sxxx, sxxxx, sxxxxx, sxxxxxx, sxx, sxxxxxxx, sxxxxxxxx);
   }

   PlayerMovementInput(InputOverrideHandler var1) {
      this.handler = var1;
   }
}

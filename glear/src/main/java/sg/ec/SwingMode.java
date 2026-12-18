/*
 * This file is part of LiquidBounce (https://github.com/CCBlueX/LiquidBounce)
 *
 * Copyright (c) 2015 - 2026 CCBlueX
 *
 * LiquidBounce is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * LiquidBounce is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with LiquidBounce. If not, see <https://www.gnu.org/licenses/>.
 */
// Adapted from LiquidBounce utils/block/BlockExtensions.kt (enum SwingMode),
// ported Kotlin -> Java 1:1.
package sg.ec;

import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.world.InteractionHand;

/**
 * Controls how a hand swing produced by placement/use is shown (LB {@code SwingMode}).
 *
 * <p>{@code DO_NOT_HIDE}: normal swing (client + server). {@code HIDE_BOTH}: no swing at all.
 * {@code HIDE_CLIENT}: only the swing packet is sent (server animates, client does not).
 * {@code HIDE_SERVER}: the client swings locally, no packet ({@code player.swing(hand, false)}).</p>
 */
public enum SwingMode implements MinecraftAccess {

   DO_NOT_HIDE("DoNotHide", true),
   HIDE_BOTH("HideForBoth", false),
   HIDE_CLIENT("HideForClient", true),
   HIDE_SERVER("HideForServer", false);

   private final String tag;
   private final boolean serverSwing;

   SwingMode(String tag, boolean serverSwing) {
      this.tag = tag;
      this.serverSwing = serverSwing;
   }

   /**
    * LB {@code SwingMode.tag} (config name).
    */
   public String getTag() {
      return tag;
   }

   /**
    * LB {@code SwingMode.serverSwing}: whether this mode reaches the server with a swing.
    */
   public boolean isServerSwing() {
      return serverSwing;
   }

   /**
    * LB {@code SwingMode.swing(hand)} = {@code accept(hand)}.
    */
   public void swing(InteractionHand hand) {
      switch (this) {
         case DO_NOT_HIDE -> MC.player.swing(hand);
         case HIDE_BOTH -> {
            // nothing — hidden for both sides
         }
         case HIDE_CLIENT -> MC.getConnection().send(new ServerboundSwingPacket(hand));
         case HIDE_SERVER -> MC.player.swing(hand, false);
      }
   }
}

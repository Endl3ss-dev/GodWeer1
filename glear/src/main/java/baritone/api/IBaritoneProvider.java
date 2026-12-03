package baritone.api;

import baritone.api.cache.IWorldScanner;
import baritone.api.command.ICommandSystem;
import baritone.api.schematic.ISchematicSystem;
import java.util.List;
import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;

public interface IBaritoneProvider {
   default IBaritone getBaritoneForMinecraft(Minecraft var1) {
      for (IBaritone var3 : this.getAllBaritones()) {
         if (Objects.equals(var1, var3.getPlayerContext().minecraft())) {
            return var3;
         }
      }

      return null;
   }

   default IBaritone getBaritoneForPlayer(LocalPlayer var1) {
      for (IBaritone var3 : this.getAllBaritones()) {
         if (Objects.equals(var1, var3.getPlayerContext().player())) {
            return var3;
         }
      }

      return null;
   }

   IWorldScanner getWorldScanner();

   ICommandSystem getCommandSystem();

   ISchematicSystem getSchematicSystem();

   List<IBaritone> getAllBaritones();

   boolean destroyBaritone(IBaritone var1);

   IBaritone getPrimaryBaritone();

   IBaritone createBaritone(Minecraft var1);

   default IBaritone getBaritoneForConnection(ClientPacketListener var1) {
      for (IBaritone var3 : this.getAllBaritones()) {
         LocalPlayer sx = var3.getPlayerContext().player();
         if (sx != null && sx.connection == var1) {
            return var3;
         }
      }

      return null;
   }
}

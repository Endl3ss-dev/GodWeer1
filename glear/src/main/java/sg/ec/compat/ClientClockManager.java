package sg.ec.compat;
public class ClientClockManager {
   public long gameTime() { return net.minecraft.client.Minecraft.getInstance().level != null ? net.minecraft.client.Minecraft.getInstance().level.getGameTime() : 0L; }
}

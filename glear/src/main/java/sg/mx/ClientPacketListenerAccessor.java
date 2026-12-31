package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Set;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.LevelLoadTracker;
import net.minecraft.client.multiplayer.ClientLevel.ClientLevelData;
import net.minecraft.network.chat.LastSeenMessagesTracker;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ClientPacketListener.class})
public interface ClientPacketListenerAccessor {
   @Accessor("level")
   void bot$setLevel(ClientLevel var1);

   @Accessor("levelData")
   void bot$setLevelData(ClientLevelData var1);

   @Accessor("levels")
   void bot$setLevels(Set<ResourceKey<Level>> var1);

   @Accessor("clientLoaded")
   void bot$setClientLoaded(boolean var1);

   @Accessor("levelLoadTracker")
   void bot$setLevelLoadTracker(LevelLoadTracker var1);

   @Accessor("lastSeenMessages")
   void bot$setLastSeenMessages(LastSeenMessagesTracker var1);
}

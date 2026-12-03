package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.multiplayer.PlayerInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import sg.ec.PlayerNameCache;
import sg.ec.PlayerNameCacheAccess;

@Mixin({PlayerInfo.class})
public class PlayerInfoNameCacheMixin implements PlayerNameCacheAccess {
   @Unique
   private final PlayerNameCache cache = new PlayerNameCache();

   @Override
   public PlayerNameCache nameCache() {
      return this.cache;
   }
}

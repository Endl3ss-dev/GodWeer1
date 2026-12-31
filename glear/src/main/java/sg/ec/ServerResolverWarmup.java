package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.client.multiplayer.resolver.ServerNameResolver;
import org.slf4j.LoggerFactory;

public final class ServerResolverWarmup {
   private static final String НЕю = new String("Dimasik Server Resolver");
   private static final String НЕм = new String("dimasik-network");
   private static final String НЕь = new String("Could not initialize server address resolver");
   private static final AtomicBoolean started = new AtomicBoolean();

   private ServerResolverWarmup() {
   }

   public static void initialize() {
      if (started.compareAndSet(false, true)) {
         Thread.ofPlatform().daemon(true).name(НЕю).start(() -> {
            try {
               Objects.requireNonNull(ServerNameResolver.DEFAULT);
            } catch (LinkageError | RuntimeException var1) {
               LoggerFactory.getLogger(НЕм).warn(НЕь, var1);
            }
         });
      }
   }
}

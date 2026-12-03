package baritone.utils.schematic.schematica;

import baritone.api.schematic.IStaticSchematic;
import baritone.api.utils.Pair;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public enum SchematicaHelper {
   ;

   public static boolean isSchematicaPresent() {
      try {
         Class.forName("com.github.lunatrius.schematica.Schematica");
         return true;
      } catch (NoClassDefFoundError | ClassNotFoundException var1) {
         return false;
      }
   }

   public static Optional<Pair<IStaticSchematic, BlockPos>> getOpenSchematic() {
      return SchematicaHelper.Bindings.INSTANCE.openSchematic();
   }

   static final class Bindings {
      private static final SchematicaHelper.Bindings INSTANCE = new SchematicaHelper.Bindings();
      private final MethodHandle currentWorld;
      private final MethodHandle position;
      private final MethodHandle schematic;
      final MethodHandle blockState;
      final MethodHandle width;
      final MethodHandle height;
      final MethodHandle length;

      private Bindings() {
         try {
            Class<?> proxyType = Class.forName("com.github.lunatrius.schematica.proxy.ClientProxy", false, SchematicaHelper.class.getClassLoader());
            ClassLoader loader = proxyType.getClassLoader();
            Class<?> worldType = Class.forName("com.github.lunatrius.schematica.client.world.SchematicWorld", false, loader);
            Class<?> schematicType = Class.forName("com.github.lunatrius.schematica.api.ISchematic", false, loader);
            Class<?> positionType = Class.forName("com.github.lunatrius.core.util.math.MBlockPos", false, loader).asSubclass(BlockPos.class);
            Lookup lookup = MethodHandles.publicLookup();
            this.currentWorld = lookup.findStaticGetter(proxyType, "schematic", worldType);
            this.position = lookup.findGetter(worldType, "position", positionType);
            this.schematic = lookup.findVirtual(worldType, "getSchematic", MethodType.methodType(schematicType));
            this.blockState = lookup.findVirtual(schematicType, "getBlockState", MethodType.methodType(BlockState.class, BlockPos.class));
            this.width = lookup.findVirtual(schematicType, "getWidth", MethodType.methodType(int.class));
            this.height = lookup.findVirtual(schematicType, "getHeight", MethodType.methodType(int.class));
            this.length = lookup.findVirtual(schematicType, "getLength", MethodType.methodType(int.class));
         } catch (ClassCastException | ReflectiveOperationException var7) {
            throw new LinkageError("Schematica does not provide the Minecraft 26.2 integration API", var7);
         }
      }

      private Optional<Pair<IStaticSchematic, BlockPos>> openSchematic() {
         Object world = invoke(this.currentWorld);
         if (world == null) {
            return Optional.empty();
         } else {
            BlockPos origin = (BlockPos)invoke(this.position, world);
            return Optional.of(new Pair<>(new SchematicAdapter(this, world), origin));
         }
      }

      Object schematic(Object world) {
         return invoke(this.schematic, world);
      }

      static Object invoke(MethodHandle method, Object... arguments) {
         try {
            return method.invokeWithArguments(arguments);
         } catch (Error | RuntimeException var3) {
            throw var3;
         } catch (Throwable var4) {
            throw new IllegalStateException("Schematica integration call failed", var4);
         }
      }
   }
}

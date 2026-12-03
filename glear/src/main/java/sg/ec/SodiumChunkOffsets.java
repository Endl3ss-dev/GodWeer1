package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import org.lwjgl.system.MemoryStack;

public final class SodiumChunkOffsets implements AutoCloseable {
   private static final String UNIFORM_NAME = "DimasikChunkOffsets";
   public static final int а5 = 0;
   private static final int INITIAL_BUFFER_INDEX = 0;
   private final Map<SodiumChunkOffsets.RegionAccess, GpuBufferSlice> regionSlices = new IdentityHashMap<>();
   private final List<GpuBuffer> uniformBuffers = new ArrayList<>();
   private GpuBuffer zeroOffsetsBuffer;
   private int nextBufferIndex;
   private BetterMinecraftModule activeModule;
   private static final String UNIFORM_BLOCK_NAME = new String("DimasikChunkOffsets");
   private static final String OPENGL_BACKEND = new String("OpenGL");
   private static final long REGION_BUFFER_BYTES = 4096L;
   private static final String SODIUM_NAMESPACE = new String("sodium");
   private static final String OPAQUE_TERRAIN_SHADER = new String("blocks/block_layer_opaque");
   private static final String ORIGINAL_POSITION_STATEMENT = new String("vec3 position = _vert_position + translation;");
   private static final String MAIN_DECLARATION = new String("void main() {");
   private static final String UNSUPPORTED_SHADER_MESSAGE = new String("Unrecognized Sodium terrain shader for chunk animation");
   private static final String ANIMATED_POSITION_STATEMENT = new String("vec3 position = _vert_position + translation + dimasik_Offsets[_draw_id].xyz;");
   private static final String ANIMATED_BUFFER_LABEL = new String("Dimasik animated chunk offsets");
   private static final String ZERO_BUFFER_LABEL = new String("Dimasik chunk zero offsets");

   @Override
   public void close() {
      this.endFrame();
      if (this.zeroOffsetsBuffer != null && !this.zeroOffsetsBuffer.isClosed()) {
         this.zeroOffsetsBuffer.close();
      }

      this.zeroOffsetsBuffer = null;

      for (GpuBuffer buffer : this.uniformBuffers) {
         if (!buffer.isClosed()) {
            buffer.close();
         }
      }

      this.uniformBuffers.clear();
   }

   public void beginFrame() {
      if (this.zeroOffsetsBuffer == null || this.zeroOffsetsBuffer.isClosed()) {
         MemoryStack stack = MemoryStack.stackPush();

         try {
            this.zeroOffsetsBuffer = RenderSystem.getDevice().createBuffer(() -> ZERO_BUFFER_LABEL, 128, stack.calloc(4096));
         } catch (Throwable var5) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var4) {
                  var5.addSuppressed(var4);
               }
            }

            throw var5;
         }

         if (stack != null) {
            stack.close();
         }
      }

      BetterMinecraftModule module = getModule();
      BetterMinecraftModule enabledModule = module != null && module.isEnabled() && module.chunkAnimationSetting.getValue() ? module : null;
      if (this.activeModule != enabledModule) {
         this.regionSlices.clear();
      }

      this.activeModule = enabledModule;
      if (enabledModule == null && module != null) {
         module.field_417__aRPclqLaEPv3NXl9_4ido7n.РС();
      }
   }

   public static BetterMinecraftModule getModule() {
      DimasikClient client = DimasikClient.getInstance();
      return client != null && client.getManagers() != null && client.getManagers().getModules() != null
         ? client.getManagers().getModules().getBetterMinecraft()
         : null;
   }

   public void endFrame() {
      this.regionSlices.clear();
      this.nextBufferIndex = 0;
      this.activeModule = null;
   }

   public GpuBufferSlice getRegionOffsets(SodiumChunkOffsets.RegionAccess region) {
      return this.activeModule == null ? this.zeroOffsetsBuffer.slice() : this.regionSlices.computeIfAbsent(region, this::uploadRegionOffsets);
   }

   public static String injectOffsetsShader(Identifier shaderId, ShaderType shaderType, String source) {
      if (source != null
         && shaderType == ShaderType.VERTEX
         && shaderId.getNamespace().equals(SODIUM_NAMESPACE)
         && shaderId.getPath().equals(OPAQUE_TERRAIN_SHADER)) {
         String positionStatement = ORIGINAL_POSITION_STATEMENT;
         String mainDeclaration = MAIN_DECLARATION;
         if (source.contains(positionStatement) && source.contains(mainDeclaration)) {
            return source.replace(mainDeclaration, "layout(std140) uniform DimasikChunkOffsets { vec4 dimasik_Offsets[256]; };\n" + mainDeclaration)
               .replace(positionStatement, ANIMATED_POSITION_STATEMENT);
         } else {
            throw new IllegalStateException(UNSUPPORTED_SHADER_MESSAGE);
         }
      } else {
         return source;
      }
   }

   private GpuBufferSlice uploadRegionOffsets(SodiumChunkOffsets.RegionAccess region) {
      MemoryStack stack = MemoryStack.stackPush();

      GpuBufferSlice var15;
      label83: {
         label84: {
            GpuBufferSlice var16;
            try {
               ByteBuffer offsetData = stack.calloc(4096);
               boolean hasOffsets = false;

               for (SodiumChunkOffsets.SectionAccess section : region.dimasik$sections()) {
                  if (section != null && section.dimasik$hasMesh()) {
                     Vec3 offset = this.activeModule.field_417__aRPclqLaEPv3NXl9_4ido7n.method_32(section, section.dimasik$origin(), this.activeModule);
                     if (offset.x != 0.0 || offset.y != 0.0 || offset.z != 0.0) {
                        int byteOffset = section.dimasik$index() * 16;
                        offsetData.putFloat(byteOffset, (float)offset.x);
                        offsetData.putFloat(byteOffset + 4, (float)offset.y);
                        offsetData.putFloat(byteOffset + 8, (float)offset.z);
                        hasOffsets = true;
                     }
                  }
               }

               if (!hasOffsets) {
                  var15 = this.zeroOffsetsBuffer.slice();
                  break label83;
               }

               if (!OPENGL_BACKEND.equals(RenderSystem.getDevice().getDeviceInfo().backendName())) {
                  var15 = GpuStaging.uploadUniforms(offsetData);
                  break label84;
               }

               if (this.nextBufferIndex == this.uniformBuffers.size()) {
                  this.uniformBuffers.add(RenderSystem.getDevice().createBuffer(() -> ANIMATED_BUFFER_LABEL, 136, 4096L));
               }

               GpuBuffer buffer = this.uniformBuffers.get(this.nextBufferIndex++);
               RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer.slice(), offsetData);
               var16 = buffer.slice();
            } catch (Throwable var12) {
               if (stack != null) {
                  try {
                     stack.close();
                  } catch (Throwable var11) {
                     var12.addSuppressed(var11);
                  }
               }

               throw var12;
            }

            if (stack != null) {
               stack.close();
            }

            return var16;
         }

         if (stack != null) {
            stack.close();
         }

         return var15;
      }

      if (stack != null) {
         stack.close();
      }

      return var15;
   }

   public static String getUniformName() {
      return UNIFORM_BLOCK_NAME;
   }

   public interface RegionAccess {
      SodiumChunkOffsets.SectionAccess[] dimasik$sections();
   }

   public interface RendererAccess {
      void dimasik$closeChunkAnimation();
   }

   public interface SectionAccess {
      boolean dimasik$hasMesh();

      int dimasik$index();

      BlockPos dimasik$origin();
   }
}

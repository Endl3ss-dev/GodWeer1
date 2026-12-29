package sg.ec.compat;

import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

/**
 * GL-движок compat-слоя: компиляция программ из blaze3d 26.x-пайплайнов поверх OpenGL 1.21.4,
 * FBO на текстурах, дефолтные uniform-блоки (Projection/DynamicTransforms/Fog/Globals).
 */
final class LegacyGl {
   static final int BINDING_PROJECTION = 90;
   static final int BINDING_DYNAMIC_TRANSFORMS = 91;
   static final int BINDING_FOG = 92;
   static final int BINDING_GLOBALS = 93;

   private static final Map<String, Integer> BLOCK_BINDINGS = Map.of(
       "Projection", BINDING_PROJECTION,
       "DynamicTransforms", BINDING_DYNAMIC_TRANSFORMS,
       "Fog", BINDING_FOG,
       "Globals", BINDING_GLOBALS);

   private static final Map<RenderPipeline, ProgramInfo> PROGRAMS = new HashMap<>();
   private static final Map<String, Integer> FBOS = new HashMap<>();
   private static final Map<String, Integer> VAOS = new HashMap<>();
   private static final Map<String, GpuBuffer> SEQUENTIAL_INDICES = new HashMap<>();

   private static ShaderSource shaderSource;
   private static int projectionBuffer;
   private static int dynamicTransformsBuffer;
   private static int fogBuffer;
   private static int globalsBuffer;

   // Совместимое состояние тумана (com.mojang.blaze3d.systems.RenderSystem.setShaderFog в 26.x пишет сюда).
   static float fogColorR;
   static float fogColorG;
   static float fogColorB;
   static float fogColorA = 1.0F;
   static float fogNear;
   static float fogFar = 1000.0F;
   static float fogWidth;

   private LegacyGl() {
   }

   record SamplerUniform(String name, int location) {
   }

   static final class ProgramInfo {
      final int glId;
      final Map<String, Integer> blockBindings;
      final java.util.List<SamplerUniform> samplerUniforms;
      final int projMatLocation;

      ProgramInfo(int glId, Map<String, Integer> blockBindings, java.util.List<SamplerUniform> samplerUniforms, int projMatLocation) {
         this.glId = glId;
         this.blockBindings = blockBindings;
         this.samplerUniforms = samplerUniforms;
         this.projMatLocation = projMatLocation;
      }
   }

   static ShaderSource shaderSource() {
      if (shaderSource == null) {
         shaderSource = sg.ec.ShaderSources.get();
      }
      return shaderSource;
   }

   static void setShaderSource(ShaderSource source) {
      shaderSource = source;
   }

   private static String loadShader(RenderPipeline pipeline, ResourceLocation id, ShaderType type) {
      if (id == null) {
         return null;
      }
      String source = shaderSource().getShaderSource(id, type);
      if (source == null) {
         System.err.println("[dimasik-compat] shader source not found: " + id + " (" + type + ")");
         return null;
      }
      return injectDefines(source, pipeline);
   }

   private static String injectDefines(String source, RenderPipeline pipeline) {
      if (pipeline.shaderDefines().isEmpty()) {
         return source;
      }
      StringBuilder defines = new StringBuilder();
      pipeline.shaderDefines().forEach((name, value) -> defines.append("#define ").append(name).append(' ').append(value).append('\n'));
      int firstNl = source.indexOf('\n');
      if (firstNl >= 0 && source.substring(0, firstNl).contains("#version")) {
         return source.substring(0, firstNl + 1) + defines + source.substring(firstNl + 1);
      }
      return defines.toString() + source;
   }

   static ProgramInfo program(RenderPipeline pipeline) {
      ProgramInfo cached = PROGRAMS.get(pipeline);
      if (cached != null) {
         return cached;
      }
      ProgramInfo compiled = compile(pipeline);
      if (compiled != null) {
         PROGRAMS.put(pipeline, compiled);
      }
      return compiled;
   }

   static void precompile(RenderPipeline pipeline) {
      program(pipeline);
   }

   private static ProgramInfo compile(RenderPipeline pipeline) {
      String vertexSource = loadShader(pipeline, pipeline.getVertexShader(), ShaderType.VERTEX);
      String fragmentSource = loadShader(pipeline, pipeline.getFragmentShader(), ShaderType.FRAGMENT);
      if (vertexSource == null || fragmentSource == null) {
         return null;
      }
      int vertexShader = compileShader(GL20.GL_VERTEX_SHADER, vertexSource, pipeline, "vertex");
      int fragmentShader = compileShader(GL20.GL_FRAGMENT_SHADER, fragmentSource, pipeline, "fragment");
      if (vertexShader == 0 || fragmentShader == 0) {
         if (vertexShader != 0) {
            GL20.glDeleteShader(vertexShader);
         }
         if (fragmentShader != 0) {
            GL20.glDeleteShader(fragmentShader);
         }
         return null;
      }
      int program = GL20.glCreateProgram();
      GL20.glAttachShader(program, vertexShader);
      GL20.glAttachShader(program, fragmentShader);
      VertexFormat format = pipeline.vertexFormat();
      if (format != null) {
         java.util.List<VertexFormatElement> elements = format.getElements();
         for (int i = 0; i < elements.size(); i++) {
            String name = attributeName(elements.get(i));
            if (name != null) {
               GL20.glBindAttribLocation(program, i, name);
            }
         }
      }
      GL20.glLinkProgram(program);
      GL20.glDeleteShader(vertexShader);
      GL20.glDeleteShader(fragmentShader);
      if (GL20.glGetProgrami(program, GL20.GL_LINK_STATUS) == 0) {
         System.err.println("[dimasik-compat] link failed for " + pipeline.location() + ": " + GL20.glGetProgramInfoLog(program));
         GL20.glDeleteProgram(program);
         return null;
      }
      Map<String, Integer> blockBindings = new HashMap<>();
      int blockCount = GL20.glGetProgrami(program, GL20.GL_ACTIVE_UNIFORM_BLOCKS);
      for (int i = 0; i < blockCount; i++) {
         String blockName = GL30.glGetActiveUniformBlockName(program, i);
         Integer reserved = BLOCK_BINDINGS.get(blockName);
         int binding;
         if (reserved != null) {
            binding = reserved;
         } else {
            int index = pipeline.uniformNames().indexOf(blockName);
            binding = index >= 0 ? index : 32 + blockCount;
         }
         blockBindings.put(blockName, binding);
         GL30.glUniformBlockBinding(program, i, binding);
      }
      java.util.List<SamplerUniform> samplerUniforms = new java.util.ArrayList<>();
      int uniformCount = GL20.glGetProgrami(program, GL20.GL_ACTIVE_UNIFORMS);
      for (int i = 0; i < uniformCount; i++) {
         String name = GL20.glGetActiveUniformName(program, i);
         int type = GL20.glGetActiveUniformType(program, i);
         if (type == GL20.GL_SAMPLER_2D || type == GL20.GL_SAMPLER_CUBE) {
            int location = GL20.glGetUniformLocation(program, name);
            String baseName = name.contains("[") ? name.substring(0, name.indexOf('[')) : name;
            samplerUniforms.add(new SamplerUniform(baseName, location));
         }
      }
      int projMatLocation = GL20.glGetUniformLocation(program, "ProjMat");
      return new ProgramInfo(program, blockBindings, samplerUniforms, projMatLocation);
   }

   private static int compileShader(int glType, String source, RenderPipeline pipeline, String stage) {
      int shader = GL20.glCreateShader(glType);
      GL20.glShaderSource(shader, source);
      GL20.glCompileShader(shader);
      if (GL20.glGetShaderi(shader, GL20.GL_COMPILE_STATUS) == 0) {
         System.err.println("[dimasik-compat] compile failed (" + stage + ") for " + pipeline.location() + ": " + GL20.glGetShaderInfoLog(shader));
         GL20.glDeleteShader(shader);
         return 0;
      }
      return shader;
   }

   static String attributeName(VertexFormatElement element) {
      return switch (element.usage()) {
         case POSITION -> "Position";
         case COLOR -> "Color";
         case UV -> "UV" + element.index();
         case NORMAL -> "Normal";
         case GENERIC -> "Generic" + element.index();
         default -> null;
      };
   }

   static int fboFor(GpuTextureView colorView, GpuTextureView depthView) {
      if (colorView == null) {
         return 0;
      }
      int depthId = depthView == null ? 0 : depthView.glId();
      String key = colorView.glId() + ":" + depthId + ":" + (depthView != null && depthView.isRenderbufferDepth());
      Integer cached = FBOS.get(key);
      if (cached != null) {
         return cached;
      }
      int fbo = GL30.glGenFramebuffers();
      GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, fbo);
      GL11.glFramebufferTexture2D(GL30.GL_FRAMEBUFFER, GL30.GL_COLOR_ATTACHMENT0, GL11.GL_TEXTURE_2D, colorView.glId(), 0);
      if (depthView != null) {
         if (depthView.isRenderbufferDepth()) {
            GL30.glFramebufferRenderbuffer(GL30.GL_FRAMEBUFFER, GL30.GL_DEPTH_ATTACHMENT, GL30.GL_RENDERBUFFER, depthView.glId());
         } else {
            GL11.glFramebufferTexture2D(GL30.GL_FRAMEBUFFER, GL30.GL_DEPTH_ATTACHMENT, GL11.GL_TEXTURE_2D, depthView.glId(), 0);
         }
      }
      int status = GL30.glCheckFramebufferStatus(GL30.GL_FRAMEBUFFER);
      if (status != GL30.GL_FRAMEBUFFER_COMPLETE) {
         System.err.println("[dimasik-compat] FBO incomplete status=0x" + Integer.toHexString(status) + " color=" + colorView.glId() + " depth=" + depthId);
      }
      GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, 0);
      FBOS.put(key, fbo);
      return fbo;
   }

   static int vaoFor(ProgramInfo program, GpuBufferSlice vertices, VertexFormat format) {
      String key = program.glId + ":" + vertices.buffer().glId() + ":" + vertices.offset() + ":" + System.identityHashCode(format);
      Integer cached = VAOS.get(key);
      if (cached != null) {
         return cached;
      }
      int vao = GL30.glGenVertexArrays();
      GL30.glBindVertexArray(vao);
      GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, vertices.buffer().glId());
      int stride = format.getVertexSize();
      int[] offsets = format.getOffsetsByElement();
      java.util.List<VertexFormatElement> elements = format.getElements();
      for (int i = 0; i < elements.size(); i++) {
         VertexFormatElement element = elements.get(i);
         GL20.glEnableVertexAttribArray(i);
         GL20.glVertexAttribPointer(
             i,
             element.count(),
             glType(element.type()),
             isNormalized(element.type()),
             stride,
             vertices.offset() + offsets[i]);
      }
      GL30.glBindVertexArray(0);
      VAOS.put(key, vao);
      return vao;
   }

   static int sequentialBuffer(PrimitiveTopology topology, int indexCount, IndexType type) {
      // Ёмкость — степень двойки (префикс последовательных индексов не зависит от размера).
      int capacity = 1024;
      while (capacity < indexCount) {
         capacity <<= 1;
      }
      String key = topology + ":" + capacity + ":" + type;
      GpuBuffer buffer = SEQUENTIAL_INDICES.get(key);
      if (buffer != null) {
         return buffer.glId();
      }
      int[] indices = new int[capacity];
      if (topology == PrimitiveTopology.QUADS) {
         for (int i = 0, quad = 0; i + 5 < capacity; i += 6, quad++) {
            int base = quad * 4;
            indices[i] = base;
            indices[i + 1] = base + 1;
            indices[i + 2] = base + 2;
            indices[i + 3] = base;
            indices[i + 4] = base + 2;
            indices[i + 5] = base + 3;
         }
      } else {
         for (int i = 0; i < capacity; i++) {
            indices[i] = i;
         }
      }
      int glId = GL15.glGenBuffers();
      GL15.glBindBuffer(GL15.GL_ELEMENT_ARRAY_BUFFER, glId);
      if (type == IndexType.INT) {
         IntBuffer intBuffer = org.lwjgl.system.MemoryUtil.memAllocInt(capacity);
         intBuffer.put(indices).flip();
         GL15.glBufferData(GL15.GL_ELEMENT_ARRAY_BUFFER, intBuffer, GL15.GL_STATIC_DRAW);
         org.lwjgl.system.MemoryUtil.memFree(intBuffer);
      } else {
         ByteBuffer byteBuffer = org.lwjgl.system.MemoryUtil.memAlloc(capacity * 2);
         for (int index : indices) {
            byteBuffer.putShort((short) index);
         }
         byteBuffer.flip();
         GL15.glBufferData(GL15.GL_ELEMENT_ARRAY_BUFFER, byteBuffer, GL15.GL_STATIC_DRAW);
         org.lwjgl.system.MemoryUtil.memFree(byteBuffer);
      }
      GL15.glBindBuffer(GL15.GL_ELEMENT_ARRAY_BUFFER, 0);
      GpuBuffer gpuBuffer = new GpuBuffer(glId, GpuBuffer.USAGE_INDEX, (long) capacity * type.bytes());
      SEQUENTIAL_INDICES.put(key, gpuBuffer);
      return glId;
   }

   private static int glType(VertexFormatElement.Type type) {
      return switch (type) {
         case FLOAT -> GL11.GL_FLOAT;
         case UBYTE -> GL11.GL_UNSIGNED_BYTE;
         case BYTE -> GL11.GL_BYTE;
         case USHORT -> GL11.GL_UNSIGNED_SHORT;
         case SHORT -> GL11.GL_SHORT;
         case UINT -> GL11.GL_UNSIGNED_INT;
         case INT -> GL11.GL_INT;
      };
   }

   private static boolean isNormalized(VertexFormatElement.Type type) {
      return type == VertexFormatElement.Type.UBYTE
          || type == VertexFormatElement.Type.BYTE
          || type == VertexFormatElement.Type.USHORT
          || type == VertexFormatElement.Type.SHORT;
   }

   private static int ensureBuffer(int existing, int size) {
      if (existing != 0) {
         return existing;
      }
      int id = GL15.glGenBuffers();
      GL15.glBindBuffer(GL15.GL_UNIFORM_BUFFER, id);
      GL15.glBufferData(GL15.GL_UNIFORM_BUFFER, size, GL15.GL_DYNAMIC_DRAW);
      GL15.glBindBuffer(GL15.GL_UNIFORM_BUFFER, 0);
      return id;
   }

   private static void uploadUniform(int bufferId, ByteBuffer data, int binding) {
      GL15.glBindBuffer(GL15.GL_UNIFORM_BUFFER, bufferId);
      GL15.glBufferData(GL15.GL_UNIFORM_BUFFER, data, GL15.GL_DYNAMIC_DRAW);
      GL30.glBindBufferRange(GL30.GL_UNIFORM_BUFFER, binding, bufferId, 0L, data.remaining());
      GL15.glBindBuffer(GL15.GL_UNIFORM_BUFFER, 0);
   }

   /** Обновляет и биндит дефолтные UBO, если программа их использует. */
   static void bindDefaultUniforms(ProgramInfo program, int targetWidth, int targetHeight) {
      if (program.blockBindings.containsKey("Projection")) {
         projectionBuffer = ensureBuffer(projectionBuffer, 64);
         Matrix4f projection = com.mojang.blaze3d.systems.RenderSystem.getProjectionMatrix();
         ByteBuffer data = org.lwjgl.system.MemoryUtil.memAlloc(64);
         data.order(ByteOrder.nativeOrder());
         if (projection != null) {
            projection.get(0, data);
         }
         data.flip();
         uploadUniform(projectionBuffer, data, BINDING_PROJECTION);
         org.lwjgl.system.MemoryUtil.memFree(data);
      }
      if (program.blockBindings.containsKey("DynamicTransforms")) {
         dynamicTransformsBuffer = ensureBuffer(dynamicTransformsBuffer, 256);
         ByteBuffer data = org.lwjgl.system.MemoryUtil.memAlloc(256);
         data.order(ByteOrder.nativeOrder());
         Matrix4f modelView = com.mojang.blaze3d.systems.RenderSystem.getModelViewMatrix();
         int offset = 0;
         if (modelView != null) {
            modelView.get(offset, data);
         }
         offset += 64;
         offset = align(offset, 16);
         float[] shaderColor = com.mojang.blaze3d.systems.RenderSystem.getShaderColor();
         float colorR = shaderColor != null && shaderColor.length > 0 ? shaderColor[0] : 1.0F;
         float colorG = shaderColor != null && shaderColor.length > 1 ? shaderColor[1] : 1.0F;
         float colorB = shaderColor != null && shaderColor.length > 2 ? shaderColor[2] : 1.0F;
         data.putFloat(offset, colorR);
         data.putFloat(offset + 4, colorG);
         data.putFloat(offset + 8, colorB);
         offset += 16;
         offset = align(offset, 16);
         float[] light0 = normalizeDir(0.2F, 1.0F, -0.7F);
         float[] light1 = normalizeDir(-0.2F, 1.0F, 0.7F);
         try {
            float[][] lights = getShaderLights();
            if (lights != null) {
               light0 = lights[0];
               light1 = lights[1];
            }
         } catch (Throwable ignored) {
         }
         data.putFloat(offset, light0[0]);
         data.putFloat(offset + 4, light0[1]);
         data.putFloat(offset + 8, light0[2]);
         offset += 16;
         offset = align(offset, 16);
         data.putFloat(offset, light1[0]);
         data.putFloat(offset + 4, light1[1]);
         data.putFloat(offset + 8, light1[2]);
         offset += 16;
         offset = align(offset, 8);
         data.putFloat(offset, targetWidth);
         data.putFloat(offset + 4, targetHeight);
         offset += 8;
         data.limit(offset);
         data.position(0);
         uploadUniform(dynamicTransformsBuffer, data, BINDING_DYNAMIC_TRANSFORMS);
         org.lwjgl.system.MemoryUtil.memFree(data);
      }
      if (program.blockBindings.containsKey("Fog")) {
         fogBuffer = ensureBuffer(fogBuffer, 64);
         ByteBuffer data = org.lwjgl.system.MemoryUtil.memAlloc(64);
         data.order(ByteOrder.nativeOrder());
         data.putFloat(0, fogColorR);
         data.putFloat(4, fogColorG);
         data.putFloat(8, fogColorB);
         data.putFloat(12, fogColorA);
         data.putFloat(16, fogNear);
         data.putFloat(20, fogFar);
         data.putFloat(24, fogWidth);
         data.limit(32);
         data.position(0);
         uploadUniform(fogBuffer, data, BINDING_FOG);
         org.lwjgl.system.MemoryUtil.memFree(data);
      }
      if (program.blockBindings.containsKey("Globals")) {
         globalsBuffer = ensureBuffer(globalsBuffer, 16);
         ByteBuffer data = org.lwjgl.system.MemoryUtil.memAlloc(16);
         data.order(ByteOrder.nativeOrder());
         data.putFloat(0, gameTimeSeconds());
         data.limit(16);
         data.position(0);
         uploadUniform(globalsBuffer, data, BINDING_GLOBALS);
         org.lwjgl.system.MemoryUtil.memFree(data);
      }
      if (program.projMatLocation >= 0) {
         Matrix4f projection = com.mojang.blaze3d.systems.RenderSystem.getProjectionMatrix();
         if (projection != null) {
            FloatBuffer buffer = org.lwjgl.system.MemoryUtil.memAllocFloat(16);
            projection.get(buffer);
            buffer.flip();
            GL20.glUniformMatrix4fv(program.projMatLocation, false, buffer);
            org.lwjgl.system.MemoryUtil.memFree(buffer);
         }
      }
      bindPlainUniforms(program, targetWidth, targetHeight);
   }

   /** Plain-uniform'ы ванильных шейдеров 1.21.4 заполняются текущим состоянием com.mojang.blaze3d.systems.RenderSystem. */
   private static void bindPlainUniforms(ProgramInfo program, int targetWidth, int targetHeight) {
      Map<String, Integer> plain = program.plainUniforms;
      if (plain.isEmpty()) {
         return;
      }
      Integer location;
      if ((location = plain.get("ModelViewMat")) != null) {
         Matrix4f modelView = com.mojang.blaze3d.systems.RenderSystem.getModelViewMatrix();
         if (modelView != null) {
            FloatBuffer buffer = org.lwjgl.system.MemoryUtil.memAllocFloat(16);
            modelView.get(buffer);
            buffer.flip();
            GL20.glUniformMatrix4fv(location, false, buffer);
            org.lwjgl.system.MemoryUtil.memFree(buffer);
         }
      }
      if ((location = plain.get("TextureMat")) != null) {
         FloatBuffer buffer = org.lwjgl.system.MemoryUtil.memAllocFloat(16);
         new Matrix4f().get(buffer);
         buffer.flip();
         GL20.glUniformMatrix4fv(location, false, buffer);
         org.lwjgl.system.MemoryUtil.memFree(buffer);
      }
      if ((location = plain.get("ColorModulator")) != null) {
         float[] color = com.mojang.blaze3d.systems.RenderSystem.getShaderColor();
         float r = color != null && color.length > 0 ? color[0] : 1.0F;
         float g = color != null && color.length > 1 ? color[1] : 1.0F;
         float b = color != null && color.length > 2 ? color[2] : 1.0F;
         float a = color != null && color.length > 3 ? color[3] : 1.0F;
         GL20.glUniform4f(location, r, g, b, a);
      }
      if ((location = plain.get("FogStart")) != null) {
         GL20.glUniform1f(location, fogNear);
      }
      if ((location = plain.get("FogEnd")) != null) {
         GL20.glUniform1f(location, fogFar);
      }
      if ((location = plain.get("FogColor")) != null) {
         GL20.glUniform4f(location, fogColorR, fogColorG, fogColorB, fogColorA);
      }
      if ((location = plain.get("FogShape")) != null) {
         GL20.glUniform1i(location, 0);
      }
      if ((location = plain.get("Light0_Direction")) != null) {
         float[] dir = normalizeDir(light0X, light0Y, light0Z);
         GL20.glUniform3f(location, dir[0], dir[1], dir[2]);
      }
      if ((location = plain.get("Light1_Direction")) != null) {
         float[] dir = normalizeDir(light1X, light1Y, light1Z);
         GL20.glUniform3f(location, dir[0], dir[1], dir[2]);
      }
      if ((location = plain.get("LineWidth")) != null) {
         GL20.glUniform1f(location, 1.0F);
      }
      if ((location = plain.get("ScreenSize")) != null) {
         GL20.glUniform2f(location, targetWidth, targetHeight);
      }
      if ((location = plain.get("GameTime")) != null) {
         GL20.glUniform1f(location, gameTimeSeconds());
      }
   }

   private static float[] normalizeDir(float x, float y, float z) {
      float length = (float) Math.sqrt(x * x + y * y + z * z);
      if (length == 0.0F) {
         return new float[]{x, y, z};
      }
      return new float[]{x / length, y / length, z / length};
   }

   private static int align(int value, int alignment) {
      return (value + alignment - 1) & ~(alignment - 1);
   }

   private static float gameTimeSeconds() {
      try {
         net.minecraft.client.Minecraft mc = net.minecraft.client.Minecraft.getInstance();
         if (mc != null && mc.level != null) {
            float partial = mc.getDeltaTracker() != null ? mc.getDeltaTracker().getGameTimeDeltaPartialTick(false) : 0.0F;
            return (mc.level.getGameTime() + partial) / 20.0F;
         }
      } catch (Throwable ignored) {
      }
      return 0.0F;
   }
}

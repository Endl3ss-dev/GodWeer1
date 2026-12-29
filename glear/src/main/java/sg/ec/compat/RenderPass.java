package sg.ec.compat;

import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL31;
import org.lwjgl.opengl.GL32;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 com.mojang.blaze3d.systems.RenderPass.
 * Исполнение — на GL сразу в drawIndexed (как в паттернах glear).
 */
public final class RenderPass implements AutoCloseable {
   private final GpuTextureView colorTarget;
   private final GpuTextureView depthTarget;
   private final int prevFramebuffer;
   private final int prevVao;
   private final int[] prevViewport = new int[4];
   private final int[] prevScissorBox = new int[4];
   private final boolean prevScissorEnabled;
   private final boolean prevBlendEnabled;
   private final boolean prevDepthEnabled;
   private final boolean prevCullEnabled;

   private RenderPipeline pipeline;
   private final Map<String, GpuBufferSlice> uniforms = new HashMap<>();
   private final Map<String, BoundTexture> textures = new HashMap<>();
   private GpuBufferSlice vertexBuffer;
   private GpuBuffer indexBuffer;
   private IndexType indexType = IndexType.INT;
   private GpuBufferSlice indexSlice;
   private boolean bindDefaultUniforms;
   private int scissorX;
   private int scissorY;
   private int scissorWidth;
   private int scissorHeight;
   private boolean hasScissor;
   private boolean closed;

   private record BoundTexture(GpuTextureView view, GpuSampler sampler) {
   }

   RenderPass(Supplier<String> label, GpuTextureView colorTarget, GpuTextureView depthTarget) {
      this.colorTarget = colorTarget;
      this.depthTarget = depthTarget;
      this.prevFramebuffer = GL11.glGetInteger(GL30.GL_FRAMEBUFFER_BINDING);
      this.prevVao = GL11.glGetInteger(GL30.GL_VERTEX_ARRAY_BINDING);
      GL11.glGetIntegerv(GL11.GL_VIEWPORT, this.prevViewport);
      GL11.glGetIntegerv(GL11.GL_SCISSOR_BOX, this.prevScissorBox);
      this.prevScissorEnabled = GL11.glGetBoolean(GL11.GL_SCISSOR_TEST);
      this.prevBlendEnabled = GL11.glGetBoolean(GL11.GL_BLEND);
      this.prevDepthEnabled = GL11.glGetBoolean(GL11.GL_DEPTH_TEST);
      this.prevCullEnabled = GL11.glGetBoolean(GL11.GL_CULL_FACE);
      int fbo = LegacyGl.fboFor(colorTarget, depthTarget);
      GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, fbo);
      if (colorTarget != null) {
         GL11.glViewport(0, 0, colorTarget.width(), colorTarget.height());
      }
   }

   public void setPipeline(RenderPipeline pipeline) {
      this.pipeline = pipeline;
   }

   public void setUniform(String name, GpuBufferSlice slice) {
      this.uniforms.put(name, slice);
   }

   public void setUniform(String name, GpuTextureView view) {
      this.textures.put(name, new BoundTexture(view, new GpuSampler(FilterMode.LINEAR, GpuSampler.Wrap.CLAMP_TO_EDGE)));
   }

   public void bindTexture(String name, GpuTextureView view, GpuSampler sampler) {
      this.textures.put(name, new BoundTexture(view, sampler));
   }

   public void setVertexBuffer(int slot, GpuBufferSlice slice) {
      this.vertexBuffer = slice;
   }

   public void setIndexBuffer(GpuBuffer buffer, IndexType type) {
      this.indexBuffer = buffer;
      this.indexType = type;
      this.indexSlice = buffer.slice();
   }

   public void setIndexBuffer(GpuBufferSlice slice, IndexType type) {
      this.indexBuffer = slice.buffer();
      this.indexType = type;
      this.indexSlice = slice;
   }

   public void bindDefaultUniforms() {
      this.bindDefaultUniforms = true;
   }

   public void enableScissor(int x, int y, int width, int height) {
      this.hasScissor = true;
      this.scissorX = x;
      this.scissorY = y;
      this.scissorWidth = width;
      this.scissorHeight = height;
   }

   public void disableScissor() {
      this.hasScissor = false;
   }

   public void setViewport(int x, int y, int width, int height) {
      GL11.glViewport(x, y, width, height);
   }

   public void drawIndexed(int indexCount, int instanceCount, int firstIndex, int baseVertex, int firstInstance) {
      if (this.pipeline == null || indexCount <= 0) {
         return;
      }
      LegacyGl.ProgramInfo program = LegacyGl.program(this.pipeline);
      if (program == null) {
         return;
      }
      int fbo = LegacyGl.fboFor(this.colorTarget, this.depthTarget);
      GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, fbo);
      if (this.colorTarget != null) {
         GL11.glViewport(0, 0, this.colorTarget.width(), this.colorTarget.height());
      }
      if (this.hasScissor && this.colorTarget != null) {
         GL11.glEnable(GL11.GL_SCISSOR_TEST);
         GL11.glScissor(this.scissorX, this.colorTarget.height() - this.scissorY - this.scissorHeight, this.scissorWidth, this.scissorHeight);
      } else {
         GL11.glDisable(GL11.GL_SCISSOR_TEST);
      }
      applyPipelineState(this.pipeline);
      GL20.glUseProgram(program.glId);
      bindUniforms(program);
      bindTextures(program);
      if (this.bindDefaultUniforms || true) {
         int width = this.colorTarget != null ? this.colorTarget.width() : 0;
         int height = this.colorTarget != null ? this.colorTarget.height() : 0;
         LegacyGl.bindDefaultUniforms(program, width, height);
      }
      VertexFormat format = this.pipeline.vertexFormat();
      if (format != null && this.vertexBuffer != null && format.getVertexSize() > 0) {
         int vao = LegacyGl.vaoFor(program, this.vertexBuffer, format);
         GL30.glBindVertexArray(vao);
      } else {
         GL30.glBindVertexArray(0);
      }
      int glIndexBuffer = this.indexBuffer != null ? this.indexBuffer.glId() : 0;
      org.lwjgl.opengl.GL15.glBindBuffer(org.lwjgl.opengl.GL15.GL_ELEMENT_ARRAY_BUFFER, glIndexBuffer);
      int mode = this.pipeline.primitiveTopology().glMode();
      long byteOffset = (long) firstIndex * this.indexType.bytes() + (this.indexSlice != null ? this.indexSlice.offset() : 0L);
      if (instanceCount > 1 || baseVertex != 0 || firstInstance != 0) {
         GL31.glDrawElementsInstancedBaseVertex(mode, indexCount, this.indexType.glType(), byteOffset, instanceCount, baseVertex, firstInstance);
      } else {
         GL32.glDrawElementsBaseVertex(mode, indexCount, this.indexType.glType(), byteOffset, baseVertex);
      }
      GL30.glBindVertexArray(0);
      org.lwjgl.opengl.GL15.glBindBuffer(org.lwjgl.opengl.GL15.GL_ELEMENT_ARRAY_BUFFER, 0);
      GL20.glUseProgram(0);
   }

   public void draw(int vertexCount, int instanceCount, int firstVertex, int firstInstance) {
      // Совместимость: нетривиальные draw без индексов в glear не используются,
      // но оставляем корректный путь через тот же пайплайн.
      if (this.pipeline == null || vertexCount <= 0) {
         return;
      }
      LegacyGl.ProgramInfo program = LegacyGl.program(this.pipeline);
      if (program == null) {
         return;
      }
      int fbo = LegacyGl.fboFor(this.colorTarget, this.depthTarget);
      GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, fbo);
      applyPipelineState(this.pipeline);
      GL20.glUseProgram(program.glId);
      bindUniforms(program);
      bindTextures(program);
      LegacyGl.bindDefaultUniforms(program, this.colorTarget != null ? this.colorTarget.width() : 0, this.colorTarget != null ? this.colorTarget.height() : 0);
      VertexFormat format = this.pipeline.vertexFormat();
      if (format != null && this.vertexBuffer != null && format.getVertexSize() > 0) {
         GL30.glBindVertexArray(LegacyGl.vaoFor(program, this.vertexBuffer, format));
      } else {
         GL30.glBindVertexArray(0);
      }
      int mode = this.pipeline.primitiveTopology().glMode();
      if (instanceCount > 1 || firstInstance != 0) {
         org.lwjgl.opengl.GL31.glDrawArraysInstancedBaseInstance(mode, firstVertex, vertexCount, instanceCount, firstInstance);
      } else {
         GL11.glDrawArrays(mode, firstVertex, vertexCount);
      }
      GL30.glBindVertexArray(0);
      GL20.glUseProgram(0);
   }

   private void bindUniforms(LegacyGl.ProgramInfo program) {
      for (Map.Entry<String, GpuBufferSlice> entry : this.uniforms.entrySet()) {
         Integer binding = program.blockBindings.get(entry.getKey());
         if (binding == null) {
            int index = this.pipeline.uniformNames().indexOf(entry.getKey());
            binding = index >= 0 ? index : 32;
         }
         GpuBufferSlice slice = entry.getValue();
         GL30.glBindBufferRange(GL30.GL_UNIFORM_BUFFER, binding, slice.buffer().glId(), slice.offset(), slice.length());
      }
   }

   private void bindTextures(LegacyGl.ProgramInfo program) {
      Map<String, Integer> units = new HashMap<>();
      java.util.List<String> samplerNames = this.pipeline.samplerNames();
      int nextUnit = 0;
      for (Map.Entry<String, BoundTexture> entry : this.textures.entrySet()) {
         int unit = samplerNames.indexOf(entry.getKey());
         if (unit < 0) {
            unit = nextUnit++;
         }
         units.put(entry.getKey(), unit);
         BoundTexture bound = entry.getValue();
         GL11.glActiveTexture(GL11.GL_TEXTURE0 + unit);
         GL11.glBindTexture(GL11.GL_TEXTURE_2D, bound.view().glId());
         GpuSampler sampler = bound.sampler();
         if (sampler != null) {
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, sampler.glMinFilter());
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, sampler.glMagFilter());
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, sampler.getWrapS().glWrap());
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, sampler.getWrapT().glWrap());
         }
      }
      for (LegacyGl.SamplerUniform samplerUniform : program.samplerUniforms) {
         Integer unit = units.get(samplerUniform.name());
         if (unit == null) {
            int index = samplerNames.indexOf(samplerUniform.name());
            unit = index >= 0 ? index : 0;
         }
         GL20.glUniform1i(samplerUniform.location(), unit);
      }
      GL11.glActiveTexture(GL11.GL_TEXTURE0);
   }

   private void applyPipelineState(RenderPipeline pipeline) {
      pipeline.blendFunction().ifPresentOrElse(
          blend -> {
             GL11.glEnable(GL11.GL_BLEND);
             if (blend.separate()) {
                GL20.glBlendFuncSeparate(blend.srcRgb().glFactor(), blend.dstRgb().glFactor(), blend.srcAlpha().glFactor(), blend.dstAlpha().glFactor());
             } else {
                GL11.glBlendFunc(blend.srcRgb().glFactor(), blend.dstRgb().glFactor());
             }
          },
          () -> GL11.glDisable(GL11.GL_BLEND));
      int writeMask = pipeline.colorTargetState().map(ColorTargetState::writeMask).orElse(15);
      GL11.glColorMask((writeMask & 1) != 0, (writeMask & 2) != 0, (writeMask & 4) != 0, (writeMask & 8) != 0);
      if (pipeline.cull()) {
         GL11.glEnable(GL11.GL_CULL_FACE);
         GL11.glCullFace(GL11.GL_BACK);
      } else {
         GL11.glDisable(GL11.GL_CULL_FACE);
      }
      GL11.glPolygonMode(GL11.GL_FRONT_AND_BACK, pipeline.polygonMode().glMode());
      pipeline.depthStencilState().ifPresentOrElse(
          state -> {
             if (state.depthTest() == CompareOp.ALWAYS_PASS && this.depthTarget == null) {
                GL11.glDisable(GL11.GL_DEPTH_TEST);
             } else {
                GL11.glEnable(GL11.GL_DEPTH_TEST);
                GL11.glDepthFunc(state.depthTest().glFunc());
             }
             GL11.glDepthMask(state.writeDepth());
             if (state.depthBiasScaleFactor() != 0.0F || state.depthBiasConstant() != 0.0F) {
                GL11.glEnable(GL11.GL_POLYGON_OFFSET_FILL);
                GL11.glPolygonOffset(state.depthBiasScaleFactor(), state.depthBiasConstant());
             } else {
                GL11.glDisable(GL11.GL_POLYGON_OFFSET_FILL);
             }
          },
          () -> GL11.glDisable(GL11.GL_DEPTH_TEST));
   }

   @Override
   public void close() {
      if (this.closed) {
         return;
      }
      this.closed = true;
      GL30.glBindVertexArray(this.prevVao);
      GL20.glUseProgram(0);
      GL11.glColorMask(true, true, true, true);
      GL11.glDepthMask(true);
      GL11.glDisable(GL11.GL_POLYGON_OFFSET_FILL);
      setEnabled(GL11.GL_BLEND, this.prevBlendEnabled);
      setEnabled(GL11.GL_DEPTH_TEST, this.prevDepthEnabled);
      setEnabled(GL11.GL_CULL_FACE, this.prevCullEnabled);
      setEnabled(GL11.GL_SCISSOR_TEST, this.prevScissorEnabled);
      if (this.prevScissorEnabled) {
         GL11.glScissor(this.prevScissorBox[0], this.prevScissorBox[1], this.prevScissorBox[2], this.prevScissorBox[3]);
      }
      GL11.glViewport(this.prevViewport[0], this.prevViewport[1], this.prevViewport[2], this.prevViewport[3]);
      GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, this.prevFramebuffer);
   }

   private static void setEnabled(int cap, boolean enabled) {
      if (enabled) {
         GL11.glEnable(cap);
      } else {
         GL11.glDisable(cap);
      }
   }
}

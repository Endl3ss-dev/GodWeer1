package sg.ec.compat;

import java.util.HashMap;
import java.util.Map;

/**
 * Порт 1.21.4: кэш сэмплеров (аналог RenderSystem.getSamplerCache() в 26.x).
 */
public final class SamplerCache {
   private final Map<String, GpuSampler> cache = new HashMap<>();

   public GpuSampler getClampToEdge(FilterMode filter) {
      return this.cache.computeIfAbsent("clamp:" + filter, key -> new GpuSampler(filter, GpuSampler.Wrap.CLAMP_TO_EDGE));
   }

   public GpuSampler getRepeat(FilterMode filter) {
      return this.cache.computeIfAbsent("repeat:" + filter, key -> new GpuSampler(filter, GpuSampler.Wrap.REPEAT));
   }

   public GpuSampler getMirroredRepeat(FilterMode filter) {
      return this.cache.computeIfAbsent("mirror:" + filter, key -> new GpuSampler(filter, GpuSampler.Wrap.MIRRORED_REPEAT));
   }
}

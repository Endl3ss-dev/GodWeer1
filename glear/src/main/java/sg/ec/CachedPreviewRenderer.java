package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.gui.render.pip.PictureInPictureRenderer;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;

public abstract class CachedPreviewRenderer<T extends PictureInPictureRenderState> extends PictureInPictureRenderer<T> {
   private static final int MAX_CACHED_PREVIEWS = 64;
   private final boolean previewInstance;
   private final Map<Object, CachedPreviewRenderer<T>> previewCache = new LinkedHashMap<>(16, 0.75F, true);
   private static final float CACHE_LOAD_FACTOR = 0.75F;

   public void close() {
      for (CachedPreviewRenderer var2 : this.previewCache.values()) {
         var2.close();
      }

      this.previewCache.clear();
      super.close();
   }

   protected abstract CachedPreviewRenderer<T> createPreview();

   public final void prepare(T state, GuiRenderState guiState, FeatureRenderDispatcher features, int var4) {
      if (this.previewInstance) {
         super.prepare(state, guiState, features, var4);
      } else {
         Object var5 = this.previewKey(state);
         CachedPreviewRenderer var6 = this.previewCache.get(var5);
         if (var6 == null) {
            if (this.previewCache.size() >= 64) {
               Iterator var7 = this.previewCache.entrySet().iterator();
               Entry var8 = (Entry)var7.next();
               ((CachedPreviewRenderer)var8.getValue()).close();
               var7.remove();
            }

            var6 = this.createPreview();
            this.previewCache.put(var5, var6);
         }

         var6.prepare(state, guiState, features, var4);
      }
   }

   protected abstract Object previewKey(T var1);

   protected CachedPreviewRenderer(boolean previewInstance) {
      this.previewInstance = previewInstance;
   }
}

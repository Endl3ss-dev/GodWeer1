package glear.light.client.utils.render.gif;

import glear.light.client.events.impl.client.UpdateEvent;
import glear.light.client.utils.eventbus.EventHandler;

import java.util.ArrayList;
import java.util.List;

public final class GifManager {
    private static final GifManager INSTANCE = new GifManager();

    private final List<GifTexture> gifs = new ArrayList<>();

    private GifManager() {
    }

    public static GifManager getInstance() {
        return INSTANCE;
    }

    public void register(GifTexture gif) {
        if (gif == null || gifs.contains(gif)) {
            return;
        }
        gifs.add(gif);
    }

    public void unregister(GifTexture gif) {
        gifs.remove(gif);
    }

    @EventHandler
    public void onTick(UpdateEvent event) {
        GifTexture.preloadQueued();
        for (int i = 0; i < gifs.size(); i++) {
            gifs.get(i).tick();
        }
    }
}

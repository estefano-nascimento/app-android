package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.cache.MemoryCache;

/* JADX INFO: loaded from: classes9.dex */
public class MemoryCacheAdapter implements MemoryCache {
    private MemoryCache.ResourceRemovedListener FlutterError;

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public final Resource<?> ColorUtils(Key key) {
        return null;
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public final void IsEnabledMessage(int i) {
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public void clearMemory() {
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public long getCurrentSize() {
        return 0L;
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public long getMaxSize() {
        return 0L;
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public final Resource<?> IsEnabledMessage(Key key, Resource<?> resource) {
        if (resource == null) {
            return null;
        }
        this.FlutterError.FlutterError(resource);
        return null;
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public final void ColorUtils(MemoryCache.ResourceRemovedListener resourceRemovedListener) {
        this.FlutterError = resourceRemovedListener;
    }
}

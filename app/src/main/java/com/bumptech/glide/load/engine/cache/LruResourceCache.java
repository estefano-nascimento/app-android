package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.util.LruCache;

/* JADX INFO: loaded from: classes4.dex */
public class LruResourceCache extends LruCache<Key, Resource<?>> implements MemoryCache {
    private MemoryCache.ResourceRemovedListener IsEnabledMessage;

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public final /* synthetic */ Resource ColorUtils(Key key) {
        return (Resource) super.remove(key);
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public final /* synthetic */ Resource IsEnabledMessage(Key key, Resource resource) {
        return (Resource) super.put(key, resource);
    }

    @Override // com.bumptech.glide.util.LruCache
    public /* synthetic */ int getSize(Resource<?> resource) {
        Resource<?> resource2 = resource;
        if (resource2 == null) {
            return super.getSize(null);
        }
        return resource2.IsEnabledMessageCompanion();
    }

    @Override // com.bumptech.glide.util.LruCache
    public /* synthetic */ void onItemEvicted(Key key, Resource<?> resource) {
        Resource<?> resource2 = resource;
        MemoryCache.ResourceRemovedListener resourceRemovedListener = this.IsEnabledMessage;
        if (resourceRemovedListener == null || resource2 == null) {
            return;
        }
        resourceRemovedListener.FlutterError(resource2);
    }

    public LruResourceCache(long j) {
        super(j);
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public final void IsEnabledMessage(int i) {
        if (i >= 40) {
            clearMemory();
        } else if (i >= 20 || i == 15) {
            trimToSize(getMaxSize() / 2);
        }
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public final void ColorUtils(MemoryCache.ResourceRemovedListener resourceRemovedListener) {
        this.IsEnabledMessage = resourceRemovedListener;
    }
}

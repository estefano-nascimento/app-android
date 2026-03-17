package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.Resource;

/* JADX INFO: loaded from: classes4.dex */
public interface MemoryCache {

    public interface ResourceRemovedListener {
        void FlutterError(Resource<?> resource);
    }

    Resource<?> ColorUtils(Key key);

    void ColorUtils(ResourceRemovedListener resourceRemovedListener);

    Resource<?> IsEnabledMessage(Key key, Resource<?> resource);

    void IsEnabledMessage(int i);

    void clearMemory();

    long getCurrentSize();

    long getMaxSize();
}

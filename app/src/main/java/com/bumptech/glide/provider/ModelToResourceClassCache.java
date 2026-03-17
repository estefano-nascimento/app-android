package com.bumptech.glide.provider;

import androidx.collection.ArrayMap;
import com.bumptech.glide.util.MultiClassKey;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class ModelToResourceClassCache {
    private final AtomicReference<MultiClassKey> ColorUtilsCompanion = new AtomicReference<>();
    public final ArrayMap<MultiClassKey, List<Class<?>>> ColorUtils = new ArrayMap<>();

    public final List<Class<?>> FlutterError(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        List<Class<?>> list;
        MultiClassKey andSet = this.ColorUtilsCompanion.getAndSet(null);
        if (andSet == null) {
            andSet = new MultiClassKey(cls, cls2, cls3);
        } else {
            andSet.ColorUtils = cls;
            andSet.IsEnabledMessage = cls2;
            andSet.IsEnabledMessageCompanion = cls3;
        }
        synchronized (this.ColorUtils) {
            list = this.ColorUtils.get(andSet);
        }
        this.ColorUtilsCompanion.set(andSet);
        return list;
    }
}

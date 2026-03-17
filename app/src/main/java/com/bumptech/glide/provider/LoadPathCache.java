package com.bumptech.glide.provider;

import androidx.collection.ArrayMap;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.load.engine.LoadPath;
import com.bumptech.glide.load.resource.transcode.UnitTranscoder;
import com.bumptech.glide.util.MultiClassKey;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class LoadPathCache {
    public static final LoadPath<?, ?, ?> IsEnabledMessageCompanion = new LoadPath<>(Object.class, Object.class, Object.class, Collections.singletonList(new DecodePath(Object.class, Object.class, Object.class, Collections.emptyList(), new UnitTranscoder(), null)), null);
    public final ArrayMap<MultiClassKey, LoadPath<?, ?, ?>> FlutterError = new ArrayMap<>();
    private final AtomicReference<MultiClassKey> ColorUtilsCompanion = new AtomicReference<>();

    public static boolean IsEnabledMessage(LoadPath<?, ?, ?> loadPath) {
        return IsEnabledMessageCompanion.equals(loadPath);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <Data, TResource, Transcode> LoadPath<Data, TResource, Transcode> FlutterError(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        LoadPath<Data, TResource, Transcode> loadPath;
        MultiClassKey andSet = this.ColorUtilsCompanion.getAndSet(null);
        if (andSet == null) {
            andSet = new MultiClassKey();
        }
        andSet.ColorUtils = cls;
        andSet.IsEnabledMessage = cls2;
        andSet.IsEnabledMessageCompanion = cls3;
        synchronized (this.FlutterError) {
            loadPath = (LoadPath) this.FlutterError.get(andSet);
        }
        this.ColorUtilsCompanion.set(andSet);
        return loadPath;
    }
}

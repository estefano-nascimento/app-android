package com.bumptech.glide;

import androidx.collection.ArrayMap;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.load.engine.cache.MemorySizeCalculator;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.RequestManagerRetriever;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class GlideBuilder {
    boolean ArtificialStackFrames;
    ArrayPool ColorUtils;
    GlideExecutor ColorUtilsCompanion;
    List<RequestListener<Object>> FlutterError;
    GlideExecutor ICustomTabsCallback;
    BitmapPool IsEnabledMessage;
    ConnectivityMonitorFactory IsEnabledMessageCompanion;
    DiskCache.Factory Messages_gKt;
    Engine ToggleMessage;
    GlideExecutor WakelockPlusApi;
    MemoryCache WakelockPlusApiCodec;
    boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    boolean WakelockPlusApiCompanioncodec2;
    RequestManagerRetriever.RequestManagerFactory _BOUNDARY;
    MemorySizeCalculator _CREATION;
    final Map<Class<?>, TransitionOptions<?, ?>> ToggleMessageCompanion = new ArrayMap();
    int WakelockPlusApiCompanionExternalSyntheticLambda1 = 4;
    Glide.RequestOptionsFactory WakelockPlusApiCompanion = new Glide.RequestOptionsFactory() { // from class: com.bumptech.glide.GlideBuilder.1
        @Override // com.bumptech.glide.Glide.RequestOptionsFactory
        public final RequestOptions ColorUtilsCompanion() {
            return new RequestOptions();
        }
    };

    /* JADX INFO: renamed from: com.bumptech.glide.GlideBuilder$2, reason: invalid class name */
    class AnonymousClass2 implements Glide.RequestOptionsFactory {
        final /* synthetic */ RequestOptions FlutterError;

        @Override // com.bumptech.glide.Glide.RequestOptionsFactory
        public final RequestOptions ColorUtilsCompanion() {
            RequestOptions requestOptions = this.FlutterError;
            return requestOptions == null ? new RequestOptions() : requestOptions;
        }
    }
}

package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.core.util.Pools;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.ActiveResources;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.EngineResource;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.engine.cache.DiskCacheAdapter;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.request.ResourceCallback;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.pool.FactoryPools;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class Engine implements EngineJobListener, MemoryCache.ResourceRemovedListener, EngineResource.ResourceListener {
    private static final boolean FlutterError = Log.isLoggable("Engine", 2);
    private final ActiveResources ColorUtils;
    private final MemoryCache ColorUtilsCompanion;
    private final LazyDiskCacheProvider IsEnabledMessage;
    private final DecodeJobFactory IsEnabledMessageCompanion;
    private final Jobs Messages_gKt;
    private final EngineKeyFactory ToggleMessage;
    private final ResourceRecycler ToggleMessageCompanion;
    private final EngineJobFactory WakelockPlusApi;

    public Engine(MemoryCache memoryCache, DiskCache.Factory factory, GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, boolean z) {
        this(memoryCache, factory, glideExecutor, glideExecutor2, glideExecutor3, glideExecutor4, z, (byte) 0);
    }

    private Engine(MemoryCache memoryCache, DiskCache.Factory factory, GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, boolean z, byte b) {
        this.ColorUtilsCompanion = memoryCache;
        LazyDiskCacheProvider lazyDiskCacheProvider = new LazyDiskCacheProvider(factory);
        this.IsEnabledMessage = lazyDiskCacheProvider;
        ActiveResources activeResources = new ActiveResources(z);
        this.ColorUtils = activeResources;
        synchronized (this) {
            synchronized (activeResources) {
                activeResources.ColorUtilsCompanion = this;
            }
        }
        this.ToggleMessage = new EngineKeyFactory();
        this.Messages_gKt = new Jobs();
        this.WakelockPlusApi = new EngineJobFactory(glideExecutor, glideExecutor2, glideExecutor3, glideExecutor4, this, this);
        this.IsEnabledMessageCompanion = new DecodeJobFactory(lazyDiskCacheProvider);
        this.ToggleMessageCompanion = new ResourceRecycler();
        memoryCache.ColorUtils(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <R> com.bumptech.glide.load.engine.Engine.LoadStatus ColorUtils(com.bumptech.glide.GlideContext r25, java.lang.Object r26, com.bumptech.glide.load.Key r27, int r28, int r29, java.lang.Class<?> r30, java.lang.Class<R> r31, com.bumptech.glide.Priority r32, com.bumptech.glide.load.engine.DiskCacheStrategy r33, java.util.Map<java.lang.Class<?>, com.bumptech.glide.load.Transformation<?>> r34, boolean r35, boolean r36, com.bumptech.glide.load.Options r37, boolean r38, boolean r39, boolean r40, boolean r41, com.bumptech.glide.request.ResourceCallback r42, java.util.concurrent.Executor r43) {
        /*
            r24 = this;
            r15 = r24
            boolean r0 = com.bumptech.glide.load.engine.Engine.FlutterError
            if (r0 == 0) goto Lb
            long r1 = com.bumptech.glide.util.LogTime.FlutterError()
            goto Ld
        Lb:
            r1 = 0
        Ld:
            r22 = r1
            r1 = r26
            r2 = r27
            r3 = r28
            r4 = r29
            r5 = r34
            r6 = r30
            r7 = r31
            r8 = r37
            com.bumptech.glide.load.engine.EngineKey r14 = com.bumptech.glide.load.engine.EngineKeyFactory.ColorUtils(r1, r2, r3, r4, r5, r6, r7, r8)
            monitor-enter(r24)
            r1 = 0
            if (r38 == 0) goto L41
            com.bumptech.glide.load.engine.EngineResource r2 = r15.ColorUtils(r14)     // Catch: java.lang.Throwable -> L3f
            if (r2 == 0) goto L33
            if (r0 == 0) goto L42
            com.bumptech.glide.util.LogTime.IsEnabledMessage(r22)     // Catch: java.lang.Throwable -> L3f
            goto L42
        L33:
            com.bumptech.glide.load.engine.EngineResource r2 = r15.IsEnabledMessageCompanion(r14)     // Catch: java.lang.Throwable -> L3f
            if (r2 == 0) goto L41
            if (r0 == 0) goto L42
            com.bumptech.glide.util.LogTime.IsEnabledMessage(r22)     // Catch: java.lang.Throwable -> L3f
            goto L42
        L3f:
            r0 = move-exception
            goto L75
        L41:
            r2 = r1
        L42:
            if (r2 != 0) goto L77
            r1 = r24
            r2 = r25
            r3 = r26
            r4 = r27
            r5 = r28
            r6 = r29
            r7 = r30
            r8 = r31
            r9 = r32
            r10 = r33
            r11 = r34
            r12 = r35
            r13 = r36
            r0 = r14
            r14 = r37
            r15 = r38
            r16 = r39
            r17 = r40
            r18 = r41
            r19 = r42
            r20 = r43
            r21 = r0
            com.bumptech.glide.load.engine.Engine$LoadStatus r0 = r1.IsEnabledMessageCompanion(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r24)     // Catch: java.lang.Throwable -> L3f
            return r0
        L75:
            monitor-exit(r24)
            throw r0
        L77:
            monitor-exit(r24)
            com.bumptech.glide.load.DataSource r0 = com.bumptech.glide.load.DataSource.MEMORY_CACHE
            r3 = r42
            r3.IsEnabledMessage(r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.ColorUtils(com.bumptech.glide.GlideContext, java.lang.Object, com.bumptech.glide.load.Key, int, int, java.lang.Class, java.lang.Class, com.bumptech.glide.Priority, com.bumptech.glide.load.engine.DiskCacheStrategy, java.util.Map, boolean, boolean, com.bumptech.glide.load.Options, boolean, boolean, boolean, boolean, com.bumptech.glide.request.ResourceCallback, java.util.concurrent.Executor):com.bumptech.glide.load.engine.Engine$LoadStatus");
    }

    private EngineResource<?> ColorUtils(Key key) {
        EngineResource<?> engineResourceIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion(key);
        if (engineResourceIsEnabledMessageCompanion != null) {
            engineResourceIsEnabledMessageCompanion.ColorUtils();
        }
        return engineResourceIsEnabledMessageCompanion;
    }

    private EngineResource<?> IsEnabledMessageCompanion(Key key) {
        EngineResource<?> engineResource;
        Resource<?> resourceColorUtils = this.ColorUtilsCompanion.ColorUtils(key);
        if (resourceColorUtils == null) {
            engineResource = null;
        } else if (resourceColorUtils instanceof EngineResource) {
            engineResource = (EngineResource) resourceColorUtils;
        } else {
            engineResource = new EngineResource<>(resourceColorUtils, true, true, key, this);
        }
        if (engineResource != null) {
            engineResource.ColorUtils();
            this.ColorUtils.IsEnabledMessageCompanion(key, engineResource);
        }
        return engineResource;
    }

    public static void ColorUtils(Resource<?> resource) {
        if (resource instanceof EngineResource) {
            ((EngineResource) resource).ToggleMessageCompanion();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache.ResourceRemovedListener
    public final void FlutterError(Resource<?> resource) {
        this.ToggleMessageCompanion.IsEnabledMessage(resource, true);
    }

    @Override // com.bumptech.glide.load.engine.EngineResource.ResourceListener
    public final void IsEnabledMessage(Key key, EngineResource<?> engineResource) {
        ActiveResources activeResources = this.ColorUtils;
        synchronized (activeResources) {
            ActiveResources.ResourceWeakReference resourceWeakReferenceRemove = activeResources.ColorUtils.remove(key);
            if (resourceWeakReferenceRemove != null) {
                resourceWeakReferenceRemove.FlutterError = null;
                resourceWeakReferenceRemove.clear();
            }
        }
        if (engineResource.IsEnabledMessageCompanion) {
            this.ColorUtilsCompanion.IsEnabledMessage(key, engineResource);
        } else {
            this.ToggleMessageCompanion.IsEnabledMessage(engineResource, false);
        }
    }

    public class LoadStatus {
        public final EngineJob<?> FlutterError;
        public final ResourceCallback IsEnabledMessageCompanion;

        LoadStatus(ResourceCallback resourceCallback, EngineJob<?> engineJob) {
            this.IsEnabledMessageCompanion = resourceCallback;
            this.FlutterError = engineJob;
        }
    }

    static class LazyDiskCacheProvider implements DecodeJob.DiskCacheProvider {
        private final DiskCache.Factory ColorUtilsCompanion;
        private volatile DiskCache IsEnabledMessage;

        LazyDiskCacheProvider(DiskCache.Factory factory) {
            this.ColorUtilsCompanion = factory;
        }

        @Override // com.bumptech.glide.load.engine.DecodeJob.DiskCacheProvider
        public final DiskCache IsEnabledMessageCompanion() {
            if (this.IsEnabledMessage == null) {
                synchronized (this) {
                    if (this.IsEnabledMessage == null) {
                        this.IsEnabledMessage = this.ColorUtilsCompanion.ColorUtils();
                    }
                    if (this.IsEnabledMessage == null) {
                        this.IsEnabledMessage = new DiskCacheAdapter();
                    }
                }
            }
            return this.IsEnabledMessage;
        }
    }

    static class DecodeJobFactory {
        int ColorUtils;
        final Pools.Pool<DecodeJob<?>> ColorUtilsCompanion = FactoryPools.IsEnabledMessage(ServerConfiguration.DEFAULT_MAX_BEACON_SIZE_KB_SAAS, new FactoryPools.Factory<DecodeJob<?>>() { // from class: com.bumptech.glide.load.engine.Engine.DecodeJobFactory.1
            @Override // com.bumptech.glide.util.pool.FactoryPools.Factory
            public final /* synthetic */ DecodeJob<?> IsEnabledMessage() {
                return new DecodeJob<>(DecodeJobFactory.this.FlutterError, DecodeJobFactory.this.ColorUtilsCompanion);
            }
        });
        final DecodeJob.DiskCacheProvider FlutterError;

        DecodeJobFactory(DecodeJob.DiskCacheProvider diskCacheProvider) {
            this.FlutterError = diskCacheProvider;
        }
    }

    static class EngineJobFactory {
        final GlideExecutor ColorUtils;
        final EngineResource.ResourceListener ColorUtilsCompanion;
        final Pools.Pool<EngineJob<?>> FlutterError = FactoryPools.IsEnabledMessage(ServerConfiguration.DEFAULT_MAX_BEACON_SIZE_KB_SAAS, new FactoryPools.Factory<EngineJob<?>>() { // from class: com.bumptech.glide.load.engine.Engine.EngineJobFactory.1
            @Override // com.bumptech.glide.util.pool.FactoryPools.Factory
            public final /* synthetic */ EngineJob<?> IsEnabledMessage() {
                return new EngineJob<>(EngineJobFactory.this.ColorUtils, EngineJobFactory.this.ToggleMessageCompanion, EngineJobFactory.this.WakelockPlusApi, EngineJobFactory.this.IsEnabledMessage, EngineJobFactory.this.IsEnabledMessageCompanion, EngineJobFactory.this.ColorUtilsCompanion, EngineJobFactory.this.FlutterError);
            }
        });
        final GlideExecutor IsEnabledMessage;
        final EngineJobListener IsEnabledMessageCompanion;
        final GlideExecutor ToggleMessageCompanion;
        final GlideExecutor WakelockPlusApi;

        EngineJobFactory(GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, EngineJobListener engineJobListener, EngineResource.ResourceListener resourceListener) {
            this.ColorUtils = glideExecutor;
            this.ToggleMessageCompanion = glideExecutor2;
            this.WakelockPlusApi = glideExecutor3;
            this.IsEnabledMessage = glideExecutor4;
            this.IsEnabledMessageCompanion = engineJobListener;
            this.ColorUtilsCompanion = resourceListener;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <R> LoadStatus IsEnabledMessageCompanion(GlideContext glideContext, Object obj, Key key, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, DiskCacheStrategy diskCacheStrategy, Map<Class<?>, Transformation<?>> map, boolean z, boolean z2, Options options, boolean z3, boolean z4, boolean z5, boolean z6, ResourceCallback resourceCallback, Executor executor, EngineKey engineKey, long j) {
        Jobs jobs = this.Messages_gKt;
        EngineJob<?> engineJob = (z6 ? jobs.FlutterError : jobs.ColorUtils).get(engineKey);
        if (engineJob != null) {
            engineJob.IsEnabledMessageCompanion(resourceCallback, executor);
            if (FlutterError) {
                LogTime.IsEnabledMessage(j);
            }
            return new LoadStatus(resourceCallback, engineJob);
        }
        EngineJob<R> engineJobIsEnabledMessage = ((EngineJob) Preconditions.IsEnabledMessage(this.WakelockPlusApi.FlutterError.acquire())).IsEnabledMessage(engineKey, z3, z4, z5, z6);
        DecodeJobFactory decodeJobFactory = this.IsEnabledMessageCompanion;
        DecodeJob<R> decodeJob = (DecodeJob) Preconditions.IsEnabledMessage(decodeJobFactory.ColorUtilsCompanion.acquire());
        int i3 = decodeJobFactory.ColorUtils;
        decodeJobFactory.ColorUtils = i3 + 1;
        DecodeHelper<R> decodeHelper = decodeJob.ColorUtilsCompanion;
        DecodeJob.DiskCacheProvider diskCacheProvider = decodeJob.WakelockPlusApi;
        decodeHelper.ColorUtilsCompanion = glideContext;
        decodeHelper.ToggleMessage = obj;
        decodeHelper.WakelockPlusApiCompanioncodec2 = key;
        decodeHelper.WakelockPlusApiCodec = i;
        decodeHelper.IsEnabledMessage = i2;
        decodeHelper.IsEnabledMessageCompanion = diskCacheStrategy;
        decodeHelper.WakelockPlusApiCompanion = cls;
        decodeHelper.ColorUtils = diskCacheProvider;
        decodeHelper.ArtificialStackFrames = cls2;
        decodeHelper.Messages_gKt = priority;
        decodeHelper.WakelockPlusApi = options;
        decodeHelper.WakelockPlusApiCompanionExternalSyntheticLambda0 = map;
        decodeHelper.ToggleMessageCompanion = z;
        decodeHelper.FlutterError = z2;
        decodeJob.WakelockPlusApiCompanion = glideContext;
        decodeJob.ICustomTabsCallbackDefault = key;
        decodeJob.CoroutineDebuggingKt = priority;
        decodeJob.WakelockPlusApiCompanionExternalSyntheticLambda1 = engineKey;
        decodeJob._CREATION = i;
        decodeJob.ToggleMessage = i2;
        decodeJob.Messages_gKt = diskCacheStrategy;
        decodeJob.WakelockPlusApiCodec = z6;
        decodeJob.WakelockPlusApiCompanionExternalSyntheticLambda0 = options;
        decodeJob.IsEnabledMessageCompanion = engineJobIsEnabledMessage;
        decodeJob.ArtificialStackFrames = i3;
        decodeJob.ICustomTabsCallback = DecodeJob.RunReason.INITIALIZE;
        decodeJob.WakelockPlusApiCompanioncodec2 = obj;
        Jobs jobs2 = this.Messages_gKt;
        (engineJobIsEnabledMessage.ToggleMessage ? jobs2.FlutterError : jobs2.ColorUtils).put(engineKey, engineJobIsEnabledMessage);
        engineJobIsEnabledMessage.IsEnabledMessageCompanion(resourceCallback, executor);
        synchronized (engineJobIsEnabledMessage) {
            engineJobIsEnabledMessage.FlutterError = decodeJob;
            DecodeJob.Stage stageFlutterError = decodeJob.FlutterError(DecodeJob.Stage.INITIALIZE);
            ((stageFlutterError == DecodeJob.Stage.RESOURCE_CACHE || stageFlutterError == DecodeJob.Stage.DATA_CACHE) ? engineJobIsEnabledMessage.ColorUtils : engineJobIsEnabledMessage.ColorUtilsCompanion()).execute(decodeJob);
        }
        if (FlutterError) {
            LogTime.IsEnabledMessage(j);
        }
        return new LoadStatus(resourceCallback, engineJobIsEnabledMessage);
    }

    @Override // com.bumptech.glide.load.engine.EngineJobListener
    public final void IsEnabledMessageCompanion(EngineJob<?> engineJob, Key key) {
        synchronized (this) {
            Jobs jobs = this.Messages_gKt;
            Map<Key, EngineJob<?>> map = engineJob.ToggleMessage ? jobs.FlutterError : jobs.ColorUtils;
            if (engineJob.equals(map.get(key))) {
                map.remove(key);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0015 A[Catch: all -> 0x0026, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x000c, B:9:0x0012, B:11:0x0017, B:13:0x0021, B:10:0x0015), top: B:19:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0021 A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x000c, B:9:0x0012, B:11:0x0017, B:13:0x0021, B:10:0x0015), top: B:19:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0012 A[Catch: all -> 0x0026, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x000c, B:9:0x0012, B:11:0x0017, B:13:0x0021, B:10:0x0015), top: B:19:0x0003 }] */
    @Override // com.bumptech.glide.load.engine.EngineJobListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(com.bumptech.glide.load.engine.EngineJob<?> r2, com.bumptech.glide.load.Key r3, com.bumptech.glide.load.engine.EngineResource<?> r4) {
        /*
            r1 = this;
            monitor-enter(r1)
            if (r4 == 0) goto Lc
            boolean r0 = r4.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L26
            if (r0 == 0) goto Lc
            com.bumptech.glide.load.engine.ActiveResources r0 = r1.ColorUtils     // Catch: java.lang.Throwable -> L26
            r0.IsEnabledMessageCompanion(r3, r4)     // Catch: java.lang.Throwable -> L26
        Lc:
            com.bumptech.glide.load.engine.Jobs r4 = r1.Messages_gKt     // Catch: java.lang.Throwable -> L26
            boolean r0 = r2.ToggleMessage     // Catch: java.lang.Throwable -> L26
            if (r0 == 0) goto L15
            java.util.Map<com.bumptech.glide.load.Key, com.bumptech.glide.load.engine.EngineJob<?>> r4 = r4.FlutterError     // Catch: java.lang.Throwable -> L26
            goto L17
        L15:
            java.util.Map<com.bumptech.glide.load.Key, com.bumptech.glide.load.engine.EngineJob<?>> r4 = r4.ColorUtils     // Catch: java.lang.Throwable -> L26
        L17:
            java.lang.Object r0 = r4.get(r3)     // Catch: java.lang.Throwable -> L26
            boolean r2 = r2.equals(r0)     // Catch: java.lang.Throwable -> L26
            if (r2 == 0) goto L24
            r4.remove(r3)     // Catch: java.lang.Throwable -> L26
        L24:
            monitor-exit(r1)
            return
        L26:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Engine.ColorUtilsCompanion(com.bumptech.glide.load.engine.EngineJob, com.bumptech.glide.load.Key, com.bumptech.glide.load.engine.EngineResource):void");
    }
}

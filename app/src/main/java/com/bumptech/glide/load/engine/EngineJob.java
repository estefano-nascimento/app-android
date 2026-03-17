package com.bumptech.glide.load.engine;

import androidx.core.util.Pools;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.EngineResource;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.request.ResourceCallback;
import com.bumptech.glide.util.Executors;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class EngineJob<R> implements DecodeJob.Callback<R>, FactoryPools.Poolable {
    private static final EngineResourceFactory ToggleMessageCompanion = new EngineResourceFactory();
    private boolean ArtificialStackFrames;
    final GlideExecutor ColorUtils;
    final ResourceCallbacksAndExecutors ColorUtilsCompanion;
    private final EngineResource.ResourceListener CoroutineDebuggingKt;
    DecodeJob<R> FlutterError;
    private Resource<?> ICustomTabsCallback;
    private Key ICustomTabsCallbackDefault;
    private final StateVerifier ICustomTabsCallbackStub;
    private boolean ICustomTabsCallbackStubProxy;
    private boolean ICustomTabsCallback_Parcel;
    private final GlideExecutor ICustomTabsService;
    private final GlideExecutor ICustomTabsServiceDefault;
    DataSource IsEnabledMessage;
    EngineResource<?> IsEnabledMessageCompanion;
    private final EngineJobListener Messages_gKt;
    boolean ToggleMessage;
    GlideException WakelockPlusApi;
    private final EngineResourceFactory WakelockPlusApiCodec;
    private final GlideExecutor WakelockPlusApiCompanion;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    private volatile boolean WakelockPlusApiCompanioncodec2;
    private final Pools.Pool<EngineJob<?>> _BOUNDARY;
    private final AtomicInteger _CREATION;

    EngineJob(GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, EngineJobListener engineJobListener, EngineResource.ResourceListener resourceListener, Pools.Pool<EngineJob<?>> pool) {
        this(glideExecutor, glideExecutor2, glideExecutor3, glideExecutor4, engineJobListener, resourceListener, pool, ToggleMessageCompanion);
    }

    private EngineJob(GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, EngineJobListener engineJobListener, EngineResource.ResourceListener resourceListener, Pools.Pool<EngineJob<?>> pool, EngineResourceFactory engineResourceFactory) {
        this.ColorUtilsCompanion = new ResourceCallbacksAndExecutors();
        this.ICustomTabsCallbackStub = StateVerifier.IsEnabledMessage();
        this._CREATION = new AtomicInteger();
        this.ColorUtils = glideExecutor;
        this.ICustomTabsServiceDefault = glideExecutor2;
        this.ICustomTabsService = glideExecutor3;
        this.WakelockPlusApiCompanion = glideExecutor4;
        this.Messages_gKt = engineJobListener;
        this.CoroutineDebuggingKt = resourceListener;
        this._BOUNDARY = pool;
        this.WakelockPlusApiCodec = engineResourceFactory;
    }

    final EngineJob<R> IsEnabledMessage(Key key, boolean z, boolean z2, boolean z3, boolean z4) {
        synchronized (this) {
            this.ICustomTabsCallbackDefault = key;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = z;
            this.ICustomTabsCallbackStubProxy = z2;
            this.ICustomTabsCallback_Parcel = z3;
            this.ToggleMessage = z4;
        }
        return this;
    }

    final void IsEnabledMessageCompanion(ResourceCallback resourceCallback, Executor executor) {
        synchronized (this) {
            this.ICustomTabsCallbackStub.IsEnabledMessageCompanion();
            this.ColorUtilsCompanion.ColorUtils.add(new ResourceCallbackAndExecutor(resourceCallback, executor));
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                ColorUtilsCompanion(1);
                executor.execute(new CallResourceReady(resourceCallback));
            } else if (this.ArtificialStackFrames) {
                ColorUtilsCompanion(1);
                executor.execute(new CallLoadFailed(resourceCallback));
            } else {
                Preconditions.ColorUtilsCompanion(!this.WakelockPlusApiCompanioncodec2, "Cannot add callbacks to a cancelled EngineJob");
            }
        }
    }

    public final void ColorUtilsCompanion(ResourceCallback resourceCallback) {
        synchronized (this) {
            this.ICustomTabsCallbackStub.IsEnabledMessageCompanion();
            this.ColorUtilsCompanion.ColorUtils.remove(ResourceCallbacksAndExecutors.IsEnabledMessageCompanion(resourceCallback));
            if (this.ColorUtilsCompanion.ColorUtils.isEmpty()) {
                if (!this.ArtificialStackFrames && !this.WakelockPlusApiCompanionExternalSyntheticLambda1 && !this.WakelockPlusApiCompanioncodec2) {
                    this.WakelockPlusApiCompanioncodec2 = true;
                    DecodeJob<R> decodeJob = this.FlutterError;
                    decodeJob.ToggleMessageCompanion = true;
                    DataFetcherGenerator dataFetcherGenerator = decodeJob.IsEnabledMessage;
                    if (dataFetcherGenerator != null) {
                        dataFetcherGenerator.IsEnabledMessageCompanion();
                    }
                    this.Messages_gKt.IsEnabledMessageCompanion(this, this.ICustomTabsCallbackDefault);
                }
                if ((this.WakelockPlusApiCompanionExternalSyntheticLambda1 || this.ArtificialStackFrames) && this._CREATION.get() == 0) {
                    ColorUtils();
                }
            }
        }
    }

    final void IsEnabledMessage() {
        EngineResource<?> engineResource;
        synchronized (this) {
            this.ICustomTabsCallbackStub.IsEnabledMessageCompanion();
            Preconditions.ColorUtilsCompanion(this.ArtificialStackFrames || this.WakelockPlusApiCompanionExternalSyntheticLambda1 || this.WakelockPlusApiCompanioncodec2, "Not yet complete!");
            int iDecrementAndGet = this._CREATION.decrementAndGet();
            Preconditions.ColorUtilsCompanion(iDecrementAndGet >= 0, "Can't decrement below 0");
            if (iDecrementAndGet == 0) {
                engineResource = this.IsEnabledMessageCompanion;
                ColorUtils();
            } else {
                engineResource = null;
            }
        }
        if (engineResource != null) {
            engineResource.ToggleMessageCompanion();
        }
    }

    private void ColorUtils() {
        synchronized (this) {
            if (this.ICustomTabsCallbackDefault == null) {
                throw new IllegalArgumentException();
            }
            this.ColorUtilsCompanion.ColorUtils.clear();
            this.ICustomTabsCallbackDefault = null;
            this.IsEnabledMessageCompanion = null;
            this.ICustomTabsCallback = null;
            this.ArtificialStackFrames = false;
            this.WakelockPlusApiCompanioncodec2 = false;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
            DecodeJob<R> decodeJob = this.FlutterError;
            if (decodeJob._BOUNDARY.IsEnabledMessageCompanion(false)) {
                decodeJob.FlutterError();
            }
            this.FlutterError = null;
            this.WakelockPlusApi = null;
            this.IsEnabledMessage = null;
            this._BOUNDARY.release(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.DecodeJob.Callback
    public final void IsEnabledMessage(Resource<R> resource, DataSource dataSource) {
        synchronized (this) {
            this.ICustomTabsCallback = resource;
            this.IsEnabledMessage = dataSource;
        }
        synchronized (this) {
            this.ICustomTabsCallbackStub.IsEnabledMessageCompanion();
            if (this.WakelockPlusApiCompanioncodec2) {
                this.ICustomTabsCallback.IsEnabledMessage();
                ColorUtils();
                return;
            }
            if (!this.ColorUtilsCompanion.ColorUtils.isEmpty()) {
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                    throw new IllegalStateException("Already have resource");
                }
                this.IsEnabledMessageCompanion = EngineResourceFactory.IsEnabledMessage(this.ICustomTabsCallback, this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.ICustomTabsCallbackDefault, this.CoroutineDebuggingKt);
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
                ResourceCallbacksAndExecutors resourceCallbacksAndExecutors = new ResourceCallbacksAndExecutors(new ArrayList(this.ColorUtilsCompanion.ColorUtils));
                ColorUtilsCompanion(resourceCallbacksAndExecutors.ColorUtils.size() + 1);
                this.Messages_gKt.ColorUtilsCompanion(this, this.ICustomTabsCallbackDefault, this.IsEnabledMessageCompanion);
                for (ResourceCallbackAndExecutor resourceCallbackAndExecutor : resourceCallbacksAndExecutors) {
                    resourceCallbackAndExecutor.FlutterError.execute(new CallResourceReady(resourceCallbackAndExecutor.IsEnabledMessage));
                }
                IsEnabledMessage();
                return;
            }
            throw new IllegalStateException("Received a resource without any callbacks to notify");
        }
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.Callback
    public final void IsEnabledMessage(GlideException glideException) {
        synchronized (this) {
            this.WakelockPlusApi = glideException;
        }
        synchronized (this) {
            this.ICustomTabsCallbackStub.IsEnabledMessageCompanion();
            if (this.WakelockPlusApiCompanioncodec2) {
                ColorUtils();
                return;
            }
            if (!this.ColorUtilsCompanion.ColorUtils.isEmpty()) {
                if (this.ArtificialStackFrames) {
                    throw new IllegalStateException("Already failed once");
                }
                this.ArtificialStackFrames = true;
                Key key = this.ICustomTabsCallbackDefault;
                ResourceCallbacksAndExecutors resourceCallbacksAndExecutors = new ResourceCallbacksAndExecutors(new ArrayList(this.ColorUtilsCompanion.ColorUtils));
                ColorUtilsCompanion(resourceCallbacksAndExecutors.ColorUtils.size() + 1);
                this.Messages_gKt.ColorUtilsCompanion(this, key, null);
                for (ResourceCallbackAndExecutor resourceCallbackAndExecutor : resourceCallbacksAndExecutors) {
                    resourceCallbackAndExecutor.FlutterError.execute(new CallLoadFailed(resourceCallbackAndExecutor.IsEnabledMessage));
                }
                IsEnabledMessage();
                return;
            }
            throw new IllegalStateException("Received an exception without any callbacks to notify");
        }
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.Callback
    public final void IsEnabledMessage(DecodeJob<?> decodeJob) {
        ColorUtilsCompanion().execute(decodeJob);
    }

    class CallLoadFailed implements Runnable {
        private final ResourceCallback ColorUtils;

        CallLoadFailed(ResourceCallback resourceCallback) {
            this.ColorUtils = resourceCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.ColorUtils.ColorUtilsCompanion()) {
                synchronized (EngineJob.this) {
                    if (EngineJob.this.ColorUtilsCompanion.ColorUtils.contains(ResourceCallbacksAndExecutors.IsEnabledMessageCompanion(this.ColorUtils))) {
                        EngineJob engineJob = EngineJob.this;
                        try {
                            this.ColorUtils.FlutterError(engineJob.WakelockPlusApi);
                        } catch (Throwable th) {
                            throw new CallbackException(th);
                        }
                    }
                    EngineJob.this.IsEnabledMessage();
                }
            }
        }
    }

    class CallResourceReady implements Runnable {
        private final ResourceCallback FlutterError;

        CallResourceReady(ResourceCallback resourceCallback) {
            this.FlutterError = resourceCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.FlutterError.ColorUtilsCompanion()) {
                synchronized (EngineJob.this) {
                    if (EngineJob.this.ColorUtilsCompanion.ColorUtils.contains(ResourceCallbacksAndExecutors.IsEnabledMessageCompanion(this.FlutterError))) {
                        EngineJob.this.IsEnabledMessageCompanion.ColorUtils();
                        EngineJob engineJob = EngineJob.this;
                        try {
                            this.FlutterError.IsEnabledMessage(engineJob.IsEnabledMessageCompanion, engineJob.IsEnabledMessage);
                            EngineJob.this.ColorUtilsCompanion(this.FlutterError);
                        } catch (Throwable th) {
                            throw new CallbackException(th);
                        }
                    }
                    EngineJob.this.IsEnabledMessage();
                }
            }
        }
    }

    static final class ResourceCallbacksAndExecutors implements Iterable<ResourceCallbackAndExecutor> {
        final List<ResourceCallbackAndExecutor> ColorUtils;

        ResourceCallbacksAndExecutors() {
            this(new ArrayList(2));
        }

        ResourceCallbacksAndExecutors(List<ResourceCallbackAndExecutor> list) {
            this.ColorUtils = list;
        }

        static ResourceCallbackAndExecutor IsEnabledMessageCompanion(ResourceCallback resourceCallback) {
            return new ResourceCallbackAndExecutor(resourceCallback, Executors.IsEnabledMessageCompanion());
        }

        @Override // java.lang.Iterable
        public final Iterator<ResourceCallbackAndExecutor> iterator() {
            return this.ColorUtils.iterator();
        }
    }

    static final class ResourceCallbackAndExecutor {
        final Executor FlutterError;
        final ResourceCallback IsEnabledMessage;

        ResourceCallbackAndExecutor(ResourceCallback resourceCallback, Executor executor) {
            this.IsEnabledMessage = resourceCallback;
            this.FlutterError = executor;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof ResourceCallbackAndExecutor) {
                return this.IsEnabledMessage.equals(((ResourceCallbackAndExecutor) obj).IsEnabledMessage);
            }
            return false;
        }

        public final int hashCode() {
            return this.IsEnabledMessage.hashCode();
        }
    }

    static class EngineResourceFactory {
        EngineResourceFactory() {
        }

        public static <R> EngineResource<R> IsEnabledMessage(Resource<R> resource, boolean z, Key key, EngineResource.ResourceListener resourceListener) {
            return new EngineResource<>(resource, z, true, key, resourceListener);
        }
    }

    private void ColorUtilsCompanion(int i) {
        EngineResource<?> engineResource;
        synchronized (this) {
            Preconditions.ColorUtilsCompanion(this.ArtificialStackFrames || this.WakelockPlusApiCompanionExternalSyntheticLambda1 || this.WakelockPlusApiCompanioncodec2, "Not yet complete!");
            if (this._CREATION.getAndAdd(i) == 0 && (engineResource = this.IsEnabledMessageCompanion) != null) {
                engineResource.ColorUtils();
            }
        }
    }

    @Override // com.bumptech.glide.util.pool.FactoryPools.Poolable
    public final StateVerifier J_() {
        return this.ICustomTabsCallbackStub;
    }

    final GlideExecutor ColorUtilsCompanion() {
        return this.ICustomTabsCallbackStubProxy ? this.ICustomTabsService : this.ICustomTabsCallback_Parcel ? this.WakelockPlusApiCompanion : this.ICustomTabsServiceDefault;
    }
}

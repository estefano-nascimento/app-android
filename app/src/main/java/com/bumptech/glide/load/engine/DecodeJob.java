package com.bumptech.glide.load.engine;

import android.os.Build;
import android.util.Log;
import androidx.collection.SimpleArrayMap;
import androidx.core.util.Pools;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.engine.DataFetcherGenerator;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.GlideTrace;
import com.bumptech.glide.util.pool.StateVerifier;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class DecodeJob<R> implements DataFetcherGenerator.FetcherReadyCallback, Runnable, Comparable<DecodeJob<?>>, FactoryPools.Poolable {
    int ArtificialStackFrames;
    Key ColorUtils;
    Priority CoroutineDebuggingKt;
    RunReason ICustomTabsCallback;
    Key ICustomTabsCallbackDefault;
    private Key ICustomTabsCallbackStub;
    private Thread ICustomTabsCallbackStubProxy;
    private DataFetcher<?> ICustomTabsCallback_Parcel;
    private DataSource ICustomTabsService;
    private Object ICustomTabsServiceDefault;
    private long ICustomTabsServiceStub;
    private final Pools.Pool<DecodeJob<?>> ICustomTabsService_Parcel;
    private Stage IEngagementSignalsCallback;
    private volatile boolean IEngagementSignalsCallbackDefault;
    volatile DataFetcherGenerator IsEnabledMessage;
    Callback<R> IsEnabledMessageCompanion;
    DiskCacheStrategy Messages_gKt;
    int ToggleMessage;
    volatile boolean ToggleMessageCompanion;
    final DiskCacheProvider WakelockPlusApi;
    boolean WakelockPlusApiCodec;
    GlideContext WakelockPlusApiCompanion;
    Options WakelockPlusApiCompanionExternalSyntheticLambda0;
    EngineKey WakelockPlusApiCompanionExternalSyntheticLambda1;
    Object WakelockPlusApiCompanioncodec2;
    int _CREATION;
    final DecodeHelper<R> ColorUtilsCompanion = new DecodeHelper<>();
    private final List<Throwable> IEngagementSignalsCallback_Parcel = new ArrayList();
    private final StateVerifier ICustomTabsServiceStubProxy = StateVerifier.IsEnabledMessage();
    final DeferredEncodeManager<?> FlutterError = new DeferredEncodeManager<>();
    final ReleaseManager _BOUNDARY = new ReleaseManager();

    interface Callback<R> {
        void IsEnabledMessage(DecodeJob<?> decodeJob);

        void IsEnabledMessage(GlideException glideException);

        void IsEnabledMessage(Resource<R> resource, DataSource dataSource);
    }

    interface DiskCacheProvider {
        DiskCache IsEnabledMessageCompanion();
    }

    enum RunReason {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    enum Stage {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(DecodeJob<?> decodeJob) {
        DecodeJob<?> decodeJob2 = decodeJob;
        int iOrdinal = this.CoroutineDebuggingKt.ordinal() - decodeJob2.CoroutineDebuggingKt.ordinal();
        return iOrdinal == 0 ? this.ArtificialStackFrames - decodeJob2.ArtificialStackFrames : iOrdinal;
    }

    DecodeJob(DiskCacheProvider diskCacheProvider, Pools.Pool<DecodeJob<?>> pool) {
        this.WakelockPlusApi = diskCacheProvider;
        this.ICustomTabsService_Parcel = pool;
    }

    final void FlutterError() {
        ReleaseManager releaseManager = this._BOUNDARY;
        synchronized (releaseManager) {
            releaseManager.ColorUtilsCompanion = false;
            releaseManager.IsEnabledMessage = false;
            releaseManager.IsEnabledMessageCompanion = false;
        }
        DeferredEncodeManager<?> deferredEncodeManager = this.FlutterError;
        deferredEncodeManager.IsEnabledMessage = null;
        deferredEncodeManager.ColorUtils = null;
        deferredEncodeManager.FlutterError = null;
        this.ColorUtilsCompanion.IsEnabledMessage();
        this.IEngagementSignalsCallbackDefault = false;
        this.WakelockPlusApiCompanion = null;
        this.ICustomTabsCallbackDefault = null;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
        this.CoroutineDebuggingKt = null;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
        this.IsEnabledMessageCompanion = null;
        this.IEngagementSignalsCallback = null;
        this.IsEnabledMessage = null;
        this.ICustomTabsCallbackStubProxy = null;
        this.ColorUtils = null;
        this.ICustomTabsServiceDefault = null;
        this.ICustomTabsService = null;
        this.ICustomTabsCallback_Parcel = null;
        this.ICustomTabsServiceStub = 0L;
        this.ToggleMessageCompanion = false;
        this.WakelockPlusApiCompanioncodec2 = null;
        this.IEngagementSignalsCallback_Parcel.clear();
        this.ICustomTabsService_Parcel.release(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        GlideTrace.ColorUtils();
        DataFetcher<?> dataFetcher = this.ICustomTabsCallback_Parcel;
        try {
            try {
                if (this.ToggleMessageCompanion) {
                    ToggleMessageCompanion();
                    return;
                }
                int i = AnonymousClass1.IsEnabledMessageCompanion[this.ICustomTabsCallback.ordinal()];
                if (i == 1) {
                    this.IEngagementSignalsCallback = FlutterError(Stage.INITIALIZE);
                    this.IsEnabledMessage = ColorUtilsCompanion();
                    Messages_gKt();
                } else if (i == 2) {
                    Messages_gKt();
                } else if (i == 3) {
                    IsEnabledMessage();
                } else {
                    StringBuilder sb = new StringBuilder("Unrecognized run reason: ");
                    sb.append(this.ICustomTabsCallback);
                    throw new IllegalStateException(sb.toString());
                }
                if (dataFetcher != null) {
                    dataFetcher.cleanup();
                }
                GlideTrace.IsEnabledMessage();
            } catch (CallbackException e) {
                throw e;
            } catch (Throwable th) {
                Log.isLoggable("DecodeJob", 3);
                if (this.IEngagementSignalsCallback != Stage.ENCODE) {
                    this.IEngagementSignalsCallback_Parcel.add(th);
                    ToggleMessageCompanion();
                }
                if (!this.ToggleMessageCompanion) {
                    throw th;
                }
                throw th;
            }
        } finally {
            if (dataFetcher != null) {
                dataFetcher.cleanup();
            }
            GlideTrace.IsEnabledMessage();
        }
    }

    private DataFetcherGenerator ColorUtilsCompanion() {
        int i = AnonymousClass1.ColorUtils[this.IEngagementSignalsCallback.ordinal()];
        if (i == 1) {
            return new ResourceCacheGenerator(this.ColorUtilsCompanion, this);
        }
        if (i == 2) {
            return new DataCacheGenerator(this.ColorUtilsCompanion, this);
        }
        if (i == 3) {
            return new SourceGenerator(this.ColorUtilsCompanion, this);
        }
        if (i == 4) {
            return null;
        }
        StringBuilder sb = new StringBuilder("Unrecognized stage: ");
        sb.append(this.IEngagementSignalsCallback);
        throw new IllegalStateException(sb.toString());
    }

    private void Messages_gKt() {
        this.ICustomTabsCallbackStubProxy = Thread.currentThread();
        this.ICustomTabsServiceStub = LogTime.FlutterError();
        boolean zIsEnabledMessage = false;
        while (!this.ToggleMessageCompanion && this.IsEnabledMessage != null && !(zIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage())) {
            this.IEngagementSignalsCallback = FlutterError(this.IEngagementSignalsCallback);
            this.IsEnabledMessage = ColorUtilsCompanion();
            if (this.IEngagementSignalsCallback == Stage.SOURCE) {
                this.ICustomTabsCallback = RunReason.SWITCH_TO_SOURCE_SERVICE;
                this.IsEnabledMessageCompanion.IsEnabledMessage((DecodeJob<?>) this);
                return;
            }
        }
        if ((this.IEngagementSignalsCallback == Stage.FINISHED || this.ToggleMessageCompanion) && !zIsEnabledMessage) {
            ToggleMessageCompanion();
        }
    }

    private void ToggleMessageCompanion() {
        WakelockPlusApi();
        this.IsEnabledMessageCompanion.IsEnabledMessage(new GlideException("Failed to load resource", new ArrayList(this.IEngagementSignalsCallback_Parcel)));
        if (this._BOUNDARY.IsEnabledMessageCompanion()) {
            FlutterError();
        }
    }

    private void WakelockPlusApi() {
        Throwable th;
        this.ICustomTabsServiceStubProxy.IsEnabledMessageCompanion();
        if (!this.IEngagementSignalsCallbackDefault) {
            this.IEngagementSignalsCallbackDefault = true;
            return;
        }
        if (this.IEngagementSignalsCallback_Parcel.isEmpty()) {
            th = null;
        } else {
            List<Throwable> list = this.IEngagementSignalsCallback_Parcel;
            th = list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    final Stage FlutterError(Stage stage) {
        int i = AnonymousClass1.ColorUtils[stage.ordinal()];
        if (i == 1) {
            if (this.Messages_gKt.ColorUtilsCompanion()) {
                return Stage.DATA_CACHE;
            }
            return FlutterError(Stage.DATA_CACHE);
        }
        if (i == 2) {
            return this.WakelockPlusApiCodec ? Stage.FINISHED : Stage.SOURCE;
        }
        if (i == 3 || i == 4) {
            return Stage.FINISHED;
        }
        if (i == 5) {
            if (this.Messages_gKt.ColorUtils()) {
                return Stage.RESOURCE_CACHE;
            }
            return FlutterError(Stage.RESOURCE_CACHE);
        }
        StringBuilder sb = new StringBuilder("Unrecognized stage: ");
        sb.append(stage);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    public final void ColorUtils() {
        this.ICustomTabsCallback = RunReason.SWITCH_TO_SOURCE_SERVICE;
        this.IsEnabledMessageCompanion.IsEnabledMessage((DecodeJob<?>) this);
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    public final void FlutterError(Key key, Object obj, DataFetcher<?> dataFetcher, DataSource dataSource, Key key2) {
        this.ColorUtils = key;
        this.ICustomTabsServiceDefault = obj;
        this.ICustomTabsCallback_Parcel = dataFetcher;
        this.ICustomTabsService = dataSource;
        this.ICustomTabsCallbackStub = key2;
        if (Thread.currentThread() != this.ICustomTabsCallbackStubProxy) {
            this.ICustomTabsCallback = RunReason.DECODE_DATA;
            this.IsEnabledMessageCompanion.IsEnabledMessage((DecodeJob<?>) this);
        } else {
            GlideTrace.ColorUtilsCompanion();
            try {
                IsEnabledMessage();
            } finally {
                GlideTrace.IsEnabledMessage();
            }
        }
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    public final void FlutterError(Key key, Exception exc, DataFetcher<?> dataFetcher, DataSource dataSource) {
        dataFetcher.cleanup();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        Class<?> dataClass = dataFetcher.getDataClass();
        glideException.IsEnabledMessage = key;
        glideException.IsEnabledMessageCompanion = dataSource;
        glideException.FlutterError = dataClass;
        this.IEngagementSignalsCallback_Parcel.add(glideException);
        if (Thread.currentThread() != this.ICustomTabsCallbackStubProxy) {
            this.ICustomTabsCallback = RunReason.SWITCH_TO_SOURCE_SERVICE;
            this.IsEnabledMessageCompanion.IsEnabledMessage((DecodeJob<?>) this);
        } else {
            Messages_gKt();
        }
    }

    private void IsEnabledMessage() {
        Resource<R> resourceFlutterError;
        if (Log.isLoggable("DecodeJob", 2)) {
            LogTime.IsEnabledMessage(this.ICustomTabsServiceStub);
        }
        LockedResource lockedResourceIsEnabledMessage = null;
        try {
            resourceFlutterError = FlutterError(this.ICustomTabsCallback_Parcel, this.ICustomTabsServiceDefault, this.ICustomTabsService);
        } catch (GlideException e) {
            Key key = this.ICustomTabsCallbackStub;
            DataSource dataSource = this.ICustomTabsService;
            e.IsEnabledMessage = key;
            e.IsEnabledMessageCompanion = dataSource;
            e.FlutterError = null;
            this.IEngagementSignalsCallback_Parcel.add(e);
            resourceFlutterError = null;
        }
        if (resourceFlutterError == null) {
            Messages_gKt();
            return;
        }
        DataSource dataSource2 = this.ICustomTabsService;
        if (resourceFlutterError instanceof Initializable) {
            ((Initializable) resourceFlutterError).ColorUtils();
        }
        if (this.FlutterError.FlutterError != null) {
            lockedResourceIsEnabledMessage = LockedResource.IsEnabledMessage(resourceFlutterError);
            resourceFlutterError = lockedResourceIsEnabledMessage;
        }
        WakelockPlusApi();
        this.IsEnabledMessageCompanion.IsEnabledMessage(resourceFlutterError, dataSource2);
        this.IEngagementSignalsCallback = Stage.ENCODE;
        try {
            if (this.FlutterError.FlutterError != null) {
                DeferredEncodeManager<?> deferredEncodeManager = this.FlutterError;
                DiskCacheProvider diskCacheProvider = this.WakelockPlusApi;
                Options options = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                GlideTrace.ColorUtilsCompanion();
                try {
                    diskCacheProvider.IsEnabledMessageCompanion().FlutterError(deferredEncodeManager.IsEnabledMessage, new DataCacheWriter(deferredEncodeManager.ColorUtils, deferredEncodeManager.FlutterError, options));
                    deferredEncodeManager.FlutterError.ColorUtils();
                    GlideTrace.IsEnabledMessage();
                } catch (Throwable th) {
                    deferredEncodeManager.FlutterError.ColorUtils();
                    GlideTrace.IsEnabledMessage();
                    throw th;
                }
            }
            if (this._BOUNDARY.ColorUtilsCompanion()) {
                FlutterError();
            }
        } finally {
            if (lockedResourceIsEnabledMessage != null) {
                lockedResourceIsEnabledMessage.ColorUtils();
            }
        }
    }

    private <Data> Resource<R> FlutterError(DataFetcher<?> dataFetcher, Data data, DataSource dataSource) throws GlideException {
        if (data != null) {
            try {
                long jFlutterError = LogTime.FlutterError();
                DecodeHelper<R> decodeHelper = this.ColorUtilsCompanion;
                Resource<R> resourceFlutterError = FlutterError(data, dataSource, decodeHelper.ColorUtilsCompanion.ToggleMessage.IsEnabledMessageCompanion(data.getClass(), decodeHelper.WakelockPlusApiCompanion, decodeHelper.ArtificialStackFrames));
                if (Log.isLoggable("DecodeJob", 2)) {
                    LogTime.IsEnabledMessage(jFlutterError);
                }
                return resourceFlutterError;
            } finally {
                dataFetcher.cleanup();
            }
        }
        dataFetcher.cleanup();
        return null;
    }

    private <Data, ResourceType> Resource<R> FlutterError(Data data, DataSource dataSource, LoadPath<Data, ResourceType, R> loadPath) throws GlideException {
        Options options = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (Build.VERSION.SDK_INT >= 26) {
            boolean z = dataSource == DataSource.RESOURCE_DISK_CACHE || this.ColorUtilsCompanion.FlutterError;
            Option<Boolean> option = Downsampler.FlutterError;
            Boolean bool = (Boolean) (options.IsEnabledMessage.containsKey(option) ? options.IsEnabledMessage.get(option) : option.FlutterError);
            if (bool == null || (bool.booleanValue() && !z)) {
                options = new Options();
                options.IsEnabledMessage.putAll((SimpleArrayMap<? extends Option<?>, ? extends Object>) this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage);
                options.IsEnabledMessage.put(Downsampler.FlutterError, Boolean.valueOf(z));
            }
        }
        Options options2 = options;
        DataRewinder<Data> dataRewinderIsEnabledMessageCompanion = this.WakelockPlusApiCompanion.ToggleMessage.IsEnabledMessage.IsEnabledMessageCompanion(data);
        try {
            return loadPath.ColorUtilsCompanion(dataRewinderIsEnabledMessageCompanion, options2, this._CREATION, this.ToggleMessage, new DecodeCallback(dataSource));
        } finally {
            dataRewinderIsEnabledMessageCompanion.FlutterError();
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.DecodeJob$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ColorUtils;
        static final /* synthetic */ int[] FlutterError;
        static final /* synthetic */ int[] IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[EncodeStrategy.values().length];
            FlutterError = iArr;
            try {
                iArr[EncodeStrategy.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                FlutterError[EncodeStrategy.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Stage.values().length];
            ColorUtils = iArr2;
            try {
                iArr2[Stage.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ColorUtils[Stage.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                ColorUtils[Stage.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                ColorUtils[Stage.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                ColorUtils[Stage.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[RunReason.values().length];
            IsEnabledMessageCompanion = iArr3;
            try {
                iArr3[RunReason.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                IsEnabledMessageCompanion[RunReason.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                IsEnabledMessageCompanion[RunReason.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    final class DecodeCallback<Z> implements DecodePath.DecodeCallback<Z> {
        private final DataSource ColorUtilsCompanion;

        DecodeCallback(DataSource dataSource) {
            this.ColorUtilsCompanion = dataSource;
        }

        @Override // com.bumptech.glide.load.engine.DecodePath.DecodeCallback
        public final Resource<Z> ColorUtils(Resource<Z> resource) {
            Resource<Z> resourceTransform;
            Transformation<Z> transformation;
            EncodeStrategy encodeStrategyIsEnabledMessageCompanion;
            Key dataCacheKey;
            DecodeJob decodeJob = DecodeJob.this;
            DataSource dataSource = this.ColorUtilsCompanion;
            Class<?> cls = resource.FlutterError().getClass();
            ResourceEncoder<Z> resourceEncoderIsEnabledMessageCompanion = null;
            if (dataSource != DataSource.RESOURCE_DISK_CACHE) {
                Transformation<Z> transformationIsEnabledMessage = decodeJob.ColorUtilsCompanion.IsEnabledMessage(cls);
                transformation = transformationIsEnabledMessage;
                resourceTransform = transformationIsEnabledMessage.transform(decodeJob.WakelockPlusApiCompanion, resource, decodeJob._CREATION, decodeJob.ToggleMessage);
            } else {
                resourceTransform = resource;
                transformation = null;
            }
            if (!resource.equals(resourceTransform)) {
                resource.IsEnabledMessage();
            }
            if (decodeJob.ColorUtilsCompanion.ColorUtilsCompanion.ToggleMessage.FlutterError.IsEnabledMessageCompanion(resourceTransform.ColorUtilsCompanion()) == null) {
                encodeStrategyIsEnabledMessageCompanion = EncodeStrategy.NONE;
            } else {
                resourceEncoderIsEnabledMessageCompanion = decodeJob.ColorUtilsCompanion.ColorUtilsCompanion.ToggleMessage.FlutterError.IsEnabledMessageCompanion(resourceTransform.ColorUtilsCompanion());
                if (resourceEncoderIsEnabledMessageCompanion != null) {
                    encodeStrategyIsEnabledMessageCompanion = resourceEncoderIsEnabledMessageCompanion.IsEnabledMessageCompanion(decodeJob.WakelockPlusApiCompanionExternalSyntheticLambda0);
                } else {
                    throw new Registry.NoResultEncoderAvailableException(resourceTransform.ColorUtilsCompanion());
                }
            }
            ResourceEncoder<Z> resourceEncoder = resourceEncoderIsEnabledMessageCompanion;
            DecodeHelper<R> decodeHelper = decodeJob.ColorUtilsCompanion;
            Key key = decodeJob.ColorUtils;
            List<ModelLoader.LoadData<?>> listIsEnabledMessageCompanion = decodeHelper.IsEnabledMessageCompanion();
            int size = listIsEnabledMessageCompanion.size();
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if (listIsEnabledMessageCompanion.get(i).sourceKey.equals(key)) {
                    z = true;
                    break;
                }
                i++;
            }
            if (!decodeJob.Messages_gKt.IsEnabledMessageCompanion(!z, dataSource, encodeStrategyIsEnabledMessageCompanion)) {
                return resourceTransform;
            }
            if (resourceEncoder == null) {
                throw new Registry.NoResultEncoderAvailableException(resourceTransform.FlutterError().getClass());
            }
            int i2 = AnonymousClass1.FlutterError[encodeStrategyIsEnabledMessageCompanion.ordinal()];
            if (i2 == 1) {
                dataCacheKey = new DataCacheKey(decodeJob.ColorUtils, decodeJob.ICustomTabsCallbackDefault);
            } else if (i2 == 2) {
                dataCacheKey = new ResourceCacheKey(decodeJob.ColorUtilsCompanion.ColorUtilsCompanion.IsEnabledMessageCompanion, decodeJob.ColorUtils, decodeJob.ICustomTabsCallbackDefault, decodeJob._CREATION, decodeJob.ToggleMessage, transformation, cls, decodeJob.WakelockPlusApiCompanionExternalSyntheticLambda0);
            } else {
                StringBuilder sb = new StringBuilder("Unknown strategy: ");
                sb.append(encodeStrategyIsEnabledMessageCompanion);
                throw new IllegalArgumentException(sb.toString());
            }
            LockedResource<Z> lockedResourceIsEnabledMessage = LockedResource.IsEnabledMessage(resourceTransform);
            DeferredEncodeManager<?> deferredEncodeManager = decodeJob.FlutterError;
            deferredEncodeManager.IsEnabledMessage = dataCacheKey;
            deferredEncodeManager.ColorUtils = resourceEncoder;
            deferredEncodeManager.FlutterError = lockedResourceIsEnabledMessage;
            return lockedResourceIsEnabledMessage;
        }
    }

    static class ReleaseManager {
        boolean ColorUtilsCompanion;
        boolean IsEnabledMessage;
        boolean IsEnabledMessageCompanion;

        ReleaseManager() {
        }

        final boolean IsEnabledMessageCompanion(boolean z) {
            boolean zFlutterError;
            synchronized (this) {
                this.IsEnabledMessage = true;
                zFlutterError = FlutterError(false);
            }
            return zFlutterError;
        }

        final boolean ColorUtilsCompanion() {
            boolean zFlutterError;
            synchronized (this) {
                this.ColorUtilsCompanion = true;
                zFlutterError = FlutterError(false);
            }
            return zFlutterError;
        }

        final boolean IsEnabledMessageCompanion() {
            boolean zFlutterError;
            synchronized (this) {
                this.IsEnabledMessageCompanion = true;
                zFlutterError = FlutterError(false);
            }
            return zFlutterError;
        }

        private boolean FlutterError(boolean z) {
            return (this.IsEnabledMessageCompanion || z || this.ColorUtilsCompanion) && this.IsEnabledMessage;
        }
    }

    static class DeferredEncodeManager<Z> {
        ResourceEncoder<Z> ColorUtils;
        LockedResource<Z> FlutterError;
        Key IsEnabledMessage;

        DeferredEncodeManager() {
        }
    }

    @Override // com.bumptech.glide.util.pool.FactoryPools.Poolable
    public final StateVerifier J_() {
        return this.ICustomTabsServiceStubProxy;
    }
}

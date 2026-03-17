package androidx.media3.datasource.cache;

import android.net.Uri;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSink;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.FileDataSource;
import androidx.media3.datasource.PlaceholderDataSource;
import androidx.media3.datasource.PriorityDataSource;
import androidx.media3.datasource.TeeDataSource;
import androidx.media3.datasource.TransferListener;
import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.CacheDataSink;
import androidx.media3.datasource.cache.ContentMetadata;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class CacheDataSource implements DataSource {
    private final EventListener ArtificialStackFrames;
    public final Cache ColorUtils;
    public final CacheKeyFactory ColorUtilsCompanion;
    private boolean CoroutineDebuggingKt;
    private long FlutterError;
    private DataSpec ICustomTabsCallback;
    private final boolean ICustomTabsCallbackDefault;
    private final DataSource ICustomTabsCallback_Parcel;
    private final boolean IsEnabledMessage;
    private Uri IsEnabledMessageCompanion;
    private DataSource Messages_gKt;
    private final DataSource ToggleMessage;
    private long ToggleMessageCompanion;
    private final DataSource WakelockPlusApi;
    private CacheSpan WakelockPlusApiCodec;
    private long WakelockPlusApiCompanion;
    private DataSpec WakelockPlusApiCompanionExternalSyntheticLambda0;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final boolean WakelockPlusApiCompanioncodec2;
    private long _BOUNDARY;
    private long _CREATION;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface CacheIgnoredReason {
    }

    public interface EventListener {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    /* synthetic */ CacheDataSource(Cache cache, DataSource dataSource, DataSource dataSource2, DataSink dataSink, CacheKeyFactory cacheKeyFactory, int i, PriorityTaskManager priorityTaskManager, int i2, EventListener eventListener, byte b) {
        this(cache, dataSource, dataSource2, dataSink, cacheKeyFactory, i, priorityTaskManager, i2, eventListener);
    }

    public static final class Factory implements DataSource.Factory {
        public Cache ColorUtils;
        public int ColorUtilsCompanion;
        private boolean FlutterError;
        public PriorityTaskManager IsEnabledMessage;
        private DataSource.Factory Messages_gKt;
        private int ToggleMessage;
        private EventListener WakelockPlusApi;
        private DataSink.Factory WakelockPlusApiCompanion;
        private DataSource.Factory ToggleMessageCompanion = new FileDataSource.Factory();
        public CacheKeyFactory IsEnabledMessageCompanion = CacheKeyFactory.IsEnabledMessageCompanion;

        @Override // androidx.media3.datasource.DataSource.Factory
        public final /* synthetic */ DataSource IsEnabledMessage() {
            DataSource.Factory factory = this.Messages_gKt;
            return FlutterError(factory != null ? factory.IsEnabledMessage() : null, this.ColorUtilsCompanion, this.ToggleMessage);
        }

        public final CacheDataSource ColorUtilsCompanion() {
            DataSource.Factory factory = this.Messages_gKt;
            return FlutterError(factory != null ? factory.IsEnabledMessage() : null, this.ColorUtilsCompanion | 1, -4000);
        }

        public final CacheDataSource FlutterError(DataSource dataSource, int i, int i2) {
            DataSink dataSinkColorUtilsCompanion;
            DataSink cacheDataSink;
            Cache cache = (Cache) Assertions.FlutterError(this.ColorUtils);
            if (this.FlutterError || dataSource == null) {
                dataSinkColorUtilsCompanion = null;
            } else {
                DataSink.Factory factory = this.WakelockPlusApiCompanion;
                if (factory != null) {
                    dataSinkColorUtilsCompanion = factory.ColorUtilsCompanion();
                } else {
                    CacheDataSink.Factory factory2 = new CacheDataSink.Factory();
                    factory2.FlutterError = cache;
                    cacheDataSink = new CacheDataSink((Cache) Assertions.FlutterError(factory2.FlutterError), factory2.IsEnabledMessageCompanion, factory2.ColorUtilsCompanion);
                    return new CacheDataSource(cache, dataSource, this.ToggleMessageCompanion.IsEnabledMessage(), cacheDataSink, this.IsEnabledMessageCompanion, i, this.IsEnabledMessage, i2, this.WakelockPlusApi, (byte) 0);
                }
            }
            cacheDataSink = dataSinkColorUtilsCompanion;
            return new CacheDataSource(cache, dataSource, this.ToggleMessageCompanion.IsEnabledMessage(), cacheDataSink, this.IsEnabledMessageCompanion, i, this.IsEnabledMessage, i2, this.WakelockPlusApi, (byte) 0);
        }
    }

    private CacheDataSource(Cache cache, DataSource dataSource, DataSource dataSource2, DataSink dataSink, CacheKeyFactory cacheKeyFactory, int i, PriorityTaskManager priorityTaskManager, int i2, EventListener eventListener) {
        this.ColorUtils = cache;
        this.WakelockPlusApi = dataSource2;
        this.ColorUtilsCompanion = cacheKeyFactory == null ? CacheKeyFactory.IsEnabledMessageCompanion : cacheKeyFactory;
        this.IsEnabledMessage = (i & 1) != 0;
        this.ICustomTabsCallbackDefault = (i & 2) != 0;
        this.WakelockPlusApiCompanioncodec2 = (i & 4) != 0;
        if (dataSource != null) {
            dataSource = priorityTaskManager != null ? new PriorityDataSource(dataSource, priorityTaskManager, i2) : dataSource;
            this.ICustomTabsCallback_Parcel = dataSource;
            this.ToggleMessage = dataSink != null ? new TeeDataSource(dataSource, dataSink) : null;
        } else {
            this.ICustomTabsCallback_Parcel = PlaceholderDataSource.FlutterError;
            this.ToggleMessage = null;
        }
        this.ArtificialStackFrames = eventListener;
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtils(TransferListener transferListener) {
        Assertions.FlutterError(transferListener);
        this.WakelockPlusApi.ColorUtils(transferListener);
        this.ICustomTabsCallback_Parcel.ColorUtils(transferListener);
    }

    @Override // androidx.media3.datasource.DataSource
    public final long ColorUtilsCompanion(DataSpec dataSpec) throws IOException {
        long jMin;
        try {
            String strColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(dataSpec);
            DataSpec.Builder builder = new DataSpec.Builder(dataSpec, (byte) 0);
            builder.ColorUtils = strColorUtilsCompanion;
            DataSpec dataSpecColorUtils = builder.ColorUtils();
            this.ICustomTabsCallback = dataSpecColorUtils;
            Cache cache = this.ColorUtils;
            Uri uri = dataSpecColorUtils.WakelockPlusApi;
            Uri uriFlutterError = ContentMetadata.CC.FlutterError(cache.IsEnabledMessage(strColorUtilsCompanion));
            if (uriFlutterError != null) {
                uri = uriFlutterError;
            }
            this.IsEnabledMessageCompanion = uri;
            this._BOUNDARY = dataSpec.ToggleMessage;
            boolean z = (this.ICustomTabsCallbackDefault && this.CoroutineDebuggingKt) || (this.WakelockPlusApiCompanioncodec2 && dataSpec.ToggleMessageCompanion == -1);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = z;
            if (z) {
                this.FlutterError = -1L;
            } else {
                long jIsEnabledMessageCompanion = ContentMetadata.CC.IsEnabledMessageCompanion(this.ColorUtils.IsEnabledMessage(strColorUtilsCompanion));
                this.FlutterError = jIsEnabledMessageCompanion;
                if (jIsEnabledMessageCompanion != -1) {
                    long j = jIsEnabledMessageCompanion - dataSpec.ToggleMessage;
                    this.FlutterError = j;
                    if (j < 0) {
                        throw new DataSourceException(2008);
                    }
                }
            }
            if (dataSpec.ToggleMessageCompanion != -1) {
                long j2 = this.FlutterError;
                if (j2 == -1) {
                    jMin = dataSpec.ToggleMessageCompanion;
                } else {
                    jMin = Math.min(j2, dataSpec.ToggleMessageCompanion);
                }
                this.FlutterError = jMin;
            }
            long j3 = this.FlutterError;
            if (j3 > 0 || j3 == -1) {
                IsEnabledMessageCompanion(dataSpecColorUtils, false);
            }
            return dataSpec.ToggleMessageCompanion != -1 ? dataSpec.ToggleMessageCompanion : this.FlutterError;
        } catch (Throwable th) {
            ColorUtils(th);
            throw th;
        }
    }

    @Override // androidx.media3.common.DataReader
    public final int ColorUtilsCompanion(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        if (this.FlutterError == 0) {
            return -1;
        }
        DataSpec dataSpec = (DataSpec) Assertions.FlutterError(this.ICustomTabsCallback);
        DataSpec dataSpec2 = (DataSpec) Assertions.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        try {
            if (this._BOUNDARY >= this.ToggleMessageCompanion) {
                IsEnabledMessageCompanion(dataSpec, true);
            }
            int iColorUtilsCompanion = ((DataSource) Assertions.FlutterError(this.Messages_gKt)).ColorUtilsCompanion(bArr, i, i2);
            if (iColorUtilsCompanion != -1) {
                if (this.Messages_gKt == this.WakelockPlusApi) {
                    this._CREATION += (long) iColorUtilsCompanion;
                }
                long j = iColorUtilsCompanion;
                this._BOUNDARY += j;
                this.WakelockPlusApiCompanion += j;
                long j2 = this.FlutterError;
                if (j2 != -1) {
                    this.FlutterError = j2 - j;
                }
            } else {
                if (!(!(this.Messages_gKt == this.WakelockPlusApi)) || (dataSpec2.ToggleMessageCompanion != -1 && this.WakelockPlusApiCompanion >= dataSpec2.ToggleMessageCompanion)) {
                    long j3 = this.FlutterError;
                    if (j3 > 0 || j3 == -1) {
                        IsEnabledMessage();
                        IsEnabledMessageCompanion(dataSpec, false);
                        return ColorUtilsCompanion(bArr, i, i2);
                    }
                } else {
                    String str = (String) Util.ColorUtilsCompanion(dataSpec.Messages_gKt);
                    this.FlutterError = 0L;
                    if (this.Messages_gKt == this.ToggleMessage) {
                        ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
                        ContentMetadataMutations.IsEnabledMessage(contentMetadataMutations, this._BOUNDARY);
                        this.ColorUtils.IsEnabledMessage(str, contentMetadataMutations);
                    }
                }
            }
            return iColorUtilsCompanion;
        } catch (Throwable th) {
            ColorUtils(th);
            throw th;
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtilsCompanion() throws IOException {
        this.ICustomTabsCallback = null;
        this.IsEnabledMessageCompanion = null;
        this._BOUNDARY = 0L;
        if (this.ArtificialStackFrames != null && this._CREATION > 0) {
            this.ColorUtils.FlutterError();
            this._CREATION = 0L;
        }
        try {
            IsEnabledMessage();
        } catch (Throwable th) {
            ColorUtils(th);
            throw th;
        }
    }

    private void IsEnabledMessageCompanion(DataSpec dataSpec, boolean z) throws IOException {
        CacheSpan cacheSpanIsEnabledMessage;
        long jMin;
        DataSpec dataSpecColorUtils;
        DataSource dataSource;
        DataSpec dataSpecColorUtils2;
        DataSource dataSource2;
        String str = (String) Util.ColorUtilsCompanion(dataSpec.Messages_gKt);
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            cacheSpanIsEnabledMessage = null;
        } else if (this.IsEnabledMessage) {
            try {
                cacheSpanIsEnabledMessage = this.ColorUtils.IsEnabledMessage(str, this._BOUNDARY, this.FlutterError);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            cacheSpanIsEnabledMessage = this.ColorUtils.FlutterError(str, this._BOUNDARY, this.FlutterError);
        }
        if (cacheSpanIsEnabledMessage != null) {
            if (cacheSpanIsEnabledMessage.IsEnabledMessageCompanion) {
                Uri uriFromFile = Uri.fromFile((File) Util.ColorUtilsCompanion(cacheSpanIsEnabledMessage.ColorUtils));
                long j = cacheSpanIsEnabledMessage.ToggleMessageCompanion;
                long j2 = this._BOUNDARY - j;
                long jMin2 = cacheSpanIsEnabledMessage.IsEnabledMessage - j2;
                long j3 = this.FlutterError;
                if (j3 != -1) {
                    jMin2 = Math.min(jMin2, j3);
                }
                DataSpec.Builder builder = new DataSpec.Builder(dataSpec, (byte) 0);
                builder.ToggleMessage = uriFromFile;
                builder.ToggleMessageCompanion = j;
                builder.WakelockPlusApiCompanion = j2;
                builder.WakelockPlusApi = jMin2;
                dataSpecColorUtils = builder.ColorUtils();
                dataSource = this.WakelockPlusApi;
            } else {
                if (cacheSpanIsEnabledMessage.IsEnabledMessage == -1) {
                    jMin = this.FlutterError;
                } else {
                    jMin = cacheSpanIsEnabledMessage.IsEnabledMessage;
                    long j4 = this.FlutterError;
                    if (j4 != -1) {
                        jMin = Math.min(jMin, j4);
                    }
                }
                DataSpec.Builder builder2 = new DataSpec.Builder(dataSpec, (byte) 0);
                builder2.WakelockPlusApiCompanion = this._BOUNDARY;
                builder2.WakelockPlusApi = jMin;
                dataSpecColorUtils = builder2.ColorUtils();
                dataSource = this.ToggleMessage;
                if (dataSource == null) {
                    dataSource = this.ICustomTabsCallback_Parcel;
                    this.ColorUtils.ColorUtilsCompanion(cacheSpanIsEnabledMessage);
                    cacheSpanIsEnabledMessage = null;
                }
            }
            DataSource dataSource3 = dataSource;
            dataSpecColorUtils2 = dataSpecColorUtils;
            dataSource2 = dataSource3;
        } else {
            dataSource2 = this.ICustomTabsCallback_Parcel;
            DataSpec.Builder builder3 = new DataSpec.Builder(dataSpec, (byte) 0);
            builder3.WakelockPlusApiCompanion = this._BOUNDARY;
            builder3.WakelockPlusApi = this.FlutterError;
            dataSpecColorUtils2 = builder3.ColorUtils();
        }
        this.ToggleMessageCompanion = (this.WakelockPlusApiCompanionExternalSyntheticLambda1 || dataSource2 != this.ICustomTabsCallback_Parcel) ? Long.MAX_VALUE : this._BOUNDARY + 102400;
        if (z) {
            Assertions.FlutterError(this.Messages_gKt == this.ICustomTabsCallback_Parcel);
            if (dataSource2 == this.ICustomTabsCallback_Parcel) {
                return;
            }
            try {
                IsEnabledMessage();
            } finally {
            }
        }
        if (cacheSpanIsEnabledMessage != null && (!cacheSpanIsEnabledMessage.IsEnabledMessageCompanion)) {
            this.WakelockPlusApiCodec = cacheSpanIsEnabledMessage;
        }
        this.Messages_gKt = dataSource2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = dataSpecColorUtils2;
        this.WakelockPlusApiCompanion = 0L;
        long jColorUtilsCompanion = dataSource2.ColorUtilsCompanion(dataSpecColorUtils2);
        ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
        if (dataSpecColorUtils2.ToggleMessageCompanion == -1 && jColorUtilsCompanion != -1) {
            this.FlutterError = jColorUtilsCompanion;
            ContentMetadataMutations.IsEnabledMessage(contentMetadataMutations, this._BOUNDARY + jColorUtilsCompanion);
        }
        if (!(this.Messages_gKt == this.WakelockPlusApi)) {
            this.IsEnabledMessageCompanion = dataSource2.IsEnabledMessageCompanion();
            ContentMetadataMutations.ColorUtilsCompanion(contentMetadataMutations, dataSpec.WakelockPlusApi.equals(this.IsEnabledMessageCompanion) ^ true ? this.IsEnabledMessageCompanion : null);
        }
        if (this.Messages_gKt == this.ToggleMessage) {
            this.ColorUtils.IsEnabledMessage(str, contentMetadataMutations);
        }
    }

    private void IsEnabledMessage() throws IOException {
        DataSource dataSource = this.Messages_gKt;
        if (dataSource == null) {
            return;
        }
        try {
            dataSource.ColorUtilsCompanion();
        } finally {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
            this.Messages_gKt = null;
            CacheSpan cacheSpan = this.WakelockPlusApiCodec;
            if (cacheSpan != null) {
                this.ColorUtils.ColorUtilsCompanion(cacheSpan);
                this.WakelockPlusApiCodec = null;
            }
        }
    }

    private void ColorUtils(Throwable th) {
        if (this.Messages_gKt == this.WakelockPlusApi || (th instanceof Cache.CacheException)) {
            this.CoroutineDebuggingKt = true;
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public final Map<String, List<String>> ColorUtils() {
        if (!(this.Messages_gKt == this.WakelockPlusApi)) {
            return this.ICustomTabsCallback_Parcel.ColorUtils();
        }
        return Collections.emptyMap();
    }

    @Override // androidx.media3.datasource.DataSource
    public final Uri IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}

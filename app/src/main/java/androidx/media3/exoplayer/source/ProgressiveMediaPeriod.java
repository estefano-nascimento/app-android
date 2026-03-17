package androidx.media3.exoplayer.source;

import android.net.Uri;
import android.os.Handler;
import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.StatsDataSource;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.source.IcyDataSource;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.SampleQueue;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.extractor.DiscardingTrackOutput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ForwardingSeekMap;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.android.recaptcha.RecaptchaDefinitions;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class ProgressiveMediaPeriod implements MediaPeriod, ExtractorOutput, Loader.Callback<ExtractingLoadable>, Loader.ReleaseCallback, SampleQueue.UpstreamFormatChangedListener {
    private static final Map<String, String> CoroutineDebuggingKt;
    private static final Format _CREATION;
    boolean ArtificialStackFrames;
    long ColorUtils;
    private final String ICustomTabsCallback;
    private final long ICustomTabsCallbackDefault;
    private final DataSource ICustomTabsCallbackStub;
    private final DrmSessionManager ICustomTabsCallbackStubProxy;
    private final DrmSessionEventListener.EventDispatcher ICustomTabsCallback_Parcel;
    private int ICustomTabsService;
    private int ICustomTabsServiceDefault;
    private boolean ICustomTabsService_Parcel;
    private long IEngagementSignalsCallback;
    private boolean IEngagementSignalsCallbackDefault;
    private final MediaSourceEventListener.EventDispatcher IEngagementSignalsCallbackStub;
    private boolean IPostMessageService;
    private boolean IPostMessageServiceDefault;
    private boolean IPostMessageService_Parcel;
    private final ProgressiveMediaExtractor ITrustedWebActivityCallback;
    private boolean ITrustedWebActivityCallbackDefault;
    private final Uri ITrustedWebActivityCallbackStubProxy;
    private TrackState ITrustedWebActivityCallback_Parcel;
    private final long ITrustedWebActivityServiceDefault;
    IcyHeaders IsEnabledMessage;
    MediaPeriod.Callback IsEnabledMessageCompanion;
    final Listener Messages_gKt;
    boolean ToggleMessageCompanion;
    boolean WakelockPlusApi;
    final LoadErrorHandlingPolicy WakelockPlusApiCompanion;
    boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    SeekMap WakelockPlusApiCompanionExternalSyntheticLambda1;
    boolean WakelockPlusApiCompanioncodec2;
    private final Allocator _BOUNDARY;
    final Loader ToggleMessage = new Loader("ProgressiveMediaPeriod");
    private final ConditionVariable ICustomTabsServiceStub = new ConditionVariable();
    private final Runnable ICustomTabsServiceStubProxy = new Runnable() { // from class: androidx.media3.exoplayer.source.ProgressiveMediaPeriod$$ExternalSyntheticLambda0
        @Override // java.lang.Runnable
        public final void run() {
            this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0();
        }
    };
    private final Runnable IEngagementSignalsCallback_Parcel = new Runnable() { // from class: androidx.media3.exoplayer.source.ProgressiveMediaPeriod$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() {
            ProgressiveMediaPeriod progressiveMediaPeriod = this.FlutterError;
            if (progressiveMediaPeriod.WakelockPlusApiCompanioncodec2) {
                return;
            }
            ((MediaPeriod.Callback) Assertions.FlutterError(progressiveMediaPeriod.IsEnabledMessageCompanion)).ColorUtilsCompanion(progressiveMediaPeriod);
        }
    };
    final Handler ColorUtilsCompanion = Util.IsEnabledMessageCompanion();
    private TrackId[] IPostMessageServiceStubProxy = new TrackId[0];
    SampleQueue[] WakelockPlusApiCodec = new SampleQueue[0];
    private long IPostMessageServiceStub = C.TIME_UNSET;
    int FlutterError = 1;

    interface Listener {
        void ColorUtilsCompanion(long j, boolean z, boolean z2);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final void IsEnabledMessageCompanion(long j) {
    }

    static /* synthetic */ long IsEnabledMessageCompanion(ProgressiveMediaPeriod progressiveMediaPeriod) {
        return progressiveMediaPeriod.ColorUtilsCompanion(true);
    }

    static /* synthetic */ void WakelockPlusApi(final ProgressiveMediaPeriod progressiveMediaPeriod) {
        progressiveMediaPeriod.ColorUtilsCompanion.post(new Runnable() { // from class: androidx.media3.exoplayer.source.ProgressiveMediaPeriod$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.ColorUtilsCompanion.WakelockPlusApi = true;
            }
        });
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    public final /* synthetic */ void ColorUtils(Loader.Loadable loadable, long j, long j2) {
        SeekMap seekMap;
        ExtractingLoadable extractingLoadable = (ExtractingLoadable) loadable;
        if (this.ColorUtils == C.TIME_UNSET && (seekMap = this.WakelockPlusApiCompanionExternalSyntheticLambda1) != null) {
            boolean zColorUtilsCompanion = seekMap.ColorUtilsCompanion();
            long jColorUtilsCompanion = ColorUtilsCompanion(true);
            long j3 = jColorUtilsCompanion == Long.MIN_VALUE ? 0L : jColorUtilsCompanion + RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT;
            this.ColorUtils = j3;
            this.Messages_gKt.ColorUtilsCompanion(j3, zColorUtilsCompanion, this.ToggleMessageCompanion);
        }
        StatsDataSource statsDataSource = extractingLoadable.ColorUtils;
        LoadEventInfo loadEventInfo = new LoadEventInfo(extractingLoadable.ToggleMessage, extractingLoadable.ColorUtilsCompanion, statsDataSource.IsEnabledMessageCompanion, statsDataSource.IsEnabledMessage, j, j2, statsDataSource.ColorUtilsCompanion);
        LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.WakelockPlusApiCompanion;
        long unused = extractingLoadable.ToggleMessage;
        loadErrorHandlingPolicy.ColorUtils();
        this.IEngagementSignalsCallbackStub.ColorUtilsCompanion(loadEventInfo, 1, -1, null, 0, null, extractingLoadable.ArtificialStackFrames, this.ColorUtils);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
        ((MediaPeriod.Callback) Assertions.FlutterError(this.IsEnabledMessageCompanion)).ColorUtilsCompanion(this);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    public final /* synthetic */ void IsEnabledMessage(Loader.Loadable loadable, long j, long j2, boolean z) {
        ExtractingLoadable extractingLoadable = (ExtractingLoadable) loadable;
        StatsDataSource statsDataSource = extractingLoadable.ColorUtils;
        LoadEventInfo loadEventInfo = new LoadEventInfo(extractingLoadable.ToggleMessage, extractingLoadable.ColorUtilsCompanion, statsDataSource.IsEnabledMessageCompanion, statsDataSource.IsEnabledMessage, j, j2, statsDataSource.ColorUtilsCompanion);
        LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.WakelockPlusApiCompanion;
        long unused = extractingLoadable.ToggleMessage;
        loadErrorHandlingPolicy.ColorUtils();
        this.IEngagementSignalsCallbackStub.ColorUtils(loadEventInfo, 1, -1, null, 0, null, extractingLoadable.ArtificialStackFrames, this.ColorUtils);
        if (z) {
            return;
        }
        for (SampleQueue sampleQueue : this.WakelockPlusApiCodec) {
            sampleQueue.ICustomTabsCallback();
        }
        if (this.ICustomTabsService > 0) {
            ((MediaPeriod.Callback) Assertions.FlutterError(this.IsEnabledMessageCompanion)).ColorUtilsCompanion(this);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    public final /* synthetic */ Loader.LoadErrorAction IsEnabledMessageCompanion(Loader.Loadable loadable, long j, long j2, IOException iOException, int i) {
        Loader.LoadErrorAction loadErrorActionFlutterError;
        SeekMap seekMap;
        ExtractingLoadable extractingLoadable = (ExtractingLoadable) loadable;
        StatsDataSource statsDataSource = extractingLoadable.ColorUtils;
        LoadEventInfo loadEventInfo = new LoadEventInfo(extractingLoadable.ToggleMessage, extractingLoadable.ColorUtilsCompanion, statsDataSource.IsEnabledMessageCompanion, statsDataSource.IsEnabledMessage, j, j2, statsDataSource.ColorUtilsCompanion);
        long jFlutterError = this.WakelockPlusApiCompanion.FlutterError(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(1, -1, null, 0, null, Util.ColorUtils(extractingLoadable.ArtificialStackFrames), Util.ColorUtils(this.ColorUtils)), iOException, i));
        if (jFlutterError == C.TIME_UNSET) {
            loadErrorActionFlutterError = Loader.FlutterError;
        } else {
            int iWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
            boolean z = iWakelockPlusApiCompanionExternalSyntheticLambda1 > this.ICustomTabsServiceDefault;
            if (this.WakelockPlusApi || !((seekMap = this.WakelockPlusApiCompanionExternalSyntheticLambda1) == null || seekMap.FlutterError() == C.TIME_UNSET)) {
                this.ICustomTabsServiceDefault = iWakelockPlusApiCompanionExternalSyntheticLambda1;
            } else if (this.ArtificialStackFrames && !ArtificialStackFrames()) {
                this.IPostMessageService = true;
                loadErrorActionFlutterError = Loader.ColorUtilsCompanion;
            } else {
                this.IPostMessageServiceDefault = this.ArtificialStackFrames;
                this.IEngagementSignalsCallback = 0L;
                this.ICustomTabsServiceDefault = 0;
                for (SampleQueue sampleQueue : this.WakelockPlusApiCodec) {
                    sampleQueue.ICustomTabsCallback();
                }
                ExtractingLoadable.ColorUtilsCompanion(extractingLoadable, 0L, 0L);
            }
            loadErrorActionFlutterError = Loader.FlutterError(z, jFlutterError);
        }
        int i2 = loadErrorActionFlutterError.IsEnabledMessageCompanion;
        boolean z2 = !(i2 == 0 || i2 == 1);
        this.IEngagementSignalsCallbackStub.IsEnabledMessage(loadEventInfo, 1, -1, null, 0, null, extractingLoadable.ArtificialStackFrames, this.ColorUtils, iOException, z2);
        if (z2) {
            LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.WakelockPlusApiCompanion;
            long unused = extractingLoadable.ToggleMessage;
            loadErrorHandlingPolicy.ColorUtils();
        }
        return loadErrorActionFlutterError;
    }

    public ProgressiveMediaPeriod(Uri uri, DataSource dataSource, ProgressiveMediaExtractor progressiveMediaExtractor, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2, Listener listener, Allocator allocator, String str, int i, long j) {
        this.ITrustedWebActivityCallbackStubProxy = uri;
        this.ICustomTabsCallbackStub = dataSource;
        this.ICustomTabsCallbackStubProxy = drmSessionManager;
        this.ICustomTabsCallback_Parcel = eventDispatcher;
        this.WakelockPlusApiCompanion = loadErrorHandlingPolicy;
        this.IEngagementSignalsCallbackStub = eventDispatcher2;
        this.Messages_gKt = listener;
        this._BOUNDARY = allocator;
        this.ICustomTabsCallback = str;
        this.ICustomTabsCallbackDefault = i;
        this.ITrustedWebActivityCallback = progressiveMediaExtractor;
        this.ITrustedWebActivityServiceDefault = j;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.ReleaseCallback
    public final void WakelockPlusApiCompanion() {
        for (SampleQueue sampleQueue : this.WakelockPlusApiCodec) {
            sampleQueue.CoroutineDebuggingKt();
        }
        this.ITrustedWebActivityCallback.ColorUtils();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void IsEnabledMessage(MediaPeriod.Callback callback, long j) {
        this.IsEnabledMessageCompanion = callback;
        this.ICustomTabsServiceStub.IsEnabledMessageCompanion();
        WakelockPlusApiCompanioncodec2();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void IsEnabledMessageCompanion() throws IOException {
        this.ToggleMessage.FlutterError(this.WakelockPlusApiCompanion.ColorUtilsCompanion(this.FlutterError));
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 && !this.ArtificialStackFrames) {
            throw ParserException.ColorUtils("Loading finished before preparation is complete.", null);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final TrackGroupArray FlutterError() {
        Assertions.FlutterError(this.ArtificialStackFrames);
        Assertions.FlutterError(this.ITrustedWebActivityCallback_Parcel);
        Assertions.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        return this.ITrustedWebActivityCallback_Parcel.FlutterError;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long IsEnabledMessageCompanion(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        ExoTrackSelection exoTrackSelection;
        Assertions.FlutterError(this.ArtificialStackFrames);
        Assertions.FlutterError(this.ITrustedWebActivityCallback_Parcel);
        Assertions.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        TrackGroupArray trackGroupArray = this.ITrustedWebActivityCallback_Parcel.FlutterError;
        boolean[] zArr3 = this.ITrustedWebActivityCallback_Parcel.IsEnabledMessage;
        int i = this.ICustomTabsService;
        int i2 = 0;
        for (int i3 = 0; i3 < exoTrackSelectionArr.length; i3++) {
            SampleStream sampleStream = sampleStreamArr[i3];
            if (sampleStream != null && (exoTrackSelectionArr[i3] == null || !zArr[i3])) {
                int i4 = ((SampleStreamImpl) sampleStream).ColorUtilsCompanion;
                Assertions.FlutterError(zArr3[i4]);
                this.ICustomTabsService--;
                zArr3[i4] = false;
                sampleStreamArr[i3] = null;
            }
        }
        boolean z = !this.IPostMessageService_Parcel ? j == 0 || this.IEngagementSignalsCallbackDefault : i != 0;
        for (int i5 = 0; i5 < exoTrackSelectionArr.length; i5++) {
            if (sampleStreamArr[i5] == null && (exoTrackSelection = exoTrackSelectionArr[i5]) != null) {
                Assertions.FlutterError(exoTrackSelection.Messages_gKt() == 1);
                Assertions.FlutterError(exoTrackSelection.ColorUtils(0) == 0);
                int iIndexOf = trackGroupArray.ColorUtils.indexOf(exoTrackSelection.ToggleMessageCompanion());
                if (iIndexOf < 0) {
                    iIndexOf = -1;
                }
                Assertions.FlutterError(!zArr3[iIndexOf]);
                this.ICustomTabsService++;
                zArr3[iIndexOf] = true;
                sampleStreamArr[i5] = new SampleStreamImpl(iIndexOf);
                zArr2[i5] = true;
                if (!z) {
                    SampleQueue sampleQueue = this.WakelockPlusApiCodec[iIndexOf];
                    z = (sampleQueue.ToggleMessage() == 0 || sampleQueue.IsEnabledMessage(j, true)) ? false : true;
                }
            }
        }
        if (this.ICustomTabsService == 0) {
            this.IPostMessageService = false;
            this.IPostMessageServiceDefault = false;
            if (this.ToggleMessage.IsEnabledMessage != null) {
                for (SampleQueue sampleQueue2 : this.WakelockPlusApiCodec) {
                    sampleQueue2.ColorUtils();
                }
                ((Loader.LoadTask) Assertions.IsEnabledMessageCompanion(this.ToggleMessage.IsEnabledMessage)).ColorUtils(false);
            } else {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
                SampleQueue[] sampleQueueArr = this.WakelockPlusApiCodec;
                int length = sampleQueueArr.length;
                while (i2 < length) {
                    sampleQueueArr[i2].ICustomTabsCallback();
                    i2++;
                }
            }
        } else if (z) {
            j = IsEnabledMessage(j);
            while (i2 < sampleStreamArr.length) {
                if (sampleStreamArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.IPostMessageService_Parcel = true;
        return j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void ColorUtilsCompanion(long j, boolean z) {
        if (this.IEngagementSignalsCallbackDefault) {
            return;
        }
        Assertions.FlutterError(this.ArtificialStackFrames);
        Assertions.FlutterError(this.ITrustedWebActivityCallback_Parcel);
        Assertions.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        if (this.IPostMessageServiceStub != C.TIME_UNSET) {
            return;
        }
        boolean[] zArr = this.ITrustedWebActivityCallback_Parcel.IsEnabledMessage;
        int length = this.WakelockPlusApiCodec.length;
        for (int i = 0; i < length; i++) {
            this.WakelockPlusApiCodec[i].ColorUtilsCompanion(j, z, zArr[i]);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final long IsEnabledMessage() {
        return ColorUtils();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long ToggleMessageCompanion() {
        if (!this.IPostMessageServiceDefault) {
            return C.TIME_UNSET;
        }
        if (!this.WakelockPlusApiCompanionExternalSyntheticLambda0 && WakelockPlusApiCompanionExternalSyntheticLambda1() <= this.ICustomTabsServiceDefault) {
            return C.TIME_UNSET;
        }
        this.IPostMessageServiceDefault = false;
        return this.IEngagementSignalsCallback;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final long ColorUtils() {
        long jColorUtilsCompanion;
        Assertions.FlutterError(this.ArtificialStackFrames);
        Assertions.FlutterError(this.ITrustedWebActivityCallback_Parcel);
        Assertions.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 || this.ICustomTabsService == 0) {
            return Long.MIN_VALUE;
        }
        long j = this.IPostMessageServiceStub;
        if (j != C.TIME_UNSET) {
            return j;
        }
        if (this.ICustomTabsService_Parcel) {
            int length = this.WakelockPlusApiCodec.length;
            jColorUtilsCompanion = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                if (this.ITrustedWebActivityCallback_Parcel.IsEnabledMessageCompanion[i] && this.ITrustedWebActivityCallback_Parcel.IsEnabledMessage[i] && !this.WakelockPlusApiCodec[i].WakelockPlusApiCodec()) {
                    jColorUtilsCompanion = Math.min(jColorUtilsCompanion, this.WakelockPlusApiCodec[i].WakelockPlusApi());
                }
            }
        } else {
            jColorUtilsCompanion = Long.MAX_VALUE;
        }
        if (jColorUtilsCompanion == Long.MAX_VALUE) {
            jColorUtilsCompanion = ColorUtilsCompanion(false);
        }
        return jColorUtilsCompanion == Long.MIN_VALUE ? this.IEngagementSignalsCallback : jColorUtilsCompanion;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long IsEnabledMessage(long j) {
        boolean zIsEnabledMessage;
        Assertions.FlutterError(this.ArtificialStackFrames);
        Assertions.FlutterError(this.ITrustedWebActivityCallback_Parcel);
        Assertions.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        boolean[] zArr = this.ITrustedWebActivityCallback_Parcel.IsEnabledMessageCompanion;
        if (!this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion()) {
            j = 0;
        }
        this.IPostMessageServiceDefault = false;
        this.IEngagementSignalsCallback = j;
        if (this.IPostMessageServiceStub != C.TIME_UNSET) {
            this.IPostMessageServiceStub = j;
            return j;
        }
        if (this.FlutterError != 7 && (this.WakelockPlusApiCompanionExternalSyntheticLambda0 || this.ToggleMessage.IsEnabledMessage != null)) {
            int length = this.WakelockPlusApiCodec.length;
            for (int i = 0; i < length; i++) {
                SampleQueue sampleQueue = this.WakelockPlusApiCodec[i];
                if (this.IEngagementSignalsCallbackDefault) {
                    zIsEnabledMessage = sampleQueue.ColorUtilsCompanion(sampleQueue.IsEnabledMessageCompanion());
                } else {
                    zIsEnabledMessage = sampleQueue.IsEnabledMessage(j, false);
                }
                if (zIsEnabledMessage || (!zArr[i] && this.ICustomTabsService_Parcel)) {
                }
            }
            return j;
        }
        this.IPostMessageService = false;
        this.IPostMessageServiceStub = j;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
        if (this.ToggleMessage.IsEnabledMessage != null) {
            for (SampleQueue sampleQueue2 : this.WakelockPlusApiCodec) {
                sampleQueue2.ColorUtils();
            }
            ((Loader.LoadTask) Assertions.IsEnabledMessageCompanion(this.ToggleMessage.IsEnabledMessage)).ColorUtils(false);
        } else {
            this.ToggleMessage.Messages_gKt = null;
            for (SampleQueue sampleQueue3 : this.WakelockPlusApiCodec) {
                sampleQueue3.ICustomTabsCallback();
            }
        }
        return j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long FlutterError(long j, SeekParameters seekParameters) {
        Assertions.FlutterError(this.ArtificialStackFrames);
        Assertions.FlutterError(this.ITrustedWebActivityCallback_Parcel);
        Assertions.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        if (!this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion()) {
            return 0L;
        }
        SeekMap.SeekPoints seekPointsColorUtils = this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(j);
        return seekParameters.ColorUtilsCompanion(j, seekPointsColorUtils.ColorUtils.ColorUtilsCompanion, seekPointsColorUtils.IsEnabledMessage.ColorUtilsCompanion);
    }

    final void IsEnabledMessage(int i) {
        Assertions.FlutterError(this.ArtificialStackFrames);
        Assertions.FlutterError(this.ITrustedWebActivityCallback_Parcel);
        Assertions.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        boolean[] zArr = this.ITrustedWebActivityCallback_Parcel.ColorUtilsCompanion;
        if (zArr[i]) {
            return;
        }
        Format format = this.ITrustedWebActivityCallback_Parcel.FlutterError.ColorUtils.get(i).IsEnabledMessageCompanion[0];
        this.IEngagementSignalsCallbackStub.ColorUtils(new MediaLoadData(1, MimeTypes.IsEnabledMessageCompanion(format.MediaBrowserCompatApi21Impl), format, 0, null, Util.ColorUtils(this.IEngagementSignalsCallback), C.TIME_UNSET));
        zArr[i] = true;
    }

    final void ColorUtilsCompanion(int i) {
        Assertions.FlutterError(this.ArtificialStackFrames);
        Assertions.FlutterError(this.ITrustedWebActivityCallback_Parcel);
        Assertions.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        boolean[] zArr = this.ITrustedWebActivityCallback_Parcel.IsEnabledMessageCompanion;
        if (this.IPostMessageService && zArr[i]) {
            if (this.WakelockPlusApiCodec[i].IsEnabledMessage(false)) {
                return;
            }
            this.IPostMessageServiceStub = 0L;
            this.IPostMessageService = false;
            this.IPostMessageServiceDefault = true;
            this.IEngagementSignalsCallback = 0L;
            this.ICustomTabsServiceDefault = 0;
            for (SampleQueue sampleQueue : this.WakelockPlusApiCodec) {
                sampleQueue.ICustomTabsCallback();
            }
            ((MediaPeriod.Callback) Assertions.FlutterError(this.IsEnabledMessageCompanion)).ColorUtilsCompanion(this);
        }
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public final TrackOutput IsEnabledMessage(int i, int i2) {
        return IsEnabledMessage(new TrackId(i, false));
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public final void ColorUtilsCompanion() {
        this.ITrustedWebActivityCallbackDefault = true;
        this.ColorUtilsCompanion.post(this.ICustomTabsServiceStubProxy);
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public final void IsEnabledMessageCompanion(final SeekMap seekMap) {
        this.ColorUtilsCompanion.post(new Runnable() { // from class: androidx.media3.exoplayer.source.ProgressiveMediaPeriod$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                ProgressiveMediaPeriod progressiveMediaPeriod = this.ColorUtilsCompanion;
                SeekMap seekMap2 = seekMap;
                progressiveMediaPeriod.WakelockPlusApiCompanionExternalSyntheticLambda1 = progressiveMediaPeriod.IsEnabledMessage == null ? seekMap2 : new SeekMap.Unseekable(C.TIME_UNSET);
                progressiveMediaPeriod.ColorUtils = seekMap2.FlutterError();
                boolean z = !progressiveMediaPeriod.WakelockPlusApi && seekMap2.FlutterError() == C.TIME_UNSET;
                progressiveMediaPeriod.ToggleMessageCompanion = z;
                progressiveMediaPeriod.FlutterError = z ? 7 : 1;
                if (progressiveMediaPeriod.ArtificialStackFrames) {
                    progressiveMediaPeriod.Messages_gKt.ColorUtilsCompanion(progressiveMediaPeriod.ColorUtils, seekMap2.ColorUtilsCompanion(), progressiveMediaPeriod.ToggleMessageCompanion);
                } else {
                    progressiveMediaPeriod.WakelockPlusApiCompanionExternalSyntheticLambda0();
                }
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.SampleQueue.UpstreamFormatChangedListener
    public final void ToggleMessage() {
        this.ColorUtilsCompanion.post(this.ICustomTabsServiceStubProxy);
    }

    final TrackOutput IsEnabledMessage(TrackId trackId) {
        int length = this.WakelockPlusApiCodec.length;
        for (int i = 0; i < length; i++) {
            if (trackId.equals(this.IPostMessageServiceStubProxy[i])) {
                return this.WakelockPlusApiCodec[i];
            }
        }
        if (this.ITrustedWebActivityCallbackDefault) {
            StringBuilder sb = new StringBuilder("Extractor added new track (id=");
            sb.append(trackId.IsEnabledMessage);
            sb.append(") after finishing tracks.");
            Log.ColorUtils("ProgressiveMediaPeriod", sb.toString());
            return new DiscardingTrackOutput();
        }
        SampleQueue sampleQueueIsEnabledMessageCompanion = SampleQueue.IsEnabledMessageCompanion(this._BOUNDARY, this.ICustomTabsCallbackStubProxy, this.ICustomTabsCallback_Parcel);
        sampleQueueIsEnabledMessageCompanion.IsEnabledMessage(this);
        int i2 = length + 1;
        TrackId[] trackIdArr = (TrackId[]) Arrays.copyOf(this.IPostMessageServiceStubProxy, i2);
        trackIdArr[length] = trackId;
        this.IPostMessageServiceStubProxy = (TrackId[]) Util.IsEnabledMessageCompanion(trackIdArr);
        SampleQueue[] sampleQueueArr = (SampleQueue[]) Arrays.copyOf(this.WakelockPlusApiCodec, i2);
        sampleQueueArr[length] = sampleQueueIsEnabledMessageCompanion;
        this.WakelockPlusApiCodec = (SampleQueue[]) Util.IsEnabledMessageCompanion(sampleQueueArr);
        return sampleQueueIsEnabledMessageCompanion;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        if (this.WakelockPlusApiCompanioncodec2 || this.ArtificialStackFrames || !this.ITrustedWebActivityCallbackDefault || this.WakelockPlusApiCompanionExternalSyntheticLambda1 == null) {
            return;
        }
        for (SampleQueue sampleQueue : this.WakelockPlusApiCodec) {
            if (sampleQueue.Messages_gKt() == null) {
                return;
            }
        }
        this.ICustomTabsServiceStub.IsEnabledMessage();
        int length = this.WakelockPlusApiCodec.length;
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            Format format = (Format) Assertions.FlutterError(this.WakelockPlusApiCodec[i].Messages_gKt());
            String str = format.MediaBrowserCompatApi21Impl;
            boolean zWakelockPlusApi = MimeTypes.WakelockPlusApi(str);
            boolean z = zWakelockPlusApi || MimeTypes.WakelockPlusApiCompanion(str);
            zArr[i] = z;
            this.ICustomTabsService_Parcel = z | this.ICustomTabsService_Parcel;
            this.IEngagementSignalsCallbackDefault = this.ITrustedWebActivityServiceDefault != C.TIME_UNSET && length == 1 && MimeTypes.Messages_gKt(str);
            IcyHeaders icyHeaders = this.IsEnabledMessage;
            if (icyHeaders != null) {
                if (zWakelockPlusApi || this.IPostMessageServiceStubProxy[i].ColorUtils) {
                    Metadata metadata = format.INotificationSideChannelStubProxy;
                    Metadata metadata2 = metadata == null ? new Metadata(icyHeaders) : metadata.IsEnabledMessageCompanion(icyHeaders);
                    Format.Builder builder = new Format.Builder(format, (byte) 0);
                    builder.ICustomTabsCallbackStub = metadata2;
                    format = new Format(builder, (byte) 0);
                }
                if (zWakelockPlusApi && format.IEngagementSignalsCallback_Parcel == -1 && format.IconCompatParcelizer == -1 && icyHeaders.bitrate != -1) {
                    Format.Builder builder2 = new Format.Builder(format, (byte) 0);
                    builder2.IsEnabledMessageCompanion = icyHeaders.bitrate;
                    format = new Format(builder2, (byte) 0);
                }
            }
            int iIsEnabledMessage = this.ICustomTabsCallbackStubProxy.IsEnabledMessage(format);
            Format.Builder builder3 = new Format.Builder(format, (byte) 0);
            builder3.ToggleMessageCompanion = iIsEnabledMessage;
            trackGroupArr[i] = new TrackGroup(Integer.toString(i), new Format(builder3, (byte) 0));
        }
        this.ITrustedWebActivityCallback_Parcel = new TrackState(new TrackGroupArray(trackGroupArr), zArr);
        if (this.IEngagementSignalsCallbackDefault && this.ColorUtils == C.TIME_UNSET) {
            this.ColorUtils = this.ITrustedWebActivityServiceDefault;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new ForwardingSeekMap(this.WakelockPlusApiCompanionExternalSyntheticLambda1) { // from class: androidx.media3.exoplayer.source.ProgressiveMediaPeriod.1
                @Override // androidx.media3.extractor.ForwardingSeekMap, androidx.media3.extractor.SeekMap
                public final long FlutterError() {
                    return ProgressiveMediaPeriod.this.ColorUtils;
                }
            };
        }
        this.Messages_gKt.ColorUtilsCompanion(this.ColorUtils, this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(), this.ToggleMessageCompanion);
        this.ArtificialStackFrames = true;
        ((MediaPeriod.Callback) Assertions.FlutterError(this.IsEnabledMessageCompanion)).ColorUtilsCompanion((MediaPeriod) this);
    }

    private void WakelockPlusApiCompanioncodec2() {
        ExtractingLoadable extractingLoadable = new ExtractingLoadable(this.ITrustedWebActivityCallbackStubProxy, this.ICustomTabsCallbackStub, this.ITrustedWebActivityCallback, this, this.ICustomTabsServiceStub);
        if (this.ArtificialStackFrames) {
            Assertions.FlutterError(this.IPostMessageServiceStub != C.TIME_UNSET);
            long j = this.ColorUtils;
            if (j != C.TIME_UNSET && this.IPostMessageServiceStub > j) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
                this.IPostMessageServiceStub = C.TIME_UNSET;
                return;
            }
            ExtractingLoadable.ColorUtilsCompanion(extractingLoadable, ((SeekMap) Assertions.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda1)).ColorUtils(this.IPostMessageServiceStub).ColorUtils.ColorUtils, this.IPostMessageServiceStub);
            for (SampleQueue sampleQueue : this.WakelockPlusApiCodec) {
                sampleQueue.ColorUtils(this.IPostMessageServiceStub);
            }
            this.IPostMessageServiceStub = C.TIME_UNSET;
        }
        this.ICustomTabsServiceDefault = WakelockPlusApiCompanionExternalSyntheticLambda1();
        this.IEngagementSignalsCallbackStub.IsEnabledMessageCompanion(new LoadEventInfo(extractingLoadable.ToggleMessage, extractingLoadable.ColorUtilsCompanion, this.ToggleMessage.IsEnabledMessage(extractingLoadable, this, this.WakelockPlusApiCompanion.ColorUtilsCompanion(this.FlutterError))), 1, -1, null, 0, null, extractingLoadable.ArtificialStackFrames, this.ColorUtils);
    }

    private int WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int iWakelockPlusApiCompanion = 0;
        for (SampleQueue sampleQueue : this.WakelockPlusApiCodec) {
            iWakelockPlusApiCompanion += sampleQueue.WakelockPlusApiCompanion();
        }
        return iWakelockPlusApiCompanion;
    }

    private long ColorUtilsCompanion(boolean z) {
        long jMax = Long.MIN_VALUE;
        for (int i = 0; i < this.WakelockPlusApiCodec.length; i++) {
            if (z || ((TrackState) Assertions.FlutterError(this.ITrustedWebActivityCallback_Parcel)).IsEnabledMessage[i]) {
                jMax = Math.max(jMax, this.WakelockPlusApiCodec[i].WakelockPlusApi());
            }
        }
        return jMax;
    }

    final class SampleStreamImpl implements SampleStream {
        private final int ColorUtilsCompanion;

        public SampleStreamImpl(int i) {
            this.ColorUtilsCompanion = i;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final void D_() throws IOException {
            ProgressiveMediaPeriod progressiveMediaPeriod = ProgressiveMediaPeriod.this;
            progressiveMediaPeriod.WakelockPlusApiCodec[this.ColorUtilsCompanion].WakelockPlusApiCompanionExternalSyntheticLambda1();
            progressiveMediaPeriod.ToggleMessage.FlutterError(progressiveMediaPeriod.WakelockPlusApiCompanion.ColorUtilsCompanion(progressiveMediaPeriod.FlutterError));
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final boolean C_() {
            ProgressiveMediaPeriod progressiveMediaPeriod = ProgressiveMediaPeriod.this;
            return !progressiveMediaPeriod.ArtificialStackFrames() && progressiveMediaPeriod.WakelockPlusApiCodec[this.ColorUtilsCompanion].IsEnabledMessage(progressiveMediaPeriod.WakelockPlusApiCompanionExternalSyntheticLambda0);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final int ColorUtilsCompanion(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            ProgressiveMediaPeriod progressiveMediaPeriod = ProgressiveMediaPeriod.this;
            int i2 = this.ColorUtilsCompanion;
            if (progressiveMediaPeriod.ArtificialStackFrames()) {
                return -3;
            }
            progressiveMediaPeriod.IsEnabledMessage(i2);
            int iFlutterError = progressiveMediaPeriod.WakelockPlusApiCodec[i2].FlutterError(formatHolder, decoderInputBuffer, i, progressiveMediaPeriod.WakelockPlusApiCompanionExternalSyntheticLambda0);
            if (iFlutterError == -3) {
                progressiveMediaPeriod.ColorUtilsCompanion(i2);
            }
            return iFlutterError;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final int FlutterError(long j) {
            ProgressiveMediaPeriod progressiveMediaPeriod = ProgressiveMediaPeriod.this;
            int i = this.ColorUtilsCompanion;
            if (progressiveMediaPeriod.ArtificialStackFrames()) {
                return 0;
            }
            progressiveMediaPeriod.IsEnabledMessage(i);
            SampleQueue sampleQueue = progressiveMediaPeriod.WakelockPlusApiCodec[i];
            int iColorUtilsCompanion = sampleQueue.ColorUtilsCompanion(j, progressiveMediaPeriod.WakelockPlusApiCompanionExternalSyntheticLambda0);
            sampleQueue.ColorUtils(iColorUtilsCompanion);
            if (iColorUtilsCompanion == 0) {
                progressiveMediaPeriod.ColorUtilsCompanion(i);
            }
            return iColorUtilsCompanion;
        }
    }

    final class ExtractingLoadable implements Loader.Loadable, IcyDataSource.Listener {
        private long ArtificialStackFrames;
        private final StatsDataSource ColorUtils;
        private final ExtractorOutput IsEnabledMessage;
        private TrackOutput IsEnabledMessageCompanion;
        private final ConditionVariable Messages_gKt;
        private boolean WakelockPlusApiCodec;
        private volatile boolean WakelockPlusApiCompanion;
        private final Uri WakelockPlusApiCompanionExternalSyntheticLambda1;
        private final ProgressiveMediaExtractor WakelockPlusApiCompanioncodec2;
        private final PositionHolder WakelockPlusApi = new PositionHolder();
        private boolean ToggleMessageCompanion = true;
        private final long ToggleMessage = LoadEventInfo.IsEnabledMessage();
        private DataSpec ColorUtilsCompanion = FlutterError(0);

        static /* synthetic */ void ColorUtilsCompanion(ExtractingLoadable extractingLoadable, long j, long j2) {
            extractingLoadable.WakelockPlusApi.ColorUtils = j;
            extractingLoadable.ArtificialStackFrames = j2;
            extractingLoadable.ToggleMessageCompanion = true;
            extractingLoadable.WakelockPlusApiCodec = false;
        }

        public ExtractingLoadable(Uri uri, DataSource dataSource, ProgressiveMediaExtractor progressiveMediaExtractor, ExtractorOutput extractorOutput, ConditionVariable conditionVariable) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = uri;
            this.ColorUtils = new StatsDataSource(dataSource);
            this.WakelockPlusApiCompanioncodec2 = progressiveMediaExtractor;
            this.IsEnabledMessage = extractorOutput;
            this.Messages_gKt = conditionVariable;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
        public final void IsEnabledMessage() throws IOException {
            int iIsEnabledMessageCompanion = 0;
            while (iIsEnabledMessageCompanion == 0 && !this.WakelockPlusApiCompanion) {
                try {
                    long j = this.WakelockPlusApi.ColorUtils;
                    DataSpec dataSpecFlutterError = FlutterError(j);
                    this.ColorUtilsCompanion = dataSpecFlutterError;
                    long jColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion(dataSpecFlutterError);
                    if (!this.WakelockPlusApiCompanion) {
                        if (jColorUtilsCompanion != -1) {
                            jColorUtilsCompanion += j;
                            ProgressiveMediaPeriod.WakelockPlusApi(ProgressiveMediaPeriod.this);
                        }
                        long j2 = jColorUtilsCompanion;
                        ProgressiveMediaPeriod.this.IsEnabledMessage = IcyHeaders.IsEnabledMessage(this.ColorUtils.ColorUtils.ColorUtils());
                        DataReader icyDataSource = this.ColorUtils;
                        if (ProgressiveMediaPeriod.this.IsEnabledMessage != null && ProgressiveMediaPeriod.this.IsEnabledMessage.metadataInterval != -1) {
                            icyDataSource = new IcyDataSource(this.ColorUtils, ProgressiveMediaPeriod.this.IsEnabledMessage.metadataInterval, this);
                            TrackOutput trackOutputIsEnabledMessage = ProgressiveMediaPeriod.this.IsEnabledMessage(new TrackId(0, true));
                            this.IsEnabledMessageCompanion = trackOutputIsEnabledMessage;
                            trackOutputIsEnabledMessage.ColorUtilsCompanion(ProgressiveMediaPeriod._CREATION);
                        }
                        long jIsEnabledMessageCompanion = j;
                        this.WakelockPlusApiCompanioncodec2.IsEnabledMessage(icyDataSource, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.ColorUtils.ColorUtils.ColorUtils(), j, j2, this.IsEnabledMessage);
                        if (ProgressiveMediaPeriod.this.IsEnabledMessage != null) {
                            this.WakelockPlusApiCompanioncodec2.FlutterError();
                        }
                        if (this.ToggleMessageCompanion) {
                            this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(jIsEnabledMessageCompanion, this.ArtificialStackFrames);
                            this.ToggleMessageCompanion = false;
                        }
                        while (true) {
                            long j3 = jIsEnabledMessageCompanion;
                            while (iIsEnabledMessageCompanion == 0 && !this.WakelockPlusApiCompanion) {
                                try {
                                    ConditionVariable conditionVariable = this.Messages_gKt;
                                    synchronized (conditionVariable) {
                                        while (!conditionVariable.ColorUtilsCompanion) {
                                            conditionVariable.wait();
                                        }
                                    }
                                    iIsEnabledMessageCompanion = this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(this.WakelockPlusApi);
                                    jIsEnabledMessageCompanion = this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
                                    if (jIsEnabledMessageCompanion > ProgressiveMediaPeriod.this.ICustomTabsCallbackDefault + j3) {
                                        break;
                                    }
                                } catch (InterruptedException unused) {
                                    throw new InterruptedIOException();
                                }
                            }
                            this.Messages_gKt.IsEnabledMessage();
                            ProgressiveMediaPeriod.this.ColorUtilsCompanion.post(ProgressiveMediaPeriod.this.IEngagementSignalsCallback_Parcel);
                        }
                        if (iIsEnabledMessageCompanion == 1) {
                            iIsEnabledMessageCompanion = 0;
                        } else if (this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion() != -1) {
                            this.WakelockPlusApi.ColorUtils = this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
                        }
                        DataSourceUtil.ColorUtilsCompanion(this.ColorUtils);
                    } else {
                        if (iIsEnabledMessageCompanion != 1 && this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion() != -1) {
                            this.WakelockPlusApi.ColorUtils = this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
                        }
                        DataSourceUtil.ColorUtilsCompanion(this.ColorUtils);
                        return;
                    }
                } catch (Throwable th) {
                    if (iIsEnabledMessageCompanion != 1 && this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion() != -1) {
                        this.WakelockPlusApi.ColorUtils = this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
                    }
                    DataSourceUtil.ColorUtilsCompanion(this.ColorUtils);
                    throw th;
                }
            }
        }

        @Override // androidx.media3.exoplayer.source.IcyDataSource.Listener
        public final void IsEnabledMessageCompanion(ParsableByteArray parsableByteArray) {
            long jMax = !this.WakelockPlusApiCodec ? this.ArtificialStackFrames : Math.max(ProgressiveMediaPeriod.IsEnabledMessageCompanion(ProgressiveMediaPeriod.this), this.ArtificialStackFrames);
            int i = parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils;
            TrackOutput trackOutput = (TrackOutput) Assertions.FlutterError(this.IsEnabledMessageCompanion);
            trackOutput.FlutterError(parsableByteArray, i);
            trackOutput.ColorUtilsCompanion(jMax, 1, i, 0, null);
            this.WakelockPlusApiCodec = true;
        }

        private DataSpec FlutterError(long j) {
            DataSpec.Builder builder = new DataSpec.Builder();
            builder.ToggleMessage = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            builder.WakelockPlusApiCompanion = j;
            builder.ColorUtils = ProgressiveMediaPeriod.this.ICustomTabsCallback;
            builder.FlutterError = 6;
            builder.IsEnabledMessage = ProgressiveMediaPeriod.CoroutineDebuggingKt;
            return builder.ColorUtils();
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
        public final void FlutterError() {
            this.WakelockPlusApiCompanion = true;
        }
    }

    static final class TrackState {
        public final boolean[] ColorUtilsCompanion;
        public final TrackGroupArray FlutterError;
        public final boolean[] IsEnabledMessage;
        public final boolean[] IsEnabledMessageCompanion;

        public TrackState(TrackGroupArray trackGroupArray, boolean[] zArr) {
            this.FlutterError = trackGroupArray;
            this.IsEnabledMessageCompanion = zArr;
            this.IsEnabledMessage = new boolean[trackGroupArray.ColorUtilsCompanion];
            this.ColorUtilsCompanion = new boolean[trackGroupArray.ColorUtilsCompanion];
        }
    }

    static final class TrackId {
        public final boolean ColorUtils;
        public final int IsEnabledMessage;

        public TrackId(int i, boolean z) {
            this.IsEnabledMessage = i;
            this.ColorUtils = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            TrackId trackId = (TrackId) obj;
            return this.IsEnabledMessage == trackId.IsEnabledMessage && this.ColorUtils == trackId.ColorUtils;
        }

        public final int hashCode() {
            return (this.IsEnabledMessage * 31) + (this.ColorUtils ? 1 : 0);
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        CoroutineDebuggingKt = Collections.unmodifiableMap(map);
        Format.Builder builder = new Format.Builder();
        builder.WakelockPlusApiCompanioncodec2 = "icy";
        builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_ICY);
        _CREATION = new Format(builder, (byte) 0);
    }

    final boolean ArtificialStackFrames() {
        return this.IPostMessageServiceDefault || this.IPostMessageServiceStub != C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean FlutterError(LoadingInfo loadingInfo) {
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 || this.ToggleMessage.Messages_gKt != null || this.IPostMessageService) {
            return false;
        }
        if (this.ArtificialStackFrames && this.ICustomTabsService == 0) {
            return false;
        }
        boolean zIsEnabledMessageCompanion = this.ICustomTabsServiceStub.IsEnabledMessageCompanion();
        if (this.ToggleMessage.IsEnabledMessage != null) {
            return zIsEnabledMessageCompanion;
        }
        WakelockPlusApiCompanioncodec2();
        return true;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean A_() {
        return this.ToggleMessage.IsEnabledMessage != null && this.ICustomTabsServiceStub.ColorUtils();
    }
}

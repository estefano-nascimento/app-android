package androidx.media3.exoplayer.source;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.StatsDataSource;
import androidx.media3.datasource.TransferListener;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.Loader;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
final class SingleSampleMediaPeriod implements MediaPeriod, Loader.Callback<SourceLoadable> {
    int ColorUtils;
    boolean ColorUtilsCompanion;
    byte[] FlutterError;
    final Format IsEnabledMessageCompanion;
    private final DataSource.Factory Messages_gKt;
    private final MediaSourceEventListener.EventDispatcher ToggleMessage;
    private final long ToggleMessageCompanion;
    final boolean WakelockPlusApi;
    private final TransferListener WakelockPlusApiCodec;
    private final DataSpec WakelockPlusApiCompanion;
    private final LoadErrorHandlingPolicy WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final TrackGroupArray WakelockPlusApiCompanioncodec2;
    private final ArrayList<SampleStreamImpl> ArtificialStackFrames = new ArrayList<>();
    final Loader IsEnabledMessage = new Loader("SingleSampleMediaPeriod");

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void ColorUtilsCompanion(long j, boolean z) {
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long FlutterError(long j, SeekParameters seekParameters) {
        return j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void IsEnabledMessageCompanion() {
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final void IsEnabledMessageCompanion(long j) {
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long ToggleMessageCompanion() {
        return C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    public final /* synthetic */ void ColorUtils(Loader.Loadable loadable, long j, long j2) {
        SourceLoadable sourceLoadable = (SourceLoadable) loadable;
        this.ColorUtils = (int) sourceLoadable.IsEnabledMessage.ColorUtilsCompanion;
        this.FlutterError = (byte[]) Assertions.FlutterError(sourceLoadable.FlutterError);
        this.ColorUtilsCompanion = true;
        StatsDataSource statsDataSource = sourceLoadable.IsEnabledMessage;
        LoadEventInfo loadEventInfo = new LoadEventInfo(sourceLoadable.ColorUtils, sourceLoadable.ColorUtilsCompanion, statsDataSource.IsEnabledMessageCompanion, statsDataSource.IsEnabledMessage, j, j2, this.ColorUtils);
        LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        long j3 = sourceLoadable.ColorUtils;
        loadErrorHandlingPolicy.ColorUtils();
        this.ToggleMessage.ColorUtilsCompanion(loadEventInfo, 1, -1, this.IsEnabledMessageCompanion, 0, null, 0L, this.ToggleMessageCompanion);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    public final /* synthetic */ void IsEnabledMessage(Loader.Loadable loadable, long j, long j2, boolean z) {
        SourceLoadable sourceLoadable = (SourceLoadable) loadable;
        StatsDataSource statsDataSource = sourceLoadable.IsEnabledMessage;
        LoadEventInfo loadEventInfo = new LoadEventInfo(sourceLoadable.ColorUtils, sourceLoadable.ColorUtilsCompanion, statsDataSource.IsEnabledMessageCompanion, statsDataSource.IsEnabledMessage, j, j2, statsDataSource.ColorUtilsCompanion);
        LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        long j3 = sourceLoadable.ColorUtils;
        loadErrorHandlingPolicy.ColorUtils();
        this.ToggleMessage.ColorUtils(loadEventInfo, 1, -1, null, 0, null, 0L, this.ToggleMessageCompanion);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    public final /* synthetic */ Loader.LoadErrorAction IsEnabledMessageCompanion(Loader.Loadable loadable, long j, long j2, IOException iOException, int i) {
        Loader.LoadErrorAction loadErrorActionFlutterError;
        SourceLoadable sourceLoadable = (SourceLoadable) loadable;
        StatsDataSource statsDataSource = sourceLoadable.IsEnabledMessage;
        LoadEventInfo loadEventInfo = new LoadEventInfo(sourceLoadable.ColorUtils, sourceLoadable.ColorUtilsCompanion, statsDataSource.IsEnabledMessageCompanion, statsDataSource.IsEnabledMessage, j, j2, statsDataSource.ColorUtilsCompanion);
        long jFlutterError = this.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(1, -1, this.IsEnabledMessageCompanion, 0, null, 0L, Util.ColorUtils(this.ToggleMessageCompanion)), iOException, i));
        boolean z = jFlutterError == C.TIME_UNSET || i >= this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion(1);
        if (this.WakelockPlusApi && z) {
            Log.IsEnabledMessage("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.ColorUtilsCompanion = true;
            loadErrorActionFlutterError = Loader.ColorUtilsCompanion;
        } else if (jFlutterError != C.TIME_UNSET) {
            loadErrorActionFlutterError = Loader.FlutterError(false, jFlutterError);
        } else {
            loadErrorActionFlutterError = Loader.FlutterError;
        }
        Loader.LoadErrorAction loadErrorAction = loadErrorActionFlutterError;
        int i2 = loadErrorAction.IsEnabledMessageCompanion;
        boolean z2 = !(i2 == 0 || i2 == 1);
        this.ToggleMessage.IsEnabledMessage(loadEventInfo, 1, -1, this.IsEnabledMessageCompanion, 0, null, 0L, this.ToggleMessageCompanion, iOException, z2);
        if (z2) {
            LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            long j3 = sourceLoadable.ColorUtils;
            loadErrorHandlingPolicy.ColorUtils();
        }
        return loadErrorAction;
    }

    public SingleSampleMediaPeriod(DataSpec dataSpec, DataSource.Factory factory, TransferListener transferListener, Format format, long j, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher, boolean z) {
        this.WakelockPlusApiCompanion = dataSpec;
        this.Messages_gKt = factory;
        this.WakelockPlusApiCodec = transferListener;
        this.IsEnabledMessageCompanion = format;
        this.ToggleMessageCompanion = j;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = loadErrorHandlingPolicy;
        this.ToggleMessage = eventDispatcher;
        this.WakelockPlusApi = z;
        this.WakelockPlusApiCompanioncodec2 = new TrackGroupArray(new TrackGroup(format));
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void IsEnabledMessage(MediaPeriod.Callback callback, long j) {
        callback.ColorUtilsCompanion((MediaPeriod) this);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long IsEnabledMessageCompanion(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        byte b = 0;
        for (int i = 0; i < exoTrackSelectionArr.length; i++) {
            SampleStream sampleStream = sampleStreamArr[i];
            if (sampleStream != null && (exoTrackSelectionArr[i] == null || !zArr[i])) {
                this.ArtificialStackFrames.remove(sampleStream);
                sampleStreamArr[i] = null;
            }
            if (sampleStreamArr[i] == null && exoTrackSelectionArr[i] != null) {
                SampleStreamImpl sampleStreamImpl = new SampleStreamImpl(this, b);
                this.ArtificialStackFrames.add(sampleStreamImpl);
                sampleStreamArr[i] = sampleStreamImpl;
                zArr2[i] = true;
            }
        }
        return j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long IsEnabledMessage(long j) {
        for (int i = 0; i < this.ArtificialStackFrames.size(); i++) {
            SampleStreamImpl sampleStreamImpl = this.ArtificialStackFrames.get(i);
            if (sampleStreamImpl.ColorUtilsCompanion == 2) {
                sampleStreamImpl.ColorUtilsCompanion = 1;
            }
        }
        return j;
    }

    final class SampleStreamImpl implements SampleStream {
        int ColorUtilsCompanion;
        private boolean FlutterError;

        private SampleStreamImpl() {
        }

        /* synthetic */ SampleStreamImpl(SingleSampleMediaPeriod singleSampleMediaPeriod, byte b) {
            this();
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final boolean C_() {
            return SingleSampleMediaPeriod.this.ColorUtilsCompanion;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final void D_() throws IOException {
            if (SingleSampleMediaPeriod.this.WakelockPlusApi) {
                return;
            }
            SingleSampleMediaPeriod.this.IsEnabledMessage.FlutterError(Integer.MIN_VALUE);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final int ColorUtilsCompanion(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            ColorUtilsCompanion();
            if (SingleSampleMediaPeriod.this.ColorUtilsCompanion && SingleSampleMediaPeriod.this.FlutterError == null) {
                this.ColorUtilsCompanion = 2;
            }
            int i2 = this.ColorUtilsCompanion;
            if (i2 == 2) {
                decoderInputBuffer.IsEnabledMessage |= 4;
                return -4;
            }
            if ((i & 2) != 0 || i2 == 0) {
                formatHolder.IsEnabledMessageCompanion = SingleSampleMediaPeriod.this.IsEnabledMessageCompanion;
                this.ColorUtilsCompanion = 1;
                return -5;
            }
            if (!SingleSampleMediaPeriod.this.ColorUtilsCompanion) {
                return -3;
            }
            Assertions.FlutterError(SingleSampleMediaPeriod.this.FlutterError);
            decoderInputBuffer.IsEnabledMessage |= 1;
            decoderInputBuffer.ToggleMessage = 0L;
            if ((i & 4) == 0) {
                decoderInputBuffer.ColorUtilsCompanion(SingleSampleMediaPeriod.this.ColorUtils);
                decoderInputBuffer.IsEnabledMessageCompanion.put(SingleSampleMediaPeriod.this.FlutterError, 0, SingleSampleMediaPeriod.this.ColorUtils);
            }
            if ((i & 1) == 0) {
                this.ColorUtilsCompanion = 2;
            }
            return -4;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final int FlutterError(long j) {
            ColorUtilsCompanion();
            if (j <= 0 || this.ColorUtilsCompanion == 2) {
                return 0;
            }
            this.ColorUtilsCompanion = 2;
            return 1;
        }

        private void ColorUtilsCompanion() {
            if (this.FlutterError) {
                return;
            }
            SingleSampleMediaPeriod.this.ToggleMessage.ColorUtils(new MediaLoadData(1, MimeTypes.IsEnabledMessageCompanion(SingleSampleMediaPeriod.this.IsEnabledMessageCompanion.MediaBrowserCompatApi21Impl), SingleSampleMediaPeriod.this.IsEnabledMessageCompanion, 0, null, Util.ColorUtils(0L), C.TIME_UNSET));
            this.FlutterError = true;
        }
    }

    static final class SourceLoadable implements Loader.Loadable {
        public final long ColorUtils = LoadEventInfo.IsEnabledMessage();
        public final DataSpec ColorUtilsCompanion;
        private byte[] FlutterError;
        private final StatsDataSource IsEnabledMessage;

        @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
        public final void FlutterError() {
        }

        public SourceLoadable(DataSpec dataSpec, DataSource dataSource) {
            this.ColorUtilsCompanion = dataSpec;
            this.IsEnabledMessage = new StatsDataSource(dataSource);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
        public final void IsEnabledMessage() throws IOException {
            int i;
            StatsDataSource statsDataSource;
            byte[] bArr;
            this.IsEnabledMessage.ColorUtilsCompanion = 0L;
            try {
                this.IsEnabledMessage.ColorUtilsCompanion(this.ColorUtilsCompanion);
                do {
                    i = (int) this.IsEnabledMessage.ColorUtilsCompanion;
                    byte[] bArr2 = this.FlutterError;
                    if (bArr2 == null) {
                        this.FlutterError = new byte[1024];
                    } else if (i == bArr2.length) {
                        this.FlutterError = Arrays.copyOf(bArr2, bArr2.length * 2);
                    }
                    statsDataSource = this.IsEnabledMessage;
                    bArr = this.FlutterError;
                } while (statsDataSource.ColorUtilsCompanion(bArr, i, bArr.length - i) != -1);
            } finally {
                DataSourceUtil.ColorUtilsCompanion(this.IsEnabledMessage);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean FlutterError(LoadingInfo loadingInfo) {
        if (this.ColorUtilsCompanion || this.IsEnabledMessage.IsEnabledMessage != null || this.IsEnabledMessage.Messages_gKt != null) {
            return false;
        }
        DataSource dataSourceIsEnabledMessage = this.Messages_gKt.IsEnabledMessage();
        TransferListener transferListener = this.WakelockPlusApiCodec;
        if (transferListener != null) {
            dataSourceIsEnabledMessage.ColorUtils(transferListener);
        }
        SourceLoadable sourceLoadable = new SourceLoadable(this.WakelockPlusApiCompanion, dataSourceIsEnabledMessage);
        this.ToggleMessage.IsEnabledMessageCompanion(new LoadEventInfo(sourceLoadable.ColorUtils, this.WakelockPlusApiCompanion, this.IsEnabledMessage.IsEnabledMessage(sourceLoadable, this, this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion(1))), 1, -1, this.IsEnabledMessageCompanion, 0, null, 0L, this.ToggleMessageCompanion);
        return true;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final long IsEnabledMessage() {
        return (this.ColorUtilsCompanion || this.IsEnabledMessage.IsEnabledMessage != null) ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean A_() {
        return this.IsEnabledMessage.IsEnabledMessage != null;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final TrackGroupArray FlutterError() {
        return this.WakelockPlusApiCompanioncodec2;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final long ColorUtils() {
        return this.ColorUtilsCompanion ? Long.MIN_VALUE : 0L;
    }
}

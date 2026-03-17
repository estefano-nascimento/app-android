package androidx.media3.exoplayer.source;

import androidx.media3.common.util.Assertions;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
final class TimeOffsetMediaPeriod implements MediaPeriod, MediaPeriod.Callback {
    final MediaPeriod ColorUtils;
    private final long IsEnabledMessage;
    private MediaPeriod.Callback IsEnabledMessageCompanion;

    @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
    public final /* synthetic */ void ColorUtilsCompanion(SequenceableLoader sequenceableLoader) {
        ((MediaPeriod.Callback) Assertions.FlutterError(this.IsEnabledMessageCompanion)).ColorUtilsCompanion(this);
    }

    public TimeOffsetMediaPeriod(MediaPeriod mediaPeriod, long j) {
        this.ColorUtils = mediaPeriod;
        this.IsEnabledMessage = j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void IsEnabledMessage(MediaPeriod.Callback callback, long j) {
        this.IsEnabledMessageCompanion = callback;
        this.ColorUtils.IsEnabledMessage(this, j - this.IsEnabledMessage);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void IsEnabledMessageCompanion() throws IOException {
        this.ColorUtils.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final TrackGroupArray FlutterError() {
        return this.ColorUtils.FlutterError();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long IsEnabledMessageCompanion(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        SampleStream[] sampleStreamArr2 = new SampleStream[sampleStreamArr.length];
        int i = 0;
        while (true) {
            SampleStream sampleStream = null;
            if (i >= sampleStreamArr.length) {
                break;
            }
            TimeOffsetSampleStream timeOffsetSampleStream = (TimeOffsetSampleStream) sampleStreamArr[i];
            if (timeOffsetSampleStream != null) {
                sampleStream = timeOffsetSampleStream.IsEnabledMessage;
            }
            sampleStreamArr2[i] = sampleStream;
            i++;
        }
        long jIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion(exoTrackSelectionArr, zArr, sampleStreamArr2, zArr2, j - this.IsEnabledMessage);
        for (int i2 = 0; i2 < sampleStreamArr.length; i2++) {
            SampleStream sampleStream2 = sampleStreamArr2[i2];
            if (sampleStream2 == null) {
                sampleStreamArr[i2] = null;
            } else {
                SampleStream sampleStream3 = sampleStreamArr[i2];
                if (sampleStream3 == null || ((TimeOffsetSampleStream) sampleStream3).IsEnabledMessage != sampleStream2) {
                    sampleStreamArr[i2] = new TimeOffsetSampleStream(sampleStream2, this.IsEnabledMessage);
                }
            }
        }
        return jIsEnabledMessageCompanion + this.IsEnabledMessage;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void ColorUtilsCompanion(long j, boolean z) {
        this.ColorUtils.ColorUtilsCompanion(j - this.IsEnabledMessage, z);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long ToggleMessageCompanion() {
        long jToggleMessageCompanion = this.ColorUtils.ToggleMessageCompanion();
        return jToggleMessageCompanion != C.TIME_UNSET ? this.IsEnabledMessage + jToggleMessageCompanion : C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long IsEnabledMessage(long j) {
        return this.ColorUtils.IsEnabledMessage(j - this.IsEnabledMessage) + this.IsEnabledMessage;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long FlutterError(long j, SeekParameters seekParameters) {
        return this.ColorUtils.FlutterError(j - this.IsEnabledMessage, seekParameters) + this.IsEnabledMessage;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final long ColorUtils() {
        long jColorUtils = this.ColorUtils.ColorUtils();
        if (jColorUtils != Long.MIN_VALUE) {
            return this.IsEnabledMessage + jColorUtils;
        }
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final long IsEnabledMessage() {
        long jIsEnabledMessage = this.ColorUtils.IsEnabledMessage();
        if (jIsEnabledMessage != Long.MIN_VALUE) {
            return this.IsEnabledMessage + jIsEnabledMessage;
        }
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean A_() {
        return this.ColorUtils.A_();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final void IsEnabledMessageCompanion(long j) {
        this.ColorUtils.IsEnabledMessageCompanion(j - this.IsEnabledMessage);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
    public final void ColorUtilsCompanion(MediaPeriod mediaPeriod) {
        ((MediaPeriod.Callback) Assertions.FlutterError(this.IsEnabledMessageCompanion)).ColorUtilsCompanion((MediaPeriod) this);
    }

    static final class TimeOffsetSampleStream implements SampleStream {
        final SampleStream IsEnabledMessage;
        private final long IsEnabledMessageCompanion;

        public TimeOffsetSampleStream(SampleStream sampleStream, long j) {
            this.IsEnabledMessage = sampleStream;
            this.IsEnabledMessageCompanion = j;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final boolean C_() {
            return this.IsEnabledMessage.C_();
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final void D_() throws IOException {
            this.IsEnabledMessage.D_();
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final int ColorUtilsCompanion(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            int iColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(formatHolder, decoderInputBuffer, i);
            if (iColorUtilsCompanion == -4) {
                decoderInputBuffer.ToggleMessage += this.IsEnabledMessageCompanion;
            }
            return iColorUtilsCompanion;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final int FlutterError(long j) {
            return this.IsEnabledMessage.FlutterError(j - this.IsEnabledMessageCompanion);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean FlutterError(LoadingInfo loadingInfo) {
        MediaPeriod mediaPeriod = this.ColorUtils;
        LoadingInfo.Builder builder = new LoadingInfo.Builder(loadingInfo, (byte) 0);
        builder.ColorUtils = loadingInfo.ColorUtilsCompanion - this.IsEnabledMessage;
        return mediaPeriod.FlutterError(new LoadingInfo(builder, (byte) 0));
    }
}

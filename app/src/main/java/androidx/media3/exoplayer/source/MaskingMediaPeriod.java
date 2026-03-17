package androidx.media3.exoplayer.source;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Allocator;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class MaskingMediaPeriod implements MediaPeriod, MediaPeriod.Callback {
    long ColorUtils = C.TIME_UNSET;
    public PrepareListener ColorUtilsCompanion;
    public final MediaSource.MediaPeriodId FlutterError;
    public MediaSource IsEnabledMessage;
    public MediaPeriod IsEnabledMessageCompanion;
    private final Allocator Messages_gKt;
    private MediaPeriod.Callback ToggleMessageCompanion;
    final long WakelockPlusApi;
    private boolean WakelockPlusApiCompanion;

    public interface PrepareListener {
        void FlutterError(MediaSource.MediaPeriodId mediaPeriodId);

        void IsEnabledMessage(MediaSource.MediaPeriodId mediaPeriodId, IOException iOException);
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
    public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(SequenceableLoader sequenceableLoader) {
        ((MediaPeriod.Callback) Util.ColorUtilsCompanion(this.ToggleMessageCompanion)).ColorUtilsCompanion(this);
    }

    public MaskingMediaPeriod(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        this.FlutterError = mediaPeriodId;
        this.Messages_gKt = allocator;
        this.WakelockPlusApi = j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void IsEnabledMessageCompanion() throws IOException {
        try {
            MediaPeriod mediaPeriod = this.IsEnabledMessageCompanion;
            if (mediaPeriod != null) {
                mediaPeriod.IsEnabledMessageCompanion();
                return;
            }
            MediaSource mediaSource = this.IsEnabledMessage;
            if (mediaSource != null) {
                mediaSource.FlutterError();
            }
        } catch (IOException e) {
            PrepareListener prepareListener = this.ColorUtilsCompanion;
            if (prepareListener == null) {
                throw e;
            }
            if (this.WakelockPlusApiCompanion) {
                return;
            }
            this.WakelockPlusApiCompanion = true;
            prepareListener.IsEnabledMessage(this.FlutterError, e);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final TrackGroupArray FlutterError() {
        return ((MediaPeriod) Util.ColorUtilsCompanion(this.IsEnabledMessageCompanion)).FlutterError();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long IsEnabledMessageCompanion(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        long j2 = this.ColorUtils;
        long j3 = (j2 == C.TIME_UNSET || j != this.WakelockPlusApi) ? j : j2;
        this.ColorUtils = C.TIME_UNSET;
        return ((MediaPeriod) Util.ColorUtilsCompanion(this.IsEnabledMessageCompanion)).IsEnabledMessageCompanion(exoTrackSelectionArr, zArr, sampleStreamArr, zArr2, j3);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void ColorUtilsCompanion(long j, boolean z) {
        ((MediaPeriod) Util.ColorUtilsCompanion(this.IsEnabledMessageCompanion)).ColorUtilsCompanion(j, z);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long ToggleMessageCompanion() {
        return ((MediaPeriod) Util.ColorUtilsCompanion(this.IsEnabledMessageCompanion)).ToggleMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final long ColorUtils() {
        return ((MediaPeriod) Util.ColorUtilsCompanion(this.IsEnabledMessageCompanion)).ColorUtils();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long IsEnabledMessage(long j) {
        return ((MediaPeriod) Util.ColorUtilsCompanion(this.IsEnabledMessageCompanion)).IsEnabledMessage(j);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long FlutterError(long j, SeekParameters seekParameters) {
        return ((MediaPeriod) Util.ColorUtilsCompanion(this.IsEnabledMessageCompanion)).FlutterError(j, seekParameters);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final long IsEnabledMessage() {
        return ((MediaPeriod) Util.ColorUtilsCompanion(this.IsEnabledMessageCompanion)).IsEnabledMessage();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final void IsEnabledMessageCompanion(long j) {
        ((MediaPeriod) Util.ColorUtilsCompanion(this.IsEnabledMessageCompanion)).IsEnabledMessageCompanion(j);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean FlutterError(LoadingInfo loadingInfo) {
        MediaPeriod mediaPeriod = this.IsEnabledMessageCompanion;
        return mediaPeriod != null && mediaPeriod.FlutterError(loadingInfo);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean A_() {
        MediaPeriod mediaPeriod = this.IsEnabledMessageCompanion;
        return mediaPeriod != null && mediaPeriod.A_();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
    public final void ColorUtilsCompanion(MediaPeriod mediaPeriod) {
        ((MediaPeriod.Callback) Util.ColorUtilsCompanion(this.ToggleMessageCompanion)).ColorUtilsCompanion((MediaPeriod) this);
        PrepareListener prepareListener = this.ColorUtilsCompanion;
        if (prepareListener != null) {
            prepareListener.FlutterError(this.FlutterError);
        }
    }

    public final void IsEnabledMessage(MediaSource.MediaPeriodId mediaPeriodId) {
        long j = this.WakelockPlusApi;
        long j2 = this.ColorUtils;
        if (j2 != C.TIME_UNSET) {
            j = j2;
        }
        MediaPeriod mediaPeriodColorUtilsCompanion = ((MediaSource) Assertions.FlutterError(this.IsEnabledMessage)).ColorUtilsCompanion(mediaPeriodId, this.Messages_gKt, j);
        this.IsEnabledMessageCompanion = mediaPeriodColorUtilsCompanion;
        if (this.ToggleMessageCompanion != null) {
            mediaPeriodColorUtilsCompanion.IsEnabledMessage(this, j);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void IsEnabledMessage(MediaPeriod.Callback callback, long j) {
        this.ToggleMessageCompanion = callback;
        MediaPeriod mediaPeriod = this.IsEnabledMessageCompanion;
        if (mediaPeriod != null) {
            long j2 = this.WakelockPlusApi;
            long j3 = this.ColorUtils;
            if (j3 != C.TIME_UNSET) {
                j2 = j3;
            }
            mediaPeriod.IsEnabledMessage(this, j2);
        }
    }
}

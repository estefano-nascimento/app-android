package androidx.media3.exoplayer;

import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.MediaSourceList;
import androidx.media3.exoplayer.source.ClippingMediaPeriod;
import androidx.media3.exoplayer.source.EmptySampleStream;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.trackselection.TrackSelector;
import androidx.media3.exoplayer.trackselection.TrackSelectorResult;
import androidx.media3.exoplayer.upstream.Allocator;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
final class MediaPeriodHolder {
    private final boolean[] ArtificialStackFrames;
    MediaPeriodHolder ColorUtils;
    public boolean ColorUtilsCompanion;
    public MediaPeriodInfo FlutterError;
    public final MediaPeriod IsEnabledMessage;
    public boolean IsEnabledMessageCompanion;
    public final SampleStream[] Messages_gKt;
    TrackGroupArray ToggleMessage = TrackGroupArray.IsEnabledMessageCompanion;
    long ToggleMessageCompanion;
    public boolean WakelockPlusApi;
    public final Object WakelockPlusApiCodec;
    final RendererCapabilities[] WakelockPlusApiCompanion;
    TrackSelectorResult WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final MediaSourceList WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final TrackSelector WakelockPlusApiCompanioncodec2;

    interface Factory {
        MediaPeriodHolder ColorUtilsCompanion(MediaPeriodInfo mediaPeriodInfo, long j);
    }

    public MediaPeriodHolder(RendererCapabilities[] rendererCapabilitiesArr, long j, TrackSelector trackSelector, Allocator allocator, MediaSourceList mediaSourceList, MediaPeriodInfo mediaPeriodInfo, TrackSelectorResult trackSelectorResult) {
        this.WakelockPlusApiCompanion = rendererCapabilitiesArr;
        this.ToggleMessageCompanion = j;
        this.WakelockPlusApiCompanioncodec2 = trackSelector;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = mediaSourceList;
        this.WakelockPlusApiCodec = mediaPeriodInfo.ColorUtils.IsEnabledMessage;
        this.FlutterError = mediaPeriodInfo;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = trackSelectorResult;
        this.Messages_gKt = new SampleStream[rendererCapabilitiesArr.length];
        this.ArtificialStackFrames = new boolean[rendererCapabilitiesArr.length];
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodInfo.ColorUtils;
        long j2 = mediaPeriodInfo.WakelockPlusApiCompanion;
        long j3 = mediaPeriodInfo.FlutterError;
        Object objIsEnabledMessage = MediaSourceList.IsEnabledMessage(mediaPeriodId.IsEnabledMessage);
        MediaSource.MediaPeriodId mediaPeriodIdIsEnabledMessageCompanion = mediaPeriodId.IsEnabledMessageCompanion(MediaSourceList.ColorUtilsCompanion(mediaPeriodId.IsEnabledMessage));
        MediaSourceList.MediaSourceHolder mediaSourceHolder = (MediaSourceList.MediaSourceHolder) Assertions.FlutterError(mediaSourceList.IsEnabledMessage.get(objIsEnabledMessage));
        mediaSourceList.ColorUtils.add(mediaSourceHolder);
        MediaSourceList.MediaSourceAndListener mediaSourceAndListener = mediaSourceList.FlutterError.get(mediaSourceHolder);
        if (mediaSourceAndListener != null) {
            mediaSourceAndListener.IsEnabledMessageCompanion.IsEnabledMessageCompanion(mediaSourceAndListener.FlutterError);
        }
        mediaSourceHolder.ColorUtils.add(mediaPeriodIdIsEnabledMessageCompanion);
        MediaPeriod mediaPeriodColorUtilsCompanion = mediaSourceHolder.FlutterError.ColorUtilsCompanion(mediaPeriodIdIsEnabledMessageCompanion, allocator, j2);
        mediaSourceList.ColorUtilsCompanion.put(mediaPeriodColorUtilsCompanion, mediaSourceHolder);
        mediaSourceList.FlutterError();
        this.IsEnabledMessage = j3 != C.TIME_UNSET ? new ClippingMediaPeriod(mediaPeriodColorUtilsCompanion, true, 0L, j3) : mediaPeriodColorUtilsCompanion;
    }

    public final boolean FlutterError() {
        return this.WakelockPlusApi && (!this.IsEnabledMessageCompanion || this.IsEnabledMessage.ColorUtils() == Long.MIN_VALUE);
    }

    public final long ColorUtils() {
        if (!this.WakelockPlusApi) {
            return this.FlutterError.WakelockPlusApiCompanion;
        }
        long jColorUtils = this.IsEnabledMessageCompanion ? this.IsEnabledMessage.ColorUtils() : Long.MIN_VALUE;
        return jColorUtils == Long.MIN_VALUE ? this.FlutterError.ColorUtilsCompanion : jColorUtils;
    }

    public final long ColorUtils(TrackSelectorResult trackSelectorResult, long j, boolean z, boolean[] zArr) {
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= trackSelectorResult.FlutterError) {
                break;
            }
            boolean[] zArr2 = this.ArtificialStackFrames;
            if (z || !trackSelectorResult.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda0, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        ColorUtilsCompanion(this.Messages_gKt);
        ColorUtilsCompanion();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = trackSelectorResult;
        IsEnabledMessage();
        long jIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(trackSelectorResult.IsEnabledMessage, this.ArtificialStackFrames, this.Messages_gKt, zArr, j);
        IsEnabledMessage(this.Messages_gKt);
        this.IsEnabledMessageCompanion = false;
        int i2 = 0;
        while (true) {
            SampleStream[] sampleStreamArr = this.Messages_gKt;
            if (i2 >= sampleStreamArr.length) {
                return jIsEnabledMessageCompanion;
            }
            if (sampleStreamArr[i2] != null) {
                Assertions.FlutterError(trackSelectorResult.ColorUtilsCompanion[i2] != null);
                if (this.WakelockPlusApiCompanion[i2].WakelockPlusApiCompanioncodec2() != -2) {
                    this.IsEnabledMessageCompanion = true;
                }
            } else {
                Assertions.FlutterError(trackSelectorResult.IsEnabledMessage[i2] == null);
            }
            i2++;
        }
    }

    public final void WakelockPlusApi() {
        ColorUtilsCompanion();
        MediaSourceList mediaSourceList = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        MediaPeriod mediaPeriod = this.IsEnabledMessage;
        try {
            if (mediaPeriod instanceof ClippingMediaPeriod) {
                mediaSourceList.FlutterError(((ClippingMediaPeriod) mediaPeriod).IsEnabledMessageCompanion);
            } else {
                mediaSourceList.FlutterError(mediaPeriod);
            }
        } catch (RuntimeException e) {
            Log.ColorUtilsCompanion("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final void ToggleMessageCompanion() {
        if (this.IsEnabledMessage instanceof ClippingMediaPeriod) {
            long j = this.FlutterError.FlutterError == C.TIME_UNSET ? Long.MIN_VALUE : this.FlutterError.FlutterError;
            ClippingMediaPeriod clippingMediaPeriod = (ClippingMediaPeriod) this.IsEnabledMessage;
            clippingMediaPeriod.IsEnabledMessage = 0L;
            clippingMediaPeriod.FlutterError = j;
        }
    }

    public final boolean IsEnabledMessageCompanion() {
        try {
            if (this.WakelockPlusApi) {
                for (SampleStream sampleStream : this.Messages_gKt) {
                    if (sampleStream != null) {
                        sampleStream.D_();
                    }
                }
            } else {
                this.IsEnabledMessage.IsEnabledMessageCompanion();
            }
            return false;
        } catch (IOException unused) {
            return true;
        }
    }

    private void ColorUtilsCompanion(SampleStream[] sampleStreamArr) {
        int i = 0;
        while (true) {
            RendererCapabilities[] rendererCapabilitiesArr = this.WakelockPlusApiCompanion;
            if (i >= rendererCapabilitiesArr.length) {
                return;
            }
            if (rendererCapabilitiesArr[i].WakelockPlusApiCompanioncodec2() == -2) {
                sampleStreamArr[i] = null;
            }
            i++;
        }
    }

    private void IsEnabledMessage(SampleStream[] sampleStreamArr) {
        int i = 0;
        while (true) {
            RendererCapabilities[] rendererCapabilitiesArr = this.WakelockPlusApiCompanion;
            if (i >= rendererCapabilitiesArr.length) {
                return;
            }
            if (rendererCapabilitiesArr[i].WakelockPlusApiCompanioncodec2() == -2 && this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion[i] != null) {
                sampleStreamArr[i] = new EmptySampleStream();
            }
            i++;
        }
    }

    public final boolean ColorUtils(MediaPeriodInfo mediaPeriodInfo) {
        return MediaPeriodQueue.ColorUtils(this.FlutterError.ColorUtilsCompanion, mediaPeriodInfo.ColorUtilsCompanion) && this.FlutterError.WakelockPlusApiCompanion == mediaPeriodInfo.WakelockPlusApiCompanion && this.FlutterError.ColorUtils.equals(mediaPeriodInfo.ColorUtils);
    }

    final void ColorUtilsCompanion() {
        if (this.ColorUtils == null) {
            for (int i = 0; i < this.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError; i++) {
                boolean z = this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion[i] != null;
                ExoTrackSelection exoTrackSelection = this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage[i];
                if (z && exoTrackSelection != null) {
                    exoTrackSelection.IsEnabledMessageCompanion();
                }
            }
        }
    }

    final void IsEnabledMessage() {
        if (this.ColorUtils == null) {
            for (int i = 0; i < this.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError; i++) {
                boolean z = this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion[i] != null;
                ExoTrackSelection exoTrackSelection = this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage[i];
                if (z && exoTrackSelection != null) {
                    exoTrackSelection.IsEnabledMessage();
                }
            }
        }
    }

    public final void ColorUtils(long j, float f, long j2) {
        boolean z = true;
        Assertions.FlutterError(this.ColorUtils == null);
        long j3 = j - this.ToggleMessageCompanion;
        MediaPeriod mediaPeriod = this.IsEnabledMessage;
        LoadingInfo.Builder builder = new LoadingInfo.Builder();
        builder.ColorUtils = j3;
        Assertions.ColorUtilsCompanion(f > 0.0f || f == -3.4028235E38f);
        builder.FlutterError = f;
        if (j2 < 0 && j2 != C.TIME_UNSET) {
            z = false;
        }
        Assertions.ColorUtilsCompanion(z);
        builder.IsEnabledMessage = j2;
        mediaPeriod.FlutterError(new LoadingInfo(builder, (byte) 0));
    }

    public final TrackSelectorResult FlutterError(float f, Timeline timeline) throws ExoPlaybackException {
        TrackSelectorResult trackSelectorResultColorUtilsCompanion = this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion(this.WakelockPlusApiCompanion, this.ToggleMessage, this.FlutterError.ColorUtils, timeline);
        for (int i = 0; i < trackSelectorResultColorUtilsCompanion.FlutterError; i++) {
            if (trackSelectorResultColorUtilsCompanion.ColorUtilsCompanion[i] != null) {
                if (trackSelectorResultColorUtilsCompanion.IsEnabledMessage[i] == null && this.WakelockPlusApiCompanion[i].WakelockPlusApiCompanioncodec2() != -2) {
                    z = false;
                }
                Assertions.FlutterError(z);
            } else {
                Assertions.FlutterError(trackSelectorResultColorUtilsCompanion.IsEnabledMessage[i] == null);
            }
        }
        for (ExoTrackSelection exoTrackSelection : trackSelectorResultColorUtilsCompanion.IsEnabledMessage) {
            if (exoTrackSelection != null) {
                exoTrackSelection.ColorUtilsCompanion(f);
            }
        }
        return trackSelectorResultColorUtilsCompanion;
    }
}

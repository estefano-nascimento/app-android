package androidx.media3.exoplayer;

import android.os.SystemClock;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.TrackSelectorResult;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class PlaybackInfo {
    private static final MediaSource.MediaPeriodId ICustomTabsCallbackStub = new MediaSource.MediaPeriodId(new Object());
    public final long ArtificialStackFrames;
    public final long ColorUtils;
    public final MediaSource.MediaPeriodId ColorUtilsCompanion;
    public final TrackGroupArray CoroutineDebuggingKt;
    public volatile long FlutterError;
    public volatile long ICustomTabsCallback;
    public final List<Metadata> ICustomTabsCallbackDefault;
    public final MediaSource.MediaPeriodId IsEnabledMessage;
    public final boolean IsEnabledMessageCompanion;
    public final boolean Messages_gKt;
    public final PlaybackParameters ToggleMessage;
    public final int ToggleMessageCompanion;
    public final int WakelockPlusApi;
    public volatile long WakelockPlusApiCodec;
    public final ExoPlaybackException WakelockPlusApiCompanion;
    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    public volatile long WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final int WakelockPlusApiCompanioncodec2;
    public final TrackSelectorResult _BOUNDARY;
    public final Timeline _CREATION;

    public static PlaybackInfo IsEnabledMessage(TrackSelectorResult trackSelectorResult) {
        Timeline timeline = Timeline.ColorUtilsCompanion;
        MediaSource.MediaPeriodId mediaPeriodId = ICustomTabsCallbackStub;
        return new PlaybackInfo(timeline, mediaPeriodId, C.TIME_UNSET, 0L, 1, null, false, TrackGroupArray.IsEnabledMessageCompanion, trackSelectorResult, ImmutableList.of(), mediaPeriodId, false, 1, 0, PlaybackParameters.ColorUtils, 0L, 0L, 0L, 0L, false);
    }

    public PlaybackInfo(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, long j, long j2, int i, ExoPlaybackException exoPlaybackException, boolean z, TrackGroupArray trackGroupArray, TrackSelectorResult trackSelectorResult, List<Metadata> list, MediaSource.MediaPeriodId mediaPeriodId2, boolean z2, int i2, int i3, PlaybackParameters playbackParameters, long j3, long j4, long j5, long j6, boolean z3) {
        this._CREATION = timeline;
        this.IsEnabledMessage = mediaPeriodId;
        this.ArtificialStackFrames = j;
        this.ColorUtils = j2;
        this.WakelockPlusApi = i;
        this.WakelockPlusApiCompanion = exoPlaybackException;
        this.IsEnabledMessageCompanion = z;
        this.CoroutineDebuggingKt = trackGroupArray;
        this._BOUNDARY = trackSelectorResult;
        this.ICustomTabsCallbackDefault = list;
        this.ColorUtilsCompanion = mediaPeriodId2;
        this.Messages_gKt = z2;
        this.ToggleMessageCompanion = i2;
        this.WakelockPlusApiCompanioncodec2 = i3;
        this.ToggleMessage = playbackParameters;
        this.FlutterError = j3;
        this.ICustomTabsCallback = j4;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = j5;
        this.WakelockPlusApiCodec = j6;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = z3;
    }

    public final PlaybackInfo FlutterError(MediaSource.MediaPeriodId mediaPeriodId, long j, long j2, long j3, long j4, TrackGroupArray trackGroupArray, TrackSelectorResult trackSelectorResult, List<Metadata> list) {
        return new PlaybackInfo(this._CREATION, mediaPeriodId, j2, j3, this.WakelockPlusApi, this.WakelockPlusApiCompanion, this.IsEnabledMessageCompanion, trackGroupArray, trackSelectorResult, list, this.ColorUtilsCompanion, this.Messages_gKt, this.ToggleMessageCompanion, this.WakelockPlusApiCompanioncodec2, this.ToggleMessage, this.FlutterError, j4, j, SystemClock.elapsedRealtime(), this.WakelockPlusApiCompanionExternalSyntheticLambda0);
    }

    public final PlaybackInfo ColorUtils(Timeline timeline) {
        return new PlaybackInfo(timeline, this.IsEnabledMessage, this.ArtificialStackFrames, this.ColorUtils, this.WakelockPlusApi, this.WakelockPlusApiCompanion, this.IsEnabledMessageCompanion, this.CoroutineDebuggingKt, this._BOUNDARY, this.ICustomTabsCallbackDefault, this.ColorUtilsCompanion, this.Messages_gKt, this.ToggleMessageCompanion, this.WakelockPlusApiCompanioncodec2, this.ToggleMessage, this.FlutterError, this.ICustomTabsCallback, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.WakelockPlusApiCodec, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
    }

    public final PlaybackInfo ColorUtilsCompanion(int i) {
        return new PlaybackInfo(this._CREATION, this.IsEnabledMessage, this.ArtificialStackFrames, this.ColorUtils, i, this.WakelockPlusApiCompanion, this.IsEnabledMessageCompanion, this.CoroutineDebuggingKt, this._BOUNDARY, this.ICustomTabsCallbackDefault, this.ColorUtilsCompanion, this.Messages_gKt, this.ToggleMessageCompanion, this.WakelockPlusApiCompanioncodec2, this.ToggleMessage, this.FlutterError, this.ICustomTabsCallback, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.WakelockPlusApiCodec, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
    }

    public final PlaybackInfo ColorUtils(ExoPlaybackException exoPlaybackException) {
        return new PlaybackInfo(this._CREATION, this.IsEnabledMessage, this.ArtificialStackFrames, this.ColorUtils, this.WakelockPlusApi, exoPlaybackException, this.IsEnabledMessageCompanion, this.CoroutineDebuggingKt, this._BOUNDARY, this.ICustomTabsCallbackDefault, this.ColorUtilsCompanion, this.Messages_gKt, this.ToggleMessageCompanion, this.WakelockPlusApiCompanioncodec2, this.ToggleMessage, this.FlutterError, this.ICustomTabsCallback, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.WakelockPlusApiCodec, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
    }

    public final PlaybackInfo IsEnabledMessageCompanion(boolean z) {
        return new PlaybackInfo(this._CREATION, this.IsEnabledMessage, this.ArtificialStackFrames, this.ColorUtils, this.WakelockPlusApi, this.WakelockPlusApiCompanion, z, this.CoroutineDebuggingKt, this._BOUNDARY, this.ICustomTabsCallbackDefault, this.ColorUtilsCompanion, this.Messages_gKt, this.ToggleMessageCompanion, this.WakelockPlusApiCompanioncodec2, this.ToggleMessage, this.FlutterError, this.ICustomTabsCallback, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.WakelockPlusApiCodec, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
    }

    public final PlaybackInfo IsEnabledMessageCompanion(MediaSource.MediaPeriodId mediaPeriodId) {
        return new PlaybackInfo(this._CREATION, this.IsEnabledMessage, this.ArtificialStackFrames, this.ColorUtils, this.WakelockPlusApi, this.WakelockPlusApiCompanion, this.IsEnabledMessageCompanion, this.CoroutineDebuggingKt, this._BOUNDARY, this.ICustomTabsCallbackDefault, mediaPeriodId, this.Messages_gKt, this.ToggleMessageCompanion, this.WakelockPlusApiCompanioncodec2, this.ToggleMessage, this.FlutterError, this.ICustomTabsCallback, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.WakelockPlusApiCodec, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
    }

    public final PlaybackInfo IsEnabledMessageCompanion(boolean z, int i, int i2) {
        return new PlaybackInfo(this._CREATION, this.IsEnabledMessage, this.ArtificialStackFrames, this.ColorUtils, this.WakelockPlusApi, this.WakelockPlusApiCompanion, this.IsEnabledMessageCompanion, this.CoroutineDebuggingKt, this._BOUNDARY, this.ICustomTabsCallbackDefault, this.ColorUtilsCompanion, z, i, i2, this.ToggleMessage, this.FlutterError, this.ICustomTabsCallback, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.WakelockPlusApiCodec, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
    }

    public final PlaybackInfo IsEnabledMessage(PlaybackParameters playbackParameters) {
        return new PlaybackInfo(this._CREATION, this.IsEnabledMessage, this.ArtificialStackFrames, this.ColorUtils, this.WakelockPlusApi, this.WakelockPlusApiCompanion, this.IsEnabledMessageCompanion, this.CoroutineDebuggingKt, this._BOUNDARY, this.ICustomTabsCallbackDefault, this.ColorUtilsCompanion, this.Messages_gKt, this.ToggleMessageCompanion, this.WakelockPlusApiCompanioncodec2, playbackParameters, this.FlutterError, this.ICustomTabsCallback, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.WakelockPlusApiCodec, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
    }

    public final PlaybackInfo IsEnabledMessage() {
        return new PlaybackInfo(this._CREATION, this.IsEnabledMessage, this.ArtificialStackFrames, this.ColorUtils, this.WakelockPlusApi, this.WakelockPlusApiCompanion, this.IsEnabledMessageCompanion, this.CoroutineDebuggingKt, this._BOUNDARY, this.ICustomTabsCallbackDefault, this.ColorUtilsCompanion, this.Messages_gKt, this.ToggleMessageCompanion, this.WakelockPlusApiCompanioncodec2, this.ToggleMessage, this.FlutterError, this.ICustomTabsCallback, IsEnabledMessageCompanion(), SystemClock.elapsedRealtime(), this.WakelockPlusApiCompanionExternalSyntheticLambda0);
    }

    public final long IsEnabledMessageCompanion() {
        long j;
        long j2;
        if (this.WakelockPlusApi != 3 || !this.Messages_gKt || this.WakelockPlusApiCompanioncodec2 != 0) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        do {
            j = this.WakelockPlusApiCodec;
            j2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        } while (j != this.WakelockPlusApiCodec);
        return Util.ColorUtilsCompanion(Util.ColorUtils(j2) + ((long) ((SystemClock.elapsedRealtime() - j) * this.ToggleMessage.FlutterError)));
    }

    public static MediaSource.MediaPeriodId ColorUtils() {
        return ICustomTabsCallbackStub;
    }
}

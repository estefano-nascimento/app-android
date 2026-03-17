package androidx.media3.exoplayer;

import androidx.media3.common.Timeline;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Allocator;

/* JADX INFO: loaded from: classes6.dex */
public interface LoadControl {

    @Deprecated
    public static final MediaSource.MediaPeriodId ColorUtils = new MediaSource.MediaPeriodId(new Object());

    Allocator ColorUtils();

    void ColorUtilsCompanion(PlayerId playerId);

    long FlutterError();

    void FlutterError(PlayerId playerId);

    void FlutterError(PlayerId playerId, Renderer[] rendererArr, ExoTrackSelection[] exoTrackSelectionArr);

    void IsEnabledMessage(PlayerId playerId);

    boolean IsEnabledMessage(Parameters parameters);

    boolean IsEnabledMessageCompanion();

    boolean IsEnabledMessageCompanion(Parameters parameters);

    public static final class Parameters {
        public final long ColorUtils;
        public final float ColorUtilsCompanion;
        public final long FlutterError;
        public final boolean IsEnabledMessage;
        public final MediaSource.MediaPeriodId IsEnabledMessageCompanion;
        public final long Messages_gKt;
        public final PlayerId ToggleMessage;
        public final Timeline ToggleMessageCompanion;
        public final boolean WakelockPlusApi;

        public Parameters(PlayerId playerId, Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, long j, long j2, float f, boolean z, boolean z2, long j3) {
            this.ToggleMessage = playerId;
            this.ToggleMessageCompanion = timeline;
            this.IsEnabledMessageCompanion = mediaPeriodId;
            this.FlutterError = j;
            this.ColorUtils = j2;
            this.ColorUtilsCompanion = f;
            this.IsEnabledMessage = z;
            this.WakelockPlusApi = z2;
            this.Messages_gKt = j3;
        }
    }
}

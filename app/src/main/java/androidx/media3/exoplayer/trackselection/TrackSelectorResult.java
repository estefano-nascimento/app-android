package androidx.media3.exoplayer.trackselection;

import androidx.media3.common.Tracks;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.RendererConfiguration;

/* JADX INFO: loaded from: classes6.dex */
public final class TrackSelectorResult {
    public final Object ColorUtils;
    public final RendererConfiguration[] ColorUtilsCompanion;
    public final int FlutterError;
    public final ExoTrackSelection[] IsEnabledMessage;
    public final Tracks IsEnabledMessageCompanion;

    public TrackSelectorResult(RendererConfiguration[] rendererConfigurationArr, ExoTrackSelection[] exoTrackSelectionArr, Tracks tracks, Object obj) {
        Assertions.ColorUtilsCompanion(rendererConfigurationArr.length == exoTrackSelectionArr.length);
        this.ColorUtilsCompanion = rendererConfigurationArr;
        this.IsEnabledMessage = (ExoTrackSelection[]) exoTrackSelectionArr.clone();
        this.IsEnabledMessageCompanion = tracks;
        this.ColorUtils = obj;
        this.FlutterError = rendererConfigurationArr.length;
    }

    public final boolean ColorUtils(TrackSelectorResult trackSelectorResult, int i) {
        return trackSelectorResult != null && Util.IsEnabledMessageCompanion(this.ColorUtilsCompanion[i], trackSelectorResult.ColorUtilsCompanion[i]) && Util.IsEnabledMessageCompanion(this.IsEnabledMessage[i], trackSelectorResult.IsEnabledMessage[i]);
    }
}

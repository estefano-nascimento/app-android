package androidx.media3.exoplayer.trackselection;

import androidx.media3.common.AudioAttributes;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.upstream.BandwidthMeter;

/* JADX INFO: loaded from: classes6.dex */
public abstract class TrackSelector {
    public BandwidthMeter FlutterError;
    public InvalidationListener IsEnabledMessageCompanion;

    public interface InvalidationListener {

        /* JADX INFO: renamed from: androidx.media3.exoplayer.trackselection.TrackSelector$InvalidationListener$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void ColorUtilsCompanion() {
            }
        }

        void ColorUtils();

        void IsEnabledMessage();
    }

    public void ColorUtils(AudioAttributes audioAttributes) {
    }

    public boolean ColorUtils() {
        return false;
    }

    public abstract TrackSelectorResult ColorUtilsCompanion(RendererCapabilities[] rendererCapabilitiesArr, TrackGroupArray trackGroupArray, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) throws ExoPlaybackException;

    public void IsEnabledMessage(TrackSelectionParameters trackSelectionParameters) {
    }

    public abstract void IsEnabledMessage(Object obj);

    public RendererCapabilities.Listener IsEnabledMessageCompanion() {
        return null;
    }

    public TrackSelectionParameters ColorUtilsCompanion() {
        return TrackSelectionParameters.FlutterError;
    }

    public void FlutterError() {
        this.IsEnabledMessageCompanion = null;
        this.FlutterError = null;
    }
}

package androidx.media3.exoplayer;

import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.exoplayer.MediaClock;

/* JADX INFO: loaded from: classes6.dex */
final class DefaultMediaClock implements MediaClock {
    private final PlaybackParametersListener ColorUtils;
    MediaClock ColorUtilsCompanion;
    final StandaloneMediaClock FlutterError;
    boolean IsEnabledMessage = true;
    Renderer IsEnabledMessageCompanion;
    private boolean ToggleMessage;

    public interface PlaybackParametersListener {
        void ColorUtils(PlaybackParameters playbackParameters);
    }

    public DefaultMediaClock(PlaybackParametersListener playbackParametersListener, Clock clock) {
        this.ColorUtils = playbackParametersListener;
        this.FlutterError = new StandaloneMediaClock(clock);
    }

    public final void ColorUtils() {
        this.ToggleMessage = true;
        StandaloneMediaClock standaloneMediaClock = this.FlutterError;
        if (standaloneMediaClock.ColorUtilsCompanion) {
            return;
        }
        standaloneMediaClock.ColorUtils = standaloneMediaClock.FlutterError.FlutterError();
        standaloneMediaClock.ColorUtilsCompanion = true;
    }

    public final void IsEnabledMessage() {
        this.ToggleMessage = false;
        StandaloneMediaClock standaloneMediaClock = this.FlutterError;
        if (standaloneMediaClock.ColorUtilsCompanion) {
            standaloneMediaClock.IsEnabledMessageCompanion = standaloneMediaClock.y_();
            if (standaloneMediaClock.ColorUtilsCompanion) {
                standaloneMediaClock.ColorUtils = standaloneMediaClock.FlutterError.FlutterError();
            }
            standaloneMediaClock.ColorUtilsCompanion = false;
        }
    }

    public final void FlutterError(long j) {
        StandaloneMediaClock standaloneMediaClock = this.FlutterError;
        standaloneMediaClock.IsEnabledMessageCompanion = j;
        if (standaloneMediaClock.ColorUtilsCompanion) {
            standaloneMediaClock.ColorUtils = standaloneMediaClock.FlutterError.FlutterError();
        }
    }

    @Override // androidx.media3.exoplayer.MediaClock
    public final long y_() {
        if (this.IsEnabledMessage) {
            return this.FlutterError.y_();
        }
        return ((MediaClock) Assertions.FlutterError(this.ColorUtilsCompanion)).y_();
    }

    @Override // androidx.media3.exoplayer.MediaClock
    public final void FlutterError(PlaybackParameters playbackParameters) {
        MediaClock mediaClock = this.ColorUtilsCompanion;
        if (mediaClock != null) {
            mediaClock.FlutterError(playbackParameters);
            playbackParameters = this.ColorUtilsCompanion.x_();
        }
        StandaloneMediaClock standaloneMediaClock = this.FlutterError;
        if (standaloneMediaClock.ColorUtilsCompanion) {
            standaloneMediaClock.IsEnabledMessageCompanion = standaloneMediaClock.y_();
            if (standaloneMediaClock.ColorUtilsCompanion) {
                standaloneMediaClock.ColorUtils = standaloneMediaClock.FlutterError.FlutterError();
            }
        }
        standaloneMediaClock.IsEnabledMessage = playbackParameters;
    }

    @Override // androidx.media3.exoplayer.MediaClock
    public final PlaybackParameters x_() {
        MediaClock mediaClock = this.ColorUtilsCompanion;
        if (mediaClock != null) {
            return mediaClock.x_();
        }
        return this.FlutterError.IsEnabledMessage;
    }

    @Override // androidx.media3.exoplayer.MediaClock
    public final boolean z_() {
        if (!this.IsEnabledMessage) {
            return ((MediaClock) Assertions.FlutterError(this.ColorUtilsCompanion)).z_();
        }
        return MediaClock.CC.IsEnabledMessage();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long FlutterError(boolean r7) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.DefaultMediaClock.FlutterError(boolean):long");
    }
}

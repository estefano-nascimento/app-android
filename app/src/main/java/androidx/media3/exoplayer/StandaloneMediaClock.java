package androidx.media3.exoplayer;

import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.MediaClock;

/* JADX INFO: loaded from: classes6.dex */
public final class StandaloneMediaClock implements MediaClock {
    long ColorUtils;
    boolean ColorUtilsCompanion;
    final Clock FlutterError;
    PlaybackParameters IsEnabledMessage = PlaybackParameters.ColorUtils;
    long IsEnabledMessageCompanion;

    public StandaloneMediaClock(Clock clock) {
        this.FlutterError = clock;
    }

    @Override // androidx.media3.exoplayer.MediaClock
    public final long y_() {
        long jColorUtilsCompanion;
        long j = this.IsEnabledMessageCompanion;
        if (!this.ColorUtilsCompanion) {
            return j;
        }
        long jFlutterError = this.FlutterError.FlutterError() - this.ColorUtils;
        if (this.IsEnabledMessage.FlutterError == 1.0f) {
            jColorUtilsCompanion = Util.ColorUtilsCompanion(jFlutterError);
        } else {
            jColorUtilsCompanion = jFlutterError * ((long) this.IsEnabledMessage.IsEnabledMessageCompanion);
        }
        return j + jColorUtilsCompanion;
    }

    @Override // androidx.media3.exoplayer.MediaClock
    public final void FlutterError(PlaybackParameters playbackParameters) {
        if (this.ColorUtilsCompanion) {
            this.IsEnabledMessageCompanion = y_();
            if (this.ColorUtilsCompanion) {
                this.ColorUtils = this.FlutterError.FlutterError();
            }
        }
        this.IsEnabledMessage = playbackParameters;
    }

    @Override // androidx.media3.exoplayer.MediaClock
    public final /* synthetic */ boolean z_() {
        return MediaClock.CC.IsEnabledMessage();
    }

    @Override // androidx.media3.exoplayer.MediaClock
    public final PlaybackParameters x_() {
        return this.IsEnabledMessage;
    }
}

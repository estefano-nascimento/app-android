package androidx.media3.common;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes6.dex */
public final class PlaybackParameters {
    public final float ColorUtilsCompanion;
    public final float FlutterError;
    public final int IsEnabledMessageCompanion;
    public static final PlaybackParameters ColorUtils = new PlaybackParameters(1.0f);
    private static final String Messages_gKt = Util.WakelockPlusApi(0);
    private static final String IsEnabledMessage = Util.WakelockPlusApi(1);

    public PlaybackParameters(float f) {
        this(f, 1.0f);
    }

    public PlaybackParameters(float f, float f2) {
        Assertions.ColorUtilsCompanion(f > 0.0f);
        Assertions.ColorUtilsCompanion(f2 > 0.0f);
        this.FlutterError = f;
        this.ColorUtilsCompanion = f2;
        this.IsEnabledMessageCompanion = Math.round(f * 1000.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PlaybackParameters playbackParameters = (PlaybackParameters) obj;
        return this.FlutterError == playbackParameters.FlutterError && this.ColorUtilsCompanion == playbackParameters.ColorUtilsCompanion;
    }

    public final int hashCode() {
        return ((Float.floatToRawIntBits(this.FlutterError) + 527) * 31) + Float.floatToRawIntBits(this.ColorUtilsCompanion);
    }

    public final String toString() {
        return Util.IsEnabledMessage("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.FlutterError), Float.valueOf(this.ColorUtilsCompanion));
    }
}

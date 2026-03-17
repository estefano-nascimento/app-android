package androidx.media3.exoplayer.audio;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import com.google.android.recaptcha.RecaptchaDefinitions;

/* JADX INFO: loaded from: classes6.dex */
final class AudioTimestampPoller {
    final AudioTimestampWrapper ColorUtils;
    long ColorUtilsCompanion;
    long FlutterError;
    long IsEnabledMessage;
    long IsEnabledMessageCompanion;
    int Messages_gKt;

    public AudioTimestampPoller(AudioTrack audioTrack) {
        this.ColorUtils = new AudioTimestampWrapper(audioTrack);
        IsEnabledMessageCompanion(0);
    }

    final void IsEnabledMessageCompanion(int i) {
        this.Messages_gKt = i;
        if (i == 0) {
            this.IsEnabledMessage = 0L;
            this.FlutterError = -1L;
            this.ColorUtilsCompanion = System.nanoTime() / 1000;
            this.IsEnabledMessageCompanion = RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT;
            return;
        }
        if (i == 1) {
            this.IsEnabledMessageCompanion = RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT;
            return;
        }
        if (i == 2 || i == 3) {
            this.IsEnabledMessageCompanion = 10000000L;
        } else {
            if (i != 4) {
                throw new IllegalStateException();
            }
            this.IsEnabledMessageCompanion = 500000L;
        }
    }

    static final class AudioTimestampWrapper {
        boolean ColorUtils;
        long ColorUtilsCompanion;
        long FlutterError;
        final AudioTimestamp IsEnabledMessage = new AudioTimestamp();
        final AudioTrack IsEnabledMessageCompanion;
        long ToggleMessage;
        long WakelockPlusApiCompanion;

        public AudioTimestampWrapper(AudioTrack audioTrack) {
            this.IsEnabledMessageCompanion = audioTrack;
        }
    }
}

package androidx.media3.common.audio;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
class SynchronizedSonicAudioProcessor implements AudioProcessor {
    final SonicAudioProcessor FlutterError;
    final Object IsEnabledMessage;

    public final long IsEnabledMessageCompanion(long j) {
        long jColorUtils;
        synchronized (this.IsEnabledMessage) {
            SonicAudioProcessor sonicAudioProcessor = this.FlutterError;
            if (sonicAudioProcessor.ColorUtilsCompanion >= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
                long j2 = sonicAudioProcessor.ColorUtils;
                Sonic sonic = (Sonic) Assertions.FlutterError(sonicAudioProcessor.Messages_gKt);
                long j3 = j2 - ((long) ((sonic.ColorUtilsCompanion * sonic.IsEnabledMessageCompanion) * 2));
                if (sonicAudioProcessor.IsEnabledMessage.ColorUtils == sonicAudioProcessor.FlutterError.ColorUtils) {
                    jColorUtils = Util.ColorUtils(j, sonicAudioProcessor.ColorUtilsCompanion, j3);
                } else {
                    jColorUtils = Util.ColorUtils(j, sonicAudioProcessor.ColorUtilsCompanion * ((long) sonicAudioProcessor.FlutterError.ColorUtils), j3 * ((long) sonicAudioProcessor.IsEnabledMessage.ColorUtils));
                }
            } else {
                jColorUtils = (long) (j / ((double) sonicAudioProcessor.ToggleMessageCompanion));
            }
        }
        return jColorUtils;
    }

    public final long Messages_gKt() {
        long j;
        synchronized (this.IsEnabledMessage) {
            SonicAudioProcessor sonicAudioProcessor = this.FlutterError;
            long j2 = sonicAudioProcessor.ColorUtils;
            Sonic sonic = (Sonic) Assertions.FlutterError(sonicAudioProcessor.Messages_gKt);
            j = j2 - ((long) ((sonic.ColorUtilsCompanion * sonic.IsEnabledMessageCompanion) * 2));
        }
        return j;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final AudioProcessor.AudioFormat ColorUtils(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        AudioProcessor.AudioFormat audioFormatColorUtils;
        synchronized (this.IsEnabledMessage) {
            audioFormatColorUtils = this.FlutterError.ColorUtils(audioFormat);
        }
        return audioFormatColorUtils;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final boolean ColorUtils() {
        boolean zColorUtils;
        synchronized (this.IsEnabledMessage) {
            zColorUtils = this.FlutterError.ColorUtils();
        }
        return zColorUtils;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void IsEnabledMessage(ByteBuffer byteBuffer) {
        synchronized (this.IsEnabledMessage) {
            this.FlutterError.IsEnabledMessage(byteBuffer);
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void IsEnabledMessageCompanion() {
        synchronized (this.IsEnabledMessage) {
            this.FlutterError.IsEnabledMessageCompanion();
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final ByteBuffer IsEnabledMessage() {
        ByteBuffer byteBufferIsEnabledMessage;
        synchronized (this.IsEnabledMessage) {
            byteBufferIsEnabledMessage = this.FlutterError.IsEnabledMessage();
        }
        return byteBufferIsEnabledMessage;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final boolean FlutterError() {
        boolean zFlutterError;
        synchronized (this.IsEnabledMessage) {
            zFlutterError = this.FlutterError.FlutterError();
        }
        return zFlutterError;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void ColorUtilsCompanion() {
        synchronized (this.IsEnabledMessage) {
            this.FlutterError.ColorUtilsCompanion();
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void WakelockPlusApi() {
        synchronized (this.IsEnabledMessage) {
            this.FlutterError.WakelockPlusApi();
        }
    }
}

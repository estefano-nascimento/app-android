package androidx.media3.exoplayer.audio;

import android.os.Handler;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.audio.AudioSink;

/* JADX INFO: loaded from: classes6.dex */
public interface AudioRendererEventListener {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.audio.AudioRendererEventListener$-CC */
    public final /* synthetic */ class CC {
        public static void ArtificialStackFrames() {
        }

        public static void ColorUtils() {
        }

        public static void ColorUtilsCompanion() {
        }

        public static void FlutterError() {
        }

        public static void IsEnabledMessage() {
        }

        public static void IsEnabledMessageCompanion() {
        }

        public static void Messages_gKt() {
        }

        public static void ToggleMessage() {
        }

        public static void ToggleMessageCompanion() {
        }

        public static void WakelockPlusApi() {
        }

        public static void WakelockPlusApiCompanion() {
        }

        public static void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        }
    }

    void ColorUtils(DecoderCounters decoderCounters);

    void ColorUtils(String str, long j, long j2);

    void ColorUtilsCompanion(Exception exc);

    void FlutterError(long j);

    void FlutterError(Format format, DecoderReuseEvaluation decoderReuseEvaluation);

    void FlutterError(DecoderCounters decoderCounters);

    void FlutterError(AudioSink.AudioTrackConfig audioTrackConfig);

    void FlutterError(Exception exc);

    void FlutterError(String str);

    void FlutterError(boolean z);

    void IsEnabledMessage(int i, long j, long j2);

    void IsEnabledMessageCompanion(AudioSink.AudioTrackConfig audioTrackConfig);

    public static final class EventDispatcher {
        final AudioRendererEventListener ColorUtils;
        final Handler FlutterError;

        public EventDispatcher(Handler handler, AudioRendererEventListener audioRendererEventListener) {
            this.FlutterError = audioRendererEventListener != null ? (Handler) Assertions.FlutterError(handler) : null;
            this.ColorUtils = audioRendererEventListener;
        }
    }
}

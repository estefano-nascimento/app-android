package androidx.media3.exoplayer.video;

import android.os.Handler;
import androidx.media3.common.Format;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;

/* JADX INFO: loaded from: classes6.dex */
public interface VideoRendererEventListener {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.video.VideoRendererEventListener$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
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
    }

    void ColorUtils(VideoSize videoSize);

    void ColorUtils(Object obj, long j);

    void ColorUtils(String str);

    void FlutterError(int i, long j);

    void IsEnabledMessage(long j, int i);

    void IsEnabledMessage(DecoderCounters decoderCounters);

    void IsEnabledMessage(String str, long j, long j2);

    void IsEnabledMessageCompanion(Exception exc);

    void a_(Format format, DecoderReuseEvaluation decoderReuseEvaluation);

    void a_(DecoderCounters decoderCounters);

    public static final class EventDispatcher {
        final Handler FlutterError;
        final VideoRendererEventListener IsEnabledMessageCompanion;

        public EventDispatcher(Handler handler, VideoRendererEventListener videoRendererEventListener) {
            this.FlutterError = videoRendererEventListener != null ? (Handler) Assertions.FlutterError(handler) : null;
            this.IsEnabledMessageCompanion = videoRendererEventListener;
        }
    }
}

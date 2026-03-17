package androidx.media3.exoplayer.video;

import android.view.Surface;
import androidx.media3.common.Effect;
import androidx.media3.common.Format;
import androidx.media3.common.util.Size;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public interface VideoSink {

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface InputType {
    }

    public interface Listener {
        public static final Listener IsEnabledMessageCompanion = new Listener() { // from class: androidx.media3.exoplayer.video.VideoSink.Listener.1
            @Override // androidx.media3.exoplayer.video.VideoSink.Listener
            public final void ColorUtils() {
            }

            @Override // androidx.media3.exoplayer.video.VideoSink.Listener
            public final void IsEnabledMessage(VideoSinkException videoSinkException) {
            }

            @Override // androidx.media3.exoplayer.video.VideoSink.Listener
            public final void IsEnabledMessageCompanion() {
            }
        };

        void ColorUtils();

        void IsEnabledMessage(VideoSinkException videoSinkException);

        void IsEnabledMessageCompanion();
    }

    void ColorUtils(Surface surface, Size size);

    void ColorUtilsCompanion(float f);

    void ColorUtilsCompanion(long j, long j2) throws VideoSinkException;

    void ColorUtilsCompanion(boolean z);

    Surface FlutterError();

    void FlutterError(long j, long j2);

    void FlutterError(Format format) throws VideoSinkException;

    void FlutterError(List<Effect> list);

    void IsEnabledMessage();

    void IsEnabledMessage(VideoFrameMetadataListener videoFrameMetadataListener);

    void IsEnabledMessage(boolean z);

    long IsEnabledMessageCompanion(long j, boolean z);

    void IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(Format format);

    void IsEnabledMessageCompanion(Listener listener, Executor executor);

    boolean Messages_gKt();

    boolean ToggleMessage();

    boolean ToggleMessageCompanion();

    void WakelockPlusApi();

    boolean WakelockPlusApiCompanion();

    void WakelockPlusApiCompanionExternalSyntheticLambda0();

    void WakelockPlusApiCompanionExternalSyntheticLambda1();

    void WakelockPlusApiCompanioncodec2();

    public static final class VideoSinkException extends Exception {
        public final Format IsEnabledMessageCompanion;

        public VideoSinkException(Throwable th, Format format) {
            super(th);
            this.IsEnabledMessageCompanion = format;
        }
    }
}

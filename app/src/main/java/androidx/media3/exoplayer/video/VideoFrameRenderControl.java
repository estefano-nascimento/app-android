package androidx.media3.exoplayer.video;

import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.LongArrayQueue;
import androidx.media3.common.util.TimedValueQueue;
import androidx.media3.exoplayer.video.VideoFrameReleaseControl;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
final class VideoFrameRenderControl {
    long ColorUtils;
    final FrameRenderer ColorUtilsCompanion;
    final VideoFrameReleaseControl Messages_gKt;
    private VideoSize WakelockPlusApiCompanion;
    final VideoFrameReleaseControl.FrameReleaseInfo ToggleMessage = new VideoFrameReleaseControl.FrameReleaseInfo();
    final TimedValueQueue<VideoSize> WakelockPlusApi = new TimedValueQueue<>();
    final TimedValueQueue<Long> ToggleMessageCompanion = new TimedValueQueue<>();
    final LongArrayQueue FlutterError = new LongArrayQueue();
    VideoSize IsEnabledMessage = VideoSize.FlutterError;
    long IsEnabledMessageCompanion = C.TIME_UNSET;

    interface FrameRenderer {
        void ColorUtils();

        void IsEnabledMessage(long j, boolean z);

        void IsEnabledMessageCompanion(VideoSize videoSize);
    }

    public VideoFrameRenderControl(FrameRenderer frameRenderer, VideoFrameReleaseControl videoFrameReleaseControl) {
        this.ColorUtilsCompanion = frameRenderer;
        this.Messages_gKt = videoFrameReleaseControl;
    }

    private static <T> T FlutterError(TimedValueQueue<T> timedValueQueue) {
        Assertions.ColorUtilsCompanion(timedValueQueue.ColorUtilsCompanion() > 0);
        while (timedValueQueue.ColorUtilsCompanion() > 1) {
            timedValueQueue.IsEnabledMessageCompanion();
        }
        return (T) Assertions.FlutterError(timedValueQueue.IsEnabledMessageCompanion());
    }

    public final void IsEnabledMessageCompanion() {
        LongArrayQueue longArrayQueue = this.FlutterError;
        longArrayQueue.IsEnabledMessage = 0;
        longArrayQueue.ColorUtils = -1;
        longArrayQueue.ColorUtilsCompanion = 0;
        this.IsEnabledMessageCompanion = C.TIME_UNSET;
        if (this.ToggleMessageCompanion.ColorUtilsCompanion() > 0) {
            this.ToggleMessageCompanion.IsEnabledMessage(0L, Long.valueOf(((Long) FlutterError(this.ToggleMessageCompanion)).longValue()));
        }
        if (this.WakelockPlusApiCompanion == null) {
            if (this.WakelockPlusApi.ColorUtilsCompanion() > 0) {
                this.WakelockPlusApiCompanion = (VideoSize) FlutterError(this.WakelockPlusApi);
            }
        } else {
            TimedValueQueue<VideoSize> timedValueQueue = this.WakelockPlusApi;
            synchronized (timedValueQueue) {
                timedValueQueue.ColorUtils = 0;
                timedValueQueue.FlutterError = 0;
                Arrays.fill(timedValueQueue.IsEnabledMessage, (Object) null);
            }
        }
    }
}

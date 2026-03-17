package androidx.media3.exoplayer.video;

import android.content.Context;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlaybackException;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
public final class VideoFrameReleaseControl {
    private boolean ArtificialStackFrames;
    final VideoFrameReleaseHelper ColorUtilsCompanion;
    long IsEnabledMessageCompanion;
    boolean ToggleMessage;
    private final FrameTimingEvaluator ToggleMessageCompanion;
    private final long WakelockPlusApi;
    int IsEnabledMessage = 0;
    private long WakelockPlusApiCompanion = C.TIME_UNSET;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1 = C.TIME_UNSET;
    long FlutterError = C.TIME_UNSET;
    float Messages_gKt = 1.0f;
    Clock ColorUtils = Clock.ColorUtilsCompanion;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface FrameReleaseAction {
    }

    public interface FrameTimingEvaluator {
        boolean ColorUtils(long j, long j2, boolean z, boolean z2) throws ExoPlaybackException;

        boolean IsEnabledMessageCompanion(long j, long j2);

        boolean IsEnabledMessageCompanion(long j, boolean z);
    }

    public static class FrameReleaseInfo {
        long ColorUtilsCompanion = C.TIME_UNSET;
        long FlutterError = C.TIME_UNSET;

        static /* synthetic */ void ColorUtilsCompanion(FrameReleaseInfo frameReleaseInfo) {
            frameReleaseInfo.ColorUtilsCompanion = C.TIME_UNSET;
            frameReleaseInfo.FlutterError = C.TIME_UNSET;
        }
    }

    public VideoFrameReleaseControl(Context context, FrameTimingEvaluator frameTimingEvaluator, long j) {
        this.ToggleMessageCompanion = frameTimingEvaluator;
        this.WakelockPlusApi = j;
        this.ColorUtilsCompanion = new VideoFrameReleaseHelper(context);
    }

    public final boolean FlutterError() {
        boolean z = this.IsEnabledMessage != 3;
        this.IsEnabledMessage = 3;
        this.IsEnabledMessageCompanion = Util.ColorUtilsCompanion(this.ColorUtils.FlutterError());
        return z;
    }

    public final boolean IsEnabledMessageCompanion(boolean z) {
        if (z && this.IsEnabledMessage == 3) {
            this.FlutterError = C.TIME_UNSET;
            return true;
        }
        if (this.FlutterError == C.TIME_UNSET) {
            return false;
        }
        if (this.ColorUtils.FlutterError() < this.FlutterError) {
            return true;
        }
        this.FlutterError = C.TIME_UNSET;
        return false;
    }

    public final void ColorUtilsCompanion(boolean z) {
        this.ArtificialStackFrames = z;
        this.FlutterError = this.WakelockPlusApi > 0 ? this.ColorUtils.FlutterError() + this.WakelockPlusApi : C.TIME_UNSET;
    }

    public final int IsEnabledMessage(long j, long j2, long j3, long j4, boolean z, FrameReleaseInfo frameReleaseInfo) throws ExoPlaybackException {
        FrameReleaseInfo.ColorUtilsCompanion(frameReleaseInfo);
        if (this.WakelockPlusApiCompanion == C.TIME_UNSET) {
            this.WakelockPlusApiCompanion = j2;
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 != j) {
            this.ColorUtilsCompanion.IsEnabledMessage(j);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = j;
        }
        frameReleaseInfo.ColorUtilsCompanion = FlutterError(j2, j3, j);
        if (ColorUtils(j2, frameReleaseInfo.ColorUtilsCompanion, j4)) {
            return 0;
        }
        if (!this.ToggleMessage || j2 == this.WakelockPlusApiCompanion) {
            return 5;
        }
        long jColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion();
        frameReleaseInfo.FlutterError = this.ColorUtilsCompanion.ColorUtils((frameReleaseInfo.ColorUtilsCompanion * 1000) + jColorUtilsCompanion);
        frameReleaseInfo.ColorUtilsCompanion = (frameReleaseInfo.FlutterError - jColorUtilsCompanion) / 1000;
        boolean z2 = (this.FlutterError == C.TIME_UNSET || this.ArtificialStackFrames) ? false : true;
        if (this.ToggleMessageCompanion.ColorUtils(frameReleaseInfo.ColorUtilsCompanion, j2, z, z2)) {
            return 4;
        }
        return this.ToggleMessageCompanion.IsEnabledMessageCompanion(frameReleaseInfo.ColorUtilsCompanion, z) ? z2 ? 3 : 2 : frameReleaseInfo.ColorUtilsCompanion > 50000 ? 5 : 1;
    }

    private long FlutterError(long j, long j2, long j3) {
        long j4 = (long) ((j3 - j) / ((double) this.Messages_gKt));
        return this.ToggleMessage ? j4 - (Util.ColorUtilsCompanion(this.ColorUtils.FlutterError()) - j2) : j4;
    }

    private boolean ColorUtils(long j, long j2, long j3) {
        if (this.FlutterError != C.TIME_UNSET && !this.ArtificialStackFrames) {
            return false;
        }
        int i = this.IsEnabledMessage;
        if (i == 0) {
            return this.ToggleMessage;
        }
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return j >= j3;
        }
        if (i == 3) {
            return this.ToggleMessage && this.ToggleMessageCompanion.IsEnabledMessageCompanion(j2, Util.ColorUtilsCompanion(this.ColorUtils.FlutterError()) - this.IsEnabledMessageCompanion);
        }
        throw new IllegalStateException();
    }

    public final void ColorUtilsCompanion() {
        VideoFrameReleaseHelper videoFrameReleaseHelper = this.ColorUtilsCompanion;
        videoFrameReleaseHelper.IsEnabledMessageCompanion = 0L;
        videoFrameReleaseHelper.ColorUtilsCompanion = -1L;
        videoFrameReleaseHelper.ToggleMessage = -1L;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = C.TIME_UNSET;
        this.WakelockPlusApiCompanion = C.TIME_UNSET;
        this.IsEnabledMessage = Math.min(this.IsEnabledMessage, 1);
        this.FlutterError = C.TIME_UNSET;
    }
}

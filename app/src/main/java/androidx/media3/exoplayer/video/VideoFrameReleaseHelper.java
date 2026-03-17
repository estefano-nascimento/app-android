package androidx.media3.exoplayer.video;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.firebase.messaging.Constants;

/* JADX INFO: loaded from: classes6.dex */
public final class VideoFrameReleaseHelper {
    private boolean ArtificialStackFrames;
    final FixedFrameRateEstimator ColorUtils = new FixedFrameRateEstimator();
    long ColorUtilsCompanion;
    private final VSyncSampler CoroutineDebuggingKt;
    float FlutterError;
    private long ICustomTabsCallback;
    int IsEnabledMessage;
    long IsEnabledMessageCompanion;
    private final DisplayHelper Messages_gKt;
    long ToggleMessage;
    private long ToggleMessageCompanion;
    private long WakelockPlusApi;
    private long WakelockPlusApiCodec;
    float WakelockPlusApiCompanion;
    private Surface WakelockPlusApiCompanionExternalSyntheticLambda0;
    private float WakelockPlusApiCompanionExternalSyntheticLambda1;
    private float WakelockPlusApiCompanioncodec2;

    public VideoFrameReleaseHelper(Context context) {
        DisplayManager displayManager;
        DisplayHelper displayHelper = (context == null || (displayManager = (DisplayManager) context.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION)) == null) ? null : new DisplayHelper(displayManager);
        this.Messages_gKt = displayHelper;
        this.CoroutineDebuggingKt = displayHelper != null ? VSyncSampler.FlutterError() : null;
        this.WakelockPlusApiCodec = C.TIME_UNSET;
        this.ICustomTabsCallback = C.TIME_UNSET;
        this.FlutterError = -1.0f;
        this.WakelockPlusApiCompanion = 1.0f;
        this.IsEnabledMessage = 0;
    }

    public final void FlutterError(Surface surface) {
        if (surface instanceof PlaceholderSurface) {
            surface = null;
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 == surface) {
            return;
        }
        ColorUtils();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = surface;
        IsEnabledMessageCompanion(true);
    }

    public final void IsEnabledMessage(long j) {
        long j2 = this.ToggleMessage;
        if (j2 != -1) {
            this.ColorUtilsCompanion = j2;
            this.WakelockPlusApi = this.ToggleMessageCompanion;
        }
        this.IsEnabledMessageCompanion++;
        this.ColorUtils.ColorUtilsCompanion(j * 1000);
        IsEnabledMessageCompanion();
    }

    public final void IsEnabledMessage() {
        this.ArtificialStackFrames = false;
        DisplayHelper displayHelper = this.Messages_gKt;
        if (displayHelper != null) {
            displayHelper.IsEnabledMessageCompanion.unregisterDisplayListener(displayHelper);
            ((VSyncSampler) Assertions.FlutterError(this.CoroutineDebuggingKt)).ColorUtilsCompanion.sendEmptyMessage(3);
        }
        ColorUtils();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long ColorUtils(long r11) {
        /*
            r10 = this;
            long r0 = r10.ColorUtilsCompanion
            r2 = -1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L42
            androidx.media3.exoplayer.video.FixedFrameRateEstimator r0 = r10.ColorUtils
            androidx.media3.exoplayer.video.FixedFrameRateEstimator$Matcher r0 = r0.ColorUtils
            long r4 = r0.ColorUtilsCompanion
            r6 = 15
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 <= 0) goto L42
            int r0 = r0.IsEnabledMessage
            if (r0 != 0) goto L42
            androidx.media3.exoplayer.video.FixedFrameRateEstimator r0 = r10.ColorUtils
            long r0 = r0.FlutterError()
            long r4 = r10.WakelockPlusApi
            long r6 = r10.IsEnabledMessageCompanion
            long r8 = r10.ColorUtilsCompanion
            long r6 = r6 - r8
            long r0 = r0 * r6
            float r0 = (float) r0
            float r1 = r10.WakelockPlusApiCompanion
            float r0 = r0 / r1
            long r0 = (long) r0
            long r4 = r4 + r0
            long r0 = r11 - r4
            long r0 = java.lang.Math.abs(r0)
            r6 = 20000000(0x1312d00, double:9.881313E-317)
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 > 0) goto L3a
            goto L43
        L3a:
            r0 = 0
            r10.IsEnabledMessageCompanion = r0
            r10.ColorUtilsCompanion = r2
            r10.ToggleMessage = r2
        L42:
            r4 = r11
        L43:
            long r11 = r10.IsEnabledMessageCompanion
            r10.ToggleMessage = r11
            r10.ToggleMessageCompanion = r4
            androidx.media3.exoplayer.video.VideoFrameReleaseHelper$VSyncSampler r11 = r10.CoroutineDebuggingKt
            if (r11 == 0) goto L69
            long r0 = r10.WakelockPlusApiCodec
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r12 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r12 == 0) goto L69
            long r6 = r11.FlutterError
            int r11 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r11 != 0) goto L5f
            return r4
        L5f:
            long r8 = r10.WakelockPlusApiCodec
            long r11 = ColorUtilsCompanion(r4, r6, r8)
            long r0 = r10.ICustomTabsCallback
            long r11 = r11 - r0
            return r11
        L69:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.video.VideoFrameReleaseHelper.ColorUtils(long):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void IsEnabledMessageCompanion() {
        /*
            r10 = this;
            int r0 = androidx.media3.common.util.Util.ToggleMessage
            r1 = 30
            if (r0 < r1) goto La3
            android.view.Surface r0 = r10.WakelockPlusApiCompanionExternalSyntheticLambda0
            if (r0 == 0) goto La3
            androidx.media3.exoplayer.video.FixedFrameRateEstimator r0 = r10.ColorUtils
            androidx.media3.exoplayer.video.FixedFrameRateEstimator$Matcher r0 = r0.ColorUtils
            long r2 = r0.ColorUtilsCompanion
            r4 = 15
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r2 <= 0) goto L42
            int r0 = r0.IsEnabledMessage
            if (r0 != 0) goto L42
            androidx.media3.exoplayer.video.FixedFrameRateEstimator r0 = r10.ColorUtils
            androidx.media3.exoplayer.video.FixedFrameRateEstimator$Matcher r2 = r0.ColorUtils
            long r6 = r2.ColorUtilsCompanion
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 <= 0) goto L40
            int r2 = r2.IsEnabledMessage
            if (r2 != 0) goto L40
            androidx.media3.exoplayer.video.FixedFrameRateEstimator$Matcher r0 = r0.ColorUtils
            long r6 = r0.IsEnabledMessageCompanion
            r8 = 0
            int r2 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r2 == 0) goto L37
            long r8 = r0.FlutterError
            long r8 = r8 / r6
        L37:
            double r6 = (double) r8
            r8 = 4741671816366391296(0x41cdcd6500000000, double:1.0E9)
            double r8 = r8 / r6
            float r0 = (float) r8
            goto L44
        L40:
            r0 = r3
            goto L44
        L42:
            float r0 = r10.FlutterError
        L44:
            float r2 = r10.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 != 0) goto L4b
            return
        L4b:
            int r6 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r6 == 0) goto L95
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 == 0) goto L95
            androidx.media3.exoplayer.video.FixedFrameRateEstimator r1 = r10.ColorUtils
            androidx.media3.exoplayer.video.FixedFrameRateEstimator$Matcher r1 = r1.ColorUtils
            long r2 = r1.ColorUtilsCompanion
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L86
            int r1 = r1.IsEnabledMessage
            if (r1 != 0) goto L86
            androidx.media3.exoplayer.video.FixedFrameRateEstimator r1 = r10.ColorUtils
            androidx.media3.exoplayer.video.FixedFrameRateEstimator$Matcher r2 = r1.ColorUtils
            long r6 = r2.ColorUtilsCompanion
            int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r3 <= 0) goto L74
            int r2 = r2.IsEnabledMessage
            if (r2 != 0) goto L74
            androidx.media3.exoplayer.video.FixedFrameRateEstimator$Matcher r1 = r1.ColorUtils
            long r1 = r1.FlutterError
            goto L79
        L74:
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L79:
            r3 = 5000000000(0x12a05f200, double:2.470328229E-314)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 < 0) goto L86
            r1 = 1017370378(0x3ca3d70a, float:0.02)
            goto L88
        L86:
            r1 = 1065353216(0x3f800000, float:1.0)
        L88:
            float r2 = r10.WakelockPlusApiCompanionExternalSyntheticLambda1
            float r2 = r0 - r2
            float r2 = java.lang.Math.abs(r2)
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 < 0) goto La3
            goto L9d
        L95:
            if (r6 != 0) goto L9d
            androidx.media3.exoplayer.video.FixedFrameRateEstimator r2 = r10.ColorUtils
            int r2 = r2.IsEnabledMessage
            if (r2 < r1) goto La3
        L9d:
            r10.WakelockPlusApiCompanionExternalSyntheticLambda1 = r0
            r0 = 0
            r10.IsEnabledMessageCompanion(r0)
        La3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.video.VideoFrameReleaseHelper.IsEnabledMessageCompanion():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void IsEnabledMessageCompanion(boolean r4) {
        /*
            r3 = this;
            int r0 = androidx.media3.common.util.Util.ToggleMessage
            r1 = 30
            if (r0 < r1) goto L2f
            android.view.Surface r0 = r3.WakelockPlusApiCompanionExternalSyntheticLambda0
            if (r0 == 0) goto L2f
            int r1 = r3.IsEnabledMessage
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == r2) goto L2f
            boolean r1 = r3.ArtificialStackFrames
            if (r1 == 0) goto L20
            float r1 = r3.WakelockPlusApiCompanionExternalSyntheticLambda1
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 == 0) goto L20
            float r2 = r3.WakelockPlusApiCompanion
            float r1 = r1 * r2
            goto L21
        L20:
            r1 = 0
        L21:
            if (r4 != 0) goto L2a
            float r4 = r3.WakelockPlusApiCompanioncodec2
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 != 0) goto L2a
            return
        L2a:
            r3.WakelockPlusApiCompanioncodec2 = r1
            androidx.media3.exoplayer.video.VideoFrameReleaseHelper.Api30.IsEnabledMessage(r0, r1)
        L2f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.video.VideoFrameReleaseHelper.IsEnabledMessageCompanion(boolean):void");
    }

    private void ColorUtils() {
        Surface surface;
        if (Util.ToggleMessage < 30 || (surface = this.WakelockPlusApiCompanionExternalSyntheticLambda0) == null || this.IsEnabledMessage == Integer.MIN_VALUE || this.WakelockPlusApiCompanioncodec2 == 0.0f) {
            return;
        }
        this.WakelockPlusApiCompanioncodec2 = 0.0f;
        Api30.IsEnabledMessage(surface, 0.0f);
    }

    private static long ColorUtilsCompanion(long j, long j2, long j3) {
        long j4;
        long j5 = j2 + (((j - j2) / j3) * j3);
        if (j <= j5) {
            j4 = j5 - j3;
        } else {
            j5 = j3 + j5;
            j4 = j5;
        }
        return j5 - j >= j - j4 ? j4 : j5;
    }

    static final class Api30 {
        private Api30() {
        }

        public static void IsEnabledMessage(Surface surface, float f) {
            try {
                surface.setFrameRate(f, f == 0.0f ? 0 : 1);
            } catch (IllegalStateException e) {
                Log.ColorUtilsCompanion("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
            }
        }
    }

    final class DisplayHelper implements DisplayManager.DisplayListener {
        final DisplayManager IsEnabledMessageCompanion;

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i) {
        }

        public DisplayHelper(DisplayManager displayManager) {
            this.IsEnabledMessageCompanion = displayManager;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i) {
            if (i == 0) {
                VideoFrameReleaseHelper.ColorUtilsCompanion(VideoFrameReleaseHelper.this, this.IsEnabledMessageCompanion.getDisplay(0));
            }
        }
    }

    static final class VSyncSampler implements Choreographer.FrameCallback, Handler.Callback {
        private static final VSyncSampler ColorUtils = new VSyncSampler();
        final Handler ColorUtilsCompanion;
        public volatile long FlutterError = C.TIME_UNSET;
        private Choreographer IsEnabledMessage;
        private final HandlerThread IsEnabledMessageCompanion;
        private int Messages_gKt;

        private VSyncSampler() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.IsEnabledMessageCompanion = handlerThread;
            handlerThread.start();
            Handler handlerFlutterError = Util.FlutterError(handlerThread.getLooper(), this);
            this.ColorUtilsCompanion = handlerFlutterError;
            handlerFlutterError.sendEmptyMessage(1);
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            this.FlutterError = j;
            ((Choreographer) Assertions.FlutterError(this.IsEnabledMessage)).postFrameCallbackDelayed(this, 500L);
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                try {
                    this.IsEnabledMessage = Choreographer.getInstance();
                } catch (RuntimeException e) {
                    Log.IsEnabledMessage("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
                }
                return true;
            }
            if (i == 2) {
                Choreographer choreographer = this.IsEnabledMessage;
                if (choreographer != null) {
                    int i2 = this.Messages_gKt + 1;
                    this.Messages_gKt = i2;
                    if (i2 == 1) {
                        choreographer.postFrameCallback(this);
                    }
                }
                return true;
            }
            if (i != 3) {
                return false;
            }
            Choreographer choreographer2 = this.IsEnabledMessage;
            if (choreographer2 != null) {
                int i3 = this.Messages_gKt - 1;
                this.Messages_gKt = i3;
                if (i3 == 0) {
                    choreographer2.removeFrameCallback(this);
                    this.FlutterError = C.TIME_UNSET;
                }
            }
            return true;
        }

        public static VSyncSampler FlutterError() {
            return ColorUtils;
        }
    }

    static /* synthetic */ void ColorUtilsCompanion(VideoFrameReleaseHelper videoFrameReleaseHelper, Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            videoFrameReleaseHelper.WakelockPlusApiCodec = refreshRate;
            videoFrameReleaseHelper.ICustomTabsCallback = (refreshRate * 80) / 100;
        } else {
            Log.ColorUtils("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            videoFrameReleaseHelper.WakelockPlusApiCodec = C.TIME_UNSET;
            videoFrameReleaseHelper.ICustomTabsCallback = C.TIME_UNSET;
        }
    }

    public final void FlutterError() {
        this.ArtificialStackFrames = true;
        this.IsEnabledMessageCompanion = 0L;
        this.ColorUtilsCompanion = -1L;
        this.ToggleMessage = -1L;
        if (this.Messages_gKt != null) {
            ((VSyncSampler) Assertions.FlutterError(this.CoroutineDebuggingKt)).ColorUtilsCompanion.sendEmptyMessage(2);
            DisplayHelper displayHelper = this.Messages_gKt;
            displayHelper.IsEnabledMessageCompanion.registerDisplayListener(displayHelper, Util.IsEnabledMessageCompanion());
            ColorUtilsCompanion(VideoFrameReleaseHelper.this, displayHelper.IsEnabledMessageCompanion.getDisplay(0));
        }
        IsEnabledMessageCompanion(false);
    }
}

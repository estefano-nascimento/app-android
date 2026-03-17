package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AutoScrollHelper implements View.OnTouchListener {
    private static final int ToggleMessage = ViewConfiguration.getTapTimeout();
    private float[] ArtificialStackFrames;
    public boolean ColorUtils;
    boolean ColorUtilsCompanion;
    private float[] CoroutineDebuggingKt;
    boolean FlutterError;
    private Runnable ICustomTabsCallbackDefault;
    boolean IsEnabledMessage;
    final ClampedScroller IsEnabledMessageCompanion;
    final View Messages_gKt;
    private boolean ToggleMessageCompanion;
    private final Interpolator WakelockPlusApi;
    private float[] WakelockPlusApiCodec;
    private int WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    private float[] WakelockPlusApiCompanioncodec2;
    private float[] _BOUNDARY;

    static float ColorUtils(float f, float f2, float f3) {
        if (f > 1.0f) {
            return 1.0f;
        }
        if (f < 0.0f) {
            return 0.0f;
        }
        return f;
    }

    public abstract boolean ColorUtils(int i);

    public abstract void IsEnabledMessage(int i);

    public AutoScrollHelper(View view) {
        ClampedScroller clampedScroller = new ClampedScroller();
        this.IsEnabledMessageCompanion = clampedScroller;
        this.WakelockPlusApi = new AccelerateInterpolator();
        this.CoroutineDebuggingKt = new float[]{0.0f, 0.0f};
        this.ArtificialStackFrames = new float[]{Float.MAX_VALUE, Float.MAX_VALUE};
        this._BOUNDARY = new float[]{0.0f, 0.0f};
        this.WakelockPlusApiCompanioncodec2 = new float[]{0.0f, 0.0f};
        this.WakelockPlusApiCodec = new float[]{Float.MAX_VALUE, Float.MAX_VALUE};
        this.Messages_gKt = view;
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        int i = (int) ((displayMetrics.density * 1575.0f) + 0.5f);
        int i2 = (int) ((displayMetrics.density * 315.0f) + 0.5f);
        float[] fArr = this.WakelockPlusApiCodec;
        float f = i / 1000.0f;
        fArr[0] = f;
        fArr[1] = f;
        float[] fArr2 = this.WakelockPlusApiCompanioncodec2;
        float f2 = i2 / 1000.0f;
        fArr2[0] = f2;
        fArr2[1] = f2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
        float[] fArr3 = this.ArtificialStackFrames;
        fArr3[0] = Float.MAX_VALUE;
        fArr3[1] = Float.MAX_VALUE;
        float[] fArr4 = this.CoroutineDebuggingKt;
        fArr4[0] = 0.2f;
        fArr4[1] = 0.2f;
        float[] fArr5 = this._BOUNDARY;
        fArr5[0] = 0.001f;
        fArr5[1] = 0.001f;
        this.WakelockPlusApiCompanion = ToggleMessage;
        clampedScroller.Messages_gKt = 500;
        clampedScroller.ColorUtils = 500;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0015  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            boolean r0 = r5.ColorUtils
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r7.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L19
            if (r0 == r2) goto L15
            r3 = 2
            if (r0 == r3) goto L1d
            r6 = 3
            if (r0 != r6) goto L7c
        L15:
            r5.IsEnabledMessageCompanion()
            goto L7c
        L19:
            r5.FlutterError = r2
            r5.ToggleMessageCompanion = r1
        L1d:
            float r0 = r7.getX()
            int r3 = r6.getWidth()
            float r3 = (float) r3
            android.view.View r4 = r5.Messages_gKt
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r0 = r5.IsEnabledMessageCompanion(r1, r0, r3, r4)
            float r7 = r7.getY()
            int r6 = r6.getHeight()
            float r6 = (float) r6
            android.view.View r3 = r5.Messages_gKt
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r6 = r5.IsEnabledMessageCompanion(r2, r7, r6, r3)
            androidx.core.widget.AutoScrollHelper$ClampedScroller r7 = r5.IsEnabledMessageCompanion
            r7.WakelockPlusApi = r0
            r7.ArtificialStackFrames = r6
            boolean r6 = r5.IsEnabledMessage
            if (r6 != 0) goto L7c
            boolean r6 = r5.IsEnabledMessage()
            if (r6 == 0) goto L7c
            java.lang.Runnable r6 = r5.ICustomTabsCallbackDefault
            if (r6 != 0) goto L60
            androidx.core.widget.AutoScrollHelper$ScrollAnimationRunnable r6 = new androidx.core.widget.AutoScrollHelper$ScrollAnimationRunnable
            r6.<init>()
            r5.ICustomTabsCallbackDefault = r6
        L60:
            r5.IsEnabledMessage = r2
            r5.ColorUtilsCompanion = r2
            boolean r6 = r5.ToggleMessageCompanion
            if (r6 != 0) goto L75
            int r6 = r5.WakelockPlusApiCompanion
            if (r6 <= 0) goto L75
            android.view.View r7 = r5.Messages_gKt
            java.lang.Runnable r0 = r5.ICustomTabsCallbackDefault
            long r3 = (long) r6
            androidx.core.view.ViewCompat.IsEnabledMessage(r7, r0, r3)
            goto L7a
        L75:
            java.lang.Runnable r6 = r5.ICustomTabsCallbackDefault
            r6.run()
        L7a:
            r5.ToggleMessageCompanion = r2
        L7c:
            boolean r6 = r5.WakelockPlusApiCompanionExternalSyntheticLambda1
            if (r6 == 0) goto L85
            boolean r6 = r5.IsEnabledMessage
            if (r6 == 0) goto L85
            r1 = r2
        L85:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.AutoScrollHelper.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    final boolean IsEnabledMessage() {
        ClampedScroller clampedScroller = this.IsEnabledMessageCompanion;
        float f = clampedScroller.ArtificialStackFrames;
        int iAbs = (int) (f / Math.abs(f));
        Math.abs(clampedScroller.WakelockPlusApi);
        return iAbs != 0 && ColorUtils(iAbs);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003d A[PHI: r7
      0x003d: PHI (r7v10 float) = (r7v8 float), (r7v9 float) binds: [B:16:0x003b, B:19:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private float IsEnabledMessageCompanion(int r5, float r6, float r7, float r8) {
        /*
            r4 = this;
            float[] r0 = r4.CoroutineDebuggingKt
            r0 = r0[r5]
            float[] r1 = r4.ArtificialStackFrames
            r1 = r1[r5]
            float r0 = r0 * r7
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r3 = 0
            if (r2 <= 0) goto Lf
            goto L16
        Lf:
            int r1 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r1 >= 0) goto L15
            r1 = r3
            goto L16
        L15:
            r1 = r0
        L16:
            float r0 = r4.IsEnabledMessageCompanion(r6, r1)
            float r7 = r7 - r6
            float r6 = r4.IsEnabledMessageCompanion(r7, r1)
            float r6 = r6 - r0
            int r7 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r7 >= 0) goto L2d
            android.view.animation.Interpolator r7 = r4.WakelockPlusApi
            float r6 = -r6
            float r6 = r7.getInterpolation(r6)
            float r6 = -r6
            goto L37
        L2d:
            int r7 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r7 <= 0) goto L46
            android.view.animation.Interpolator r7 = r4.WakelockPlusApi
            float r6 = r7.getInterpolation(r6)
        L37:
            r7 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r0 <= 0) goto L3f
        L3d:
            r6 = r7
            goto L47
        L3f:
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r0 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r0 >= 0) goto L47
            goto L3d
        L46:
            r6 = r3
        L47:
            int r7 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r7 != 0) goto L4c
            return r3
        L4c:
            float[] r0 = r4._BOUNDARY
            r0 = r0[r5]
            float[] r1 = r4.WakelockPlusApiCompanioncodec2
            r1 = r1[r5]
            float[] r2 = r4.WakelockPlusApiCodec
            r5 = r2[r5]
            float r0 = r0 * r8
            if (r7 <= 0) goto L67
            float r6 = r6 * r0
            int r7 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r7 <= 0) goto L61
            return r5
        L61:
            int r5 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r5 >= 0) goto L66
            return r1
        L66:
            return r6
        L67:
            float r6 = -r6
            float r6 = r6 * r0
            int r7 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r7 <= 0) goto L6f
            r1 = r5
            goto L75
        L6f:
            int r5 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r5 >= 0) goto L74
            goto L75
        L74:
            r1 = r6
        L75:
            float r5 = -r1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.AutoScrollHelper.IsEnabledMessageCompanion(int, float, float, float):float");
    }

    class ScrollAnimationRunnable implements Runnable {
        ScrollAnimationRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AutoScrollHelper.this.IsEnabledMessage) {
                if (AutoScrollHelper.this.ColorUtilsCompanion) {
                    AutoScrollHelper.this.ColorUtilsCompanion = false;
                    ClampedScroller clampedScroller = AutoScrollHelper.this.IsEnabledMessageCompanion;
                    long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                    clampedScroller.ToggleMessage = jCurrentAnimationTimeMillis;
                    clampedScroller.WakelockPlusApiCompanion = -1L;
                    clampedScroller.FlutterError = jCurrentAnimationTimeMillis;
                    clampedScroller.ToggleMessageCompanion = 0.5f;
                    clampedScroller.ColorUtilsCompanion = 0;
                    clampedScroller.IsEnabledMessageCompanion = 0;
                }
                ClampedScroller clampedScroller2 = AutoScrollHelper.this.IsEnabledMessageCompanion;
                if ((clampedScroller2.WakelockPlusApiCompanion > 0 && AnimationUtils.currentAnimationTimeMillis() > clampedScroller2.WakelockPlusApiCompanion + ((long) clampedScroller2.IsEnabledMessage)) || !AutoScrollHelper.this.IsEnabledMessage()) {
                    AutoScrollHelper.this.IsEnabledMessage = false;
                    return;
                }
                if (AutoScrollHelper.this.FlutterError) {
                    AutoScrollHelper.this.FlutterError = false;
                    AutoScrollHelper autoScrollHelper = AutoScrollHelper.this;
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    autoScrollHelper.Messages_gKt.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (clampedScroller2.FlutterError == 0) {
                    throw new RuntimeException("Cannot compute scroll delta before calling start()");
                }
                long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                float fFlutterError = clampedScroller2.FlutterError(jCurrentAnimationTimeMillis2);
                long j = clampedScroller2.FlutterError;
                clampedScroller2.FlutterError = jCurrentAnimationTimeMillis2;
                float f = (jCurrentAnimationTimeMillis2 - j) * (((-4.0f) * fFlutterError * fFlutterError) + (fFlutterError * 4.0f));
                clampedScroller2.ColorUtilsCompanion = (int) (clampedScroller2.WakelockPlusApi * f);
                clampedScroller2.IsEnabledMessageCompanion = (int) (f * clampedScroller2.ArtificialStackFrames);
                int i = clampedScroller2.ColorUtilsCompanion;
                AutoScrollHelper.this.IsEnabledMessage(clampedScroller2.IsEnabledMessageCompanion);
                ViewCompat.ColorUtils(AutoScrollHelper.this.Messages_gKt, this);
            }
        }
    }

    static class ClampedScroller {
        float ArtificialStackFrames;
        int ColorUtils;
        int IsEnabledMessage;
        int Messages_gKt;
        float ToggleMessageCompanion;
        float WakelockPlusApi;
        long ToggleMessage = Long.MIN_VALUE;
        long WakelockPlusApiCompanion = -1;
        long FlutterError = 0;
        int ColorUtilsCompanion = 0;
        int IsEnabledMessageCompanion = 0;

        ClampedScroller() {
        }

        final float FlutterError(long j) {
            if (j < this.ToggleMessage) {
                return 0.0f;
            }
            long j2 = this.WakelockPlusApiCompanion;
            if (j2 < 0 || j < j2) {
                return AutoScrollHelper.ColorUtils((j - r0) / this.Messages_gKt, 0.0f, 1.0f) * 0.5f;
            }
            float f = this.ToggleMessageCompanion;
            return (1.0f - f) + (f * AutoScrollHelper.ColorUtils((j - j2) / this.IsEnabledMessage, 0.0f, 1.0f));
        }
    }

    public void IsEnabledMessageCompanion() {
        int i = 0;
        if (this.ColorUtilsCompanion) {
            this.IsEnabledMessage = false;
            return;
        }
        ClampedScroller clampedScroller = this.IsEnabledMessageCompanion;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i2 = (int) (jCurrentAnimationTimeMillis - clampedScroller.ToggleMessage);
        int i3 = clampedScroller.ColorUtils;
        if (i2 > i3) {
            i = i3;
        } else if (i2 >= 0) {
            i = i2;
        }
        clampedScroller.IsEnabledMessage = i;
        clampedScroller.ToggleMessageCompanion = clampedScroller.FlutterError(jCurrentAnimationTimeMillis);
        clampedScroller.WakelockPlusApiCompanion = jCurrentAnimationTimeMillis;
    }

    private float IsEnabledMessageCompanion(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        int i = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (i == 0 || i == 1) {
            if (f < f2) {
                if (f >= 0.0f) {
                    return 1.0f - (f / f2);
                }
                if (this.IsEnabledMessage && i == 1) {
                    return 1.0f;
                }
            }
        } else if (i == 2 && f < 0.0f) {
            return f / (-f2);
        }
        return 0.0f;
    }
}

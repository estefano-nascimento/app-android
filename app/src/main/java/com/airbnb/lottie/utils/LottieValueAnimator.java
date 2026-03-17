package com.airbnb.lottie.utils;

import android.view.Choreographer;
import com.airbnb.lottie.LottieComposition;

/* JADX INFO: loaded from: classes4.dex */
public class LottieValueAnimator extends BaseLottieAnimator implements Choreographer.FrameCallback {
    public LottieComposition ColorUtils;
    public float WakelockPlusApiCompanion = 1.0f;
    private boolean ToggleMessageCompanion = false;
    private long Messages_gKt = 0;
    public float IsEnabledMessageCompanion = 0.0f;
    private int ToggleMessage = 0;
    public float FlutterError = -2.1474836E9f;
    public float ColorUtilsCompanion = 2.1474836E9f;
    protected boolean IsEnabledMessage = false;

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(ColorUtilsCompanion());
    }

    public final void ColorUtilsCompanion(float f) {
        float f2;
        if (this.IsEnabledMessageCompanion == f) {
            return;
        }
        LottieComposition lottieComposition = this.ColorUtils;
        float f3 = 0.0f;
        if (lottieComposition == null) {
            f2 = 0.0f;
        } else {
            f2 = this.FlutterError;
            if (f2 == -2.1474836E9f) {
                f2 = lottieComposition.WakelockPlusApiCompanioncodec2;
            }
        }
        LottieComposition lottieComposition2 = this.ColorUtils;
        if (lottieComposition2 != null) {
            f3 = this.ColorUtilsCompanion;
            if (f3 == 2.1474836E9f) {
                f3 = lottieComposition2.ColorUtilsCompanion;
            }
        }
        this.IsEnabledMessageCompanion = MiscUtils.IsEnabledMessage(f, f2, f3);
        this.Messages_gKt = 0L;
        IsEnabledMessageCompanion();
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.ToggleMessageCompanion) {
            return;
        }
        this.ToggleMessageCompanion = false;
        this.WakelockPlusApiCompanion = -this.WakelockPlusApiCompanion;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        ColorUtils();
        Choreographer.getInstance().removeFrameCallback(this);
        this.IsEnabledMessage = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e4  */
    @Override // android.view.Choreographer.FrameCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void doFrame(long r10) {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.utils.LottieValueAnimator.doFrame(long):void");
    }

    public final void IsEnabledMessage() {
        Choreographer.getInstance().removeFrameCallback(this);
        this.IsEnabledMessage = false;
        IsEnabledMessageCompanion(this.WakelockPlusApiCompanion < 0.0f);
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        LottieComposition lottieComposition = this.ColorUtils;
        float f6 = 0.0f;
        if (lottieComposition == null) {
            return 0.0f;
        }
        if (this.WakelockPlusApiCompanion < 0.0f) {
            if (lottieComposition == null) {
                f5 = 0.0f;
            } else {
                f5 = this.ColorUtilsCompanion;
                if (f5 == 2.1474836E9f) {
                    f5 = lottieComposition.ColorUtilsCompanion;
                }
            }
            f2 = f5 - this.IsEnabledMessageCompanion;
            LottieComposition lottieComposition2 = this.ColorUtils;
            if (lottieComposition2 == null) {
                f3 = 0.0f;
            } else {
                f3 = this.ColorUtilsCompanion;
                if (f3 == 2.1474836E9f) {
                    f3 = lottieComposition2.ColorUtilsCompanion;
                }
            }
            LottieComposition lottieComposition3 = this.ColorUtils;
            if (lottieComposition3 != null) {
                f6 = this.FlutterError;
                if (f6 == -2.1474836E9f) {
                    f4 = lottieComposition3.WakelockPlusApiCompanioncodec2;
                    f6 = f4;
                }
            }
        } else {
            float f7 = this.IsEnabledMessageCompanion;
            if (lottieComposition == null) {
                f = 0.0f;
            } else {
                f = this.FlutterError;
                if (f == -2.1474836E9f) {
                    f = lottieComposition.WakelockPlusApiCompanioncodec2;
                }
            }
            f2 = f7 - f;
            LottieComposition lottieComposition4 = this.ColorUtils;
            if (lottieComposition4 == null) {
                f3 = 0.0f;
            } else {
                f3 = this.ColorUtilsCompanion;
                if (f3 == 2.1474836E9f) {
                    f3 = lottieComposition4.ColorUtilsCompanion;
                }
            }
            LottieComposition lottieComposition5 = this.ColorUtils;
            if (lottieComposition5 != null) {
                f6 = this.FlutterError;
                if (f6 == -2.1474836E9f) {
                    f4 = lottieComposition5.WakelockPlusApiCompanioncodec2;
                    f6 = f4;
                }
            }
        }
        return f2 / (f3 - f6);
    }

    public final float ColorUtilsCompanion() {
        LottieComposition lottieComposition = this.ColorUtils;
        if (lottieComposition == null) {
            return 0.0f;
        }
        return (this.IsEnabledMessageCompanion - lottieComposition.WakelockPlusApiCompanioncodec2) / (this.ColorUtils.ColorUtilsCompanion - this.ColorUtils.WakelockPlusApiCompanioncodec2);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        if (this.ColorUtils == null) {
            return 0L;
        }
        return (long) (((r0.ColorUtilsCompanion - r0.WakelockPlusApiCompanioncodec2) / r0.IsEnabledMessageCompanion) * 1000.0f);
    }

    public final void ToggleMessage() {
        float f;
        float f2;
        this.IsEnabledMessage = true;
        float f3 = 0.0f;
        ColorUtils(this.WakelockPlusApiCompanion < 0.0f);
        if (this.WakelockPlusApiCompanion < 0.0f) {
            LottieComposition lottieComposition = this.ColorUtils;
            if (lottieComposition != null) {
                f = this.ColorUtilsCompanion;
                if (f == 2.1474836E9f) {
                    f2 = lottieComposition.ColorUtilsCompanion;
                    f3 = f2;
                }
                f3 = f;
            }
        } else {
            LottieComposition lottieComposition2 = this.ColorUtils;
            if (lottieComposition2 != null) {
                f = this.FlutterError;
                if (f == -2.1474836E9f) {
                    f2 = lottieComposition2.WakelockPlusApiCompanioncodec2;
                    f3 = f2;
                }
                f3 = f;
            }
        }
        ColorUtilsCompanion((int) f3);
        this.Messages_gKt = 0L;
        this.ToggleMessage = 0;
        if (isRunning()) {
            Choreographer.getInstance().removeFrameCallback(this);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    public final void ColorUtilsCompanion(float f, float f2) {
        if (f > f2) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
        }
        LottieComposition lottieComposition = this.ColorUtils;
        float f3 = lottieComposition == null ? -3.4028235E38f : lottieComposition.WakelockPlusApiCompanioncodec2;
        LottieComposition lottieComposition2 = this.ColorUtils;
        float f4 = lottieComposition2 == null ? Float.MAX_VALUE : lottieComposition2.ColorUtilsCompanion;
        this.FlutterError = MiscUtils.IsEnabledMessage(f, f3, f4);
        this.ColorUtilsCompanion = MiscUtils.IsEnabledMessage(f2, f3, f4);
        ColorUtilsCompanion((int) MiscUtils.IsEnabledMessage(this.IsEnabledMessageCompanion, f, f2));
    }

    public final void Messages_gKt() {
        float f;
        float f2;
        this.IsEnabledMessage = true;
        if (isRunning()) {
            Choreographer.getInstance().removeFrameCallback(this);
            Choreographer.getInstance().postFrameCallback(this);
        }
        this.Messages_gKt = 0L;
        float f3 = 0.0f;
        if (this.WakelockPlusApiCompanion < 0.0f) {
            float f4 = this.IsEnabledMessageCompanion;
            LottieComposition lottieComposition = this.ColorUtils;
            if (lottieComposition == null) {
                f2 = 0.0f;
            } else {
                f2 = this.FlutterError;
                if (f2 == -2.1474836E9f) {
                    f2 = lottieComposition.WakelockPlusApiCompanioncodec2;
                }
            }
            if (f4 == f2) {
                LottieComposition lottieComposition2 = this.ColorUtils;
                if (lottieComposition2 != null) {
                    f3 = this.ColorUtilsCompanion;
                    if (f3 == 2.1474836E9f) {
                        f3 = lottieComposition2.ColorUtilsCompanion;
                    }
                }
                this.IsEnabledMessageCompanion = f3;
                return;
            }
        }
        if (this.WakelockPlusApiCompanion < 0.0f) {
            return;
        }
        float f5 = this.IsEnabledMessageCompanion;
        LottieComposition lottieComposition3 = this.ColorUtils;
        if (lottieComposition3 == null) {
            f = 0.0f;
        } else {
            f = this.ColorUtilsCompanion;
            if (f == 2.1474836E9f) {
                f = lottieComposition3.ColorUtilsCompanion;
            }
        }
        if (f5 == f) {
            LottieComposition lottieComposition4 = this.ColorUtils;
            if (lottieComposition4 != null) {
                f3 = this.FlutterError;
                if (f3 == -2.1474836E9f) {
                    f3 = lottieComposition4.WakelockPlusApiCompanioncodec2;
                }
            }
            this.IsEnabledMessageCompanion = f3;
        }
    }

    public final void WakelockPlusApi() {
        Choreographer.getInstance().removeFrameCallback(this);
        this.IsEnabledMessage = false;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.IsEnabledMessage;
    }
}

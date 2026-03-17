package br.com.xp.xpcharts.chart.candle;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\rJ\u0019\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c"}, d2 = {"Lbr/com/xp/xpcharts/chart/candle/CandleChartAnimator;", "Landroid/animation/Animator;", "Lbr/com/xp/xpcharts/chart/candle/ChartAnimator;", "<init>", "()V", "Lbr/com/xp/xpcharts/chart/candle/CandleChartView;", "p0", "", "p1", "IsEnabledMessage", "(Lbr/com/xp/xpcharts/chart/candle/CandleChartView;I)Landroid/animation/Animator;", "", "getStartDelay", "()J", "", "setStartDelay", "(J)V", "setDuration", "(J)Landroid/animation/Animator;", "getDuration", "Landroid/animation/TimeInterpolator;", "setInterpolator", "(Landroid/animation/TimeInterpolator;)V", "", "isRunning", "()Z", "Landroid/animation/ValueAnimator;", "ColorUtilsCompanion", "Landroid/animation/ValueAnimator;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CandleChartAnimator extends Animator implements ChartAnimator {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private ValueAnimator FlutterError;

    private static final void FlutterError(CandleChartView candleChartView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(candleChartView, "");
            Intrinsics.checkNotNullParameter(valueAnimator, "");
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "");
            candleChartView.ColorUtils(((Integer) animatedValue).intValue());
            throw null;
        }
        Intrinsics.checkNotNullParameter(candleChartView, "");
        Intrinsics.checkNotNullParameter(valueAnimator, "");
        Object animatedValue2 = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "");
        candleChartView.ColorUtils(((Integer) animatedValue2).intValue());
        int i3 = IsEnabledMessage + 107;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 1 / 0;
        }
    }

    public final Animator IsEnabledMessage(final CandleChartView p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, p1);
        this.FlutterError = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: br.com.xp.xpcharts.chart.candle.CandleChartAnimator$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 37;
                    ColorUtilsCompanion = i3 % 128;
                    Object obj = null;
                    if (i3 % 2 == 0) {
                        CandleChartAnimator.$r8$lambda$HceThoJEQRU9uT24eqZkzqUjH0w(p0, valueAnimator);
                        obj.hashCode();
                        throw null;
                    }
                    CandleChartAnimator.$r8$lambda$HceThoJEQRU9uT24eqZkzqUjH0w(p0, valueAnimator);
                    int i4 = ColorUtils + 19;
                    ColorUtilsCompanion = i4 % 128;
                    if (i4 % 2 == 0) {
                        throw null;
                    }
                }
            });
            int i2 = FlutterError + 55;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 3 / 5;
            }
        }
        ValueAnimator valueAnimator = this.FlutterError;
        if (valueAnimator != null) {
            valueAnimator.addListener(new Animator.AnimatorListener() { // from class: br.com.xp.xpcharts.chart.candle.CandleChartAnimator$getAnimation$2
                private static int ColorUtils = 1;
                private static int ColorUtilsCompanion;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator p02) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 21;
                    ColorUtilsCompanion = i5 % 128;
                    Object obj = null;
                    if (i5 % 2 != 0) {
                        Intrinsics.checkNotNullParameter(p02, "");
                        p0.ColorUtils();
                        obj.hashCode();
                        throw null;
                    }
                    Intrinsics.checkNotNullParameter(p02, "");
                    p0.ColorUtils();
                    int i6 = ColorUtils + 55;
                    ColorUtilsCompanion = i6 % 128;
                    if (i6 % 2 != 0) {
                        throw null;
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator p02) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 47;
                    ColorUtils = i5 % 128;
                    if (i5 % 2 == 0) {
                        Intrinsics.checkNotNullParameter(p02, "");
                        p0.ColorUtils();
                        int i6 = 33 / 0;
                    } else {
                        Intrinsics.checkNotNullParameter(p02, "");
                        p0.ColorUtils();
                    }
                    int i7 = ColorUtils + 29;
                    ColorUtilsCompanion = i7 % 128;
                    int i8 = i7 % 2;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator p02) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 43;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    Intrinsics.checkNotNullParameter(p02, "");
                    int i7 = ColorUtils + 57;
                    ColorUtilsCompanion = i7 % 128;
                    int i8 = i7 % 2;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator p02) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 117;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    Intrinsics.checkNotNullParameter(p02, "");
                    int i7 = ColorUtils + 41;
                    ColorUtilsCompanion = i7 % 128;
                    int i8 = i7 % 2;
                }
            });
        }
        ValueAnimator valueAnimator2 = this.FlutterError;
        int i4 = FlutterError + 39;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return valueAnimator2;
    }

    @Override // android.animation.Animator
    public final long getStartDelay() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ValueAnimator valueAnimator = this.FlutterError;
        Intrinsics.checkNotNull(valueAnimator);
        long startDelay = valueAnimator.getStartDelay();
        int i4 = FlutterError + 101;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return startDelay;
    }

    @Override // android.animation.Animator
    public final void setStartDelay(long p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ValueAnimator valueAnimator = this.FlutterError;
        Intrinsics.checkNotNull(valueAnimator);
        valueAnimator.setStartDelay(p0);
        int i4 = IsEnabledMessage + 21;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.animation.Animator
    public final Animator setDuration(long p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ValueAnimator valueAnimator = this.FlutterError;
            Intrinsics.checkNotNull(valueAnimator);
            ValueAnimator duration = valueAnimator.setDuration(p0);
            Intrinsics.checkNotNullExpressionValue(duration, "");
            return duration;
        }
        ValueAnimator valueAnimator2 = this.FlutterError;
        Intrinsics.checkNotNull(valueAnimator2);
        ValueAnimator duration2 = valueAnimator2.setDuration(p0);
        Intrinsics.checkNotNullExpressionValue(duration2, "");
        int i3 = 27 / 0;
        return duration2;
    }

    @Override // android.animation.Animator
    public final long getDuration() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ValueAnimator valueAnimator = this.FlutterError;
        Intrinsics.checkNotNull(valueAnimator);
        long duration = valueAnimator.getDuration();
        int i4 = IsEnabledMessage + 27;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return duration;
    }

    @Override // android.animation.Animator
    public final void setInterpolator(TimeInterpolator p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ValueAnimator valueAnimator = this.FlutterError;
        Intrinsics.checkNotNull(valueAnimator);
        valueAnimator.setInterpolator(p0);
        int i4 = FlutterError + 35;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // android.animation.Animator
    public final boolean isRunning() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ValueAnimator valueAnimator = this.FlutterError;
        Intrinsics.checkNotNull(valueAnimator);
        boolean zIsRunning = valueAnimator.isRunning();
        int i4 = IsEnabledMessage + 71;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return zIsRunning;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$HceThoJEQRU9uT24eqZkzqUjH0w(CandleChartView candleChartView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(candleChartView, valueAnimator);
        int i4 = FlutterError + 35;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}

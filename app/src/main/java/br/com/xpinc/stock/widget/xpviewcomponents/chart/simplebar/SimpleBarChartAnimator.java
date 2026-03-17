package br.com.xpinc.stock.widget.xpviewcomponents.chart.simplebar;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\rJ\u0019\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/simplebar/SimpleBarChartAnimator;", "Landroid/animation/Animator;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/simplebar/ChartAnimator;", "<init>", "()V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/simplebar/SimpleBarChartView;", "p0", "", "p1", "IsEnabledMessage", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/simplebar/SimpleBarChartView;I)Landroid/animation/Animator;", "", "getStartDelay", "()J", "", "setStartDelay", "(J)V", "setDuration", "(J)Landroid/animation/Animator;", "getDuration", "Landroid/animation/TimeInterpolator;", "setInterpolator", "(Landroid/animation/TimeInterpolator;)V", "", "isRunning", "()Z", "Landroid/animation/ValueAnimator;", "FlutterError", "Landroid/animation/ValueAnimator;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimpleBarChartAnimator extends Animator implements ChartAnimator {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ValueAnimator ColorUtilsCompanion;

    private static final void ColorUtils(SimpleBarChartView simpleBarChartView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(simpleBarChartView, "");
            Intrinsics.checkNotNullParameter(valueAnimator, "");
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "");
            simpleBarChartView.IsEnabledMessageCompanion(((Integer) animatedValue).intValue());
            return;
        }
        Intrinsics.checkNotNullParameter(simpleBarChartView, "");
        Intrinsics.checkNotNullParameter(valueAnimator, "");
        Object animatedValue2 = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "");
        simpleBarChartView.IsEnabledMessageCompanion(((Integer) animatedValue2).intValue());
        int i3 = 51 / 0;
    }

    public final Animator IsEnabledMessage(final SimpleBarChartView p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, p1);
        this.ColorUtilsCompanion = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.chart.simplebar.SimpleBarChartAnimator$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 47;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    SimpleBarChartAnimator.FlutterError(p0, valueAnimator);
                    int i7 = IsEnabledMessage + 81;
                    ColorUtilsCompanion = i7 % 128;
                    if (i7 % 2 == 0) {
                        int i8 = 10 / 0;
                    }
                }
            });
        }
        ValueAnimator valueAnimator = this.ColorUtilsCompanion;
        if (valueAnimator != null) {
            valueAnimator.addListener(new Animator.AnimatorListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.chart.simplebar.SimpleBarChartAnimator$getAnimation$2
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator p02) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessageCompanion + 53;
                    ColorUtils = i5 % 128;
                    if (i5 % 2 == 0) {
                        Intrinsics.checkNotNullParameter(p02, "");
                        p0.IsEnabledMessage();
                        throw null;
                    }
                    Intrinsics.checkNotNullParameter(p02, "");
                    p0.IsEnabledMessage();
                    int i6 = IsEnabledMessageCompanion + 119;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator p02) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessageCompanion + 27;
                    ColorUtils = i5 % 128;
                    Object obj = null;
                    if (i5 % 2 == 0) {
                        Intrinsics.checkNotNullParameter(p02, "");
                        p0.IsEnabledMessage();
                        obj.hashCode();
                        throw null;
                    }
                    Intrinsics.checkNotNullParameter(p02, "");
                    p0.IsEnabledMessage();
                    int i6 = ColorUtils + 77;
                    IsEnabledMessageCompanion = i6 % 128;
                    if (i6 % 2 != 0) {
                        throw null;
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator p02) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 101;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    Intrinsics.checkNotNullParameter(p02, "");
                    int i7 = ColorUtils + 79;
                    IsEnabledMessageCompanion = i7 % 128;
                    if (i7 % 2 == 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator p02) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 19;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    Intrinsics.checkNotNullParameter(p02, "");
                    if (i6 != 0) {
                        throw null;
                    }
                }
            });
        }
        ValueAnimator valueAnimator2 = this.ColorUtilsCompanion;
        int i4 = IsEnabledMessage + 61;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return valueAnimator2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.animation.Animator
    public final long getStartDelay() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ValueAnimator valueAnimator = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(valueAnimator);
        long startDelay = valueAnimator.getStartDelay();
        int i4 = ColorUtils + 125;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return startDelay;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.animation.Animator
    public final void setStartDelay(long p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ValueAnimator valueAnimator = this.ColorUtilsCompanion;
            Intrinsics.checkNotNull(valueAnimator);
            valueAnimator.setStartDelay(p0);
        } else {
            ValueAnimator valueAnimator2 = this.ColorUtilsCompanion;
            Intrinsics.checkNotNull(valueAnimator2);
            valueAnimator2.setStartDelay(p0);
            int i3 = 0 / 0;
        }
    }

    @Override // android.animation.Animator
    public final Animator setDuration(long p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ValueAnimator valueAnimator = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(valueAnimator);
        ValueAnimator duration = valueAnimator.setDuration(p0);
        Intrinsics.checkNotNullExpressionValue(duration, "");
        ValueAnimator valueAnimator2 = duration;
        int i4 = ColorUtils + 101;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return valueAnimator2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.animation.Animator
    public final long getDuration() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ValueAnimator valueAnimator = this.ColorUtilsCompanion;
            Intrinsics.checkNotNull(valueAnimator);
            valueAnimator.getDuration();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ValueAnimator valueAnimator2 = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(valueAnimator2);
        long duration = valueAnimator2.getDuration();
        int i3 = ColorUtils + 99;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return duration;
    }

    @Override // android.animation.Animator
    public final void setInterpolator(TimeInterpolator p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ValueAnimator valueAnimator = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(valueAnimator);
        valueAnimator.setInterpolator(p0);
        int i4 = ColorUtils + 93;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.animation.Animator
    public final boolean isRunning() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ValueAnimator valueAnimator = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(valueAnimator);
        boolean zIsRunning = valueAnimator.isRunning();
        int i4 = ColorUtils + 55;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return zIsRunning;
    }

    public static /* synthetic */ void FlutterError(SimpleBarChartView simpleBarChartView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(simpleBarChartView, valueAnimator);
        if (i3 != 0) {
            int i4 = 99 / 0;
        }
    }
}

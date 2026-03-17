package br.com.xp.xpcharts.chart.bar.simple;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\rJ\u0019\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\t\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001b"}, d2 = {"Lbr/com/xp/xpcharts/chart/bar/simple/SimpleBarChartAnimator;", "Landroid/animation/Animator;", "Lbr/com/xp/xpcharts/chart/bar/simple/ChartAnimator;", "<init>", "()V", "Lbr/com/xp/xpcharts/chart/bar/simple/SimpleBarChartView;", "p0", "", "p1", "ColorUtilsCompanion", "(Lbr/com/xp/xpcharts/chart/bar/simple/SimpleBarChartView;I)Landroid/animation/Animator;", "", "getStartDelay", "()J", "", "setStartDelay", "(J)V", "setDuration", "(J)Landroid/animation/Animator;", "getDuration", "Landroid/animation/TimeInterpolator;", "setInterpolator", "(Landroid/animation/TimeInterpolator;)V", "", "isRunning", "()Z", "Landroid/animation/ValueAnimator;", "Landroid/animation/ValueAnimator;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimpleBarChartAnimator extends Animator implements ChartAnimator {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private ValueAnimator ColorUtilsCompanion;

    private static final void ColorUtilsCompanion(SimpleBarChartView simpleBarChartView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(simpleBarChartView, "");
            Intrinsics.checkNotNullParameter(valueAnimator, "");
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "");
            simpleBarChartView.IsEnabledMessageCompanion(((Integer) animatedValue).intValue());
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(simpleBarChartView, "");
        Intrinsics.checkNotNullParameter(valueAnimator, "");
        Object animatedValue2 = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "");
        simpleBarChartView.IsEnabledMessageCompanion(((Integer) animatedValue2).intValue());
        int i3 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0034 A[PHI: r5
      0x0034: PHI (r5v3 android.animation.ValueAnimator) = (r5v2 android.animation.ValueAnimator), (r5v8 android.animation.ValueAnimator) binds: [B:26:0x0032, B:23:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.animation.Animator ColorUtilsCompanion(final br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartView r4, int r5) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartAnimator.IsEnabledMessageCompanion
            int r1 = r1 + 23
            int r2 = r1 % 128
            br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartAnimator.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            r1 = 3
            int[] r1 = new int[r1]
            r2 = 1
            r1[r2] = r2
            r1[r2] = r5
            android.animation.ValueAnimator r5 = android.animation.ValueAnimator.ofInt(r1)
            r3.ColorUtilsCompanion = r5
            if (r5 == 0) goto L3c
            goto L34
        L24:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            r1 = 0
            int[] r5 = new int[]{r1, r5}
            android.animation.ValueAnimator r5 = android.animation.ValueAnimator.ofInt(r5)
            r3.ColorUtilsCompanion = r5
            if (r5 == 0) goto L3c
        L34:
            br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartAnimator$$ExternalSyntheticLambda0 r1 = new br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartAnimator$$ExternalSyntheticLambda0
            r1.<init>()
            r5.addUpdateListener(r1)
        L3c:
            android.animation.ValueAnimator r5 = r3.ColorUtilsCompanion
            if (r5 == 0) goto L4a
            br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartAnimator$getAnimation$2 r1 = new br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartAnimator$getAnimation$2
            r1.<init>()
            android.animation.Animator$AnimatorListener r1 = (android.animation.Animator.AnimatorListener) r1
            r5.addListener(r1)
        L4a:
            android.animation.ValueAnimator r4 = r3.ColorUtilsCompanion
            android.animation.Animator r4 = (android.animation.Animator) r4
            int r5 = br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartAnimator.IsEnabledMessageCompanion
            int r5 = r5 + 49
            int r1 = r5 % 128
            br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartAnimator.IsEnabledMessage = r1
            int r5 = r5 % r0
            if (r5 == 0) goto L5a
            return r4
        L5a:
            r4 = 0
            r4.hashCode()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartAnimator.ColorUtilsCompanion(br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartView, int):android.animation.Animator");
    }

    @Override // android.animation.Animator
    public final long getStartDelay() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ValueAnimator valueAnimator = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(valueAnimator);
        long startDelay = valueAnimator.getStartDelay();
        int i4 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return startDelay;
    }

    @Override // android.animation.Animator
    public final void setStartDelay(long p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ValueAnimator valueAnimator = this.ColorUtilsCompanion;
            Intrinsics.checkNotNull(valueAnimator);
            valueAnimator.setStartDelay(p0);
            int i3 = 18 / 0;
        } else {
            ValueAnimator valueAnimator2 = this.ColorUtilsCompanion;
            Intrinsics.checkNotNull(valueAnimator2);
            valueAnimator2.setStartDelay(p0);
        }
        int i4 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.animation.Animator
    public final Animator setDuration(long p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ValueAnimator valueAnimator = this.ColorUtilsCompanion;
            Intrinsics.checkNotNull(valueAnimator);
            ValueAnimator duration = valueAnimator.setDuration(p0);
            Intrinsics.checkNotNullExpressionValue(duration, "");
            return duration;
        }
        ValueAnimator valueAnimator2 = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(valueAnimator2);
        Intrinsics.checkNotNullExpressionValue(valueAnimator2.setDuration(p0), "");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.animation.Animator
    public final long getDuration() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ValueAnimator valueAnimator = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(valueAnimator);
        long duration = valueAnimator.getDuration();
        int i4 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return duration;
    }

    @Override // android.animation.Animator
    public final void setInterpolator(TimeInterpolator p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ValueAnimator valueAnimator = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(valueAnimator);
        valueAnimator.setInterpolator(p0);
        int i4 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.animation.Animator
    public final boolean isRunning() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ValueAnimator valueAnimator = this.ColorUtilsCompanion;
            Intrinsics.checkNotNull(valueAnimator);
            return valueAnimator.isRunning();
        }
        ValueAnimator valueAnimator2 = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(valueAnimator2);
        valueAnimator2.isRunning();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$XCXcjFbYAiON1wWydPxRWylCVY8(SimpleBarChartView simpleBarChartView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(simpleBarChartView, valueAnimator);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 96 / 0;
        }
    }
}

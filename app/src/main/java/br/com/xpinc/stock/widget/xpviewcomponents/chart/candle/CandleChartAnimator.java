package br.com.xpinc.stock.widget.xpviewcomponents.chart.candle;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\rJ\u0019\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\t\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/CandleChartAnimator;", "Landroid/animation/Animator;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/ChartAnimator;", "<init>", "()V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/CandleChartView;", "p0", "", "p1", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/CandleChartView;I)Landroid/animation/Animator;", "", "getStartDelay", "()J", "", "setStartDelay", "(J)V", "setDuration", "(J)Landroid/animation/Animator;", "getDuration", "Landroid/animation/TimeInterpolator;", "setInterpolator", "(Landroid/animation/TimeInterpolator;)V", "", "isRunning", "()Z", "Landroid/animation/ValueAnimator;", "IsEnabledMessageCompanion", "Landroid/animation/ValueAnimator;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CandleChartAnimator extends Animator implements ChartAnimator {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ValueAnimator ColorUtilsCompanion;

    private static final void ColorUtilsCompanion(CandleChartView candleChartView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(candleChartView, "");
            Intrinsics.checkNotNullParameter(valueAnimator, "");
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "");
            candleChartView.ColorUtilsCompanion(((Integer) animatedValue).intValue());
            throw null;
        }
        Intrinsics.checkNotNullParameter(candleChartView, "");
        Intrinsics.checkNotNullParameter(valueAnimator, "");
        Object animatedValue2 = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "");
        candleChartView.ColorUtilsCompanion(((Integer) animatedValue2).intValue());
        int i3 = ColorUtilsCompanion + 109;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 46 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0034 A[PHI: r7
      0x0034: PHI (r7v3 android.animation.ValueAnimator) = (r7v2 android.animation.ValueAnimator), (r7v6 android.animation.ValueAnimator) binds: [B:23:0x0032, B:20:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.animation.Animator ColorUtilsCompanion(final br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartView r6, int r7) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartAnimator.ColorUtilsCompanion
            int r1 = r1 + 111
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartAnimator.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 5
            r3 = 0
            java.lang.String r4 = ""
            if (r1 == 0) goto L25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
            int[] r1 = new int[r2]
            r4 = 1
            r1[r4] = r3
            r1[r4] = r7
            android.animation.ValueAnimator r7 = android.animation.ValueAnimator.ofInt(r1)
            r5.ColorUtilsCompanion = r7
            if (r7 == 0) goto L3c
            goto L34
        L25:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
            int[] r7 = new int[]{r3, r7}
            android.animation.ValueAnimator r7 = android.animation.ValueAnimator.ofInt(r7)
            r5.ColorUtilsCompanion = r7
            if (r7 == 0) goto L3c
        L34:
            br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartAnimator$$ExternalSyntheticLambda0 r1 = new br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartAnimator$$ExternalSyntheticLambda0
            r1.<init>()
            r7.addUpdateListener(r1)
        L3c:
            android.animation.ValueAnimator r7 = r5.ColorUtilsCompanion
            if (r7 == 0) goto L52
            br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartAnimator$getAnimation$2 r1 = new br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartAnimator$getAnimation$2
            r1.<init>()
            android.animation.Animator$AnimatorListener r1 = (android.animation.Animator.AnimatorListener) r1
            r7.addListener(r1)
            int r6 = br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartAnimator.ColorUtils
            int r6 = r6 + r2
            int r7 = r6 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartAnimator.ColorUtilsCompanion = r7
            int r6 = r6 % r0
        L52:
            android.animation.ValueAnimator r6 = r5.ColorUtilsCompanion
            android.animation.Animator r6 = (android.animation.Animator) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartAnimator.ColorUtilsCompanion(br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartView, int):android.animation.Animator");
    }

    @Override // android.animation.Animator
    public final long getStartDelay() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ValueAnimator valueAnimator = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(valueAnimator);
        long startDelay = valueAnimator.getStartDelay();
        int i4 = ColorUtilsCompanion + 33;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return startDelay;
        }
        throw null;
    }

    @Override // android.animation.Animator
    public final void setStartDelay(long p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ValueAnimator valueAnimator = this.ColorUtilsCompanion;
            Intrinsics.checkNotNull(valueAnimator);
            valueAnimator.setStartDelay(p0);
            throw null;
        }
        ValueAnimator valueAnimator2 = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(valueAnimator2);
        valueAnimator2.setStartDelay(p0);
        int i3 = ColorUtils + 9;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 26 / 0;
        }
    }

    @Override // android.animation.Animator
    public final Animator setDuration(long p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ValueAnimator valueAnimator = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(valueAnimator);
        ValueAnimator duration = valueAnimator.setDuration(p0);
        Intrinsics.checkNotNullExpressionValue(duration, "");
        ValueAnimator valueAnimator2 = duration;
        int i4 = ColorUtilsCompanion + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return valueAnimator2;
        }
        throw null;
    }

    @Override // android.animation.Animator
    public final long getDuration() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ValueAnimator valueAnimator = this.ColorUtilsCompanion;
            Intrinsics.checkNotNull(valueAnimator);
            return valueAnimator.getDuration();
        }
        ValueAnimator valueAnimator2 = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(valueAnimator2);
        valueAnimator2.getDuration();
        throw null;
    }

    @Override // android.animation.Animator
    public final void setInterpolator(TimeInterpolator p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ValueAnimator valueAnimator = this.ColorUtilsCompanion;
            Intrinsics.checkNotNull(valueAnimator);
            valueAnimator.setInterpolator(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ValueAnimator valueAnimator2 = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(valueAnimator2);
        valueAnimator2.setInterpolator(p0);
        int i3 = ColorUtilsCompanion + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // android.animation.Animator
    public final boolean isRunning() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ValueAnimator valueAnimator = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(valueAnimator);
        boolean zIsRunning = valueAnimator.isRunning();
        int i4 = ColorUtils + 93;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zIsRunning;
    }

    public static /* synthetic */ void FlutterError(CandleChartView candleChartView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(candleChartView, valueAnimator);
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 99;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}

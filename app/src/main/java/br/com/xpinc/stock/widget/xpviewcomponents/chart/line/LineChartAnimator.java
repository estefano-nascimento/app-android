package br.com.xpinc.stock.widget.xpviewcomponents.chart.line;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Path;
import android.graphics.PathMeasure;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.animation.ChartAnimator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u000bJ\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/line/LineChartAnimator;", "Landroid/animation/Animator;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/animation/ChartAnimator;", "<init>", "()V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/line/LineChartView;", "p0", "FlutterError", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/line/LineChartView;)Landroid/animation/Animator;", "", "getStartDelay", "()J", "", "setStartDelay", "(J)V", "setDuration", "(J)Landroid/animation/Animator;", "getDuration", "Landroid/animation/TimeInterpolator;", "setInterpolator", "(Landroid/animation/TimeInterpolator;)V", "", "isRunning", "()Z", "Landroid/animation/ValueAnimator;", "Landroid/animation/ValueAnimator;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LineChartAnimator extends Animator implements ChartAnimator {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ValueAnimator ColorUtilsCompanion;

    public LineChartAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "");
        this.ColorUtilsCompanion = valueAnimatorOfFloat;
    }

    private static final void ColorUtils(float f, Path path, PathMeasure pathMeasure, LineChartView lineChartView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(path, "");
        Intrinsics.checkNotNullParameter(pathMeasure, "");
        Intrinsics.checkNotNullParameter(lineChartView, "");
        Intrinsics.checkNotNullParameter(valueAnimator, "");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "");
        float fFloatValue = ((Float) animatedValue).floatValue();
        path.reset();
        pathMeasure.getSegment(0.0f, fFloatValue * f, path, true);
        lineChartView.setAnimationPath(path);
        int i4 = ColorUtils + 81;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.animation.ChartAnimator
    public final Animator FlutterError(final LineChartView p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final Path pathICustomTabsService = p0.ICustomTabsService();
        final PathMeasure pathMeasure = new PathMeasure(pathICustomTabsService, false);
        final float length = pathMeasure.getLength();
        if (length <= 0.0f) {
            int i2 = ColorUtilsCompanion + 13;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return null;
        }
        this.ColorUtilsCompanion.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartAnimator$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int WakelockPlusApiCompanion = 1;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 125;
                WakelockPlusApiCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    LineChartAnimator.ColorUtilsCompanion(length, pathICustomTabsService, pathMeasure, p0, valueAnimator);
                    int i6 = 68 / 0;
                } else {
                    LineChartAnimator.ColorUtilsCompanion(length, pathICustomTabsService, pathMeasure, p0, valueAnimator);
                }
                int i7 = FlutterError + 89;
                WakelockPlusApiCompanion = i7 % 128;
                int i8 = i7 % 2;
            }
        });
        ValueAnimator valueAnimator = this.ColorUtilsCompanion;
        int i4 = ColorUtilsCompanion + 67;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return valueAnimator;
    }

    @Override // android.animation.Animator
    public final long getStartDelay() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtilsCompanion.getStartDelay();
            throw null;
        }
        long startDelay = this.ColorUtilsCompanion.getStartDelay();
        int i3 = ColorUtils + 109;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return startDelay;
        }
        throw null;
    }

    @Override // android.animation.Animator
    public final void setStartDelay(long p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtilsCompanion.setStartDelay(p0);
        } else {
            this.ColorUtilsCompanion.setStartDelay(p0);
            int i3 = 45 / 0;
        }
    }

    @Override // android.animation.Animator
    public final Animator setDuration(long p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ValueAnimator duration = this.ColorUtilsCompanion.setDuration(p0);
        Intrinsics.checkNotNullExpressionValue(duration, "");
        ValueAnimator valueAnimator = duration;
        int i4 = ColorUtilsCompanion + 59;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return valueAnimator;
    }

    @Override // android.animation.Animator
    public final long getDuration() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        long duration = this.ColorUtilsCompanion.getDuration();
        int i4 = ColorUtils + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 58 / 0;
        }
        return duration;
    }

    @Override // android.animation.Animator
    public final void setInterpolator(TimeInterpolator p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.setInterpolator(p0);
        int i4 = ColorUtils + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.animation.Animator
    public final boolean isRunning() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsRunning = this.ColorUtilsCompanion.isRunning();
        int i4 = ColorUtilsCompanion + 55;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return zIsRunning;
    }

    public static /* synthetic */ void ColorUtilsCompanion(float f, Path path, PathMeasure pathMeasure, LineChartView lineChartView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(f, path, pathMeasure, lineChartView, valueAnimator);
        int i4 = ColorUtils + 45;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}

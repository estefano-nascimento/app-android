package br.com.xp.components.chart.line;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Path;
import android.graphics.PathMeasure;
import br.com.xp.components.chart.animation.ChartAnimator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u000bJ\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xp/components/chart/line/LineChartAnimator;", "Landroid/animation/Animator;", "Lbr/com/xp/components/chart/animation/ChartAnimator;", "<init>", "()V", "Lbr/com/xp/components/chart/line/LineChartView;", "p0", "getAnimation", "(Lbr/com/xp/components/chart/line/LineChartView;)Landroid/animation/Animator;", "", "getStartDelay", "()J", "", "setStartDelay", "(J)V", "setDuration", "(J)Landroid/animation/Animator;", "getDuration", "Landroid/animation/TimeInterpolator;", "setInterpolator", "(Landroid/animation/TimeInterpolator;)V", "", "isRunning", "()Z", "Landroid/animation/ValueAnimator;", "ColorUtilsCompanion", "Landroid/animation/ValueAnimator;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LineChartAnimator extends Animator implements ChartAnimator {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ValueAnimator ColorUtils;

    public LineChartAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "");
        this.ColorUtils = valueAnimatorOfFloat;
    }

    private static final void FlutterError(float f, Path path, PathMeasure pathMeasure, LineChartView lineChartView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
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
        int i4 = FlutterError + 125;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 61 / 0;
        }
    }

    @Override // br.com.xp.components.chart.animation.ChartAnimator
    public final Animator getAnimation(final LineChartView p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final Path pathICustomTabsCallback_Parcel = p0.ICustomTabsCallback_Parcel();
        final PathMeasure pathMeasure = new PathMeasure(pathICustomTabsCallback_Parcel, false);
        final float length = pathMeasure.getLength();
        if (length > 0.0f) {
            this.ColorUtils.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: br.com.xp.components.chart.line.LineChartAnimator$$ExternalSyntheticLambda0
                private static int IsEnabledMessage = 0;
                private static int ToggleMessageCompanion = 1;

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 17;
                    ToggleMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    LineChartAnimator.$r8$lambda$gOh6ZdElMIs6IlrXDA41ECO16EY(length, pathICustomTabsCallback_Parcel, pathMeasure, p0, valueAnimator);
                    int i5 = IsEnabledMessage + 121;
                    ToggleMessageCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        throw null;
                    }
                }
            });
            return this.ColorUtils;
        }
        int i2 = FlutterError + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = i3 + 107;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    @Override // android.animation.Animator
    public final long getStartDelay() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        long startDelay = this.ColorUtils.getStartDelay();
        int i4 = ColorUtils + 117;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return startDelay;
        }
        throw null;
    }

    @Override // android.animation.Animator
    public final void setStartDelay(long p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.ColorUtils.setStartDelay(p0);
            obj.hashCode();
            throw null;
        }
        this.ColorUtils.setStartDelay(p0);
        int i3 = FlutterError + 107;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.animation.Animator
    public final Animator setDuration(long p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ValueAnimator duration = this.ColorUtils.setDuration(p0);
        Intrinsics.checkNotNullExpressionValue(duration, "");
        ValueAnimator valueAnimator = duration;
        int i4 = ColorUtils + 35;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return valueAnimator;
    }

    @Override // android.animation.Animator
    public final long getDuration() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        long duration = this.ColorUtils.getDuration();
        int i4 = ColorUtils + 111;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return duration;
    }

    @Override // android.animation.Animator
    public final void setInterpolator(TimeInterpolator p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.setInterpolator(p0);
        int i4 = ColorUtils + 75;
        FlutterError = i4 % 128;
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
        int i2 = ColorUtils + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsRunning = this.ColorUtils.isRunning();
        int i4 = ColorUtils + 77;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return zIsRunning;
    }

    public static /* synthetic */ void $r8$lambda$gOh6ZdElMIs6IlrXDA41ECO16EY(float f, Path path, PathMeasure pathMeasure, LineChartView lineChartView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        FlutterError(f, path, pathMeasure, lineChartView, valueAnimator);
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 115;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }
}

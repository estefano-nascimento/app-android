package br.com.xp.xpcharts.chart.line.animation;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Path;
import android.graphics.PathMeasure;
import br.com.xp.xpcharts.chart.line.LineChartView;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Use LineChartAnimatorImpV2")
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u000bJ\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xp/xpcharts/chart/line/animation/LineChartAnimatorImp;", "Landroid/animation/Animator;", "Lbr/com/xp/xpcharts/chart/line/animation/LineChartAnimator;", "<init>", "()V", "Lbr/com/xp/xpcharts/chart/line/LineChartView;", "p0", "IsEnabledMessage", "(Lbr/com/xp/xpcharts/chart/line/LineChartView;)Landroid/animation/Animator;", "", "getStartDelay", "()J", "", "setStartDelay", "(J)V", "setDuration", "(J)Landroid/animation/Animator;", "getDuration", "Landroid/animation/TimeInterpolator;", "setInterpolator", "(Landroid/animation/TimeInterpolator;)V", "", "isRunning", "()Z", "Landroid/animation/ValueAnimator;", "IsEnabledMessageCompanion", "Landroid/animation/ValueAnimator;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LineChartAnimatorImp extends Animator implements LineChartAnimator {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final ValueAnimator IsEnabledMessageCompanion;

    public LineChartAnimatorImp() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "");
        this.IsEnabledMessageCompanion = valueAnimatorOfFloat;
    }

    private static final void ColorUtils(float f, Path path, PathMeasure pathMeasure, LineChartView lineChartView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        FlutterError = i2 % 128;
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
        int i4 = IsEnabledMessage + 93;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.xpcharts.chart.line.animation.LineChartAnimator
    public final Animator IsEnabledMessage(final LineChartView p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final Path pathICustomTabsCallbackStubProxy = p0.ICustomTabsCallbackStubProxy();
        final PathMeasure pathMeasure = new PathMeasure(pathICustomTabsCallbackStubProxy, false);
        final float length = pathMeasure.getLength();
        if (length > 0.0f) {
            this.IsEnabledMessageCompanion.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: br.com.xp.xpcharts.chart.line.animation.LineChartAnimatorImp$$ExternalSyntheticLambda0
                private static int IsEnabledMessageCompanion = 0;
                private static int ToggleMessage = 1;

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int i2 = 2 % 2;
                    int i3 = ToggleMessage + 27;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    LineChartAnimatorImp.$r8$lambda$jsePQFrpV5BwwP4z8pBZP4M2A6A(length, pathICustomTabsCallbackStubProxy, pathMeasure, p0, valueAnimator);
                    int i5 = IsEnabledMessageCompanion + 23;
                    ToggleMessage = i5 % 128;
                    if (i5 % 2 == 0) {
                        int i6 = 48 / 0;
                    }
                }
            });
            return this.IsEnabledMessageCompanion;
        }
        int i2 = IsEnabledMessage + 7;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = i3 + 121;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // android.animation.Animator
    public final long getStartDelay() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        long startDelay = this.IsEnabledMessageCompanion.getStartDelay();
        int i4 = IsEnabledMessage + 47;
        FlutterError = i4 % 128;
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
        int i2 = FlutterError + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion.setStartDelay(p0);
            return;
        }
        this.IsEnabledMessageCompanion.setStartDelay(p0);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.animation.Animator
    public final Animator setDuration(long p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullExpressionValue(this.IsEnabledMessageCompanion.setDuration(p0), "");
            throw null;
        }
        ValueAnimator duration = this.IsEnabledMessageCompanion.setDuration(p0);
        Intrinsics.checkNotNullExpressionValue(duration, "");
        ValueAnimator valueAnimator = duration;
        int i3 = IsEnabledMessage + 85;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 11 / 0;
        }
        return valueAnimator;
    }

    @Override // android.animation.Animator
    public final long getDuration() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        long duration = this.IsEnabledMessageCompanion.getDuration();
        int i4 = FlutterError + 99;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 17 / 0;
        }
        return duration;
    }

    @Override // android.animation.Animator
    public final void setInterpolator(TimeInterpolator p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.setInterpolator(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.IsEnabledMessageCompanion.setInterpolator(p0);
        int i3 = FlutterError + 27;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 41 / 0;
        }
    }

    @Override // android.animation.Animator
    public final boolean isRunning() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion.isRunning();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean zIsRunning = this.IsEnabledMessageCompanion.isRunning();
        int i3 = FlutterError + 45;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return zIsRunning;
    }

    public static /* synthetic */ void $r8$lambda$jsePQFrpV5BwwP4z8pBZP4M2A6A(float f, Path path, PathMeasure pathMeasure, LineChartView lineChartView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(f, path, pathMeasure, lineChartView, valueAnimator);
        if (i3 != 0) {
            int i4 = 2 / 0;
        }
    }
}

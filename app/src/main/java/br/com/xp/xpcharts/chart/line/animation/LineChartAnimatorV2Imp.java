package br.com.xp.xpcharts.chart.line.animation;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Path;
import android.graphics.PathMeasure;
import br.com.xp.xpcharts.chart.line.LineChartViewV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u000bJ\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xp/xpcharts/chart/line/animation/LineChartAnimatorV2Imp;", "Landroid/animation/Animator;", "Lbr/com/xp/xpcharts/chart/line/animation/LineChartAnimatorV2;", "<init>", "()V", "Lbr/com/xp/xpcharts/chart/line/LineChartViewV2;", "p0", "IsEnabledMessage", "(Lbr/com/xp/xpcharts/chart/line/LineChartViewV2;)Landroid/animation/Animator;", "", "getStartDelay", "()J", "", "setStartDelay", "(J)V", "setDuration", "(J)Landroid/animation/Animator;", "getDuration", "Landroid/animation/TimeInterpolator;", "setInterpolator", "(Landroid/animation/TimeInterpolator;)V", "", "isRunning", "()Z", "Landroid/animation/ValueAnimator;", "FlutterError", "Landroid/animation/ValueAnimator;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LineChartAnimatorV2Imp extends Animator implements LineChartAnimatorV2 {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ValueAnimator IsEnabledMessageCompanion;

    public LineChartAnimatorV2Imp() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "");
        this.IsEnabledMessageCompanion = valueAnimatorOfFloat;
    }

    private static final void IsEnabledMessageCompanion(float f, Path path, PathMeasure pathMeasure, LineChartViewV2 lineChartViewV2, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(path, "");
        Intrinsics.checkNotNullParameter(pathMeasure, "");
        Intrinsics.checkNotNullParameter(lineChartViewV2, "");
        Intrinsics.checkNotNullParameter(valueAnimator, "");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "");
        float fFloatValue = ((Float) animatedValue).floatValue();
        path.reset();
        pathMeasure.getSegment(0.0f, fFloatValue * f, path, true);
        lineChartViewV2.setAnimationPath(path);
        int i4 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.xpcharts.chart.line.animation.LineChartAnimatorV2
    public final Animator IsEnabledMessage(final LineChartViewV2 p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final Path pathIEngagementSignalsCallbackDefault = p0.IEngagementSignalsCallbackDefault();
        final PathMeasure pathMeasure = new PathMeasure(pathIEngagementSignalsCallbackDefault, false);
        final float length = pathMeasure.getLength();
        if (length <= 0.0f) {
            int i2 = IsEnabledMessageCompanion + 9;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return null;
        }
        this.IsEnabledMessageCompanion.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: br.com.xp.xpcharts.chart.line.animation.LineChartAnimatorV2Imp$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ToggleMessage = 1;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 57;
                ToggleMessage = i5 % 128;
                int i6 = i5 % 2;
                float f = length;
                if (i6 != 0) {
                    LineChartAnimatorV2Imp.$r8$lambda$aKMUV1tpiC3JUpbagnhd0hAEx6s(f, pathIEngagementSignalsCallbackDefault, pathMeasure, p0, valueAnimator);
                } else {
                    LineChartAnimatorV2Imp.$r8$lambda$aKMUV1tpiC3JUpbagnhd0hAEx6s(f, pathIEngagementSignalsCallbackDefault, pathMeasure, p0, valueAnimator);
                    int i7 = 65 / 0;
                }
            }
        });
        ValueAnimator valueAnimator = this.IsEnabledMessageCompanion;
        int i4 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return valueAnimator;
    }

    @Override // android.animation.Animator
    public final long getStartDelay() {
        long startDelay;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            startDelay = this.IsEnabledMessageCompanion.getStartDelay();
            int i3 = 6 / 0;
        } else {
            startDelay = this.IsEnabledMessageCompanion.getStartDelay();
        }
        int i4 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 33 / 0;
        }
        return startDelay;
    }

    @Override // android.animation.Animator
    public final void setStartDelay(long p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion.setStartDelay(p0);
            int i3 = 31 / 0;
        } else {
            this.IsEnabledMessageCompanion.setStartDelay(p0);
        }
        int i4 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.animation.Animator
    public final Animator setDuration(long p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullExpressionValue(this.IsEnabledMessageCompanion.setDuration(p0), "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ValueAnimator duration = this.IsEnabledMessageCompanion.setDuration(p0);
        Intrinsics.checkNotNullExpressionValue(duration, "");
        ValueAnimator valueAnimator = duration;
        int i3 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 24 / 0;
        }
        return valueAnimator;
    }

    @Override // android.animation.Animator
    public final long getDuration() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        long duration = this.IsEnabledMessageCompanion.getDuration();
        int i4 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return duration;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.animation.Animator
    public final void setInterpolator(TimeInterpolator p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.setInterpolator(p0);
        int i4 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.animation.Animator
    public final boolean isRunning() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsRunning = this.IsEnabledMessageCompanion.isRunning();
        int i4 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return zIsRunning;
    }

    public static /* synthetic */ void $r8$lambda$aKMUV1tpiC3JUpbagnhd0hAEx6s(float f, Path path, PathMeasure pathMeasure, LineChartViewV2 lineChartViewV2, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(f, path, pathMeasure, lineChartViewV2, valueAnimator);
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}

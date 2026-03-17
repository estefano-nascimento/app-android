package br.com.xp.dynamic.component;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Path;
import android.view.animation.AccelerateInterpolator;
import br.com.xp.components.chart.animation.ChartAnimator;
import br.com.xp.components.chart.line.LineChartView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u0006*\u00020\u000e0\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xp/dynamic/component/MorphChartAnimator;", "Lbr/com/xp/components/chart/animation/ChartAnimator;", "<init>", "()V", "Lbr/com/xp/components/chart/line/LineChartView;", "lineChartView", "Landroid/animation/Animator;", "getAnimation", "(Lbr/com/xp/components/chart/line/LineChartView;)Landroid/animation/Animator;", "", "duration", "", "setDuration", "(J)V", "Landroid/animation/ValueAnimator;", "animator", "Landroid/animation/ValueAnimator;", "Landroid/graphics/Path;", "animationPath", "Landroid/graphics/Path;", "", "", "oldYPoints", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MorphChartAnimator implements ChartAnimator {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private List<Float> oldYPoints;
    private ValueAnimator animator = ValueAnimator.ofFloat(0.0f, 1.0f);
    private final Path animationPath = new Path();

    public static final /* synthetic */ ValueAnimator access$getAnimator$p(MorphChartAnimator morphChartAnimator) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        ValueAnimator valueAnimator = morphChartAnimator.animator;
        int i5 = i3 + 31;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return valueAnimator;
    }

    public static final /* synthetic */ void access$setOldYPoints$p(MorphChartAnimator morphChartAnimator, List list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        morphChartAnimator.oldYPoints = list;
        int i5 = i3 + 57;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void getAnimation$lambda$0(br.com.xp.dynamic.component.MorphChartAnimator r6, java.util.List r7, br.com.xp.components.chart.line.LineChartView r8, java.util.List r9, android.animation.ValueAnimator r10) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.component.MorphChartAnimator.IsEnabledMessage
            int r1 = r1 + 123
            int r2 = r1 % 128
            br.com.xp.dynamic.component.MorphChartAnimator.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)
            java.lang.Object r10 = r10.getAnimatedValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10, r1)
            java.lang.Float r10 = (java.lang.Float) r10
            float r10 = r10.floatValue()
            android.graphics.Path r1 = r6.animationPath
            r1.reset()
            int r1 = r7.size()
            r2 = 0
        L34:
            if (r2 >= r1) goto Lad
            java.util.List<java.lang.Float> r3 = r6.oldYPoints
            if (r3 == 0) goto L5c
            int r4 = br.com.xp.dynamic.component.MorphChartAnimator.IsEnabledMessage
            int r4 = r4 + 123
            int r5 = r4 % 128
            br.com.xp.dynamic.component.MorphChartAnimator.ColorUtils = r5
            int r4 = r4 % r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            int r3 = r3.size()
            if (r3 <= r2) goto L5c
            java.util.List<java.lang.Float> r3 = r6.oldYPoints
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            java.lang.Object r3 = r3.get(r2)
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            goto L6a
        L5c:
            int r3 = r8.getHeight()
            float r3 = (float) r3
            int r4 = br.com.xp.dynamic.component.MorphChartAnimator.IsEnabledMessage
            int r4 = r4 + 115
            int r5 = r4 % 128
            br.com.xp.dynamic.component.MorphChartAnimator.ColorUtils = r5
            int r4 = r4 % r0
        L6a:
            java.lang.Object r4 = r9.get(r2)
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            float r4 = r4 - r3
            float r4 = r4 * r10
            float r4 = r4 + r3
            if (r2 != 0) goto L9b
            int r3 = br.com.xp.dynamic.component.MorphChartAnimator.ColorUtils
            int r3 = r3 + 59
            int r5 = r3 % 128
            br.com.xp.dynamic.component.MorphChartAnimator.IsEnabledMessage = r5
            int r3 = r3 % r0
            android.graphics.Path r3 = r6.animationPath
            java.lang.Object r5 = r7.get(r2)
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            r3.moveTo(r5, r4)
            int r3 = br.com.xp.dynamic.component.MorphChartAnimator.ColorUtils
            int r3 = r3 + 39
            int r4 = r3 % 128
            br.com.xp.dynamic.component.MorphChartAnimator.IsEnabledMessage = r4
            int r3 = r3 % r0
            goto Laa
        L9b:
            android.graphics.Path r3 = r6.animationPath
            java.lang.Object r5 = r7.get(r2)
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            r3.lineTo(r5, r4)
        Laa:
            int r2 = r2 + 1
            goto L34
        Lad:
            android.graphics.Path r6 = r6.animationPath
            r8.setAnimationPath(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.component.MorphChartAnimator.getAnimation$lambda$0(br.com.xp.dynamic.component.MorphChartAnimator, java.util.List, br.com.xp.components.chart.line.LineChartView, java.util.List, android.animation.ValueAnimator):void");
    }

    @Override // br.com.xp.components.chart.animation.ChartAnimator
    public final Animator getAnimation(final LineChartView lineChartView) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(lineChartView, "");
        final List<Float> xPoints = lineChartView.getXPoints();
        final List<Float> yPoints = lineChartView.getYPoints();
        Object obj = null;
        if (!xPoints.isEmpty()) {
            int i2 = IsEnabledMessage + 55;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                yPoints.isEmpty();
                obj.hashCode();
                throw null;
            }
            if (!yPoints.isEmpty()) {
                this.animator.setInterpolator(new AccelerateInterpolator());
                this.animator.setDuration(350L);
                this.animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: br.com.xp.dynamic.component.MorphChartAnimator$$ExternalSyntheticLambda0
                    private static int IsEnabledMessage = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        int i3 = 2 % 2;
                        int i4 = IsEnabledMessage + 43;
                        IsEnabledMessageCompanion = i4 % 128;
                        int i5 = i4 % 2;
                        MorphChartAnimator morphChartAnimator = this.f$0;
                        if (i5 != 0) {
                            MorphChartAnimator.m132$r8$lambda$hP7iPSPmOT9QIaO7TOtSNmqmgs(morphChartAnimator, xPoints, lineChartView, yPoints, valueAnimator);
                        } else {
                            MorphChartAnimator.m132$r8$lambda$hP7iPSPmOT9QIaO7TOtSNmqmgs(morphChartAnimator, xPoints, lineChartView, yPoints, valueAnimator);
                            int i6 = 90 / 0;
                        }
                    }
                });
                this.animator.addListener(new AnimatorListenerAdapter() { // from class: br.com.xp.dynamic.component.MorphChartAnimator.getAnimation.2
                    private static int ColorUtils = 1;
                    private static int ColorUtilsCompanion;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        int i3 = 2 % 2;
                        int i4 = ColorUtilsCompanion + 19;
                        ColorUtils = i4 % 128;
                        if (i4 % 2 == 0) {
                            Intrinsics.checkNotNullParameter(animation, "");
                            MorphChartAnimator.access$setOldYPoints$p(MorphChartAnimator.this, yPoints);
                            MorphChartAnimator.access$getAnimator$p(MorphChartAnimator.this).removeAllUpdateListeners();
                            MorphChartAnimator.access$getAnimator$p(MorphChartAnimator.this).removeAllListeners();
                            int i5 = 47 / 0;
                        } else {
                            Intrinsics.checkNotNullParameter(animation, "");
                            MorphChartAnimator.access$setOldYPoints$p(MorphChartAnimator.this, yPoints);
                            MorphChartAnimator.access$getAnimator$p(MorphChartAnimator.this).removeAllUpdateListeners();
                            MorphChartAnimator.access$getAnimator$p(MorphChartAnimator.this).removeAllListeners();
                        }
                        int i6 = ColorUtils + 73;
                        ColorUtilsCompanion = i6 % 128;
                        if (i6 % 2 != 0) {
                            throw null;
                        }
                    }
                });
                ValueAnimator valueAnimator = this.animator;
                int i3 = IsEnabledMessage + 73;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return valueAnimator;
            }
        }
        return null;
    }

    public final void setDuration(long duration) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.animator.setDuration(duration);
        } else {
            this.animator.setDuration(duration);
            int i3 = 45 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$hP7iPS-PmOT9QIaO7TOtSNmqmgs, reason: not valid java name */
    public static /* synthetic */ void m132$r8$lambda$hP7iPSPmOT9QIaO7TOtSNmqmgs(MorphChartAnimator morphChartAnimator, List list, LineChartView lineChartView, List list2, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        getAnimation$lambda$0(morphChartAnimator, list, lineChartView, list2, valueAnimator);
        int i4 = IsEnabledMessage + 85;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}

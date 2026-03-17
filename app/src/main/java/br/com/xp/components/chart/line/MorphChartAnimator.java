package br.com.xp.components.chart.line;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Path;
import br.com.xp.components.chart.animation.ChartAnimator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u000bJ\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\""}, d2 = {"Lbr/com/xp/components/chart/line/MorphChartAnimator;", "Landroid/animation/Animator;", "Lbr/com/xp/components/chart/animation/ChartAnimator;", "<init>", "()V", "Lbr/com/xp/components/chart/line/LineChartView;", "p0", "getAnimation", "(Lbr/com/xp/components/chart/line/LineChartView;)Landroid/animation/Animator;", "", "getStartDelay", "()J", "", "setStartDelay", "(J)V", "setDuration", "(J)Landroid/animation/Animator;", "getDuration", "Landroid/animation/TimeInterpolator;", "setInterpolator", "(Landroid/animation/TimeInterpolator;)V", "", "isRunning", "()Z", "Landroid/animation/ValueAnimator;", "IsEnabledMessage", "Landroid/animation/ValueAnimator;", "ColorUtilsCompanion", "", "", "FlutterError", "Ljava/util/List;", "IsEnabledMessageCompanion", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MorphChartAnimator extends Animator implements ChartAnimator {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Path ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private List<Float> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ValueAnimator ColorUtilsCompanion;

    public MorphChartAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "");
        this.ColorUtilsCompanion = valueAnimatorOfFloat;
        this.ColorUtils = new Path();
    }

    public static final /* synthetic */ void access$setOldYPoints$p(MorphChartAnimator morphChartAnimator, List list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        morphChartAnimator.IsEnabledMessageCompanion = list;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessage(br.com.xp.components.chart.line.MorphChartAnimator r6, java.util.List r7, java.util.List r8, br.com.xp.components.chart.line.LineChartView r9, android.animation.ValueAnimator r10) {
        /*
            r0 = 2
            int r1 = r0 % r0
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
            android.graphics.Path r1 = r6.ColorUtils
            r1.reset()
            int r1 = r7.size()
            int r2 = br.com.xp.components.chart.line.MorphChartAnimator.ColorUtils
            int r2 = r2 + 59
            int r3 = r2 % 128
            br.com.xp.components.chart.line.MorphChartAnimator.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            r2 = 0
        L34:
            if (r2 >= r1) goto Lb4
            int r3 = br.com.xp.components.chart.line.MorphChartAnimator.IsEnabledMessageCompanion
            int r4 = r3 + 73
            int r5 = r4 % 128
            br.com.xp.components.chart.line.MorphChartAnimator.ColorUtils = r5
            int r4 = r4 % r0
            java.util.List<java.lang.Float> r4 = r6.IsEnabledMessageCompanion
            if (r4 == 0) goto L63
            int r3 = r3 + 39
            int r5 = r3 % 128
            br.com.xp.components.chart.line.MorphChartAnimator.ColorUtils = r5
            int r3 = r3 % r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r3 = r4.size()
            if (r3 <= r2) goto L63
            java.util.List<java.lang.Float> r3 = r6.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            java.lang.Object r3 = r3.get(r2)
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            goto L64
        L63:
            r3 = 0
        L64:
            java.lang.Object r4 = r8.get(r2)
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            float r4 = r4 - r3
            float r4 = r4 * r10
            float r4 = r4 + r3
            if (r2 != 0) goto La2
            int r3 = br.com.xp.components.chart.line.MorphChartAnimator.ColorUtils
            int r3 = r3 + 85
            int r5 = r3 % 128
            br.com.xp.components.chart.line.MorphChartAnimator.IsEnabledMessageCompanion = r5
            int r3 = r3 % r0
            if (r3 == 0) goto L8e
            android.graphics.Path r3 = r6.ColorUtils
            java.lang.Object r5 = r7.get(r2)
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            r3.moveTo(r5, r4)
            goto Lb1
        L8e:
            android.graphics.Path r6 = r6.ColorUtils
            java.lang.Object r7 = r7.get(r2)
            java.lang.Number r7 = (java.lang.Number) r7
            float r7 = r7.floatValue()
            r6.moveTo(r7, r4)
            r6 = 0
            r6.hashCode()
            throw r6
        La2:
            android.graphics.Path r3 = r6.ColorUtils
            java.lang.Object r5 = r7.get(r2)
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            r3.lineTo(r5, r4)
        Lb1:
            int r2 = r2 + 1
            goto L34
        Lb4:
            android.graphics.Path r6 = r6.ColorUtils
            r9.setAnimationPath(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.chart.line.MorphChartAnimator.IsEnabledMessage(br.com.xp.components.chart.line.MorphChartAnimator, java.util.List, java.util.List, br.com.xp.components.chart.line.LineChartView, android.animation.ValueAnimator):void");
    }

    @Override // br.com.xp.components.chart.animation.ChartAnimator
    public final Animator getAnimation(final LineChartView p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final List<Float> listIEngagementSignalsCallbackDefault = p0.IEngagementSignalsCallbackDefault();
        final List<Float> listICustomTabsServiceStubProxy = p0.ICustomTabsServiceStubProxy();
        if (!(!listIEngagementSignalsCallbackDefault.isEmpty()) || listICustomTabsServiceStubProxy.isEmpty()) {
            return null;
        }
        this.ColorUtilsCompanion.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: br.com.xp.components.chart.line.MorphChartAnimator$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int WakelockPlusApi = 1;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 115;
                WakelockPlusApi = i5 % 128;
                int i6 = i5 % 2;
                MorphChartAnimator morphChartAnimator = this.IsEnabledMessage;
                if (i6 != 0) {
                    MorphChartAnimator.m129$r8$lambda$YFTzddSf3gy7ZDM2Lvgs5ZO698(morphChartAnimator, listIEngagementSignalsCallbackDefault, listICustomTabsServiceStubProxy, p0, valueAnimator);
                } else {
                    MorphChartAnimator.m129$r8$lambda$YFTzddSf3gy7ZDM2Lvgs5ZO698(morphChartAnimator, listIEngagementSignalsCallbackDefault, listICustomTabsServiceStubProxy, p0, valueAnimator);
                    int i7 = 76 / 0;
                }
            }
        });
        this.ColorUtilsCompanion.addListener(new AnimatorListenerAdapter() { // from class: br.com.xp.components.chart.line.MorphChartAnimator.getAnimation.2
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator p02) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 21;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                MorphChartAnimator.access$setOldYPoints$p(MorphChartAnimator.this, listICustomTabsServiceStubProxy);
                int i7 = ColorUtils + 51;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
            }
        });
        ValueAnimator valueAnimator = this.ColorUtilsCompanion;
        int i4 = IsEnabledMessageCompanion + 37;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return valueAnimator;
        }
        throw null;
    }

    @Override // android.animation.Animator
    public final long getStartDelay() {
        long startDelay;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            startDelay = this.ColorUtilsCompanion.getStartDelay();
            int i3 = 70 / 0;
        } else {
            startDelay = this.ColorUtilsCompanion.getStartDelay();
        }
        int i4 = IsEnabledMessageCompanion + 25;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return startDelay;
    }

    @Override // android.animation.Animator
    public final void setStartDelay(long p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.setStartDelay(p0);
        int i4 = ColorUtils + 67;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.animation.Animator
    public final Animator setDuration(long p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        ValueAnimator valueAnimator = this.ColorUtilsCompanion;
        int i5 = i3 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return valueAnimator;
    }

    @Override // android.animation.Animator
    public final long getDuration() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        long duration = this.ColorUtilsCompanion.getDuration();
        int i4 = ColorUtils + 55;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return duration;
    }

    @Override // android.animation.Animator
    public final void setInterpolator(TimeInterpolator p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.setInterpolator(p0);
            obj.hashCode();
            throw null;
        }
        this.ColorUtilsCompanion.setInterpolator(p0);
        int i3 = IsEnabledMessageCompanion + 115;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    @Override // android.animation.Animator
    public final boolean isRunning() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsRunning = this.ColorUtilsCompanion.isRunning();
        int i4 = IsEnabledMessageCompanion + 5;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return zIsRunning;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$YFTzddSf3gy7ZDM2Lvgs5ZO-698, reason: not valid java name */
    public static /* synthetic */ void m129$r8$lambda$YFTzddSf3gy7ZDM2Lvgs5ZO698(MorphChartAnimator morphChartAnimator, List list, List list2, LineChartView lineChartView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(morphChartAnimator, list, list2, lineChartView, valueAnimator);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 105;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}

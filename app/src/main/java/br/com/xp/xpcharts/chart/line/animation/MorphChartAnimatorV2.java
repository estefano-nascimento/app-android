package br.com.xp.xpcharts.chart.line.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Path;
import br.com.xp.xpcharts.chart.line.LineChartViewV2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u000bJ\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001d\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\""}, d2 = {"Lbr/com/xp/xpcharts/chart/line/animation/MorphChartAnimatorV2;", "Landroid/animation/Animator;", "Lbr/com/xp/xpcharts/chart/line/animation/LineChartAnimatorV2;", "<init>", "()V", "Lbr/com/xp/xpcharts/chart/line/LineChartViewV2;", "p0", "IsEnabledMessage", "(Lbr/com/xp/xpcharts/chart/line/LineChartViewV2;)Landroid/animation/Animator;", "", "getStartDelay", "()J", "", "setStartDelay", "(J)V", "setDuration", "(J)Landroid/animation/Animator;", "getDuration", "Landroid/animation/TimeInterpolator;", "setInterpolator", "(Landroid/animation/TimeInterpolator;)V", "", "isRunning", "()Z", "Landroid/animation/ValueAnimator;", "ColorUtilsCompanion", "Landroid/animation/ValueAnimator;", "", "", "IsEnabledMessageCompanion", "Ljava/util/List;", "ColorUtils", "Landroid/graphics/Path;", "FlutterError", "Landroid/graphics/Path;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MorphChartAnimatorV2 extends Animator implements LineChartAnimatorV2 {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ValueAnimator IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Path IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private List<Float> ColorUtils;

    public MorphChartAnimatorV2() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "");
        this.IsEnabledMessage = valueAnimatorOfFloat;
        this.IsEnabledMessageCompanion = new Path();
    }

    public static final /* synthetic */ void access$setOldYPoints$p(MorphChartAnimatorV2 morphChartAnimatorV2, List list) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 11;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        morphChartAnimatorV2.ColorUtils = list;
        int i5 = i2 + 73;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessageCompanion(br.com.xp.xpcharts.chart.line.animation.MorphChartAnimatorV2 r6, java.util.List r7, java.util.List r8, br.com.xp.xpcharts.chart.line.LineChartViewV2 r9, android.animation.ValueAnimator r10) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.xpcharts.chart.line.animation.MorphChartAnimatorV2.IsEnabledMessage
            int r1 = r1 + 67
            int r2 = r1 % 128
            br.com.xp.xpcharts.chart.line.animation.MorphChartAnimatorV2.ColorUtils = r2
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
            android.graphics.Path r1 = r6.IsEnabledMessageCompanion
            r1.reset()
            int r1 = r7.size()
            r2 = 0
        L34:
            if (r2 >= r1) goto La1
            int r3 = br.com.xp.xpcharts.chart.line.animation.MorphChartAnimatorV2.IsEnabledMessage
            int r3 = r3 + 79
            int r4 = r3 % 128
            br.com.xp.xpcharts.chart.line.animation.MorphChartAnimatorV2.ColorUtils = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L9a
            java.util.List<java.lang.Float> r3 = r6.ColorUtils
            if (r3 == 0) goto L68
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            int r3 = r3.size()
            if (r3 <= r2) goto L68
            int r3 = br.com.xp.xpcharts.chart.line.animation.MorphChartAnimatorV2.IsEnabledMessage
            int r3 = r3 + 105
            int r4 = r3 % 128
            br.com.xp.xpcharts.chart.line.animation.MorphChartAnimatorV2.ColorUtils = r4
            int r3 = r3 % 2
            java.util.List<java.lang.Float> r3 = r6.ColorUtils
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            java.lang.Object r3 = r3.get(r2)
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            goto L69
        L68:
            r3 = 0
        L69:
            java.lang.Object r4 = r8.get(r2)
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            float r4 = r4 - r3
            float r4 = r4 * r10
            float r4 = r4 + r3
            if (r2 != 0) goto L88
            android.graphics.Path r3 = r6.IsEnabledMessageCompanion
            java.lang.Object r5 = r7.get(r2)
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            r3.moveTo(r5, r4)
            goto L97
        L88:
            android.graphics.Path r3 = r6.IsEnabledMessageCompanion
            java.lang.Object r5 = r7.get(r2)
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            r3.lineTo(r5, r4)
        L97:
            int r2 = r2 + 1
            goto L34
        L9a:
            java.util.List<java.lang.Float> r6 = r6.ColorUtils
            r6 = 0
            r6.hashCode()
            throw r6
        La1:
            android.graphics.Path r6 = r6.IsEnabledMessageCompanion
            r9.setAnimationPath(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.line.animation.MorphChartAnimatorV2.IsEnabledMessageCompanion(br.com.xp.xpcharts.chart.line.animation.MorphChartAnimatorV2, java.util.List, java.util.List, br.com.xp.xpcharts.chart.line.LineChartViewV2, android.animation.ValueAnimator):void");
    }

    @Override // br.com.xp.xpcharts.chart.line.animation.LineChartAnimatorV2
    public final Animator IsEnabledMessage(final LineChartViewV2 p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            List<Float> listICustomTabsServiceStub = p0.ICustomTabsServiceStub();
            p0.IEngagementSignalsCallback_Parcel();
            listICustomTabsServiceStub.isEmpty();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        final List<Float> listICustomTabsServiceStub2 = p0.ICustomTabsServiceStub();
        final List<Float> listIEngagementSignalsCallback_Parcel = p0.IEngagementSignalsCallback_Parcel();
        if (!(!listICustomTabsServiceStub2.isEmpty()) || listIEngagementSignalsCallback_Parcel.isEmpty()) {
            return null;
        }
        this.IsEnabledMessage.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: br.com.xp.xpcharts.chart.line.animation.MorphChartAnimatorV2$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int ToggleMessageCompanion = 1;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 43;
                ToggleMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                MorphChartAnimatorV2.$r8$lambda$zHTGUUusTlAXDu8g6ai4j940AsY(this.ColorUtilsCompanion, listICustomTabsServiceStub2, listIEngagementSignalsCallback_Parcel, p0, valueAnimator);
                int i6 = ToggleMessageCompanion + 59;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    throw null;
                }
            }
        });
        this.IsEnabledMessage.addListener(new AnimatorListenerAdapter() { // from class: br.com.xp.xpcharts.chart.line.animation.MorphChartAnimatorV2$getAnimation$2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator p02) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 89;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    Intrinsics.checkNotNullParameter(p02, "");
                    MorphChartAnimatorV2.access$setOldYPoints$p(this.FlutterError, listIEngagementSignalsCallback_Parcel);
                } else {
                    Intrinsics.checkNotNullParameter(p02, "");
                    MorphChartAnimatorV2.access$setOldYPoints$p(this.FlutterError, listIEngagementSignalsCallback_Parcel);
                    throw null;
                }
            }
        });
        ValueAnimator valueAnimator = this.IsEnabledMessage;
        int i3 = ColorUtils + 99;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return valueAnimator;
    }

    @Override // android.animation.Animator
    public final long getStartDelay() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        long startDelay = this.IsEnabledMessage.getStartDelay();
        int i4 = IsEnabledMessage + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return startDelay;
        }
        throw null;
    }

    @Override // android.animation.Animator
    public final void setStartDelay(long p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.setStartDelay(p0);
            int i3 = 91 / 0;
        } else {
            this.IsEnabledMessage.setStartDelay(p0);
        }
        int i4 = IsEnabledMessage + 113;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 81 / 0;
        }
    }

    @Override // android.animation.Animator
    public final Animator setDuration(long p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        ValueAnimator valueAnimator = this.IsEnabledMessage;
        int i5 = i3 + 123;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return valueAnimator;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.animation.Animator
    public final long getDuration() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.getDuration();
            throw null;
        }
        long duration = this.IsEnabledMessage.getDuration();
        int i3 = ColorUtils + 17;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return duration;
    }

    @Override // android.animation.Animator
    public final void setInterpolator(TimeInterpolator p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.setInterpolator(p0);
        } else {
            this.IsEnabledMessage.setInterpolator(p0);
            throw null;
        }
    }

    @Override // android.animation.Animator
    public final boolean isRunning() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessage.isRunning();
        }
        this.IsEnabledMessage.isRunning();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$zHTGUUusTlAXDu8g6ai4j940AsY(MorphChartAnimatorV2 morphChartAnimatorV2, List list, List list2, LineChartViewV2 lineChartViewV2, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(morphChartAnimatorV2, list, list2, lineChartViewV2, valueAnimator);
        if (i3 != 0) {
            int i4 = 24 / 0;
        }
    }
}

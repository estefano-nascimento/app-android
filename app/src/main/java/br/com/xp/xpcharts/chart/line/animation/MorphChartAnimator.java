package br.com.xp.xpcharts.chart.line.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Path;
import br.com.xp.xpcharts.chart.line.LineChartView;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Use MorphChartAnimatorV2")
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u000bJ\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0014\u0010\u0007\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010!"}, d2 = {"Lbr/com/xp/xpcharts/chart/line/animation/MorphChartAnimator;", "Landroid/animation/Animator;", "Lbr/com/xp/xpcharts/chart/line/animation/LineChartAnimator;", "<init>", "()V", "Lbr/com/xp/xpcharts/chart/line/LineChartView;", "p0", "IsEnabledMessage", "(Lbr/com/xp/xpcharts/chart/line/LineChartView;)Landroid/animation/Animator;", "", "getStartDelay", "()J", "", "setStartDelay", "(J)V", "setDuration", "(J)Landroid/animation/Animator;", "getDuration", "Landroid/animation/TimeInterpolator;", "setInterpolator", "(Landroid/animation/TimeInterpolator;)V", "", "isRunning", "()Z", "Landroid/animation/ValueAnimator;", "ColorUtils", "Landroid/animation/ValueAnimator;", "FlutterError", "", "", "Ljava/util/List;", "IsEnabledMessageCompanion", "Landroid/graphics/Path;", "Landroid/graphics/Path;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MorphChartAnimator extends Animator implements LineChartAnimator {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ValueAnimator FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Path IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private List<Float> IsEnabledMessageCompanion;

    public static final /* synthetic */ void access$setOldYPoints$p(MorphChartAnimator morphChartAnimator, List list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 125;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        morphChartAnimator.IsEnabledMessageCompanion = list;
        int i5 = i2 + 83;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public MorphChartAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "");
        this.FlutterError = valueAnimatorOfFloat;
        this.IsEnabledMessage = new Path();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void ColorUtilsCompanion(br.com.xp.xpcharts.chart.line.animation.MorphChartAnimator r6, java.util.List r7, java.util.List r8, br.com.xp.xpcharts.chart.line.LineChartView r9, android.animation.ValueAnimator r10) {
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
            android.graphics.Path r1 = r6.IsEnabledMessage
            r1.reset()
            int r1 = r7.size()
            r2 = 0
        L2b:
            if (r2 >= r1) goto L93
            java.util.List<java.lang.Float> r3 = r6.IsEnabledMessageCompanion
            if (r3 == 0) goto L4a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            int r3 = r3.size()
            if (r3 <= r2) goto L4a
            java.util.List<java.lang.Float> r3 = r6.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            java.lang.Object r3 = r3.get(r2)
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            goto L4b
        L4a:
            r3 = 0
        L4b:
            java.lang.Object r4 = r8.get(r2)
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            float r4 = r4 - r3
            float r4 = r4 * r10
            float r4 = r4 + r3
            if (r2 != 0) goto L6a
            android.graphics.Path r3 = r6.IsEnabledMessage
            java.lang.Object r5 = r7.get(r2)
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            r3.moveTo(r5, r4)
            goto L87
        L6a:
            android.graphics.Path r3 = r6.IsEnabledMessage
            java.lang.Object r5 = r7.get(r2)
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            r3.lineTo(r5, r4)
            int r3 = br.com.xp.xpcharts.chart.line.animation.MorphChartAnimator.ColorUtilsCompanion
            int r3 = r3 + 93
            int r4 = r3 % 128
            br.com.xp.xpcharts.chart.line.animation.MorphChartAnimator.IsEnabledMessageCompanion = r4
            int r3 = r3 % 2
            if (r3 == 0) goto L87
            r3 = 5
            int r3 = r3 / r3
        L87:
            int r2 = r2 + 1
            int r3 = br.com.xp.xpcharts.chart.line.animation.MorphChartAnimator.ColorUtilsCompanion
            int r3 = r3 + 33
            int r4 = r3 % 128
            br.com.xp.xpcharts.chart.line.animation.MorphChartAnimator.IsEnabledMessageCompanion = r4
            int r3 = r3 % r0
            goto L2b
        L93:
            android.graphics.Path r6 = r6.IsEnabledMessage
            r9.setAnimationPath(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.line.animation.MorphChartAnimator.ColorUtilsCompanion(br.com.xp.xpcharts.chart.line.animation.MorphChartAnimator, java.util.List, java.util.List, br.com.xp.xpcharts.chart.line.LineChartView, android.animation.ValueAnimator):void");
    }

    @Override // br.com.xp.xpcharts.chart.line.animation.LineChartAnimator
    public final Animator IsEnabledMessage(final LineChartView p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final List<Float> listICustomTabsCallbackStub = p0.ICustomTabsCallbackStub();
        final List<Float> listICustomTabsServiceDefault = p0.ICustomTabsServiceDefault();
        if (!listICustomTabsCallbackStub.isEmpty()) {
            int i2 = IsEnabledMessageCompanion + 5;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (!listICustomTabsServiceDefault.isEmpty()) {
                this.FlutterError.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: br.com.xp.xpcharts.chart.line.animation.MorphChartAnimator$$ExternalSyntheticLambda0
                    private static int FlutterError = 0;
                    private static int WakelockPlusApi = 1;

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        int i4 = 2 % 2;
                        int i5 = WakelockPlusApi + 39;
                        FlutterError = i5 % 128;
                        if (i5 % 2 != 0) {
                            MorphChartAnimator.$r8$lambda$AmJdc4ifAdL5bxWhclPbVVVY2QM(this.ColorUtilsCompanion, listICustomTabsCallbackStub, listICustomTabsServiceDefault, p0, valueAnimator);
                            Object obj = null;
                            obj.hashCode();
                            throw null;
                        }
                        MorphChartAnimator.$r8$lambda$AmJdc4ifAdL5bxWhclPbVVVY2QM(this.ColorUtilsCompanion, listICustomTabsCallbackStub, listICustomTabsServiceDefault, p0, valueAnimator);
                        int i6 = FlutterError + 5;
                        WakelockPlusApi = i6 % 128;
                        if (i6 % 2 == 0) {
                            int i7 = 65 / 0;
                        }
                    }
                });
                this.FlutterError.addListener(new AnimatorListenerAdapter() { // from class: br.com.xp.xpcharts.chart.line.animation.MorphChartAnimator$getAnimation$2
                    private static int ColorUtils = 0;
                    private static int FlutterError = 1;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator p02) {
                        int i4 = 2 % 2;
                        int i5 = ColorUtils + 3;
                        FlutterError = i5 % 128;
                        if (i5 % 2 != 0) {
                            Intrinsics.checkNotNullParameter(p02, "");
                            MorphChartAnimator.access$setOldYPoints$p(this.ColorUtilsCompanion, listICustomTabsServiceDefault);
                        } else {
                            Intrinsics.checkNotNullParameter(p02, "");
                            MorphChartAnimator.access$setOldYPoints$p(this.ColorUtilsCompanion, listICustomTabsServiceDefault);
                            Object obj = null;
                            obj.hashCode();
                            throw null;
                        }
                    }
                });
                return this.FlutterError;
            }
        }
        int i4 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // android.animation.Animator
    public final long getStartDelay() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        long startDelay = this.FlutterError.getStartDelay();
        int i4 = ColorUtilsCompanion + 21;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 72 / 0;
        }
        return startDelay;
    }

    @Override // android.animation.Animator
    public final void setStartDelay(long p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.setStartDelay(p0);
        int i4 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 1 / 0;
        }
    }

    @Override // android.animation.Animator
    public final Animator setDuration(long p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            ValueAnimator valueAnimator = this.FlutterError;
            obj.hashCode();
            throw null;
        }
        ValueAnimator valueAnimator2 = this.FlutterError;
        int i4 = i2 + 77;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return valueAnimator2;
        }
        obj.hashCode();
        throw null;
    }

    @Override // android.animation.Animator
    public final long getDuration() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        long duration = this.FlutterError.getDuration();
        int i4 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i4 % 128;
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
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.setInterpolator(p0);
        int i4 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.animation.Animator
    public final boolean isRunning() {
        boolean zIsRunning;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            zIsRunning = this.FlutterError.isRunning();
            int i3 = 82 / 0;
        } else {
            zIsRunning = this.FlutterError.isRunning();
        }
        int i4 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zIsRunning;
    }

    public static /* synthetic */ void $r8$lambda$AmJdc4ifAdL5bxWhclPbVVVY2QM(MorphChartAnimator morphChartAnimator, List list, List list2, LineChartView lineChartView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(morphChartAnimator, list, list2, lineChartView, valueAnimator);
        if (i3 != 0) {
            int i4 = 34 / 0;
        }
    }
}

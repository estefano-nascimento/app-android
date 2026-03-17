package br.com.xpinc.stock.widget.xpviewcomponents.chart.line;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Path;
import br.com.xpinc.financecomponenents.comingsoon.analytics.ComingSoonAnalytics$$ExternalSyntheticLambda0;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.animation.ChartAnimator;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u000bJ\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0019\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010!"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/line/MorphChartAnimator;", "Landroid/animation/Animator;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/animation/ChartAnimator;", "<init>", "()V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/line/LineChartView;", "p0", "FlutterError", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/line/LineChartView;)Landroid/animation/Animator;", "", "getStartDelay", "()J", "", "setStartDelay", "(J)V", "setDuration", "(J)Landroid/animation/Animator;", "getDuration", "Landroid/animation/TimeInterpolator;", "setInterpolator", "(Landroid/animation/TimeInterpolator;)V", "", "isRunning", "()Z", "Landroid/animation/ValueAnimator;", "IsEnabledMessageCompanion", "Landroid/animation/ValueAnimator;", "ColorUtilsCompanion", "", "", "IsEnabledMessage", "Ljava/util/List;", "Landroid/graphics/Path;", "Landroid/graphics/Path;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MorphChartAnimator extends Animator implements ChartAnimator {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Path IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private List<Float> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ValueAnimator ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i4;
        int i8 = (~(i7 | i2)) | i5;
        int i9 = (~(i7 | (~i2))) | (~((~i5) | i7)) | (~(i5 | i4 | i2));
        int i10 = ~(i2 | i5);
        int i11 = i5 + i4 + i6 + ((-813770285) * i3) + (135932771 * i);
        int i12 = i11 * i11;
        int i13 = (526900465 * i5) + 74317824 + ((-1745228167) * i4) + ((-249289968) * i8) + (2022838664 * i9) + ((-2022838664) * i10) + (277610496 * i6) + (1331953664 * i3) + ((-366739456) * i) + ((-1308753920) * i12);
        int i14 = (i5 * 1149714451) + 247108311 + (i4 * 1149714091) + (i8 * (-720)) + (i9 * SpaySdk.ERROR_SPAY_APP_INTEGRITY_CHECK_FAIL) + (i10 * SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS) + (i6 * 1149713731) + (i3 * 1918847289) + (i * (-2006650391)) + (i12 * 460980224);
        return i13 + ((i14 * i14) * (-1418592256)) != 1 ? IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
    }

    public MorphChartAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "");
        this.ColorUtilsCompanion = valueAnimatorOfFloat;
        this.IsEnabledMessageCompanion = new Path();
    }

    public static final /* synthetic */ void FlutterError(MorphChartAnimator morphChartAnimator, List list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        morphChartAnimator.FlutterError = list;
        int i5 = i3 + 115;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 84 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void ColorUtils(br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator r7, java.util.List r8, java.util.List r9, br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView r10, android.animation.ValueAnimator r11) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r1)
            java.lang.Object r11 = r11.getAnimatedValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11, r1)
            java.lang.Float r11 = (java.lang.Float) r11
            float r11 = r11.floatValue()
            android.graphics.Path r1 = r7.IsEnabledMessageCompanion
            r1.reset()
            int r1 = r8.size()
            r2 = 0
            r3 = r2
        L2c:
            if (r3 >= r1) goto L9f
            int r4 = br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator.ColorUtils
            int r5 = r4 + 15
            int r6 = r5 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator.FlutterError = r6
            int r5 = r5 % r0
            java.util.List<java.lang.Float> r5 = r7.FlutterError
            if (r5 == 0) goto L64
            int r4 = r4 + 85
            int r6 = r4 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator.FlutterError = r6
            int r4 = r4 % r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r4 = r5.size()
            if (r4 <= r3) goto L64
            int r4 = br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator.FlutterError
            int r4 = r4 + 17
            int r5 = r4 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator.ColorUtils = r5
            int r4 = r4 % r0
            java.util.List<java.lang.Float> r4 = r7.FlutterError
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            java.lang.Object r4 = r4.get(r3)
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            goto L6e
        L64:
            int r4 = br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator.ColorUtils
            int r4 = r4 + 43
            int r5 = r4 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator.FlutterError = r5
            int r4 = r4 % r0
            r4 = 0
        L6e:
            java.lang.Object r5 = r9.get(r3)
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            float r5 = r5 - r4
            float r5 = r5 * r11
            float r5 = r5 + r4
            if (r3 != 0) goto L8d
            android.graphics.Path r4 = r7.IsEnabledMessageCompanion
            java.lang.Object r6 = r8.get(r3)
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            r4.moveTo(r6, r5)
            goto L9c
        L8d:
            android.graphics.Path r4 = r7.IsEnabledMessageCompanion
            java.lang.Object r6 = r8.get(r3)
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            r4.lineTo(r6, r5)
        L9c:
            int r3 = r3 + 1
            goto L2c
        L9f:
            android.graphics.Path r7 = r7.IsEnabledMessageCompanion
            r10.setAnimationPath(r7)
            int r7 = br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator.FlutterError
            int r7 = r7 + 125
            int r8 = r7 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator.ColorUtils = r8
            int r7 = r7 % r0
            if (r7 == 0) goto Lb2
            r7 = 97
            int r7 = r7 / r2
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator.ColorUtils(br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator, java.util.List, java.util.List, br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView, android.animation.ValueAnimator):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x005e, code lost:
    
        if (r4.isEmpty() == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0060, code lost:
    
        r1.ColorUtilsCompanion.addUpdateListener(new br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator$$ExternalSyntheticLambda0(r1, r2, r4, r12));
        r1.ColorUtilsCompanion.addListener(new br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator$getAnimation$2(r1, r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x007a, code lost:
    
        return r1.ColorUtilsCompanion;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0057, code lost:
    
        if (r4.isEmpty() == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessageCompanion(java.lang.Object[] r12) {
        /*
            r0 = 0
            r1 = r12[r0]
            br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator r1 = (br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator) r1
            r2 = 1
            r12 = r12[r2]
            br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView r12 = (br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView) r12
            r3 = 2
            int r4 = r3 % r3
            int r4 = br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator.ColorUtils
            int r4 = r4 + 89
            int r5 = r4 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator.FlutterError = r5
            int r4 = r4 % r3
            java.lang.String r4 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r4)
            java.lang.Object[] r11 = new java.lang.Object[r2]
            r11[r0] = r12
            int r5 = okhttp3.internal.ws.WebSocketReader.ColorUtils()
            int r10 = okhttp3.internal.ws.WebSocketReader.ColorUtils()
            int r7 = okhttp3.internal.ws.WebSocketReader.ColorUtils()
            int r8 = okhttp3.internal.ws.WebSocketReader.ColorUtils()
            r9 = 2092646848(0x7cbb41c0, float:7.7783446E36)
            r6 = -2092646845(0xffffffff8344be43, float:-5.7817633E-37)
            java.lang.Object r2 = br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.FlutterError(r5, r6, r7, r8, r9, r10, r11)
            java.util.List r2 = (java.util.List) r2
            java.util.List r4 = r12.ICustomTabsService_Parcel()
            boolean r5 = r2.isEmpty()
            if (r5 != 0) goto L7b
            int r5 = br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator.ColorUtils
            int r5 = r5 + 65
            int r6 = r5 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator.FlutterError = r6
            int r5 = r5 % r3
            if (r5 != 0) goto L5a
            boolean r5 = r4.isEmpty()
            r6 = 50
            int r6 = r6 / r0
            if (r5 != 0) goto L7b
            goto L60
        L5a:
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L7b
        L60:
            android.animation.ValueAnimator r0 = r1.ColorUtilsCompanion
            br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator$$ExternalSyntheticLambda0 r3 = new br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator$$ExternalSyntheticLambda0
            r3.<init>()
            r0.addUpdateListener(r3)
            android.animation.ValueAnimator r12 = r1.ColorUtilsCompanion
            br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator$getAnimation$2 r0 = new br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator$getAnimation$2
            r0.<init>()
            android.animation.Animator$AnimatorListener r0 = (android.animation.Animator.AnimatorListener) r0
            r12.addListener(r0)
            android.animation.ValueAnimator r12 = r1.ColorUtilsCompanion
            android.animation.Animator r12 = (android.animation.Animator) r12
            return r12
        L7b:
            int r12 = br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator.FlutterError
            int r12 = r12 + 51
            int r0 = r12 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator.ColorUtils = r0
            int r12 = r12 % r3
            r0 = 0
            if (r12 != 0) goto L88
            return r0
        L88:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.chart.line.MorphChartAnimator.IsEnabledMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        MorphChartAnimator morphChartAnimator = (MorphChartAnimator) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return Long.valueOf(morphChartAnimator.ColorUtilsCompanion.getStartDelay());
        }
        morphChartAnimator.ColorUtilsCompanion.getStartDelay();
        throw null;
    }

    @Override // android.animation.Animator
    public final void setStartDelay(long p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.setStartDelay(p0);
        int i4 = ColorUtils + 105;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 84 / 0;
        }
    }

    @Override // android.animation.Animator
    public final Animator setDuration(long p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        ValueAnimator valueAnimator = this.ColorUtilsCompanion;
        int i5 = i3 + 13;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return valueAnimator;
    }

    @Override // android.animation.Animator
    public final long getDuration() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion.getDuration();
        }
        this.ColorUtilsCompanion.getDuration();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.animation.Animator
    public final void setInterpolator(TimeInterpolator p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.setInterpolator(p0);
        int i4 = FlutterError + 107;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // android.animation.Animator
    public final boolean isRunning() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsRunning = this.ColorUtilsCompanion.isRunning();
        int i4 = ColorUtils + 103;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return zIsRunning;
        }
        throw null;
    }

    @Override // android.animation.Animator
    public final long getStartDelay() {
        Object[] objArr = {this};
        return ((Long) IsEnabledMessage(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -1843585521, 1843585522, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), objArr)).longValue();
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.animation.ChartAnimator
    public final Animator FlutterError(LineChartView p0) {
        Object[] objArr = {this, p0};
        return (Animator) IsEnabledMessage(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1703767318, -1703767318, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), objArr);
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(MorphChartAnimator morphChartAnimator, List list, List list2, LineChartView lineChartView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(morphChartAnimator, list, list2, lineChartView, valueAnimator);
        int i4 = FlutterError + 75;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}

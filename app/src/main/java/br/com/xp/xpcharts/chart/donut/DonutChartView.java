package br.com.xp.xpcharts.chart.donut;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.PathEffect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import br.com.xp.xpcharts.chart.R;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderItemDialogInfoUIModel;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\u0014\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0001sB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ)\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\f\u0010\u0013J#\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0003\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010#\u001a\u00020\u000b2\u0016\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u00150 j\b\u0012\u0004\u0012\u00020\u0015`!¢\u0006\u0004\b#\u0010$J\u0017\u0010\u000e\u001a\u00020&2\u0006\u0010\u0003\u001a\u00020%H\u0002¢\u0006\u0004\b\u000e\u0010'J\u0017\u0010\u0014\u001a\u00020)2\u0006\u0010\u0003\u001a\u00020(H\u0002¢\u0006\u0004\b\u0014\u0010*J#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00150+2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00150+H\u0002¢\u0006\u0004\b\u000e\u0010,J#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00150+2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00150+H\u0002¢\u0006\u0004\b\f\u0010,J\u001f\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0016*\u00020\u0015H\u0002¢\u0006\u0004\b\u0014\u0010\u0019R\u0016\u0010\f\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010.R\u0016\u0010\u000e\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u0010\u0018\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u00101R\u0016\u0010\u0014\u001a\u0004\u0018\u0001028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00150 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u00105R\u0016\u00107\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u00106R\u0016\u00103\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u00106R\u0018\u00100\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010>R\u001b\u0010B\u001a\u00020)8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b\u0014\u0010AR\u001b\u0010;\u001a\u00020)8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b=\u0010@\u001a\u0004\b\u000e\u0010AR*\u0010D\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u00178\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR*\u0010J\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u00178\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bJ\u0010E\u001a\u0004\bK\u0010G\"\u0004\bL\u0010IR*\u0010M\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bM\u00106\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR*\u0010R\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bR\u00106\u001a\u0004\bS\u0010O\"\u0004\bT\u0010QR*\u0010U\u001a\u00020(2\u0006\u0010C\u001a\u00020(8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR*\u0010[\u001a\u00020%2\u0006\u0010C\u001a\u00020%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R*\u0010a\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u00178\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\ba\u0010E\u001a\u0004\bb\u0010G\"\u0004\bc\u0010IR*\u0010d\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u00178\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bd\u0010E\u001a\u0004\be\u0010G\"\u0004\bf\u0010IR\"\u0010h\u001a\u00020g8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR*\u0010n\u001a\u00020/2\u0006\u0010C\u001a\u00020/8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bn\u00101\u001a\u0004\bo\u0010p\"\u0004\bq\u0010r"}, d2 = {"Lbr/com/xp/xpcharts/chart/donut/DonutChartView;", "Landroid/view/View;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "FlutterError", "()V", "IsEnabledMessageCompanion", "(Landroid/util/AttributeSet;II)V", "IsEnabledMessage", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", "ColorUtils", "Lbr/com/xp/xpcharts/chart/donut/DonutChartItem;", "Lkotlin/Pair;", "", "ColorUtilsCompanion", "(Lbr/com/xp/xpcharts/chart/donut/DonutChartItem;)Lkotlin/Pair;", "onMeasure", "(II)V", "Landroid/view/MotionEvent;", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", FirebaseAnalytics.Param.ITEMS, "setAdapter", "(Ljava/util/ArrayList;)V", "Lbr/com/xp/xpcharts/chart/donut/DonutLineCap;", "Landroid/graphics/Paint$Cap;", "(Lbr/com/xp/xpcharts/chart/donut/DonutLineCap;)Landroid/graphics/Paint$Cap;", "Lbr/com/xp/xpcharts/chart/donut/DonutBaseLineStyle;", "Landroid/graphics/PathEffect;", "(Lbr/com/xp/xpcharts/chart/donut/DonutBaseLineStyle;)Landroid/graphics/PathEffect;", "", "(Ljava/util/List;)Ljava/util/List;", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "Landroid/graphics/Paint;", "WakelockPlusApi", "Landroid/graphics/Paint;", "Lbr/com/xp/xpcharts/chart/donut/DonutChartView$OnSegmentSelectedListener;", "ToggleMessage", "Lbr/com/xp/xpcharts/chart/donut/DonutChartView$OnSegmentSelectedListener;", "Ljava/util/ArrayList;", "I", "Messages_gKt", "WakelockPlusApiCompanioncodec2", "Lbr/com/xp/xpcharts/chart/donut/DonutChartItem;", "Landroid/graphics/Paint$Style;", "WakelockPlusApiCodec", "Landroid/graphics/Paint$Style;", "ToggleMessageCompanion", "Landroid/graphics/PathEffect;", "WakelockPlusApiCompanion", "Lkotlin/Lazy;", "()Landroid/graphics/PathEffect;", "ArtificialStackFrames", "value", "baseLineWidth", CoreConstants.Wrapper.Type.FLUTTER, "getBaseLineWidth", "()F", "setBaseLineWidth", "(F)V", "lineWidth", "getLineWidth", "setLineWidth", "baseLineColor", "getBaseLineColor", "()I", "setBaseLineColor", "(I)V", "chartBackgroundColor", "getChartBackgroundColor", "setChartBackgroundColor", "baseLineStyle", "Lbr/com/xp/xpcharts/chart/donut/DonutBaseLineStyle;", "getBaseLineStyle", "()Lbr/com/xp/xpcharts/chart/donut/DonutBaseLineStyle;", "setBaseLineStyle", "(Lbr/com/xp/xpcharts/chart/donut/DonutBaseLineStyle;)V", "lineCap", "Lbr/com/xp/xpcharts/chart/donut/DonutLineCap;", "getLineCap", "()Lbr/com/xp/xpcharts/chart/donut/DonutLineCap;", "setLineCap", "(Lbr/com/xp/xpcharts/chart/donut/DonutLineCap;)V", "axisOffset", "getAxisOffset", "setAxisOffset", "padding", "getPadding", "setPadding", "", "dashPattern", "[F", "getDashPattern", "()[F", "setDashPattern", "([F)V", "segmentPaint", "getSegmentPaint", "()Landroid/graphics/Paint;", "setSegmentPaint", "(Landroid/graphics/Paint;)V", "OnSegmentSelectedListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DonutChartView extends View {
    private static int ArtificialStackFrames = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Paint ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private RectF FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ArrayList<DonutChartItem> IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private PathEffect WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final OnSegmentSelectedListener ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private Paint IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private Paint.Style ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Lazy ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private DonutChartItem WakelockPlusApi;
    private float axisOffset;
    private int baseLineColor;
    private DonutBaseLineStyle baseLineStyle;
    private float baseLineWidth;
    private int chartBackgroundColor;
    private float[] dashPattern;
    private DonutLineCap lineCap;
    private float lineWidth;
    private float padding;
    private Paint segmentPaint;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\bf\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xp/xpcharts/chart/donut/DonutChartView$OnSegmentSelectedListener;", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnSegmentSelectedListener {
    }

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i3;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = ~(i4 | i5);
        int i11 = i9 | i10;
        int i12 = ~i4;
        int i13 = i9 | (~(i12 | i3)) | i10;
        int i14 = (~(i5 | i4 | i3)) | (~(i7 | i12 | i8));
        int i15 = i4 + i3 + i + (1322235619 * i2) + (440487356 * i6);
        int i16 = i15 * i15;
        int i17 = (((-1102165783) * i4) - 2100690944) + ((-281430247) * i3) + ((-820735536) * i11) + (i13 * 410367768) + (410367768 * i14) + ((-691798016) * i) + ((-942931968) * i2) + ((-1410334720) * i6) + (1251606528 * i16);
        int i18 = (i4 * 157034417) + 1376579869 + (i3 * 157036385) + (i11 * (-1968)) + (i13 * 984) + (i14 * 984) + (i * 157035401) + (i2 * (-982187909)) + (i6 * (-1869533796)) + (i16 * (-899022848));
        int i19 = i17 + (i18 * i18 * (-511311872));
        return i19 != 1 ? i19 != 2 ? IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DonutChartView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 19;
            ArtificialStackFrames = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 11 / 0;
            }
            attributeSet = null;
        }
        i = (i3 & 4) != 0 ? R.attr.WakelockPlusApiCodec : i;
        if ((i3 & 8) != 0) {
            int i6 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 19;
            ArtificialStackFrames = i6 % 128;
            int i7 = i6 % 2;
            i2 = R.style.FlutterError;
            int i8 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 45;
            ArtificialStackFrames = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private DonutChartView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = new Paint(1);
        this.IsEnabledMessage = new ArrayList<>();
        this.ToggleMessageCompanion = Paint.Style.STROKE;
        this.ArtificialStackFrames = LazyKt.lazy(new Function0() { // from class: br.com.xp.xpcharts.chart.donut.DonutChartView$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 49;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                CornerPathEffect cornerPathEffect$r8$lambda$N2Ph08ODkHwzFiV4yT1Efd7TKA4 = DonutChartView.$r8$lambda$N2Ph08ODkHwzFiV4yT1Efd7TKA4();
                int i6 = IsEnabledMessageCompanion + 33;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return cornerPathEffect$r8$lambda$N2Ph08ODkHwzFiV4yT1Efd7TKA4;
            }
        });
        this.WakelockPlusApiCodec = LazyKt.lazy(new Function0() { // from class: br.com.xp.xpcharts.chart.donut.DonutChartView$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 51;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                DashPathEffect dashPathEffectM450$r8$lambda$klZjhX2RJPF59hV3ERKXUfiQOg = DonutChartView.m450$r8$lambda$klZjhX2RJPF59hV3ERKXUfiQOg(this.IsEnabledMessage);
                int i6 = IsEnabledMessageCompanion + 117;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    return dashPathEffectM450$r8$lambda$klZjhX2RJPF59hV3ERKXUfiQOg;
                }
                throw null;
            }
        });
        this.baseLineStyle = DonutBaseLineStyle.IsEnabledMessage;
        this.lineCap = DonutLineCap.FlutterError;
        this.dashPattern = new float[]{100.0f, 20.0f};
        this.segmentPaint = new Paint(1);
        IsEnabledMessageCompanion(attributeSet, i, i2);
        ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 115257766, -115257764, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), new Object[]{this}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
    }

    private final PathEffect ColorUtils() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return (PathEffect) this.ArtificialStackFrames.getValue();
        }
        int i3 = 68 / 0;
        return (PathEffect) this.ArtificialStackFrames.getValue();
    }

    private static final CornerPathEffect ColorUtilsCompanion() {
        int i = 2 % 2;
        CornerPathEffect cornerPathEffect = new CornerPathEffect(0.0f);
        int i2 = ArtificialStackFrames + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        return cornerPathEffect;
    }

    private final PathEffect IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        PathEffect pathEffect = (PathEffect) this.WakelockPlusApiCodec.getValue();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 37;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 == 0) {
            return pathEffect;
        }
        obj.hashCode();
        throw null;
    }

    private static final DashPathEffect IsEnabledMessageCompanion(DonutChartView donutChartView) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(donutChartView, "");
        DashPathEffect dashPathEffect = new DashPathEffect(donutChartView.dashPattern, 10.0f);
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 9;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return dashPathEffect;
    }

    public final void setBaseLineWidth(float f) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            this.baseLineWidth = f;
            IsEnabledMessage();
            int i3 = 83 / 0;
        } else {
            this.baseLineWidth = f;
            IsEnabledMessage();
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 75;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setLineWidth(float f) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 91;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            this.lineWidth = f;
            IsEnabledMessage();
        } else {
            this.lineWidth = f;
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setBaseLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = ArtificialStackFrames + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        this.baseLineColor = i;
        IsEnabledMessage();
        int i5 = ArtificialStackFrames + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setChartBackgroundColor(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 67;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        this.chartBackgroundColor = i;
        IsEnabledMessage();
        int i5 = ArtificialStackFrames + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setBaseLineStyle(DonutBaseLineStyle donutBaseLineStyle) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(donutBaseLineStyle, "");
            this.baseLineStyle = donutBaseLineStyle;
            IsEnabledMessage();
        } else {
            Intrinsics.checkNotNullParameter(donutBaseLineStyle, "");
            this.baseLineStyle = donutBaseLineStyle;
            IsEnabledMessage();
            int i3 = 13 / 0;
        }
    }

    public final void setLineCap(DonutLineCap donutLineCap) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 57;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(donutLineCap, "");
            this.lineCap = donutLineCap;
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(donutLineCap, "");
        this.lineCap = donutLineCap;
        IsEnabledMessage();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 15;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 11 / 0;
        }
    }

    public final void setAxisOffset(float f) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 31;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        this.axisOffset = f;
        ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 115257766, -115257764, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), new Object[]{this}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 111;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setPadding(float f) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        this.padding = f;
        IsEnabledMessage();
        int i4 = ArtificialStackFrames + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setSegmentPaint(Paint paint) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 53;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(paint, "");
        this.segmentPaint = paint;
        IsEnabledMessage();
        int i4 = ArtificialStackFrames + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        DonutChartView donutChartView = (DonutChartView) objArr[0];
        int i = 2 % 2;
        donutChartView.invalidate();
        donutChartView.requestLayout();
        donutChartView.ColorUtilsCompanion.reset();
        donutChartView.IsEnabledMessageCompanion = donutChartView.segmentPaint;
        donutChartView.ColorUtilsCompanion.setAntiAlias(true);
        Paint paint = donutChartView.IsEnabledMessageCompanion;
        Object obj = null;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            paint = null;
        }
        paint.setAntiAlias(true);
        Paint.Style style = donutChartView.ToggleMessageCompanion;
        Paint paint2 = donutChartView.IsEnabledMessageCompanion;
        if (paint2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            paint2 = null;
        }
        paint2.setStyle(style);
        donutChartView.ColorUtilsCompanion.setStyle(style);
        float f = donutChartView.lineWidth;
        Paint paint3 = donutChartView.IsEnabledMessageCompanion;
        if (paint3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            paint3 = null;
        }
        paint3.setStrokeWidth(f);
        donutChartView.ColorUtilsCompanion.setStrokeWidth(donutChartView.baseLineWidth);
        PathEffect pathEffect = donutChartView.WakelockPlusApiCompanion;
        donutChartView.ColorUtilsCompanion.setPathEffect(pathEffect);
        Paint paint4 = donutChartView.IsEnabledMessageCompanion;
        if (paint4 == null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 105;
            ArtificialStackFrames = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i5 = 16 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            paint4 = null;
        }
        paint4.setPathEffect(pathEffect);
        Paint paint5 = donutChartView.IsEnabledMessageCompanion;
        if (paint5 == null) {
            int i6 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 63;
            ArtificialStackFrames = i6 % 128;
            if (i6 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            paint5 = null;
        }
        paint5.setDither(true);
        donutChartView.ColorUtilsCompanion.setColor(donutChartView.baseLineColor);
        Paint paint6 = donutChartView.IsEnabledMessageCompanion;
        if (paint6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            paint6 = null;
        }
        paint6.setStrokeCap(IsEnabledMessageCompanion(donutChartView.lineCap));
        donutChartView.ColorUtilsCompanion.setPathEffect(donutChartView.ColorUtils(donutChartView.baseLineStyle));
        return null;
    }

    private final void IsEnabledMessageCompanion(AttributeSet p0, int p1, int p2) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(p0, R.styleable.MediaBrowserCompat, p1, p2);
        setAxisOffset(typedArrayObtainStyledAttributes.getFloat(R.styleable.MediaBrowserCompatConnectionCallback, 0.0f));
        setLineWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal, 10.0f));
        setBaseLineWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaBrowserCompatApi21Impl, 10.0f));
        setPadding(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21, 50.0f));
        setBaseLineColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaBrowserCompatItemCallback, -12303292));
        setChartBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaBrowserCompatCallbackHandler, 0));
        typedArrayObtainStyledAttributes.recycle();
        int i4 = ArtificialStackFrames + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 21;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        this.segmentPaint.reset();
        this.ColorUtilsCompanion.reset();
        ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 115257766, -115257764, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), new Object[]{this}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
        invalidate();
        int i4 = ArtificialStackFrames + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 31 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        DonutChartView donutChartView = (DonutChartView) objArr[0];
        Canvas canvas = (Canvas) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 53;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(canvas, "");
        super.onDraw(canvas);
        canvas.drawColor(donutChartView.chartBackgroundColor);
        donutChartView.ColorUtils(canvas);
        donutChartView.FlutterError(canvas);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private final void ColorUtils(Canvas p0) {
        RectF rectF;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 63;
        ArtificialStackFrames = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (p0 != null) {
            RectF rectF2 = this.FlutterError;
            if (rectF2 == null) {
                int i4 = i2 + 47;
                ArtificialStackFrames = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                if (i5 != 0) {
                    obj.hashCode();
                    throw null;
                }
                rectF = null;
            } else {
                rectF = rectF2;
            }
            p0.drawArc(rectF, 0.0f, 360.0f, false, this.ColorUtilsCompanion);
        }
    }

    private final void FlutterError(Canvas p0) {
        RectF rectF;
        Paint paint;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 105;
        ArtificialStackFrames = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.iterator();
            obj.hashCode();
            throw null;
        }
        int i3 = ArtificialStackFrames + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        for (DonutChartItem donutChartItem : this.IsEnabledMessage) {
            Paint paint2 = this.IsEnabledMessageCompanion;
            if (paint2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                paint2 = null;
            }
            paint2.setColor(donutChartItem.ColorUtils());
            Pair<Float, Float> pairColorUtilsCompanion = ColorUtilsCompanion(donutChartItem);
            if (p0 != null) {
                int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1;
                int i6 = i5 + 57;
                ArtificialStackFrames = i6 % 128;
                int i7 = i6 % 2;
                RectF rectF2 = this.FlutterError;
                if (rectF2 == null) {
                    int i8 = i5 + 113;
                    ArtificialStackFrames = i8 % 128;
                    int i9 = i8 % 2;
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    rectF = null;
                } else {
                    rectF = rectF2;
                }
                float fFloatValue = pairColorUtilsCompanion.getFirst().floatValue();
                float fFloatValue2 = pairColorUtilsCompanion.getSecond().floatValue();
                Paint paint3 = this.IsEnabledMessageCompanion;
                if (paint3 == null) {
                    int i10 = ArtificialStackFrames + 115;
                    WakelockPlusApiCompanionExternalSyntheticLambda1 = i10 % 128;
                    int i11 = i10 % 2;
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    if (i11 == 0) {
                        int i12 = 82 / 0;
                    }
                    paint = null;
                } else {
                    paint = paint3;
                }
                p0.drawArc(rectF, fFloatValue, fFloatValue2, false, paint);
            }
        }
    }

    private final Pair<Float, Float> ColorUtilsCompanion(DonutChartItem p0) {
        int i = 2 % 2;
        float fFlutterError = p0.FlutterError() / 100.0f;
        Pair<Float, Float> pair = new Pair<>(Float.valueOf((fFlutterError * 360.0f) - this.axisOffset), Float.valueOf((Math.abs(p0.IsEnabledMessageCompanion() - p0.FlutterError()) / 100.0f) * 360.0f));
        int i2 = ArtificialStackFrames + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return pair;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        DonutChartView donutChartView = (DonutChartView) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int iIntValue2 = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 123;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        super.onMeasure(iIntValue, iIntValue2);
        donutChartView.Messages_gKt = View.MeasureSpec.getSize(iIntValue);
        int size = View.MeasureSpec.getSize(iIntValue2);
        donutChartView.ToggleMessage = size;
        if (donutChartView.Messages_gKt > size) {
            donutChartView.Messages_gKt = size;
        }
        float f = donutChartView.Messages_gKt / 2;
        float f2 = f - donutChartView.padding;
        float f3 = f - f2;
        float f4 = f + f2;
        donutChartView.FlutterError = new RectF(f3, f3, f4, f4);
        int i4 = donutChartView.Messages_gKt;
        donutChartView.setMeasuredDimension(i4, i4);
        int i5 = ArtificialStackFrames + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 10 / 0;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.WakelockPlusApi != null) {
            int i2 = ArtificialStackFrames + 31;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            int i3 = i2 % 2;
        }
        invalidate();
        boolean zOnTouchEvent = super.onTouchEvent(p0);
        int i4 = ArtificialStackFrames + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return zOnTouchEvent;
    }

    public final void setAdapter(ArrayList<DonutChartItem> items) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(items, "");
        if (items.size() > 1) {
            List<DonutChartItem> listIsEnabledMessageCompanion = IsEnabledMessageCompanion(items);
            Intrinsics.checkNotNull(listIsEnabledMessageCompanion, "");
            this.IsEnabledMessage = (ArrayList) listIsEnabledMessageCompanion;
        } else {
            this.IsEnabledMessage = items;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 33;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
        }
        IsEnabledMessage();
        int i4 = ArtificialStackFrames + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static Paint.Cap IsEnabledMessageCompanion(DonutLineCap p0) {
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 29;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 == 0 ? (i = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()]) == 1 : (i = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()]) == 0) {
            return Paint.Cap.ROUND;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        Paint.Cap cap = Paint.Cap.BUTT;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 71;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return cap;
    }

    private final PathEffect ColorUtils(DonutBaseLineStyle p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        int i4 = WhenMappings.$EnumSwitchMapping$1[p0.ordinal()];
        if (i4 == 1) {
            return ColorUtils();
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 85;
        int i6 = i5 % 128;
        ArtificialStackFrames = i6;
        int i7 = i5 % 2;
        if (i4 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int i8 = i6 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i8 % 128;
        int i9 = i8 % 2;
        PathEffect pathEffectIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i10 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 103;
        ArtificialStackFrames = i10 % 128;
        int i11 = i10 % 2;
        return pathEffectIsEnabledMessageCompanion;
    }

    private final List<DonutChartItem> IsEnabledMessageCompanion(List<DonutChartItem> p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        int i4 = WhenMappings.$EnumSwitchMapping$0[this.lineCap.ordinal()];
        if (i4 == 1) {
            return FlutterError(p0);
        }
        int i5 = ArtificialStackFrames + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        if (i4 == 2) {
            return p0;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static List<DonutChartItem> FlutterError(List<DonutChartItem> p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        List<DonutChartItem> mutableList = CollectionsKt.toMutableList((Collection) CollectionsKt.reversed(p0));
        DonutChartItem donutChartItem = (DonutChartItem) CollectionsKt.first((List) p0);
        mutableList.remove(donutChartItem);
        Pair<DonutChartItem, DonutChartItem> pairColorUtils = ColorUtils(donutChartItem);
        DonutChartItem donutChartItemComponent1 = pairColorUtils.component1();
        DonutChartItem donutChartItemComponent2 = pairColorUtils.component2();
        mutableList.add(0, donutChartItemComponent1);
        mutableList.add(donutChartItemComponent2);
        int i4 = ArtificialStackFrames + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 17 / 0;
        }
        return mutableList;
    }

    private static Pair<DonutChartItem, DonutChartItem> ColorUtils(DonutChartItem donutChartItem) {
        int i = 2 % 2;
        float fIsEnabledMessageCompanion = donutChartItem.IsEnabledMessageCompanion() / 2.0f;
        Pair<DonutChartItem, DonutChartItem> pair = new Pair<>(new DonutChartItem(donutChartItem.ColorUtils(), donutChartItem.FlutterError(), fIsEnabledMessageCompanion), new DonutChartItem(donutChartItem.ColorUtils(), fIsEnabledMessageCompanion, donutChartItem.IsEnabledMessageCompanion()));
        int i2 = ArtificialStackFrames + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        return pair;
    }

    public final void setDashPattern(float[] fArr) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 31;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fArr, "");
        this.dashPattern = fArr;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 95;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.view.View
    protected final void onMeasure(int p0, int p1) {
        ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 1814690749, -1814690748, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), new Object[]{this, Integer.valueOf(p0), Integer.valueOf(p1)}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
    }

    @Override // android.view.View
    protected final void onDraw(Canvas p0) {
        ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 1120331881, -1120331881, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), new Object[]{this, p0}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
    }

    public final Paint getSegmentPaint() {
        Paint paint;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 73;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        if (i2 % 2 == 0) {
            paint = this.segmentPaint;
            int i4 = 25 / 0;
        } else {
            paint = this.segmentPaint;
        }
        int i5 = i3 + 25;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 == 0) {
            return paint;
        }
        throw null;
    }

    public final float getPadding() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 27;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        float f = this.padding;
        int i4 = i3 + 59;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 69 / 0;
        }
        return f;
    }

    public final float getLineWidth() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        float f = this.lineWidth;
        if (i3 != 0) {
            int i4 = 25 / 0;
        }
        return f;
    }

    public final DonutLineCap getLineCap() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 15;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        DonutLineCap donutLineCap = this.lineCap;
        int i4 = i2 + 97;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return donutLineCap;
    }

    public final float[] getDashPattern() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        float[] fArr = this.dashPattern;
        if (i3 == 0) {
            int i4 = 93 / 0;
        }
        return fArr;
    }

    public final int getChartBackgroundColor() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.chartBackgroundColor;
        if (i3 == 0) {
            int i5 = 81 / 0;
        }
        return i4;
    }

    public final float getBaseLineWidth() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        float f = this.baseLineWidth;
        int i5 = i2 + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final DonutBaseLineStyle getBaseLineStyle() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        DonutBaseLineStyle donutBaseLineStyle = this.baseLineStyle;
        int i4 = i2 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return donutBaseLineStyle;
        }
        throw null;
    }

    public final int getBaseLineColor() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.baseLineColor;
        int i6 = i2 + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 75 / 0;
        }
        return i5;
    }

    public final float getAxisOffset() {
        float f;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            f = this.axisOffset;
            int i4 = 35 / 0;
        } else {
            f = this.axisOffset;
        }
        int i5 = i2 + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 != 0) {
            return f;
        }
        throw null;
    }

    private final void FlutterError() {
        ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 115257766, -115257764, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), new Object[]{this}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DonutChartView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DonutChartView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DonutChartView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[DonutLineCap.values().length];
            try {
                iArr[DonutLineCap.FlutterError.ordinal()] = 1;
                int i = ColorUtilsCompanion + 13;
                IsEnabledMessageCompanion = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DonutLineCap.ColorUtils.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[DonutBaseLineStyle.values().length];
            try {
                iArr2[DonutBaseLineStyle.IsEnabledMessage.ordinal()] = 1;
                int i4 = IsEnabledMessageCompanion + 59;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 4 % 4;
                } else {
                    int i6 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[DonutBaseLineStyle.ColorUtilsCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$klZjhX2R-JPF59hV3ERKXUfiQOg, reason: not valid java name */
    public static /* synthetic */ DashPathEffect m450$r8$lambda$klZjhX2RJPF59hV3ERKXUfiQOg(DonutChartView donutChartView) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        DashPathEffect dashPathEffectIsEnabledMessageCompanion = IsEnabledMessageCompanion(donutChartView);
        if (i3 == 0) {
            int i4 = 63 / 0;
        }
        return dashPathEffectIsEnabledMessageCompanion;
    }

    public static /* synthetic */ CornerPathEffect $r8$lambda$N2Ph08ODkHwzFiV4yT1Efd7TKA4() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        CornerPathEffect cornerPathEffectColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 105;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return cornerPathEffectColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

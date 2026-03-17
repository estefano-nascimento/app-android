package br.com.xp.xpcharts.chart.bar.horizontal;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import br.com.xp.xpcharts.chart.R;
import br.com.xp.xpcharts.chart.scale.ScaleHelper;
import br.com.xp.xpcharts.chart.util.ContextExtKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 W2\u00020\u0001:\u0001WB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u0010J/\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u0016J\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u0010J\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u0010R*\u0010 \u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R*\u0010&\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R*\u0010)\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R*\u0010/\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010*\u001a\u0004\b0\u0010,\"\u0004\b1\u0010.R*\u00102\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010*\u001a\u0004\b3\u0010,\"\u0004\b4\u0010.R*\u00105\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010*\u001a\u0004\b6\u0010,\"\u0004\b7\u0010.R*\u00109\u001a\u0002082\u0006\u0010\u001f\u001a\u0002088\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0016\u0010\u000f\u001a\u00020?8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\r\u0010@R\u0016\u0010\u0011\u001a\u00020?8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u000f\u0010@R\u0016\u0010\r\u001a\u00020?8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0011\u0010@R\u0016\u0010\u001d\u001a\u00020?8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\bA\u0010@R\u0016\u0010\u001c\u001a\u00020?8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\bB\u0010@R\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010I\u001a\u00020G8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010HR\u0014\u0010B\u001a\u00020G8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010HR\u0014\u0010J\u001a\u00020G8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bF\u0010HR\u0016\u0010K\u001a\u00020G8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bK\u0010HR\u0016\u0010L\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bI\u0010!R\u0016\u0010A\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bJ\u0010!R.\u0010N\u001a\u0004\u0018\u00010M2\b\u0010\u001f\u001a\u0004\u0018\u00010M8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u0014\u0010V\u001a\u00020T8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bL\u0010U"}, d2 = {"Lbr/com/xp/xpcharts/chart/bar/horizontal/BarHorizontalChart;", "Landroid/view/View;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/content/res/TypedArray;", "", "ColorUtils", "(Landroid/content/res/TypedArray;Landroid/content/Context;)V", "IsEnabledMessageCompanion", "()V", "ColorUtilsCompanion", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", "onSizeChanged", "(IIII)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setPadding", "IsEnabledMessage", "FlutterError", "", "value", "barCornerRadius", CoreConstants.Wrapper.Type.FLUTTER, "getBarCornerRadius", "()F", "setBarCornerRadius", "(F)V", "barMinWidth", "getBarMinWidth", "setBarMinWidth", "barPositiveColor", "I", "getBarPositiveColor", "()I", "setBarPositiveColor", "(I)V", "barNegativeColor", "getBarNegativeColor", "setBarNegativeColor", "barCircleColor", "getBarCircleColor", "setBarCircleColor", "barRangeColor", "getBarRangeColor", "setBarRangeColor", "", "barCircleAppear", "Z", "getBarCircleAppear", "()Z", "setBarCircleAppear", "(Z)V", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "ArtificialStackFrames", "WakelockPlusApiCompanion", "Lbr/com/xp/xpcharts/chart/scale/ScaleHelper;", "WakelockPlusApiCompanioncodec2", "Lbr/com/xp/xpcharts/chart/scale/ScaleHelper;", "Messages_gKt", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "ToggleMessageCompanion", "WakelockPlusApi", "ToggleMessage", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lbr/com/xp/xpcharts/chart/bar/horizontal/BarHorizontalChartAdapter;", "barAdapter", "Lbr/com/xp/xpcharts/chart/bar/horizontal/BarHorizontalChartAdapter;", "getBarAdapter", "()Lbr/com/xp/xpcharts/chart/bar/horizontal/BarHorizontalChartAdapter;", "setBarAdapter", "(Lbr/com/xp/xpcharts/chart/bar/horizontal/BarHorizontalChartAdapter;)V", "Lbr/com/xp/xpcharts/chart/bar/horizontal/BarHorizontalChart$dataSetObserver$1;", "Lbr/com/xp/xpcharts/chart/bar/horizontal/BarHorizontalChart$dataSetObserver$1;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BarHorizontalChart extends View {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int ICustomTabsCallbackDefault = 1;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int _BOUNDARY;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private Paint FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Paint IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Paint ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final RectF ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RectF WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Paint ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final RectF WakelockPlusApi;
    private RectF ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private float WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private float ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private Paint IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final BarHorizontalChart$dataSetObserver$1 WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private ScaleHelper Messages_gKt;
    private BarHorizontalChartAdapter barAdapter;
    private boolean barCircleAppear;
    private int barCircleColor;
    private float barCornerRadius;
    private float barMinWidth;
    private int barNegativeColor;
    private int barPositiveColor;
    private int barRangeColor;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BarHorizontalChart(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 4) != 0) {
            int i4 = ICustomTabsCallbackDefault + 109;
            _BOUNDARY = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 2;
            }
            i = 0;
        }
        if ((i3 & 8) != 0) {
            int i6 = _BOUNDARY + 109;
            ICustomTabsCallbackDefault = i6 % 128;
            int i7 = i6 % 2;
            i2 = 0;
        }
        this(context, attributeSet, i, i2);
    }

    public static final /* synthetic */ void access$clearData(BarHorizontalChart barHorizontalChart) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 125;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        barHorizontalChart.FlutterError();
        int i4 = _BOUNDARY + 53;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void access$populatePath(BarHorizontalChart barHorizontalChart) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 43;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        barHorizontalChart.ColorUtilsCompanion();
        if (i3 == 0) {
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v1, types: [br.com.xp.xpcharts.chart.bar.horizontal.BarHorizontalChart$dataSetObserver$1] */
    private BarHorizontalChart(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.barPositiveColor = -1;
        this.barNegativeColor = -1;
        this.barCircleColor = -1;
        this.barRangeColor = -1;
        this.ToggleMessageCompanion = new RectF();
        this.WakelockPlusApiCompanion = new RectF();
        this.WakelockPlusApi = new RectF();
        this.ToggleMessage = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ICustomTabsCallback, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        ColorUtils(typedArrayObtainStyledAttributes, context);
        typedArrayObtainStyledAttributes.recycle();
        IsEnabledMessageCompanion();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new DataSetObserver() { // from class: br.com.xp.xpcharts.chart.bar.horizontal.BarHorizontalChart$dataSetObserver$1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 125;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    super.onChanged();
                    BarHorizontalChart.access$populatePath(this.IsEnabledMessage);
                    int i5 = FlutterError + 91;
                    ColorUtils = i5 % 128;
                    if (i5 % 2 == 0) {
                        int i6 = 81 / 0;
                        return;
                    }
                    return;
                }
                super.onChanged();
                BarHorizontalChart.access$populatePath(this.IsEnabledMessage);
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i3 = 2 % 2;
                int i4 = FlutterError + 99;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    super.onInvalidated();
                    BarHorizontalChart.access$clearData(this.IsEnabledMessage);
                    int i5 = ColorUtils + 31;
                    FlutterError = i5 % 128;
                    if (i5 % 2 != 0) {
                        throw null;
                    }
                    return;
                }
                super.onInvalidated();
                BarHorizontalChart.access$clearData(this.IsEnabledMessage);
                throw null;
            }
        };
    }

    public final void setBarCornerRadius(float f) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 17;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            this.barCornerRadius = f;
            invalidate();
        } else {
            this.barCornerRadius = f;
            invalidate();
            int i3 = 84 / 0;
        }
    }

    public final void setBarMinWidth(float f) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 7;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            this.barMinWidth = f;
            invalidate();
            throw null;
        }
        this.barMinWidth = f;
        invalidate();
        int i3 = ICustomTabsCallbackDefault + 111;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setBarPositiveColor(int i) {
        int i2 = 2 % 2;
        int i3 = _BOUNDARY + 3;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        this.barPositiveColor = i;
        invalidate();
        int i5 = ICustomTabsCallbackDefault + 7;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setBarNegativeColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallbackDefault + 79;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        this.barNegativeColor = i;
        invalidate();
        int i5 = _BOUNDARY + 7;
        ICustomTabsCallbackDefault = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setBarCircleColor(int i) {
        int i2 = 2 % 2;
        int i3 = _BOUNDARY + 119;
        ICustomTabsCallbackDefault = i3 % 128;
        if (i3 % 2 != 0) {
            this.barCircleColor = i;
            invalidate();
        } else {
            this.barCircleColor = i;
            invalidate();
            int i4 = 80 / 0;
        }
    }

    public final void setBarRangeColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallbackDefault + 11;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 == 0) {
            this.barRangeColor = i;
            invalidate();
        } else {
            this.barRangeColor = i;
            invalidate();
            int i4 = 66 / 0;
        }
    }

    public final void setBarCircleAppear(boolean z) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 105;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            this.barCircleAppear = z;
            invalidate();
            throw null;
        }
        this.barCircleAppear = z;
        invalidate();
        int i3 = ICustomTabsCallbackDefault + 37;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setBarAdapter(BarHorizontalChartAdapter barHorizontalChartAdapter) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 95;
        int i3 = i2 % 128;
        _BOUNDARY = i3;
        int i4 = i2 % 2;
        this.barAdapter = barHorizontalChartAdapter;
        if (barHorizontalChartAdapter != null) {
            int i5 = i3 + 23;
            ICustomTabsCallbackDefault = i5 % 128;
            if (i5 % 2 == 0) {
                barHorizontalChartAdapter.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                int i6 = 60 / 0;
            } else {
                barHorizontalChartAdapter.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            }
        }
        int i7 = ICustomTabsCallbackDefault + 81;
        _BOUNDARY = i7 % 128;
        int i8 = i7 % 2;
    }

    private final void ColorUtils(TypedArray p0, Context p1) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 87;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        setBarCornerRadius(p0.getFloat(R.styleable.ICustomTabsServiceDefault, 0.0f));
        setBarPositiveColor(p0.getColor(R.styleable.IEngagementSignalsCallbackDefault, ContextExtKt.FlutterError$default(p1, R.attr.WakelockPlusApiCompanioncodec2, 0, 2, null)));
        setBarNegativeColor(p0.getColor(R.styleable.IEngagementSignalsCallback, ContextExtKt.FlutterError$default(p1, R.attr.WakelockPlusApiCompanioncodec2, 0, 2, null)));
        setBarCircleColor(p0.getColor(R.styleable.ICustomTabsCallback_Parcel, ContextExtKt.FlutterError$default(p1, R.attr.ArtificialStackFrames, 0, 2, null)));
        setBarRangeColor(p0.getColor(R.styleable.ICustomTabsCallbackStubProxy, ContextExtKt.FlutterError$default(p1, R.attr.ArtificialStackFrames, 0, 2, null)));
        setBarCircleAppear(p0.getBoolean(R.styleable.ICustomTabsCallbackStub, false));
        setBarMinWidth(p0.getDimension(R.styleable.ICustomTabsService, getResources().getDimension(R.dimen.ColorUtilsCompanion)));
        int i4 = _BOUNDARY + 15;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 98 / 0;
        }
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setColor(this.barPositiveColor);
        paint.setStrokeCap(Paint.Cap.SQUARE);
        this.IsEnabledMessageCompanion = paint;
        Paint paint2 = new Paint(paint);
        paint2.setColor(this.barNegativeColor);
        this.ColorUtilsCompanion = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(this.barCircleColor);
        paint3.setStyle(Paint.Style.FILL_AND_STROKE);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        this.ColorUtils = paint3;
        Paint paint4 = new Paint(new Paint(1));
        paint4.setStyle(Paint.Style.FILL_AND_STROKE);
        paint4.setColor(this.barCircleColor);
        this.FlutterError = paint4;
        Paint paint5 = this.IsEnabledMessageCompanion;
        if (paint5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = _BOUNDARY + 19;
            ICustomTabsCallbackDefault = i2 % 128;
            int i3 = i2 % 2;
            paint5 = null;
        }
        Paint paint6 = new Paint(paint5);
        paint6.setColor(this.barRangeColor);
        this.IsEnabledMessage = paint6;
    }

    private final void ColorUtilsCompanion() {
        float fIsEnabledMessageCompanion;
        float dimension;
        float fIsEnabledMessageCompanion2;
        int i = 2 % 2;
        BarHorizontalChartAdapter barHorizontalChartAdapter = this.barAdapter;
        Intrinsics.checkNotNull(barHorizontalChartAdapter);
        ScaleHelper scaleHelper = new ScaleHelper(barHorizontalChartAdapter, this.ToggleMessage, 0.0f, true);
        this.Messages_gKt = scaleHelper;
        float fFlutterError = scaleHelper.FlutterError(0.0f);
        ScaleHelper scaleHelper2 = this.Messages_gKt;
        ScaleHelper scaleHelper3 = null;
        if (scaleHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = _BOUNDARY + 11;
            ICustomTabsCallbackDefault = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 3;
            }
            scaleHelper2 = null;
        }
        float fFlutterError2 = scaleHelper2.FlutterError(1.0f);
        BarHorizontalChartAdapter barHorizontalChartAdapter2 = this.barAdapter;
        float fToggleMessageCompanion = barHorizontalChartAdapter2 != null ? barHorizontalChartAdapter2.ToggleMessageCompanion() : 0.0f;
        RectF rectF = this.WakelockPlusApi;
        ScaleHelper scaleHelper4 = this.Messages_gKt;
        if (scaleHelper4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            scaleHelper4 = null;
        }
        rectF.set(0.0f, fFlutterError, scaleHelper4.ColorUtilsCompanion(), fFlutterError2);
        if (fToggleMessageCompanion == 0.0f) {
            this.WakelockPlusApiCompanion.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.ToggleMessageCompanion.set(0.0f, 0.0f, 0.0f, 0.0f);
            return;
        }
        FlutterError();
        if (fToggleMessageCompanion >= 0.0f) {
            ScaleHelper scaleHelper5 = this.Messages_gKt;
            if (scaleHelper5 == null) {
                int i4 = ICustomTabsCallbackDefault + 117;
                _BOUNDARY = i4 % 128;
                if (i4 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                scaleHelper5 = null;
            }
            float fIsEnabledMessageCompanion3 = scaleHelper5.IsEnabledMessageCompanion(0.0f);
            ScaleHelper scaleHelper6 = this.Messages_gKt;
            if (scaleHelper6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                scaleHelper6 = null;
            }
            float fIsEnabledMessageCompanion4 = scaleHelper6.IsEnabledMessageCompanion(fToggleMessageCompanion);
            float f = this.barMinWidth;
            if (fIsEnabledMessageCompanion4 - fIsEnabledMessageCompanion3 < f) {
                fIsEnabledMessageCompanion2 = f + fIsEnabledMessageCompanion3;
            } else {
                ScaleHelper scaleHelper7 = this.Messages_gKt;
                if (scaleHelper7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    scaleHelper3 = scaleHelper7;
                }
                fIsEnabledMessageCompanion2 = scaleHelper3.IsEnabledMessageCompanion(fToggleMessageCompanion);
            }
            this.ToggleMessageCompanion.set(fIsEnabledMessageCompanion3, fFlutterError, fIsEnabledMessageCompanion2, fFlutterError2);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = fIsEnabledMessageCompanion2 - getResources().getDimension(R.dimen.IsEnabledMessageCompanion);
        } else if (fToggleMessageCompanion < 0.0f) {
            int i5 = ICustomTabsCallbackDefault;
            int i6 = i5 + 13;
            _BOUNDARY = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            }
            ScaleHelper scaleHelper8 = this.Messages_gKt;
            if (scaleHelper8 == null) {
                int i7 = i5 + 27;
                _BOUNDARY = i7 % 128;
                int i8 = i7 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                scaleHelper8 = null;
            }
            float fIsEnabledMessageCompanion5 = scaleHelper8.IsEnabledMessageCompanion(0.0f);
            ScaleHelper scaleHelper9 = this.Messages_gKt;
            if (scaleHelper9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                scaleHelper9 = null;
            }
            float fIsEnabledMessageCompanion6 = scaleHelper9.IsEnabledMessageCompanion(fToggleMessageCompanion);
            float f2 = this.barMinWidth;
            if (fIsEnabledMessageCompanion5 - fIsEnabledMessageCompanion6 < f2) {
                int i9 = _BOUNDARY + 85;
                ICustomTabsCallbackDefault = i9 % 128;
                if (i9 % 2 == 0) {
                    fIsEnabledMessageCompanion = f2 * fIsEnabledMessageCompanion5;
                    dimension = getResources().getDimension(R.dimen.IsEnabledMessageCompanion) - fIsEnabledMessageCompanion5;
                } else {
                    fIsEnabledMessageCompanion = f2 + fIsEnabledMessageCompanion5;
                    dimension = getResources().getDimension(R.dimen.IsEnabledMessageCompanion) + fIsEnabledMessageCompanion5;
                }
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = dimension;
            } else {
                ScaleHelper scaleHelper10 = this.Messages_gKt;
                if (scaleHelper10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    scaleHelper3 = scaleHelper10;
                }
                fIsEnabledMessageCompanion = scaleHelper3.IsEnabledMessageCompanion(fToggleMessageCompanion);
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = getResources().getDimension(R.dimen.IsEnabledMessageCompanion) + fIsEnabledMessageCompanion;
                int i10 = _BOUNDARY + 63;
                ICustomTabsCallbackDefault = i10 % 128;
                int i11 = i10 % 2;
            }
            this.WakelockPlusApiCompanion.set(fIsEnabledMessageCompanion, fFlutterError, fIsEnabledMessageCompanion5, fFlutterError2);
        }
        this.ArtificialStackFrames = fFlutterError2 / 2.0f;
        invalidate();
    }

    @Override // android.view.View
    protected final void onDraw(Canvas p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onDraw(p0);
        RectF rectF = this.WakelockPlusApi;
        Paint paint = this.IsEnabledMessage;
        Paint paint2 = null;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            paint = null;
        }
        p0.drawRoundRect(rectF, 25.0f, 25.0f, paint);
        RectF rectF2 = this.ToggleMessageCompanion;
        Paint paint3 = this.IsEnabledMessageCompanion;
        if (paint3 == null) {
            int i2 = ICustomTabsCallbackDefault + 45;
            _BOUNDARY = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                paint2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            paint3 = null;
        }
        p0.drawRoundRect(rectF2, 25.0f, 25.0f, paint3);
        RectF rectF3 = this.WakelockPlusApiCompanion;
        Paint paint4 = this.ColorUtilsCompanion;
        if (paint4 == null) {
            int i3 = _BOUNDARY + 95;
            ICustomTabsCallbackDefault = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            paint4 = null;
        }
        p0.drawRoundRect(rectF3, 25.0f, 25.0f, paint4);
        if (this.barCircleAppear) {
            int i5 = _BOUNDARY + 59;
            ICustomTabsCallbackDefault = i5 % 128;
            int i6 = i5 % 2;
            float f = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            float f2 = this.ArtificialStackFrames;
            Paint paint5 = this.FlutterError;
            if (paint5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                paint2 = paint5;
            }
            p0.drawCircle(f, f2, 6.0f, paint2);
        }
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 83;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        this.ToggleMessage.set(getPaddingStart(), getPaddingTop(), getWidth() - getPaddingEnd(), getHeight() - getPaddingBottom());
        int i4 = ICustomTabsCallbackDefault + 107;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.view.View
    protected final void onSizeChanged(int p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 107;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            super.onSizeChanged(p0, p1, p2, p3);
            IsEnabledMessage();
        } else {
            super.onSizeChanged(p0, p1, p2, p3);
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // android.view.View
    public final void setPadding(int left, int top, int right, int bottom) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 69;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        super.setPadding(left, top, right, bottom);
        IsEnabledMessage();
        int i4 = ICustomTabsCallbackDefault + 99;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 54 / 0;
        }
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 5;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils();
        ColorUtilsCompanion();
        int i4 = _BOUNDARY + 49;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 9;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0.0f;
        this.ArtificialStackFrames = 0.0f;
        this.ToggleMessageCompanion.setEmpty();
        this.WakelockPlusApiCompanion.setEmpty();
        invalidate();
        int i4 = _BOUNDARY + 57;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/xpcharts/chart/bar/horizontal/BarHorizontalChart$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final int getBarRangeColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault;
        int i3 = i2 + 85;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.barRangeColor;
        int i6 = i2 + 99;
        _BOUNDARY = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getBarPositiveColor() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 77;
        int i3 = i2 % 128;
        ICustomTabsCallbackDefault = i3;
        int i4 = i2 % 2;
        int i5 = this.barPositiveColor;
        int i6 = i3 + 13;
        _BOUNDARY = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final int getBarNegativeColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 113;
        int i3 = i2 % 128;
        _BOUNDARY = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.barNegativeColor;
        int i5 = i3 + 63;
        ICustomTabsCallbackDefault = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final float getBarMinWidth() {
        float f;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault;
        int i3 = i2 + 43;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 != 0) {
            f = this.barMinWidth;
            int i4 = 17 / 0;
        } else {
            f = this.barMinWidth;
        }
        int i5 = i2 + 11;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final float getBarCornerRadius() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 35;
        int i3 = i2 % 128;
        ICustomTabsCallbackDefault = i3;
        int i4 = i2 % 2;
        float f = this.barCornerRadius;
        int i5 = i3 + 93;
        _BOUNDARY = i5 % 128;
        if (i5 % 2 == 0) {
            return f;
        }
        throw null;
    }

    public final int getBarCircleColor() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 45;
        int i3 = i2 % 128;
        ICustomTabsCallbackDefault = i3;
        int i4 = i2 % 2;
        int i5 = this.barCircleColor;
        int i6 = i3 + 79;
        _BOUNDARY = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final boolean getBarCircleAppear() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 47;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return this.barCircleAppear;
        }
        throw null;
    }

    public final BarHorizontalChartAdapter getBarAdapter() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 33;
        int i3 = i2 % 128;
        _BOUNDARY = i3;
        int i4 = i2 % 2;
        BarHorizontalChartAdapter barHorizontalChartAdapter = this.barAdapter;
        int i5 = i3 + 85;
        ICustomTabsCallbackDefault = i5 % 128;
        int i6 = i5 % 2;
        return barHorizontalChartAdapter;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BarHorizontalChart(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BarHorizontalChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = WakelockPlusApiCodec + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}

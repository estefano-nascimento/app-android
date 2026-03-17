package br.com.xpinc.soma.chart.barchart.helper.label;

import android.graphics.Paint;
import br.com.xpinc.soma.chart.barchart.helper.SomaBarChartLabelHelper;
import br.com.xpinc.soma.chart.barchart.helper.SomaBarChartScaleHelper;
import br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLabelStyle;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.android.gms.measurement.internal.zzga;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0000\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0015J?\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001c\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0016\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001c\u0010#R\u001a\u0010\u0013\u001a\u00020\b8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u001a\u0010$\u001a\u00020\n8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u001c\u0010'\u001a\u0004\b\u0016\u0010(R\u0014\u0010)\u001a\u00020\u00068\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\"R\u001a\u0010\u0018\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0013\u0010\"\u001a\u0004\b!\u0010#R\u001a\u0010\u001a\u001a\u00020\u000e8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/helper/label/SomaBarChartLabelHorizontalHelper;", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartLabelHelper;", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;", "p0", "", "p1", "", "p2", "Landroid/graphics/Paint;", "p3", "", "p4", "p5", "p6", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;", "p7", "<init>", "(Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;IFLandroid/graphics/Paint;Ljava/lang/String;FFLbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;)V", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartLabelHelper$BarChartBounds;", "FlutterError", "()Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartLabelHelper$BarChartBounds;", "(FFLbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;)Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartLabelHelper$BarChartBounds;", "IsEnabledMessage", "(FIFFFLbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;)Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartLabelHelper$BarChartBounds;", "ToggleMessage", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;", "WakelockPlusApi", "()Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;", "IsEnabledMessageCompanion", "Messages_gKt", "I", "WakelockPlusApiCompanion", "()I", "ColorUtils", CoreConstants.Wrapper.Type.FLUTTER, "()F", "ColorUtilsCompanion", "Landroid/graphics/Paint;", "()Landroid/graphics/Paint;", "Ljava/lang/String;", "()Ljava/lang/String;", "ToggleMessageCompanion", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;", "()Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBarChartLabelHorizontalHelper extends SomaBarChartLabelHelper {
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    private final float ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Paint FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final float ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final SomaBarChartLabelStyle IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final SomaBarChartScaleHelper WakelockPlusApi;

    public static /* synthetic */ Object ColorUtils(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i2;
        int i9 = ~(i7 | i8);
        int i10 = ~i4;
        int i11 = i9 | (~(i10 | i2));
        int i12 = (~(i2 | i7)) | (~(i8 | i10));
        int i13 = ~(i6 | i4);
        int i14 = i12 | i13;
        int i15 = i13 | i11;
        int i16 = i6 + i4 + i3 + ((-1585779005) * i) + (640148872 * i5);
        int i17 = i16 * i16;
        int i18 = (i6 * 308833806) + 153878528 + (308833806 * i4) + ((-448846874) * i11) + ((-224423437) * i14) + (224423437 * i15) + (84410368 * i3) + (1159200768 * i) + ((-734003200) * i5) + (2089549824 * i17);
        int i19 = (i6 * (-1291220770)) + 263398195 + (i4 * (-1291220770)) + (i11 * (-1802)) + (i14 * (-901)) + (i15 * 901) + (i3 * (-1291221671)) + (i * (-1079815989)) + (i5 * 669414472) + (i17 * 145489920);
        return i18 + ((i19 * i19) * (-1699479552)) != 1 ? IsEnabledMessage(objArr) : ColorUtils(objArr);
    }

    public SomaBarChartLabelHorizontalHelper(SomaBarChartLabelStyle somaBarChartLabelStyle, int i, float f, Paint paint, String str, float f2, float f3, SomaBarChartScaleHelper somaBarChartScaleHelper) {
        Intrinsics.checkNotNullParameter(somaBarChartLabelStyle, "");
        Intrinsics.checkNotNullParameter(paint, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(somaBarChartScaleHelper, "");
        this.IsEnabledMessageCompanion = somaBarChartLabelStyle;
        this.IsEnabledMessage = i;
        this.ColorUtils = f;
        this.FlutterError = paint;
        this.ColorUtilsCompanion = str;
        this.ToggleMessageCompanion = f2;
        this.ToggleMessage = f3;
        this.WakelockPlusApi = somaBarChartScaleHelper;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SomaBarChartLabelHorizontalHelper somaBarChartLabelHorizontalHelper = (SomaBarChartLabelHorizontalHelper) objArr[0];
        int i = 2 % 2;
        float fIsEnabledMessageCompanion = somaBarChartLabelHorizontalHelper.ToggleMessageCompanion().IsEnabledMessageCompanion(((Integer) ColorUtils(zzga.ColorUtils(), zzga.ColorUtils(), new Object[]{somaBarChartLabelHorizontalHelper}, zzga.ColorUtils(), -1199336078, zzga.ColorUtils(), 1199336079)).intValue());
        float fMeasureText = somaBarChartLabelHorizontalHelper.ColorUtilsCompanion().measureText(somaBarChartLabelHorizontalHelper.IsEnabledMessage());
        float fMeasureText2 = fIsEnabledMessageCompanion + (somaBarChartLabelHorizontalHelper.ColorUtilsCompanion().measureText(CoreConstants.Wrapper.Type.XAMARIN) / 2.0f);
        int i2 = WhenMappings.$EnumSwitchMapping$0[somaBarChartLabelHorizontalHelper.WakelockPlusApi().ordinal()];
        if (i2 != 1) {
            int i3 = WakelockPlusApiCompanion + 39;
            int i4 = i3 % 128;
            WakelockPlusApi = i4;
            int i5 = i3 % 2;
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            int i6 = i4 + 81;
            WakelockPlusApiCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 63 / 0;
                return FlutterError(fMeasureText2, fMeasureText, somaBarChartLabelHorizontalHelper.ToggleMessageCompanion());
            }
            return FlutterError(fMeasureText2, fMeasureText, somaBarChartLabelHorizontalHelper.ToggleMessageCompanion());
        }
        return IsEnabledMessage(fMeasureText2, ((Integer) ColorUtils(zzga.ColorUtils(), zzga.ColorUtils(), new Object[]{somaBarChartLabelHorizontalHelper}, zzga.ColorUtils(), -1199336078, zzga.ColorUtils(), 1199336079)).intValue(), somaBarChartLabelHorizontalHelper.IsEnabledMessageCompanion(), fMeasureText, somaBarChartLabelHorizontalHelper.ColorUtils(), somaBarChartLabelHorizontalHelper.ToggleMessageCompanion());
    }

    private static SomaBarChartLabelHelper.BarChartBounds FlutterError(float p0, float p1, SomaBarChartScaleHelper p2) {
        int i = 2 % 2;
        SomaBarChartLabelHelper.BarChartBounds barChartBounds = new SomaBarChartLabelHelper.BarChartBounds(p2.IsEnabledMessageCompanion() - (p1 / 2.0f), p0);
        int i2 = WakelockPlusApi + 119;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 72 / 0;
        }
        return barChartBounds;
    }

    private static SomaBarChartLabelHelper.BarChartBounds IsEnabledMessage(float p0, int p1, float p2, float p3, float p4, SomaBarChartScaleHelper p5) {
        float fIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 61;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (p2 >= 0.0f) {
            int i5 = i2 + 115;
            WakelockPlusApiCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                p5.IsEnabledMessageCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            fIsEnabledMessageCompanion = p5.IsEnabledMessageCompanion();
        } else {
            fIsEnabledMessageCompanion = p5.ColorUtilsCompanion(p1).left;
            int i6 = WakelockPlusApi + 121;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return new SomaBarChartLabelHelper.BarChartBounds((fIsEnabledMessageCompanion - p3) - p4, p0);
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SomaBarChartLabelHorizontalHelper somaBarChartLabelHorizontalHelper = (SomaBarChartLabelHorizontalHelper) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = somaBarChartLabelHorizontalHelper.IsEnabledMessage;
        if (i3 == 0) {
            return Integer.valueOf(i4);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SomaBarChartLabelStyle WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        SomaBarChartLabelStyle somaBarChartLabelStyle = this.IsEnabledMessageCompanion;
        int i5 = i3 + 17;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 1 / 0;
        }
        return somaBarChartLabelStyle;
    }

    private SomaBarChartScaleHelper ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 41;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.WakelockPlusApi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private int WakelockPlusApiCompanion() {
        return ((Integer) ColorUtils(zzga.ColorUtils(), zzga.ColorUtils(), new Object[]{this}, zzga.ColorUtils(), -1199336078, zzga.ColorUtils(), 1199336079)).intValue();
    }

    private Paint ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 5;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Paint paint = this.FlutterError;
        int i4 = i2 + 17;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 69 / 0;
        }
        return paint;
    }

    @Override // br.com.xpinc.soma.chart.barchart.helper.SomaBarChartLabelHelper
    public final SomaBarChartLabelHelper.BarChartBounds FlutterError() {
        return (SomaBarChartLabelHelper.BarChartBounds) ColorUtils(zzga.ColorUtils(), zzga.ColorUtils(), new Object[]{this}, zzga.ColorUtils(), -1821619952, zzga.ColorUtils(), 1821619952);
    }

    private String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 13;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ColorUtilsCompanion;
        int i5 = i2 + 29;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[SomaBarChartLabelStyle.values().length];
            try {
                iArr[SomaBarChartLabelStyle.IsEnabledMessageCompanion.ordinal()] = 1;
                int i = IsEnabledMessage + 71;
                FlutterError = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SomaBarChartLabelStyle.IsEnabledMessage.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = FlutterError + 93;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private float ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        float f = this.ToggleMessage;
        int i4 = i3 + 49;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return f;
    }

    private float IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 91;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        float f = this.ColorUtils;
        int i5 = i2 + 67;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }
}

package br.com.xpinc.soma.chart.barchart.helper.label;

import android.graphics.Paint;
import br.com.xpinc.soma.chart.barchart.helper.SomaBarChartLabelHelper;
import br.com.xpinc.soma.chart.barchart.helper.SomaBarChartScaleHelper;
import br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLabelStyle;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.android.gms.wallet.WalletConstants;
import com.google.crypto.tink.jwt.JwtHmacParameters;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0000\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016JG\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0017R\u001a\u0010\u001c\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010 \u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0015\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b \u0010\"R\u001a\u0010#\u001a\u00020\b8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u0013\u001a\u00020\n8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0013\u0010'\u001a\u0004\b\u0015\u0010(R\u001a\u0010\u0018\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\"R\u001a\u0010\u001e\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0015\u0010!\u001a\u0004\b#\u0010\"R\u001a\u0010\u001a\u001a\u00020\u000e8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b%\u0010)\u001a\u0004\b\u0018\u0010*"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/helper/label/SomaBarChartLabelVerticalHelper;", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartLabelHelper;", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;", "p0", "", "p1", "", "p2", "Landroid/graphics/Paint;", "p3", "", "p4", "p5", "p6", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;", "p7", "<init>", "(Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;IFLandroid/graphics/Paint;Ljava/lang/String;FFLbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;)V", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartLabelHelper$BarChartBounds;", "FlutterError", "()Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartLabelHelper$BarChartBounds;", "IsEnabledMessage", "(FFFLbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;)Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartLabelHelper$BarChartBounds;", "(FIFFFFLbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;)Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartLabelHelper$BarChartBounds;", "ToggleMessageCompanion", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;", "WakelockPlusApiCompanion", "()Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;", "ColorUtils", "I", "Messages_gKt", "()I", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "()F", "ColorUtilsCompanion", "Landroid/graphics/Paint;", "WakelockPlusApi", "()Landroid/graphics/Paint;", "Ljava/lang/String;", "()Ljava/lang/String;", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;", "()Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBarChartLabelVerticalHelper extends SomaBarChartLabelHelper {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final float IsEnabledMessage;
    private final Paint ColorUtilsCompanion;
    private final String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final float ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final SomaBarChartLabelStyle ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final SomaBarChartScaleHelper WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = i7 | i5;
        int i9 = ~(i8 | i2);
        int i10 = (~i2) | (~((~i5) | i6));
        int i11 = (~(i2 | i5)) | (~(i7 | i2)) | (~i8);
        int i12 = i6 + i5 + i4 + ((-953487067) * i3) + ((-1992133889) * i);
        int i13 = i12 * i12;
        int i14 = (1737059190 * i6) + 1765277696 + (1051104396 * i5) + (i9 * (-342977397)) + (342977397 * i10) + ((-342977397) * i11) + (1394081792 * i4) + ((-1703411712) * i3) + (1961361408 * i) + (907935744 * i13);
        int i15 = ((i6 * 272661978) - 2115615402) + (i5 * 272662804) + (i9 * WalletConstants.ERROR_CODE_UNKNOWN) + (i10 * (-413)) + (i11 * WalletConstants.ERROR_CODE_UNKNOWN) + (i4 * 272662391) + (i3 * 2077717299) + (i * 1957688713) + (i13 * 166854656);
        return i14 + ((i15 * i15) * (-213778432)) != 1 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr);
    }

    public SomaBarChartLabelVerticalHelper(SomaBarChartLabelStyle somaBarChartLabelStyle, int i, float f, Paint paint, String str, float f2, float f3, SomaBarChartScaleHelper somaBarChartScaleHelper) {
        Intrinsics.checkNotNullParameter(somaBarChartLabelStyle, "");
        Intrinsics.checkNotNullParameter(paint, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(somaBarChartScaleHelper, "");
        this.ColorUtils = somaBarChartLabelStyle;
        this.IsEnabledMessageCompanion = i;
        this.IsEnabledMessage = f;
        this.ColorUtilsCompanion = paint;
        this.FlutterError = str;
        this.ToggleMessageCompanion = f2;
        this.Messages_gKt = f3;
        this.WakelockPlusApiCompanion = somaBarChartScaleHelper;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SomaBarChartLabelHelper.BarChartBounds barChartBoundsFlutterError;
        SomaBarChartLabelVerticalHelper somaBarChartLabelVerticalHelper = (SomaBarChartLabelVerticalHelper) objArr[0];
        int i = 2 % 2;
        float fColorUtils = somaBarChartLabelVerticalHelper.ToggleMessageCompanion().ColorUtils(somaBarChartLabelVerticalHelper.Messages_gKt());
        float fMeasureText = somaBarChartLabelVerticalHelper.WakelockPlusApi().measureText(somaBarChartLabelVerticalHelper.IsEnabledMessage());
        float fMeasureText2 = somaBarChartLabelVerticalHelper.WakelockPlusApi().measureText(CoreConstants.Wrapper.Type.XAMARIN);
        float f = fColorUtils - (fMeasureText / 2.0f);
        int i2 = WhenMappings.$EnumSwitchMapping$0[somaBarChartLabelVerticalHelper.WakelockPlusApiCompanion().ordinal()];
        Object obj = null;
        if (i2 == 1) {
            barChartBoundsFlutterError = FlutterError(f, somaBarChartLabelVerticalHelper.Messages_gKt(), somaBarChartLabelVerticalHelper.IsEnabledMessageCompanion(), fMeasureText2, somaBarChartLabelVerticalHelper.ColorUtils(), somaBarChartLabelVerticalHelper.ColorUtilsCompanion(), somaBarChartLabelVerticalHelper.ToggleMessageCompanion());
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            int i3 = ToggleMessage + 47;
            Messages_gKt = i3 % 128;
            if (i3 % 2 == 0) {
                barChartBoundsFlutterError = (SomaBarChartLabelHelper.BarChartBounds) ColorUtilsCompanion(JwtHmacParameters.Builder.ColorUtils(), new Object[]{Float.valueOf(f), Float.valueOf(fMeasureText2), Float.valueOf(somaBarChartLabelVerticalHelper.ColorUtils()), somaBarChartLabelVerticalHelper.ToggleMessageCompanion()}, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -2140127188, 2140127188);
            } else {
                obj.hashCode();
                throw null;
            }
        }
        int i4 = Messages_gKt + 13;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return barChartBoundsFlutterError;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        float fFloatValue = ((Number) objArr[0]).floatValue();
        float fFloatValue2 = ((Number) objArr[1]).floatValue();
        int i = 2 % 2;
        SomaBarChartLabelHelper.BarChartBounds barChartBounds = new SomaBarChartLabelHelper.BarChartBounds(fFloatValue, ((SomaBarChartScaleHelper) objArr[3]).IsEnabledMessageCompanion(((Number) objArr[2]).floatValue()) + (fFloatValue2 / 2.0f));
        int i2 = Messages_gKt + 85;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return barChartBounds;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static SomaBarChartLabelHelper.BarChartBounds FlutterError(float p0, int p1, float p2, float p3, float p4, float p5, SomaBarChartScaleHelper p6) {
        float fIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 67;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        if (p2 >= 0.0f) {
            int i5 = i2 + 5;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            fIsEnabledMessageCompanion = p6.IsEnabledMessageCompanion(p4);
        } else {
            fIsEnabledMessageCompanion = p6.ColorUtilsCompanion(p1).top;
        }
        return new SomaBarChartLabelHelper.BarChartBounds(p0, fIsEnabledMessageCompanion + p3 + p5);
    }

    private SomaBarChartLabelStyle WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 123;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        SomaBarChartLabelStyle somaBarChartLabelStyle = this.ColorUtils;
        int i4 = i2 + 77;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return somaBarChartLabelStyle;
    }

    private SomaBarChartScaleHelper ToggleMessageCompanion() {
        SomaBarChartScaleHelper somaBarChartScaleHelper;
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 113;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            somaBarChartScaleHelper = this.WakelockPlusApiCompanion;
            int i4 = 10 / 0;
        } else {
            somaBarChartScaleHelper = this.WakelockPlusApiCompanion;
        }
        int i5 = i2 + 61;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return somaBarChartScaleHelper;
        }
        throw null;
    }

    private int Messages_gKt() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.IsEnabledMessageCompanion;
        if (i3 != 0) {
            int i5 = 40 / 0;
        }
        return i4;
    }

    private Paint WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        Paint paint = this.ColorUtilsCompanion;
        int i5 = i3 + 23;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return paint;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.soma.chart.barchart.helper.SomaBarChartLabelHelper
    public final SomaBarChartLabelHelper.BarChartBounds FlutterError() {
        return (SomaBarChartLabelHelper.BarChartBounds) ColorUtilsCompanion(JwtHmacParameters.Builder.ColorUtils(), new Object[]{this}, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 900572579, -900572578);
    }

    private String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 117;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private float ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 55;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        float f = this.Messages_gKt;
        int i5 = i3 + 121;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return f;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private float ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        float f = this.ToggleMessageCompanion;
        int i5 = i3 + 69;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 3 / 0;
        }
        return f;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[SomaBarChartLabelStyle.values().length];
            try {
                iArr[SomaBarChartLabelStyle.IsEnabledMessageCompanion.ordinal()] = 1;
                int i = FlutterError + 41;
                IsEnabledMessageCompanion = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SomaBarChartLabelStyle.IsEnabledMessage.ordinal()] = 2;
                int i4 = FlutterError + 39;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i6 = FlutterError + 93;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private float IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        float f = this.IsEnabledMessage;
        int i4 = i3 + 105;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 47 / 0;
        }
        return f;
    }

    private static SomaBarChartLabelHelper.BarChartBounds IsEnabledMessage(float p0, float p1, float p2, SomaBarChartScaleHelper p3) {
        return (SomaBarChartLabelHelper.BarChartBounds) ColorUtilsCompanion(JwtHmacParameters.Builder.ColorUtils(), new Object[]{Float.valueOf(p0), Float.valueOf(p1), Float.valueOf(p2), p3}, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -2140127188, 2140127188);
    }
}

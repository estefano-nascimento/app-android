package br.com.xpinc.stock.widget.input.price;

import br.com.xp.carteira.di.DaggerAppComponent;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000f\u0010\bJ\u001b\u0010\u000f\u001a\u0006*\u00020\u00040\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\n\u001a\u00020\u00068\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\n\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0007\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u000f\u0010\u0012\"\u0004\b\u0007\u0010\u0014R\"\u0010\u000f\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0007\u0010\u0012\"\u0004\b\n\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/widget/input/price/InputPricePresenter;", "", "<init>", "()V", "", "p0", "", "ColorUtils", "(Ljava/lang/String;)D", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "", "IsEnabledMessageCompanion", "(D)Z", "IsEnabledMessage", "(D)Ljava/lang/String;", "D", "()D", "FlutterError", "(D)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InputPricePresenter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private double IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private double ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private double ColorUtilsCompanion = -1.0d;

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i;
        int i9 = (~(i7 | i8)) | i3;
        int i10 = i | i7;
        int i11 = (~(i | i3)) | (~(i7 | (~i3) | i8)) | (~(i3 | i4));
        int i12 = i3 + i4 + i6 + (764943627 * i2) + (189947931 * i5);
        int i13 = i12 * i12;
        int i14 = ((i3 * (-973936384)) - 801505280) + ((-973936384) * i4) + (1838296578 * i9) + (1228335359 * i10) + ((-1228335359) * i11) + (2092695552 * i6) + ((-1475084288) * i2) + ((-1479278592) * i5) + ((-626393088) * i13);
        int i15 = (i3 * 1860537600) + 224780607 + (i4 * 1860537600) + (i9 * 1034) + (i10 * AppToAppConstants.ERROR_AUTH_CODE_INVALID) + (i11 * 517) + (i6 * 1860538117) + (i2 * (-1861700041)) + (i5 * (-831392377)) + (i13 * 995229696);
        return i14 + ((i15 * i15) * 1053163520) != 1 ? FlutterError(objArr) : ColorUtils(objArr);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        String str = (String) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        double d = Double.parseDouble(new Regex("^0+(?!$)").replaceFirst(StringsKt.replace$default(StringsKt.replace$default(str, ".", "", false, 4, (Object) null), ",", "", false, 4, (Object) null), "")) * 0.01d;
        int i2 = WakelockPlusApi + 71;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return Double.valueOf(d);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0.length() == 0) {
            return;
        }
        double dIsEnabledMessage = IsEnabledMessage(p0);
        double d = this.ColorUtils;
        if (dIsEnabledMessage >= d) {
            int i2 = WakelockPlusApiCompanion + 57;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            if (!(!IsEnabledMessageCompanion(dIsEnabledMessage))) {
                dIsEnabledMessage = this.ColorUtilsCompanion;
                int i4 = WakelockPlusApi + 77;
                WakelockPlusApiCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        } else {
            dIsEnabledMessage = d;
        }
        this.IsEnabledMessage = dIsEnabledMessage;
    }

    private static double IsEnabledMessage(String p0) {
        String strReplace$default;
        String str;
        String str2;
        boolean z;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 33;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            strReplace$default = StringsKt.replace$default(p0, ".", "", false, 4, (Object) null);
            str = ",";
            str2 = ".";
            z = true;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            strReplace$default = StringsKt.replace$default(p0, ".", "", false, 4, (Object) null);
            str = ",";
            str2 = ".";
            z = false;
        }
        double d = Double.parseDouble(StringsKt.replace$default(strReplace$default, str, str2, z, 4, (Object) null));
        int i3 = WakelockPlusApi + 121;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static String IsEnabledMessage(double p0) {
        int i = 2 % 2;
        NumberFormat numberInstance = NumberFormat.getNumberInstance(new Locale(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT, "BR"));
        numberInstance.setMaximumFractionDigits(2);
        numberInstance.setMinimumFractionDigits(2);
        numberInstance.setRoundingMode(RoundingMode.HALF_EVEN);
        String str = numberInstance.format(p0);
        int i2 = WakelockPlusApi + 119;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return str;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/widget/input/price/InputPricePresenter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        InputPricePresenter inputPricePresenter = (InputPricePresenter) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return Double.valueOf(inputPricePresenter.ColorUtilsCompanion);
        }
        double d = inputPricePresenter.ColorUtilsCompanion;
        throw null;
    }

    public final void ColorUtils(double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 109;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.ColorUtils = d;
        int i5 = i2 + 39;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void FlutterError(double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        this.ColorUtilsCompanion = d;
        if (i4 != 0) {
            int i5 = 86 / 0;
        }
        int i6 = i3 + 23;
        WakelockPlusApiCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void ColorUtilsCompanion(double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 33;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.IsEnabledMessage = d;
        int i5 = i2 + 81;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public static double ColorUtils(String p0) {
        return ((Double) ColorUtilsCompanion(new Object[]{p0}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1870623047, -1870623047, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion())).doubleValue();
    }

    public final double IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 53;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double ColorUtilsCompanion() {
        return ((Double) ColorUtilsCompanion(new Object[]{this}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1817480729, 1817480730, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion())).doubleValue();
    }

    public final double ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        double d = this.IsEnabledMessage;
        int i5 = i3 + 19;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    private boolean IsEnabledMessageCompanion(double p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 23;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.ColorUtilsCompanion;
        if (d == -1.0d) {
            int i5 = i2 + 93;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (p0 <= d) {
            return false;
        }
        int i7 = i2 + 89;
        WakelockPlusApiCompanion = i7 % 128;
        return i7 % 2 != 0;
    }

    static {
        Object obj = null;
        int i = FlutterError + 93;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }
}

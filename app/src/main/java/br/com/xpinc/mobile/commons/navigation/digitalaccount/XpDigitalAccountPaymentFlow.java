package br.com.xpinc.mobile.commons.navigation.digitalaccount;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/navigation/digitalaccount/XpDigitalAccountPaymentFlow;", "", "<init>", "(Ljava/lang/String;I)V", "FlutterError", "IsEnabledMessageCompanion", "ColorUtils", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XpDigitalAccountPaymentFlow {
    private static final /* synthetic */ EnumEntries IsEnabledMessage;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 1;
    private static final /* synthetic */ XpDigitalAccountPaymentFlow[] ToggleMessageCompanion;
    private static int WakelockPlusApi;
    private static int WakelockPlusApiCompanion;
    public static final XpDigitalAccountPaymentFlow FlutterError = new XpDigitalAccountPaymentFlow("UNDEFINED", 0);
    public static final XpDigitalAccountPaymentFlow IsEnabledMessageCompanion = new XpDigitalAccountPaymentFlow("INVESTMENT", 1);
    public static final XpDigitalAccountPaymentFlow ColorUtils = new XpDigitalAccountPaymentFlow("DIGITAL", 2);
    public static final XpDigitalAccountPaymentFlow ColorUtilsCompanion = new XpDigitalAccountPaymentFlow("CREDIT_CARD", 3);

    private XpDigitalAccountPaymentFlow(String str, int i) {
    }

    static {
        XpDigitalAccountPaymentFlow[] xpDigitalAccountPaymentFlowArrFlutterError = FlutterError();
        ToggleMessageCompanion = xpDigitalAccountPaymentFlowArrFlutterError;
        IsEnabledMessage = EnumEntriesKt.enumEntries(xpDigitalAccountPaymentFlowArrFlutterError);
        int i = ToggleMessage + 123;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static XpDigitalAccountPaymentFlow valueOf(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return (XpDigitalAccountPaymentFlow) Enum.valueOf(XpDigitalAccountPaymentFlow.class, str);
        }
        throw null;
    }

    public static XpDigitalAccountPaymentFlow[] values() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        XpDigitalAccountPaymentFlow[] xpDigitalAccountPaymentFlowArr = (XpDigitalAccountPaymentFlow[]) ToggleMessageCompanion.clone();
        int i3 = Messages_gKt + 15;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return xpDigitalAccountPaymentFlowArr;
    }

    private static final /* synthetic */ XpDigitalAccountPaymentFlow[] FlutterError() {
        XpDigitalAccountPaymentFlow[] xpDigitalAccountPaymentFlowArr;
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 115;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            xpDigitalAccountPaymentFlowArr = new XpDigitalAccountPaymentFlow[3];
            xpDigitalAccountPaymentFlowArr[1] = FlutterError;
            xpDigitalAccountPaymentFlowArr[1] = IsEnabledMessageCompanion;
            xpDigitalAccountPaymentFlowArr[2] = ColorUtils;
            xpDigitalAccountPaymentFlowArr[4] = ColorUtilsCompanion;
        } else {
            xpDigitalAccountPaymentFlowArr = new XpDigitalAccountPaymentFlow[]{FlutterError, IsEnabledMessageCompanion, ColorUtils, ColorUtilsCompanion};
        }
        int i4 = i2 + 105;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return xpDigitalAccountPaymentFlowArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

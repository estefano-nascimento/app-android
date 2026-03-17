package br.com.xpinc.plugin.xpscanner;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import com.dynatrace.android.agent.Global;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Lbr/com/xpinc/plugin/xpscanner/XPScannerErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtils", "FlutterError", "IsEnabledMessageCompanion", "IsEnabledMessage", "ColorUtilsCompanion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class XPScannerErrorType {
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    public static final XPScannerErrorType ColorUtils = new XPScannerErrorType(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, 0);
    public static final XPScannerErrorType FlutterError = new XPScannerErrorType("missingPermission", 1);
    public static final XPScannerErrorType IsEnabledMessageCompanion = new XPScannerErrorType("runtimeError", 2);
    public static final XPScannerErrorType IsEnabledMessage = new XPScannerErrorType("invalidBarcodeSize", 3);
    public static final XPScannerErrorType ColorUtilsCompanion = new XPScannerErrorType(Global.UNKNOWN, 4);
    private static final /* synthetic */ XPScannerErrorType[] WakelockPlusApiCompanion = IsEnabledMessageCompanion();

    private XPScannerErrorType(String str, int i) {
    }

    static {
        int i = ToggleMessageCompanion + 61;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static XPScannerErrorType[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        XPScannerErrorType[] xPScannerErrorTypeArr = (XPScannerErrorType[]) WakelockPlusApiCompanion.clone();
        int i4 = WakelockPlusApi + 77;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return xPScannerErrorTypeArr;
        }
        throw null;
    }

    public static XPScannerErrorType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 103;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        XPScannerErrorType xPScannerErrorType = (XPScannerErrorType) Enum.valueOf(XPScannerErrorType.class, str);
        int i4 = WakelockPlusApi + 95;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return xPScannerErrorType;
    }

    private static final /* synthetic */ XPScannerErrorType[] IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 71;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        XPScannerErrorType[] xPScannerErrorTypeArr = {ColorUtils, FlutterError, IsEnabledMessageCompanion, IsEnabledMessage, ColorUtilsCompanion};
        int i5 = i2 + 17;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return xPScannerErrorTypeArr;
    }
}

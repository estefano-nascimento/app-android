package br.com.xpinc.plugin.xpscanner;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/plugin/xpscanner/XPScannerActionFeedback;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "ColorUtils"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class XPScannerActionFeedback {
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    public static final XPScannerActionFeedback ColorUtilsCompanion = new XPScannerActionFeedback("noOp", 0);
    public static final XPScannerActionFeedback IsEnabledMessageCompanion = new XPScannerActionFeedback("navigate", 1);
    public static final XPScannerActionFeedback ColorUtils = new XPScannerActionFeedback("close", 2);
    private static final /* synthetic */ XPScannerActionFeedback[] FlutterError = IsEnabledMessageCompanion();

    private XPScannerActionFeedback(String str, int i) {
    }

    static {
        int i = ToggleMessageCompanion + 11;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static XPScannerActionFeedback[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        XPScannerActionFeedback[] xPScannerActionFeedbackArr = FlutterError;
        if (i3 == 0) {
            return (XPScannerActionFeedback[]) xPScannerActionFeedbackArr.clone();
        }
        int i4 = 65 / 0;
        return (XPScannerActionFeedback[]) xPScannerActionFeedbackArr.clone();
    }

    public static XPScannerActionFeedback valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        XPScannerActionFeedback xPScannerActionFeedback = (XPScannerActionFeedback) Enum.valueOf(XPScannerActionFeedback.class, str);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 91;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return xPScannerActionFeedback;
    }

    private static final /* synthetic */ XPScannerActionFeedback[] IsEnabledMessageCompanion() {
        XPScannerActionFeedback[] xPScannerActionFeedbackArr;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 9;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            xPScannerActionFeedbackArr = new XPScannerActionFeedback[5];
            xPScannerActionFeedbackArr[0] = ColorUtilsCompanion;
            xPScannerActionFeedbackArr[1] = IsEnabledMessageCompanion;
            xPScannerActionFeedbackArr[2] = ColorUtils;
        } else {
            xPScannerActionFeedbackArr = new XPScannerActionFeedback[]{ColorUtilsCompanion, IsEnabledMessageCompanion, ColorUtils};
        }
        int i4 = i3 + 3;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return xPScannerActionFeedbackArr;
    }
}

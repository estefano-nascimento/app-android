package br.com.xpinc.mobile.commons.webview.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/webview/presentation/WebViewStatus;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessage", "ColorUtilsCompanion", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WebViewStatus {
    private static final /* synthetic */ EnumEntries ColorUtils;
    private static final /* synthetic */ WebViewStatus[] FlutterError;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    public static final WebViewStatus IsEnabledMessage = new WebViewStatus("Loading", 0);
    public static final WebViewStatus ColorUtilsCompanion = new WebViewStatus("Normal", 1);
    public static final WebViewStatus IsEnabledMessageCompanion = new WebViewStatus("Retry", 2);

    private WebViewStatus(String str, int i) {
    }

    static {
        WebViewStatus[] webViewStatusArrIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        FlutterError = webViewStatusArrIsEnabledMessageCompanion;
        ColorUtils = EnumEntriesKt.enumEntries(webViewStatusArrIsEnabledMessageCompanion);
        int i = ToggleMessage + 49;
        Messages_gKt = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static WebViewStatus valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 7;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        WebViewStatus webViewStatus = (WebViewStatus) Enum.valueOf(WebViewStatus.class, str);
        int i4 = WakelockPlusApi + 77;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return webViewStatus;
    }

    public static WebViewStatus[] values() {
        WebViewStatus[] webViewStatusArr;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            webViewStatusArr = (WebViewStatus[]) FlutterError.clone();
            int i3 = 29 / 0;
        } else {
            webViewStatusArr = (WebViewStatus[]) FlutterError.clone();
        }
        int i4 = WakelockPlusApiCompanion + 81;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return webViewStatusArr;
        }
        throw null;
    }

    private static final /* synthetic */ WebViewStatus[] IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 117;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        WebViewStatus[] webViewStatusArr = {IsEnabledMessage, ColorUtilsCompanion, IsEnabledMessageCompanion};
        int i5 = i2 + 111;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return webViewStatusArr;
    }
}

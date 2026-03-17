package br.com.xpinc.soma.chart.barchart.vo;

import com.samsung.android.sdk.samsungpay.v2.card.Card;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineState;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtils", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBarChartLineState {
    private static int ColorUtilsCompanion = 0;
    private static final /* synthetic */ EnumEntries IsEnabledMessage;
    private static final /* synthetic */ SomaBarChartLineState[] IsEnabledMessageCompanion;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    public static final SomaBarChartLineState ColorUtils = new SomaBarChartLineState(Card.ACTIVE, 0);
    public static final SomaBarChartLineState FlutterError = new SomaBarChartLineState("DISABLED", 1);

    private SomaBarChartLineState(String str, int i) {
    }

    static {
        SomaBarChartLineState[] somaBarChartLineStateArrColorUtils = ColorUtils();
        IsEnabledMessageCompanion = somaBarChartLineStateArrColorUtils;
        IsEnabledMessage = EnumEntriesKt.enumEntries(somaBarChartLineStateArrColorUtils);
        int i = WakelockPlusApiCompanion + 39;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static SomaBarChartLineState valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        SomaBarChartLineState somaBarChartLineState = (SomaBarChartLineState) Enum.valueOf(SomaBarChartLineState.class, str);
        int i4 = WakelockPlusApi + 89;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaBarChartLineState;
    }

    public static SomaBarChartLineState[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        SomaBarChartLineState[] somaBarChartLineStateArr = (SomaBarChartLineState[]) IsEnabledMessageCompanion.clone();
        int i3 = WakelockPlusApi + 115;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return somaBarChartLineStateArr;
    }

    private static final /* synthetic */ SomaBarChartLineState[] ColorUtils() {
        SomaBarChartLineState[] somaBarChartLineStateArr;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        if (i2 % 2 == 0) {
            somaBarChartLineStateArr = new SomaBarChartLineState[5];
            somaBarChartLineStateArr[1] = ColorUtils;
            somaBarChartLineStateArr[1] = FlutterError;
        } else {
            somaBarChartLineStateArr = new SomaBarChartLineState[]{ColorUtils, FlutterError};
        }
        int i4 = i3 + 91;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaBarChartLineStateArr;
    }
}

package br.com.xpinc.stock.trading.newturbotrade.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradeItemOptions;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtils", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTurboTradeItemOptions {
    private static int ColorUtilsCompanion = 0;
    private static final /* synthetic */ StockTurboTradeItemOptions[] FlutterError;
    private static final /* synthetic */ EnumEntries IsEnabledMessage;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    public static final StockTurboTradeItemOptions ColorUtils = new StockTurboTradeItemOptions("BOOKING", 0);
    public static final StockTurboTradeItemOptions IsEnabledMessageCompanion = new StockTurboTradeItemOptions("CHARACTERISTICS", 1);

    private StockTurboTradeItemOptions(String str, int i) {
    }

    static {
        StockTurboTradeItemOptions[] stockTurboTradeItemOptionsArrColorUtilsCompanion = ColorUtilsCompanion();
        FlutterError = stockTurboTradeItemOptionsArrColorUtilsCompanion;
        IsEnabledMessage = EnumEntriesKt.enumEntries(stockTurboTradeItemOptionsArrColorUtilsCompanion);
        int i = Messages_gKt + 113;
        ToggleMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 95 / 0;
        }
    }

    public static StockTurboTradeItemOptions valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        StockTurboTradeItemOptions stockTurboTradeItemOptions = (StockTurboTradeItemOptions) Enum.valueOf(StockTurboTradeItemOptions.class, str);
        int i4 = ColorUtilsCompanion + 45;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return stockTurboTradeItemOptions;
    }

    public static StockTurboTradeItemOptions[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTurboTradeItemOptions[] stockTurboTradeItemOptionsArr = (StockTurboTradeItemOptions[]) FlutterError.clone();
        int i4 = ColorUtilsCompanion + 115;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTurboTradeItemOptionsArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ StockTurboTradeItemOptions[] ColorUtilsCompanion() {
        StockTurboTradeItemOptions[] stockTurboTradeItemOptionsArr;
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 85;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            stockTurboTradeItemOptionsArr = new StockTurboTradeItemOptions[4];
            stockTurboTradeItemOptionsArr[1] = ColorUtils;
            stockTurboTradeItemOptionsArr[0] = IsEnabledMessageCompanion;
        } else {
            stockTurboTradeItemOptionsArr = new StockTurboTradeItemOptions[]{ColorUtils, IsEnabledMessageCompanion};
        }
        int i4 = i2 + 45;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTurboTradeItemOptionsArr;
    }
}

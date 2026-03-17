package br.com.xpinc.stock.trading.stoptrading.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/domain/model/StockTradingStopType;", "", "<init>", "(Ljava/lang/String;I)V", "START", "START_HIGH_LOW", "STOP_LOSS", "STOP_GAIN_LOSS", "STOP_AT_EXCHANGE"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingStopType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StockTradingStopType[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    public static final StockTradingStopType START = new StockTradingStopType("START", 0);
    public static final StockTradingStopType START_HIGH_LOW = new StockTradingStopType("START_HIGH_LOW", 1);
    public static final StockTradingStopType STOP_LOSS = new StockTradingStopType("STOP_LOSS", 2);
    public static final StockTradingStopType STOP_GAIN_LOSS = new StockTradingStopType("STOP_GAIN_LOSS", 3);
    public static final StockTradingStopType STOP_AT_EXCHANGE = new StockTradingStopType("STOP_AT_EXCHANGE", 4);

    private StockTradingStopType(String str, int i) {
    }

    static {
        StockTradingStopType[] stockTradingStopTypeArr$values = $values();
        $VALUES = stockTradingStopTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(stockTradingStopTypeArr$values);
        int i = ColorUtils + 79;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static StockTradingStopType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockTradingStopType stockTradingStopType = (StockTradingStopType) Enum.valueOf(StockTradingStopType.class, str);
        int i4 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingStopType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockTradingStopType[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (StockTradingStopType[]) $VALUES.clone();
        }
        throw null;
    }

    public static EnumEntries<StockTradingStopType> getEntries() {
        EnumEntries<StockTradingStopType> enumEntries;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            enumEntries = $ENTRIES;
            int i4 = 24 / 0;
        } else {
            enumEntries = $ENTRIES;
        }
        int i5 = i3 + 17;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return enumEntries;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ StockTradingStopType[] $values() {
        StockTradingStopType[] stockTradingStopTypeArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            stockTradingStopTypeArr = new StockTradingStopType[3];
            stockTradingStopTypeArr[1] = START;
            stockTradingStopTypeArr[1] = START_HIGH_LOW;
            stockTradingStopTypeArr[2] = STOP_LOSS;
            stockTradingStopTypeArr[3] = STOP_GAIN_LOSS;
            stockTradingStopTypeArr[4] = STOP_AT_EXCHANGE;
        } else {
            stockTradingStopTypeArr = new StockTradingStopType[]{START, START_HIGH_LOW, STOP_LOSS, STOP_GAIN_LOSS, STOP_AT_EXCHANGE};
        }
        int i4 = i3 + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingStopTypeArr;
    }
}

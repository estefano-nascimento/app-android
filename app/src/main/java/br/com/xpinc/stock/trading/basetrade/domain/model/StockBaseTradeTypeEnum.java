package br.com.xpinc.stock.trading.basetrade.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/domain/model/StockBaseTradeTypeEnum;", "", "<init>", "(Ljava/lang/String;I)V", "UNDEFINED", "SIMPLE_TRADING", "MARKET_TRADING", "TURBO_TRADING", "TERM_TRADING", "STOP_LOSS_TRADING"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockBaseTradeTypeEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StockBaseTradeTypeEnum[] $VALUES;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    public static final StockBaseTradeTypeEnum UNDEFINED = new StockBaseTradeTypeEnum("UNDEFINED", 0);
    public static final StockBaseTradeTypeEnum SIMPLE_TRADING = new StockBaseTradeTypeEnum("SIMPLE_TRADING", 1);
    public static final StockBaseTradeTypeEnum MARKET_TRADING = new StockBaseTradeTypeEnum("MARKET_TRADING", 2);
    public static final StockBaseTradeTypeEnum TURBO_TRADING = new StockBaseTradeTypeEnum("TURBO_TRADING", 3);
    public static final StockBaseTradeTypeEnum TERM_TRADING = new StockBaseTradeTypeEnum("TERM_TRADING", 4);
    public static final StockBaseTradeTypeEnum STOP_LOSS_TRADING = new StockBaseTradeTypeEnum("STOP_LOSS_TRADING", 5);

    private StockBaseTradeTypeEnum(String str, int i) {
    }

    static {
        StockBaseTradeTypeEnum[] stockBaseTradeTypeEnumArr$values = $values();
        $VALUES = stockBaseTradeTypeEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(stockBaseTradeTypeEnumArr$values);
        int i = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static StockBaseTradeTypeEnum valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (StockBaseTradeTypeEnum) Enum.valueOf(StockBaseTradeTypeEnum.class, str);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockBaseTradeTypeEnum[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockBaseTradeTypeEnum[] stockBaseTradeTypeEnumArr = (StockBaseTradeTypeEnum[]) $VALUES.clone();
        int i4 = IsEnabledMessage + 43;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 54 / 0;
        }
        return stockBaseTradeTypeEnumArr;
    }

    public static EnumEntries<StockBaseTradeTypeEnum> getEntries() {
        EnumEntries<StockBaseTradeTypeEnum> enumEntries;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            enumEntries = $ENTRIES;
            int i4 = 44 / 0;
        } else {
            enumEntries = $ENTRIES;
        }
        int i5 = i3 + 15;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return enumEntries;
        }
        throw null;
    }

    private static final /* synthetic */ StockBaseTradeTypeEnum[] $values() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return new StockBaseTradeTypeEnum[]{UNDEFINED, SIMPLE_TRADING, MARKET_TRADING, TURBO_TRADING, TERM_TRADING, STOP_LOSS_TRADING};
        }
        StockBaseTradeTypeEnum[] stockBaseTradeTypeEnumArr = new StockBaseTradeTypeEnum[90];
        stockBaseTradeTypeEnumArr[1] = UNDEFINED;
        stockBaseTradeTypeEnumArr[1] = SIMPLE_TRADING;
        stockBaseTradeTypeEnumArr[2] = MARKET_TRADING;
        stockBaseTradeTypeEnumArr[3] = TURBO_TRADING;
        stockBaseTradeTypeEnumArr[5] = TERM_TRADING;
        stockBaseTradeTypeEnumArr[2] = STOP_LOSS_TRADING;
        return stockBaseTradeTypeEnumArr;
    }
}

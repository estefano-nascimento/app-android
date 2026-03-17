package br.com.xpinc.stock.trading.externalorder.presentation.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n"}, d2 = {"Lbr/com/xpinc/stock/trading/externalorder/presentation/model/StockTradingExternalOrderStatus;", "", "", "response", "<init>", "(Ljava/lang/String;IZ)V", "Z", "getResponse", "()Z", "REJECTED", "APPROVED"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingExternalOrderStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StockTradingExternalOrderStatus[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final boolean response;
    public static final StockTradingExternalOrderStatus REJECTED = new StockTradingExternalOrderStatus("REJECTED", 0, false);
    public static final StockTradingExternalOrderStatus APPROVED = new StockTradingExternalOrderStatus("APPROVED", 1, true);

    private StockTradingExternalOrderStatus(String str, int i, boolean z) {
        this.response = z;
    }

    static {
        StockTradingExternalOrderStatus[] stockTradingExternalOrderStatusArr$values = $values();
        $VALUES = stockTradingExternalOrderStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(stockTradingExternalOrderStatusArr$values);
        int i = FlutterError + 87;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static StockTradingExternalOrderStatus valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return (StockTradingExternalOrderStatus) Enum.valueOf(StockTradingExternalOrderStatus.class, str);
        }
        throw null;
    }

    public static StockTradingExternalOrderStatus[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        StockTradingExternalOrderStatus[] stockTradingExternalOrderStatusArr = (StockTradingExternalOrderStatus[]) $VALUES.clone();
        int i3 = ColorUtils + 73;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 49 / 0;
        }
        return stockTradingExternalOrderStatusArr;
    }

    public final boolean getResponse() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.response;
        if (i3 == 0) {
            int i4 = 44 / 0;
        }
        return z;
    }

    public static EnumEntries<StockTradingExternalOrderStatus> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        EnumEntries<StockTradingExternalOrderStatus> enumEntries = $ENTRIES;
        int i4 = i3 + 47;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 82 / 0;
        }
        return enumEntries;
    }

    private static final /* synthetic */ StockTradingExternalOrderStatus[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        ColorUtils = i2 % 128;
        StockTradingExternalOrderStatus[] stockTradingExternalOrderStatusArr = new StockTradingExternalOrderStatus[2];
        if (i2 % 2 != 0) {
            stockTradingExternalOrderStatusArr[1] = REJECTED;
            stockTradingExternalOrderStatusArr[1] = APPROVED;
        } else {
            stockTradingExternalOrderStatusArr[0] = REJECTED;
            stockTradingExternalOrderStatusArr[1] = APPROVED;
        }
        return stockTradingExternalOrderStatusArr;
    }
}

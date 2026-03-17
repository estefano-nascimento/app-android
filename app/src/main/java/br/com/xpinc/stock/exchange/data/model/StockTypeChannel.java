package br.com.xpinc.stock.exchange.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/model/StockTypeChannel;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "QUOTE", "ORDER"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTypeChannel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StockTypeChannel[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final int code;
    public static final StockTypeChannel QUOTE = new StockTypeChannel("QUOTE", 0, 0);
    public static final StockTypeChannel ORDER = new StockTypeChannel("ORDER", 1, 1);

    private StockTypeChannel(String str, int i, int i2) {
        this.code = i2;
    }

    static {
        StockTypeChannel[] stockTypeChannelArr$values = $values();
        $VALUES = stockTypeChannelArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(stockTypeChannelArr$values);
        int i = ColorUtilsCompanion + 89;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockTypeChannel valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockTypeChannel stockTypeChannel = (StockTypeChannel) Enum.valueOf(StockTypeChannel.class, str);
        int i4 = FlutterError + 125;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockTypeChannel;
    }

    public static StockTypeChannel[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return (StockTypeChannel[]) $VALUES.clone();
        }
        throw null;
    }

    public final int getCode() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 91;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.code;
        int i5 = i2 + 67;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public static EnumEntries<StockTypeChannel> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return $ENTRIES;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ StockTypeChannel[] $values() {
        StockTypeChannel[] stockTypeChannelArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 123;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            stockTypeChannelArr = new StockTypeChannel[4];
            stockTypeChannelArr[1] = QUOTE;
            stockTypeChannelArr[0] = ORDER;
        } else {
            stockTypeChannelArr = new StockTypeChannel[]{QUOTE, ORDER};
        }
        int i4 = i2 + 87;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTypeChannelArr;
        }
        throw null;
    }
}

package br.com.xpinc.stock.exchange.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "", "<init>", "(Ljava/lang/String;I)V", "DAY", "GOOD_TILL_CANCEL", "IMEDIATE_OR_CANCEL", "FILL_OR_KILL", "GOOD_TILL_DATE", "AT_THE_CLOSE", "AT_THE_OPENING", "GOOD_TILL_CROSSING"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OrderTimeInForce {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OrderTimeInForce[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    public static final OrderTimeInForce DAY = new OrderTimeInForce("DAY", 0);
    public static final OrderTimeInForce GOOD_TILL_CANCEL = new OrderTimeInForce("GOOD_TILL_CANCEL", 1);
    public static final OrderTimeInForce IMEDIATE_OR_CANCEL = new OrderTimeInForce("IMEDIATE_OR_CANCEL", 2);
    public static final OrderTimeInForce FILL_OR_KILL = new OrderTimeInForce("FILL_OR_KILL", 3);
    public static final OrderTimeInForce GOOD_TILL_DATE = new OrderTimeInForce("GOOD_TILL_DATE", 4);
    public static final OrderTimeInForce AT_THE_CLOSE = new OrderTimeInForce("AT_THE_CLOSE", 5);
    public static final OrderTimeInForce AT_THE_OPENING = new OrderTimeInForce("AT_THE_OPENING", 6);
    public static final OrderTimeInForce GOOD_TILL_CROSSING = new OrderTimeInForce("GOOD_TILL_CROSSING", 7);

    private OrderTimeInForce(String str, int i) {
    }

    static {
        OrderTimeInForce[] orderTimeInForceArr$values = $values();
        $VALUES = orderTimeInForceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(orderTimeInForceArr$values);
        int i = IsEnabledMessage + 117;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static OrderTimeInForce valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        OrderTimeInForce orderTimeInForce = (OrderTimeInForce) Enum.valueOf(OrderTimeInForce.class, str);
        int i4 = ColorUtilsCompanion + 69;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return orderTimeInForce;
    }

    public static OrderTimeInForce[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return (OrderTimeInForce[]) $VALUES.clone();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<OrderTimeInForce> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 73;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<OrderTimeInForce> enumEntries = $ENTRIES;
        int i5 = i2 + 45;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ OrderTimeInForce[] $values() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 23;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        OrderTimeInForce[] orderTimeInForceArr = {DAY, GOOD_TILL_CANCEL, IMEDIATE_OR_CANCEL, FILL_OR_KILL, GOOD_TILL_DATE, AT_THE_CLOSE, AT_THE_OPENING, GOOD_TILL_CROSSING};
        int i5 = i2 + 111;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return orderTimeInForceArr;
        }
        throw null;
    }
}

package rico.com.br.library.bull.socketsdk.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Companion", "DAY", "GOOD_TILL_CANCEL", "IMEDIATE_OR_CANCEL", "FILL_OR_KILL", "GOOD_TILL_DATE"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OrderTimeInForce {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OrderTimeInForce[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int code;
    public static final OrderTimeInForce DAY = new OrderTimeInForce("DAY", 0, 48);
    public static final OrderTimeInForce GOOD_TILL_CANCEL = new OrderTimeInForce("GOOD_TILL_CANCEL", 1, 49);
    public static final OrderTimeInForce IMEDIATE_OR_CANCEL = new OrderTimeInForce("IMEDIATE_OR_CANCEL", 2, 51);
    public static final OrderTimeInForce FILL_OR_KILL = new OrderTimeInForce("FILL_OR_KILL", 3, 52);
    public static final OrderTimeInForce GOOD_TILL_DATE = new OrderTimeInForce("GOOD_TILL_DATE", 4, 54);

    private OrderTimeInForce(String str, int i, int i2) {
        this.code = i2;
    }

    static {
        OrderTimeInForce[] orderTimeInForceArr$values = $values();
        $VALUES = orderTimeInForceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(orderTimeInForceArr$values);
        INSTANCE = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce$Companion;", "", "<init>", "()V", "", "value", "Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;", "getValue", "(I)Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public final OrderTimeInForce getValue(int value) {
            return value == OrderTimeInForce.GOOD_TILL_CANCEL.getCode() ? OrderTimeInForce.GOOD_TILL_CANCEL : value == OrderTimeInForce.IMEDIATE_OR_CANCEL.getCode() ? OrderTimeInForce.IMEDIATE_OR_CANCEL : value == OrderTimeInForce.FILL_OR_KILL.getCode() ? OrderTimeInForce.FILL_OR_KILL : value == OrderTimeInForce.GOOD_TILL_DATE.getCode() ? OrderTimeInForce.GOOD_TILL_DATE : OrderTimeInForce.DAY;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static OrderTimeInForce valueOf(String str) {
        return (OrderTimeInForce) Enum.valueOf(OrderTimeInForce.class, str);
    }

    public static OrderTimeInForce[] values() {
        return (OrderTimeInForce[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }

    @JvmStatic
    public static final OrderTimeInForce getValue(int i) {
        return INSTANCE.getValue(i);
    }

    public static EnumEntries<OrderTimeInForce> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ OrderTimeInForce[] $values() {
        return new OrderTimeInForce[]{DAY, GOOD_TILL_CANCEL, IMEDIATE_OR_CANCEL, FILL_OR_KILL, GOOD_TILL_DATE};
    }
}

package rico.com.br.library.bull.socketsdk.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Companion", "UNKNOWN", "REGULAR", "STOP_START", "STOP_START_GAIN", "STRATEGIC", "LONG_SHORT", "TRAILING_STOP"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OrderTicket {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OrderTicket[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int code;
    public static final OrderTicket UNKNOWN = new OrderTicket("UNKNOWN", 0, 0);
    public static final OrderTicket REGULAR = new OrderTicket("REGULAR", 1, 1);
    public static final OrderTicket STOP_START = new OrderTicket("STOP_START", 2, 2);
    public static final OrderTicket STOP_START_GAIN = new OrderTicket("STOP_START_GAIN", 3, 3);
    public static final OrderTicket STRATEGIC = new OrderTicket("STRATEGIC", 4, 4);
    public static final OrderTicket LONG_SHORT = new OrderTicket("LONG_SHORT", 5, 5);
    public static final OrderTicket TRAILING_STOP = new OrderTicket("TRAILING_STOP", 6, 6);

    private OrderTicket(String str, int i, int i2) {
        this.code = i2;
    }

    static {
        OrderTicket[] orderTicketArr$values = $values();
        $VALUES = orderTicketArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(orderTicketArr$values);
        INSTANCE = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket$Companion;", "", "<init>", "()V", "", "value", "Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;", "getValue", "(I)Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public final OrderTicket getValue(int value) {
            OrderTicket orderTicket;
            OrderTicket[] orderTicketArrValues = OrderTicket.values();
            int length = orderTicketArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    orderTicket = null;
                    break;
                }
                orderTicket = orderTicketArrValues[i];
                if (orderTicket.getCode() == value) {
                    break;
                }
                i++;
            }
            return orderTicket == null ? OrderTicket.UNKNOWN : orderTicket;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static OrderTicket valueOf(String str) {
        return (OrderTicket) Enum.valueOf(OrderTicket.class, str);
    }

    public static OrderTicket[] values() {
        return (OrderTicket[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }

    @JvmStatic
    public static final OrderTicket getValue(int i) {
        return INSTANCE.getValue(i);
    }

    public static EnumEntries<OrderTicket> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ OrderTicket[] $values() {
        return new OrderTicket[]{UNKNOWN, REGULAR, STOP_START, STOP_START_GAIN, STRATEGIC, LONG_SHORT, TRAILING_STOP};
    }
}

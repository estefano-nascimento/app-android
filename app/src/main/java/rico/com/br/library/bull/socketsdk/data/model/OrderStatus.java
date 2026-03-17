package rico.com.br.library.bull.socketsdk.data.model;

import com.samsung.android.sdk.samsungpay.v2.card.Card;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b!\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/OrderStatus;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Companion", "NONE", "PENDING_NEW", "PERFORM_INTEGRED", "CANCELED", "PARTIALLY_FILLED", "PENDENT", "REJECTED", "PERFORM_CANCEL", "PENDING_CANCEL", "WAITING", "WAITING_OMS", "WAITING_AUTORIZATION", "SCHEDULE", "ACCEPTED_FOR_BIDDING", "PENDING_REPLACE", "ANNULLED", Card.SUSPENDED, Card.EXPIRED, "STOPPED", "MODIFIED_SCHEDULE", "CANCEL_SCHEDULE", "STRATEGIC", "CONFIRMATION", "CONFIRMATION_RECEIVED", "EXECUTE_CANCELED", "TRAILING_STOP_CASE"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OrderStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OrderStatus[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int code;
    public static final OrderStatus NONE = new OrderStatus("NONE", 0, 0);
    public static final OrderStatus PENDING_NEW = new OrderStatus("PENDING_NEW", 1, 1);
    public static final OrderStatus PERFORM_INTEGRED = new OrderStatus("PERFORM_INTEGRED", 2, 2);
    public static final OrderStatus CANCELED = new OrderStatus("CANCELED", 3, 3);
    public static final OrderStatus PARTIALLY_FILLED = new OrderStatus("PARTIALLY_FILLED", 4, 4);
    public static final OrderStatus PENDENT = new OrderStatus("PENDENT", 5, 5);
    public static final OrderStatus REJECTED = new OrderStatus("REJECTED", 6, 6);
    public static final OrderStatus PERFORM_CANCEL = new OrderStatus("PERFORM_CANCEL", 7, 7);
    public static final OrderStatus PENDING_CANCEL = new OrderStatus("PENDING_CANCEL", 8, 8);
    public static final OrderStatus WAITING = new OrderStatus("WAITING", 9, 9);
    public static final OrderStatus WAITING_OMS = new OrderStatus("WAITING_OMS", 10, 10);
    public static final OrderStatus WAITING_AUTORIZATION = new OrderStatus("WAITING_AUTORIZATION", 11, 11);
    public static final OrderStatus SCHEDULE = new OrderStatus("SCHEDULE", 12, 12);
    public static final OrderStatus ACCEPTED_FOR_BIDDING = new OrderStatus("ACCEPTED_FOR_BIDDING", 13, 13);
    public static final OrderStatus PENDING_REPLACE = new OrderStatus("PENDING_REPLACE", 14, 14);
    public static final OrderStatus ANNULLED = new OrderStatus("ANNULLED", 15, 15);
    public static final OrderStatus SUSPENDED = new OrderStatus(Card.SUSPENDED, 16, 16);
    public static final OrderStatus EXPIRED = new OrderStatus(Card.EXPIRED, 17, 17);
    public static final OrderStatus STOPPED = new OrderStatus("STOPPED", 18, 18);
    public static final OrderStatus MODIFIED_SCHEDULE = new OrderStatus("MODIFIED_SCHEDULE", 19, 19);
    public static final OrderStatus CANCEL_SCHEDULE = new OrderStatus("CANCEL_SCHEDULE", 20, 20);
    public static final OrderStatus STRATEGIC = new OrderStatus("STRATEGIC", 21, 21);
    public static final OrderStatus CONFIRMATION = new OrderStatus("CONFIRMATION", 22, 22);
    public static final OrderStatus CONFIRMATION_RECEIVED = new OrderStatus("CONFIRMATION_RECEIVED", 23, 23);
    public static final OrderStatus EXECUTE_CANCELED = new OrderStatus("EXECUTE_CANCELED", 24, 24);
    public static final OrderStatus TRAILING_STOP_CASE = new OrderStatus("TRAILING_STOP_CASE", 25, 25);

    private OrderStatus(String str, int i, int i2) {
        this.code = i2;
    }

    static {
        OrderStatus[] orderStatusArr$values = $values();
        $VALUES = orderStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(orderStatusArr$values);
        INSTANCE = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/OrderStatus$Companion;", "", "<init>", "()V", "", "value", "Lrico/com/br/library/bull/socketsdk/data/model/OrderStatus;", "getValue", "(I)Lrico/com/br/library/bull/socketsdk/data/model/OrderStatus;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public final OrderStatus getValue(int value) {
            return value == OrderStatus.PENDING_NEW.getCode() ? OrderStatus.PENDING_NEW : value == OrderStatus.PERFORM_INTEGRED.getCode() ? OrderStatus.PERFORM_INTEGRED : value == OrderStatus.CANCELED.getCode() ? OrderStatus.CANCELED : value == OrderStatus.PARTIALLY_FILLED.getCode() ? OrderStatus.PARTIALLY_FILLED : value == OrderStatus.PENDENT.getCode() ? OrderStatus.PENDENT : value == OrderStatus.REJECTED.getCode() ? OrderStatus.REJECTED : value == OrderStatus.PERFORM_CANCEL.getCode() ? OrderStatus.PERFORM_CANCEL : value == OrderStatus.PENDING_CANCEL.getCode() ? OrderStatus.PENDING_CANCEL : value == OrderStatus.WAITING.getCode() ? OrderStatus.WAITING : value == OrderStatus.WAITING_OMS.getCode() ? OrderStatus.WAITING_OMS : value == OrderStatus.WAITING_AUTORIZATION.getCode() ? OrderStatus.WAITING_AUTORIZATION : value == OrderStatus.SCHEDULE.getCode() ? OrderStatus.SCHEDULE : value == OrderStatus.ACCEPTED_FOR_BIDDING.getCode() ? OrderStatus.ACCEPTED_FOR_BIDDING : value == OrderStatus.PENDING_REPLACE.getCode() ? OrderStatus.PENDING_REPLACE : value == OrderStatus.ANNULLED.getCode() ? OrderStatus.ANNULLED : value == OrderStatus.SUSPENDED.getCode() ? OrderStatus.SUSPENDED : value == OrderStatus.EXPIRED.getCode() ? OrderStatus.EXPIRED : value == OrderStatus.STOPPED.getCode() ? OrderStatus.STOPPED : value == OrderStatus.MODIFIED_SCHEDULE.getCode() ? OrderStatus.MODIFIED_SCHEDULE : value == OrderStatus.CANCEL_SCHEDULE.getCode() ? OrderStatus.CANCEL_SCHEDULE : value == OrderStatus.STRATEGIC.getCode() ? OrderStatus.STRATEGIC : value == OrderStatus.CONFIRMATION.getCode() ? OrderStatus.CONFIRMATION : value == OrderStatus.CONFIRMATION_RECEIVED.getCode() ? OrderStatus.CONFIRMATION_RECEIVED : value == OrderStatus.EXECUTE_CANCELED.getCode() ? OrderStatus.EXECUTE_CANCELED : value == OrderStatus.TRAILING_STOP_CASE.getCode() ? OrderStatus.TRAILING_STOP_CASE : OrderStatus.NONE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static OrderStatus valueOf(String str) {
        return (OrderStatus) Enum.valueOf(OrderStatus.class, str);
    }

    public static OrderStatus[] values() {
        return (OrderStatus[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }

    @JvmStatic
    public static final OrderStatus getValue(int i) {
        return INSTANCE.getValue(i);
    }

    public static EnumEntries<OrderStatus> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ OrderStatus[] $values() {
        return new OrderStatus[]{NONE, PENDING_NEW, PERFORM_INTEGRED, CANCELED, PARTIALLY_FILLED, PENDENT, REJECTED, PERFORM_CANCEL, PENDING_CANCEL, WAITING, WAITING_OMS, WAITING_AUTORIZATION, SCHEDULE, ACCEPTED_FOR_BIDDING, PENDING_REPLACE, ANNULLED, SUSPENDED, EXPIRED, STOPPED, MODIFIED_SCHEDULE, CANCEL_SCHEDULE, STRATEGIC, CONFIRMATION, CONFIRMATION_RECEIVED, EXECUTE_CANCELED, TRAILING_STOP_CASE};
    }
}

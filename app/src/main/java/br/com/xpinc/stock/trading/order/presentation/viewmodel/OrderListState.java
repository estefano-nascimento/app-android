package br.com.xpinc.stock.trading.order.presentation.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/OrderListState;", "", "<init>", "()V", "Loading", "Error", "ExpiredSession", "Empty", "UpdateOrder", "UpdatePush", "Success", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/OrderListState$Empty;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/OrderListState$Error;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/OrderListState$ExpiredSession;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/OrderListState$Loading;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/OrderListState$Success;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/OrderListState$UpdateOrder;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/OrderListState$UpdatePush;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class OrderListState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/OrderListState$Loading;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/OrderListState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends OrderListState {
        private static int ColorUtils = 1;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage;

        private Loading() {
            super(null);
        }

        static {
            int i = ColorUtils + 21;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private OrderListState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/OrderListState$Error;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/OrderListState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends OrderListState {
        private static int ColorUtilsCompanion = 0;
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessageCompanion = 1;

        private Error() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 67;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/OrderListState$ExpiredSession;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/OrderListState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ExpiredSession extends OrderListState {
        private static int FlutterError = 1;
        public static final ExpiredSession INSTANCE = new ExpiredSession();
        private static int IsEnabledMessage;

        private ExpiredSession() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 27;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/OrderListState$Empty;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/OrderListState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Empty extends OrderListState {
        private static int ColorUtilsCompanion = 0;
        public static final Empty INSTANCE = new Empty();
        private static int IsEnabledMessageCompanion = 1;

        private Empty() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 73;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/OrderListState$UpdateOrder;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/OrderListState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class UpdateOrder extends OrderListState {
        private static int ColorUtils = 1;
        private static int FlutterError;
        public static final UpdateOrder INSTANCE = new UpdateOrder();

        private UpdateOrder() {
            super(null);
        }

        static {
            int i = FlutterError + 75;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/OrderListState$UpdatePush;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/OrderListState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class UpdatePush extends OrderListState {
        private static int FlutterError = 1;
        public static final UpdatePush INSTANCE = new UpdatePush();
        private static int IsEnabledMessage;

        private UpdatePush() {
            super(null);
        }

        static {
            int i = FlutterError + 51;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/OrderListState$Success;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/OrderListState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Success extends OrderListState {
        public static final Success INSTANCE = new Success();
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Success() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 63;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ OrderListState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

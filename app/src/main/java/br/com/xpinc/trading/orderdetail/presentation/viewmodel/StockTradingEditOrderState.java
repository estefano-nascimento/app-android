package br.com.xpinc.trading.orderdetail.presentation.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingEditOrderState;", "", "<init>", "()V", "Loading", "Error", "Success", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingEditOrderState$Error;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingEditOrderState$Loading;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingEditOrderState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockTradingEditOrderState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingEditOrderState$Loading;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingEditOrderState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends StockTradingEditOrderState {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 17;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    private StockTradingEditOrderState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingEditOrderState$Error;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingEditOrderState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends StockTradingEditOrderState {
        private static int ColorUtilsCompanion = 0;
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessage = 1;

        private Error() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 11;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingEditOrderState$Success;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingEditOrderState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Success extends StockTradingEditOrderState {
        private static int FlutterError = 0;
        public static final Success INSTANCE = new Success();
        private static int IsEnabledMessage = 1;

        private Success() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 93;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    public /* synthetic */ StockTradingEditOrderState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

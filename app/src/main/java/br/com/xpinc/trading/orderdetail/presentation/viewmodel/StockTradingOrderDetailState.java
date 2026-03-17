package br.com.xpinc.trading.orderdetail.presentation.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailState;", "", "<init>", "()V", "Init", "Loading", "Error", "Success", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailState$Error;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailState$Init;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailState$Loading;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockTradingOrderDetailState {

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailState$Init;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Init extends StockTradingOrderDetailState {
        public static final Init INSTANCE = new Init();
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Init() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 23;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    private StockTradingOrderDetailState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailState$Loading;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends StockTradingOrderDetailState {
        private static int ColorUtils = 1;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessageCompanion;

        private Loading() {
            super(null);
        }

        static {
            int i = ColorUtils + 95;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailState$Error;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends StockTradingOrderDetailState {
        private static int ColorUtils = 1;
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessageCompanion;

        private Error() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 111;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                int i2 = 59 / 0;
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailState$Success;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Success extends StockTradingOrderDetailState {
        public static final Success INSTANCE = new Success();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Success() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 5;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ StockTradingOrderDetailState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

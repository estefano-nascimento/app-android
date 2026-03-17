package br.com.xpinc.trading.orderdetail.presentation.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingCancelState;", "", "<init>", "()V", "Init", "Loading", "Error", "Success", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingCancelState$Error;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingCancelState$Init;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingCancelState$Loading;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingCancelState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockTradingCancelState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingCancelState$Init;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingCancelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Init extends StockTradingCancelState {
        private static int ColorUtils = 1;
        public static final Init INSTANCE = new Init();
        private static int IsEnabledMessageCompanion;

        private Init() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 75;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    private StockTradingCancelState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingCancelState$Loading;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingCancelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends StockTradingCancelState {
        private static int FlutterError = 0;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessageCompanion = 1;

        private Loading() {
            super(null);
        }

        static {
            int i = FlutterError + 95;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingCancelState$Error;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingCancelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends StockTradingCancelState {
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Error() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 31;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingCancelState$Success;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingCancelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Success extends StockTradingCancelState {
        private static int ColorUtilsCompanion = 1;
        public static final Success INSTANCE = new Success();
        private static int IsEnabledMessageCompanion;

        private Success() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 115;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ StockTradingCancelState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

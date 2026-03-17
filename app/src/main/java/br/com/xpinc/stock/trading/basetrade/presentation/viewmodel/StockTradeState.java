package br.com.xpinc.stock.trading.basetrade.presentation.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeState;", "", "<init>", "()V", "Loading", "Error", "Success", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeState$Error;", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeState$Loading;", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockTradeState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeState$Loading;", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends StockTradeState {
        private static int ColorUtilsCompanion = 1;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessageCompanion;

        private Loading() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 29;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    private StockTradeState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeState$Error;", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends StockTradeState {
        private static int ColorUtils = 1;
        private static int FlutterError;
        public static final Error INSTANCE = new Error();

        private Error() {
            super(null);
        }

        static {
            int i = ColorUtils + 99;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeState$Success;", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Success extends StockTradeState {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        public static final Success INSTANCE = new Success();

        private Success() {
            super(null);
        }

        static {
            int i = ColorUtils + 1;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ StockTradeState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

package br.com.xpinc.stock.trading.basetrade.presentation.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeConnectionState;", "", "<init>", "()V", "Connecting", "Connected", "Disconnected", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeConnectionState$Connected;", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeConnectionState$Connecting;", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeConnectionState$Disconnected;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockTradeConnectionState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeConnectionState$Connecting;", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeConnectionState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Connecting extends StockTradeConnectionState {
        private static int ColorUtilsCompanion = 1;
        public static final Connecting INSTANCE = new Connecting();
        private static int IsEnabledMessageCompanion;

        private Connecting() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 27;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    private StockTradeConnectionState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeConnectionState$Connected;", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeConnectionState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Connected extends StockTradeConnectionState {
        private static int FlutterError = 0;
        public static final Connected INSTANCE = new Connected();
        private static int IsEnabledMessage = 1;

        private Connected() {
            super(null);
        }

        static {
            int i = FlutterError + 3;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeConnectionState$Disconnected;", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeConnectionState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Disconnected extends StockTradeConnectionState {
        private static int ColorUtilsCompanion = 0;
        public static final Disconnected INSTANCE = new Disconnected();
        private static int IsEnabledMessage = 1;

        private Disconnected() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 43;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    public /* synthetic */ StockTradeConnectionState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

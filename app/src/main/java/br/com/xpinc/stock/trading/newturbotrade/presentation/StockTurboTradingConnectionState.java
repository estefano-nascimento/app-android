package br.com.xpinc.stock.trading.newturbotrade.presentation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingConnectionState;", "", "<init>", "()V", "Connecting", "Connected", "Disconnected", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingConnectionState$Connected;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingConnectionState$Connecting;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingConnectionState$Disconnected;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockTurboTradingConnectionState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingConnectionState$Connecting;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingConnectionState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Connecting extends StockTurboTradingConnectionState {
        private static int ColorUtils = 0;
        public static final Connecting INSTANCE = new Connecting();
        private static int IsEnabledMessage = 1;

        private Connecting() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 109;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    private StockTurboTradingConnectionState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingConnectionState$Connected;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingConnectionState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Connected extends StockTurboTradingConnectionState {
        private static int ColorUtils = 0;
        public static final Connected INSTANCE = new Connected();
        private static int IsEnabledMessageCompanion = 1;

        private Connected() {
            super(null);
        }

        static {
            int i = ColorUtils + 87;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 71 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingConnectionState$Disconnected;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingConnectionState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Disconnected extends StockTurboTradingConnectionState {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        public static final Disconnected INSTANCE = new Disconnected();

        private Disconnected() {
            super(null);
        }

        static {
            int i = FlutterError + 89;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public /* synthetic */ StockTurboTradingConnectionState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

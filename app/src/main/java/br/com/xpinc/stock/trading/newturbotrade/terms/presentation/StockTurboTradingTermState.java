package br.com.xpinc.stock.trading.newturbotrade.terms.presentation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/terms/presentation/StockTurboTradingTermState;", "", "<init>", "()V", "TermSaved", "TermError", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/presentation/StockTurboTradingTermState$TermError;", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/presentation/StockTurboTradingTermState$TermSaved;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockTurboTradingTermState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/terms/presentation/StockTurboTradingTermState$TermSaved;", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/presentation/StockTurboTradingTermState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class TermSaved extends StockTurboTradingTermState {
        private static int FlutterError = 0;
        public static final TermSaved INSTANCE = new TermSaved();
        private static int IsEnabledMessageCompanion = 1;

        private TermSaved() {
            super(null);
        }

        static {
            int i = FlutterError + 111;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    private StockTurboTradingTermState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/terms/presentation/StockTurboTradingTermState$TermError;", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/presentation/StockTurboTradingTermState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class TermError extends StockTurboTradingTermState {
        private static int ColorUtilsCompanion = 1;
        public static final TermError INSTANCE = new TermError();
        private static int IsEnabledMessageCompanion;

        private TermError() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 123;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ StockTurboTradingTermState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

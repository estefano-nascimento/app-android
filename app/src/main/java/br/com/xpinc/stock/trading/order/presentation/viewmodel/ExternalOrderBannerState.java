package br.com.xpinc.stock.trading.order.presentation.viewmodel;

import br.com.xpinc.stock.trading.order.presentation.model.StockTradingExternalOrderBannerUIModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/ExternalOrderBannerState;", "", "<init>", "()V", "RunningWebview", "Show", "Hide", "Error", "Open", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/ExternalOrderBannerState$Error;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/ExternalOrderBannerState$Hide;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/ExternalOrderBannerState$Open;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/ExternalOrderBannerState$RunningWebview;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/ExternalOrderBannerState$Show;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ExternalOrderBannerState {

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/ExternalOrderBannerState$RunningWebview;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/ExternalOrderBannerState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RunningWebview extends ExternalOrderBannerState {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        public static final RunningWebview INSTANCE = new RunningWebview();

        private RunningWebview() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 49;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    private ExternalOrderBannerState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/ExternalOrderBannerState$Show;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/ExternalOrderBannerState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Show extends ExternalOrderBannerState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final Show INSTANCE = new Show();

        private Show() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 85;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/ExternalOrderBannerState$Hide;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/ExternalOrderBannerState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Hide extends ExternalOrderBannerState {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        public static final Hide INSTANCE = new Hide();

        private Hide() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 33;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/ExternalOrderBannerState$Error;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/ExternalOrderBannerState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends ExternalOrderBannerState {
        private static int FlutterError = 0;
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessageCompanion = 1;

        private Error() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 125;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/ExternalOrderBannerState$Open;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/ExternalOrderBannerState;", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingExternalOrderBannerUIModel;", "p0", "<init>", "(Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingExternalOrderBannerUIModel;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingExternalOrderBannerUIModel;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingExternalOrderBannerUIModel;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Open extends ExternalOrderBannerState {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final StockTradingExternalOrderBannerUIModel IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Open(StockTradingExternalOrderBannerUIModel stockTradingExternalOrderBannerUIModel) {
            super(null);
            Intrinsics.checkNotNullParameter(stockTradingExternalOrderBannerUIModel, "");
            this.IsEnabledMessage = stockTradingExternalOrderBannerUIModel;
        }

        public final StockTradingExternalOrderBannerUIModel ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 113;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            StockTradingExternalOrderBannerUIModel stockTradingExternalOrderBannerUIModel = this.IsEnabledMessage;
            int i5 = i2 + 33;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return stockTradingExternalOrderBannerUIModel;
        }
    }

    public /* synthetic */ ExternalOrderBannerState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

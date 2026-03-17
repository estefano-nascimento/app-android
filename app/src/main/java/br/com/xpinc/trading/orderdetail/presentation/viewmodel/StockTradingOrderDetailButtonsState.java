package br.com.xpinc.trading.orderdetail.presentation.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailButtonsState;", "", "<init>", "()V", "CancelButton", "CancelChangeButtons", "ResendButton", "ChangeButton", "NoButtons", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailButtonsState$CancelButton;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailButtonsState$CancelChangeButtons;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailButtonsState$ChangeButton;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailButtonsState$NoButtons;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailButtonsState$ResendButton;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockTradingOrderDetailButtonsState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailButtonsState$CancelButton;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailButtonsState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CancelButton extends StockTradingOrderDetailButtonsState {
        private static int FlutterError = 1;
        public static final CancelButton INSTANCE = new CancelButton();
        private static int IsEnabledMessage;

        private CancelButton() {
            super(null);
        }

        static {
            int i = FlutterError + 109;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private StockTradingOrderDetailButtonsState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailButtonsState$CancelChangeButtons;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailButtonsState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CancelChangeButtons extends StockTradingOrderDetailButtonsState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final CancelChangeButtons INSTANCE = new CancelChangeButtons();

        private CancelChangeButtons() {
            super(null);
        }

        static {
            int i = FlutterError + 123;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailButtonsState$ResendButton;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailButtonsState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ResendButton extends StockTradingOrderDetailButtonsState {
        private static int ColorUtils = 1;
        public static final ResendButton INSTANCE = new ResendButton();
        private static int IsEnabledMessageCompanion;

        private ResendButton() {
            super(null);
        }

        static {
            int i = ColorUtils + 37;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailButtonsState$ChangeButton;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailButtonsState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ChangeButton extends StockTradingOrderDetailButtonsState {
        public static final ChangeButton INSTANCE = new ChangeButton();
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private ChangeButton() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 73;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailButtonsState$NoButtons;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailButtonsState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NoButtons extends StockTradingOrderDetailButtonsState {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        public static final NoButtons INSTANCE = new NoButtons();

        private NoButtons() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 125;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                int i2 = 96 / 0;
            }
        }
    }

    public /* synthetic */ StockTradingOrderDetailButtonsState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

package br.com.xpinc.stock.trading.order.presentation.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/CountOrderTermState;", "", "<init>", "()V", "Loading", "Error", "Empty", "Success", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/CountOrderTermState$Empty;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/CountOrderTermState$Error;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/CountOrderTermState$Loading;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/CountOrderTermState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class CountOrderTermState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/CountOrderTermState$Loading;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/CountOrderTermState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends CountOrderTermState {
        private static int ColorUtils = 0;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage = 1;

        private Loading() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 41;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    private CountOrderTermState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/CountOrderTermState$Error;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/CountOrderTermState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends CountOrderTermState {
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Error() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 117;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/CountOrderTermState$Empty;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/CountOrderTermState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Empty extends CountOrderTermState {
        private static int FlutterError = 1;
        public static final Empty INSTANCE = new Empty();
        private static int IsEnabledMessageCompanion;

        private Empty() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 59;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/CountOrderTermState$Success;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/CountOrderTermState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Success extends CountOrderTermState {
        private static int ColorUtils = 1;
        public static final Success INSTANCE = new Success();
        private static int IsEnabledMessageCompanion;

        private Success() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 53;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public /* synthetic */ CountOrderTermState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

package br.com.xpinc.trading.orderdetail.presentation;

import br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingDetailViewModelState;", "", "<init>", "()V", "Loading", "Error", "Success", "EditOrder", "UpdateOrder", "Close", "Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingDetailViewModelState$Close;", "Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingDetailViewModelState$EditOrder;", "Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingDetailViewModelState$Error;", "Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingDetailViewModelState$Loading;", "Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingDetailViewModelState$Success;", "Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingDetailViewModelState$UpdateOrder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockTradingDetailViewModelState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingDetailViewModelState$Loading;", "Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingDetailViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends StockTradingDetailViewModelState {
        private static int ColorUtils = 1;
        private static int FlutterError;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }

        static {
            int i = FlutterError + 119;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    private StockTradingDetailViewModelState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingDetailViewModelState$Error;", "Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingDetailViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends StockTradingDetailViewModelState {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        public static final Error INSTANCE = new Error();

        private Error() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 75;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingDetailViewModelState$Success;", "Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingDetailViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Success extends StockTradingDetailViewModelState {
        private static int FlutterError = 1;
        public static final Success INSTANCE = new Success();
        private static int IsEnabledMessageCompanion;

        private Success() {
            super(null);
        }

        static {
            int i = FlutterError + 31;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingDetailViewModelState$EditOrder;", "Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingDetailViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class EditOrder extends StockTradingDetailViewModelState {
        private static int FlutterError = 1;
        public static final EditOrder INSTANCE = new EditOrder();
        private static int IsEnabledMessageCompanion;

        private EditOrder() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 123;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingDetailViewModelState$UpdateOrder;", "Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingDetailViewModelState;", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailUIModel;", "p0", "<init>", "(Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailUIModel;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailUIModel;", "ColorUtils", "()Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailUIModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class UpdateOrder extends StockTradingDetailViewModelState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final StockTradingOrderDetailUIModel ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateOrder(StockTradingOrderDetailUIModel stockTradingOrderDetailUIModel) {
            super(null);
            Intrinsics.checkNotNullParameter(stockTradingOrderDetailUIModel, "");
            this.ColorUtils = stockTradingOrderDetailUIModel;
        }

        public final String toString() {
            int i = 2 % 2;
            StockTradingOrderDetailUIModel stockTradingOrderDetailUIModel = this.ColorUtils;
            StringBuilder sb = new StringBuilder("UpdateOrder(ColorUtils=");
            sb.append(stockTradingOrderDetailUIModel);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 19;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 91;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtils.hashCode();
            if (i3 != 0) {
                int i4 = 6 / 0;
            }
            return iHashCode;
        }

        public final StockTradingOrderDetailUIModel ColorUtils() {
            int i = 2 % 2;
            int i2 = FlutterError + 3;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            StockTradingOrderDetailUIModel stockTradingOrderDetailUIModel = this.ColorUtils;
            int i5 = i3 + 89;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 41 / 0;
            }
            return stockTradingOrderDetailUIModel;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtilsCompanion + 43;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    return true;
                }
                throw null;
            }
            if (!(p0 instanceof UpdateOrder)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.ColorUtils, ((UpdateOrder) p0).ColorUtils)) {
                int i3 = FlutterError + 31;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            int i5 = FlutterError + 51;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 9 / 0;
            }
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingDetailViewModelState$Close;", "Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingDetailViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Close extends StockTradingDetailViewModelState {
        private static int FlutterError = 0;
        public static final Close INSTANCE = new Close();
        private static int IsEnabledMessage = 1;

        private Close() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 39;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ StockTradingDetailViewModelState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

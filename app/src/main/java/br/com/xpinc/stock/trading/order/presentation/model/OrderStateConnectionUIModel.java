package br.com.xpinc.stock.trading.order.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel;", "", "<init>", "()V", "Connected", "UpdateOrder", "UpdatePush", "ResetConnection", "Unauthorized", "NoConnection", "Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel$Connected;", "Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel$NoConnection;", "Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel$ResetConnection;", "Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel$Unauthorized;", "Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel$UpdateOrder;", "Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel$UpdatePush;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class OrderStateConnectionUIModel {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel$Connected;", "Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Connected extends OrderStateConnectionUIModel {
        private static int FlutterError = 1;
        public static final Connected INSTANCE = new Connected();
        private static int IsEnabledMessage;

        private Connected() {
            super(null);
        }

        static {
            int i = FlutterError + 67;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    private OrderStateConnectionUIModel() {
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel$UpdateOrder;", "Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel;", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemUIModel;", "order", "<init>", "(Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemUIModel;)V", "component1", "()Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemUIModel;", "copy", "(Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemUIModel;)Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel$UpdateOrder;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemUIModel;", "getOrder"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class UpdateOrder extends OrderStateConnectionUIModel {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        private final StockTradingOrderItemUIModel order;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateOrder(StockTradingOrderItemUIModel stockTradingOrderItemUIModel) {
            super(null);
            Intrinsics.checkNotNullParameter(stockTradingOrderItemUIModel, "");
            this.order = stockTradingOrderItemUIModel;
        }

        public final String toString() {
            int i = 2 % 2;
            StockTradingOrderItemUIModel stockTradingOrderItemUIModel = this.order;
            StringBuilder sb = new StringBuilder("UpdateOrder(order=");
            sb.append(stockTradingOrderItemUIModel);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 85;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 81 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 119;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.order.hashCode();
            int i4 = FlutterError + 39;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final StockTradingOrderItemUIModel getOrder() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 117;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            StockTradingOrderItemUIModel stockTradingOrderItemUIModel = this.order;
            int i5 = i2 + 55;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return stockTradingOrderItemUIModel;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        
            if ((r6 instanceof br.com.xpinc.stock.trading.order.presentation.model.OrderStateConnectionUIModel.UpdateOrder) == true) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        
            r2 = r2 + 15;
            br.com.xpinc.stock.trading.order.presentation.model.OrderStateConnectionUIModel.UpdateOrder.FlutterError = r2 % 128;
            r2 = r2 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.order, ((br.com.xpinc.stock.trading.order.presentation.model.OrderStateConnectionUIModel.UpdateOrder) r6).order) != false) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
        
            r6 = br.com.xpinc.stock.trading.order.presentation.model.OrderStateConnectionUIModel.UpdateOrder.ColorUtils + 11;
            br.com.xpinc.stock.trading.order.presentation.model.OrderStateConnectionUIModel.UpdateOrder.FlutterError = r6 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
        
            if ((r6 % 2) == 0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x003f, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean equals(java.lang.Object r6) {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.stock.trading.order.presentation.model.OrderStateConnectionUIModel.UpdateOrder.FlutterError
                int r1 = r1 + 77
                int r2 = r1 % 128
                br.com.xpinc.stock.trading.order.presentation.model.OrderStateConnectionUIModel.UpdateOrder.ColorUtils = r2
                int r1 = r1 % r0
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L16
                r1 = 81
                int r1 = r1 / r4
                if (r5 != r6) goto L19
                goto L18
            L16:
                if (r5 != r6) goto L19
            L18:
                return r3
            L19:
                boolean r1 = r6 instanceof br.com.xpinc.stock.trading.order.presentation.model.OrderStateConnectionUIModel.UpdateOrder
                if (r1 == r3) goto L25
                int r2 = r2 + 15
                int r6 = r2 % 128
                br.com.xpinc.stock.trading.order.presentation.model.OrderStateConnectionUIModel.UpdateOrder.FlutterError = r6
                int r2 = r2 % r0
                return r4
            L25:
                br.com.xpinc.stock.trading.order.presentation.model.OrderStateConnectionUIModel$UpdateOrder r6 = (br.com.xpinc.stock.trading.order.presentation.model.OrderStateConnectionUIModel.UpdateOrder) r6
                br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderItemUIModel r1 = r5.order
                br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderItemUIModel r6 = r6.order
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
                if (r6 != 0) goto L32
                return r4
            L32:
                int r6 = br.com.xpinc.stock.trading.order.presentation.model.OrderStateConnectionUIModel.UpdateOrder.ColorUtils
                int r6 = r6 + 11
                int r1 = r6 % 128
                br.com.xpinc.stock.trading.order.presentation.model.OrderStateConnectionUIModel.UpdateOrder.FlutterError = r1
                int r6 = r6 % r0
                if (r6 == 0) goto L3e
                return r3
            L3e:
                r6 = 0
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.order.presentation.model.OrderStateConnectionUIModel.UpdateOrder.equals(java.lang.Object):boolean");
        }

        public final UpdateOrder copy(StockTradingOrderItemUIModel order) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(order, "");
            UpdateOrder updateOrder = new UpdateOrder(order);
            int i2 = FlutterError + 55;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return updateOrder;
        }

        public final StockTradingOrderItemUIModel component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 51;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return this.order;
            }
            throw null;
        }

        public static /* synthetic */ UpdateOrder copy$default(UpdateOrder updateOrder, StockTradingOrderItemUIModel stockTradingOrderItemUIModel, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 103;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                stockTradingOrderItemUIModel = updateOrder.order;
                int i6 = i3 + 13;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }
            return updateOrder.copy(stockTradingOrderItemUIModel);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel$UpdatePush;", "Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel;", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderPushItemUIModel;", "push", "<init>", "(Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderPushItemUIModel;)V", "component1", "()Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderPushItemUIModel;", "copy", "(Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderPushItemUIModel;)Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel$UpdatePush;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderPushItemUIModel;", "getPush"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class UpdatePush extends OrderStateConnectionUIModel {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        private final StockTradingOrderPushItemUIModel push;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdatePush(StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel) {
            super(null);
            Intrinsics.checkNotNullParameter(stockTradingOrderPushItemUIModel, "");
            this.push = stockTradingOrderPushItemUIModel;
        }

        public final String toString() {
            int i = 2 % 2;
            StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel = this.push;
            StringBuilder sb = new StringBuilder("UpdatePush(push=");
            sb.append(stockTradingOrderPushItemUIModel);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 9;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 75 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 125;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.push.hashCode();
            int i4 = ColorUtils + 65;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final StockTradingOrderPushItemUIModel getPush() {
            int i = 2 % 2;
            int i2 = ColorUtils + 63;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return this.push;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtils + 53;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (other instanceof UpdatePush) {
                return !(Intrinsics.areEqual(this.push, ((UpdatePush) other).push) ^ true);
            }
            int i4 = ColorUtils + 43;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final UpdatePush copy(StockTradingOrderPushItemUIModel push) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(push, "");
            UpdatePush updatePush = new UpdatePush(push);
            int i2 = ColorUtils + 25;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 32 / 0;
            }
            return updatePush;
        }

        public final StockTradingOrderPushItemUIModel component1() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 87;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel = this.push;
            int i5 = i2 + 109;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 37 / 0;
            }
            return stockTradingOrderPushItemUIModel;
        }

        public static /* synthetic */ UpdatePush copy$default(UpdatePush updatePush, StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 1;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                int i6 = i3 + 125;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                stockTradingOrderPushItemUIModel = updatePush.push;
            }
            return updatePush.copy(stockTradingOrderPushItemUIModel);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel$ResetConnection;", "Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ResetConnection extends OrderStateConnectionUIModel {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final ResetConnection INSTANCE = new ResetConnection();

        private ResetConnection() {
            super(null);
        }

        static {
            int i = FlutterError + 47;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel$Unauthorized;", "Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Unauthorized extends OrderStateConnectionUIModel {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        public static final Unauthorized INSTANCE = new Unauthorized();

        private Unauthorized() {
            super(null);
        }

        static {
            int i = ColorUtils + 37;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel$NoConnection;", "Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NoConnection extends OrderStateConnectionUIModel {
        private static int ColorUtils = 1;
        public static final NoConnection INSTANCE = new NoConnection();
        private static int IsEnabledMessage;

        private NoConnection() {
            super(null);
        }

        static {
            int i = ColorUtils + 105;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public /* synthetic */ OrderStateConnectionUIModel(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

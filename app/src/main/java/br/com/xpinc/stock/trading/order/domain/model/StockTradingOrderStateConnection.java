package br.com.xpinc.stock.trading.order.domain.model;

import br.com.xpinc.commons.shared.sse.model.ConnectionInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f"}, d2 = {"Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection;", "", "<init>", "()V", "Connected", "UpdateOrder", "UpdatePush", "Reset", "Unauthorized", "NoConnection", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection$Connected;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection$NoConnection;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection$Reset;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection$Unauthorized;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection$UpdateOrder;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection$UpdatePush;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockTradingOrderStateConnection {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection$Connected;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection;", "Lbr/com/xpinc/commons/shared/sse/model/ConnectionInfo;", "connectionInfo", "<init>", "(Lbr/com/xpinc/commons/shared/sse/model/ConnectionInfo;)V", "component1", "()Lbr/com/xpinc/commons/shared/sse/model/ConnectionInfo;", "copy", "(Lbr/com/xpinc/commons/shared/sse/model/ConnectionInfo;)Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection$Connected;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/commons/shared/sse/model/ConnectionInfo;", "getConnectionInfo"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Connected extends StockTradingOrderStateConnection {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final ConnectionInfo connectionInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Connected(ConnectionInfo connectionInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(connectionInfo, "");
            this.connectionInfo = connectionInfo;
        }

        public final String toString() {
            int i = 2 % 2;
            ConnectionInfo connectionInfo = this.connectionInfo;
            StringBuilder sb = new StringBuilder("Connected(connectionInfo=");
            sb.append(connectionInfo);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 125;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 109;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.connectionInfo.hashCode();
            int i4 = FlutterError + 111;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final ConnectionInfo getConnectionInfo() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 101;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            ConnectionInfo connectionInfo = this.connectionInfo;
            int i4 = i2 + 55;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return connectionInfo;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = FlutterError + 85;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (other instanceof Connected) {
                return Intrinsics.areEqual(this.connectionInfo, ((Connected) other).connectionInfo);
            }
            int i4 = IsEnabledMessageCompanion + 95;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Connected copy(ConnectionInfo connectionInfo) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(connectionInfo, "");
            Connected connected = new Connected(connectionInfo);
            int i2 = FlutterError + 31;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return connected;
        }

        public final ConnectionInfo component1() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 57;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            ConnectionInfo connectionInfo = this.connectionInfo;
            int i4 = i2 + 77;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 33 / 0;
            }
            return connectionInfo;
        }

        public static /* synthetic */ Connected copy$default(Connected connected, ConnectionInfo connectionInfo, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 121;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 85;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                connectionInfo = connected.connectionInfo;
            }
            Connected connectedCopy = connected.copy(connectionInfo);
            int i8 = FlutterError + 15;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return connectedCopy;
        }
    }

    private StockTradingOrderStateConnection() {
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection$UpdateOrder;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItem;", "order", "<init>", "(Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItem;)V", "component1", "()Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItem;", "copy", "(Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItem;)Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection$UpdateOrder;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItem;", "getOrder"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class UpdateOrder extends StockTradingOrderStateConnection {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        private final StockTradingOrderItem order;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateOrder(StockTradingOrderItem stockTradingOrderItem) {
            super(null);
            Intrinsics.checkNotNullParameter(stockTradingOrderItem, "");
            this.order = stockTradingOrderItem;
        }

        public final String toString() {
            int i = 2 % 2;
            StockTradingOrderItem stockTradingOrderItem = this.order;
            StringBuilder sb = new StringBuilder("UpdateOrder(order=");
            sb.append(stockTradingOrderItem);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 79;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 63;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.order.hashCode();
            int i4 = IsEnabledMessageCompanion + 11;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final StockTradingOrderItem getOrder() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 3;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            StockTradingOrderItem stockTradingOrderItem = this.order;
            int i5 = i2 + 63;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return stockTradingOrderItem;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this != other) {
                return (other instanceof UpdateOrder) && Intrinsics.areEqual(this.order, ((UpdateOrder) other).order);
            }
            int i2 = IsEnabledMessage + 39;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 111;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final UpdateOrder copy(StockTradingOrderItem order) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(order, "");
            UpdateOrder updateOrder = new UpdateOrder(order);
            int i2 = IsEnabledMessage + 17;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return updateOrder;
            }
            throw null;
        }

        public final StockTradingOrderItem component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 1;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            StockTradingOrderItem stockTradingOrderItem = this.order;
            int i4 = i3 + 115;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return stockTradingOrderItem;
        }

        public static /* synthetic */ UpdateOrder copy$default(UpdateOrder updateOrder, StockTradingOrderItem stockTradingOrderItem, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 11;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i & 1;
            if (i4 % 2 == 0 ? i5 != 0 : i5 != 0) {
                stockTradingOrderItem = updateOrder.order;
                int i6 = i3 + 69;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
            return updateOrder.copy(stockTradingOrderItem);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection$UpdatePush;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderPushItem;", "push", "<init>", "(Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderPushItem;)V", "component1", "()Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderPushItem;", "copy", "(Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderPushItem;)Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection$UpdatePush;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderPushItem;", "getPush"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class UpdatePush extends StockTradingOrderStateConnection {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private final StockTradingOrderPushItem push;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdatePush(StockTradingOrderPushItem stockTradingOrderPushItem) {
            super(null);
            Intrinsics.checkNotNullParameter(stockTradingOrderPushItem, "");
            this.push = stockTradingOrderPushItem;
        }

        public final String toString() {
            int i = 2 % 2;
            StockTradingOrderPushItem stockTradingOrderPushItem = this.push;
            StringBuilder sb = new StringBuilder("UpdatePush(push=");
            sb.append(stockTradingOrderPushItem);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 1;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 121;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.push.hashCode();
            int i4 = IsEnabledMessage + 101;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            throw null;
        }

        public final StockTradingOrderPushItem getPush() {
            int i = 2 % 2;
            int i2 = FlutterError + 77;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.push;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 53;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            if (this == other) {
                return true;
            }
            if ((!(other instanceof UpdatePush)) || !Intrinsics.areEqual(this.push, ((UpdatePush) other).push)) {
                return false;
            }
            int i3 = IsEnabledMessage + 47;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                return true;
            }
            throw null;
        }

        public final UpdatePush copy(StockTradingOrderPushItem push) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(push, "");
            UpdatePush updatePush = new UpdatePush(push);
            int i2 = FlutterError + 11;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return updatePush;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final StockTradingOrderPushItem component1() {
            StockTradingOrderPushItem stockTradingOrderPushItem;
            int i = 2 % 2;
            int i2 = FlutterError + 39;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                stockTradingOrderPushItem = this.push;
                int i4 = 20 / 0;
            } else {
                stockTradingOrderPushItem = this.push;
            }
            int i5 = i3 + 77;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return stockTradingOrderPushItem;
        }

        public static /* synthetic */ UpdatePush copy$default(UpdatePush updatePush, StockTradingOrderPushItem stockTradingOrderPushItem, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 29;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 87;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    StockTradingOrderPushItem stockTradingOrderPushItem2 = updatePush.push;
                    throw null;
                }
                stockTradingOrderPushItem = updatePush.push;
            }
            return updatePush.copy(stockTradingOrderPushItem);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection$Reset;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Reset extends StockTradingOrderStateConnection {
        private static int ColorUtilsCompanion = 1;
        public static final Reset INSTANCE = new Reset();
        private static int IsEnabledMessageCompanion;

        private Reset() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 33;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection$Unauthorized;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Unauthorized extends StockTradingOrderStateConnection {
        private static int ColorUtilsCompanion = 0;
        public static final Unauthorized INSTANCE = new Unauthorized();
        private static int IsEnabledMessageCompanion = 1;

        private Unauthorized() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 105;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection$NoConnection;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NoConnection extends StockTradingOrderStateConnection {
        private static int FlutterError = 1;
        public static final NoConnection INSTANCE = new NoConnection();
        private static int IsEnabledMessage;

        private NoConnection() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 1;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ StockTradingOrderStateConnection(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

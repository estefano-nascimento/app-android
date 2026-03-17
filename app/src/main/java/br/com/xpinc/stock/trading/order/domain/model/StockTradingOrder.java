package br.com.xpinc.stock.trading.order.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ<\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\fR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001e\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrder;", "", "", "urlSse", "", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItem;", "orders", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderPushItem;", "pushNotifications", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrder;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUrlSse", "Ljava/util/List;", "getOrders", "getPushNotifications"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrder {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final List<StockTradingOrderItem> orders;
    private final List<StockTradingOrderPushItem> pushNotifications;
    private final String urlSse;

    public StockTradingOrder(String str, List<StockTradingOrderItem> list, List<StockTradingOrderPushItem> list2) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.urlSse = str;
        this.orders = list;
        this.pushNotifications = list2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.urlSse;
        List<StockTradingOrderItem> list = this.orders;
        List<StockTradingOrderPushItem> list2 = this.pushNotifications;
        StringBuilder sb = new StringBuilder("StockTradingOrder(urlSse=");
        sb.append(str);
        sb.append(", orders=");
        sb.append(list);
        sb.append(", pushNotifications=");
        sb.append(list2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        String str = this.urlSse;
        if (str == null) {
            int i3 = IsEnabledMessage + 91;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            i = 0;
        } else {
            int iHashCode = str.hashCode();
            int i5 = IsEnabledMessage + 71;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            i = iHashCode;
        }
        return (((i * 31) + this.orders.hashCode()) * 31) + this.pushNotifications.hashCode();
    }

    public final String getUrlSse() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 57;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.urlSse;
        int i5 = i2 + 121;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<StockTradingOrderPushItem> getPushNotifications() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<StockTradingOrderPushItem> list = this.pushNotifications;
        int i5 = i2 + 71;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<StockTradingOrderItem> getOrders() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List<StockTradingOrderItem> list = this.orders;
        if (i3 == 0) {
            int i4 = 56 / 0;
        }
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingOrder)) {
            return false;
        }
        StockTradingOrder stockTradingOrder = (StockTradingOrder) other;
        if (!Intrinsics.areEqual(this.urlSse, stockTradingOrder.urlSse) || !Intrinsics.areEqual(this.orders, stockTradingOrder.orders)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.pushNotifications, stockTradingOrder.pushNotifications))) {
            return true;
        }
        int i3 = ColorUtils + 51;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    public final StockTradingOrder copy(String urlSse, List<StockTradingOrderItem> orders, List<StockTradingOrderPushItem> pushNotifications) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(orders, "");
        Intrinsics.checkNotNullParameter(pushNotifications, "");
        StockTradingOrder stockTradingOrder = new StockTradingOrder(urlSse, orders, pushNotifications);
        int i2 = IsEnabledMessage + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrder;
    }

    public final List<StockTradingOrderPushItem> component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<StockTradingOrderPushItem> list = this.pushNotifications;
        int i4 = i3 + 87;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final List<StockTradingOrderItem> component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 19;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<StockTradingOrderItem> list = this.orders;
        int i5 = i2 + 115;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 88 / 0;
        }
        return list;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 89;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.urlSse;
            int i4 = 83 / 0;
        } else {
            str = this.urlSse;
        }
        int i5 = i2 + 125;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StockTradingOrder copy$default(StockTradingOrder stockTradingOrder, String str, List list, List list2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 47;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                str = stockTradingOrder.urlSse;
                int i4 = 33 / 0;
            } else {
                str = stockTradingOrder.urlSse;
            }
        }
        if ((i & 2) != 0) {
            list = stockTradingOrder.orders;
        }
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessage + 31;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            list2 = stockTradingOrder.pushNotifications;
        }
        return stockTradingOrder.copy(str, list, list2);
    }
}

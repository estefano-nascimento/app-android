package br.com.xpinc.stock.trading.order.data.model;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ<\u0010\u0010\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0003\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\fR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001e\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderResponse;", "", "", "urlSse", "", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderItemResponse;", "orders", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderPushItemResponse;", "pushNotifications", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUrlSse", "Ljava/util/List;", "getOrders", "getPushNotifications"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderResponse {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final List<StockTradingOrderItemResponse> orders;
    private final List<StockTradingOrderPushItemResponse> pushNotifications;
    private final String urlSse;

    public StockTradingOrderResponse(@Json(name = "urlSse") String str, @Json(name = "orders") List<StockTradingOrderItemResponse> list, @Json(name = "pushNotifications") List<StockTradingOrderPushItemResponse> list2) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.urlSse = str;
        this.orders = list;
        this.pushNotifications = list2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.urlSse;
        List<StockTradingOrderItemResponse> list = this.orders;
        List<StockTradingOrderPushItemResponse> list2 = this.pushNotifications;
        StringBuilder sb = new StringBuilder("StockTradingOrderResponse(urlSse=");
        sb.append(str);
        sb.append(", orders=");
        sb.append(list);
        sb.append(", pushNotifications=");
        sb.append(list2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.urlSse;
        if (str == null) {
            int i5 = i3 + 85;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return (((iHashCode * 31) + this.orders.hashCode()) * 31) + this.pushNotifications.hashCode();
    }

    public final String getUrlSse() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.urlSse;
        if (i3 == 0) {
            int i4 = 55 / 0;
        }
        return str;
    }

    public final List<StockTradingOrderPushItemResponse> getPushNotifications() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<StockTradingOrderPushItemResponse> list = this.pushNotifications;
        int i4 = i3 + 121;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final List<StockTradingOrderItemResponse> getOrders() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<StockTradingOrderItemResponse> list = this.orders;
        int i5 = i3 + 49;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingOrderResponse)) {
            int i2 = IsEnabledMessageCompanion + 11;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StockTradingOrderResponse stockTradingOrderResponse = (StockTradingOrderResponse) other;
        if (!Intrinsics.areEqual(this.urlSse, stockTradingOrderResponse.urlSse)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.orders, stockTradingOrderResponse.orders)) {
            int i3 = IsEnabledMessageCompanion + 39;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.pushNotifications, stockTradingOrderResponse.pushNotifications)) {
            return true;
        }
        int i5 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i5 % 128;
        return i5 % 2 != 0;
    }

    public final StockTradingOrderResponse copy(@Json(name = "urlSse") String urlSse, @Json(name = "orders") List<StockTradingOrderItemResponse> orders, @Json(name = "pushNotifications") List<StockTradingOrderPushItemResponse> pushNotifications) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(orders, "");
        Intrinsics.checkNotNullParameter(pushNotifications, "");
        StockTradingOrderResponse stockTradingOrderResponse = new StockTradingOrderResponse(urlSse, orders, pushNotifications);
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingOrderResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<StockTradingOrderPushItemResponse> component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 35;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<StockTradingOrderPushItemResponse> list = this.pushNotifications;
        int i5 = i2 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<StockTradingOrderItemResponse> component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        List<StockTradingOrderItemResponse> list = this.orders;
        int i4 = i3 + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 49;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.urlSse;
        int i5 = i2 + 83;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 94 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StockTradingOrderResponse copy$default(StockTradingOrderResponse stockTradingOrderResponse, String str, List list, List list2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = stockTradingOrderResponse.urlSse;
            int i3 = IsEnabledMessageCompanion + 91;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessageCompanion + 1;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            list = stockTradingOrderResponse.orders;
        }
        if ((i & 4) != 0) {
            list2 = stockTradingOrderResponse.pushNotifications;
        }
        StockTradingOrderResponse stockTradingOrderResponseCopy = stockTradingOrderResponse.copy(str, list, list2);
        int i7 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return stockTradingOrderResponseCopy;
    }
}

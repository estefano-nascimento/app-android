package br.com.xpinc.stock.trading.stoptrading.data.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/data/model/StockTradingSendStopOrderResponse;", "", "", "orderId", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/stock/trading/stoptrading/data/model/StockTradingSendStopOrderResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getOrderId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingSendStopOrderResponse {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String orderId;

    public StockTradingSendStopOrderResponse(@Json(name = "clOrderId") String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.orderId = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.orderId;
        StringBuilder sb = new StringBuilder("StockTradingSendStopOrderResponse(orderId=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.orderId;
        if (i3 != 0) {
            return str.hashCode();
        }
        str.hashCode();
        throw null;
    }

    public final String getOrderId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 63;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.orderId;
        int i5 = i2 + 91;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingSendStopOrderResponse)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.orderId, ((StockTradingSendStopOrderResponse) other).orderId)) {
            int i4 = IsEnabledMessage + 33;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        int i6 = ColorUtils + 109;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return true;
        }
        throw null;
    }

    public final StockTradingSendStopOrderResponse copy(@Json(name = "clOrderId") String orderId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(orderId, "");
        StockTradingSendStopOrderResponse stockTradingSendStopOrderResponse = new StockTradingSendStopOrderResponse(orderId);
        int i2 = ColorUtils + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingSendStopOrderResponse;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.orderId;
        int i5 = i3 + 79;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 57 / 0;
        }
        return str;
    }

    public static /* synthetic */ StockTradingSendStopOrderResponse copy$default(StockTradingSendStopOrderResponse stockTradingSendStopOrderResponse, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 65;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 1;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str = stockTradingSendStopOrderResponse.orderId;
        }
        return stockTradingSendStopOrderResponse.copy(str);
    }
}

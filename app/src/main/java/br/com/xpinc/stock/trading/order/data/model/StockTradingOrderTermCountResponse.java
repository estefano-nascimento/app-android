package br.com.xpinc.stock.trading.order.data.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u0007J\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderTermCountResponse;", "", "", "count", "<init>", "(I)V", "component1", "()I", "copy", "(I)Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderTermCountResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getCount"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderTermCountResponse {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final int count;

    public StockTradingOrderTermCountResponse(@Json(name = "count") int i) {
        this.count = i;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.count;
        StringBuilder sb = new StringBuilder("StockTradingOrderTermCountResponse(count=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 61;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.count;
        int i6 = i2 + 99;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.count;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 5;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingOrderTermCountResponse)) {
            return false;
        }
        if (this.count != ((StockTradingOrderTermCountResponse) other).count) {
            int i5 = i2 + 33;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        int i7 = i4 + 55;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return true;
    }

    public final StockTradingOrderTermCountResponse copy(@Json(name = "count") int count) {
        int i = 2 % 2;
        StockTradingOrderTermCountResponse stockTradingOrderTermCountResponse = new StockTradingOrderTermCountResponse(count);
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderTermCountResponse;
    }

    public final int component1() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 31;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 != 0) {
            i = this.count;
            int i5 = 70 / 0;
        } else {
            i = this.count;
        }
        int i6 = i4 + 43;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public static /* synthetic */ StockTradingOrderTermCountResponse copy$default(StockTradingOrderTermCountResponse stockTradingOrderTermCountResponse, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i2 & 1;
        if (i4 % 2 != 0 ? i5 != 0 : i5 != 0) {
            i = stockTradingOrderTermCountResponse.count;
        }
        StockTradingOrderTermCountResponse stockTradingOrderTermCountResponseCopy = stockTradingOrderTermCountResponse.copy(i);
        int i6 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return stockTradingOrderTermCountResponseCopy;
    }
}

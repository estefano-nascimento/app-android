package br.com.xpinc.stock.trading.order.data.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\tJ\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/model/StockTradingTypeResponse;", "", "", "id", "", "description", "<init>", "(ILjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;)Lbr/com/xpinc/stock/trading/order/data/model/StockTradingTypeResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getId", "Ljava/lang/String;", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingTypeResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String description;
    private final int id;

    public StockTradingTypeResponse(@Json(name = "id") int i, @Json(name = "description") String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.id = i;
        this.description = str;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.id;
        String str = this.description;
        StringBuilder sb = new StringBuilder("StockTradingTypeResponse(id=");
        sb.append(i2);
        sb.append(", description=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessageCompanion + 51;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.id * 31) + this.description.hashCode();
        int i4 = IsEnabledMessageCompanion + 15;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 43 / 0;
        }
        return iHashCode;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 117;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.id;
        int i6 = i2 + 117;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 81;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 61;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 1 / 0;
            }
            return true;
        }
        if (!(other instanceof StockTradingTypeResponse)) {
            int i4 = IsEnabledMessageCompanion + 111;
            int i5 = i4 % 128;
            ColorUtils = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 71;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StockTradingTypeResponse stockTradingTypeResponse = (StockTradingTypeResponse) other;
        if (this.id != stockTradingTypeResponse.id) {
            int i8 = ColorUtils + 93;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.description, stockTradingTypeResponse.description)) {
            return true;
        }
        int i10 = ColorUtils + 93;
        IsEnabledMessageCompanion = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final StockTradingTypeResponse copy(@Json(name = "id") int id, @Json(name = "description") String description) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(description, "");
        StockTradingTypeResponse stockTradingTypeResponse = new StockTradingTypeResponse(id, description);
        int i2 = ColorUtils + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingTypeResponse;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        throw null;
    }

    public final int component1() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 37;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 == 0) {
            i = this.id;
            int i5 = 77 / 0;
        } else {
            i = this.id;
        }
        int i6 = i4 + 71;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return i;
        }
        throw null;
    }

    public static /* synthetic */ StockTradingTypeResponse copy$default(StockTradingTypeResponse stockTradingTypeResponse, int i, String str, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtils + 47;
        int i5 = i4 % 128;
        IsEnabledMessageCompanion = i5;
        if (i4 % 2 != 0 ? (i2 & 1) != 0 : (i2 & 1) != 0) {
            int i6 = i5 + 51;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            i = stockTradingTypeResponse.id;
        }
        if ((i2 & 2) != 0) {
            int i8 = ColorUtils + 59;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            str = stockTradingTypeResponse.description;
        }
        return stockTradingTypeResponse.copy(i, str);
    }
}

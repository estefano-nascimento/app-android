package br.com.xpinc.stock.trading.order.data.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\tJ\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/model/StockTradingSideResponse;", "", "", "id", "", "description", "<init>", "(ILjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;)Lbr/com/xpinc/stock/trading/order/data/model/StockTradingSideResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getId", "Ljava/lang/String;", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingSideResponse {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final String description;
    private final int id;

    public StockTradingSideResponse(@Json(name = "id") int i, @Json(name = "description") String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.id = i;
        this.description = str;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.id;
        String str = this.description;
        StringBuilder sb = new StringBuilder("StockTradingSideResponse(id=");
        sb.append(i2);
        sb.append(", description=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 65;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            iHashCode = 0 / this.description.hashCode();
        } else {
            iHashCode = this.description.hashCode() + (this.id * 31);
        }
        int i3 = IsEnabledMessageCompanion + 63;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.id;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 43;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.description;
            int i4 = 65 / 0;
        } else {
            str = this.description;
        }
        int i5 = i2 + 101;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 99;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingSideResponse)) {
            int i6 = i4 + 13;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (this.id != ((StockTradingSideResponse) other).id) {
            int i8 = i2 + 125;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.description, r7.description))) {
            return true;
        }
        int i10 = IsEnabledMessageCompanion + 11;
        ColorUtils = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final StockTradingSideResponse copy(@Json(name = "id") int id, @Json(name = "description") String description) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(description, "");
        StockTradingSideResponse stockTradingSideResponse = new StockTradingSideResponse(id, description);
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingSideResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.description;
        int i4 = i3 + 47;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final int component1() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 125;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            i = this.id;
            int i5 = 39 / 0;
        } else {
            i = this.id;
        }
        int i6 = i3 + 39;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public static /* synthetic */ StockTradingSideResponse copy$default(StockTradingSideResponse stockTradingSideResponse, int i, String str, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtils;
        int i5 = i4 + 91;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0 && (i2 & 1) != 0) {
            int i6 = i4 + 115;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            i = stockTradingSideResponse.id;
        }
        if ((i2 & 2) != 0) {
            str = stockTradingSideResponse.description;
        }
        return stockTradingSideResponse.copy(i, str);
    }
}

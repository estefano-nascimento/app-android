package br.com.xpinc.stock.trading.order.data.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\rJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderItemDialogInfoResponse;", "", "", "title", "description", "", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "copy", "(Ljava/lang/String;Ljava/lang/String;I)Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderItemDialogInfoResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "I", "getType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderItemDialogInfoResponse {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final String description;
    private final String title;
    private final int type;

    public StockTradingOrderItemDialogInfoResponse(@Json(name = "title") String str, @Json(name = "description") String str2, @Json(name = "type") int i) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.description = str2;
        this.type = i;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        int i2 = this.type;
        StringBuilder sb = new StringBuilder("StockTradingOrderItemDialogInfoResponse(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", type=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessageCompanion + 11;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 79 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.type;
        int i4 = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final int getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.type;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 15;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 47;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 111;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof StockTradingOrderItemDialogInfoResponse)) {
            return false;
        }
        StockTradingOrderItemDialogInfoResponse stockTradingOrderItemDialogInfoResponse = (StockTradingOrderItemDialogInfoResponse) other;
        if (!Intrinsics.areEqual(this.title, stockTradingOrderItemDialogInfoResponse.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.description, stockTradingOrderItemDialogInfoResponse.description)) {
            int i4 = ColorUtilsCompanion + 65;
            int i5 = i4 % 128;
            IsEnabledMessageCompanion = i5;
            boolean z = !(i4 % 2 == 0);
            int i6 = i5 + 115;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return z;
        }
        if (this.type != stockTradingOrderItemDialogInfoResponse.type) {
            int i8 = IsEnabledMessageCompanion + 17;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        int i10 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i10 % 128;
        if (i10 % 2 != 0) {
            return true;
        }
        throw null;
    }

    public final StockTradingOrderItemDialogInfoResponse copy(@Json(name = "title") String title, @Json(name = "description") String description, @Json(name = "type") int type) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        StockTradingOrderItemDialogInfoResponse stockTradingOrderItemDialogInfoResponse = new StockTradingOrderItemDialogInfoResponse(title, description, type);
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 17 / 0;
        }
        return stockTradingOrderItemDialogInfoResponse;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.type;
        int i6 = i3 + 69;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 65;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 83;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 29;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ StockTradingOrderItemDialogInfoResponse copy$default(StockTradingOrderItemDialogInfoResponse stockTradingOrderItemDialogInfoResponse, String str, String str2, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion;
        int i5 = i4 + 57;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0 ? (i2 & 1) != 0 : (i2 & 1) != 0) {
            str = stockTradingOrderItemDialogInfoResponse.title;
            int i6 = i4 + 41;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i2 & 2) != 0) {
            int i8 = IsEnabledMessageCompanion + 69;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                String str3 = stockTradingOrderItemDialogInfoResponse.description;
                throw null;
            }
            str2 = stockTradingOrderItemDialogInfoResponse.description;
        }
        if ((i2 & 4) != 0) {
            int i9 = IsEnabledMessageCompanion + 101;
            ColorUtilsCompanion = i9 % 128;
            if (i9 % 2 == 0) {
                i = stockTradingOrderItemDialogInfoResponse.type;
                int i10 = 90 / 0;
            } else {
                i = stockTradingOrderItemDialogInfoResponse.type;
            }
        }
        return stockTradingOrderItemDialogInfoResponse.copy(str, str2, i);
    }
}

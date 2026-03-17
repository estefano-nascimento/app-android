package br.com.xpinc.stock.trading.externalorder.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/trading/externalorder/domain/model/StockTradingExternalOrder;", "", "", "id", "url", "javascript", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/externalorder/domain/model/StockTradingExternalOrder;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getUrl", "getJavascript"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingExternalOrder {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final String id;
    private final String javascript;
    private final String url;

    public StockTradingExternalOrder(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.id = str;
        this.url = str2;
        this.javascript = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.url;
        String str3 = this.javascript;
        StringBuilder sb = new StringBuilder("StockTradingExternalOrder(id=");
        sb.append(str);
        sb.append(", url=");
        sb.append(str2);
        sb.append(", javascript=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        ColorUtils = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (((this.id.hashCode() >>> 120) - this.url.hashCode()) - 78) >> this.javascript.hashCode() : (((this.id.hashCode() * 31) + this.url.hashCode()) * 31) + this.javascript.hashCode();
        int i3 = ColorUtilsCompanion + 115;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 35;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.url;
        int i5 = i2 + 61;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getJavascript() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 33;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.javascript;
            int i4 = 21 / 0;
        } else {
            str = this.javascript;
        }
        int i5 = i2 + 73;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 47 / 0;
        }
        return str;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 37;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 83;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 5;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        Object obj = null;
        if (!(other instanceof StockTradingExternalOrder)) {
            int i5 = i2 + 63;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
        StockTradingExternalOrder stockTradingExternalOrder = (StockTradingExternalOrder) other;
        if (!Intrinsics.areEqual(this.id, stockTradingExternalOrder.id)) {
            return false;
        }
        if (Intrinsics.areEqual(this.url, stockTradingExternalOrder.url)) {
            if (!Intrinsics.areEqual(this.javascript, stockTradingExternalOrder.javascript)) {
                return false;
            }
            int i6 = ColorUtils + 117;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        int i8 = ColorUtils;
        int i9 = i8 + 25;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
        int i11 = i8 + 13;
        ColorUtilsCompanion = i11 % 128;
        if (i11 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final StockTradingExternalOrder copy(String id, String url, String javascript) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(url, "");
        Intrinsics.checkNotNullParameter(javascript, "");
        StockTradingExternalOrder stockTradingExternalOrder = new StockTradingExternalOrder(id, url, javascript);
        int i2 = ColorUtilsCompanion + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 87 / 0;
        }
        return stockTradingExternalOrder;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.javascript;
        int i5 = i2 + 17;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.url;
        int i5 = i3 + 57;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 115;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ StockTradingExternalOrder copy$default(StockTradingExternalOrder stockTradingExternalOrder, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 61;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                String str4 = stockTradingExternalOrder.id;
                throw null;
            }
            str = stockTradingExternalOrder.id;
        }
        if ((i & 2) != 0) {
            str2 = stockTradingExternalOrder.url;
        }
        if ((i & 4) != 0) {
            str3 = stockTradingExternalOrder.javascript;
            int i4 = ColorUtilsCompanion + 29;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 4 / 5;
            }
        }
        return stockTradingExternalOrder.copy(str, str2, str3);
    }
}

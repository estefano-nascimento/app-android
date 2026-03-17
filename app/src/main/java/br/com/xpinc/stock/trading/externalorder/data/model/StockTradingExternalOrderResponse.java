package br.com.xpinc.stock.trading.externalorder.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/trading/externalorder/data/model/StockTradingExternalOrderResponse;", "", "", "id", "url", "javascript", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/externalorder/data/model/StockTradingExternalOrderResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getUrl", "getJavascript"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingExternalOrderResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String id;
    private final String javascript;
    private final String url;

    public StockTradingExternalOrderResponse(String str, String str2, String str3) {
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
        StringBuilder sb = new StringBuilder("StockTradingExternalOrderResponse(id=");
        sb.append(str);
        sb.append(", url=");
        sb.append(str2);
        sb.append(", javascript=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.id.hashCode();
        return i3 == 0 ? (((iHashCode - 96) << this.url.hashCode()) >>> 11) >>> this.javascript.hashCode() : (((iHashCode * 31) + this.url.hashCode()) * 31) + this.javascript.hashCode();
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.url;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getJavascript() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.javascript;
        int i5 = i3 + 59;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getId() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.id;
            int i4 = 7 / 0;
        } else {
            str = this.id;
        }
        int i5 = i3 + 7;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 101;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof StockTradingExternalOrderResponse)) {
            int i4 = FlutterError + 109;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        StockTradingExternalOrderResponse stockTradingExternalOrderResponse = (StockTradingExternalOrderResponse) other;
        if (!Intrinsics.areEqual(this.id, stockTradingExternalOrderResponse.id)) {
            int i6 = FlutterError + 75;
            ColorUtils = i6 % 128;
            return i6 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.url, stockTradingExternalOrderResponse.url)) {
            return false;
        }
        if (Intrinsics.areEqual(this.javascript, stockTradingExternalOrderResponse.javascript)) {
            return true;
        }
        int i7 = ColorUtils + 25;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final StockTradingExternalOrderResponse copy(String id, String url, String javascript) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(url, "");
        Intrinsics.checkNotNullParameter(javascript, "");
        StockTradingExternalOrderResponse stockTradingExternalOrderResponse = new StockTradingExternalOrderResponse(id, url, javascript);
        int i2 = FlutterError + 115;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 8 / 0;
        }
        return stockTradingExternalOrderResponse;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 45;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.javascript;
        int i5 = i2 + 37;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.url;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 11;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ StockTradingExternalOrderResponse copy$default(StockTradingExternalOrderResponse stockTradingExternalOrderResponse, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = stockTradingExternalOrderResponse.id;
            int i3 = FlutterError + 13;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
        Object obj2 = null;
        if ((i & 2) != 0) {
            int i5 = ColorUtils + 13;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                String str4 = stockTradingExternalOrderResponse.url;
                obj2.hashCode();
                throw null;
            }
            str2 = stockTradingExternalOrderResponse.url;
        }
        if ((i & 4) != 0) {
            int i6 = ColorUtils + 3;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                String str5 = stockTradingExternalOrderResponse.javascript;
                obj2.hashCode();
                throw null;
            }
            str3 = stockTradingExternalOrderResponse.javascript;
        }
        return stockTradingExternalOrderResponse.copy(str, str2, str3);
    }
}

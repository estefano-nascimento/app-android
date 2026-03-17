package br.com.xpinc.stock.exchange.data.model;

import br.com.xpinc.stock.exchange.domain.model.StockPositionAveragePrice;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J4\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/model/StockPositionAveragePriceResponse;", "", "", "symbol", "", FirebaseAnalytics.Param.PRICE, "", "status", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;)V", "Lbr/com/xpinc/stock/exchange/domain/model/StockPositionAveragePrice;", "toDomain", "()Lbr/com/xpinc/stock/exchange/domain/model/StockPositionAveragePrice;", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Double;", "component3", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;)Lbr/com/xpinc/stock/exchange/data/model/StockPositionAveragePriceResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getSymbol", "Ljava/lang/Double;", "getPrice", "Ljava/lang/Integer;", "getStatus"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockPositionAveragePriceResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Double price;
    private final Integer status;
    private final String symbol;

    public StockPositionAveragePriceResponse(String str, Double d, Integer num) {
        this.symbol = str;
        this.price = d;
        this.status = num;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockPositionAveragePriceResponse(String str, Double d, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 51;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i4 = FlutterError + 117;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            d = null;
        }
        if ((i & 4) != 0) {
            int i7 = 2 % 2;
            num = null;
        }
        this(str, d, num);
    }

    public final StockPositionAveragePrice toDomain() {
        int i = 2 % 2;
        StockPositionAveragePrice stockPositionAveragePrice = new StockPositionAveragePrice(this.symbol, this.price, this.status);
        int i2 = ColorUtils + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockPositionAveragePrice;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.symbol;
        Double d = this.price;
        Integer num = this.status;
        StringBuilder sb = new StringBuilder("StockPositionAveragePriceResponse(symbol=");
        sb.append(str);
        sb.append(", price=");
        sb.append(d);
        sb.append(", status=");
        sb.append(num);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        ColorUtils = i2 % 128;
        int i3 = 0;
        int iHashCode2 = (i2 % 2 == 0 ? (str = this.symbol) != null : (str = this.symbol) != null) ? str.hashCode() : 0;
        Double d = this.price;
        if (d == null) {
            iHashCode = 0;
        } else {
            iHashCode = d.hashCode();
            int i4 = FlutterError + 77;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 4 % 5;
            }
        }
        Integer num = this.status;
        if (num != null) {
            int i6 = FlutterError + 3;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            int iHashCode3 = num.hashCode();
            if (i7 != 0) {
                int i8 = 26 / 0;
            }
            i3 = iHashCode3;
        }
        return (((iHashCode2 * 31) + iHashCode) * 31) + i3;
    }

    public final String getSymbol() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.symbol;
        int i5 = i3 + 105;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Integer getStatus() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Integer num = this.status;
        int i5 = i3 + 1;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Double getPrice() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.price;
        int i5 = i3 + 91;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 35;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 21;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof StockPositionAveragePriceResponse)) {
            return false;
        }
        StockPositionAveragePriceResponse stockPositionAveragePriceResponse = (StockPositionAveragePriceResponse) other;
        return Intrinsics.areEqual(this.symbol, stockPositionAveragePriceResponse.symbol) && Intrinsics.areEqual((Object) this.price, (Object) stockPositionAveragePriceResponse.price) && Intrinsics.areEqual(this.status, stockPositionAveragePriceResponse.status);
    }

    public final StockPositionAveragePriceResponse copy(String symbol, Double price, Integer status) {
        int i = 2 % 2;
        StockPositionAveragePriceResponse stockPositionAveragePriceResponse = new StockPositionAveragePriceResponse(symbol, price, status);
        int i2 = ColorUtils + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return stockPositionAveragePriceResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 67;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.status;
        int i5 = i2 + 23;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Double component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.price;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 3;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.symbol;
        int i4 = i2 + 17;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 83 / 0;
        }
        return str;
    }

    public static /* synthetic */ StockPositionAveragePriceResponse copy$default(StockPositionAveragePriceResponse stockPositionAveragePriceResponse, String str, Double d, Integer num, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 117;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 79;
            int i7 = i6 % 128;
            ColorUtils = i7;
            if (i6 % 2 != 0) {
                String str2 = stockPositionAveragePriceResponse.symbol;
                throw null;
            }
            String str3 = stockPositionAveragePriceResponse.symbol;
            int i8 = i7 + 63;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            str = str3;
        }
        if ((i & 2) != 0) {
            d = stockPositionAveragePriceResponse.price;
        }
        if ((i & 4) != 0) {
            int i10 = FlutterError + 75;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
            num = stockPositionAveragePriceResponse.status;
        }
        return stockPositionAveragePriceResponse.copy(str, d, num);
    }

    public StockPositionAveragePriceResponse() {
        this(null, null, null, 7, null);
    }
}

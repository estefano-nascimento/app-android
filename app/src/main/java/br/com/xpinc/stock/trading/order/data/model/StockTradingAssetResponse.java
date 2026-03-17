package br.com.xpinc.stock.trading.order.data.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ0\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/model/StockTradingAssetResponse;", "", "", "image", "symbol", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/order/data/model/StockTradingAssetResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getImage", "getSymbol", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingAssetResponse {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String description;
    private final String image;
    private final String symbol;

    public StockTradingAssetResponse(@Json(name = "image") String str, @Json(name = "symbol") String str2, @Json(name = "description") String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.image = str;
        this.symbol = str2;
        this.description = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.image;
        String str2 = this.symbol;
        String str3 = this.description;
        StringBuilder sb = new StringBuilder("StockTradingAssetResponse(image=");
        sb.append(str);
        sb.append(", symbol=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.image.hashCode();
        int iHashCode3 = this.symbol.hashCode();
        String str = this.description;
        if (str == null) {
            int i2 = IsEnabledMessage + 15;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 109;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int i7 = (((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode;
        int i8 = IsEnabledMessage + 61;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return i7;
    }

    public final String getSymbol() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.symbol;
        int i5 = i3 + 123;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getImage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 93;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.image;
        int i4 = i2 + 103;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 77;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 115;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r6 instanceof br.com.xpinc.stock.trading.order.data.model.StockTradingAssetResponse) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xpinc.stock.trading.order.data.model.StockTradingAssetResponse) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.image, r6.image) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.symbol, r6.symbol) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        r6 = br.com.xpinc.stock.trading.order.data.model.StockTradingAssetResponse.ColorUtilsCompanion + 81;
        br.com.xpinc.stock.trading.order.data.model.StockTradingAssetResponse.IsEnabledMessage = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if ((r6 % 2) == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        r6 = 87 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0054, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.description, r6.description)) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0056, code lost:
    
        r6 = br.com.xpinc.stock.trading.order.data.model.StockTradingAssetResponse.ColorUtilsCompanion + 53;
        br.com.xpinc.stock.trading.order.data.model.StockTradingAssetResponse.IsEnabledMessage = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
    
        if ((r6 % 2) == 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0061, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0062, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0063, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r1 = r1 + 13;
        br.com.xpinc.stock.trading.order.data.model.StockTradingAssetResponse.IsEnabledMessage = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.order.data.model.StockTradingAssetResponse.ColorUtilsCompanion
            int r2 = r1 + 13
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingAssetResponse.IsEnabledMessage = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L16
            r2 = 73
            int r2 = r2 / r4
            if (r5 != r6) goto L20
            goto L18
        L16:
            if (r5 != r6) goto L20
        L18:
            int r1 = r1 + 13
            int r6 = r1 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingAssetResponse.IsEnabledMessage = r6
            int r1 = r1 % r0
            return r3
        L20:
            boolean r1 = r6 instanceof br.com.xpinc.stock.trading.order.data.model.StockTradingAssetResponse
            if (r1 != 0) goto L25
            return r4
        L25:
            br.com.xpinc.stock.trading.order.data.model.StockTradingAssetResponse r6 = (br.com.xpinc.stock.trading.order.data.model.StockTradingAssetResponse) r6
            java.lang.String r1 = r5.image
            java.lang.String r2 = r6.image
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L32
            return r4
        L32:
            java.lang.String r1 = r5.symbol
            java.lang.String r2 = r6.symbol
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L4b
            int r6 = br.com.xpinc.stock.trading.order.data.model.StockTradingAssetResponse.ColorUtilsCompanion
            int r6 = r6 + 81
            int r1 = r6 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingAssetResponse.IsEnabledMessage = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L4a
            r6 = 87
            int r6 = r6 / r4
        L4a:
            return r4
        L4b:
            java.lang.String r1 = r5.description
            java.lang.String r6 = r6.description
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            r6 = r6 ^ r3
            if (r6 == 0) goto L63
            int r6 = br.com.xpinc.stock.trading.order.data.model.StockTradingAssetResponse.ColorUtilsCompanion
            int r6 = r6 + 53
            int r1 = r6 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingAssetResponse.IsEnabledMessage = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L62
            return r3
        L62:
            return r4
        L63:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.order.data.model.StockTradingAssetResponse.equals(java.lang.Object):boolean");
    }

    public final StockTradingAssetResponse copy(@Json(name = "image") String image, @Json(name = "symbol") String symbol, @Json(name = "description") String description) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(image, "");
        Intrinsics.checkNotNullParameter(symbol, "");
        StockTradingAssetResponse stockTradingAssetResponse = new StockTradingAssetResponse(image, symbol, description);
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 78 / 0;
        }
        return stockTradingAssetResponse;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.description;
        int i4 = i3 + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.symbol;
        int i5 = i3 + 1;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 80 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.image;
        }
        throw null;
    }

    public static /* synthetic */ StockTradingAssetResponse copy$default(StockTradingAssetResponse stockTradingAssetResponse, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 53;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            int i5 = i4 + 37;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str = stockTradingAssetResponse.image;
        }
        if ((i & 2) != 0) {
            int i7 = IsEnabledMessage + 93;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            str2 = stockTradingAssetResponse.symbol;
        }
        if ((i & 4) != 0) {
            str3 = stockTradingAssetResponse.description;
        }
        return stockTradingAssetResponse.copy(str, str2, str3);
    }
}

package br.com.xpinc.stock.trading.order.data.model;

import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderSseAuthResponse;", "", "", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, "token", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderSseAuthResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getHost", "getToken"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderSseAuthResponse {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String host;
    private final String token;

    public StockTradingOrderSseAuthResponse(@Json(name = URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST) String str, @Json(name = "token") String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.host = str;
        this.token = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.host;
        String str2 = this.token;
        StringBuilder sb = new StringBuilder("StockTradingOrderSseAuthResponse(host=");
        sb.append(str);
        sb.append(", token=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.host.hashCode() * 31) + this.token.hashCode();
        int i4 = FlutterError + 119;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getToken() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 111;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.token;
        int i5 = i2 + 99;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getHost() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 121;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.host;
            int i4 = 44 / 0;
        } else {
            str = this.host;
        }
        int i5 = i2 + 93;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        if ((r6 instanceof br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse) != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
    
        r2 = r2 + 97;
        br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse.FlutterError = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
    
        r6 = (br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.host, r6.host) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
    
        r6 = br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse.ColorUtils + 67;
        br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse.FlutterError = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.token, r6.token) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        r6 = br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse.FlutterError + 35;
        br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r2 = r2 + 111;
        r6 = r2 % 128;
        br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse.FlutterError = r6;
        r2 = r2 % 2;
        r6 = r6 + 19;
        br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
    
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
            int r1 = br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse.FlutterError
            int r1 = r1 + 105
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse.ColorUtils = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L16
            r1 = 23
            int r1 = r1 / r4
            if (r5 != r6) goto L27
            goto L18
        L16:
            if (r5 != r6) goto L27
        L18:
            int r2 = r2 + 111
            int r6 = r2 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse.FlutterError = r6
            int r2 = r2 % r0
            int r6 = r6 + 19
            int r1 = r6 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse.ColorUtils = r1
            int r6 = r6 % r0
            return r3
        L27:
            boolean r1 = r6 instanceof br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse
            if (r1 != 0) goto L33
            int r2 = r2 + 97
            int r6 = r2 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse.FlutterError = r6
            int r2 = r2 % r0
            return r4
        L33:
            br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse r6 = (br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse) r6
            java.lang.String r1 = r5.host
            java.lang.String r2 = r6.host
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L49
            int r6 = br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse.ColorUtils
            int r6 = r6 + 67
            int r1 = r6 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse.FlutterError = r1
            int r6 = r6 % r0
            return r4
        L49:
            java.lang.String r1 = r5.token
            java.lang.String r6 = r6.token
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L5d
            int r6 = br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse.FlutterError
            int r6 = r6 + 35
            int r1 = r6 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse.ColorUtils = r1
            int r6 = r6 % r0
            return r4
        L5d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse.equals(java.lang.Object):boolean");
    }

    public final StockTradingOrderSseAuthResponse copy(@Json(name = URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST) String host, @Json(name = "token") String token) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(host, "");
        Intrinsics.checkNotNullParameter(token, "");
        StockTradingOrderSseAuthResponse stockTradingOrderSseAuthResponse = new StockTradingOrderSseAuthResponse(host, token);
        int i2 = FlutterError + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingOrderSseAuthResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 57;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.token;
        int i5 = i2 + 57;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.host;
        int i5 = i3 + 101;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ StockTradingOrderSseAuthResponse copy$default(StockTradingOrderSseAuthResponse stockTradingOrderSseAuthResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 43;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = stockTradingOrderSseAuthResponse.host;
        }
        if ((i & 2) != 0) {
            int i6 = i3 + 111;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                String str3 = stockTradingOrderSseAuthResponse.token;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = stockTradingOrderSseAuthResponse.token;
        }
        return stockTradingOrderSseAuthResponse.copy(str, str2);
    }
}

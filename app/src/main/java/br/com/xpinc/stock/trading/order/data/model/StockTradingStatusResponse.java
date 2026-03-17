package br.com.xpinc.stock.trading.order.data.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/model/StockTradingStatusResponse;", "", "", "id", "", "description", "date", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "copy", "(ILjava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/order/data/model/StockTradingStatusResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getId", "Ljava/lang/String;", "getDescription", "getDate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingStatusResponse {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final String date;
    private final String description;
    private final int id;

    public StockTradingStatusResponse(@Json(name = "id") int i, @Json(name = "description") String str, @Json(name = "date") String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.id = i;
        this.description = str;
        this.date = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.id;
        String str = this.description;
        String str2 = this.date;
        StringBuilder sb = new StringBuilder("StockTradingStatusResponse(id=");
        sb.append(i2);
        sb.append(", description=");
        sb.append(str);
        sb.append(", date=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 61;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.id * 31) + this.description.hashCode()) * 31) + this.date.hashCode();
        int i4 = ColorUtilsCompanion + 103;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.id;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.description;
        if (i3 == 0) {
            int i4 = 63 / 0;
        }
        return str;
    }

    public final String getDate() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 95;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.date;
            int i4 = 71 / 0;
        } else {
            str = this.date;
        }
        int i5 = i2 + 89;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r7 instanceof br.com.xpinc.stock.trading.order.data.model.StockTradingStatusResponse) == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        r7 = (br.com.xpinc.stock.trading.order.data.model.StockTradingStatusResponse) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
    
        if (r6.id == r7.id) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        r3 = r3 + 91;
        br.com.xpinc.stock.trading.order.data.model.StockTradingStatusResponse.ColorUtilsCompanion = r3 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        if ((r3 % 2) == 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
    
        r7 = 48 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.description, r7.description) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0043, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.date, r7.date) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004f, code lost:
    
        r7 = br.com.xpinc.stock.trading.order.data.model.StockTradingStatusResponse.ColorUtilsCompanion + 11;
        br.com.xpinc.stock.trading.order.data.model.StockTradingStatusResponse.FlutterError = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
    
        if ((r7 % 2) == 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005a, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:
    
        r7 = null;
        r7.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005f, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0060, code lost:
    
        r1 = r1 + 65;
        br.com.xpinc.stock.trading.order.data.model.StockTradingStatusResponse.FlutterError = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0067, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r1 = r1 + 71;
        br.com.xpinc.stock.trading.order.data.model.StockTradingStatusResponse.FlutterError = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.order.data.model.StockTradingStatusResponse.ColorUtilsCompanion
            int r2 = r1 + 1
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingStatusResponse.FlutterError = r3
            int r2 = r2 % r0
            r4 = 1
            r5 = 0
            if (r2 != 0) goto L16
            r2 = 67
            int r2 = r2 / r5
            if (r6 != r7) goto L20
            goto L18
        L16:
            if (r6 != r7) goto L20
        L18:
            int r1 = r1 + 71
            int r7 = r1 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingStatusResponse.FlutterError = r7
            int r1 = r1 % r0
            return r4
        L20:
            boolean r2 = r7 instanceof br.com.xpinc.stock.trading.order.data.model.StockTradingStatusResponse
            if (r2 == 0) goto L60
            br.com.xpinc.stock.trading.order.data.model.StockTradingStatusResponse r7 = (br.com.xpinc.stock.trading.order.data.model.StockTradingStatusResponse) r7
            int r1 = r6.id
            int r2 = r7.id
            if (r1 == r2) goto L39
            int r3 = r3 + 91
            int r7 = r3 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingStatusResponse.ColorUtilsCompanion = r7
            int r3 = r3 % r0
            if (r3 == 0) goto L38
            r7 = 48
            int r7 = r7 / r5
        L38:
            return r5
        L39:
            java.lang.String r1 = r6.description
            java.lang.String r2 = r7.description
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L44
            return r5
        L44:
            java.lang.String r1 = r6.date
            java.lang.String r7 = r7.date
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
            if (r7 != 0) goto L4f
            return r5
        L4f:
            int r7 = br.com.xpinc.stock.trading.order.data.model.StockTradingStatusResponse.ColorUtilsCompanion
            int r7 = r7 + 11
            int r1 = r7 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingStatusResponse.FlutterError = r1
            int r7 = r7 % r0
            if (r7 == 0) goto L5b
            return r4
        L5b:
            r7 = 0
            r7.hashCode()
            throw r7
        L60:
            int r1 = r1 + 65
            int r7 = r1 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingStatusResponse.FlutterError = r7
            int r1 = r1 % r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.order.data.model.StockTradingStatusResponse.equals(java.lang.Object):boolean");
    }

    public final StockTradingStatusResponse copy(@Json(name = "id") int id, @Json(name = "description") String description, @Json(name = "date") String date) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(date, "");
        StockTradingStatusResponse stockTradingStatusResponse = new StockTradingStatusResponse(id, description, date);
        int i2 = ColorUtilsCompanion + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingStatusResponse;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.date;
        if (i3 != 0) {
            int i4 = 0 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 83;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 101;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.id;
        int i6 = i2 + 113;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 72 / 0;
        }
        return i5;
    }

    public static /* synthetic */ StockTradingStatusResponse copy$default(StockTradingStatusResponse stockTradingStatusResponse, int i, String str, String str2, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion;
        int i5 = i4 + 67;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0 && (i2 & 1) != 0) {
            i = stockTradingStatusResponse.id;
        }
        Object obj2 = null;
        if ((i2 & 2) != 0) {
            int i6 = i4 + 9;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                String str3 = stockTradingStatusResponse.description;
                obj2.hashCode();
                throw null;
            }
            str = stockTradingStatusResponse.description;
        }
        if ((i2 & 4) != 0) {
            int i7 = FlutterError + 17;
            int i8 = i7 % 128;
            ColorUtilsCompanion = i8;
            if (i7 % 2 != 0) {
                String str4 = stockTradingStatusResponse.date;
                throw null;
            }
            str2 = stockTradingStatusResponse.date;
            int i9 = i8 + 39;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
        }
        return stockTradingStatusResponse.copy(i, str, str2);
    }
}

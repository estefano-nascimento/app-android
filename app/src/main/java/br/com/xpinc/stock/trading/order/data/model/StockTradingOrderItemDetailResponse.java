package br.com.xpinc.stock.trading.order.data.model;

import com.squareup.moshi.Json;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ:\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u0005\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u0007\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderItemDetailResponse;", "", "", Constants.KEY, "", "isKeyBold", "value", "isValueBold", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "component4", "copy", "(Ljava/lang/String;ZLjava/lang/String;Z)Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderItemDetailResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getKey", "Z", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderItemDetailResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final boolean isKeyBold;
    private final boolean isValueBold;
    private final String key;
    private final String value;

    public StockTradingOrderItemDetailResponse(@Json(name = Constants.KEY) String str, @Json(name = "isKeyBold") boolean z, @Json(name = "value") String str2, @Json(name = "isValueBold") boolean z2) {
        Intrinsics.checkNotNullParameter(str, "");
        this.key = str;
        this.isKeyBold = z;
        this.value = str2;
        this.isValueBold = z2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.key;
        boolean z = this.isKeyBold;
        String str2 = this.value;
        boolean z2 = this.isValueBold;
        StringBuilder sb = new StringBuilder("StockTradingOrderItemDetailResponse(key=");
        sb.append(str);
        sb.append(", isKeyBold=");
        sb.append(z);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", isValueBold=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 74 / 0;
        }
        return string;
    }

    public final boolean isValueBold() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 101;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isValueBold;
        int i5 = i2 + 123;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean isKeyBold() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 67;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isKeyBold;
        int i5 = i2 + 93;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 31 / 0;
        }
        return z;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.key.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.isKeyBold);
        String str = this.value;
        if (str == null) {
            int i2 = IsEnabledMessage + 111;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int iM2 = (((((iHashCode2 * 31) + iM) * 31) + iHashCode) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isValueBold);
        int i4 = IsEnabledMessage + 117;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iM2;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.value;
        int i4 = i2 + 107;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getKey() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 119;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.key;
        int i5 = i2 + 115;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
    
        r6 = 10 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        if ((r6 instanceof br.com.xpinc.stock.trading.order.data.model.StockTradingOrderItemDetailResponse) == true) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
    
        r1 = r1 + 35;
        r6 = r1 % 128;
        br.com.xpinc.stock.trading.order.data.model.StockTradingOrderItemDetailResponse.FlutterError = r6;
        r1 = r1 % 2;
        r6 = r6 + 1;
        br.com.xpinc.stock.trading.order.data.model.StockTradingOrderItemDetailResponse.IsEnabledMessage = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        r6 = (br.com.xpinc.stock.trading.order.data.model.StockTradingOrderItemDetailResponse) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.key, r6.key)) == true) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
    
        if (r5.isKeyBold == r6.isKeyBold) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
    
        r6 = br.com.xpinc.stock.trading.order.data.model.StockTradingOrderItemDetailResponse.IsEnabledMessage + 111;
        br.com.xpinc.stock.trading.order.data.model.StockTradingOrderItemDetailResponse.FlutterError = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.value, r6.value) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0062, code lost:
    
        if (r5.isValueBold == r6.isValueBold) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0065, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0066, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        r1 = r1 + 109;
        br.com.xpinc.stock.trading.order.data.model.StockTradingOrderItemDetailResponse.FlutterError = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        if ((r1 % 2) != 0) goto L11;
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
            int r1 = br.com.xpinc.stock.trading.order.data.model.StockTradingOrderItemDetailResponse.IsEnabledMessage
            int r2 = r1 + 49
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingOrderItemDetailResponse.FlutterError = r3
            int r2 = r2 % r0
            r3 = 0
            r4 = 1
            if (r2 != 0) goto L15
            r2 = 1
            int r2 = r2 / r3
            if (r5 != r6) goto L24
            goto L17
        L15:
            if (r5 != r6) goto L24
        L17:
            int r1 = r1 + 109
            int r6 = r1 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingOrderItemDetailResponse.FlutterError = r6
            int r1 = r1 % r0
            if (r1 != 0) goto L23
            r6 = 10
            int r6 = r6 / r3
        L23:
            return r4
        L24:
            boolean r2 = r6 instanceof br.com.xpinc.stock.trading.order.data.model.StockTradingOrderItemDetailResponse
            if (r2 == r4) goto L36
            int r1 = r1 + 35
            int r6 = r1 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingOrderItemDetailResponse.FlutterError = r6
            int r1 = r1 % r0
            int r6 = r6 + r4
            int r1 = r6 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingOrderItemDetailResponse.IsEnabledMessage = r1
            int r6 = r6 % r0
            return r3
        L36:
            br.com.xpinc.stock.trading.order.data.model.StockTradingOrderItemDetailResponse r6 = (br.com.xpinc.stock.trading.order.data.model.StockTradingOrderItemDetailResponse) r6
            java.lang.String r1 = r5.key
            java.lang.String r2 = r6.key
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r1 = r1 ^ r4
            if (r1 == r4) goto L66
            boolean r1 = r5.isKeyBold
            boolean r2 = r6.isKeyBold
            if (r1 == r2) goto L53
            int r6 = br.com.xpinc.stock.trading.order.data.model.StockTradingOrderItemDetailResponse.IsEnabledMessage
            int r6 = r6 + 111
            int r1 = r6 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingOrderItemDetailResponse.FlutterError = r1
            int r6 = r6 % r0
            return r3
        L53:
            java.lang.String r0 = r5.value
            java.lang.String r1 = r6.value
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L5e
            return r3
        L5e:
            boolean r0 = r5.isValueBold
            boolean r6 = r6.isValueBold
            if (r0 == r6) goto L65
            return r3
        L65:
            return r4
        L66:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.order.data.model.StockTradingOrderItemDetailResponse.equals(java.lang.Object):boolean");
    }

    public final StockTradingOrderItemDetailResponse copy(@Json(name = Constants.KEY) String key, @Json(name = "isKeyBold") boolean isKeyBold, @Json(name = "value") String value, @Json(name = "isValueBold") boolean isValueBold) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(key, "");
        StockTradingOrderItemDetailResponse stockTradingOrderItemDetailResponse = new StockTradingOrderItemDetailResponse(key, isKeyBold, value, isValueBold);
        int i2 = IsEnabledMessage + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderItemDetailResponse;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isValueBold;
        if (i3 != 0) {
            int i4 = 99 / 0;
        }
        return z;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.value;
        int i4 = i3 + 9;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isKeyBold;
        int i5 = i2 + 121;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.key;
        int i5 = i3 + 23;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ StockTradingOrderItemDetailResponse copy$default(StockTradingOrderItemDetailResponse stockTradingOrderItemDetailResponse, String str, boolean z, String str2, boolean z2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 79;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str = stockTradingOrderItemDetailResponse.key;
        }
        if ((i & 2) != 0) {
            z = stockTradingOrderItemDetailResponse.isKeyBold;
        }
        if ((i & 4) != 0) {
            int i6 = i4 + 75;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                String str3 = stockTradingOrderItemDetailResponse.value;
                throw null;
            }
            str2 = stockTradingOrderItemDetailResponse.value;
        }
        if ((i & 8) != 0) {
            z2 = stockTradingOrderItemDetailResponse.isValueBold;
        }
        return stockTradingOrderItemDetailResponse.copy(str, z, str2, z2);
    }
}

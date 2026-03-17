package br.com.xpinc.stock.trading.order.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingStatus;", "", "", "id", "", "description", "date", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "copy", "(ILjava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingStatus;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getId", "Ljava/lang/String;", "getDescription", "getDate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingStatus {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final String date;
    private final String description;
    private final int id;

    public StockTradingStatus(int i, String str, String str2) {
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
        StringBuilder sb = new StringBuilder("StockTradingStatus(id=");
        sb.append(i2);
        sb.append(", description=");
        sb.append(str);
        sb.append(", date=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessage + 87;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.id * 31) + this.description.hashCode()) * 31) + this.date.hashCode();
        int i4 = ColorUtils + 39;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.id;
        int i6 = i3 + 35;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 93;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 113;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 49 / 0;
        }
        return str;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.date;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r6 instanceof br.com.xpinc.stock.trading.order.domain.model.StockTradingStatus) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xpinc.stock.trading.order.domain.model.StockTradingStatus) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if (r5.id == r6.id) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.description, r6.description) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        r6 = br.com.xpinc.stock.trading.order.domain.model.StockTradingStatus.IsEnabledMessage + 3;
        br.com.xpinc.stock.trading.order.domain.model.StockTradingStatus.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.date, r6.date) != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r2 = r2 + 89;
        br.com.xpinc.stock.trading.order.domain.model.StockTradingStatus.ColorUtils = r2 % 128;
        r2 = r2 % 2;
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
            int r1 = br.com.xpinc.stock.trading.order.domain.model.StockTradingStatus.ColorUtils
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.order.domain.model.StockTradingStatus.IsEnabledMessage = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L16
            r1 = 76
            int r1 = r1 / r4
            if (r5 != r6) goto L20
            goto L18
        L16:
            if (r5 != r6) goto L20
        L18:
            int r2 = r2 + 89
            int r6 = r2 % 128
            br.com.xpinc.stock.trading.order.domain.model.StockTradingStatus.ColorUtils = r6
            int r2 = r2 % r0
            return r3
        L20:
            boolean r1 = r6 instanceof br.com.xpinc.stock.trading.order.domain.model.StockTradingStatus
            if (r1 != 0) goto L25
            return r4
        L25:
            br.com.xpinc.stock.trading.order.domain.model.StockTradingStatus r6 = (br.com.xpinc.stock.trading.order.domain.model.StockTradingStatus) r6
            int r1 = r5.id
            int r2 = r6.id
            if (r1 == r2) goto L2e
            return r4
        L2e:
            java.lang.String r1 = r5.description
            java.lang.String r2 = r6.description
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L42
            int r6 = br.com.xpinc.stock.trading.order.domain.model.StockTradingStatus.IsEnabledMessage
            int r6 = r6 + 3
            int r1 = r6 % 128
            br.com.xpinc.stock.trading.order.domain.model.StockTradingStatus.ColorUtils = r1
            int r6 = r6 % r0
            return r4
        L42:
            java.lang.String r0 = r5.date
            java.lang.String r6 = r6.date
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto L4d
            return r4
        L4d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.order.domain.model.StockTradingStatus.equals(java.lang.Object):boolean");
    }

    public final StockTradingStatus copy(int id, String description, String date) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(date, "");
        StockTradingStatus stockTradingStatus = new StockTradingStatus(id, description, date);
        int i2 = IsEnabledMessage + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingStatus;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.date;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 81;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.id;
        int i6 = i3 + 117;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public static /* synthetic */ StockTradingStatus copy$default(StockTradingStatus stockTradingStatus, int i, String str, String str2, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i4 = IsEnabledMessage + 15;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            i = stockTradingStatus.id;
        }
        if ((i2 & 2) != 0) {
            str = stockTradingStatus.description;
        }
        if ((i2 & 4) != 0) {
            str2 = stockTradingStatus.date;
            int i6 = ColorUtils + 19;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        return stockTradingStatus.copy(i, str, str2);
    }
}

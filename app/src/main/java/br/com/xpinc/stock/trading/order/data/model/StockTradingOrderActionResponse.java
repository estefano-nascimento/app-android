package br.com.xpinc.stock.trading.order.data.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJL\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00022\b\b\u0003\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b \u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\fR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\"\u0010\fR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b#\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderActionResponse;", "", "", "showEdit", "showCancel", "showResend", "showApprove", "showReject", "showDetails", "<init>", "(ZZZZZZ)V", "component1", "()Z", "component2", "component3", "component4", "component5", "component6", "copy", "(ZZZZZZ)Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderActionResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getShowEdit", "getShowCancel", "getShowResend", "getShowApprove", "getShowReject", "getShowDetails"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderActionResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final boolean showApprove;
    private final boolean showCancel;
    private final boolean showDetails;
    private final boolean showEdit;
    private final boolean showReject;
    private final boolean showResend;

    public StockTradingOrderActionResponse(@Json(name = "showEdit") boolean z, @Json(name = "showCancel") boolean z2, @Json(name = "showResend") boolean z3, @Json(name = "showApprove") boolean z4, @Json(name = "showReject") boolean z5, @Json(name = "showDetail") boolean z6) {
        this.showEdit = z;
        this.showCancel = z2;
        this.showResend = z3;
        this.showApprove = z4;
        this.showReject = z5;
        this.showDetails = z6;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.showEdit;
        boolean z2 = this.showCancel;
        boolean z3 = this.showResend;
        boolean z4 = this.showApprove;
        boolean z5 = this.showReject;
        boolean z6 = this.showDetails;
        StringBuilder sb = new StringBuilder("StockTradingOrderActionResponse(showEdit=");
        sb.append(z);
        sb.append(", showCancel=");
        sb.append(z2);
        sb.append(", showResend=");
        sb.append(z3);
        sb.append(", showApprove=");
        sb.append(z4);
        sb.append(", showReject=");
        sb.append(z5);
        sb.append(", showDetails=");
        sb.append(z6);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((((((((UByte$$ExternalSyntheticBackport0.m(this.showEdit) * 31) + UByte$$ExternalSyntheticBackport0.m(this.showCancel)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.showResend)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.showApprove)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.showReject)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.showDetails);
        int i4 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    public final boolean getShowResend() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.showResend;
        int i5 = i3 + 91;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getShowReject() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.showReject;
        int i5 = i3 + 27;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean getShowEdit() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 1;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.showEdit;
        int i4 = i2 + 87;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final boolean getShowDetails() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 27;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.showDetails;
        int i5 = i2 + 87;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean getShowCancel() {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 21;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            z = this.showCancel;
            int i4 = 7 / 0;
        } else {
            z = this.showCancel;
        }
        int i5 = i2 + 5;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 16 / 0;
        }
        return z;
    }

    public final boolean getShowApprove() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.showApprove;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r8 instanceof br.com.xpinc.stock.trading.order.data.model.StockTradingOrderActionResponse) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r1 = r1 + 27;
        br.com.xpinc.stock.trading.order.data.model.StockTradingOrderActionResponse.ColorUtilsCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r8 = (br.com.xpinc.stock.trading.order.data.model.StockTradingOrderActionResponse) r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if (r7.showEdit == r8.showEdit) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
    
        if (r7.showCancel == r8.showCancel) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
    
        if (r7.showResend == r8.showResend) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0040, code lost:
    
        if (r7.showApprove == r8.showApprove) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0042, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0047, code lost:
    
        if (r7.showReject == r8.showReject) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0049, code lost:
    
        r1 = r1 + 115;
        br.com.xpinc.stock.trading.order.data.model.StockTradingOrderActionResponse.ColorUtilsCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0050, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0055, code lost:
    
        if (r7.showDetails == r8.showDetails) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0057, code lost:
    
        r3 = r3 + 111;
        r8 = r3 % 128;
        br.com.xpinc.stock.trading.order.data.model.StockTradingOrderActionResponse.IsEnabledMessageCompanion = r8;
        r3 = r3 % 2;
        r8 = r8 + 3;
        br.com.xpinc.stock.trading.order.data.model.StockTradingOrderActionResponse.ColorUtilsCompanion = r8 % 128;
        r8 = r8 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0065, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0066, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r7 == r8) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r7 == r8) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r8) {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.order.data.model.StockTradingOrderActionResponse.IsEnabledMessageCompanion
            int r2 = r1 + 63
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingOrderActionResponse.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L16
            r2 = 22
            int r2 = r2 / r5
            if (r7 != r8) goto L19
            goto L18
        L16:
            if (r7 != r8) goto L19
        L18:
            return r4
        L19:
            boolean r2 = r8 instanceof br.com.xpinc.stock.trading.order.data.model.StockTradingOrderActionResponse
            if (r2 != 0) goto L25
            int r1 = r1 + 27
            int r8 = r1 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingOrderActionResponse.ColorUtilsCompanion = r8
            int r1 = r1 % r0
            return r5
        L25:
            br.com.xpinc.stock.trading.order.data.model.StockTradingOrderActionResponse r8 = (br.com.xpinc.stock.trading.order.data.model.StockTradingOrderActionResponse) r8
            boolean r2 = r7.showEdit
            boolean r6 = r8.showEdit
            if (r2 == r6) goto L2e
            return r5
        L2e:
            boolean r2 = r7.showCancel
            boolean r6 = r8.showCancel
            if (r2 == r6) goto L35
            return r5
        L35:
            boolean r2 = r7.showResend
            boolean r6 = r8.showResend
            if (r2 == r6) goto L3c
            return r5
        L3c:
            boolean r2 = r7.showApprove
            boolean r6 = r8.showApprove
            if (r2 == r6) goto L43
            return r5
        L43:
            boolean r2 = r7.showReject
            boolean r6 = r8.showReject
            if (r2 == r6) goto L51
            int r1 = r1 + 115
            int r8 = r1 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingOrderActionResponse.ColorUtilsCompanion = r8
            int r1 = r1 % r0
            return r5
        L51:
            boolean r1 = r7.showDetails
            boolean r8 = r8.showDetails
            if (r1 == r8) goto L66
            int r3 = r3 + 111
            int r8 = r3 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingOrderActionResponse.IsEnabledMessageCompanion = r8
            int r3 = r3 % r0
            int r8 = r8 + 3
            int r1 = r8 % 128
            br.com.xpinc.stock.trading.order.data.model.StockTradingOrderActionResponse.ColorUtilsCompanion = r1
            int r8 = r8 % r0
            return r5
        L66:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.order.data.model.StockTradingOrderActionResponse.equals(java.lang.Object):boolean");
    }

    public final StockTradingOrderActionResponse copy(@Json(name = "showEdit") boolean showEdit, @Json(name = "showCancel") boolean showCancel, @Json(name = "showResend") boolean showResend, @Json(name = "showApprove") boolean showApprove, @Json(name = "showReject") boolean showReject, @Json(name = "showDetail") boolean showDetails) {
        int i = 2 % 2;
        StockTradingOrderActionResponse stockTradingOrderActionResponse = new StockTradingOrderActionResponse(showEdit, showCancel, showResend, showApprove, showReject, showDetails);
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 25 / 0;
        }
        return stockTradingOrderActionResponse;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 13;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.showDetails;
        int i5 = i2 + 101;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.showReject;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 35;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        boolean z = this.showApprove;
        int i4 = i2 + 121;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 44 / 0;
        }
        return z;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.showResend;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component2() {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 123;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            z = this.showCancel;
            int i4 = 21 / 0;
        } else {
            z = this.showCancel;
        }
        int i5 = i2 + 49;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 18 / 0;
        }
        return z;
    }

    public final boolean component1() {
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 37;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            z = this.showEdit;
            int i4 = 1 / 0;
        } else {
            z = this.showEdit;
        }
        int i5 = i2 + 123;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public static /* synthetic */ StockTradingOrderActionResponse copy$default(StockTradingOrderActionResponse stockTradingOrderActionResponse, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 61;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            z = stockTradingOrderActionResponse.showEdit;
        }
        boolean z7 = z;
        if ((i & 2) != 0) {
            z2 = stockTradingOrderActionResponse.showCancel;
        }
        boolean z8 = z2;
        if ((i & 4) != 0) {
            z3 = stockTradingOrderActionResponse.showResend;
        }
        boolean z9 = z3;
        if ((i & 8) != 0) {
            int i5 = ColorUtilsCompanion + 59;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                boolean z10 = stockTradingOrderActionResponse.showApprove;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            z4 = stockTradingOrderActionResponse.showApprove;
        }
        boolean z11 = z4;
        if ((i & 16) != 0) {
            z5 = stockTradingOrderActionResponse.showReject;
        }
        boolean z12 = z5;
        if ((i & 32) != 0) {
            z6 = stockTradingOrderActionResponse.showDetails;
        }
        return stockTradingOrderActionResponse.copy(z7, z8, z9, z11, z12, z6);
    }
}

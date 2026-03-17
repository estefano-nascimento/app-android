package br.com.xpinc.stock.trading.order.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJL\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b \u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\fR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\"\u0010\fR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b#\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAction;", "", "", "showEdit", "showCancel", "showResend", "showApprove", "showReject", "showDetails", "<init>", "(ZZZZZZ)V", "component1", "()Z", "component2", "component3", "component4", "component5", "component6", "copy", "(ZZZZZZ)Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAction;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getShowEdit", "getShowCancel", "getShowResend", "getShowApprove", "getShowReject", "getShowDetails"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderAction {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final boolean showApprove;
    private final boolean showCancel;
    private final boolean showDetails;
    private final boolean showEdit;
    private final boolean showReject;
    private final boolean showResend;

    public StockTradingOrderAction(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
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
        StringBuilder sb = new StringBuilder("StockTradingOrderAction(showEdit=");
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
        int i2 = FlutterError + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((((((((UByte$$ExternalSyntheticBackport0.m(this.showEdit) * 31) + UByte$$ExternalSyntheticBackport0.m(this.showCancel)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.showResend)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.showApprove)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.showReject)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.showDetails);
        int i4 = FlutterError + 41;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    public final boolean getShowResend() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.showResend;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getShowReject() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.showReject;
        int i5 = i3 + 95;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final boolean getShowEdit() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 123;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.showEdit;
        int i5 = i2 + 77;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final boolean getShowDetails() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.showDetails;
        int i5 = i3 + 115;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getShowCancel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.showCancel;
        int i5 = i3 + 75;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean getShowApprove() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.showApprove;
        int i5 = i2 + 41;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 47;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof StockTradingOrderAction)) {
            return false;
        }
        StockTradingOrderAction stockTradingOrderAction = (StockTradingOrderAction) other;
        if (this.showEdit != stockTradingOrderAction.showEdit) {
            int i4 = ColorUtilsCompanion + 123;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.showCancel != stockTradingOrderAction.showCancel) {
            return false;
        }
        if (this.showResend == stockTradingOrderAction.showResend) {
            return this.showApprove == stockTradingOrderAction.showApprove && this.showReject == stockTradingOrderAction.showReject && this.showDetails == stockTradingOrderAction.showDetails;
        }
        int i6 = FlutterError + 87;
        ColorUtilsCompanion = i6 % 128;
        return i6 % 2 == 0;
    }

    public final StockTradingOrderAction copy(boolean showEdit, boolean showCancel, boolean showResend, boolean showApprove, boolean showReject, boolean showDetails) {
        int i = 2 % 2;
        StockTradingOrderAction stockTradingOrderAction = new StockTradingOrderAction(showEdit, showCancel, showResend, showApprove, showReject, showDetails);
        int i2 = FlutterError + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingOrderAction;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 17;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.showDetails;
        int i5 = i2 + 101;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 91;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.showReject;
        int i4 = i2 + 21;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.showApprove;
        }
        throw null;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 117;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.showResend;
        int i4 = i2 + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        boolean z = this.showCancel;
        int i4 = i2 + 43;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.showEdit;
        int i5 = i3 + 119;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 52 / 0;
        }
        return z;
    }

    public static /* synthetic */ StockTradingOrderAction copy$default(StockTradingOrderAction stockTradingOrderAction, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, Object obj) {
        boolean z7;
        boolean z8;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 1;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        boolean z9 = (i & 1) != 0 ? stockTradingOrderAction.showEdit : z;
        boolean z10 = (i & 2) != 0 ? stockTradingOrderAction.showCancel : z2;
        if ((i & 4) != 0) {
            z7 = stockTradingOrderAction.showResend;
            int i6 = i4 + 53;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        } else {
            z7 = z3;
        }
        boolean z11 = (i & 8) != 0 ? stockTradingOrderAction.showApprove : z4;
        boolean z12 = (i & 16) != 0 ? stockTradingOrderAction.showReject : z5;
        if ((i & 32) != 0) {
            z8 = stockTradingOrderAction.showDetails;
            int i8 = i4 + 85;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
        } else {
            z8 = z6;
        }
        return stockTradingOrderAction.copy(z9, z10, z7, z11, z12, z8);
    }
}

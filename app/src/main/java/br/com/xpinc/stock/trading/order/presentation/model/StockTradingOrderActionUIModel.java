package br.com.xpinc.stock.trading.order.presentation.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJL\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\fJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\fR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b!\u0010\fR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\"\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderActionUIModel;", "", "", "showCancel", "showResend", "showApprove", "showReject", "showDetails", "showEdit", "<init>", "(IIIIII)V", "component1", "()I", "component2", "component3", "component4", "component5", "component6", "copy", "(IIIIII)Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderActionUIModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getShowCancel", "getShowResend", "getShowApprove", "getShowReject", "getShowDetails", "getShowEdit"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderActionUIModel {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final int showApprove;
    private final int showCancel;
    private final int showDetails;
    private final int showEdit;
    private final int showReject;
    private final int showResend;

    public StockTradingOrderActionUIModel(int i, int i2, int i3, int i4, int i5, int i6) {
        this.showCancel = i;
        this.showResend = i2;
        this.showApprove = i3;
        this.showReject = i4;
        this.showDetails = i5;
        this.showEdit = i6;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.showCancel;
        int i3 = this.showResend;
        int i4 = this.showApprove;
        int i5 = this.showReject;
        int i6 = this.showDetails;
        int i7 = this.showEdit;
        StringBuilder sb = new StringBuilder("StockTradingOrderActionUIModel(showCancel=");
        sb.append(i2);
        sb.append(", showResend=");
        sb.append(i3);
        sb.append(", showApprove=");
        sb.append(i4);
        sb.append(", showReject=");
        sb.append(i5);
        sb.append(", showDetails=");
        sb.append(i6);
        sb.append(", showEdit=");
        sb.append(i7);
        sb.append(")");
        String string = sb.toString();
        int i8 = IsEnabledMessageCompanion + 23;
        FlutterError = i8 % 128;
        if (i8 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 123;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = (((((((((this.showCancel * 31) + this.showResend) * 31) + this.showApprove) * 31) + this.showReject) * 31) + this.showDetails) * 31) + this.showEdit;
        int i6 = i2 + 93;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getShowResend() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 33;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.showResend;
        int i6 = i2 + 29;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getShowReject() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 119;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.showReject;
        int i6 = i2 + 19;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getShowEdit() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 63;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this.showEdit;
        int i5 = i2 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public final int getShowDetails() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.showDetails;
        int i6 = i3 + 117;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getShowCancel() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 107;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 == 0) {
            i = this.showCancel;
            int i5 = 55 / 0;
        } else {
            i = this.showCancel;
        }
        int i6 = i4 + 99;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final int getShowApprove() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.showApprove;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 7;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            int i4 = i2 + 55;
            FlutterError = i4 % 128;
            return i4 % 2 != 0;
        }
        if (!(other instanceof StockTradingOrderActionUIModel)) {
            return false;
        }
        StockTradingOrderActionUIModel stockTradingOrderActionUIModel = (StockTradingOrderActionUIModel) other;
        if (this.showCancel == stockTradingOrderActionUIModel.showCancel) {
            return this.showResend == stockTradingOrderActionUIModel.showResend && this.showApprove == stockTradingOrderActionUIModel.showApprove && this.showReject == stockTradingOrderActionUIModel.showReject && this.showDetails == stockTradingOrderActionUIModel.showDetails && this.showEdit == stockTradingOrderActionUIModel.showEdit;
        }
        int i5 = i2 + 81;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final StockTradingOrderActionUIModel copy(int showCancel, int showResend, int showApprove, int showReject, int showDetails, int showEdit) {
        int i = 2 % 2;
        StockTradingOrderActionUIModel stockTradingOrderActionUIModel = new StockTradingOrderActionUIModel(showCancel, showResend, showApprove, showReject, showDetails, showEdit);
        int i2 = IsEnabledMessageCompanion + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderActionUIModel;
    }

    public final int component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.showEdit;
        int i6 = i2 + 15;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.showDetails;
        int i6 = i3 + 71;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 21 / 0;
        }
        return i5;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.showReject;
        int i6 = i3 + 35;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 77;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.showApprove;
        int i5 = i2 + 75;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int component2() {
        int i;
        int i2 = 2 % 2;
        int i3 = FlutterError + 7;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 != 0) {
            i = this.showResend;
            int i5 = 73 / 0;
        } else {
            i = this.showResend;
        }
        int i6 = i4 + 103;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 59 / 0;
        }
        return i;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.showCancel;
        if (i3 == 0) {
            int i5 = 48 / 0;
        }
        return i4;
    }

    public static /* synthetic */ StockTradingOrderActionUIModel copy$default(StockTradingOrderActionUIModel stockTradingOrderActionUIModel, int i, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
        int i8;
        int i9;
        int i10;
        int i11 = 2 % 2;
        if ((i7 & 1) != 0) {
            i8 = stockTradingOrderActionUIModel.showCancel;
            int i12 = FlutterError + 125;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
        } else {
            i8 = i;
        }
        int i14 = (i7 & 2) != 0 ? stockTradingOrderActionUIModel.showResend : i2;
        if ((i7 & 4) != 0) {
            int i15 = IsEnabledMessageCompanion + 29;
            FlutterError = i15 % 128;
            if (i15 % 2 == 0) {
                int i16 = stockTradingOrderActionUIModel.showApprove;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            i9 = stockTradingOrderActionUIModel.showApprove;
        } else {
            i9 = i3;
        }
        int i17 = (i7 & 8) != 0 ? stockTradingOrderActionUIModel.showReject : i4;
        int i18 = (i7 & 16) != 0 ? stockTradingOrderActionUIModel.showDetails : i5;
        if ((i7 & 32) != 0) {
            int i19 = FlutterError + 121;
            IsEnabledMessageCompanion = i19 % 128;
            int i20 = i19 % 2;
            i10 = stockTradingOrderActionUIModel.showEdit;
        } else {
            i10 = i6;
        }
        return stockTradingOrderActionUIModel.copy(i8, i14, i9, i17, i18, i10);
    }
}

package br.com.xpinc.stock.trading.order.presentation.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b3\b\u0086\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0012\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0010\u0010\u001f\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001bJ\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001bJ\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001bJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001bJ\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b+\u0010*J\u0010\u0010,\u001a\u00020\u0015HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0015HÆ\u0003¢\u0006\u0004\b.\u0010-J®\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u0015HÆ\u0001¢\u0006\u0004\b/\u00100J\u001a\u00102\u001a\u00020\u00152\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b4\u0010 J\u0010\u00105\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b5\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00106\u001a\u0004\b7\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00106\u001a\u0004\b8\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\b9\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00106\u001a\u0004\b:\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010;\u001a\u0004\b<\u0010 R\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00106\u001a\u0004\b=\u0010\u001bR\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00106\u001a\u0004\b>\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00106\u001a\u0004\b?\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00106\u001a\u0004\b@\u0010\u001bR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010A\u001a\u0004\bB\u0010&R\u001a\u0010\u0011\u001a\u00020\u00108\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010C\u001a\u0004\bD\u0010(R\u001a\u0010\u0013\u001a\u00020\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010E\u001a\u0004\bF\u0010*R\u001a\u0010\u0014\u001a\u00020\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010E\u001a\u0004\bG\u0010*R\u001a\u0010\u0016\u001a\u00020\u00158\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010H\u001a\u0004\b\u0016\u0010-R\u001a\u0010\u0017\u001a\u00020\u00158\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010H\u001a\u0004\b\u0017\u0010-"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderPushItemUIModel;", "", "", "confirmationId", "symbol", "statusDate", "statusDescription", "", "statusColor", "sideText", "assetDescription", "orderType", "message", "", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemDetailUIModel;", "detail", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderActionUIModel;", "action", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderDialogUIModel;", "acceptDialog", "rejectDialog", "", "isStatusRejected", "isCustomerPush", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderActionUIModel;Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderDialogUIModel;Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderDialogUIModel;ZZ)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()I", "component6", "component7", "component8", "component9", "component10", "()Ljava/util/List;", "component11", "()Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderActionUIModel;", "component12", "()Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderDialogUIModel;", "component13", "component14", "()Z", "component15", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderActionUIModel;Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderDialogUIModel;Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderDialogUIModel;ZZ)Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderPushItemUIModel;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getConfirmationId", "getSymbol", "getStatusDate", "getStatusDescription", "I", "getStatusColor", "getSideText", "getAssetDescription", "getOrderType", "getMessage", "Ljava/util/List;", "getDetail", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderActionUIModel;", "getAction", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderDialogUIModel;", "getAcceptDialog", "getRejectDialog", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderPushItemUIModel {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final StockTradingOrderDialogUIModel acceptDialog;
    private final StockTradingOrderActionUIModel action;
    private final String assetDescription;
    private final String confirmationId;
    private final List<StockTradingOrderItemDetailUIModel> detail;
    private final boolean isCustomerPush;
    private final boolean isStatusRejected;
    private final String message;
    private final String orderType;
    private final StockTradingOrderDialogUIModel rejectDialog;
    private final String sideText;
    private final int statusColor;
    private final String statusDate;
    private final String statusDescription;
    private final String symbol;

    public StockTradingOrderPushItemUIModel(String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, String str8, List<StockTradingOrderItemDetailUIModel> list, StockTradingOrderActionUIModel stockTradingOrderActionUIModel, StockTradingOrderDialogUIModel stockTradingOrderDialogUIModel, StockTradingOrderDialogUIModel stockTradingOrderDialogUIModel2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(str7, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderActionUIModel, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderDialogUIModel, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderDialogUIModel2, "");
        this.confirmationId = str;
        this.symbol = str2;
        this.statusDate = str3;
        this.statusDescription = str4;
        this.statusColor = i;
        this.sideText = str5;
        this.assetDescription = str6;
        this.orderType = str7;
        this.message = str8;
        this.detail = list;
        this.action = stockTradingOrderActionUIModel;
        this.acceptDialog = stockTradingOrderDialogUIModel;
        this.rejectDialog = stockTradingOrderDialogUIModel2;
        this.isStatusRejected = z;
        this.isCustomerPush = z2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.confirmationId;
        String str2 = this.symbol;
        String str3 = this.statusDate;
        String str4 = this.statusDescription;
        int i2 = this.statusColor;
        String str5 = this.sideText;
        String str6 = this.assetDescription;
        String str7 = this.orderType;
        String str8 = this.message;
        List<StockTradingOrderItemDetailUIModel> list = this.detail;
        StockTradingOrderActionUIModel stockTradingOrderActionUIModel = this.action;
        StockTradingOrderDialogUIModel stockTradingOrderDialogUIModel = this.acceptDialog;
        StockTradingOrderDialogUIModel stockTradingOrderDialogUIModel2 = this.rejectDialog;
        boolean z = this.isStatusRejected;
        boolean z2 = this.isCustomerPush;
        StringBuilder sb = new StringBuilder("StockTradingOrderPushItemUIModel(confirmationId=");
        sb.append(str);
        sb.append(", symbol=");
        sb.append(str2);
        sb.append(", statusDate=");
        sb.append(str3);
        sb.append(", statusDescription=");
        sb.append(str4);
        sb.append(", statusColor=");
        sb.append(i2);
        sb.append(", sideText=");
        sb.append(str5);
        sb.append(", assetDescription=");
        sb.append(str6);
        sb.append(", orderType=");
        sb.append(str7);
        sb.append(", message=");
        sb.append(str8);
        sb.append(", detail=");
        sb.append(list);
        sb.append(", action=");
        sb.append(stockTradingOrderActionUIModel);
        sb.append(", acceptDialog=");
        sb.append(stockTradingOrderDialogUIModel);
        sb.append(", rejectDialog=");
        sb.append(stockTradingOrderDialogUIModel2);
        sb.append(", isStatusRejected=");
        sb.append(z);
        sb.append(", isCustomerPush=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isStatusRejected() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isStatusRejected;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isCustomerPush() {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 37;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            z = this.isCustomerPush;
            int i4 = 55 / 0;
        } else {
            z = this.isCustomerPush;
        }
        int i5 = i2 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 4 / 0;
        }
        return z;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int iHashCode = this.confirmationId.hashCode();
        int iHashCode2 = this.symbol.hashCode();
        int iHashCode3 = this.statusDate.hashCode();
        int iHashCode4 = this.statusDescription.hashCode();
        int i3 = this.statusColor;
        int iHashCode5 = this.sideText.hashCode();
        int iHashCode6 = this.assetDescription.hashCode();
        int iHashCode7 = this.orderType.hashCode();
        String str = this.message;
        if (str == null) {
            int i4 = IsEnabledMessage + 31;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            i = 0;
        } else {
            int iHashCode8 = str.hashCode();
            int i6 = IsEnabledMessageCompanion + 99;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            i = iHashCode8;
        }
        return (((((((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + i3) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + i) * 31) + this.detail.hashCode()) * 31) + this.action.hashCode()) * 31) + this.acceptDialog.hashCode()) * 31) + this.rejectDialog.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isStatusRejected)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isCustomerPush);
    }

    public final String getSymbol() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 63;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.symbol;
        int i5 = i2 + 93;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getStatusDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 65;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.statusDescription;
        int i4 = i2 + 23;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getStatusDate() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.statusDate;
            int i4 = 73 / 0;
        } else {
            str = this.statusDate;
        }
        int i5 = i3 + 7;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getStatusColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.statusColor;
        int i6 = i3 + 51;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSideText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.sideText;
        if (i3 != 0) {
            int i4 = 22 / 0;
        }
        return str;
    }

    public final StockTradingOrderDialogUIModel getRejectDialog() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 1;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        StockTradingOrderDialogUIModel stockTradingOrderDialogUIModel = this.rejectDialog;
        int i5 = i2 + 67;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 3 / 0;
        }
        return stockTradingOrderDialogUIModel;
    }

    public final String getOrderType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.orderType;
        if (i3 != 0) {
            int i4 = 57 / 0;
        }
        return str;
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 117;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.message;
        int i5 = i2 + 15;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<StockTradingOrderItemDetailUIModel> getDetail() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<StockTradingOrderItemDetailUIModel> list = this.detail;
        int i5 = i3 + 111;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 72 / 0;
        }
        return list;
    }

    public final String getConfirmationId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.confirmationId;
        int i5 = i3 + 1;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAssetDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.assetDescription;
        int i5 = i3 + 13;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 93 / 0;
        }
        return str;
    }

    public final StockTradingOrderActionUIModel getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 91;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        StockTradingOrderActionUIModel stockTradingOrderActionUIModel = this.action;
        int i5 = i2 + 27;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return stockTradingOrderActionUIModel;
        }
        throw null;
    }

    public final StockTradingOrderDialogUIModel getAcceptDialog() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 71;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        StockTradingOrderDialogUIModel stockTradingOrderDialogUIModel = this.acceptDialog;
        int i5 = i2 + 57;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingOrderDialogUIModel;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 77;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof StockTradingOrderPushItemUIModel)) {
            return false;
        }
        StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel = (StockTradingOrderPushItemUIModel) other;
        if (!Intrinsics.areEqual(this.confirmationId, stockTradingOrderPushItemUIModel.confirmationId) || !Intrinsics.areEqual(this.symbol, stockTradingOrderPushItemUIModel.symbol) || !Intrinsics.areEqual(this.statusDate, stockTradingOrderPushItemUIModel.statusDate) || !Intrinsics.areEqual(this.statusDescription, stockTradingOrderPushItemUIModel.statusDescription) || this.statusColor != stockTradingOrderPushItemUIModel.statusColor) {
            return false;
        }
        if (!Intrinsics.areEqual(this.sideText, stockTradingOrderPushItemUIModel.sideText)) {
            int i4 = IsEnabledMessageCompanion + 125;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.assetDescription, stockTradingOrderPushItemUIModel.assetDescription)) {
            int i6 = IsEnabledMessage + 47;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.orderType, stockTradingOrderPushItemUIModel.orderType) || !Intrinsics.areEqual(this.message, stockTradingOrderPushItemUIModel.message)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.detail, stockTradingOrderPushItemUIModel.detail)) {
            int i8 = IsEnabledMessageCompanion + 77;
            IsEnabledMessage = i8 % 128;
            return i8 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.action, stockTradingOrderPushItemUIModel.action)) {
            return Intrinsics.areEqual(this.acceptDialog, stockTradingOrderPushItemUIModel.acceptDialog) && Intrinsics.areEqual(this.rejectDialog, stockTradingOrderPushItemUIModel.rejectDialog) && this.isStatusRejected == stockTradingOrderPushItemUIModel.isStatusRejected && this.isCustomerPush == stockTradingOrderPushItemUIModel.isCustomerPush;
        }
        int i9 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final StockTradingOrderPushItemUIModel copy(String confirmationId, String symbol, String statusDate, String statusDescription, int statusColor, String sideText, String assetDescription, String orderType, String message, List<StockTradingOrderItemDetailUIModel> detail, StockTradingOrderActionUIModel action, StockTradingOrderDialogUIModel acceptDialog, StockTradingOrderDialogUIModel rejectDialog, boolean isStatusRejected, boolean isCustomerPush) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(confirmationId, "");
        Intrinsics.checkNotNullParameter(symbol, "");
        Intrinsics.checkNotNullParameter(statusDate, "");
        Intrinsics.checkNotNullParameter(statusDescription, "");
        Intrinsics.checkNotNullParameter(sideText, "");
        Intrinsics.checkNotNullParameter(assetDescription, "");
        Intrinsics.checkNotNullParameter(orderType, "");
        Intrinsics.checkNotNullParameter(detail, "");
        Intrinsics.checkNotNullParameter(action, "");
        Intrinsics.checkNotNullParameter(acceptDialog, "");
        Intrinsics.checkNotNullParameter(rejectDialog, "");
        StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel = new StockTradingOrderPushItemUIModel(confirmationId, symbol, statusDate, statusDescription, statusColor, sideText, assetDescription, orderType, message, detail, action, acceptDialog, rejectDialog, isStatusRejected, isCustomerPush);
        int i2 = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderPushItemUIModel;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 97;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.message;
        int i5 = i2 + 63;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 38 / 0;
        }
        return str;
    }

    public final String component8() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.orderType;
            int i4 = 20 / 0;
        } else {
            str = this.orderType;
        }
        int i5 = i2 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.assetDescription;
        int i5 = i2 + 103;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.sideText;
        int i5 = i2 + 111;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.statusColor;
        int i6 = i3 + 85;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.statusDescription;
        int i5 = i3 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.statusDate;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 17;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.symbol;
        int i5 = i2 + 47;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 3 / 0;
        }
        return str;
    }

    public final boolean component15() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.isCustomerPush;
        int i5 = i3 + 89;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean component14() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 21;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        boolean z = this.isStatusRejected;
        int i4 = i2 + 41;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final StockTradingOrderDialogUIModel component13() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 95;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        StockTradingOrderDialogUIModel stockTradingOrderDialogUIModel = this.rejectDialog;
        int i4 = i2 + 61;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 22 / 0;
        }
        return stockTradingOrderDialogUIModel;
    }

    public final StockTradingOrderDialogUIModel component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 37;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        StockTradingOrderDialogUIModel stockTradingOrderDialogUIModel = this.acceptDialog;
        int i5 = i2 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return stockTradingOrderDialogUIModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockTradingOrderActionUIModel component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        StockTradingOrderActionUIModel stockTradingOrderActionUIModel = this.action;
        int i5 = i3 + 93;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return stockTradingOrderActionUIModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<StockTradingOrderItemDetailUIModel> component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 7;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<StockTradingOrderItemDetailUIModel> list = this.detail;
        int i5 = i2 + 27;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.confirmationId;
        int i4 = i3 + 23;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StockTradingOrderPushItemUIModel copy$default(StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel, String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, String str8, List list, StockTradingOrderActionUIModel stockTradingOrderActionUIModel, StockTradingOrderDialogUIModel stockTradingOrderDialogUIModel, StockTradingOrderDialogUIModel stockTradingOrderDialogUIModel2, boolean z, boolean z2, int i2, Object obj) {
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        StockTradingOrderDialogUIModel stockTradingOrderDialogUIModel3;
        boolean z3;
        boolean z4;
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i4 = IsEnabledMessageCompanion + 113;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            str9 = stockTradingOrderPushItemUIModel.confirmationId;
        } else {
            str9 = str;
        }
        if ((i2 & 2) != 0) {
            int i6 = IsEnabledMessageCompanion + 103;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str10 = stockTradingOrderPushItemUIModel.symbol;
        } else {
            str10 = str2;
        }
        String str14 = (i2 & 4) != 0 ? stockTradingOrderPushItemUIModel.statusDate : str3;
        Object obj2 = null;
        if ((i2 & 8) != 0) {
            int i8 = IsEnabledMessageCompanion + 89;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 != 0) {
                String str15 = stockTradingOrderPushItemUIModel.statusDescription;
                obj2.hashCode();
                throw null;
            }
            str11 = stockTradingOrderPushItemUIModel.statusDescription;
        } else {
            str11 = str4;
        }
        int i9 = (i2 & 16) != 0 ? stockTradingOrderPushItemUIModel.statusColor : i;
        if ((i2 & 32) != 0) {
            int i10 = IsEnabledMessageCompanion + 15;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            str12 = stockTradingOrderPushItemUIModel.sideText;
        } else {
            str12 = str5;
        }
        if ((i2 & 64) != 0) {
            int i12 = IsEnabledMessage + 41;
            IsEnabledMessageCompanion = i12 % 128;
            if (i12 % 2 == 0) {
                String str16 = stockTradingOrderPushItemUIModel.assetDescription;
                obj2.hashCode();
                throw null;
            }
            str13 = stockTradingOrderPushItemUIModel.assetDescription;
        } else {
            str13 = str6;
        }
        String str17 = (i2 & 128) != 0 ? stockTradingOrderPushItemUIModel.orderType : str7;
        String str18 = (i2 & 256) != 0 ? stockTradingOrderPushItemUIModel.message : str8;
        List list2 = (i2 & 512) != 0 ? stockTradingOrderPushItemUIModel.detail : list;
        StockTradingOrderActionUIModel stockTradingOrderActionUIModel2 = (i2 & 1024) != 0 ? stockTradingOrderPushItemUIModel.action : stockTradingOrderActionUIModel;
        if ((i2 & 2048) != 0) {
            int i13 = IsEnabledMessageCompanion + 61;
            IsEnabledMessage = i13 % 128;
            int i14 = i13 % 2;
            stockTradingOrderDialogUIModel3 = stockTradingOrderPushItemUIModel.acceptDialog;
        } else {
            stockTradingOrderDialogUIModel3 = stockTradingOrderDialogUIModel;
        }
        StockTradingOrderDialogUIModel stockTradingOrderDialogUIModel4 = (i2 & 4096) != 0 ? stockTradingOrderPushItemUIModel.rejectDialog : stockTradingOrderDialogUIModel2;
        boolean z5 = (i2 & 8192) != 0 ? stockTradingOrderPushItemUIModel.isStatusRejected : z;
        if ((i2 & 16384) != 0) {
            int i15 = IsEnabledMessageCompanion + 21;
            z3 = z5;
            IsEnabledMessage = i15 % 128;
            if (i15 % 2 != 0) {
                boolean z6 = stockTradingOrderPushItemUIModel.isCustomerPush;
                throw null;
            }
            z4 = stockTradingOrderPushItemUIModel.isCustomerPush;
        } else {
            z3 = z5;
            z4 = z2;
        }
        return stockTradingOrderPushItemUIModel.copy(str9, str10, str14, str11, i9, str12, str13, str17, str18, list2, stockTradingOrderActionUIModel2, stockTradingOrderDialogUIModel3, stockTradingOrderDialogUIModel4, z3, z4);
    }
}

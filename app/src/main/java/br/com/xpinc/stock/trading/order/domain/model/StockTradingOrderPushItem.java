package br.com.xpinc.stock.trading.order.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0012\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001aJ\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b*\u0010)J\u0010\u0010+\u001a\u00020\u0015HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0086\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u0015HÆ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00100\u001a\u00020\u00152\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b0\u00101J\u0010\u00103\u001a\u000202HÖ\u0001¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b5\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00106\u001a\u0004\b7\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00108\u001a\u0004\b9\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010:\u001a\u0004\b;\u0010\u001eR\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010<\u001a\u0004\b=\u0010 R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010>\u001a\u0004\b?\u0010\"R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00106\u001a\u0004\b@\u0010\u001aR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010A\u001a\u0004\bB\u0010%R\u001a\u0010\u0011\u001a\u00020\u00108\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010C\u001a\u0004\bD\u0010'R\u001a\u0010\u0013\u001a\u00020\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010E\u001a\u0004\bF\u0010)R\u001a\u0010\u0014\u001a\u00020\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010E\u001a\u0004\bG\u0010)R\u001a\u0010\u0016\u001a\u00020\u00158\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010H\u001a\u0004\b\u0016\u0010,"}, d2 = {"Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderPushItem;", "", "", "confirmationId", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingStatus;", "status", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingSide;", "side", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingType;", "type", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingAsset;", "asset", "message", "", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItemDetail;", "detail", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAction;", "action", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderDialog;", "acceptDialog", "rejectDialog", "", "isCustomerPush", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingStatus;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingSide;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingType;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingAsset;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAction;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderDialog;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderDialog;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingStatus;", "component3", "()Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingSide;", "component4", "()Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingType;", "component5", "()Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingAsset;", "component6", "component7", "()Ljava/util/List;", "component8", "()Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAction;", "component9", "()Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderDialog;", "component10", "component11", "()Z", "copy", "(Ljava/lang/String;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingStatus;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingSide;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingType;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingAsset;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAction;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderDialog;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderDialog;Z)Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderPushItem;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getConfirmationId", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingStatus;", "getStatus", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingSide;", "getSide", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingType;", "getType", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingAsset;", "getAsset", "getMessage", "Ljava/util/List;", "getDetail", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAction;", "getAction", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderDialog;", "getAcceptDialog", "getRejectDialog", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderPushItem {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final StockTradingOrderDialog acceptDialog;
    private final StockTradingOrderAction action;
    private final StockTradingAsset asset;
    private final String confirmationId;
    private final List<StockTradingOrderItemDetail> detail;
    private final boolean isCustomerPush;
    private final String message;
    private final StockTradingOrderDialog rejectDialog;
    private final StockTradingSide side;
    private final StockTradingStatus status;
    private final StockTradingType type;

    public StockTradingOrderPushItem(String str, StockTradingStatus stockTradingStatus, StockTradingSide stockTradingSide, StockTradingType stockTradingType, StockTradingAsset stockTradingAsset, String str2, List<StockTradingOrderItemDetail> list, StockTradingOrderAction stockTradingOrderAction, StockTradingOrderDialog stockTradingOrderDialog, StockTradingOrderDialog stockTradingOrderDialog2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(stockTradingStatus, "");
        Intrinsics.checkNotNullParameter(stockTradingSide, "");
        Intrinsics.checkNotNullParameter(stockTradingType, "");
        Intrinsics.checkNotNullParameter(stockTradingAsset, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderAction, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderDialog, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderDialog2, "");
        this.confirmationId = str;
        this.status = stockTradingStatus;
        this.side = stockTradingSide;
        this.type = stockTradingType;
        this.asset = stockTradingAsset;
        this.message = str2;
        this.detail = list;
        this.action = stockTradingOrderAction;
        this.acceptDialog = stockTradingOrderDialog;
        this.rejectDialog = stockTradingOrderDialog2;
        this.isCustomerPush = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.confirmationId;
        StockTradingStatus stockTradingStatus = this.status;
        StockTradingSide stockTradingSide = this.side;
        StockTradingType stockTradingType = this.type;
        StockTradingAsset stockTradingAsset = this.asset;
        String str2 = this.message;
        List<StockTradingOrderItemDetail> list = this.detail;
        StockTradingOrderAction stockTradingOrderAction = this.action;
        StockTradingOrderDialog stockTradingOrderDialog = this.acceptDialog;
        StockTradingOrderDialog stockTradingOrderDialog2 = this.rejectDialog;
        boolean z = this.isCustomerPush;
        StringBuilder sb = new StringBuilder("StockTradingOrderPushItem(confirmationId=");
        sb.append(str);
        sb.append(", status=");
        sb.append(stockTradingStatus);
        sb.append(", side=");
        sb.append(stockTradingSide);
        sb.append(", type=");
        sb.append(stockTradingType);
        sb.append(", asset=");
        sb.append(stockTradingAsset);
        sb.append(", message=");
        sb.append(str2);
        sb.append(", detail=");
        sb.append(list);
        sb.append(", action=");
        sb.append(stockTradingOrderAction);
        sb.append(", acceptDialog=");
        sb.append(stockTradingOrderDialog);
        sb.append(", rejectDialog=");
        sb.append(stockTradingOrderDialog2);
        sb.append(", isCustomerPush=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isCustomerPush() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isCustomerPush;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.confirmationId.hashCode();
        int iHashCode3 = this.status.hashCode();
        int iHashCode4 = this.side.hashCode();
        int iHashCode5 = this.type.hashCode();
        int iHashCode6 = this.asset.hashCode();
        String str = this.message;
        if (str == null) {
            int i4 = IsEnabledMessage + 63;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return (((((((((((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode) * 31) + this.detail.hashCode()) * 31) + this.action.hashCode()) * 31) + this.acceptDialog.hashCode()) * 31) + this.rejectDialog.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isCustomerPush);
    }

    public final StockTradingType getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        StockTradingType stockTradingType = this.type;
        int i5 = i3 + 57;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 60 / 0;
        }
        return stockTradingType;
    }

    public final StockTradingStatus getStatus() {
        StockTradingStatus stockTradingStatus;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            stockTradingStatus = this.status;
            int i4 = 68 / 0;
        } else {
            stockTradingStatus = this.status;
        }
        int i5 = i2 + 67;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return stockTradingStatus;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockTradingSide getSide() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 73;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        StockTradingSide stockTradingSide = this.side;
        int i5 = i2 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return stockTradingSide;
        }
        throw null;
    }

    public final StockTradingOrderDialog getRejectDialog() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderDialog stockTradingOrderDialog = this.rejectDialog;
        if (i3 != 0) {
            int i4 = 92 / 0;
        }
        return stockTradingOrderDialog;
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.message;
        int i4 = i3 + 55;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final List<StockTradingOrderItemDetail> getDetail() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 89;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<StockTradingOrderItemDetail> list = this.detail;
        int i5 = i2 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getConfirmationId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 87;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.confirmationId;
        int i5 = i2 + 101;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final StockTradingAsset getAsset() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 91;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        StockTradingAsset stockTradingAsset = this.asset;
        int i4 = i2 + 67;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingAsset;
        }
        obj.hashCode();
        throw null;
    }

    public final StockTradingOrderAction getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderAction stockTradingOrderAction = this.action;
        if (i3 == 0) {
            int i4 = 71 / 0;
        }
        return stockTradingOrderAction;
    }

    public final StockTradingOrderDialog getAcceptDialog() {
        StockTradingOrderDialog stockTradingOrderDialog;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            stockTradingOrderDialog = this.acceptDialog;
            int i4 = 90 / 0;
        } else {
            stockTradingOrderDialog = this.acceptDialog;
        }
        int i5 = i3 + 37;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return stockTradingOrderDialog;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingOrderPushItem)) {
            return false;
        }
        StockTradingOrderPushItem stockTradingOrderPushItem = (StockTradingOrderPushItem) other;
        if (!Intrinsics.areEqual(this.confirmationId, stockTradingOrderPushItem.confirmationId)) {
            int i2 = IsEnabledMessageCompanion + 107;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 == 0;
        }
        if ((!Intrinsics.areEqual(this.status, stockTradingOrderPushItem.status)) || !Intrinsics.areEqual(this.side, stockTradingOrderPushItem.side) || !Intrinsics.areEqual(this.type, stockTradingOrderPushItem.type)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.asset, stockTradingOrderPushItem.asset)) {
            int i3 = IsEnabledMessage + 47;
            IsEnabledMessageCompanion = i3 % 128;
            return i3 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.message, stockTradingOrderPushItem.message)) {
            int i4 = IsEnabledMessage + 39;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.detail, stockTradingOrderPushItem.detail) || !Intrinsics.areEqual(this.action, stockTradingOrderPushItem.action) || !Intrinsics.areEqual(this.acceptDialog, stockTradingOrderPushItem.acceptDialog)) {
            return false;
        }
        if (Intrinsics.areEqual(this.rejectDialog, stockTradingOrderPushItem.rejectDialog)) {
            return this.isCustomerPush == stockTradingOrderPushItem.isCustomerPush;
        }
        int i6 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public final StockTradingOrderPushItem copy(String confirmationId, StockTradingStatus status, StockTradingSide side, StockTradingType type, StockTradingAsset asset, String message, List<StockTradingOrderItemDetail> detail, StockTradingOrderAction action, StockTradingOrderDialog acceptDialog, StockTradingOrderDialog rejectDialog, boolean isCustomerPush) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(confirmationId, "");
        Intrinsics.checkNotNullParameter(status, "");
        Intrinsics.checkNotNullParameter(side, "");
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(asset, "");
        Intrinsics.checkNotNullParameter(detail, "");
        Intrinsics.checkNotNullParameter(action, "");
        Intrinsics.checkNotNullParameter(acceptDialog, "");
        Intrinsics.checkNotNullParameter(rejectDialog, "");
        StockTradingOrderPushItem stockTradingOrderPushItem = new StockTradingOrderPushItem(confirmationId, status, side, type, asset, message, detail, action, acceptDialog, rejectDialog, isCustomerPush);
        int i2 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderPushItem;
    }

    public final StockTradingOrderDialog component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        StockTradingOrderDialog stockTradingOrderDialog = this.acceptDialog;
        int i5 = i3 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return stockTradingOrderDialog;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockTradingOrderAction component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StockTradingOrderAction stockTradingOrderAction = this.action;
        int i4 = i3 + 93;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 65 / 0;
        }
        return stockTradingOrderAction;
    }

    public final List<StockTradingOrderItemDetail> component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.detail;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.message;
        int i5 = i2 + 99;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockTradingAsset component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        StockTradingAsset stockTradingAsset = this.asset;
        int i5 = i2 + 111;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingAsset;
    }

    public final StockTradingType component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        StockTradingType stockTradingType = this.type;
        int i5 = i3 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return stockTradingType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockTradingSide component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 49;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        StockTradingSide stockTradingSide = this.side;
        int i5 = i2 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingSide;
    }

    public final StockTradingStatus component2() {
        StockTradingStatus stockTradingStatus;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 99;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            stockTradingStatus = this.status;
            int i4 = 80 / 0;
        } else {
            stockTradingStatus = this.status;
        }
        int i5 = i2 + 11;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingStatus;
    }

    public final boolean component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isCustomerPush;
        }
        throw null;
    }

    public final StockTradingOrderDialog component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderDialog stockTradingOrderDialog = this.rejectDialog;
        if (i3 != 0) {
            int i4 = 4 / 0;
        }
        return stockTradingOrderDialog;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.confirmationId;
        int i4 = i3 + 23;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 3 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StockTradingOrderPushItem copy$default(StockTradingOrderPushItem stockTradingOrderPushItem, String str, StockTradingStatus stockTradingStatus, StockTradingSide stockTradingSide, StockTradingType stockTradingType, StockTradingAsset stockTradingAsset, String str2, List list, StockTradingOrderAction stockTradingOrderAction, StockTradingOrderDialog stockTradingOrderDialog, StockTradingOrderDialog stockTradingOrderDialog2, boolean z, int i, Object obj) {
        StockTradingStatus stockTradingStatus2;
        StockTradingSide stockTradingSide2;
        StockTradingAsset stockTradingAsset2;
        String str3;
        StockTradingOrderDialog stockTradingOrderDialog3;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 105;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        String str4 = (i3 % 2 == 0 ? (i & 1) == 0 : (i & 1) == 0) ? str : stockTradingOrderPushItem.confirmationId;
        if ((i & 2) != 0) {
            int i5 = i4 + 61;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            stockTradingStatus2 = stockTradingOrderPushItem.status;
            int i7 = i4 + 17;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        } else {
            stockTradingStatus2 = stockTradingStatus;
        }
        if ((i & 4) != 0) {
            int i9 = IsEnabledMessage + 41;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            stockTradingSide2 = stockTradingOrderPushItem.side;
        } else {
            stockTradingSide2 = stockTradingSide;
        }
        StockTradingType stockTradingType2 = (i & 8) != 0 ? stockTradingOrderPushItem.type : stockTradingType;
        if ((i & 16) != 0) {
            int i11 = IsEnabledMessageCompanion + 89;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            stockTradingAsset2 = stockTradingOrderPushItem.asset;
        } else {
            stockTradingAsset2 = stockTradingAsset;
        }
        if ((i & 32) != 0) {
            int i13 = IsEnabledMessage + 41;
            IsEnabledMessageCompanion = i13 % 128;
            if (i13 % 2 != 0) {
                String str5 = stockTradingOrderPushItem.message;
                throw null;
            }
            str3 = stockTradingOrderPushItem.message;
        } else {
            str3 = str2;
        }
        List list2 = (i & 64) != 0 ? stockTradingOrderPushItem.detail : list;
        StockTradingOrderAction stockTradingOrderAction2 = (i & 128) != 0 ? stockTradingOrderPushItem.action : stockTradingOrderAction;
        StockTradingOrderDialog stockTradingOrderDialog4 = (i & 256) != 0 ? stockTradingOrderPushItem.acceptDialog : stockTradingOrderDialog;
        if ((i & 512) != 0) {
            int i14 = IsEnabledMessage + 67;
            IsEnabledMessageCompanion = i14 % 128;
            if (i14 % 2 != 0) {
                StockTradingOrderDialog stockTradingOrderDialog5 = stockTradingOrderPushItem.rejectDialog;
                throw null;
            }
            stockTradingOrderDialog3 = stockTradingOrderPushItem.rejectDialog;
        } else {
            stockTradingOrderDialog3 = stockTradingOrderDialog2;
        }
        return stockTradingOrderPushItem.copy(str4, stockTradingStatus2, stockTradingSide2, stockTradingType2, stockTradingAsset2, str3, list2, stockTradingOrderAction2, stockTradingOrderDialog4, stockTradingOrderDialog3, (i & 1024) != 0 ? stockTradingOrderPushItem.isCustomerPush : z);
    }
}

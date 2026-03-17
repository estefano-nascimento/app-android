package br.com.xpinc.stock.trading.order.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b(\u0010'J\u0010\u0010)\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\b/\u00100J\u0012\u00101\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b1\u00102J\u0092\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÆ\u0001¢\u0006\u0004\b3\u00104J\u001a\u00107\u001a\u0002062\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b9\u0010'J\u0010\u0010:\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b:\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010;\u001a\u0004\b<\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010=\u001a\u0004\b>\u0010\u001fR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010?\u001a\u0004\b@\u0010!R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010A\u001a\u0004\bB\u0010#R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010C\u001a\u0004\bD\u0010%R\u001a\u0010\r\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010E\u001a\u0004\bF\u0010'R\u001a\u0010\u000e\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010E\u001a\u0004\bG\u0010'R\u001a\u0010\u0010\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010H\u001a\u0004\bI\u0010*R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010J\u001a\u0004\bK\u0010,R\u001a\u0010\u0015\u001a\u00020\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010L\u001a\u0004\bM\u0010.R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010N\u001a\u0004\bO\u00100R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010P\u001a\u0004\bQ\u00102"}, d2 = {"Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItem;", "", "", "orderId", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingAsset;", "asset", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingStatus;", "status", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingSide;", "side", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingType;", "type", "", "executedQuantity", "sentQuantity", "", "sentPrice", "", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItemDetail;", "detail", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAction;", "action", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItemDialogInfo;", "dialogInfo", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAdicionalFields;", "adicionalFields", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingAsset;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingStatus;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingSide;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingType;IIDLjava/util/List;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAction;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItemDialogInfo;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAdicionalFields;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingAsset;", "component3", "()Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingStatus;", "component4", "()Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingSide;", "component5", "()Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingType;", "component6", "()I", "component7", "component8", "()D", "component9", "()Ljava/util/List;", "component10", "()Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAction;", "component11", "()Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItemDialogInfo;", "component12", "()Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAdicionalFields;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingAsset;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingStatus;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingSide;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingType;IIDLjava/util/List;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAction;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItemDialogInfo;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAdicionalFields;)Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItem;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getOrderId", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingAsset;", "getAsset", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingStatus;", "getStatus", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingSide;", "getSide", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingType;", "getType", "I", "getExecutedQuantity", "getSentQuantity", "D", "getSentPrice", "Ljava/util/List;", "getDetail", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAction;", "getAction", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItemDialogInfo;", "getDialogInfo", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAdicionalFields;", "getAdicionalFields"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderItem {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final StockTradingOrderAction action;
    private final StockTradingOrderAdicionalFields adicionalFields;
    private final StockTradingAsset asset;
    private final List<StockTradingOrderItemDetail> detail;
    private final StockTradingOrderItemDialogInfo dialogInfo;
    private final int executedQuantity;
    private final String orderId;
    private final double sentPrice;
    private final int sentQuantity;
    private final StockTradingSide side;
    private final StockTradingStatus status;
    private final StockTradingType type;

    public StockTradingOrderItem(String str, StockTradingAsset stockTradingAsset, StockTradingStatus stockTradingStatus, StockTradingSide stockTradingSide, StockTradingType stockTradingType, int i, int i2, double d, List<StockTradingOrderItemDetail> list, StockTradingOrderAction stockTradingOrderAction, StockTradingOrderItemDialogInfo stockTradingOrderItemDialogInfo, StockTradingOrderAdicionalFields stockTradingOrderAdicionalFields) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(stockTradingAsset, "");
        Intrinsics.checkNotNullParameter(stockTradingStatus, "");
        Intrinsics.checkNotNullParameter(stockTradingSide, "");
        Intrinsics.checkNotNullParameter(stockTradingType, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderAction, "");
        this.orderId = str;
        this.asset = stockTradingAsset;
        this.status = stockTradingStatus;
        this.side = stockTradingSide;
        this.type = stockTradingType;
        this.executedQuantity = i;
        this.sentQuantity = i2;
        this.sentPrice = d;
        this.detail = list;
        this.action = stockTradingOrderAction;
        this.dialogInfo = stockTradingOrderItemDialogInfo;
        this.adicionalFields = stockTradingOrderAdicionalFields;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.orderId;
        StockTradingAsset stockTradingAsset = this.asset;
        StockTradingStatus stockTradingStatus = this.status;
        StockTradingSide stockTradingSide = this.side;
        StockTradingType stockTradingType = this.type;
        int i2 = this.executedQuantity;
        int i3 = this.sentQuantity;
        double d = this.sentPrice;
        List<StockTradingOrderItemDetail> list = this.detail;
        StockTradingOrderAction stockTradingOrderAction = this.action;
        StockTradingOrderItemDialogInfo stockTradingOrderItemDialogInfo = this.dialogInfo;
        StockTradingOrderAdicionalFields stockTradingOrderAdicionalFields = this.adicionalFields;
        StringBuilder sb = new StringBuilder("StockTradingOrderItem(orderId=");
        sb.append(str);
        sb.append(", asset=");
        sb.append(stockTradingAsset);
        sb.append(", status=");
        sb.append(stockTradingStatus);
        sb.append(", side=");
        sb.append(stockTradingSide);
        sb.append(", type=");
        sb.append(stockTradingType);
        sb.append(", executedQuantity=");
        sb.append(i2);
        sb.append(", sentQuantity=");
        sb.append(i3);
        sb.append(", sentPrice=");
        sb.append(d);
        sb.append(", detail=");
        sb.append(list);
        sb.append(", action=");
        sb.append(stockTradingOrderAction);
        sb.append(", dialogInfo=");
        sb.append(stockTradingOrderItemDialogInfo);
        sb.append(", adicionalFields=");
        sb.append(stockTradingOrderAdicionalFields);
        sb.append(")");
        String string = sb.toString();
        int i4 = ColorUtils + 35;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 1 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.orderId.hashCode();
        int iHashCode3 = this.asset.hashCode();
        int iHashCode4 = this.status.hashCode();
        int iHashCode5 = this.side.hashCode();
        int iHashCode6 = this.type.hashCode();
        int i4 = this.executedQuantity;
        int i5 = this.sentQuantity;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.sentPrice);
        int iHashCode7 = this.detail.hashCode();
        int iHashCode8 = this.action.hashCode();
        StockTradingOrderItemDialogInfo stockTradingOrderItemDialogInfo = this.dialogInfo;
        int iHashCode9 = 0;
        if (stockTradingOrderItemDialogInfo == null) {
            int i6 = ColorUtils + 95;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            iHashCode = 0;
        } else {
            iHashCode = stockTradingOrderItemDialogInfo.hashCode();
        }
        StockTradingOrderAdicionalFields stockTradingOrderAdicionalFields = this.adicionalFields;
        if (stockTradingOrderAdicionalFields != null) {
            int i8 = ColorUtils + 121;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                stockTradingOrderAdicionalFields.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iHashCode9 = stockTradingOrderAdicionalFields.hashCode();
        }
        int i9 = (((((((((((((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + i4) * 31) + i5) * 31) + iM) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode) * 31) + iHashCode9;
        int i10 = FlutterError + 45;
        ColorUtils = i10 % 128;
        if (i10 % 2 != 0) {
            return i9;
        }
        throw null;
    }

    public final StockTradingType getType() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        StockTradingType stockTradingType = this.type;
        int i5 = i3 + 93;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return stockTradingType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockTradingStatus getStatus() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StockTradingStatus stockTradingStatus = this.status;
        int i4 = i2 + 83;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingStatus;
    }

    public final StockTradingSide getSide() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 89;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        StockTradingSide stockTradingSide = this.side;
        int i5 = i2 + 21;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 58 / 0;
        }
        return stockTradingSide;
    }

    public final int getSentQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.sentQuantity;
        int i5 = i3 + 31;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 6 / 0;
        }
        return i4;
    }

    public final double getSentPrice() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 125;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.sentPrice;
        int i5 = i2 + 123;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final String getOrderId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.orderId;
        int i5 = i3 + 35;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int getExecutedQuantity() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 81;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.executedQuantity;
        int i6 = i2 + 73;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final StockTradingOrderItemDialogInfo getDialogInfo() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.dialogInfo;
        }
        throw null;
    }

    public final List<StockTradingOrderItemDetail> getDetail() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.detail;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockTradingAsset getAsset() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StockTradingAsset stockTradingAsset = this.asset;
        int i4 = i3 + 77;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingAsset;
    }

    public final StockTradingOrderAdicionalFields getAdicionalFields() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.adicionalFields;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockTradingOrderAction getAction() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 33;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        StockTradingOrderAction stockTradingOrderAction = this.action;
        int i5 = i2 + 13;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return stockTradingOrderAction;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingOrderItem)) {
            return false;
        }
        StockTradingOrderItem stockTradingOrderItem = (StockTradingOrderItem) other;
        if (!Intrinsics.areEqual(this.orderId, stockTradingOrderItem.orderId) || !Intrinsics.areEqual(this.asset, stockTradingOrderItem.asset)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.status, stockTradingOrderItem.status)) {
            int i2 = FlutterError;
            int i3 = i2 + 11;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 29;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.side, stockTradingOrderItem.side)) {
            int i7 = FlutterError + 65;
            ColorUtils = i7 % 128;
            return i7 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.type, stockTradingOrderItem.type) || this.executedQuantity != stockTradingOrderItem.executedQuantity || this.sentQuantity != stockTradingOrderItem.sentQuantity) {
            return false;
        }
        if (Double.compare(this.sentPrice, stockTradingOrderItem.sentPrice) != 0) {
            int i8 = ColorUtils + 99;
            int i9 = i8 % 128;
            FlutterError = i9;
            int i10 = i8 % 2;
            int i11 = i9 + 113;
            ColorUtils = i11 % 128;
            if (i11 % 2 == 0) {
                int i12 = 56 / 0;
            }
            return false;
        }
        if (!Intrinsics.areEqual(this.detail, stockTradingOrderItem.detail)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.action, stockTradingOrderItem.action)) {
            int i13 = ColorUtils + 29;
            FlutterError = i13 % 128;
            int i14 = i13 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.dialogInfo, stockTradingOrderItem.dialogInfo)) {
            int i15 = FlutterError + 3;
            ColorUtils = i15 % 128;
            int i16 = i15 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.adicionalFields, stockTradingOrderItem.adicionalFields)) {
            return true;
        }
        int i17 = FlutterError + 101;
        ColorUtils = i17 % 128;
        int i18 = i17 % 2;
        return false;
    }

    public final StockTradingOrderItem copy(String orderId, StockTradingAsset asset, StockTradingStatus status, StockTradingSide side, StockTradingType type, int executedQuantity, int sentQuantity, double sentPrice, List<StockTradingOrderItemDetail> detail, StockTradingOrderAction action, StockTradingOrderItemDialogInfo dialogInfo, StockTradingOrderAdicionalFields adicionalFields) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(orderId, "");
        Intrinsics.checkNotNullParameter(asset, "");
        Intrinsics.checkNotNullParameter(status, "");
        Intrinsics.checkNotNullParameter(side, "");
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(detail, "");
        Intrinsics.checkNotNullParameter(action, "");
        StockTradingOrderItem stockTradingOrderItem = new StockTradingOrderItem(orderId, asset, status, side, type, executedQuantity, sentQuantity, sentPrice, detail, action, dialogInfo, adicionalFields);
        int i2 = FlutterError + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingOrderItem;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<StockTradingOrderItemDetail> component9() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List<StockTradingOrderItemDetail> list = this.detail;
        if (i3 == 0) {
            int i4 = 98 / 0;
        }
        return list;
    }

    public final double component8() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.sentPrice;
        }
        throw null;
    }

    public final int component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.sentQuantity;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.executedQuantity;
        if (i3 == 0) {
            int i5 = 86 / 0;
        }
        return i4;
    }

    public final StockTradingType component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        StockTradingType stockTradingType = this.type;
        int i5 = i2 + 81;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingType;
    }

    public final StockTradingSide component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingSide stockTradingSide = this.side;
        if (i3 == 0) {
            int i4 = 37 / 0;
        }
        return stockTradingSide;
    }

    public final StockTradingStatus component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.status;
        }
        throw null;
    }

    public final StockTradingAsset component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 19;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        StockTradingAsset stockTradingAsset = this.asset;
        int i5 = i2 + 13;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingAsset;
    }

    public final StockTradingOrderAdicionalFields component12() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.adicionalFields;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockTradingOrderItemDialogInfo component11() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        StockTradingOrderItemDialogInfo stockTradingOrderItemDialogInfo = this.dialogInfo;
        int i5 = i3 + 115;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return stockTradingOrderItemDialogInfo;
        }
        throw null;
    }

    public final StockTradingOrderAction component10() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 53;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StockTradingOrderAction stockTradingOrderAction = this.action;
        int i4 = i2 + 85;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingOrderAction;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.orderId;
        int i5 = i3 + 83;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 8 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StockTradingOrderItem copy$default(StockTradingOrderItem stockTradingOrderItem, String str, StockTradingAsset stockTradingAsset, StockTradingStatus stockTradingStatus, StockTradingSide stockTradingSide, StockTradingType stockTradingType, int i, int i2, double d, List list, StockTradingOrderAction stockTradingOrderAction, StockTradingOrderItemDialogInfo stockTradingOrderItemDialogInfo, StockTradingOrderAdicionalFields stockTradingOrderAdicionalFields, int i3, Object obj) {
        StockTradingType stockTradingType2;
        int i4;
        int i5;
        List list2;
        StockTradingOrderAdicionalFields stockTradingOrderAdicionalFields2;
        int i6 = 2 % 2;
        String str2 = (i3 & 1) != 0 ? stockTradingOrderItem.orderId : str;
        StockTradingAsset stockTradingAsset2 = (i3 & 2) != 0 ? stockTradingOrderItem.asset : stockTradingAsset;
        StockTradingStatus stockTradingStatus2 = (i3 & 4) != 0 ? stockTradingOrderItem.status : stockTradingStatus;
        StockTradingSide stockTradingSide2 = (i3 & 8) != 0 ? stockTradingOrderItem.side : stockTradingSide;
        if ((i3 & 16) != 0) {
            int i7 = ColorUtils + 41;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            stockTradingType2 = stockTradingOrderItem.type;
        } else {
            stockTradingType2 = stockTradingType;
        }
        if ((i3 & 32) != 0) {
            int i9 = ColorUtils + 41;
            int i10 = i9 % 128;
            FlutterError = i10;
            int i11 = i9 % 2;
            i4 = stockTradingOrderItem.executedQuantity;
            int i12 = i10 + 101;
            ColorUtils = i12 % 128;
            int i13 = i12 % 2;
        } else {
            i4 = i;
        }
        if ((i3 & 64) != 0) {
            int i14 = ColorUtils + 87;
            FlutterError = i14 % 128;
            int i15 = i14 % 2;
            i5 = stockTradingOrderItem.sentQuantity;
        } else {
            i5 = i2;
        }
        double d2 = (i3 & 128) != 0 ? stockTradingOrderItem.sentPrice : d;
        if ((i3 & 256) != 0) {
            int i16 = ColorUtils + 17;
            FlutterError = i16 % 128;
            int i17 = i16 % 2;
            list2 = stockTradingOrderItem.detail;
        } else {
            list2 = list;
        }
        StockTradingOrderAction stockTradingOrderAction2 = (i3 & 512) != 0 ? stockTradingOrderItem.action : stockTradingOrderAction;
        StockTradingOrderItemDialogInfo stockTradingOrderItemDialogInfo2 = (i3 & 1024) != 0 ? stockTradingOrderItem.dialogInfo : stockTradingOrderItemDialogInfo;
        if ((i3 & 2048) != 0) {
            int i18 = ColorUtils + 31;
            FlutterError = i18 % 128;
            if (i18 % 2 != 0) {
                StockTradingOrderAdicionalFields stockTradingOrderAdicionalFields3 = stockTradingOrderItem.adicionalFields;
                throw null;
            }
            stockTradingOrderAdicionalFields2 = stockTradingOrderItem.adicionalFields;
        } else {
            stockTradingOrderAdicionalFields2 = stockTradingOrderAdicionalFields;
        }
        return stockTradingOrderItem.copy(str2, stockTradingAsset2, stockTradingStatus2, stockTradingSide2, stockTradingType2, i4, i5, d2, list2, stockTradingOrderAction2, stockTradingOrderItemDialogInfo2, stockTradingOrderAdicionalFields2);
    }
}

package br.com.xpinc.stock.trading.order.presentation.model;

import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001B«\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010 J\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010 J\u0010\u0010#\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b%\u0010$J\u0010\u0010&\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b&\u0010 J\u0010\u0010'\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b'\u0010 J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010 J\u0010\u0010)\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b)\u0010 J\u0010\u0010*\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b,\u0010 J\u0010\u0010-\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b-\u0010 J\u0010\u0010.\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b.\u0010$J\u0010\u0010/\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b/\u0010 J\u0010\u00100\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b0\u0010 J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014HÆ\u0003¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0017HÆ\u0003¢\u0006\u0004\b3\u00104J\u0012\u00105\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0004\b7\u00108JÚ\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÆ\u0001¢\u0006\u0004\b9\u0010:J\u001a\u0010=\u001a\u00020<2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b=\u0010>J\u0010\u0010?\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b?\u0010$J\u0010\u0010@\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b@\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010A\u001a\u0004\bB\u0010 R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010A\u001a\u0004\bC\u0010 R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010A\u001a\u0004\bD\u0010 R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010E\u001a\u0004\bF\u0010$R\u001a\u0010\b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010E\u001a\u0004\bG\u0010$R\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010A\u001a\u0004\bH\u0010 R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010A\u001a\u0004\bI\u0010 R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010A\u001a\u0004\bJ\u0010 R\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010A\u001a\u0004\bK\u0010 R\u001a\u0010\u000e\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010L\u001a\u0004\bM\u0010+R\u001a\u0010\u000f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010A\u001a\u0004\bN\u0010 R\u001a\u0010\u0010\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010A\u001a\u0004\bO\u0010 R\u001a\u0010\u0011\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010E\u001a\u0004\bP\u0010$R\u001a\u0010\u0012\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010A\u001a\u0004\bQ\u0010 R\u001a\u0010\u0013\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010A\u001a\u0004\bR\u0010 R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010S\u001a\u0004\bT\u00102R\u001a\u0010\u0018\u001a\u00020\u00178\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010U\u001a\u0004\bV\u00104R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010W\u001a\u0004\bX\u00106R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010Y\u001a\u0004\bZ\u00108"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemUIModel;", "", "", "orderId", "statusDate", "statusDescription", "", "statusColor", "sentQuantity", "assetImage", "assetSymbol", "assetDescription", "sentExecutedQuantity", "", "sentPrice", "sentPriceText", "type", "sideId", "sideText", "sideType", "", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemDetailUIModel;", "detail", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderActionUIModel;", "action", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemDialogInfoUIModel;", "dialogInfo", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingAdicionalFieldsUIModel;", "adicionalInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderActionUIModel;Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemDialogInfoUIModel;Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingAdicionalFieldsUIModel;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()I", "component5", "component6", "component7", "component8", "component9", "component10", "()D", "component11", "component12", "component13", "component14", "component15", "component16", "()Ljava/util/List;", "component17", "()Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderActionUIModel;", "component18", "()Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemDialogInfoUIModel;", "component19", "()Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingAdicionalFieldsUIModel;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderActionUIModel;Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemDialogInfoUIModel;Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingAdicionalFieldsUIModel;)Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemUIModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getOrderId", "getStatusDate", "getStatusDescription", "I", "getStatusColor", "getSentQuantity", "getAssetImage", "getAssetSymbol", "getAssetDescription", "getSentExecutedQuantity", "D", "getSentPrice", "getSentPriceText", "getType", "getSideId", "getSideText", "getSideType", "Ljava/util/List;", "getDetail", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderActionUIModel;", "getAction", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemDialogInfoUIModel;", "getDialogInfo", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingAdicionalFieldsUIModel;", "getAdicionalInfo"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderItemUIModel {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final StockTradingOrderActionUIModel action;
    private final StockTradingAdicionalFieldsUIModel adicionalInfo;
    private final String assetDescription;
    private final String assetImage;
    private final String assetSymbol;
    private final List<StockTradingOrderItemDetailUIModel> detail;
    private final StockTradingOrderItemDialogInfoUIModel dialogInfo;
    private final String orderId;
    private final String sentExecutedQuantity;
    private final double sentPrice;
    private final String sentPriceText;
    private final int sentQuantity;
    private final int sideId;
    private final String sideText;
    private final String sideType;
    private final int statusColor;
    private final String statusDate;
    private final String statusDescription;
    private final String type;

    public StockTradingOrderItemUIModel(String str, String str2, String str3, int i, int i2, String str4, String str5, String str6, String str7, double d, String str8, String str9, int i3, String str10, String str11, List<StockTradingOrderItemDetailUIModel> list, StockTradingOrderActionUIModel stockTradingOrderActionUIModel, StockTradingOrderItemDialogInfoUIModel stockTradingOrderItemDialogInfoUIModel, StockTradingAdicionalFieldsUIModel stockTradingAdicionalFieldsUIModel) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str7, "");
        Intrinsics.checkNotNullParameter(str8, "");
        Intrinsics.checkNotNullParameter(str9, "");
        Intrinsics.checkNotNullParameter(str10, "");
        Intrinsics.checkNotNullParameter(str11, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderActionUIModel, "");
        this.orderId = str;
        this.statusDate = str2;
        this.statusDescription = str3;
        this.statusColor = i;
        this.sentQuantity = i2;
        this.assetImage = str4;
        this.assetSymbol = str5;
        this.assetDescription = str6;
        this.sentExecutedQuantity = str7;
        this.sentPrice = d;
        this.sentPriceText = str8;
        this.type = str9;
        this.sideId = i3;
        this.sideText = str10;
        this.sideType = str11;
        this.detail = list;
        this.action = stockTradingOrderActionUIModel;
        this.dialogInfo = stockTradingOrderItemDialogInfoUIModel;
        this.adicionalInfo = stockTradingAdicionalFieldsUIModel;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.orderId;
        String str2 = this.statusDate;
        String str3 = this.statusDescription;
        int i2 = this.statusColor;
        int i3 = this.sentQuantity;
        String str4 = this.assetImage;
        String str5 = this.assetSymbol;
        String str6 = this.assetDescription;
        String str7 = this.sentExecutedQuantity;
        double d = this.sentPrice;
        String str8 = this.sentPriceText;
        String str9 = this.type;
        int i4 = this.sideId;
        String str10 = this.sideText;
        String str11 = this.sideType;
        List<StockTradingOrderItemDetailUIModel> list = this.detail;
        StockTradingOrderActionUIModel stockTradingOrderActionUIModel = this.action;
        StockTradingOrderItemDialogInfoUIModel stockTradingOrderItemDialogInfoUIModel = this.dialogInfo;
        StockTradingAdicionalFieldsUIModel stockTradingAdicionalFieldsUIModel = this.adicionalInfo;
        StringBuilder sb = new StringBuilder("StockTradingOrderItemUIModel(orderId=");
        sb.append(str);
        sb.append(", statusDate=");
        sb.append(str2);
        sb.append(", statusDescription=");
        sb.append(str3);
        sb.append(", statusColor=");
        sb.append(i2);
        sb.append(", sentQuantity=");
        sb.append(i3);
        sb.append(", assetImage=");
        sb.append(str4);
        sb.append(", assetSymbol=");
        sb.append(str5);
        sb.append(", assetDescription=");
        sb.append(str6);
        sb.append(", sentExecutedQuantity=");
        sb.append(str7);
        sb.append(", sentPrice=");
        sb.append(d);
        sb.append(", sentPriceText=");
        sb.append(str8);
        sb.append(", type=");
        sb.append(str9);
        sb.append(", sideId=");
        sb.append(i4);
        sb.append(", sideText=");
        sb.append(str10);
        sb.append(", sideType=");
        sb.append(str11);
        sb.append(", detail=");
        sb.append(list);
        sb.append(", action=");
        sb.append(stockTradingOrderActionUIModel);
        sb.append(", dialogInfo=");
        sb.append(stockTradingOrderItemDialogInfoUIModel);
        sb.append(", adicionalInfo=");
        sb.append(stockTradingAdicionalFieldsUIModel);
        sb.append(")");
        String string = sb.toString();
        int i5 = ColorUtils + 27;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i;
        int iHashCode2;
        int i2 = 2 % 2;
        int iHashCode3 = this.orderId.hashCode();
        int iHashCode4 = this.statusDate.hashCode();
        int iHashCode5 = this.statusDescription.hashCode();
        int i3 = this.statusColor;
        int i4 = this.sentQuantity;
        int iHashCode6 = this.assetImage.hashCode();
        int iHashCode7 = this.assetSymbol.hashCode();
        String str = this.assetDescription;
        if (str == null) {
            int i5 = IsEnabledMessageCompanion + 117;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int iHashCode8 = this.sentExecutedQuantity.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.sentPrice);
        int iHashCode9 = this.sentPriceText.hashCode();
        int iHashCode10 = this.type.hashCode();
        int i7 = this.sideId;
        int iHashCode11 = this.sideText.hashCode();
        int iHashCode12 = this.sideType.hashCode();
        int iHashCode13 = this.detail.hashCode();
        int iHashCode14 = this.action.hashCode();
        StockTradingOrderItemDialogInfoUIModel stockTradingOrderItemDialogInfoUIModel = this.dialogInfo;
        if (stockTradingOrderItemDialogInfoUIModel == null) {
            int i8 = IsEnabledMessageCompanion + 93;
            i = iHashCode11;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            iHashCode2 = 0;
        } else {
            i = iHashCode11;
            iHashCode2 = stockTradingOrderItemDialogInfoUIModel.hashCode();
        }
        StockTradingAdicionalFieldsUIModel stockTradingAdicionalFieldsUIModel = this.adicionalInfo;
        return (((((((((((((((((((((((((((((((((((iHashCode3 * 31) + iHashCode4) * 31) + iHashCode5) * 31) + i3) * 31) + i4) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode) * 31) + iHashCode8) * 31) + iM) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + i7) * 31) + i) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + iHashCode2) * 31) + (stockTradingAdicionalFieldsUIModel != null ? stockTradingAdicionalFieldsUIModel.hashCode() : 0);
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.type;
        int i5 = i3 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 82 / 0;
        }
        return str;
    }

    public final String getStatusDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 57;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.statusDescription;
        int i5 = i2 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getStatusDate() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 21;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.statusDate;
        int i4 = i2 + 93;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final int getStatusColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.statusColor;
        int i6 = i3 + 19;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final String getSideType() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 51;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.sideType;
        int i5 = i2 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 5 / 0;
        }
        return str;
    }

    public final String getSideText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.sideText;
        }
        throw null;
    }

    public final int getSideId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 91;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.sideId;
        int i5 = i2 + 95;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        throw null;
    }

    public final int getSentQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.sentQuantity;
        int i6 = i2 + 89;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getSentPriceText() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 111;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.sentPriceText;
        int i5 = i2 + 45;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double getSentPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 113;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.sentPrice;
        int i4 = i2 + 75;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 55 / 0;
        }
        return d;
    }

    public final String getSentExecutedQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 119;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.sentExecutedQuantity;
        int i5 = i2 + 47;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getOrderId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.orderId;
        int i5 = i3 + 45;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final StockTradingOrderItemDialogInfoUIModel getDialogInfo() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderItemDialogInfoUIModel stockTradingOrderItemDialogInfoUIModel = this.dialogInfo;
        if (i3 == 0) {
            int i4 = 8 / 0;
        }
        return stockTradingOrderItemDialogInfoUIModel;
    }

    public final List<StockTradingOrderItemDetailUIModel> getDetail() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.detail;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAssetSymbol() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.assetSymbol;
        }
        throw null;
    }

    public final String getAssetImage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 121;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.assetImage;
        int i5 = i2 + 97;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAssetDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.assetDescription;
        int i5 = i3 + 35;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 95 / 0;
        }
        return str;
    }

    public final StockTradingAdicionalFieldsUIModel getAdicionalInfo() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 77;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        StockTradingAdicionalFieldsUIModel stockTradingAdicionalFieldsUIModel = this.adicionalInfo;
        int i4 = i2 + 115;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingAdicionalFieldsUIModel;
    }

    public final StockTradingOrderActionUIModel getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderActionUIModel stockTradingOrderActionUIModel = this.action;
        if (i3 != 0) {
            int i4 = 54 / 0;
        }
        return stockTradingOrderActionUIModel;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingOrderItemUIModel)) {
            return false;
        }
        StockTradingOrderItemUIModel stockTradingOrderItemUIModel = (StockTradingOrderItemUIModel) other;
        if (!Intrinsics.areEqual(this.orderId, stockTradingOrderItemUIModel.orderId)) {
            int i4 = ColorUtils + 27;
            IsEnabledMessageCompanion = i4 % 128;
            return i4 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.statusDate, stockTradingOrderItemUIModel.statusDate) || !Intrinsics.areEqual(this.statusDescription, stockTradingOrderItemUIModel.statusDescription)) {
            return false;
        }
        if (this.statusColor != stockTradingOrderItemUIModel.statusColor) {
            int i5 = IsEnabledMessageCompanion + 69;
            ColorUtils = i5 % 128;
            return i5 % 2 != 0;
        }
        if (this.sentQuantity != stockTradingOrderItemUIModel.sentQuantity || !Intrinsics.areEqual(this.assetImage, stockTradingOrderItemUIModel.assetImage) || !Intrinsics.areEqual(this.assetSymbol, stockTradingOrderItemUIModel.assetSymbol)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.assetDescription, stockTradingOrderItemUIModel.assetDescription)) {
            int i6 = ColorUtils + 111;
            IsEnabledMessageCompanion = i6 % 128;
            return i6 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.sentExecutedQuantity, stockTradingOrderItemUIModel.sentExecutedQuantity) || Double.compare(this.sentPrice, stockTradingOrderItemUIModel.sentPrice) != 0 || !Intrinsics.areEqual(this.sentPriceText, stockTradingOrderItemUIModel.sentPriceText)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.type, stockTradingOrderItemUIModel.type)) {
            int i7 = IsEnabledMessageCompanion + 61;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (this.sideId != stockTradingOrderItemUIModel.sideId) {
            return false;
        }
        if (!Intrinsics.areEqual(this.sideText, stockTradingOrderItemUIModel.sideText)) {
            int i9 = IsEnabledMessageCompanion + 123;
            ColorUtils = i9 % 128;
            return i9 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.sideType, stockTradingOrderItemUIModel.sideType)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.detail, stockTradingOrderItemUIModel.detail)) {
            int i10 = ColorUtils + 55;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.action, stockTradingOrderItemUIModel.action)) {
            return Intrinsics.areEqual(this.dialogInfo, stockTradingOrderItemUIModel.dialogInfo) && Intrinsics.areEqual(this.adicionalInfo, stockTradingOrderItemUIModel.adicionalInfo);
        }
        int i12 = IsEnabledMessageCompanion + 119;
        ColorUtils = i12 % 128;
        int i13 = i12 % 2;
        return false;
    }

    public final StockTradingOrderItemUIModel copy(String orderId, String statusDate, String statusDescription, int statusColor, int sentQuantity, String assetImage, String assetSymbol, String assetDescription, String sentExecutedQuantity, double sentPrice, String sentPriceText, String type, int sideId, String sideText, String sideType, List<StockTradingOrderItemDetailUIModel> detail, StockTradingOrderActionUIModel action, StockTradingOrderItemDialogInfoUIModel dialogInfo, StockTradingAdicionalFieldsUIModel adicionalInfo) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(orderId, "");
        Intrinsics.checkNotNullParameter(statusDate, "");
        Intrinsics.checkNotNullParameter(statusDescription, "");
        Intrinsics.checkNotNullParameter(assetImage, "");
        Intrinsics.checkNotNullParameter(assetSymbol, "");
        Intrinsics.checkNotNullParameter(sentExecutedQuantity, "");
        Intrinsics.checkNotNullParameter(sentPriceText, "");
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(sideText, "");
        Intrinsics.checkNotNullParameter(sideType, "");
        Intrinsics.checkNotNullParameter(detail, "");
        Intrinsics.checkNotNullParameter(action, "");
        StockTradingOrderItemUIModel stockTradingOrderItemUIModel = new StockTradingOrderItemUIModel(orderId, statusDate, statusDescription, statusColor, sentQuantity, assetImage, assetSymbol, assetDescription, sentExecutedQuantity, sentPrice, sentPriceText, type, sideId, sideText, sideType, detail, action, dialogInfo, adicionalInfo);
        int i2 = ColorUtils + 19;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingOrderItemUIModel;
        }
        throw null;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.sentExecutedQuantity;
        int i5 = i3 + 23;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 117;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.assetDescription;
        int i5 = i2 + 43;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 17;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.assetSymbol;
        int i5 = i2 + 17;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 63;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.assetImage;
        int i5 = i2 + 33;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.sentQuantity;
        int i6 = i3 + 5;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 61;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this.statusColor;
        int i5 = i2 + 87;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.statusDescription;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.statusDate;
        }
        throw null;
    }

    public final StockTradingAdicionalFieldsUIModel component19() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        StockTradingAdicionalFieldsUIModel stockTradingAdicionalFieldsUIModel = this.adicionalInfo;
        int i5 = i3 + 85;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 42 / 0;
        }
        return stockTradingAdicionalFieldsUIModel;
    }

    public final StockTradingOrderItemDialogInfoUIModel component18() {
        StockTradingOrderItemDialogInfoUIModel stockTradingOrderItemDialogInfoUIModel;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 115;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            stockTradingOrderItemDialogInfoUIModel = this.dialogInfo;
            int i4 = 15 / 0;
        } else {
            stockTradingOrderItemDialogInfoUIModel = this.dialogInfo;
        }
        int i5 = i2 + 49;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingOrderItemDialogInfoUIModel;
    }

    public final StockTradingOrderActionUIModel component17() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        StockTradingOrderActionUIModel stockTradingOrderActionUIModel = this.action;
        int i5 = i3 + 1;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingOrderActionUIModel;
    }

    public final List<StockTradingOrderItemDetailUIModel> component16() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<StockTradingOrderItemDetailUIModel> list = this.detail;
        int i5 = i2 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final String component15() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.sideType;
        }
        throw null;
    }

    public final String component14() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 93;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.sideText;
        int i5 = i2 + 111;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component13() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.sideId;
        int i6 = i3 + 31;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 47 / 0;
        }
        return i5;
    }

    public final String component12() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.type;
        if (i3 == 0) {
            int i4 = 94 / 0;
        }
        return str;
    }

    public final String component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.sentPriceText;
        int i5 = i3 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 77 / 0;
        }
        return str;
    }

    public final double component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 49;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.sentPrice;
        int i5 = i2 + 29;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 117;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.orderId;
        int i4 = i2 + 67;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StockTradingOrderItemUIModel copy$default(StockTradingOrderItemUIModel stockTradingOrderItemUIModel, String str, String str2, String str3, int i, int i2, String str4, String str5, String str6, String str7, double d, String str8, String str9, int i3, String str10, String str11, List list, StockTradingOrderActionUIModel stockTradingOrderActionUIModel, StockTradingOrderItemDialogInfoUIModel stockTradingOrderItemDialogInfoUIModel, StockTradingAdicionalFieldsUIModel stockTradingAdicionalFieldsUIModel, int i4, Object obj) {
        int i5;
        int i6;
        String str12;
        String str13;
        double d2;
        String str14;
        int i7;
        int i8;
        List list2;
        StockTradingOrderActionUIModel stockTradingOrderActionUIModel2;
        int i9 = 2 % 2;
        int i10 = ColorUtils + 75;
        int i11 = i10 % 128;
        IsEnabledMessageCompanion = i11;
        String str15 = (i10 % 2 != 0 ? (i4 & 1) == 0 : (i4 & 1) == 0) ? str : stockTradingOrderItemUIModel.orderId;
        String str16 = (i4 & 2) != 0 ? stockTradingOrderItemUIModel.statusDate : str2;
        String str17 = (i4 & 4) != 0 ? stockTradingOrderItemUIModel.statusDescription : str3;
        Object obj2 = null;
        if ((i4 & 8) != 0) {
            int i12 = i11 + 9;
            ColorUtils = i12 % 128;
            if (i12 % 2 != 0) {
                int i13 = stockTradingOrderItemUIModel.statusColor;
                throw null;
            }
            i5 = stockTradingOrderItemUIModel.statusColor;
        } else {
            i5 = i;
        }
        if ((i4 & 16) != 0) {
            int i14 = i11 + 125;
            ColorUtils = i14 % 128;
            int i15 = i14 % 2;
            i6 = stockTradingOrderItemUIModel.sentQuantity;
        } else {
            i6 = i2;
        }
        String str18 = (i4 & 32) != 0 ? stockTradingOrderItemUIModel.assetImage : str4;
        String str19 = (i4 & 64) != 0 ? stockTradingOrderItemUIModel.assetSymbol : str5;
        if ((i4 & 128) != 0) {
            int i16 = i11 + 35;
            ColorUtils = i16 % 128;
            int i17 = i16 % 2;
            str12 = stockTradingOrderItemUIModel.assetDescription;
        } else {
            str12 = str6;
        }
        if ((i4 & 256) != 0) {
            int i18 = i11 + 85;
            ColorUtils = i18 % 128;
            if (i18 % 2 != 0) {
                String str20 = stockTradingOrderItemUIModel.sentExecutedQuantity;
                obj2.hashCode();
                throw null;
            }
            str13 = stockTradingOrderItemUIModel.sentExecutedQuantity;
        } else {
            str13 = str7;
        }
        if ((i4 & 512) != 0) {
            d2 = stockTradingOrderItemUIModel.sentPrice;
            int i19 = i11 + 41;
            ColorUtils = i19 % 128;
            int i20 = i19 % 2;
        } else {
            d2 = d;
        }
        String str21 = (i4 & 1024) != 0 ? stockTradingOrderItemUIModel.sentPriceText : str8;
        String str22 = (i4 & 2048) != 0 ? stockTradingOrderItemUIModel.type : str9;
        if ((i4 & 4096) != 0) {
            int i21 = ColorUtils + 99;
            str14 = str22;
            IsEnabledMessageCompanion = i21 % 128;
            if (i21 % 2 == 0) {
                i7 = stockTradingOrderItemUIModel.sideId;
                int i22 = 31 / 0;
            } else {
                i7 = stockTradingOrderItemUIModel.sideId;
            }
        } else {
            str14 = str22;
            i7 = i3;
        }
        String str23 = (i4 & 8192) != 0 ? stockTradingOrderItemUIModel.sideText : str10;
        String str24 = (i4 & 16384) != 0 ? stockTradingOrderItemUIModel.sideType : str11;
        List list3 = (i4 & 32768) != 0 ? stockTradingOrderItemUIModel.detail : list;
        if ((i4 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            list2 = list3;
            int i23 = IsEnabledMessageCompanion + 31;
            i8 = i7;
            ColorUtils = i23 % 128;
            if (i23 % 2 != 0) {
                StockTradingOrderActionUIModel stockTradingOrderActionUIModel3 = stockTradingOrderItemUIModel.action;
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
            stockTradingOrderActionUIModel2 = stockTradingOrderItemUIModel.action;
        } else {
            i8 = i7;
            list2 = list3;
            stockTradingOrderActionUIModel2 = stockTradingOrderActionUIModel;
        }
        return stockTradingOrderItemUIModel.copy(str15, str16, str17, i5, i6, str18, str19, str12, str13, d2, str21, str14, i8, str23, str24, list2, stockTradingOrderActionUIModel2, (131072 & i4) != 0 ? stockTradingOrderItemUIModel.dialogInfo : stockTradingOrderItemDialogInfoUIModel, (i4 & 262144) != 0 ? stockTradingOrderItemUIModel.adicionalInfo : stockTradingAdicionalFieldsUIModel);
    }
}

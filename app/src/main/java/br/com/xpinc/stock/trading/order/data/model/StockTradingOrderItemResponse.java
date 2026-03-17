package br.com.xpinc.stock.trading.order.data.model;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.ErrorBundle;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u0000 R2\u00020\u0001:\u0001RB\u0089\u0001\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000e\u001a\u00020\f\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u000f\u0012\u000e\b\u0001\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b(\u0010'J\u0010\u0010)\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\b/\u00100J\u0012\u00101\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b1\u00102J\u0092\u0001\u00103\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\b2\b\b\u0003\u0010\u000b\u001a\u00020\n2\b\b\u0003\u0010\r\u001a\u00020\f2\b\b\u0003\u0010\u000e\u001a\u00020\f2\b\b\u0003\u0010\u0010\u001a\u00020\u000f2\u000e\b\u0003\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0003\u0010\u0015\u001a\u00020\u00142\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÆ\u0001¢\u0006\u0004\b3\u00104J\u001a\u00107\u001a\u0002062\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b9\u0010'J\u0010\u0010:\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b:\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010;\u001a\u0004\b<\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010=\u001a\u0004\b>\u0010\u001fR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010?\u001a\u0004\b@\u0010!R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010A\u001a\u0004\bB\u0010#R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010C\u001a\u0004\bD\u0010%R\u001a\u0010\r\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010E\u001a\u0004\bF\u0010'R\u001a\u0010\u000e\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010E\u001a\u0004\bG\u0010'R\u001a\u0010\u0010\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010H\u001a\u0004\bI\u0010*R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010J\u001a\u0004\bK\u0010,R\u001a\u0010\u0015\u001a\u00020\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010L\u001a\u0004\bM\u0010.R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010N\u001a\u0004\bO\u00100R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010P\u001a\u0004\bQ\u00102"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderItemResponse;", "", "", "orderId", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingAssetResponse;", "asset", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingStatusResponse;", "status", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingSideResponse;", "side", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingTypeResponse;", "type", "", "executedQuantity", "sentQuantity", "", "sentPrice", "", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderItemDetailResponse;", "detail", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderActionResponse;", "action", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderItemDialogInfoResponse;", "dialogInfo", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderAdicionalFieldsResponse;", "adicionalFields", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingAssetResponse;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingStatusResponse;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingSideResponse;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingTypeResponse;IIDLjava/util/List;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderActionResponse;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderItemDialogInfoResponse;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderAdicionalFieldsResponse;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/stock/trading/order/data/model/StockTradingAssetResponse;", "component3", "()Lbr/com/xpinc/stock/trading/order/data/model/StockTradingStatusResponse;", "component4", "()Lbr/com/xpinc/stock/trading/order/data/model/StockTradingSideResponse;", "component5", "()Lbr/com/xpinc/stock/trading/order/data/model/StockTradingTypeResponse;", "component6", "()I", "component7", "component8", "()D", "component9", "()Ljava/util/List;", "component10", "()Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderActionResponse;", "component11", "()Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderItemDialogInfoResponse;", "component12", "()Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderAdicionalFieldsResponse;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingAssetResponse;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingStatusResponse;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingSideResponse;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingTypeResponse;IIDLjava/util/List;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderActionResponse;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderItemDialogInfoResponse;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderAdicionalFieldsResponse;)Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderItemResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getOrderId", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingAssetResponse;", "getAsset", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingStatusResponse;", "getStatus", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingSideResponse;", "getSide", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingTypeResponse;", "getType", "I", "getExecutedQuantity", "getSentQuantity", "D", "getSentPrice", "Ljava/util/List;", "getDetail", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderActionResponse;", "getAction", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderItemDialogInfoResponse;", "getDialogInfo", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderAdicionalFieldsResponse;", "getAdicionalFields", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderItemResponse {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 0;
    public static final String RESPONSE_SSE_KEY = "Orders";
    private final StockTradingOrderActionResponse action;
    private final StockTradingOrderAdicionalFieldsResponse adicionalFields;
    private final StockTradingAssetResponse asset;
    private final List<StockTradingOrderItemDetailResponse> detail;
    private final StockTradingOrderItemDialogInfoResponse dialogInfo;
    private final int executedQuantity;
    private final String orderId;
    private final double sentPrice;
    private final int sentQuantity;
    private final StockTradingSideResponse side;
    private final StockTradingStatusResponse status;
    private final StockTradingTypeResponse type;

    public StockTradingOrderItemResponse(@Json(name = "contractId") String str, @Json(name = "asset") StockTradingAssetResponse stockTradingAssetResponse, @Json(name = "status") StockTradingStatusResponse stockTradingStatusResponse, @Json(name = "side") StockTradingSideResponse stockTradingSideResponse, @Json(name = "type") StockTradingTypeResponse stockTradingTypeResponse, @Json(name = "executedQuantity") int i, @Json(name = "sentQuantity") int i2, @Json(name = "sentPrice") double d, @Json(name = ErrorBundle.DETAIL_ENTRY) List<StockTradingOrderItemDetailResponse> list, @Json(name = "actions") StockTradingOrderActionResponse stockTradingOrderActionResponse, @Json(name = "dialogInfo") StockTradingOrderItemDialogInfoResponse stockTradingOrderItemDialogInfoResponse, @Json(name = "adicionalFields") StockTradingOrderAdicionalFieldsResponse stockTradingOrderAdicionalFieldsResponse) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(stockTradingAssetResponse, "");
        Intrinsics.checkNotNullParameter(stockTradingStatusResponse, "");
        Intrinsics.checkNotNullParameter(stockTradingSideResponse, "");
        Intrinsics.checkNotNullParameter(stockTradingTypeResponse, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderActionResponse, "");
        this.orderId = str;
        this.asset = stockTradingAssetResponse;
        this.status = stockTradingStatusResponse;
        this.side = stockTradingSideResponse;
        this.type = stockTradingTypeResponse;
        this.executedQuantity = i;
        this.sentQuantity = i2;
        this.sentPrice = d;
        this.detail = list;
        this.action = stockTradingOrderActionResponse;
        this.dialogInfo = stockTradingOrderItemDialogInfoResponse;
        this.adicionalFields = stockTradingOrderAdicionalFieldsResponse;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderItemResponse$Companion;", "", "<init>", "()V", "", "RESPONSE_SSE_KEY", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.orderId;
        StockTradingAssetResponse stockTradingAssetResponse = this.asset;
        StockTradingStatusResponse stockTradingStatusResponse = this.status;
        StockTradingSideResponse stockTradingSideResponse = this.side;
        StockTradingTypeResponse stockTradingTypeResponse = this.type;
        int i2 = this.executedQuantity;
        int i3 = this.sentQuantity;
        double d = this.sentPrice;
        List<StockTradingOrderItemDetailResponse> list = this.detail;
        StockTradingOrderActionResponse stockTradingOrderActionResponse = this.action;
        StockTradingOrderItemDialogInfoResponse stockTradingOrderItemDialogInfoResponse = this.dialogInfo;
        StockTradingOrderAdicionalFieldsResponse stockTradingOrderAdicionalFieldsResponse = this.adicionalFields;
        StringBuilder sb = new StringBuilder("StockTradingOrderItemResponse(orderId=");
        sb.append(str);
        sb.append(", asset=");
        sb.append(stockTradingAssetResponse);
        sb.append(", status=");
        sb.append(stockTradingStatusResponse);
        sb.append(", side=");
        sb.append(stockTradingSideResponse);
        sb.append(", type=");
        sb.append(stockTradingTypeResponse);
        sb.append(", executedQuantity=");
        sb.append(i2);
        sb.append(", sentQuantity=");
        sb.append(i3);
        sb.append(", sentPrice=");
        sb.append(d);
        sb.append(", detail=");
        sb.append(list);
        sb.append(", action=");
        sb.append(stockTradingOrderActionResponse);
        sb.append(", dialogInfo=");
        sb.append(stockTradingOrderItemDialogInfoResponse);
        sb.append(", adicionalFields=");
        sb.append(stockTradingOrderAdicionalFieldsResponse);
        sb.append(")");
        String string = sb.toString();
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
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
        StockTradingOrderItemDialogInfoResponse stockTradingOrderItemDialogInfoResponse = this.dialogInfo;
        if (stockTradingOrderItemDialogInfoResponse == null) {
            int i6 = ColorUtilsCompanion + 19;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            iHashCode = 0;
        } else {
            iHashCode = stockTradingOrderItemDialogInfoResponse.hashCode();
        }
        StockTradingOrderAdicionalFieldsResponse stockTradingOrderAdicionalFieldsResponse = this.adicionalFields;
        return (((((((((((((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + i4) * 31) + i5) * 31) + iM) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode) * 31) + (stockTradingOrderAdicionalFieldsResponse != null ? stockTradingOrderAdicionalFieldsResponse.hashCode() : 0);
    }

    public final StockTradingTypeResponse getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 17;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        StockTradingTypeResponse stockTradingTypeResponse = this.type;
        int i5 = i2 + 41;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingTypeResponse;
    }

    public final StockTradingStatusResponse getStatus() {
        StockTradingStatusResponse stockTradingStatusResponse;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 81;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            stockTradingStatusResponse = this.status;
            int i4 = 72 / 0;
        } else {
            stockTradingStatusResponse = this.status;
        }
        int i5 = i2 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return stockTradingStatusResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockTradingSideResponse getSide() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        StockTradingSideResponse stockTradingSideResponse = this.side;
        int i4 = i3 + 83;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingSideResponse;
    }

    public final int getSentQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.sentQuantity;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getSentPrice() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 101;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.sentPrice;
        int i5 = i2 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getOrderId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.orderId;
        int i5 = i3 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getExecutedQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 31;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.executedQuantity;
        int i5 = i2 + 15;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public final StockTradingOrderItemDialogInfoResponse getDialogInfo() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderItemDialogInfoResponse stockTradingOrderItemDialogInfoResponse = this.dialogInfo;
        if (i3 == 0) {
            int i4 = 84 / 0;
        }
        return stockTradingOrderItemDialogInfoResponse;
    }

    public final List<StockTradingOrderItemDetailResponse> getDetail() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<StockTradingOrderItemDetailResponse> list = this.detail;
        int i5 = i3 + 19;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final StockTradingAssetResponse getAsset() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.asset;
        }
        throw null;
    }

    public final StockTradingOrderAdicionalFieldsResponse getAdicionalFields() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 55;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        StockTradingOrderAdicionalFieldsResponse stockTradingOrderAdicionalFieldsResponse = this.adicionalFields;
        int i5 = i2 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 72 / 0;
        }
        return stockTradingOrderAdicionalFieldsResponse;
    }

    public final StockTradingOrderActionResponse getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        StockTradingOrderActionResponse stockTradingOrderActionResponse = this.action;
        int i5 = i3 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingOrderActionResponse;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingOrderItemResponse)) {
            return false;
        }
        StockTradingOrderItemResponse stockTradingOrderItemResponse = (StockTradingOrderItemResponse) other;
        if (!Intrinsics.areEqual(this.orderId, stockTradingOrderItemResponse.orderId)) {
            return false;
        }
        Object obj = null;
        if (!Intrinsics.areEqual(this.asset, stockTradingOrderItemResponse.asset)) {
            int i2 = ColorUtilsCompanion + 79;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
        if (!Intrinsics.areEqual(this.status, stockTradingOrderItemResponse.status)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.side, stockTradingOrderItemResponse.side)) {
            int i3 = IsEnabledMessageCompanion + 55;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
        if (!Intrinsics.areEqual(this.type, stockTradingOrderItemResponse.type) || this.executedQuantity != stockTradingOrderItemResponse.executedQuantity || this.sentQuantity != stockTradingOrderItemResponse.sentQuantity) {
            return false;
        }
        if (Double.compare(this.sentPrice, stockTradingOrderItemResponse.sentPrice) != 0) {
            int i4 = ColorUtilsCompanion + 39;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.detail, stockTradingOrderItemResponse.detail)) {
            int i6 = IsEnabledMessageCompanion + 15;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.action, stockTradingOrderItemResponse.action)) {
            return Intrinsics.areEqual(this.dialogInfo, stockTradingOrderItemResponse.dialogInfo) && Intrinsics.areEqual(this.adicionalFields, stockTradingOrderItemResponse.adicionalFields);
        }
        int i8 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i8 % 128;
        return i8 % 2 == 0;
    }

    public final StockTradingOrderItemResponse copy(@Json(name = "contractId") String orderId, @Json(name = "asset") StockTradingAssetResponse asset, @Json(name = "status") StockTradingStatusResponse status, @Json(name = "side") StockTradingSideResponse side, @Json(name = "type") StockTradingTypeResponse type, @Json(name = "executedQuantity") int executedQuantity, @Json(name = "sentQuantity") int sentQuantity, @Json(name = "sentPrice") double sentPrice, @Json(name = ErrorBundle.DETAIL_ENTRY) List<StockTradingOrderItemDetailResponse> detail, @Json(name = "actions") StockTradingOrderActionResponse action, @Json(name = "dialogInfo") StockTradingOrderItemDialogInfoResponse dialogInfo, @Json(name = "adicionalFields") StockTradingOrderAdicionalFieldsResponse adicionalFields) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(orderId, "");
        Intrinsics.checkNotNullParameter(asset, "");
        Intrinsics.checkNotNullParameter(status, "");
        Intrinsics.checkNotNullParameter(side, "");
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(detail, "");
        Intrinsics.checkNotNullParameter(action, "");
        StockTradingOrderItemResponse stockTradingOrderItemResponse = new StockTradingOrderItemResponse(orderId, asset, status, side, type, executedQuantity, sentQuantity, sentPrice, detail, action, dialogInfo, adicionalFields);
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderItemResponse;
    }

    public final List<StockTradingOrderItemDetailResponse> component9() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<StockTradingOrderItemDetailResponse> list = this.detail;
        int i5 = i3 + 43;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final double component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 121;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.sentPrice;
        int i5 = i2 + 119;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final int component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.sentQuantity;
        int i5 = i3 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public final int component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.executedQuantity;
        int i6 = i3 + 93;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockTradingTypeResponse component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.type;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockTradingSideResponse component4() {
        StockTradingSideResponse stockTradingSideResponse;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            stockTradingSideResponse = this.side;
            int i4 = 24 / 0;
        } else {
            stockTradingSideResponse = this.side;
        }
        int i5 = i3 + 1;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 44 / 0;
        }
        return stockTradingSideResponse;
    }

    public final StockTradingStatusResponse component3() {
        StockTradingStatusResponse stockTradingStatusResponse;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 49;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            stockTradingStatusResponse = this.status;
            int i4 = 70 / 0;
        } else {
            stockTradingStatusResponse = this.status;
        }
        int i5 = i2 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingStatusResponse;
    }

    public final StockTradingAssetResponse component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 57;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        StockTradingAssetResponse stockTradingAssetResponse = this.asset;
        int i4 = i2 + 27;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingAssetResponse;
    }

    public final StockTradingOrderAdicionalFieldsResponse component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        StockTradingOrderAdicionalFieldsResponse stockTradingOrderAdicionalFieldsResponse = this.adicionalFields;
        int i5 = i3 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingOrderAdicionalFieldsResponse;
    }

    public final StockTradingOrderItemDialogInfoResponse component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        StockTradingOrderItemDialogInfoResponse stockTradingOrderItemDialogInfoResponse = this.dialogInfo;
        int i4 = i3 + 99;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingOrderItemDialogInfoResponse;
    }

    public final StockTradingOrderActionResponse component10() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        StockTradingOrderActionResponse stockTradingOrderActionResponse = this.action;
        int i5 = i3 + 85;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return stockTradingOrderActionResponse;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.orderId;
        int i5 = i3 + 51;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 6 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StockTradingOrderItemResponse copy$default(StockTradingOrderItemResponse stockTradingOrderItemResponse, String str, StockTradingAssetResponse stockTradingAssetResponse, StockTradingStatusResponse stockTradingStatusResponse, StockTradingSideResponse stockTradingSideResponse, StockTradingTypeResponse stockTradingTypeResponse, int i, int i2, double d, List list, StockTradingOrderActionResponse stockTradingOrderActionResponse, StockTradingOrderItemDialogInfoResponse stockTradingOrderItemDialogInfoResponse, StockTradingOrderAdicionalFieldsResponse stockTradingOrderAdicionalFieldsResponse, int i3, Object obj) {
        StockTradingAssetResponse stockTradingAssetResponse2;
        StockTradingStatusResponse stockTradingStatusResponse2;
        int i4;
        StockTradingOrderItemDialogInfoResponse stockTradingOrderItemDialogInfoResponse2;
        StockTradingOrderAdicionalFieldsResponse stockTradingOrderAdicionalFieldsResponse2;
        int i5 = 2 % 2;
        int i6 = IsEnabledMessageCompanion;
        int i7 = i6 + 77;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        String str2 = (i3 & 1) != 0 ? stockTradingOrderItemResponse.orderId : str;
        if ((i3 & 2) != 0) {
            int i9 = i6 + 65;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            stockTradingAssetResponse2 = stockTradingOrderItemResponse.asset;
        } else {
            stockTradingAssetResponse2 = stockTradingAssetResponse;
        }
        if ((i3 & 4) != 0) {
            int i11 = i6 + 63;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            stockTradingStatusResponse2 = stockTradingOrderItemResponse.status;
        } else {
            stockTradingStatusResponse2 = stockTradingStatusResponse;
        }
        StockTradingSideResponse stockTradingSideResponse2 = (i3 & 8) != 0 ? stockTradingOrderItemResponse.side : stockTradingSideResponse;
        StockTradingTypeResponse stockTradingTypeResponse2 = (i3 & 16) != 0 ? stockTradingOrderItemResponse.type : stockTradingTypeResponse;
        if ((i3 & 32) != 0) {
            int i13 = ColorUtilsCompanion + 73;
            IsEnabledMessageCompanion = i13 % 128;
            int i14 = i13 % 2;
            i4 = stockTradingOrderItemResponse.executedQuantity;
        } else {
            i4 = i;
        }
        int i15 = (i3 & 64) != 0 ? stockTradingOrderItemResponse.sentQuantity : i2;
        double d2 = (i3 & 128) != 0 ? stockTradingOrderItemResponse.sentPrice : d;
        List list2 = (i3 & 256) != 0 ? stockTradingOrderItemResponse.detail : list;
        StockTradingOrderActionResponse stockTradingOrderActionResponse2 = (i3 & 512) != 0 ? stockTradingOrderItemResponse.action : stockTradingOrderActionResponse;
        if ((i3 & 1024) != 0) {
            int i16 = ColorUtilsCompanion + 41;
            IsEnabledMessageCompanion = i16 % 128;
            int i17 = i16 % 2;
            stockTradingOrderItemDialogInfoResponse2 = stockTradingOrderItemResponse.dialogInfo;
        } else {
            stockTradingOrderItemDialogInfoResponse2 = stockTradingOrderItemDialogInfoResponse;
        }
        if ((i3 & 2048) != 0) {
            int i18 = ColorUtilsCompanion + 9;
            IsEnabledMessageCompanion = i18 % 128;
            if (i18 % 2 != 0) {
                stockTradingOrderAdicionalFieldsResponse2 = stockTradingOrderItemResponse.adicionalFields;
                int i19 = 18 / 0;
            } else {
                stockTradingOrderAdicionalFieldsResponse2 = stockTradingOrderItemResponse.adicionalFields;
            }
        } else {
            stockTradingOrderAdicionalFieldsResponse2 = stockTradingOrderAdicionalFieldsResponse;
        }
        StockTradingOrderItemResponse stockTradingOrderItemResponseCopy = stockTradingOrderItemResponse.copy(str2, stockTradingAssetResponse2, stockTradingStatusResponse2, stockTradingSideResponse2, stockTradingTypeResponse2, i4, i15, d2, list2, stockTradingOrderActionResponse2, stockTradingOrderItemDialogInfoResponse2, stockTradingOrderAdicionalFieldsResponse2);
        int i20 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i20 % 128;
        int i21 = i20 % 2;
        return stockTradingOrderItemResponseCopy;
    }

    static {
        int i = ColorUtils + 57;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}

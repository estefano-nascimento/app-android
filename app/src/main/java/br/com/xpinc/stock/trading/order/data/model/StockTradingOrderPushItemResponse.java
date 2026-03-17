package br.com.xpinc.stock.trading.order.data.model;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.ErrorBundle;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\b\u0018\u0000 H2\u00020\u0001:\u0001HB\u007f\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\u000e\b\u0001\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0001\u0010\u0014\u001a\u00020\u0012\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\nHÆ\u0003¢\u0006\u0004\b \u0010!J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u0019J\u0010\u0010%\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b)\u0010(J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u0019J\u0088\u0001\u0010+\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\b2\b\b\u0003\u0010\u000b\u001a\u00020\n2\u000e\b\u0003\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0011\u001a\u00020\u00102\b\b\u0003\u0010\u0013\u001a\u00020\u00122\b\b\u0003\u0010\u0014\u001a\u00020\u00122\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b/\u00100J\u0010\u00102\u001a\u000201HÖ\u0001¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b4\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00105\u001a\u0004\b6\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00107\u001a\u0004\b8\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00109\u001a\u0004\b:\u0010\u001dR\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010;\u001a\u0004\b<\u0010\u001fR\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010=\u001a\u0004\b>\u0010!R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010?\u001a\u0004\b@\u0010#R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00105\u001a\u0004\bA\u0010\u0019R\u001a\u0010\u0011\u001a\u00020\u00108\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010B\u001a\u0004\bC\u0010&R\u001a\u0010\u0013\u001a\u00020\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010D\u001a\u0004\bE\u0010(R\u001a\u0010\u0014\u001a\u00020\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010D\u001a\u0004\bF\u0010(R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00105\u001a\u0004\bG\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderPushItemResponse;", "", "", "confirmationId", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingAssetResponse;", "asset", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingStatusResponse;", "status", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingSideResponse;", "side", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingTypeResponse;", "type", "", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderItemDetailResponse;", "detail", "message", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderActionResponse;", "action", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderDialogResponse;", "acceptDialog", "rejectDialog", "userAccount", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingAssetResponse;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingStatusResponse;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingSideResponse;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingTypeResponse;Ljava/util/List;Ljava/lang/String;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderActionResponse;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderDialogResponse;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderDialogResponse;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/stock/trading/order/data/model/StockTradingAssetResponse;", "component3", "()Lbr/com/xpinc/stock/trading/order/data/model/StockTradingStatusResponse;", "component4", "()Lbr/com/xpinc/stock/trading/order/data/model/StockTradingSideResponse;", "component5", "()Lbr/com/xpinc/stock/trading/order/data/model/StockTradingTypeResponse;", "component6", "()Ljava/util/List;", "component7", "component8", "()Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderActionResponse;", "component9", "()Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderDialogResponse;", "component10", "component11", "copy", "(Ljava/lang/String;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingAssetResponse;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingStatusResponse;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingSideResponse;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingTypeResponse;Ljava/util/List;Ljava/lang/String;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderActionResponse;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderDialogResponse;Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderDialogResponse;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderPushItemResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getConfirmationId", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingAssetResponse;", "getAsset", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingStatusResponse;", "getStatus", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingSideResponse;", "getSide", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingTypeResponse;", "getType", "Ljava/util/List;", "getDetail", "getMessage", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderActionResponse;", "getAction", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderDialogResponse;", "getAcceptDialog", "getRejectDialog", "getUserAccount", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderPushItemResponse {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    public static final String RESPONSE_SSE_KEY = "Push";
    private final StockTradingOrderDialogResponse acceptDialog;
    private final StockTradingOrderActionResponse action;
    private final StockTradingAssetResponse asset;
    private final String confirmationId;
    private final List<StockTradingOrderItemDetailResponse> detail;
    private final String message;
    private final StockTradingOrderDialogResponse rejectDialog;
    private final StockTradingSideResponse side;
    private final StockTradingStatusResponse status;
    private final StockTradingTypeResponse type;
    private final String userAccount;

    public StockTradingOrderPushItemResponse(@Json(name = "confirmationId") String str, @Json(name = "asset") StockTradingAssetResponse stockTradingAssetResponse, @Json(name = "status") StockTradingStatusResponse stockTradingStatusResponse, @Json(name = "side") StockTradingSideResponse stockTradingSideResponse, @Json(name = "type") StockTradingTypeResponse stockTradingTypeResponse, @Json(name = ErrorBundle.DETAIL_ENTRY) List<StockTradingOrderItemDetailResponse> list, @Json(name = "message") String str2, @Json(name = "actions") StockTradingOrderActionResponse stockTradingOrderActionResponse, @Json(name = "acceptDialog") StockTradingOrderDialogResponse stockTradingOrderDialogResponse, @Json(name = "rejectDialog") StockTradingOrderDialogResponse stockTradingOrderDialogResponse2, @Json(name = "userAccount") String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(stockTradingAssetResponse, "");
        Intrinsics.checkNotNullParameter(stockTradingStatusResponse, "");
        Intrinsics.checkNotNullParameter(stockTradingSideResponse, "");
        Intrinsics.checkNotNullParameter(stockTradingTypeResponse, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderActionResponse, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderDialogResponse, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderDialogResponse2, "");
        this.confirmationId = str;
        this.asset = stockTradingAssetResponse;
        this.status = stockTradingStatusResponse;
        this.side = stockTradingSideResponse;
        this.type = stockTradingTypeResponse;
        this.detail = list;
        this.message = str2;
        this.action = stockTradingOrderActionResponse;
        this.acceptDialog = stockTradingOrderDialogResponse;
        this.rejectDialog = stockTradingOrderDialogResponse2;
        this.userAccount = str3;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderPushItemResponse$Companion;", "", "<init>", "()V", "", "RESPONSE_SSE_KEY", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.confirmationId;
        StockTradingAssetResponse stockTradingAssetResponse = this.asset;
        StockTradingStatusResponse stockTradingStatusResponse = this.status;
        StockTradingSideResponse stockTradingSideResponse = this.side;
        StockTradingTypeResponse stockTradingTypeResponse = this.type;
        List<StockTradingOrderItemDetailResponse> list = this.detail;
        String str2 = this.message;
        StockTradingOrderActionResponse stockTradingOrderActionResponse = this.action;
        StockTradingOrderDialogResponse stockTradingOrderDialogResponse = this.acceptDialog;
        StockTradingOrderDialogResponse stockTradingOrderDialogResponse2 = this.rejectDialog;
        String str3 = this.userAccount;
        StringBuilder sb = new StringBuilder("StockTradingOrderPushItemResponse(confirmationId=");
        sb.append(str);
        sb.append(", asset=");
        sb.append(stockTradingAssetResponse);
        sb.append(", status=");
        sb.append(stockTradingStatusResponse);
        sb.append(", side=");
        sb.append(stockTradingSideResponse);
        sb.append(", type=");
        sb.append(stockTradingTypeResponse);
        sb.append(", detail=");
        sb.append(list);
        sb.append(", message=");
        sb.append(str2);
        sb.append(", action=");
        sb.append(stockTradingOrderActionResponse);
        sb.append(", acceptDialog=");
        sb.append(stockTradingOrderDialogResponse);
        sb.append(", rejectDialog=");
        sb.append(stockTradingOrderDialogResponse2);
        sb.append(", userAccount=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.confirmationId.hashCode();
        int iHashCode3 = this.asset.hashCode();
        int iHashCode4 = this.status.hashCode();
        int iHashCode5 = this.side.hashCode();
        int iHashCode6 = this.type.hashCode();
        int iHashCode7 = this.detail.hashCode();
        String str = this.message;
        int iHashCode8 = 0;
        if (str == null) {
            int i4 = IsEnabledMessageCompanion + 37;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int iHashCode9 = this.action.hashCode();
        int iHashCode10 = this.acceptDialog.hashCode();
        int iHashCode11 = this.rejectDialog.hashCode();
        String str2 = this.userAccount;
        if (str2 != null) {
            int i6 = IsEnabledMessageCompanion + 21;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            iHashCode8 = str2.hashCode();
        }
        return (((((((((((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode8;
    }

    public final String getUserAccount() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.userAccount;
        }
        throw null;
    }

    public final StockTradingTypeResponse getType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingTypeResponse stockTradingTypeResponse = this.type;
        if (i3 != 0) {
            int i4 = 89 / 0;
        }
        return stockTradingTypeResponse;
    }

    public final StockTradingStatusResponse getStatus() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        StockTradingStatusResponse stockTradingStatusResponse = this.status;
        int i5 = i3 + 91;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingStatusResponse;
    }

    public final StockTradingSideResponse getSide() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.side;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockTradingOrderDialogResponse getRejectDialog() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 11;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        StockTradingOrderDialogResponse stockTradingOrderDialogResponse = this.rejectDialog;
        int i5 = i2 + 75;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingOrderDialogResponse;
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.message;
        if (i3 != 0) {
            int i4 = 31 / 0;
        }
        return str;
    }

    public final List<StockTradingOrderItemDetailResponse> getDetail() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.detail;
        }
        throw null;
    }

    public final String getConfirmationId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.confirmationId;
        int i5 = i3 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final StockTradingAssetResponse getAsset() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        StockTradingAssetResponse stockTradingAssetResponse = this.asset;
        int i5 = i3 + 91;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return stockTradingAssetResponse;
        }
        throw null;
    }

    public final StockTradingOrderActionResponse getAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        StockTradingOrderActionResponse stockTradingOrderActionResponse = this.action;
        int i5 = i3 + 95;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingOrderActionResponse;
    }

    public final StockTradingOrderDialogResponse getAcceptDialog() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        StockTradingOrderDialogResponse stockTradingOrderDialogResponse = this.acceptDialog;
        int i5 = i3 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingOrderDialogResponse;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingOrderPushItemResponse)) {
            int i2 = ColorUtils + 67;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        StockTradingOrderPushItemResponse stockTradingOrderPushItemResponse = (StockTradingOrderPushItemResponse) other;
        if (!Intrinsics.areEqual(this.confirmationId, stockTradingOrderPushItemResponse.confirmationId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.asset, stockTradingOrderPushItemResponse.asset)) {
            int i4 = ColorUtils + 37;
            IsEnabledMessageCompanion = i4 % 128;
            return i4 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.status, stockTradingOrderPushItemResponse.status) || (!Intrinsics.areEqual(this.side, stockTradingOrderPushItemResponse.side)) || !Intrinsics.areEqual(this.type, stockTradingOrderPushItemResponse.type) || !Intrinsics.areEqual(this.detail, stockTradingOrderPushItemResponse.detail)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.message, stockTradingOrderPushItemResponse.message)) {
            int i5 = IsEnabledMessageCompanion + 123;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.action, stockTradingOrderPushItemResponse.action) || !Intrinsics.areEqual(this.acceptDialog, stockTradingOrderPushItemResponse.acceptDialog)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.rejectDialog, stockTradingOrderPushItemResponse.rejectDialog)) {
            int i7 = ColorUtils + 65;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.userAccount, stockTradingOrderPushItemResponse.userAccount)) {
            return true;
        }
        int i9 = IsEnabledMessageCompanion + 105;
        ColorUtils = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final StockTradingOrderPushItemResponse copy(@Json(name = "confirmationId") String confirmationId, @Json(name = "asset") StockTradingAssetResponse asset, @Json(name = "status") StockTradingStatusResponse status, @Json(name = "side") StockTradingSideResponse side, @Json(name = "type") StockTradingTypeResponse type, @Json(name = ErrorBundle.DETAIL_ENTRY) List<StockTradingOrderItemDetailResponse> detail, @Json(name = "message") String message, @Json(name = "actions") StockTradingOrderActionResponse action, @Json(name = "acceptDialog") StockTradingOrderDialogResponse acceptDialog, @Json(name = "rejectDialog") StockTradingOrderDialogResponse rejectDialog, @Json(name = "userAccount") String userAccount) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(confirmationId, "");
        Intrinsics.checkNotNullParameter(asset, "");
        Intrinsics.checkNotNullParameter(status, "");
        Intrinsics.checkNotNullParameter(side, "");
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(detail, "");
        Intrinsics.checkNotNullParameter(action, "");
        Intrinsics.checkNotNullParameter(acceptDialog, "");
        Intrinsics.checkNotNullParameter(rejectDialog, "");
        StockTradingOrderPushItemResponse stockTradingOrderPushItemResponse = new StockTradingOrderPushItemResponse(confirmationId, asset, status, side, type, detail, message, action, acceptDialog, rejectDialog, userAccount);
        int i2 = ColorUtils + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderPushItemResponse;
    }

    public final StockTradingOrderDialogResponse component9() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 89;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        StockTradingOrderDialogResponse stockTradingOrderDialogResponse = this.acceptDialog;
        int i4 = i2 + 93;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingOrderDialogResponse;
    }

    public final StockTradingOrderActionResponse component8() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        StockTradingOrderActionResponse stockTradingOrderActionResponse = this.action;
        int i5 = i3 + 59;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingOrderActionResponse;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.message;
        int i5 = i3 + 51;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<StockTradingOrderItemDetailResponse> component6() {
        List<StockTradingOrderItemDetailResponse> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            list = this.detail;
            int i4 = 40 / 0;
        } else {
            list = this.detail;
        }
        int i5 = i3 + 19;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockTradingTypeResponse component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 15;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        StockTradingTypeResponse stockTradingTypeResponse = this.type;
        int i4 = i2 + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 41 / 0;
        }
        return stockTradingTypeResponse;
    }

    public final StockTradingSideResponse component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 59;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        StockTradingSideResponse stockTradingSideResponse = this.side;
        int i5 = i2 + 99;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingSideResponse;
    }

    public final StockTradingStatusResponse component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        StockTradingStatusResponse stockTradingStatusResponse = this.status;
        int i5 = i3 + 5;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return stockTradingStatusResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockTradingAssetResponse component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        StockTradingAssetResponse stockTradingAssetResponse = this.asset;
        int i5 = i3 + 13;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return stockTradingAssetResponse;
        }
        throw null;
    }

    public final String component11() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 3;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.userAccount;
        int i5 = i2 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final StockTradingOrderDialogResponse component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        StockTradingOrderDialogResponse stockTradingOrderDialogResponse = this.rejectDialog;
        int i5 = i3 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return stockTradingOrderDialogResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 37;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.confirmationId;
        int i5 = i2 + 1;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StockTradingOrderPushItemResponse copy$default(StockTradingOrderPushItemResponse stockTradingOrderPushItemResponse, String str, StockTradingAssetResponse stockTradingAssetResponse, StockTradingStatusResponse stockTradingStatusResponse, StockTradingSideResponse stockTradingSideResponse, StockTradingTypeResponse stockTradingTypeResponse, List list, String str2, StockTradingOrderActionResponse stockTradingOrderActionResponse, StockTradingOrderDialogResponse stockTradingOrderDialogResponse, StockTradingOrderDialogResponse stockTradingOrderDialogResponse2, String str3, int i, Object obj) {
        List list2;
        String str4;
        StockTradingOrderActionResponse stockTradingOrderActionResponse2;
        int i2 = 2 % 2;
        String str5 = (i & 1) != 0 ? stockTradingOrderPushItemResponse.confirmationId : str;
        StockTradingAssetResponse stockTradingAssetResponse2 = (i & 2) != 0 ? stockTradingOrderPushItemResponse.asset : stockTradingAssetResponse;
        StockTradingStatusResponse stockTradingStatusResponse2 = (i & 4) != 0 ? stockTradingOrderPushItemResponse.status : stockTradingStatusResponse;
        StockTradingSideResponse stockTradingSideResponse2 = (i & 8) != 0 ? stockTradingOrderPushItemResponse.side : stockTradingSideResponse;
        StockTradingTypeResponse stockTradingTypeResponse2 = (i & 16) != 0 ? stockTradingOrderPushItemResponse.type : stockTradingTypeResponse;
        if ((i & 32) != 0) {
            int i3 = IsEnabledMessageCompanion + 49;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            list2 = stockTradingOrderPushItemResponse.detail;
        } else {
            list2 = list;
        }
        if ((i & 64) != 0) {
            int i5 = ColorUtils + 7;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            str4 = stockTradingOrderPushItemResponse.message;
        } else {
            str4 = str2;
        }
        if ((i & 128) != 0) {
            int i7 = IsEnabledMessageCompanion + 43;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            stockTradingOrderActionResponse2 = stockTradingOrderPushItemResponse.action;
        } else {
            stockTradingOrderActionResponse2 = stockTradingOrderActionResponse;
        }
        return stockTradingOrderPushItemResponse.copy(str5, stockTradingAssetResponse2, stockTradingStatusResponse2, stockTradingSideResponse2, stockTradingTypeResponse2, list2, str4, stockTradingOrderActionResponse2, (i & 256) != 0 ? stockTradingOrderPushItemResponse.acceptDialog : stockTradingOrderDialogResponse, (i & 512) != 0 ? stockTradingOrderPushItemResponse.rejectDialog : stockTradingOrderDialogResponse2, (i & 1024) != 0 ? stockTradingOrderPushItemResponse.userAccount : str3);
    }

    static {
        int i = IsEnabledMessage + 103;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 67 / 0;
        }
    }
}

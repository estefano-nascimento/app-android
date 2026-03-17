package br.com.xpinc.stock.trading.order.data.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJ`\u0010\u0016\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0012J\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b$\u0010\u000eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b%\u0010\u000eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b&\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderAdicionalFieldsResponse;", "", "", "orderId", "origClOrderId", "module", "", "timeInForce", "expireDate", "uniqueId", "userAccount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()I", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderAdicionalFieldsResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getOrderId", "getOrigClOrderId", "getModule", "I", "getTimeInForce", "getExpireDate", "getUniqueId", "getUserAccount"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderAdicionalFieldsResponse {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String expireDate;
    private final String module;
    private final String orderId;
    private final String origClOrderId;
    private final int timeInForce;
    private final String uniqueId;
    private final String userAccount;

    public StockTradingOrderAdicionalFieldsResponse(@Json(name = "orderId") String str, @Json(name = "origClOrderId") String str2, @Json(name = "module") String str3, @Json(name = "timeInForce") int i, @Json(name = "expireDate") String str4, @Json(name = "uniqueId") String str5, @Json(name = "userAccount") String str6) {
        Intrinsics.checkNotNullParameter(str, "");
        this.orderId = str;
        this.origClOrderId = str2;
        this.module = str3;
        this.timeInForce = i;
        this.expireDate = str4;
        this.uniqueId = str5;
        this.userAccount = str6;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.orderId;
        String str2 = this.origClOrderId;
        String str3 = this.module;
        int i2 = this.timeInForce;
        String str4 = this.expireDate;
        String str5 = this.uniqueId;
        String str6 = this.userAccount;
        StringBuilder sb = new StringBuilder("StockTradingOrderAdicionalFieldsResponse(orderId=");
        sb.append(str);
        sb.append(", origClOrderId=");
        sb.append(str2);
        sb.append(", module=");
        sb.append(str3);
        sb.append(", timeInForce=");
        sb.append(i2);
        sb.append(", expireDate=");
        sb.append(str4);
        sb.append(", uniqueId=");
        sb.append(str5);
        sb.append(", userAccount=");
        sb.append(str6);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 111;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iHashCode3 = this.orderId.hashCode();
        String str = this.origClOrderId;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        String str2 = this.module;
        if (str2 == null) {
            int i2 = ColorUtils;
            int i3 = i2 + 79;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 93;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
        }
        int i7 = this.timeInForce;
        String str3 = this.expireDate;
        if (str3 == null) {
            int i8 = FlutterError + 61;
            ColorUtils = i8 % 128;
            iHashCode2 = i8 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode2 = str3.hashCode();
        }
        String str4 = this.uniqueId;
        int iHashCode5 = str4 == null ? 0 : str4.hashCode();
        String str5 = this.userAccount;
        return (((((((((((iHashCode3 * 31) + iHashCode4) * 31) + iHashCode) * 31) + i7) * 31) + iHashCode2) * 31) + iHashCode5) * 31) + (str5 != null ? str5.hashCode() : 0);
    }

    public final String getUserAccount() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 29;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.userAccount;
        int i5 = i2 + 1;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.uniqueId;
        int i4 = i3 + 71;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final int getTimeInForce() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.timeInForce;
        if (i3 != 0) {
            int i5 = 81 / 0;
        }
        return i4;
    }

    public final String getOrigClOrderId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.origClOrderId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getOrderId() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.orderId;
        }
        throw null;
    }

    public final String getModule() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 17;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.module;
        int i5 = i2 + 69;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getExpireDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.expireDate;
        int i4 = i3 + 107;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingOrderAdicionalFieldsResponse)) {
            int i2 = FlutterError + 93;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        StockTradingOrderAdicionalFieldsResponse stockTradingOrderAdicionalFieldsResponse = (StockTradingOrderAdicionalFieldsResponse) other;
        if (!Intrinsics.areEqual(this.orderId, stockTradingOrderAdicionalFieldsResponse.orderId) || !Intrinsics.areEqual(this.origClOrderId, stockTradingOrderAdicionalFieldsResponse.origClOrderId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.module, stockTradingOrderAdicionalFieldsResponse.module)) {
            int i4 = ColorUtils + 93;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.timeInForce != stockTradingOrderAdicionalFieldsResponse.timeInForce) {
            int i6 = ColorUtils + 111;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.expireDate, stockTradingOrderAdicionalFieldsResponse.expireDate) || !Intrinsics.areEqual(this.uniqueId, stockTradingOrderAdicionalFieldsResponse.uniqueId)) {
            return false;
        }
        if (Intrinsics.areEqual(this.userAccount, stockTradingOrderAdicionalFieldsResponse.userAccount)) {
            int i8 = FlutterError + 83;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return true;
        }
        int i10 = ColorUtils + 3;
        FlutterError = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final StockTradingOrderAdicionalFieldsResponse copy(@Json(name = "orderId") String orderId, @Json(name = "origClOrderId") String origClOrderId, @Json(name = "module") String module, @Json(name = "timeInForce") int timeInForce, @Json(name = "expireDate") String expireDate, @Json(name = "uniqueId") String uniqueId, @Json(name = "userAccount") String userAccount) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(orderId, "");
        StockTradingOrderAdicionalFieldsResponse stockTradingOrderAdicionalFieldsResponse = new StockTradingOrderAdicionalFieldsResponse(orderId, origClOrderId, module, timeInForce, expireDate, uniqueId, userAccount);
        int i2 = ColorUtils + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderAdicionalFieldsResponse;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.userAccount;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.uniqueId;
        int i5 = i2 + 99;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.expireDate;
        int i5 = i3 + 85;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int component4() {
        int i;
        int i2 = 2 % 2;
        int i3 = FlutterError + 75;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 == 0) {
            i = this.timeInForce;
            int i5 = 9 / 0;
        } else {
            i = this.timeInForce;
        }
        int i6 = i4 + 35;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.module;
            int i4 = 98 / 0;
        } else {
            str = this.module;
        }
        int i5 = i3 + 3;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            str = this.origClOrderId;
            int i4 = 72 / 0;
        } else {
            str = this.origClOrderId;
        }
        int i5 = i3 + 1;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.orderId;
        int i5 = i2 + 29;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ StockTradingOrderAdicionalFieldsResponse copy$default(StockTradingOrderAdicionalFieldsResponse stockTradingOrderAdicionalFieldsResponse, String str, String str2, String str3, int i, String str4, String str5, String str6, int i2, Object obj) {
        String str7;
        String str8;
        int i3 = 2 % 2;
        int i4 = FlutterError + 105;
        int i5 = i4 % 128;
        ColorUtils = i5;
        int i6 = i4 % 2;
        String str9 = (i2 & 1) != 0 ? stockTradingOrderAdicionalFieldsResponse.orderId : str;
        String str10 = (i2 & 2) != 0 ? stockTradingOrderAdicionalFieldsResponse.origClOrderId : str2;
        if ((i2 & 4) != 0) {
            int i7 = i5 + 13;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                str7 = stockTradingOrderAdicionalFieldsResponse.module;
                int i8 = 11 / 0;
            } else {
                str7 = stockTradingOrderAdicionalFieldsResponse.module;
            }
        } else {
            str7 = str3;
        }
        int i9 = (i2 & 8) != 0 ? stockTradingOrderAdicionalFieldsResponse.timeInForce : i;
        String str11 = (i2 & 16) != 0 ? stockTradingOrderAdicionalFieldsResponse.expireDate : str4;
        String str12 = (i2 & 32) != 0 ? stockTradingOrderAdicionalFieldsResponse.uniqueId : str5;
        if ((i2 & 64) != 0) {
            int i10 = i5 + 81;
            FlutterError = i10 % 128;
            if (i10 % 2 != 0) {
                String str13 = stockTradingOrderAdicionalFieldsResponse.userAccount;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str8 = stockTradingOrderAdicionalFieldsResponse.userAccount;
        } else {
            str8 = str6;
        }
        return stockTradingOrderAdicionalFieldsResponse.copy(str9, str10, str7, i9, str11, str12, str8);
    }
}

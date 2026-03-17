package br.com.xpinc.stock.trading.order.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J^\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0013J\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b\"\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b%\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b&\u0010\u000fR\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b\u000b\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAdicionalFields;", "", "", "orderId", "origClOrderId", "module", "", "timeInForce", "expireDate", "uniqueId", "", "isCustomerOrder", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()I", "component5", "component6", "component7", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAdicionalFields;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getOrderId", "getOrigClOrderId", "getModule", "I", "getTimeInForce", "getExpireDate", "getUniqueId", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderAdicionalFields {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String expireDate;
    private final boolean isCustomerOrder;
    private final String module;
    private final String orderId;
    private final String origClOrderId;
    private final int timeInForce;
    private final String uniqueId;

    public StockTradingOrderAdicionalFields(String str, String str2, String str3, int i, String str4, String str5, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        this.orderId = str;
        this.origClOrderId = str2;
        this.module = str3;
        this.timeInForce = i;
        this.expireDate = str4;
        this.uniqueId = str5;
        this.isCustomerOrder = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.orderId;
        String str2 = this.origClOrderId;
        String str3 = this.module;
        int i2 = this.timeInForce;
        String str4 = this.expireDate;
        String str5 = this.uniqueId;
        boolean z = this.isCustomerOrder;
        StringBuilder sb = new StringBuilder("StockTradingOrderAdicionalFields(orderId=");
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
        sb.append(", isCustomerOrder=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 119;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final boolean isCustomerOrder() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.isCustomerOrder;
        int i5 = i3 + 47;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        String str;
        int iHashCode2;
        int i;
        int iHashCode3;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 79;
        ColorUtils = i3 % 128;
        int iHashCode4 = 0;
        if (i3 % 2 != 0) {
            iHashCode = this.orderId.hashCode();
            str = this.origClOrderId;
            if (str == null) {
                i = 1;
                iHashCode2 = i;
                iHashCode3 = 0;
            } else {
                iHashCode2 = 1;
                iHashCode3 = str.hashCode();
            }
        } else {
            iHashCode = this.orderId.hashCode();
            str = this.origClOrderId;
            if (str == null) {
                i = 0;
                iHashCode2 = i;
                iHashCode3 = 0;
            } else {
                iHashCode2 = 0;
                iHashCode3 = str.hashCode();
            }
        }
        String str2 = this.module;
        int iHashCode5 = str2 == null ? 0 : str2.hashCode();
        int i4 = this.timeInForce;
        String str3 = this.expireDate;
        if (str3 == null) {
            int i5 = ColorUtilsCompanion + 1;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        } else {
            iHashCode4 = str3.hashCode();
        }
        String str4 = this.uniqueId;
        if (str4 != null) {
            iHashCode2 = str4.hashCode();
        }
        return (((((((((((iHashCode * 31) + iHashCode3) * 31) + iHashCode5) * 31) + i4) * 31) + iHashCode4) * 31) + iHashCode2) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isCustomerOrder);
    }

    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.uniqueId;
        if (i3 != 0) {
            int i4 = 45 / 0;
        }
        return str;
    }

    public final int getTimeInForce() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 91;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this.timeInForce;
        int i5 = i2 + 87;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        throw null;
    }

    public final String getOrigClOrderId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.origClOrderId;
        int i4 = i3 + 31;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getOrderId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.orderId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getModule() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.module;
        int i5 = i3 + 49;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getExpireDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.expireDate;
        int i4 = i3 + 83;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 59;
            ColorUtils = i5 % 128;
            return i5 % 2 == 0;
        }
        if (!(other instanceof StockTradingOrderAdicionalFields)) {
            return false;
        }
        StockTradingOrderAdicionalFields stockTradingOrderAdicionalFields = (StockTradingOrderAdicionalFields) other;
        if (!Intrinsics.areEqual(this.orderId, stockTradingOrderAdicionalFields.orderId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.origClOrderId, stockTradingOrderAdicionalFields.origClOrderId)) {
            int i6 = ColorUtilsCompanion + 49;
            int i7 = i6 % 128;
            ColorUtils = i7;
            int i8 = i6 % 2;
            int i9 = i7 + 5;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.module, stockTradingOrderAdicionalFields.module)) {
            return false;
        }
        if (this.timeInForce != stockTradingOrderAdicionalFields.timeInForce) {
            int i11 = ColorUtils + 9;
            ColorUtilsCompanion = i11 % 128;
            if (i11 % 2 != 0) {
                return false;
            }
            throw null;
        }
        if (Intrinsics.areEqual(this.expireDate, stockTradingOrderAdicionalFields.expireDate)) {
            return Intrinsics.areEqual(this.uniqueId, stockTradingOrderAdicionalFields.uniqueId) && this.isCustomerOrder == stockTradingOrderAdicionalFields.isCustomerOrder;
        }
        int i12 = ColorUtils + 11;
        ColorUtilsCompanion = i12 % 128;
        int i13 = i12 % 2;
        return false;
    }

    public final StockTradingOrderAdicionalFields copy(String orderId, String origClOrderId, String module, int timeInForce, String expireDate, String uniqueId, boolean isCustomerOrder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(orderId, "");
        StockTradingOrderAdicionalFields stockTradingOrderAdicionalFields = new StockTradingOrderAdicionalFields(orderId, origClOrderId, module, timeInForce, expireDate, uniqueId, isCustomerOrder);
        int i2 = ColorUtilsCompanion + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderAdicionalFields;
    }

    public final boolean component7() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 31;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        boolean z = this.isCustomerOrder;
        int i4 = i2 + 5;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.uniqueId;
        int i5 = i3 + 39;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 8 / 0;
        }
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.expireDate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.timeInForce;
        if (i3 != 0) {
            int i5 = 5 / 0;
        }
        return i4;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.module;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.origClOrderId;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 23;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.orderId;
        int i5 = i2 + 89;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ StockTradingOrderAdicionalFields copy$default(StockTradingOrderAdicionalFields stockTradingOrderAdicionalFields, String str, String str2, String str3, int i, String str4, String str5, boolean z, int i2, Object obj) {
        String str6;
        String str7;
        String str8;
        int i3;
        String str9;
        boolean z2;
        int i4 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i5 = ColorUtilsCompanion + 23;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            str6 = stockTradingOrderAdicionalFields.orderId;
        } else {
            str6 = str;
        }
        if ((i2 & 2) != 0) {
            int i7 = ColorUtilsCompanion + 17;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            str7 = stockTradingOrderAdicionalFields.origClOrderId;
        } else {
            str7 = str2;
        }
        Object obj2 = null;
        if ((i2 & 4) != 0) {
            int i9 = ColorUtils + 83;
            ColorUtilsCompanion = i9 % 128;
            if (i9 % 2 == 0) {
                String str10 = stockTradingOrderAdicionalFields.module;
                throw null;
            }
            str8 = stockTradingOrderAdicionalFields.module;
        } else {
            str8 = str3;
        }
        if ((i2 & 8) != 0) {
            int i10 = ColorUtils + 47;
            ColorUtilsCompanion = i10 % 128;
            if (i10 % 2 == 0) {
                i3 = stockTradingOrderAdicionalFields.timeInForce;
                int i11 = 5 / 0;
            } else {
                i3 = stockTradingOrderAdicionalFields.timeInForce;
            }
        } else {
            i3 = i;
        }
        if ((i2 & 16) != 0) {
            int i12 = ColorUtils + 97;
            ColorUtilsCompanion = i12 % 128;
            if (i12 % 2 == 0) {
                String str11 = stockTradingOrderAdicionalFields.expireDate;
                obj2.hashCode();
                throw null;
            }
            str9 = stockTradingOrderAdicionalFields.expireDate;
        } else {
            str9 = str4;
        }
        String str12 = (i2 & 32) != 0 ? stockTradingOrderAdicionalFields.uniqueId : str5;
        if ((i2 & 64) != 0) {
            z2 = stockTradingOrderAdicionalFields.isCustomerOrder;
            int i13 = ColorUtilsCompanion + 77;
            ColorUtils = i13 % 128;
            int i14 = i13 % 2;
        } else {
            z2 = z;
        }
        return stockTradingOrderAdicionalFields.copy(str6, str7, str8, i3, str9, str12, z2);
    }
}

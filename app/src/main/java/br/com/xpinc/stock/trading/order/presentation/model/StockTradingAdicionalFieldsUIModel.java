package br.com.xpinc.stock.trading.order.presentation.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\\\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0013J\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b\"\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b%\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b&\u0010\u000fR\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b\u000b\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingAdicionalFieldsUIModel;", "", "", "orderId", "origClOrderId", "module", "", "timeInForce", "expireDate", "uniqueId", "", "isCustomerOrder", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()I", "component5", "component6", "component7", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingAdicionalFieldsUIModel;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getOrderId", "getOrigClOrderId", "getModule", "I", "getTimeInForce", "getExpireDate", "getUniqueId", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingAdicionalFieldsUIModel {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String expireDate;
    private final boolean isCustomerOrder;
    private final String module;
    private final String orderId;
    private final String origClOrderId;
    private final int timeInForce;
    private final String uniqueId;

    public StockTradingAdicionalFieldsUIModel(String str, String str2, String str3, int i, String str4, String str5, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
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
        StringBuilder sb = new StringBuilder("StockTradingAdicionalFieldsUIModel(orderId=");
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
        int i3 = FlutterError + 93;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isCustomerOrder() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isCustomerOrder;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.orderId.hashCode();
        int iHashCode3 = this.origClOrderId.hashCode();
        String str = this.module;
        int iHashCode4 = 0;
        if (str == null) {
            int i2 = FlutterError + 117;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int i4 = this.timeInForce;
        String str2 = this.expireDate;
        int iHashCode5 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.uniqueId;
        if (str3 != null) {
            int i5 = FlutterError + 19;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            iHashCode4 = str3.hashCode();
            int i7 = ColorUtils + 63;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        }
        return (((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode) * 31) + i4) * 31) + iHashCode5) * 31) + iHashCode4) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isCustomerOrder);
    }

    public final String getUniqueId() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.uniqueId;
            int i4 = 36 / 0;
        } else {
            str = this.uniqueId;
        }
        int i5 = i3 + 49;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getTimeInForce() {
        int i;
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            i = this.timeInForce;
            int i5 = 90 / 0;
        } else {
            i = this.timeInForce;
        }
        int i6 = i3 + 81;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return i;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getOrigClOrderId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.origClOrderId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getOrderId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.orderId;
        int i5 = i2 + 5;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 51 / 0;
        }
        return str;
    }

    public final String getModule() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.module;
            int i4 = 62 / 0;
        } else {
            str = this.module;
        }
        int i5 = i3 + 103;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getExpireDate() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.expireDate;
        if (i3 != 0) {
            int i4 = 12 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 23;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 11;
            ColorUtils = i5 % 128;
            return i5 % 2 == 0;
        }
        if (!(other instanceof StockTradingAdicionalFieldsUIModel)) {
            int i6 = i2 + 37;
            ColorUtils = i6 % 128;
            return i6 % 2 != 0;
        }
        StockTradingAdicionalFieldsUIModel stockTradingAdicionalFieldsUIModel = (StockTradingAdicionalFieldsUIModel) other;
        if (!Intrinsics.areEqual(this.orderId, stockTradingAdicionalFieldsUIModel.orderId) || !Intrinsics.areEqual(this.origClOrderId, stockTradingAdicionalFieldsUIModel.origClOrderId) || !Intrinsics.areEqual(this.module, stockTradingAdicionalFieldsUIModel.module)) {
            return false;
        }
        if (this.timeInForce != stockTradingAdicionalFieldsUIModel.timeInForce) {
            int i7 = ColorUtils + 103;
            FlutterError = i7 % 128;
            return i7 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.expireDate, stockTradingAdicionalFieldsUIModel.expireDate)) {
            int i8 = FlutterError + 45;
            ColorUtils = i8 % 128;
            return i8 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.uniqueId, stockTradingAdicionalFieldsUIModel.uniqueId)) {
            return false;
        }
        if (this.isCustomerOrder == stockTradingAdicionalFieldsUIModel.isCustomerOrder) {
            return true;
        }
        int i9 = ColorUtils + 111;
        FlutterError = i9 % 128;
        if (i9 % 2 == 0) {
            int i10 = 86 / 0;
        }
        return false;
    }

    public final StockTradingAdicionalFieldsUIModel copy(String orderId, String origClOrderId, String module, int timeInForce, String expireDate, String uniqueId, boolean isCustomerOrder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(orderId, "");
        Intrinsics.checkNotNullParameter(origClOrderId, "");
        StockTradingAdicionalFieldsUIModel stockTradingAdicionalFieldsUIModel = new StockTradingAdicionalFieldsUIModel(orderId, origClOrderId, module, timeInForce, expireDate, uniqueId, isCustomerOrder);
        int i2 = FlutterError + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 87 / 0;
        }
        return stockTradingAdicionalFieldsUIModel;
    }

    public final boolean component7() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 111;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isCustomerOrder;
        int i5 = i2 + 69;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 27 / 0;
        }
        return z;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 99;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.uniqueId;
        int i4 = i2 + 19;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.expireDate;
        int i5 = i3 + 105;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 78 / 0;
        }
        return str;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.timeInForce;
        int i6 = i3 + 43;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 78 / 0;
        }
        return i5;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.module;
        int i5 = i3 + 107;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 111;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.origClOrderId;
        int i4 = i2 + 11;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 44 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 17;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.orderId;
        int i5 = i2 + 11;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ StockTradingAdicionalFieldsUIModel copy$default(StockTradingAdicionalFieldsUIModel stockTradingAdicionalFieldsUIModel, String str, String str2, String str3, int i, String str4, String str5, boolean z, int i2, Object obj) {
        String str6;
        String str7;
        int i3;
        String str8;
        boolean z2;
        int i4 = 2 % 2;
        int i5 = ColorUtils + 73;
        int i6 = i5 % 128;
        FlutterError = i6;
        int i7 = i5 % 2;
        String str9 = (i2 & 1) != 0 ? stockTradingAdicionalFieldsUIModel.orderId : str;
        if ((i2 & 2) != 0) {
            int i8 = i6 + 25;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            str6 = stockTradingAdicionalFieldsUIModel.origClOrderId;
        } else {
            str6 = str2;
        }
        if ((i2 & 4) != 0) {
            int i10 = i6 + 63;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
            str7 = stockTradingAdicionalFieldsUIModel.module;
        } else {
            str7 = str3;
        }
        if ((i2 & 8) != 0) {
            int i12 = ColorUtils + 5;
            FlutterError = i12 % 128;
            int i13 = i12 % 2;
            i3 = stockTradingAdicionalFieldsUIModel.timeInForce;
        } else {
            i3 = i;
        }
        String str10 = (i2 & 16) != 0 ? stockTradingAdicionalFieldsUIModel.expireDate : str4;
        if ((i2 & 32) != 0) {
            int i14 = FlutterError;
            int i15 = i14 + 107;
            ColorUtils = i15 % 128;
            int i16 = i15 % 2;
            str8 = stockTradingAdicionalFieldsUIModel.uniqueId;
            int i17 = i14 + 47;
            ColorUtils = i17 % 128;
            int i18 = i17 % 2;
        } else {
            str8 = str5;
        }
        if ((i2 & 64) != 0) {
            int i19 = FlutterError + 31;
            ColorUtils = i19 % 128;
            int i20 = i19 % 2;
            z2 = stockTradingAdicionalFieldsUIModel.isCustomerOrder;
        } else {
            z2 = z;
        }
        return stockTradingAdicionalFieldsUIModel.copy(str9, str6, str7, i3, str10, str8, z2);
    }
}

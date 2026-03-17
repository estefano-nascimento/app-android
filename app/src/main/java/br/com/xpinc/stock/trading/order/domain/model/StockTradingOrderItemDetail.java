package br.com.xpinc.stock.trading.order.domain.model;

import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u0005\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u0007\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItemDetail;", "", "", Constants.KEY, "", "isKeyBold", "value", "isValueBold", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "component4", "copy", "(Ljava/lang/String;ZLjava/lang/String;Z)Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItemDetail;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getKey", "Z", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderItemDetail {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final boolean isKeyBold;
    private final boolean isValueBold;
    private final String key;
    private final String value;

    public StockTradingOrderItemDetail(String str, boolean z, String str2, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.key = str;
        this.isKeyBold = z;
        this.value = str2;
        this.isValueBold = z2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.key;
        boolean z = this.isKeyBold;
        String str2 = this.value;
        boolean z2 = this.isValueBold;
        StringBuilder sb = new StringBuilder("StockTradingOrderItemDetail(key=");
        sb.append(str);
        sb.append(", isKeyBold=");
        sb.append(z);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", isValueBold=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isValueBold() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.isValueBold;
        int i5 = i3 + 69;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean isKeyBold() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.isKeyBold;
        int i5 = i3 + 37;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.key.hashCode();
        return i3 != 0 ? (((((iHashCode + PaymentManager.ERROR_MAKING_SHEET_FAILED) >> UByte$$ExternalSyntheticBackport0.m(this.isKeyBold)) / 43) >>> this.value.hashCode()) << 121) >>> UByte$$ExternalSyntheticBackport0.m(this.isValueBold) : (((((iHashCode * 31) + UByte$$ExternalSyntheticBackport0.m(this.isKeyBold)) * 31) + this.value.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isValueBold);
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 87;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getKey() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.key;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingOrderItemDetail)) {
            int i5 = i2 + 77;
            ColorUtils = i5 % 128;
            return i5 % 2 != 0;
        }
        StockTradingOrderItemDetail stockTradingOrderItemDetail = (StockTradingOrderItemDetail) other;
        if (!Intrinsics.areEqual(this.key, stockTradingOrderItemDetail.key)) {
            return false;
        }
        if (this.isKeyBold == stockTradingOrderItemDetail.isKeyBold) {
            if (Intrinsics.areEqual(this.value, stockTradingOrderItemDetail.value)) {
                return this.isValueBold == stockTradingOrderItemDetail.isValueBold;
            }
            int i6 = ColorUtilsCompanion + 59;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        int i8 = ColorUtilsCompanion + 1;
        int i9 = i8 % 128;
        ColorUtils = i9;
        int i10 = i8 % 2;
        int i11 = i9 + 45;
        ColorUtilsCompanion = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 22 / 0;
        }
        return false;
    }

    public final StockTradingOrderItemDetail copy(String key, boolean isKeyBold, String value, boolean isValueBold) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(key, "");
        Intrinsics.checkNotNullParameter(value, "");
        StockTradingOrderItemDetail stockTradingOrderItemDetail = new StockTradingOrderItemDetail(key, isKeyBold, value, isValueBold);
        int i2 = ColorUtilsCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderItemDetail;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isValueBold;
        if (i3 != 0) {
            int i4 = 75 / 0;
        }
        return z;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 83;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.value;
            int i4 = 1 / 0;
        } else {
            str = this.value;
        }
        int i5 = i2 + 1;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isKeyBold;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.key;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ StockTradingOrderItemDetail copy$default(StockTradingOrderItemDetail stockTradingOrderItemDetail, String str, boolean z, String str2, boolean z2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 3;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                str = stockTradingOrderItemDetail.key;
                int i4 = 44 / 0;
            } else {
                str = stockTradingOrderItemDetail.key;
            }
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 95;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                boolean z3 = stockTradingOrderItemDetail.isKeyBold;
                throw null;
            }
            z = stockTradingOrderItemDetail.isKeyBold;
        }
        if ((i & 4) != 0) {
            int i6 = ColorUtils + 31;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str2 = stockTradingOrderItemDetail.value;
        }
        if ((i & 8) != 0) {
            z2 = stockTradingOrderItemDetail.isValueBold;
        }
        return stockTradingOrderItemDetail.copy(str, z, str2, z2);
    }
}

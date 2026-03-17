package br.com.xpinc.stock.commonsui.booking.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/commonsui/booking/presentation/model/StockBookingUIModel;", "", "", "purchaseQuantity", "purchaseValue", "sellQuantity", "sellValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/commonsui/booking/presentation/model/StockBookingUIModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getPurchaseQuantity", "getPurchaseValue", "getSellQuantity", "getSellValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockBookingUIModel {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String purchaseQuantity;
    private final String purchaseValue;
    private final String sellQuantity;
    private final String sellValue;

    public StockBookingUIModel(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.purchaseQuantity = str;
        this.purchaseValue = str2;
        this.sellQuantity = str3;
        this.sellValue = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.purchaseQuantity;
        String str2 = this.purchaseValue;
        String str3 = this.sellQuantity;
        String str4 = this.sellValue;
        StringBuilder sb = new StringBuilder("StockBookingUIModel(purchaseQuantity=");
        sb.append(str);
        sb.append(", purchaseValue=");
        sb.append(str2);
        sb.append(", sellQuantity=");
        sb.append(str3);
        sb.append(", sellValue=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 35 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.purchaseQuantity.hashCode();
        return i3 == 0 ? ((((iHashCode % this.purchaseValue.hashCode()) >> 125) + this.sellQuantity.hashCode()) % 66) >>> this.sellValue.hashCode() : (((((iHashCode * 31) + this.purchaseValue.hashCode()) * 31) + this.sellQuantity.hashCode()) * 31) + this.sellValue.hashCode();
    }

    public final String getSellValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.sellValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSellQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.sellQuantity;
        if (i3 == 0) {
            int i4 = 92 / 0;
        }
        return str;
    }

    public final String getPurchaseValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 111;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.purchaseValue;
        int i5 = i2 + 95;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getPurchaseQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.purchaseQuantity;
        int i5 = i3 + 27;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 14 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockBookingUIModel)) {
            return false;
        }
        StockBookingUIModel stockBookingUIModel = (StockBookingUIModel) other;
        if (!Intrinsics.areEqual(this.purchaseQuantity, stockBookingUIModel.purchaseQuantity)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.purchaseValue, stockBookingUIModel.purchaseValue)) {
            int i2 = ColorUtilsCompanion + 73;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.sellQuantity, stockBookingUIModel.sellQuantity)) {
            return false;
        }
        if (Intrinsics.areEqual(this.sellValue, stockBookingUIModel.sellValue)) {
            return true;
        }
        int i4 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final StockBookingUIModel copy(String purchaseQuantity, String purchaseValue, String sellQuantity, String sellValue) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(purchaseQuantity, "");
        Intrinsics.checkNotNullParameter(purchaseValue, "");
        Intrinsics.checkNotNullParameter(sellQuantity, "");
        Intrinsics.checkNotNullParameter(sellValue, "");
        StockBookingUIModel stockBookingUIModel = new StockBookingUIModel(purchaseQuantity, purchaseValue, sellQuantity, sellValue);
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockBookingUIModel;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.sellValue;
        if (i3 != 0) {
            int i4 = 92 / 0;
        }
        return str;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.sellQuantity;
            int i4 = 93 / 0;
        } else {
            str = this.sellQuantity;
        }
        int i5 = i3 + 7;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 89;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.purchaseValue;
        int i5 = i2 + 77;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 45;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.purchaseQuantity;
        int i4 = i2 + 15;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 10 / 0;
        }
        return str;
    }

    public static /* synthetic */ StockBookingUIModel copy$default(StockBookingUIModel stockBookingUIModel, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 119;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            str = stockBookingUIModel.purchaseQuantity;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 1;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str2 = stockBookingUIModel.purchaseValue;
        }
        if ((i & 4) != 0) {
            str3 = stockBookingUIModel.sellQuantity;
        }
        if ((i & 8) != 0) {
            str4 = stockBookingUIModel.sellValue;
        }
        StockBookingUIModel stockBookingUIModelCopy = stockBookingUIModel.copy(str, str2, str3, str4);
        int i7 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return stockBookingUIModelCopy;
    }
}

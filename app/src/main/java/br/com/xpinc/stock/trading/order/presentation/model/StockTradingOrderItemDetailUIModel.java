package br.com.xpinc.stock.trading.order.presentation.model;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u0005\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u0007\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemDetailUIModel;", "", "", Constants.KEY, "", "isKeyBold", "value", "isValueBold", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "component4", "copy", "(Ljava/lang/String;ZLjava/lang/String;Z)Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemDetailUIModel;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getKey", "Z", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderItemDetailUIModel {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final boolean isKeyBold;
    private final boolean isValueBold;
    private final String key;
    private final String value;

    public StockTradingOrderItemDetailUIModel(String str, boolean z, String str2, boolean z2) {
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
        StringBuilder sb = new StringBuilder("StockTradingOrderItemDetailUIModel(key=");
        sb.append(str);
        sb.append(", isKeyBold=");
        sb.append(z);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", isValueBold=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 62 / 0;
        }
        return string;
    }

    public final boolean isValueBold() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isValueBold;
        if (i3 != 0) {
            int i4 = 65 / 0;
        }
        return z;
    }

    public final boolean isKeyBold() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.isKeyBold;
        int i5 = i3 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.key.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.isKeyBold)) * 31) + this.value.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isValueBold);
        int i4 = IsEnabledMessageCompanion + 85;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 74 / 0;
        }
        return str;
    }

    public final String getKey() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.key;
        int i5 = i3 + 99;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 23;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingOrderItemDetailUIModel)) {
            int i5 = i2 + 71;
            FlutterError = i5 % 128;
            return i5 % 2 != 0;
        }
        StockTradingOrderItemDetailUIModel stockTradingOrderItemDetailUIModel = (StockTradingOrderItemDetailUIModel) other;
        if (!Intrinsics.areEqual(this.key, stockTradingOrderItemDetailUIModel.key)) {
            int i6 = IsEnabledMessageCompanion + 65;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (this.isKeyBold != stockTradingOrderItemDetailUIModel.isKeyBold) {
            int i8 = FlutterError + 75;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.value, stockTradingOrderItemDetailUIModel.value)) {
            return this.isValueBold == stockTradingOrderItemDetailUIModel.isValueBold;
        }
        int i10 = IsEnabledMessageCompanion + 1;
        FlutterError = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final StockTradingOrderItemDetailUIModel copy(String key, boolean isKeyBold, String value, boolean isValueBold) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(key, "");
        Intrinsics.checkNotNullParameter(value, "");
        StockTradingOrderItemDetailUIModel stockTradingOrderItemDetailUIModel = new StockTradingOrderItemDetailUIModel(key, isKeyBold, value, isValueBold);
        int i2 = FlutterError + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 17 / 0;
        }
        return stockTradingOrderItemDetailUIModel;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 77;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isValueBold;
        int i5 = i2 + 73;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.value;
        }
        throw null;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isKeyBold;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.key;
        int i5 = i2 + 39;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 61 / 0;
        }
        return str;
    }

    public static /* synthetic */ StockTradingOrderItemDetailUIModel copy$default(StockTradingOrderItemDetailUIModel stockTradingOrderItemDetailUIModel, String str, boolean z, String str2, boolean z2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 109;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                String str3 = stockTradingOrderItemDetailUIModel.key;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = stockTradingOrderItemDetailUIModel.key;
        }
        if ((i & 2) != 0) {
            int i4 = FlutterError + 119;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            z = stockTradingOrderItemDetailUIModel.isKeyBold;
        }
        if ((i & 4) != 0) {
            int i6 = FlutterError + 65;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str2 = stockTradingOrderItemDetailUIModel.value;
        }
        if ((i & 8) != 0) {
            z2 = stockTradingOrderItemDetailUIModel.isValueBold;
        }
        return stockTradingOrderItemDetailUIModel.copy(str, z, str2, z2);
    }
}

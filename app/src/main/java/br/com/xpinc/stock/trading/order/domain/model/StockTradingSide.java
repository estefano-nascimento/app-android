package br.com.xpinc.stock.trading.order.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\tJ\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingSide;", "", "", "id", "", "description", "<init>", "(ILjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;)Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingSide;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getId", "Ljava/lang/String;", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingSide {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String description;
    private final int id;

    public StockTradingSide(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.id = i;
        this.description = str;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.id;
        String str = this.description;
        StringBuilder sb = new StringBuilder("StockTradingSide(id=");
        sb.append(i2);
        sb.append(", description=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 23;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.id;
        return i3 == 0 ? (i4 >> 70) << this.description.hashCode() : (i4 * 31) + this.description.hashCode();
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.id;
        int i6 = i3 + 119;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.description;
        int i4 = i3 + 91;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 57;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            int i5 = i2 + 59;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof StockTradingSide)) {
            int i7 = i2 + 75;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        StockTradingSide stockTradingSide = (StockTradingSide) other;
        if (this.id == stockTradingSide.id) {
            return Intrinsics.areEqual(this.description, stockTradingSide.description);
        }
        int i9 = i4 + 67;
        FlutterError = i9 % 128;
        return i9 % 2 == 0;
    }

    public final StockTradingSide copy(int id, String description) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(description, "");
        StockTradingSide stockTradingSide = new StockTradingSide(id, description);
        int i2 = IsEnabledMessage + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 22 / 0;
        }
        return stockTradingSide;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 97;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 113;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 34 / 0;
        }
        return str;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 125;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.id;
        int i6 = i2 + 117;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public static /* synthetic */ StockTradingSide copy$default(StockTradingSide stockTradingSide, int i, String str, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessage + 11;
        int i5 = i4 % 128;
        FlutterError = i5;
        if (i4 % 2 != 0 && (i2 & 1) != 0) {
            i = stockTradingSide.id;
            int i6 = i5 + 45;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i2 & 2) != 0) {
            int i8 = IsEnabledMessage + 47;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            str = stockTradingSide.description;
        }
        return stockTradingSide.copy(i, str);
    }
}

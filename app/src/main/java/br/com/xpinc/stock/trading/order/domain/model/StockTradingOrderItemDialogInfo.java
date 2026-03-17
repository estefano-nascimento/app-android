package br.com.xpinc.stock.trading.order.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\rJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItemDialogInfo;", "", "", "title", "description", "", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "copy", "(Ljava/lang/String;Ljava/lang/String;I)Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItemDialogInfo;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "I", "getType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderItemDialogInfo {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String description;
    private final String title;
    private final int type;

    public StockTradingOrderItemDialogInfo(String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.description = str2;
        this.type = i;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        int i2 = this.type;
        StringBuilder sb = new StringBuilder("StockTradingOrderItemDialogInfo(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", type=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 61;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.type;
        int i4 = IsEnabledMessageCompanion + 79;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.type;
        int i5 = i3 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 35;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.description;
        if (i3 != 0) {
            int i4 = 33 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 47;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof StockTradingOrderItemDialogInfo)) {
            return false;
        }
        StockTradingOrderItemDialogInfo stockTradingOrderItemDialogInfo = (StockTradingOrderItemDialogInfo) other;
        if (!Intrinsics.areEqual(this.title, stockTradingOrderItemDialogInfo.title)) {
            int i4 = FlutterError + 7;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!Intrinsics.areEqual(this.description, stockTradingOrderItemDialogInfo.description)) {
            return false;
        }
        if (this.type == stockTradingOrderItemDialogInfo.type) {
            return true;
        }
        int i5 = FlutterError + 33;
        IsEnabledMessageCompanion = i5 % 128;
        return i5 % 2 != 0;
    }

    public final StockTradingOrderItemDialogInfo copy(String title, String description, int type) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        StockTradingOrderItemDialogInfo stockTradingOrderItemDialogInfo = new StockTradingOrderItemDialogInfo(title, description, type);
        int i2 = IsEnabledMessageCompanion + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 99 / 0;
        }
        return stockTradingOrderItemDialogInfo;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.type;
        int i6 = i2 + 35;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.description;
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ StockTradingOrderItemDialogInfo copy$default(StockTradingOrderItemDialogInfo stockTradingOrderItemDialogInfo, String str, String str2, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            str = stockTradingOrderItemDialogInfo.title;
        }
        if ((i2 & 2) != 0) {
            int i4 = IsEnabledMessageCompanion;
            int i5 = i4 + 31;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                String str3 = stockTradingOrderItemDialogInfo.description;
                throw null;
            }
            String str4 = stockTradingOrderItemDialogInfo.description;
            int i6 = i4 + 111;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str2 = str4;
        }
        if ((i2 & 4) != 0) {
            int i8 = IsEnabledMessageCompanion + 111;
            FlutterError = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = stockTradingOrderItemDialogInfo.type;
                throw null;
            }
            i = stockTradingOrderItemDialogInfo.type;
        }
        StockTradingOrderItemDialogInfo stockTradingOrderItemDialogInfoCopy = stockTradingOrderItemDialogInfo.copy(str, str2, i);
        int i10 = IsEnabledMessageCompanion + 117;
        FlutterError = i10 % 128;
        int i11 = i10 % 2;
        return stockTradingOrderItemDialogInfoCopy;
    }
}

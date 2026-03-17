package br.com.xpinc.stock.trading.order.presentation.model;

import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\rJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemDialogInfoUIModel;", "", "", "title", "description", "", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "copy", "(Ljava/lang/String;Ljava/lang/String;I)Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemDialogInfoUIModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "I", "getType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderItemDialogInfoUIModel {
    public static int ColorUtils = 0;
    public static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String description;
    private final String title;
    private final int type;

    public StockTradingOrderItemDialogInfoUIModel(String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.description = str2;
        this.type = i;
    }

    public static int IsEnabledMessageCompanion() {
        int i = ColorUtilsCompanion;
        int i2 = i % 6978439;
        ColorUtilsCompanion = i + 1;
        if (i2 != 0) {
            return ColorUtils;
        }
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        ColorUtils = iElapsedRealtime;
        return iElapsedRealtime;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        int i2 = this.type;
        StringBuilder sb = new StringBuilder("StockTradingOrderItemDialogInfoUIModel(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", type=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessage + 107;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 36 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.type;
        int i4 = FlutterError + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final int getType() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 111;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.type;
        int i5 = i2 + 105;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.description;
            int i4 = 54 / 0;
        } else {
            str = this.description;
        }
        int i5 = i3 + 53;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingOrderItemDialogInfoUIModel)) {
            int i5 = i3 + 59;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        StockTradingOrderItemDialogInfoUIModel stockTradingOrderItemDialogInfoUIModel = (StockTradingOrderItemDialogInfoUIModel) other;
        if (!Intrinsics.areEqual(this.title, stockTradingOrderItemDialogInfoUIModel.title)) {
            return false;
        }
        if (Intrinsics.areEqual(this.description, stockTradingOrderItemDialogInfoUIModel.description)) {
            return this.type == stockTradingOrderItemDialogInfoUIModel.type;
        }
        int i7 = IsEnabledMessage + 51;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final StockTradingOrderItemDialogInfoUIModel copy(String title, String description, int type) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        StockTradingOrderItemDialogInfoUIModel stockTradingOrderItemDialogInfoUIModel = new StockTradingOrderItemDialogInfoUIModel(title, description, type);
        int i2 = FlutterError + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingOrderItemDialogInfoUIModel;
        }
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.type;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 17;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 53;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ StockTradingOrderItemDialogInfoUIModel copy$default(StockTradingOrderItemDialogInfoUIModel stockTradingOrderItemDialogInfoUIModel, String str, String str2, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i4 = FlutterError;
            int i5 = i4 + 65;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            String str3 = stockTradingOrderItemDialogInfoUIModel.title;
            int i7 = i4 + 23;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            str = str3;
        }
        if ((i2 & 2) != 0) {
            str2 = stockTradingOrderItemDialogInfoUIModel.description;
        }
        if ((i2 & 4) != 0) {
            i = stockTradingOrderItemDialogInfoUIModel.type;
        }
        return stockTradingOrderItemDialogInfoUIModel.copy(str, str2, i);
    }
}

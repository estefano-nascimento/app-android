package br.com.xpinc.stock.management.position.positiontab.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ@\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001dR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010!R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\"\u0010\u000b\"\u0004\b#\u0010\u001dR$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b$\u0010\r\"\u0004\b%\u0010!"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockFooterPosition;", "", "", "totalPL", "", "totalPLString", "totalPosition", "totalPositionString", "<init>", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)V", "component1", "()Ljava/lang/Double;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockFooterPosition;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/Double;", "getTotalPL", "setTotalPL", "(Ljava/lang/Double;)V", "Ljava/lang/String;", "getTotalPLString", "setTotalPLString", "(Ljava/lang/String;)V", "getTotalPosition", "setTotalPosition", "getTotalPositionString", "setTotalPositionString"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockFooterPosition {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private Double totalPL;
    private String totalPLString;
    private Double totalPosition;
    private String totalPositionString;

    public StockFooterPosition(Double d, String str, Double d2, String str2) {
        this.totalPL = d;
        this.totalPLString = str;
        this.totalPosition = d2;
        this.totalPositionString = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockFooterPosition(Double d, String str, Double d2, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        d = (i & 1) != 0 ? null : d;
        if ((i & 2) != 0) {
            int i2 = FlutterError + 31;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            str = null;
        }
        if ((i & 4) != 0) {
            int i4 = ColorUtilsCompanion + 3;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            d2 = null;
        }
        if ((i & 8) != 0) {
            int i5 = 2 % 2;
            str2 = null;
        }
        this(d, str, d2, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        Double d = this.totalPL;
        String str = this.totalPLString;
        Double d2 = this.totalPosition;
        String str2 = this.totalPositionString;
        StringBuilder sb = new StringBuilder("StockFooterPosition(totalPL=");
        sb.append(d);
        sb.append(", totalPLString=");
        sb.append(str);
        sb.append(", totalPosition=");
        sb.append(d2);
        sb.append(", totalPositionString=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setTotalPositionString(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.totalPositionString = str;
        if (i3 == 0) {
            int i4 = 39 / 0;
        }
    }

    public final void setTotalPosition(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.totalPosition = d;
        if (i3 == 0) {
            int i4 = 99 / 0;
        }
    }

    public final void setTotalPLString(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.totalPLString = str;
        int i5 = i3 + 117;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setTotalPL(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Object obj = null;
        this.totalPL = d;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        Double d = this.totalPL;
        if (d == null) {
            iHashCode = 0;
        } else {
            iHashCode = d.hashCode();
            int i2 = ColorUtilsCompanion + 65;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
        }
        String str = this.totalPLString;
        if (str == null) {
            int i4 = FlutterError + 115;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str.hashCode();
        }
        Double d2 = this.totalPosition;
        if (d2 == null) {
            iHashCode3 = 0;
        } else {
            iHashCode3 = d2.hashCode();
            int i6 = ColorUtilsCompanion + 71;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
        String str2 = this.totalPositionString;
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public final String getTotalPositionString() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.totalPositionString;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getTotalPosition() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.totalPosition;
        }
        throw null;
    }

    public final String getTotalPLString() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 55;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.totalPLString;
        int i5 = i2 + 35;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double getTotalPL() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.totalPL;
        int i5 = i3 + 7;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 49;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return true;
            }
            throw null;
        }
        if (!(other instanceof StockFooterPosition)) {
            int i3 = FlutterError + 3;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        StockFooterPosition stockFooterPosition = (StockFooterPosition) other;
        if (!Intrinsics.areEqual((Object) this.totalPL, (Object) stockFooterPosition.totalPL) || !Intrinsics.areEqual(this.totalPLString, stockFooterPosition.totalPLString)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.totalPosition, (Object) stockFooterPosition.totalPosition)) {
            int i5 = ColorUtilsCompanion + 55;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.totalPositionString, stockFooterPosition.totalPositionString)) {
            return true;
        }
        int i7 = ColorUtilsCompanion + 41;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final StockFooterPosition copy(Double totalPL, String totalPLString, Double totalPosition, String totalPositionString) {
        int i = 2 % 2;
        StockFooterPosition stockFooterPosition = new StockFooterPosition(totalPL, totalPLString, totalPosition, totalPositionString);
        int i2 = ColorUtilsCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockFooterPosition;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.totalPositionString;
        int i5 = i3 + 123;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.totalPosition;
        int i5 = i3 + 29;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 115;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.totalPLString;
        int i4 = i2 + 103;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final Double component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.totalPL;
        int i5 = i3 + 81;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public static /* synthetic */ StockFooterPosition copy$default(StockFooterPosition stockFooterPosition, Double d, String str, Double d2, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            d = stockFooterPosition.totalPL;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtilsCompanion + 69;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            str = stockFooterPosition.totalPLString;
        }
        if ((i & 4) != 0) {
            d2 = stockFooterPosition.totalPosition;
            int i5 = ColorUtilsCompanion + 85;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 8) != 0) {
            int i7 = ColorUtilsCompanion + 111;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                str2 = stockFooterPosition.totalPositionString;
                int i8 = 8 / 0;
            } else {
                str2 = stockFooterPosition.totalPositionString;
            }
        }
        return stockFooterPosition.copy(d, str, d2, str2);
    }

    public StockFooterPosition() {
        this(null, null, null, null, 15, null);
    }
}

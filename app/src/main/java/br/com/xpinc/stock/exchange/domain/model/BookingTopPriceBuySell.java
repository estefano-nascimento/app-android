package br.com.xpinc.stock.exchange.domain.model;

import com.dynatrace.android.agent.Global;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ<\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0004\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001e\u0010\u000b\"\u0004\b\u001f\u0010\u001dR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b\"\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/BookingTopPriceBuySell;", "", "", "buyPrice", "sellPrice", "", "buyPriceDouble", "sellPriceDouble", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Double;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)Lbr/com/xpinc/stock/exchange/domain/model/BookingTopPriceBuySell;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getBuyPrice", "setBuyPrice", "(Ljava/lang/String;)V", "getSellPrice", "setSellPrice", "Ljava/lang/Double;", "getBuyPriceDouble", "getSellPriceDouble"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BookingTopPriceBuySell {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private String buyPrice;
    private final Double buyPriceDouble;
    private String sellPrice;
    private final Double sellPriceDouble;

    public BookingTopPriceBuySell(String str, String str2, Double d, Double d2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.buyPrice = str;
        this.sellPrice = str2;
        this.buyPriceDouble = d;
        this.sellPriceDouble = d2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BookingTopPriceBuySell(String str, String str2, Double d, Double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = 2 % 2;
            str = Global.HYPHEN;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtilsCompanion + 1;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 59;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            str2 = Global.HYPHEN;
        }
        if ((i & 4) != 0) {
            int i9 = ColorUtilsCompanion + 91;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            d = null;
        }
        this(str, str2, d, (i & 8) != 0 ? null : d2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.buyPrice;
        String str2 = this.sellPrice;
        Double d = this.buyPriceDouble;
        Double d2 = this.sellPriceDouble;
        StringBuilder sb = new StringBuilder("BookingTopPriceBuySell(buyPrice=");
        sb.append(str);
        sb.append(", sellPrice=");
        sb.append(str2);
        sb.append(", buyPriceDouble=");
        sb.append(d);
        sb.append(", sellPriceDouble=");
        sb.append(d2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 53;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setSellPrice(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.sellPrice = str;
        int i4 = ColorUtils + 37;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setBuyPrice(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.buyPrice = str;
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtils + 117;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.buyPrice.hashCode();
        int iHashCode3 = this.sellPrice.hashCode();
        Double d = this.buyPriceDouble;
        if (d == null) {
            int i4 = ColorUtils + 35;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = d.hashCode();
        }
        Double d2 = this.sellPriceDouble;
        return (((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode) * 31) + (d2 != null ? d2.hashCode() : 0);
    }

    public final Double getSellPriceDouble() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 125;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.sellPriceDouble;
        int i5 = i2 + 97;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSellPrice() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.sellPrice;
        int i4 = i3 + 101;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final Double getBuyPriceDouble() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.buyPriceDouble;
        if (i3 != 0) {
            int i4 = 12 / 0;
        }
        return d;
    }

    public final String getBuyPrice() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.buyPrice;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 61;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof BookingTopPriceBuySell)) {
            int i7 = i3 + 39;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        BookingTopPriceBuySell bookingTopPriceBuySell = (BookingTopPriceBuySell) other;
        if (!Intrinsics.areEqual(this.buyPrice, bookingTopPriceBuySell.buyPrice)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.sellPrice, bookingTopPriceBuySell.sellPrice)) {
            int i9 = ColorUtilsCompanion + 55;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (Intrinsics.areEqual((Object) this.buyPriceDouble, (Object) bookingTopPriceBuySell.buyPriceDouble)) {
            return !(Intrinsics.areEqual((Object) this.sellPriceDouble, (Object) bookingTopPriceBuySell.sellPriceDouble) ^ true);
        }
        int i11 = ColorUtils + 115;
        ColorUtilsCompanion = i11 % 128;
        if (i11 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public final BookingTopPriceBuySell copy(String buyPrice, String sellPrice, Double buyPriceDouble, Double sellPriceDouble) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(buyPrice, "");
        Intrinsics.checkNotNullParameter(sellPrice, "");
        BookingTopPriceBuySell bookingTopPriceBuySell = new BookingTopPriceBuySell(buyPrice, sellPrice, buyPriceDouble, sellPriceDouble);
        int i2 = ColorUtilsCompanion + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 3 / 0;
        }
        return bookingTopPriceBuySell;
    }

    public final Double component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.sellPriceDouble;
        if (i3 != 0) {
            int i4 = 69 / 0;
        }
        return d;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.buyPriceDouble;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 53;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.sellPrice;
        int i5 = i2 + 57;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 105;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.buyPrice;
        int i5 = i2 + 23;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ BookingTopPriceBuySell copy$default(BookingTopPriceBuySell bookingTopPriceBuySell, String str, String str2, Double d, Double d2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = bookingTopPriceBuySell.buyPrice;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtils + 97;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            str2 = bookingTopPriceBuySell.sellPrice;
        }
        if ((i & 4) != 0) {
            int i5 = ColorUtils + 63;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            d = bookingTopPriceBuySell.buyPriceDouble;
        }
        if ((i & 8) != 0) {
            d2 = bookingTopPriceBuySell.sellPriceDouble;
        }
        BookingTopPriceBuySell bookingTopPriceBuySellCopy = bookingTopPriceBuySell.copy(str, str2, d, d2);
        int i7 = ColorUtilsCompanion + 79;
        ColorUtils = i7 % 128;
        if (i7 % 2 == 0) {
            return bookingTopPriceBuySellCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public BookingTopPriceBuySell() {
        this(null, null, null, null, 15, null);
    }
}

package br.com.xpinc.stock.exchange.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012JP\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\"\u0010\u0004\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\"R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b#\u0010\rR\"\u0010\u0006\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b$\u0010\r\"\u0004\b%\u0010\"R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b'\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b(\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/Booking;", "", "", "buyQuantity", "buyPrice", "sellQuantity", "sellPrice", "", "buyPriceDouble", "sellPriceDouble", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/lang/Double;", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)Lbr/com/xpinc/stock/exchange/domain/model/Booking;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getBuyQuantity", "getBuyPrice", "setBuyPrice", "(Ljava/lang/String;)V", "getSellQuantity", "getSellPrice", "setSellPrice", "Ljava/lang/Double;", "getBuyPriceDouble", "getSellPriceDouble"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Booking {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private String buyPrice;
    private final Double buyPriceDouble;
    private final String buyQuantity;
    private String sellPrice;
    private final Double sellPriceDouble;
    private final String sellQuantity;

    public Booking(String str, String str2, String str3, String str4, Double d, Double d2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.buyQuantity = str;
        this.buyPrice = str2;
        this.sellQuantity = str3;
        this.sellPrice = str4;
        this.buyPriceDouble = d;
        this.sellPriceDouble = d2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Booking(String str, String str2, String str3, String str4, Double d, Double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Double d3;
        Double d4;
        if ((i & 16) != 0) {
            int i2 = IsEnabledMessageCompanion + 17;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            d3 = null;
        } else {
            d3 = d;
        }
        if ((i & 32) != 0) {
            int i4 = IsEnabledMessageCompanion + 51;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
            int i5 = 2 % 2;
            d4 = null;
        } else {
            d4 = d2;
        }
        this(str, str2, str3, str4, d3, d4);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.buyQuantity;
        String str2 = this.buyPrice;
        String str3 = this.sellQuantity;
        String str4 = this.sellPrice;
        Double d = this.buyPriceDouble;
        Double d2 = this.sellPriceDouble;
        StringBuilder sb = new StringBuilder("Booking(buyQuantity=");
        sb.append(str);
        sb.append(", buyPrice=");
        sb.append(str2);
        sb.append(", sellQuantity=");
        sb.append(str3);
        sb.append(", sellPrice=");
        sb.append(str4);
        sb.append(", buyPriceDouble=");
        sb.append(d);
        sb.append(", sellPriceDouble=");
        sb.append(d2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setSellPrice(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.sellPrice = str;
        int i4 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setBuyPrice(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.buyPrice = str;
        int i4 = ColorUtilsCompanion + 87;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int iHashCode = 1;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.buyQuantity.hashCode();
        int iHashCode3 = this.buyPrice.hashCode();
        int iHashCode4 = this.sellQuantity.hashCode();
        int iHashCode5 = this.sellPrice.hashCode();
        Double d = this.buyPriceDouble;
        if (d == null) {
            int i4 = ColorUtilsCompanion + 79;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                iHashCode = 0;
            }
        } else {
            iHashCode = d.hashCode();
        }
        Double d2 = this.sellPriceDouble;
        return (((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode) * 31) + (d2 != null ? d2.hashCode() : 0);
    }

    public final String getSellQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 123;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.sellQuantity;
        int i4 = i2 + 125;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final Double getSellPriceDouble() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.sellPriceDouble;
        if (i3 != 0) {
            int i4 = 55 / 0;
        }
        return d;
    }

    public final String getSellPrice() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 33;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.sellPrice;
        int i5 = i2 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBuyQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.buyQuantity;
        int i5 = i2 + 33;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double getBuyPriceDouble() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.buyPriceDouble;
        int i5 = i3 + 91;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getBuyPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.buyPrice;
        int i5 = i3 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 95;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Booking)) {
            int i5 = i2 + 85;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        Booking booking = (Booking) other;
        if (!Intrinsics.areEqual(this.buyQuantity, booking.buyQuantity)) {
            return false;
        }
        if (Intrinsics.areEqual(this.buyPrice, booking.buyPrice)) {
            return Intrinsics.areEqual(this.sellQuantity, booking.sellQuantity) && !(Intrinsics.areEqual(this.sellPrice, booking.sellPrice) ^ true) && Intrinsics.areEqual((Object) this.buyPriceDouble, (Object) booking.buyPriceDouble) && Intrinsics.areEqual((Object) this.sellPriceDouble, (Object) booking.sellPriceDouble);
        }
        int i7 = ColorUtilsCompanion + 99;
        int i8 = i7 % 128;
        IsEnabledMessageCompanion = i8;
        int i9 = i7 % 2;
        int i10 = i8 + 115;
        ColorUtilsCompanion = i10 % 128;
        if (i10 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final Booking copy(String buyQuantity, String buyPrice, String sellQuantity, String sellPrice, Double buyPriceDouble, Double sellPriceDouble) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(buyQuantity, "");
        Intrinsics.checkNotNullParameter(buyPrice, "");
        Intrinsics.checkNotNullParameter(sellQuantity, "");
        Intrinsics.checkNotNullParameter(sellPrice, "");
        Booking booking = new Booking(buyQuantity, buyPrice, sellQuantity, sellPrice, buyPriceDouble, sellPriceDouble);
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return booking;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.sellPriceDouble;
        int i5 = i3 + 47;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.buyPriceDouble;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 63;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.sellPrice;
            int i4 = 12 / 0;
        } else {
            str = this.sellPrice;
        }
        int i5 = i2 + 79;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.sellQuantity;
        int i5 = i3 + 99;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.buyPrice;
        int i5 = i3 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 59;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.buyQuantity;
        int i5 = i2 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ Booking copy$default(Booking booking, String str, String str2, String str3, String str4, Double d, Double d2, int i, Object obj) {
        String str5;
        Double d3;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 93;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        String str6 = (i & 1) != 0 ? booking.buyQuantity : str;
        if ((i & 2) != 0) {
            int i6 = i3 + 39;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str5 = booking.buyPrice;
        } else {
            str5 = str2;
        }
        String str7 = (i & 4) != 0 ? booking.sellQuantity : str3;
        String str8 = (i & 8) != 0 ? booking.sellPrice : str4;
        if ((i & 16) != 0) {
            d3 = booking.buyPriceDouble;
            int i8 = IsEnabledMessageCompanion + 39;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
        } else {
            d3 = d;
        }
        return booking.copy(str6, str5, str7, str8, d3, (i & 32) != 0 ? booking.sellPriceDouble : d2);
    }
}

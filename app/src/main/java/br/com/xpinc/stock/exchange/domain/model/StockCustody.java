package br.com.xpinc.stock.exchange.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012JL\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b\"\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b%\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/StockCustody;", "", "", "account", "", "symbol", "market", "Lbr/com/xpinc/stock/exchange/domain/model/Custody;", "dayTradeCustody", "swingTradeCustody", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/exchange/domain/model/Custody;Lbr/com/xpinc/stock/exchange/domain/model/Custody;)V", "component1", "()Ljava/lang/Long;", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lbr/com/xpinc/stock/exchange/domain/model/Custody;", "component5", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/exchange/domain/model/Custody;Lbr/com/xpinc/stock/exchange/domain/model/Custody;)Lbr/com/xpinc/stock/exchange/domain/model/StockCustody;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/Long;", "getAccount", "Ljava/lang/String;", "getSymbol", "getMarket", "Lbr/com/xpinc/stock/exchange/domain/model/Custody;", "getDayTradeCustody", "getSwingTradeCustody"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockCustody {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Long account;
    private final Custody dayTradeCustody;
    private final String market;
    private final Custody swingTradeCustody;
    private final String symbol;

    public StockCustody(Long l, String str, String str2, Custody custody, Custody custody2) {
        this.account = l;
        this.symbol = str;
        this.market = str2;
        this.dayTradeCustody = custody;
        this.swingTradeCustody = custody2;
    }

    public final String toString() {
        int i = 2 % 2;
        Long l = this.account;
        String str = this.symbol;
        String str2 = this.market;
        Custody custody = this.dayTradeCustody;
        Custody custody2 = this.swingTradeCustody;
        StringBuilder sb = new StringBuilder("StockCustody(account=");
        sb.append(l);
        sb.append(", symbol=");
        sb.append(str);
        sb.append(", market=");
        sb.append(str2);
        sb.append(", dayTradeCustody=");
        sb.append(custody);
        sb.append(", swingTradeCustody=");
        sb.append(custody2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        Long l = this.account;
        if (l == null) {
            int i2 = IsEnabledMessage + 5;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = l.hashCode();
        }
        String str = this.symbol;
        if (str == null) {
            int i4 = ColorUtilsCompanion + 47;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str.hashCode();
            int i6 = IsEnabledMessage + 71;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        String str2 = this.market;
        int iHashCode4 = str2 == null ? 0 : str2.hashCode();
        Custody custody = this.dayTradeCustody;
        if (custody == null) {
            int i8 = ColorUtilsCompanion + 121;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = custody.hashCode();
        }
        Custody custody2 = this.swingTradeCustody;
        return (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode4) * 31) + iHashCode3) * 31) + (custody2 != null ? custody2.hashCode() : 0);
    }

    public final String getSymbol() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.symbol;
        }
        throw null;
    }

    public final Custody getSwingTradeCustody() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.swingTradeCustody;
        }
        throw null;
    }

    public final String getMarket() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.market;
        if (i3 == 0) {
            int i4 = 55 / 0;
        }
        return str;
    }

    public final Custody getDayTradeCustody() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Custody custody = this.dayTradeCustody;
        int i5 = i3 + 37;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return custody;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Long getAccount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 115;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Long l = this.account;
        int i4 = i2 + 19;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return l;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 25;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof StockCustody)) {
            return false;
        }
        StockCustody stockCustody = (StockCustody) other;
        if (!Intrinsics.areEqual(this.account, stockCustody.account)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.symbol, stockCustody.symbol)) {
            int i4 = ColorUtilsCompanion + 107;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.market, stockCustody.market)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.dayTradeCustody, stockCustody.dayTradeCustody)) {
            int i6 = ColorUtilsCompanion + 59;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.swingTradeCustody, stockCustody.swingTradeCustody)) {
            return false;
        }
        int i8 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockCustody copy(Long account, String symbol, String market, Custody dayTradeCustody, Custody swingTradeCustody) {
        int i = 2 % 2;
        StockCustody stockCustody = new StockCustody(account, symbol, market, dayTradeCustody, swingTradeCustody);
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 99 / 0;
        }
        return stockCustody;
    }

    public final Custody component5() {
        Custody custody;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 99;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            custody = this.swingTradeCustody;
            int i4 = 45 / 0;
        } else {
            custody = this.swingTradeCustody;
        }
        int i5 = i2 + 57;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return custody;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Custody component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 85;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Custody custody = this.dayTradeCustody;
        int i5 = i2 + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return custody;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 29;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.market;
        int i4 = i2 + 73;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.symbol;
            int i4 = 21 / 0;
        } else {
            str = this.symbol;
        }
        int i5 = i3 + 21;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Long component1() {
        Long l;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 119;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            l = this.account;
            int i4 = 70 / 0;
        } else {
            l = this.account;
        }
        int i5 = i2 + 85;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return l;
        }
        throw null;
    }

    public static /* synthetic */ StockCustody copy$default(StockCustody stockCustody, Long l, String str, String str2, Custody custody, Custody custody2, int i, Object obj) {
        String str3;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 11;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            l = stockCustody.account;
        }
        Long l2 = l;
        if ((i & 2) != 0) {
            int i5 = i3 + 105;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                String str4 = stockCustody.symbol;
                throw null;
            }
            str = stockCustody.symbol;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            int i6 = IsEnabledMessage + 71;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                str3 = stockCustody.market;
                int i7 = 62 / 0;
            } else {
                str3 = stockCustody.market;
            }
            str2 = str3;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            custody = stockCustody.dayTradeCustody;
            int i8 = IsEnabledMessage + 63;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
        }
        Custody custody3 = custody;
        if ((i & 16) != 0) {
            custody2 = stockCustody.swingTradeCustody;
        }
        return stockCustody.copy(l2, str5, str6, custody3, custody2);
    }
}

package br.com.xpinc.stock.trading.termtrading.domain.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJL\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b\"\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b#\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b$\u0010\u000fR\u001a\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b%\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/domain/model/StockTradingTermTrade;", "", "", "funderConditionId", "", "dueDate", FirebaseAnalytics.Param.TAX, FirebaseAnalytics.Param.PRICE, "volume", "volumeCurrency", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/termtrading/domain/model/StockTradingTermTrade;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "J", "getFunderConditionId", "Ljava/lang/String;", "getDueDate", "getTax", "getPrice", "getVolume", "getVolumeCurrency"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingTermTrade {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String dueDate;
    private final long funderConditionId;
    private final String price;
    private final String tax;
    private final String volume;
    private final String volumeCurrency;

    public StockTradingTermTrade(long j, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.funderConditionId = j;
        this.dueDate = str;
        this.tax = str2;
        this.price = str3;
        this.volume = str4;
        this.volumeCurrency = str5;
    }

    public final String toString() {
        int i = 2 % 2;
        long j = this.funderConditionId;
        String str = this.dueDate;
        String str2 = this.tax;
        String str3 = this.price;
        String str4 = this.volume;
        String str5 = this.volumeCurrency;
        StringBuilder sb = new StringBuilder("StockTradingTermTrade(funderConditionId=");
        sb.append(j);
        sb.append(", dueDate=");
        sb.append(str);
        sb.append(", tax=");
        sb.append(str2);
        sb.append(", price=");
        sb.append(str3);
        sb.append(", volume=");
        sb.append(str4);
        sb.append(", volumeCurrency=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 9 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((((((((UByte$$ExternalSyntheticBackport0.m(this.funderConditionId) * 31) + this.dueDate.hashCode()) * 31) + this.tax.hashCode()) * 31) + this.price.hashCode()) * 31) + this.volume.hashCode()) * 31) + this.volumeCurrency.hashCode();
        int i4 = FlutterError + 119;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 26 / 0;
        }
        return iM;
    }

    public final String getVolumeCurrency() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.volumeCurrency;
        int i5 = i3 + 23;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getVolume() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 7;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.volume;
        int i4 = i2 + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 49 / 0;
        }
        return str;
    }

    public final String getTax() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.tax;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getPrice() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.price;
        if (i3 == 0) {
            int i4 = 3 / 0;
        }
        return str;
    }

    public final long getFunderConditionId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        long j = this.funderConditionId;
        int i5 = i3 + 55;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 24 / 0;
        }
        return j;
    }

    public final String getDueDate() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 59;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.dueDate;
        int i5 = i2 + 37;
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
        if (this == other) {
            int i2 = FlutterError + 9;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof StockTradingTermTrade)) {
            return false;
        }
        StockTradingTermTrade stockTradingTermTrade = (StockTradingTermTrade) other;
        if (this.funderConditionId != stockTradingTermTrade.funderConditionId) {
            return false;
        }
        if (!Intrinsics.areEqual(this.dueDate, stockTradingTermTrade.dueDate)) {
            int i4 = ColorUtils + 75;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.tax, stockTradingTermTrade.tax)) {
            return false;
        }
        if (Intrinsics.areEqual(this.price, stockTradingTermTrade.price)) {
            return Intrinsics.areEqual(this.volume, stockTradingTermTrade.volume) && Intrinsics.areEqual(this.volumeCurrency, stockTradingTermTrade.volumeCurrency);
        }
        int i6 = FlutterError + 39;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final StockTradingTermTrade copy(long funderConditionId, String dueDate, String tax, String price, String volume, String volumeCurrency) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dueDate, "");
        Intrinsics.checkNotNullParameter(tax, "");
        Intrinsics.checkNotNullParameter(price, "");
        Intrinsics.checkNotNullParameter(volume, "");
        Intrinsics.checkNotNullParameter(volumeCurrency, "");
        StockTradingTermTrade stockTradingTermTrade = new StockTradingTermTrade(funderConditionId, dueDate, tax, price, volume, volumeCurrency);
        int i2 = FlutterError + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingTermTrade;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.volumeCurrency;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.volume;
        int i5 = i3 + 61;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 103;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.price;
        int i5 = i2 + 65;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 49 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 73;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.tax;
        int i5 = i2 + 11;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.dueDate;
        int i4 = i3 + 61;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final long component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 27;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        long j = this.funderConditionId;
        int i5 = i2 + 67;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public static /* synthetic */ StockTradingTermTrade copy$default(StockTradingTermTrade stockTradingTermTrade, long j, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 101;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                long j2 = stockTradingTermTrade.funderConditionId;
                obj2.hashCode();
                throw null;
            }
            j = stockTradingTermTrade.funderConditionId;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            str = stockTradingTermTrade.dueDate;
        }
        String str6 = str;
        if ((i & 4) != 0) {
            str2 = stockTradingTermTrade.tax;
        }
        String str7 = str2;
        if ((i & 8) != 0) {
            str3 = stockTradingTermTrade.price;
        }
        String str8 = str3;
        if ((i & 16) != 0) {
            str4 = stockTradingTermTrade.volume;
            int i4 = FlutterError + 83;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        String str9 = str4;
        if ((i & 32) != 0) {
            int i6 = FlutterError + 93;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                String str10 = stockTradingTermTrade.volumeCurrency;
                throw null;
            }
            str5 = stockTradingTermTrade.volumeCurrency;
        }
        return stockTradingTermTrade.copy(j3, str6, str7, str8, str9, str5);
    }
}

package br.com.xpinc.stock.trading.trade.domain.model;

import android.content.Context;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/trading/trade/domain/model/StockTrade;", "", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "quote", "", "potential", "targetPrice", "recommendation", "<init>", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/trade/domain/model/StockTrade;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "getQuote", "Ljava/lang/String;", "getPotential", "getTargetPrice", "getRecommendation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTrade {
    public static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    public static int IsEnabledMessageCompanion;
    private final String potential;
    private final Quote quote;
    private final String recommendation;
    private final String targetPrice;

    public StockTrade(Quote quote, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(quote, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.quote = quote;
        this.potential = str;
        this.targetPrice = str2;
        this.recommendation = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockTrade(Quote quote, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = 2 % 2;
            str = "";
        }
        if ((i & 4) != 0) {
            int i3 = FlutterError + 121;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 4 / 2;
            } else {
                int i5 = 2 % 2;
            }
            str2 = "";
        }
        if ((i & 8) != 0) {
            int i6 = IsEnabledMessage + 25;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str3 = "";
        }
        this(quote, str, str2, str3);
    }

    public static int ColorUtils() {
        int i = IsEnabledMessageCompanion;
        int i2 = i % 6724130;
        IsEnabledMessageCompanion = i + 1;
        if (i2 != 0) {
            return ColorUtilsCompanion;
        }
        int i3 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().mnc;
        ColorUtilsCompanion = i3;
        return i3;
    }

    public final String toString() {
        int i = 2 % 2;
        Quote quote = this.quote;
        String str = this.potential;
        String str2 = this.targetPrice;
        String str3 = this.recommendation;
        StringBuilder sb = new StringBuilder("StockTrade(quote=");
        sb.append(quote);
        sb.append(", potential=");
        sb.append(str);
        sb.append(", targetPrice=");
        sb.append(str2);
        sb.append(", recommendation=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 98 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.quote.hashCode() * 31) + this.potential.hashCode()) * 31) + this.targetPrice.hashCode()) * 31) + this.recommendation.hashCode();
        int i4 = IsEnabledMessage + 87;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTargetPrice() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 67;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.targetPrice;
        int i5 = i2 + 87;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getRecommendation() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.recommendation;
        if (i3 != 0) {
            int i4 = 18 / 0;
        }
        return str;
    }

    public final Quote getQuote() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Quote quote = this.quote;
        int i5 = i3 + 25;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return quote;
    }

    public final String getPotential() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 109;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.potential;
        int i5 = i2 + 9;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTrade)) {
            int i2 = FlutterError + 5;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        StockTrade stockTrade = (StockTrade) other;
        if (!Intrinsics.areEqual(this.quote, stockTrade.quote)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.potential, stockTrade.potential)) {
            int i4 = FlutterError + 75;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.targetPrice, stockTrade.targetPrice)) {
            int i6 = IsEnabledMessage + 19;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.recommendation, stockTrade.recommendation)) {
            return true;
        }
        int i8 = FlutterError + 41;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final StockTrade copy(Quote quote, String potential, String targetPrice, String recommendation) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(quote, "");
        Intrinsics.checkNotNullParameter(potential, "");
        Intrinsics.checkNotNullParameter(targetPrice, "");
        Intrinsics.checkNotNullParameter(recommendation, "");
        StockTrade stockTrade = new StockTrade(quote, potential, targetPrice, recommendation);
        int i2 = FlutterError + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTrade;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 63;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.recommendation;
        int i5 = i2 + 49;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 31;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.targetPrice;
        int i4 = i2 + 123;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 55 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.potential;
        int i4 = i3 + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Quote component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Quote quote = this.quote;
        int i5 = i3 + 53;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return quote;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ StockTrade copy$default(StockTrade stockTrade, Quote quote, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 61;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                quote = stockTrade.quote;
                int i4 = 34 / 0;
            } else {
                quote = stockTrade.quote;
            }
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 51;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str = stockTrade.potential;
        }
        if ((i & 4) != 0) {
            int i7 = FlutterError + 113;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            str2 = stockTrade.targetPrice;
        }
        if ((i & 8) != 0) {
            str3 = stockTrade.recommendation;
        }
        return stockTrade.copy(quote, str, str2, str3);
    }
}

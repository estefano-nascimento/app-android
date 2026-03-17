package br.com.xpinc.stock.analysis.watchlistdetail.domain.model;

import br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightContent;
import br.com.xpinc.stock.exchange.domain.model.Booking;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0016J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJb\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b&\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0012\"\u0004\b)\u0010*R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b.\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b/\u0010\u0016R\u001a\u0010\t\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b0\u0010\u0016R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u00101\u001a\u0004\b2\u0010\u001a\"\u0004\b3\u00104R*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u00105\u001a\u0004\b6\u0010\u001c\"\u0004\b7\u00108"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/model/WatchlistDetail;", "", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "quote", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightContent;", "insight", "", "potential", "targetPrice", "recommendation", "Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/model/WatchlistDetailGraphTime;", "watchlistDetailGraphTime", "", "Lbr/com/xpinc/stock/exchange/domain/model/Booking;", "bookings", "<init>", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightContent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/model/WatchlistDetailGraphTime;Ljava/util/List;)V", "component1", "()Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "component2", "()Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightContent;", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "()Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/model/WatchlistDetailGraphTime;", "component7", "()Ljava/util/List;", "copy", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightContent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/model/WatchlistDetailGraphTime;Ljava/util/List;)Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/model/WatchlistDetail;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "getQuote", "setQuote", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;)V", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightContent;", "getInsight", "Ljava/lang/String;", "getPotential", "getTargetPrice", "getRecommendation", "Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/model/WatchlistDetailGraphTime;", "getWatchlistDetailGraphTime", "setWatchlistDetailGraphTime", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/model/WatchlistDetailGraphTime;)V", "Ljava/util/List;", "getBookings", "setBookings", "(Ljava/util/List;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WatchlistDetail {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private List<Booking> bookings;
    private final InsightContent insight;
    private final String potential;
    private Quote quote;
    private final String recommendation;
    private final String targetPrice;
    private WatchlistDetailGraphTime watchlistDetailGraphTime;

    public WatchlistDetail(Quote quote, InsightContent insightContent, String str, String str2, String str3, WatchlistDetailGraphTime watchlistDetailGraphTime, List<Booking> list) {
        Intrinsics.checkNotNullParameter(quote, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.quote = quote;
        this.insight = insightContent;
        this.potential = str;
        this.targetPrice = str2;
        this.recommendation = str3;
        this.watchlistDetailGraphTime = watchlistDetailGraphTime;
        this.bookings = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WatchlistDetail(Quote quote, InsightContent insightContent, String str, String str2, String str3, WatchlistDetailGraphTime watchlistDetailGraphTime, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        InsightContent insightContent2;
        String str4;
        String str5;
        WatchlistDetailGraphTime watchlistDetailGraphTime2;
        if ((i & 2) != 0) {
            int i2 = ColorUtils + 97;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                list.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            insightContent2 = null;
        } else {
            insightContent2 = insightContent;
        }
        String str6 = "";
        if ((i & 4) != 0) {
            int i4 = ColorUtils;
            int i5 = i4 + 11;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
            int i6 = i4 + 119;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 % 2;
            }
            str4 = "";
        } else {
            str4 = str;
        }
        if ((i & 8) != 0) {
            int i8 = FlutterError + 107;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 61 / 0;
            }
            str5 = "";
        } else {
            str5 = str2;
        }
        if ((i & 16) != 0) {
            int i10 = 2 % 2;
        } else {
            str6 = str3;
        }
        if ((i & 32) != 0) {
            int i11 = ColorUtils + 109;
            FlutterError = i11 % 128;
            int i12 = i11 % 2;
            int i13 = 2 % 2;
            watchlistDetailGraphTime2 = null;
        } else {
            watchlistDetailGraphTime2 = watchlistDetailGraphTime;
        }
        this(quote, insightContent2, str4, str5, str6, watchlistDetailGraphTime2, (i & 64) == 0 ? list : null);
    }

    public final String toString() {
        int i = 2 % 2;
        Quote quote = this.quote;
        InsightContent insightContent = this.insight;
        String str = this.potential;
        String str2 = this.targetPrice;
        String str3 = this.recommendation;
        WatchlistDetailGraphTime watchlistDetailGraphTime = this.watchlistDetailGraphTime;
        List<Booking> list = this.bookings;
        StringBuilder sb = new StringBuilder("WatchlistDetail(quote=");
        sb.append(quote);
        sb.append(", insight=");
        sb.append(insightContent);
        sb.append(", potential=");
        sb.append(str);
        sb.append(", targetPrice=");
        sb.append(str2);
        sb.append(", recommendation=");
        sb.append(str3);
        sb.append(", watchlistDetailGraphTime=");
        sb.append(watchlistDetailGraphTime);
        sb.append(", bookings=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 35 / 0;
        }
        return string;
    }

    public final void setWatchlistDetailGraphTime(WatchlistDetailGraphTime watchlistDetailGraphTime) {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.watchlistDetailGraphTime = watchlistDetailGraphTime;
        int i5 = i3 + 117;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setQuote(Quote quote) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(quote, "");
        this.quote = quote;
        int i4 = ColorUtils + 35;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setBookings(List<Booking> list) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.bookings = list;
        if (i3 == 0) {
            throw null;
        }
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iHashCode3 = this.quote.hashCode();
        InsightContent insightContent = this.insight;
        int iHashCode4 = 0;
        if (insightContent == null) {
            int i2 = FlutterError + 111;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = insightContent.hashCode();
        }
        int iHashCode5 = this.potential.hashCode();
        int iHashCode6 = this.targetPrice.hashCode();
        int iHashCode7 = this.recommendation.hashCode();
        WatchlistDetailGraphTime watchlistDetailGraphTime = this.watchlistDetailGraphTime;
        if (watchlistDetailGraphTime == null) {
            int i4 = FlutterError + 23;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = watchlistDetailGraphTime.hashCode();
            int i6 = ColorUtils + 105;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
        List<Booking> list = this.bookings;
        if (list != null) {
            int i8 = ColorUtils + 37;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            iHashCode4 = list.hashCode();
        }
        return (((((((((((iHashCode3 * 31) + iHashCode) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode2) * 31) + iHashCode4;
    }

    public final WatchlistDetailGraphTime getWatchlistDetailGraphTime() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        WatchlistDetailGraphTime watchlistDetailGraphTime = this.watchlistDetailGraphTime;
        int i5 = i3 + 119;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return watchlistDetailGraphTime;
    }

    public final String getTargetPrice() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.targetPrice;
        int i5 = i3 + 115;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getRecommendation() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.recommendation;
        int i4 = i3 + 97;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Quote getQuote() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Quote quote = this.quote;
        int i5 = i3 + 119;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return quote;
    }

    public final String getPotential() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.potential;
        }
        throw null;
    }

    public final InsightContent getInsight() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 67;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        InsightContent insightContent = this.insight;
        int i5 = i2 + 55;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return insightContent;
        }
        throw null;
    }

    public final List<Booking> getBookings() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<Booking> list = this.bookings;
        int i5 = i3 + 63;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 83;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof WatchlistDetail)) {
            int i4 = ColorUtils + 75;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        WatchlistDetail watchlistDetail = (WatchlistDetail) other;
        if (!Intrinsics.areEqual(this.quote, watchlistDetail.quote)) {
            int i6 = FlutterError + 63;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.insight, watchlistDetail.insight) || !Intrinsics.areEqual(this.potential, watchlistDetail.potential)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.targetPrice, watchlistDetail.targetPrice)) {
            int i8 = ColorUtils + 119;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.recommendation, watchlistDetail.recommendation)) {
            return false;
        }
        if (Intrinsics.areEqual(this.watchlistDetailGraphTime, watchlistDetail.watchlistDetailGraphTime)) {
            return Intrinsics.areEqual(this.bookings, watchlistDetail.bookings);
        }
        int i10 = ColorUtils + 69;
        FlutterError = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final WatchlistDetail copy(Quote quote, InsightContent insight, String potential, String targetPrice, String recommendation, WatchlistDetailGraphTime watchlistDetailGraphTime, List<Booking> bookings) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(quote, "");
        Intrinsics.checkNotNullParameter(potential, "");
        Intrinsics.checkNotNullParameter(targetPrice, "");
        Intrinsics.checkNotNullParameter(recommendation, "");
        WatchlistDetail watchlistDetail = new WatchlistDetail(quote, insight, potential, targetPrice, recommendation, watchlistDetailGraphTime, bookings);
        int i2 = ColorUtils + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return watchlistDetail;
    }

    public final List<Booking> component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bookings;
        }
        int i3 = 2 / 0;
        return this.bookings;
    }

    public final WatchlistDetailGraphTime component6() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 67;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        WatchlistDetailGraphTime watchlistDetailGraphTime = this.watchlistDetailGraphTime;
        int i5 = i2 + 43;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return watchlistDetailGraphTime;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.recommendation;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 125;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.targetPrice;
        int i4 = i2 + 9;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 99;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.potential;
        int i5 = i2 + 113;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final InsightContent component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 101;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        InsightContent insightContent = this.insight;
        int i5 = i2 + 107;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return insightContent;
    }

    public final Quote component1() {
        Quote quote;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 119;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            quote = this.quote;
            int i4 = 60 / 0;
        } else {
            quote = this.quote;
        }
        int i5 = i2 + 51;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return quote;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WatchlistDetail copy$default(WatchlistDetail watchlistDetail, Quote quote, InsightContent insightContent, String str, String str2, String str3, WatchlistDetailGraphTime watchlistDetailGraphTime, List list, int i, Object obj) {
        String str4;
        List list2;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 75;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        Quote quote2 = (i & 1) != 0 ? watchlistDetail.quote : quote;
        InsightContent insightContent2 = (i & 2) != 0 ? watchlistDetail.insight : insightContent;
        if ((i & 4) != 0) {
            int i6 = i4 + 43;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str4 = watchlistDetail.potential;
        } else {
            str4 = str;
        }
        String str5 = (i & 8) != 0 ? watchlistDetail.targetPrice : str2;
        String str6 = (i & 16) != 0 ? watchlistDetail.recommendation : str3;
        WatchlistDetailGraphTime watchlistDetailGraphTime2 = (i & 32) != 0 ? watchlistDetail.watchlistDetailGraphTime : watchlistDetailGraphTime;
        if ((i & 64) != 0) {
            list2 = watchlistDetail.bookings;
            int i8 = i4 + 79;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
        } else {
            list2 = list;
        }
        return watchlistDetail.copy(quote2, insightContent2, str4, str5, str6, watchlistDetailGraphTime2, list2);
    }
}

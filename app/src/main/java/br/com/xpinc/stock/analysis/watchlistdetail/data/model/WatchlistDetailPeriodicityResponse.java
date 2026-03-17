package br.com.xpinc.stock.analysis.watchlistdetail.data.model;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/WatchlistDetailPeriodicityResponse;", "", "", "title", "", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/WatchlistDetailPeriodicityIntervalResponse;", "intervals", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/WatchlistDetailPeriodicityResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getIntervals"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WatchlistDetailPeriodicityResponse {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final List<WatchlistDetailPeriodicityIntervalResponse> intervals;
    private final String title;

    public WatchlistDetailPeriodicityResponse(@Json(name = "title") String str, @Json(name = "intervals") List<WatchlistDetailPeriodicityIntervalResponse> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.intervals = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        List<WatchlistDetailPeriodicityIntervalResponse> list = this.intervals;
        StringBuilder sb = new StringBuilder("WatchlistDetailPeriodicityResponse(title=");
        sb.append(str);
        sb.append(", intervals=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.title.hashCode() * 31) + this.intervals.hashCode();
        int i4 = ColorUtilsCompanion + 51;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 81;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<WatchlistDetailPeriodicityIntervalResponse> getIntervals() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 25;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<WatchlistDetailPeriodicityIntervalResponse> list = this.intervals;
        int i4 = i2 + 91;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 17;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof WatchlistDetailPeriodicityResponse)) {
            int i4 = IsEnabledMessage + 103;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return false;
            }
            throw null;
        }
        WatchlistDetailPeriodicityResponse watchlistDetailPeriodicityResponse = (WatchlistDetailPeriodicityResponse) other;
        if (Intrinsics.areEqual(this.title, watchlistDetailPeriodicityResponse.title)) {
            return Intrinsics.areEqual(this.intervals, watchlistDetailPeriodicityResponse.intervals);
        }
        int i5 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final WatchlistDetailPeriodicityResponse copy(@Json(name = "title") String title, @Json(name = "intervals") List<WatchlistDetailPeriodicityIntervalResponse> intervals) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(intervals, "");
        WatchlistDetailPeriodicityResponse watchlistDetailPeriodicityResponse = new WatchlistDetailPeriodicityResponse(title, intervals);
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return watchlistDetailPeriodicityResponse;
    }

    public final List<WatchlistDetailPeriodicityIntervalResponse> component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<WatchlistDetailPeriodicityIntervalResponse> list = this.intervals;
        int i5 = i3 + 85;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 16 / 0;
        }
        return list;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 117;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.title;
            int i4 = 19 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 125;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WatchlistDetailPeriodicityResponse copy$default(WatchlistDetailPeriodicityResponse watchlistDetailPeriodicityResponse, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 11;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            str = watchlistDetailPeriodicityResponse.title;
            int i6 = i4 + 125;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 2) != 0) {
            list = watchlistDetailPeriodicityResponse.intervals;
        }
        return watchlistDetailPeriodicityResponse.copy(str, list);
    }
}

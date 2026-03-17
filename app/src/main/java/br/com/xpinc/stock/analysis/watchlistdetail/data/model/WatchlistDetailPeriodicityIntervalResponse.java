package br.com.xpinc.stock.analysis.watchlistdetail.data.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001d\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\b\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/WatchlistDetailPeriodicityIntervalResponse;", "", "", "title", "", "periodicity", FirebaseAnalytics.Param.QUANTITY, "", "isDefault", "<init>", "(Ljava/lang/String;IIZ)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "()Z", "copy", "(Ljava/lang/String;IIZ)Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/WatchlistDetailPeriodicityIntervalResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getTitle", "I", "getPeriodicity", "getQuantity", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WatchlistDetailPeriodicityIntervalResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final boolean isDefault;
    private final int periodicity;
    private final int quantity;
    private final String title;

    public WatchlistDetailPeriodicityIntervalResponse(@Json(name = "title") String str, @Json(name = "periodicity") int i, @Json(name = FirebaseAnalytics.Param.QUANTITY) int i2, @Json(name = "isDefault") boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        this.periodicity = i;
        this.quantity = i2;
        this.isDefault = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        int i2 = this.periodicity;
        int i3 = this.quantity;
        boolean z = this.isDefault;
        StringBuilder sb = new StringBuilder("WatchlistDetailPeriodicityIntervalResponse(title=");
        sb.append(str);
        sb.append(", periodicity=");
        sb.append(i2);
        sb.append(", quantity=");
        sb.append(i3);
        sb.append(", isDefault=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i4 = FlutterError + 67;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final boolean isDefault() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 105;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isDefault;
        int i5 = i2 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.title.hashCode() * 31) + this.periodicity) * 31) + this.quantity) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isDefault);
        int i4 = FlutterError + 103;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 33;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getQuantity() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.quantity;
        if (i3 == 0) {
            int i5 = 97 / 0;
        }
        return i4;
    }

    public final int getPeriodicity() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.periodicity;
        int i5 = i3 + 53;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 70 / 0;
        }
        return i4;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchlistDetailPeriodicityIntervalResponse)) {
            return false;
        }
        WatchlistDetailPeriodicityIntervalResponse watchlistDetailPeriodicityIntervalResponse = (WatchlistDetailPeriodicityIntervalResponse) other;
        if (!Intrinsics.areEqual(this.title, watchlistDetailPeriodicityIntervalResponse.title) || this.periodicity != watchlistDetailPeriodicityIntervalResponse.periodicity) {
            return false;
        }
        if (this.quantity == watchlistDetailPeriodicityIntervalResponse.quantity) {
            return this.isDefault == watchlistDetailPeriodicityIntervalResponse.isDefault;
        }
        int i3 = FlutterError + 71;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    public final WatchlistDetailPeriodicityIntervalResponse copy(@Json(name = "title") String title, @Json(name = "periodicity") int periodicity, @Json(name = FirebaseAnalytics.Param.QUANTITY) int quantity, @Json(name = "isDefault") boolean isDefault) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        WatchlistDetailPeriodicityIntervalResponse watchlistDetailPeriodicityIntervalResponse = new WatchlistDetailPeriodicityIntervalResponse(title, periodicity, quantity, isDefault);
        int i2 = IsEnabledMessageCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return watchlistDetailPeriodicityIntervalResponse;
    }

    public final boolean component4() {
        boolean z;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            z = this.isDefault;
            int i4 = 53 / 0;
        } else {
            z = this.isDefault;
        }
        int i5 = i2 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 65 / 0;
        }
        return z;
    }

    public final int component3() {
        int i;
        int i2 = 2 % 2;
        int i3 = FlutterError + 43;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 == 0) {
            i = this.quantity;
            int i5 = 79 / 0;
        } else {
            i = this.quantity;
        }
        int i6 = i4 + 125;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.periodicity;
        int i6 = i2 + 3;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 == 0) {
            int i4 = 85 / 0;
        }
        return str;
    }

    public static /* synthetic */ WatchlistDetailPeriodicityIntervalResponse copy$default(WatchlistDetailPeriodicityIntervalResponse watchlistDetailPeriodicityIntervalResponse, String str, int i, int i2, boolean z, int i3, Object obj) {
        int i4 = 2 % 2;
        if ((i3 & 1) != 0) {
            str = watchlistDetailPeriodicityIntervalResponse.title;
        }
        if ((i3 & 2) != 0) {
            i = watchlistDetailPeriodicityIntervalResponse.periodicity;
        }
        if ((i3 & 4) != 0) {
            int i5 = IsEnabledMessageCompanion + 31;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            i2 = watchlistDetailPeriodicityIntervalResponse.quantity;
        }
        if ((i3 & 8) != 0) {
            z = watchlistDetailPeriodicityIntervalResponse.isDefault;
        }
        WatchlistDetailPeriodicityIntervalResponse watchlistDetailPeriodicityIntervalResponseCopy = watchlistDetailPeriodicityIntervalResponse.copy(str, i, i2, z);
        int i7 = IsEnabledMessageCompanion + 25;
        FlutterError = i7 % 128;
        if (i7 % 2 == 0) {
            return watchlistDetailPeriodicityIntervalResponseCopy;
        }
        throw null;
    }
}

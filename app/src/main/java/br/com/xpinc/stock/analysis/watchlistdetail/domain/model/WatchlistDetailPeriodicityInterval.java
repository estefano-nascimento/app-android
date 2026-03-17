package br.com.xpinc.stock.analysis.watchlistdetail.domain.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001d\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\b\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/model/WatchlistDetailPeriodicityInterval;", "", "", "title", "", "periodicity", FirebaseAnalytics.Param.QUANTITY, "", "isDefault", "<init>", "(Ljava/lang/String;IIZ)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "()Z", "copy", "(Ljava/lang/String;IIZ)Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/model/WatchlistDetailPeriodicityInterval;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getTitle", "I", "getPeriodicity", "getQuantity", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WatchlistDetailPeriodicityInterval {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final boolean isDefault;
    private final int periodicity;
    private final int quantity;
    private final String title;

    public WatchlistDetailPeriodicityInterval(String str, int i, int i2, boolean z) {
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
        StringBuilder sb = new StringBuilder("WatchlistDetailPeriodicityInterval(title=");
        sb.append(str);
        sb.append(", periodicity=");
        sb.append(i2);
        sb.append(", quantity=");
        sb.append(i3);
        sb.append(", isDefault=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i4 = IsEnabledMessage + 37;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 56 / 0;
        }
        return string;
    }

    public final boolean isDefault() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 49;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isDefault;
        int i5 = i2 + 5;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.title.hashCode() * 31) + this.periodicity) * 31) + this.quantity) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isDefault);
        int i4 = IsEnabledMessage + 11;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 != 0) {
            int i4 = 12 / 0;
        }
        return str;
    }

    public final int getQuantity() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 73;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            i = this.quantity;
            int i5 = 56 / 0;
        } else {
            i = this.quantity;
        }
        int i6 = i3 + 107;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final int getPeriodicity() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.periodicity;
        if (i3 != 0) {
            int i5 = 16 / 0;
        }
        return i4;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchlistDetailPeriodicityInterval)) {
            return false;
        }
        WatchlistDetailPeriodicityInterval watchlistDetailPeriodicityInterval = (WatchlistDetailPeriodicityInterval) other;
        if (!Intrinsics.areEqual(this.title, watchlistDetailPeriodicityInterval.title) || this.periodicity != watchlistDetailPeriodicityInterval.periodicity || this.quantity != watchlistDetailPeriodicityInterval.quantity) {
            return false;
        }
        if (this.isDefault == watchlistDetailPeriodicityInterval.isDefault) {
            return true;
        }
        int i3 = FlutterError;
        int i4 = i3 + 69;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 29;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final WatchlistDetailPeriodicityInterval copy(String title, int periodicity, int quantity, boolean isDefault) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        WatchlistDetailPeriodicityInterval watchlistDetailPeriodicityInterval = new WatchlistDetailPeriodicityInterval(title, periodicity, quantity, isDefault);
        int i2 = IsEnabledMessage + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return watchlistDetailPeriodicityInterval;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 47;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isDefault;
        int i5 = i2 + 17;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 29 / 0;
        }
        return z;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.quantity;
        }
        throw null;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 99;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.periodicity;
        int i6 = i2 + 101;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 17;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ WatchlistDetailPeriodicityInterval copy$default(WatchlistDetailPeriodicityInterval watchlistDetailPeriodicityInterval, String str, int i, int i2, boolean z, int i3, Object obj) {
        int i4 = 2 % 2;
        if ((i3 & 1) != 0) {
            int i5 = FlutterError + 59;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                String str2 = watchlistDetailPeriodicityInterval.title;
                throw null;
            }
            str = watchlistDetailPeriodicityInterval.title;
        }
        if ((i3 & 2) != 0) {
            int i6 = IsEnabledMessage + 95;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = watchlistDetailPeriodicityInterval.periodicity;
                throw null;
            }
            i = watchlistDetailPeriodicityInterval.periodicity;
        }
        if ((i3 & 4) != 0) {
            int i8 = FlutterError + 19;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            i2 = watchlistDetailPeriodicityInterval.quantity;
        }
        if ((i3 & 8) != 0) {
            z = watchlistDetailPeriodicityInterval.isDefault;
        }
        return watchlistDetailPeriodicityInterval.copy(str, i, i2, z);
    }
}

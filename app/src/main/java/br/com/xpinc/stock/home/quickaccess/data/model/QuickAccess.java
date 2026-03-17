package br.com.xpinc.stock.home.quickaccess.data.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/home/quickaccess/data/model/QuickAccess;", "", "", "title", "", "Lbr/com/xpinc/stock/home/quickaccess/data/model/QuickAccessItem;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/stock/home/quickaccess/data/model/QuickAccess;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QuickAccess {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final List<QuickAccessItem> items;
    private final String title;

    public QuickAccess(String str, List<QuickAccessItem> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.items = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        List<QuickAccessItem> list = this.items;
        StringBuilder sb = new StringBuilder("QuickAccess(title=");
        sb.append(str);
        sb.append(", items=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.title.hashCode() * 31) + this.items.hashCode();
        int i4 = FlutterError + 113;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 99;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 79;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final List<QuickAccessItem> getItems() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 71;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        List<QuickAccessItem> list = this.items;
        int i4 = i2 + 111;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(!(other instanceof QuickAccess))) {
            QuickAccess quickAccess = (QuickAccess) other;
            if (Intrinsics.areEqual(this.title, quickAccess.title)) {
                return Intrinsics.areEqual(this.items, quickAccess.items);
            }
            int i5 = FlutterError + 1;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        int i7 = i3 + 103;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final QuickAccess copy(String title, List<QuickAccessItem> items) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(items, "");
        QuickAccess quickAccess = new QuickAccess(title, items);
        int i2 = FlutterError + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return quickAccess;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<QuickAccessItem> component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.items;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuickAccess copy$default(QuickAccess quickAccess, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 89;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = quickAccess.title;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 49;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            list = quickAccess.items;
        }
        return quickAccess.copy(str, list);
    }
}

package br.com.xpinc.stock.commons.data.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ0\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001a\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/commons/data/model/ServicesResponseAnalyticsItem;", "", "", "Lbr/com/xpinc/stock/commons/data/model/ItemService;", FirebaseAnalytics.Param.ITEMS, "Lbr/com/xpinc/stock/commons/data/model/ServicesTagAnalyticsItem;", "tagAnalytics", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lbr/com/xpinc/stock/commons/data/model/ServicesResponseAnalyticsItem;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getItems", "getTagAnalytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ServicesResponseAnalyticsItem {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final List<ItemService> items;
    private final List<ServicesTagAnalyticsItem> tagAnalytics;

    public ServicesResponseAnalyticsItem(List<ItemService> list, List<ServicesTagAnalyticsItem> list2) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.items = list;
        this.tagAnalytics = list2;
    }

    public final String toString() {
        int i = 2 % 2;
        List<ItemService> list = this.items;
        List<ServicesTagAnalyticsItem> list2 = this.tagAnalytics;
        StringBuilder sb = new StringBuilder("ServicesResponseAnalyticsItem(items=");
        sb.append(list);
        sb.append(", tagAnalytics=");
        sb.append(list2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 29 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtils = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (this.items.hashCode() >>> 68) % this.tagAnalytics.hashCode() : (this.items.hashCode() * 31) + this.tagAnalytics.hashCode();
        int i3 = FlutterError + 121;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final List<ServicesTagAnalyticsItem> getTagAnalytics() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.tagAnalytics;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<ItemService> getItems() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<ItemService> list = this.items;
        int i5 = i3 + 57;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServicesResponseAnalyticsItem)) {
            int i2 = FlutterError + 47;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        ServicesResponseAnalyticsItem servicesResponseAnalyticsItem = (ServicesResponseAnalyticsItem) other;
        if (!Intrinsics.areEqual(this.items, servicesResponseAnalyticsItem.items)) {
            int i4 = ColorUtils + 57;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.tagAnalytics, servicesResponseAnalyticsItem.tagAnalytics)) {
            return true;
        }
        int i6 = ColorUtils;
        int i7 = i6 + 47;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        int i9 = i6 + 97;
        FlutterError = i9 % 128;
        if (i9 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final ServicesResponseAnalyticsItem copy(List<ItemService> items, List<ServicesTagAnalyticsItem> tagAnalytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(items, "");
        Intrinsics.checkNotNullParameter(tagAnalytics, "");
        ServicesResponseAnalyticsItem servicesResponseAnalyticsItem = new ServicesResponseAnalyticsItem(items, tagAnalytics);
        int i2 = FlutterError + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return servicesResponseAnalyticsItem;
    }

    public final List<ServicesTagAnalyticsItem> component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 117;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<ServicesTagAnalyticsItem> list = this.tagAnalytics;
        int i5 = i2 + 37;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final List<ItemService> component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<ItemService> list = this.items;
        int i5 = i2 + 67;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ServicesResponseAnalyticsItem copy$default(ServicesResponseAnalyticsItem servicesResponseAnalyticsItem, List list, List list2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 91;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            int i5 = i3 + 103;
            int i6 = i5 % 128;
            ColorUtils = i6;
            int i7 = i5 % 2;
            List<ItemService> list3 = servicesResponseAnalyticsItem.items;
            int i8 = i6 + 83;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            list = list3;
        }
        if ((i & 2) != 0) {
            int i10 = ColorUtils + 87;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            list2 = servicesResponseAnalyticsItem.tagAnalytics;
        }
        return servicesResponseAnalyticsItem.copy(list, list2);
    }
}

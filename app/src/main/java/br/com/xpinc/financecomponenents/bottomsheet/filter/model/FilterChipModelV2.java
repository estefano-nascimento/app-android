package br.com.xpinc.financecomponenents.bottomsheet.filter.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r"}, d2 = {"Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterChipModelV2;", "", "", "id", "title", "Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterItemModel;", "filterItemModel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterItemModel;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterItemModel;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterItemModel;)Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterChipModelV2;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getTitle", "Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterItemModel;", "getFilterItemModel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FilterChipModelV2 {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final FilterItemModel filterItemModel;
    private final String id;
    private final String title;

    public FilterChipModelV2(String str, String str2, FilterItemModel filterItemModel) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(filterItemModel, "");
        this.id = str;
        this.title = str2;
        this.filterItemModel = filterItemModel;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.title;
        FilterItemModel filterItemModel = this.filterItemModel;
        StringBuilder sb = new StringBuilder("FilterChipModelV2(id=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", filterItemModel=");
        sb.append(filterItemModel);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 50 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        IsEnabledMessage = i2 % 128;
        return i2 % 2 != 0 ? (((r0 * 44) << this.title.hashCode()) - 9) >>> this.filterItemModel.hashCode() : (((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.filterItemModel.hashCode();
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 33;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 25;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final FilterItemModel getFilterItemModel() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        FilterItemModel filterItemModel = this.filterItemModel;
        int i4 = i3 + 103;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return filterItemModel;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 101;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 73;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof FilterChipModelV2)) {
            return false;
        }
        FilterChipModelV2 filterChipModelV2 = (FilterChipModelV2) other;
        if (!Intrinsics.areEqual(this.id, filterChipModelV2.id)) {
            int i7 = FlutterError + 31;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, filterChipModelV2.title)) {
            return false;
        }
        if (Intrinsics.areEqual(this.filterItemModel, filterChipModelV2.filterItemModel)) {
            return true;
        }
        int i9 = FlutterError + 3;
        IsEnabledMessage = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final FilterChipModelV2 copy(String id, String title, FilterItemModel filterItemModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(filterItemModel, "");
        FilterChipModelV2 filterChipModelV2 = new FilterChipModelV2(id, title, filterItemModel);
        int i2 = FlutterError + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return filterChipModelV2;
    }

    public final FilterItemModel component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        FilterItemModel filterItemModel = this.filterItemModel;
        int i4 = i3 + 53;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 30 / 0;
        }
        return filterItemModel;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 1;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.id;
        if (i3 != 0) {
            int i4 = 11 / 0;
        }
        return str;
    }

    public static /* synthetic */ FilterChipModelV2 copy$default(FilterChipModelV2 filterChipModelV2, String str, String str2, FilterItemModel filterItemModel, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 5;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                String str3 = filterChipModelV2.id;
                throw null;
            }
            str = filterChipModelV2.id;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessage + 95;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                String str4 = filterChipModelV2.title;
                throw null;
            }
            str2 = filterChipModelV2.title;
        }
        if ((i & 4) != 0) {
            filterItemModel = filterChipModelV2.filterItemModel;
        }
        return filterChipModelV2.copy(str, str2, filterItemModel);
    }
}

package br.com.xpinc.financecomponenents.bottomsheet.filter.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterChipModel;", "", "", "title", "Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterItemModel;", "filterItemModel", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterItemModel;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterItemModel;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterItemModel;)Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterChipModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterItemModel;", "getFilterItemModel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FilterChipModel {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final FilterItemModel filterItemModel;
    private final String title;

    public FilterChipModel(String str, FilterItemModel filterItemModel) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(filterItemModel, "");
        this.title = str;
        this.filterItemModel = filterItemModel;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        FilterItemModel filterItemModel = this.filterItemModel;
        StringBuilder sb = new StringBuilder("FilterChipModel(title=");
        sb.append(str);
        sb.append(", filterItemModel=");
        sb.append(filterItemModel);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 43;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.title.hashCode();
        return i3 != 0 ? (iHashCode >>> 109) >>> this.filterItemModel.hashCode() : (iHashCode * 31) + this.filterItemModel.hashCode();
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 59;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final FilterItemModel getFilterItemModel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.filterItemModel;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 3;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof FilterChipModel)) {
            return false;
        }
        FilterChipModel filterChipModel = (FilterChipModel) other;
        if (!Intrinsics.areEqual(this.title, filterChipModel.title)) {
            int i4 = ColorUtilsCompanion + 105;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.filterItemModel, filterChipModel.filterItemModel)) {
            return true;
        }
        int i6 = ColorUtilsCompanion + 73;
        int i7 = i6 % 128;
        ColorUtils = i7;
        boolean z = i6 % 2 != 0;
        int i8 = i7 + 115;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final FilterChipModel copy(String title, FilterItemModel filterItemModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(filterItemModel, "");
        FilterChipModel filterChipModel = new FilterChipModel(title, filterItemModel);
        int i2 = ColorUtils + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return filterChipModel;
    }

    public final FilterItemModel component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FilterItemModel filterItemModel = this.filterItemModel;
        int i4 = i3 + 45;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return filterItemModel;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ FilterChipModel copy$default(FilterChipModel filterChipModel, String str, FilterItemModel filterItemModel, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 1;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            int i5 = i3 + 53;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            str = filterChipModel.title;
        }
        if ((i & 2) != 0) {
            filterItemModel = filterChipModel.filterItemModel;
        }
        return filterChipModel.copy(str, filterItemModel);
    }
}

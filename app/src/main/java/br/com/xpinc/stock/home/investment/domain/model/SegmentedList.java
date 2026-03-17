package br.com.xpinc.stock.home.investment.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ0\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/home/investment/domain/model/SegmentedList;", "", "", "Lbr/com/xpinc/stock/home/investment/domain/model/AssetList;", "myLists", "othersLists", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lbr/com/xpinc/stock/home/investment/domain/model/SegmentedList;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getMyLists", "getOthersLists"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SegmentedList {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final List<AssetList> myLists;
    private final List<AssetList> othersLists;

    public SegmentedList(List<AssetList> list, List<AssetList> list2) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.myLists = list;
        this.othersLists = list2;
    }

    public final String toString() {
        int i = 2 % 2;
        List<AssetList> list = this.myLists;
        List<AssetList> list2 = this.othersLists;
        StringBuilder sb = new StringBuilder("SegmentedList(myLists=");
        sb.append(list);
        sb.append(", othersLists=");
        sb.append(list2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.myLists.hashCode() * 31) + this.othersLists.hashCode();
        int i4 = ColorUtils + 99;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<AssetList> getOthersLists() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 121;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<AssetList> list = this.othersLists;
        int i5 = i2 + 13;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 62 / 0;
        }
        return list;
    }

    public final List<AssetList> getMyLists() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 119;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        List<AssetList> list = this.myLists;
        int i4 = i2 + 51;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 85;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(!(other instanceof SegmentedList))) {
            SegmentedList segmentedList = (SegmentedList) other;
            if (Intrinsics.areEqual(this.myLists, segmentedList.myLists)) {
                return Intrinsics.areEqual(this.othersLists, segmentedList.othersLists);
            }
            int i5 = ColorUtils + 37;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        int i7 = i2 + 121;
        int i8 = i7 % 128;
        IsEnabledMessage = i8;
        int i9 = i7 % 2;
        int i10 = i8 + 67;
        ColorUtils = i10 % 128;
        if (i10 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final SegmentedList copy(List<AssetList> myLists, List<AssetList> othersLists) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(myLists, "");
        Intrinsics.checkNotNullParameter(othersLists, "");
        SegmentedList segmentedList = new SegmentedList(myLists, othersLists);
        int i2 = IsEnabledMessage + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return segmentedList;
    }

    public final List<AssetList> component2() {
        List<AssetList> list;
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            list = this.othersLists;
            int i4 = 0 / 0;
        } else {
            list = this.othersLists;
        }
        int i5 = i3 + 13;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<AssetList> component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 119;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        List<AssetList> list = this.myLists;
        int i4 = i2 + 7;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SegmentedList copy$default(SegmentedList segmentedList, List list, List list2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 65;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 95;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            list = segmentedList.myLists;
            if (i7 == 0) {
                int i8 = 81 / 0;
            }
        }
        if ((i & 2) != 0) {
            list2 = segmentedList.othersLists;
        }
        return segmentedList.copy(list, list2);
    }
}

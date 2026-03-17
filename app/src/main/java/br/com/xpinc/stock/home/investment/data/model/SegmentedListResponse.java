package br.com.xpinc.stock.home.investment.data.model;

import br.com.xpinc.stock.home.investment.domain.model.SegmentedList;
import com.squareup.moshi.Json;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0001\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ0\u0010\u000e\u001a\u00020\u00002\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0003\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\fR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001c\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/home/investment/data/model/SegmentedListResponse;", "", "", "Lbr/com/xpinc/stock/home/investment/data/model/AssetListResponse;", "myLists", "othersLists", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "Lbr/com/xpinc/stock/home/investment/domain/model/SegmentedList;", "toDomain", "()Lbr/com/xpinc/stock/home/investment/domain/model/SegmentedList;", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lbr/com/xpinc/stock/home/investment/data/model/SegmentedListResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getMyLists", "getOthersLists"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SegmentedListResponse {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final List<AssetListResponse> myLists;
    private final List<AssetListResponse> othersLists;

    public SegmentedListResponse(@Json(name = "myLists") List<AssetListResponse> list, @Json(name = "others") List<AssetListResponse> list2) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.myLists = list;
        this.othersLists = list2;
    }

    public final SegmentedList toDomain() {
        int i = 2 % 2;
        List<AssetListResponse> list = this.myLists;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int i2 = IsEnabledMessage + 65;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            arrayList.add(((AssetListResponse) it.next()).toDomain());
        }
        ArrayList arrayList2 = arrayList;
        List<AssetListResponse> list2 = this.othersLists;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((AssetListResponse) it2.next()).toDomain());
        }
        SegmentedList segmentedList = new SegmentedList(arrayList2, arrayList3);
        int i4 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return segmentedList;
    }

    public final String toString() {
        int i = 2 % 2;
        List<AssetListResponse> list = this.myLists;
        List<AssetListResponse> list2 = this.othersLists;
        StringBuilder sb = new StringBuilder("SegmentedListResponse(myLists=");
        sb.append(list);
        sb.append(", othersLists=");
        sb.append(list2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.myLists.hashCode() * 31) + this.othersLists.hashCode();
        int i4 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<AssetListResponse> getOthersLists() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 107;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<AssetListResponse> list = this.othersLists;
        int i5 = i2 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<AssetListResponse> getMyLists() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<AssetListResponse> list = this.myLists;
        int i5 = i3 + 65;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 39;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (other instanceof SegmentedListResponse) {
            SegmentedListResponse segmentedListResponse = (SegmentedListResponse) other;
            if (!Intrinsics.areEqual(this.myLists, segmentedListResponse.myLists)) {
                return false;
            }
            if (Intrinsics.areEqual(this.othersLists, segmentedListResponse.othersLists)) {
                return true;
            }
            int i4 = IsEnabledMessageCompanion + 75;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        int i6 = IsEnabledMessageCompanion + 119;
        int i7 = i6 % 128;
        IsEnabledMessage = i7;
        int i8 = i6 % 2;
        int i9 = i7 + 77;
        IsEnabledMessageCompanion = i9 % 128;
        if (i9 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SegmentedListResponse copy(@Json(name = "myLists") List<AssetListResponse> myLists, @Json(name = "others") List<AssetListResponse> othersLists) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(myLists, "");
        Intrinsics.checkNotNullParameter(othersLists, "");
        SegmentedListResponse segmentedListResponse = new SegmentedListResponse(myLists, othersLists);
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 73 / 0;
        }
        return segmentedListResponse;
    }

    public final List<AssetListResponse> component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        List<AssetListResponse> list = this.othersLists;
        if (i3 == 0) {
            int i4 = 22 / 0;
        }
        return list;
    }

    public final List<AssetListResponse> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<AssetListResponse> list = this.myLists;
        int i5 = i3 + 75;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SegmentedListResponse copy$default(SegmentedListResponse segmentedListResponse, List list, List list2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 37;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            int i5 = i4 + 89;
            int i6 = i5 % 128;
            IsEnabledMessage = i6;
            int i7 = i5 % 2;
            List<AssetListResponse> list3 = segmentedListResponse.myLists;
            int i8 = i6 + 71;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            list = list3;
        }
        if ((i & 2) != 0) {
            int i10 = IsEnabledMessageCompanion + 99;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            list2 = segmentedListResponse.othersLists;
        }
        return segmentedListResponse.copy(list, list2);
    }
}

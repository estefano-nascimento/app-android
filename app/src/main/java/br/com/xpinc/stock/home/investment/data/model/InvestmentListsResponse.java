package br.com.xpinc.stock.home.investment.data.model;

import br.com.xpinc.stock.home.investment.domain.model.InvestmentLists;
import br.com.xpinc.stock.home.investment.domain.model.SegmentedList;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.moshi.Json;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J4\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\u000e\b\u0003\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b\u0003\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u0011R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/home/investment/data/model/InvestmentListsResponse;", "", "", "isSuccess", "Lbr/com/xpinc/stock/home/investment/data/model/SegmentedListResponse;", "lists", "", "Lbr/com/xpinc/stock/home/investment/data/model/AssetResponse;", "assets", "<init>", "(ZLbr/com/xpinc/stock/home/investment/data/model/SegmentedListResponse;Ljava/util/List;)V", "Lbr/com/xpinc/stock/home/investment/domain/model/InvestmentLists;", "toDomain", "()Lbr/com/xpinc/stock/home/investment/domain/model/InvestmentLists;", "component1", "()Z", "component2", "()Lbr/com/xpinc/stock/home/investment/data/model/SegmentedListResponse;", "component3", "()Ljava/util/List;", "copy", "(ZLbr/com/xpinc/stock/home/investment/data/model/SegmentedListResponse;Ljava/util/List;)Lbr/com/xpinc/stock/home/investment/data/model/InvestmentListsResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "Lbr/com/xpinc/stock/home/investment/data/model/SegmentedListResponse;", "getLists", "Ljava/util/List;", "getAssets"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvestmentListsResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final List<AssetResponse> assets;
    private final boolean isSuccess;
    private final SegmentedListResponse lists;

    public InvestmentListsResponse(@Json(name = FirebaseAnalytics.Param.SUCCESS) boolean z, @Json(name = "lists") SegmentedListResponse segmentedListResponse, @Json(name = "assets") List<AssetResponse> list) {
        Intrinsics.checkNotNullParameter(segmentedListResponse, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.isSuccess = z;
        this.lists = segmentedListResponse;
        this.assets = list;
    }

    public final InvestmentLists toDomain() {
        int i = 2 % 2;
        boolean z = this.isSuccess;
        SegmentedList domain = this.lists.toDomain();
        List<AssetResponse> list = this.assets;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int i2 = FlutterError + 37;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            arrayList.add(((AssetResponse) it.next()).toDomain());
        }
        InvestmentLists investmentLists = new InvestmentLists(z, domain, arrayList);
        int i4 = FlutterError + 19;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return investmentLists;
        }
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.isSuccess;
        SegmentedListResponse segmentedListResponse = this.lists;
        List<AssetResponse> list = this.assets;
        StringBuilder sb = new StringBuilder("InvestmentListsResponse(isSuccess=");
        sb.append(z);
        sb.append(", lists=");
        sb.append(segmentedListResponse);
        sb.append(", assets=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isSuccess() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.isSuccess;
        int i5 = i3 + 25;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.isSuccess);
        return i3 == 0 ? (((iM * 80) >>> this.lists.hashCode()) * 85) - this.assets.hashCode() : (((iM * 31) + this.lists.hashCode()) * 31) + this.assets.hashCode();
    }

    public final SegmentedListResponse getLists() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 93;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SegmentedListResponse segmentedListResponse = this.lists;
        int i4 = i2 + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return segmentedListResponse;
    }

    public final List<AssetResponse> getAssets() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 63;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<AssetResponse> list = this.assets;
        int i5 = i2 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvestmentListsResponse)) {
            return false;
        }
        InvestmentListsResponse investmentListsResponse = (InvestmentListsResponse) other;
        if (this.isSuccess != investmentListsResponse.isSuccess) {
            int i2 = IsEnabledMessageCompanion + 75;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.lists, investmentListsResponse.lists)) {
            return Intrinsics.areEqual(this.assets, investmentListsResponse.assets);
        }
        int i4 = IsEnabledMessageCompanion + 47;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 81 / 0;
        }
        return false;
    }

    public final InvestmentListsResponse copy(@Json(name = FirebaseAnalytics.Param.SUCCESS) boolean isSuccess, @Json(name = "lists") SegmentedListResponse lists, @Json(name = "assets") List<AssetResponse> assets) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(lists, "");
        Intrinsics.checkNotNullParameter(assets, "");
        InvestmentListsResponse investmentListsResponse = new InvestmentListsResponse(isSuccess, lists, assets);
        int i2 = FlutterError + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return investmentListsResponse;
    }

    public final List<AssetResponse> component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<AssetResponse> list = this.assets;
        int i5 = i2 + 105;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final SegmentedListResponse component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 29;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        SegmentedListResponse segmentedListResponse = this.lists;
        int i5 = i2 + 117;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 82 / 0;
        }
        return segmentedListResponse;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.isSuccess;
        int i5 = i3 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InvestmentListsResponse copy$default(InvestmentListsResponse investmentListsResponse, boolean z, SegmentedListResponse segmentedListResponse, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 89;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            z = investmentListsResponse.isSuccess;
        }
        if ((i & 2) != 0) {
            segmentedListResponse = investmentListsResponse.lists;
        }
        if ((i & 4) != 0) {
            int i5 = FlutterError + 69;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            list = investmentListsResponse.assets;
        }
        InvestmentListsResponse investmentListsResponseCopy = investmentListsResponse.copy(z, segmentedListResponse, list);
        int i7 = FlutterError + 21;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 5 / 0;
        }
        return investmentListsResponseCopy;
    }
}

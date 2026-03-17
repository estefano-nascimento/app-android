package br.com.xp.dynamic.data.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u001c\u0010\u0006\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\t\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ0\u0010\u000b\u001a\u00020\u00002\u001e\b\u0002\u0010\u0006\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R0\u0010\u0006\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\n"}, d2 = {"Lbr/com/xp/dynamic/data/model/FilteredConvertedVO;", "", "", "Lkotlin/Pair;", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "Lbr/com/xp/dynamic/data/model/AssetCardVO;", "assetsVoList", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xp/dynamic/data/model/FilteredConvertedVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getAssetsVoList"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FilteredConvertedVO {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final List<Pair<SimpleVO, AssetCardVO>> assetsVoList;

    /* JADX WARN: Multi-variable type inference failed */
    public FilteredConvertedVO(List<? extends Pair<? extends SimpleVO, AssetCardVO>> list) {
        this.assetsVoList = list;
    }

    public final String toString() {
        int i = 2 % 2;
        List<Pair<SimpleVO, AssetCardVO>> list = this.assetsVoList;
        StringBuilder sb = new StringBuilder("FilteredConvertedVO(assetsVoList=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        List<Pair<SimpleVO, AssetCardVO>> list = this.assetsVoList;
        if (list == null) {
            int i2 = ColorUtils + 89;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }
        int iHashCode = list.hashCode();
        int i4 = ColorUtils + 39;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<Pair<SimpleVO, AssetCardVO>> getAssetsVoList() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<Pair<SimpleVO, AssetCardVO>> list = this.assetsVoList;
        int i5 = i3 + 59;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (other instanceof FilteredConvertedVO) {
            return Intrinsics.areEqual(this.assetsVoList, ((FilteredConvertedVO) other).assetsVoList);
        }
        int i2 = FlutterError + 1;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 35;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final FilteredConvertedVO copy(List<? extends Pair<? extends SimpleVO, AssetCardVO>> assetsVoList) {
        int i = 2 % 2;
        FilteredConvertedVO filteredConvertedVO = new FilteredConvertedVO(assetsVoList);
        int i2 = ColorUtils + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return filteredConvertedVO;
    }

    public final List<Pair<SimpleVO, AssetCardVO>> component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        List<Pair<SimpleVO, AssetCardVO>> list = this.assetsVoList;
        if (i3 == 0) {
            int i4 = 39 / 0;
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FilteredConvertedVO copy$default(FilteredConvertedVO filteredConvertedVO, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 41;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i & 1;
        if (i3 % 2 == 0 ? i5 != 0 : i5 != 0) {
            int i6 = i4 + 1;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            list = filteredConvertedVO.assetsVoList;
        }
        FilteredConvertedVO filteredConvertedVOCopy = filteredConvertedVO.copy(list);
        int i8 = ColorUtils + 109;
        FlutterError = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 3 / 0;
        }
        return filteredConvertedVOCopy;
    }
}

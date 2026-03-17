package br.com.xpinc.commons.xpuzzle.components.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0001\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\f"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaCardServicesVO;", "", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaTextVO;", "title", "", "Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaCardServiceVO;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Lbr/com/xpinc/commons/xpuzzle/components/model/SomaTextVO;Ljava/util/List;)V", "component1", "()Lbr/com/xpinc/commons/xpuzzle/components/model/SomaTextVO;", "component2", "()Ljava/util/List;", "copy", "(Lbr/com/xpinc/commons/xpuzzle/components/model/SomaTextVO;Ljava/util/List;)Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaCardServicesVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaTextVO;", "getTitle", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CollectionSomaCardServicesVO {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final List<CollectionSomaCardServiceVO> items;
    private final SomaTextVO title;

    public CollectionSomaCardServicesVO(@JsonProperty("title") SomaTextVO somaTextVO, @JsonProperty(FirebaseAnalytics.Param.ITEMS) List<CollectionSomaCardServiceVO> list) {
        Intrinsics.checkNotNullParameter(somaTextVO, "");
        this.title = somaTextVO;
        this.items = list;
    }

    public final String toString() {
        int i = 2 % 2;
        SomaTextVO somaTextVO = this.title;
        List<CollectionSomaCardServiceVO> list = this.items;
        StringBuilder sb = new StringBuilder("CollectionSomaCardServicesVO(title=");
        sb.append(somaTextVO);
        sb.append(", items=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.title.hashCode();
            throw null;
        }
        int iHashCode2 = this.title.hashCode();
        List<CollectionSomaCardServiceVO> list = this.items;
        if (list == null) {
            int i3 = ColorUtilsCompanion + 67;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 5 / 2;
            }
            iHashCode = 0;
        } else {
            iHashCode = list.hashCode();
        }
        return (iHashCode2 * 31) + iHashCode;
    }

    public final SomaTextVO getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 61;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        SomaTextVO somaTextVO = this.title;
        int i4 = i2 + 121;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 26 / 0;
        }
        return somaTextVO;
    }

    public final List<CollectionSomaCardServiceVO> getItems() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<CollectionSomaCardServiceVO> list = this.items;
        int i5 = i3 + 27;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 73;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof CollectionSomaCardServicesVO)) {
            return false;
        }
        CollectionSomaCardServicesVO collectionSomaCardServicesVO = (CollectionSomaCardServicesVO) other;
        if (!Intrinsics.areEqual(this.title, collectionSomaCardServicesVO.title)) {
            int i4 = IsEnabledMessage + 65;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.items, collectionSomaCardServicesVO.items)) {
            return true;
        }
        int i6 = IsEnabledMessage + 49;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final CollectionSomaCardServicesVO copy(@JsonProperty("title") SomaTextVO title, @JsonProperty(FirebaseAnalytics.Param.ITEMS) List<CollectionSomaCardServiceVO> items) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        CollectionSomaCardServicesVO collectionSomaCardServicesVO = new CollectionSomaCardServicesVO(title, items);
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return collectionSomaCardServicesVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<CollectionSomaCardServiceVO> component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<CollectionSomaCardServiceVO> list = this.items;
        int i5 = i3 + 3;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 93 / 0;
        }
        return list;
    }

    public final SomaTextVO component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CollectionSomaCardServicesVO copy$default(CollectionSomaCardServicesVO collectionSomaCardServicesVO, SomaTextVO somaTextVO, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 5;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            somaTextVO = collectionSomaCardServicesVO.title;
            int i5 = i4 + 35;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            list = collectionSomaCardServicesVO.items;
            int i7 = ColorUtilsCompanion + 75;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
        return collectionSomaCardServicesVO.copy(somaTextVO, list);
    }
}

package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xp/dynamic/data/model/AssetsCardVO;", "", "", "title", "", "Lbr/com/xp/dynamic/data/model/CardVO;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xp/dynamic/data/model/AssetsCardVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AssetsCardVO {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final List<CardVO> items;
    private final String title;

    @JsonCreator
    public AssetsCardVO(@JsonProperty("title") String str, @JsonProperty(FirebaseAnalytics.Param.ITEMS) List<CardVO> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.items = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        List<CardVO> list = this.items;
        StringBuilder sb = new StringBuilder("AssetsCardVO(title=");
        sb.append(str);
        sb.append(", items=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        List<CardVO> list;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int iHashCode = this.title.hashCode();
        if (i4 != 0) {
            i = iHashCode * 113;
            list = this.items;
        } else {
            i = iHashCode * 31;
            list = this.items;
        }
        return i + list.hashCode();
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 125;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.title;
            int i4 = 54 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<CardVO> getItems() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 103;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<CardVO> list = this.items;
        int i5 = i2 + 77;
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
        if (!(other instanceof AssetsCardVO)) {
            return false;
        }
        AssetsCardVO assetsCardVO = (AssetsCardVO) other;
        if (!Intrinsics.areEqual(this.title, assetsCardVO.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.items, assetsCardVO.items)) {
            int i4 = IsEnabledMessage;
            int i5 = i4 + 41;
            IsEnabledMessageCompanion = i5 % 128;
            z = i5 % 2 == 0;
            int i6 = i4 + 25;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return z;
    }

    public final AssetsCardVO copy(@JsonProperty("title") String title, @JsonProperty(FirebaseAnalytics.Param.ITEMS) List<CardVO> items) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(items, "");
        AssetsCardVO assetsCardVO = new AssetsCardVO(title, items);
        int i2 = IsEnabledMessage + 121;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return assetsCardVO;
        }
        throw null;
    }

    public final List<CardVO> component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<CardVO> list = this.items;
        int i5 = i3 + 9;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 111;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.title;
            int i4 = 56 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 31;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AssetsCardVO copy$default(AssetsCardVO assetsCardVO, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = assetsCardVO.title;
        }
        if ((i & 2) != 0) {
            list = assetsCardVO.items;
        }
        AssetsCardVO assetsCardVOCopy = assetsCardVO.copy(str, list);
        int i4 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return assetsCardVOCopy;
    }
}

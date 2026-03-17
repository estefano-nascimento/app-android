package br.com.xpinc.commons.xpuzzle.components.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\u00020\u00002\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\f"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionShortcutsVO;", "", "", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaShortcutVO;", FirebaseAnalytics.Param.ITEMS, "Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionShortcutsOffset;", "offset", "<init>", "(Ljava/util/List;Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionShortcutsOffset;)V", "component1", "()Ljava/util/List;", "component2", "()Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionShortcutsOffset;", "copy", "(Ljava/util/List;Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionShortcutsOffset;)Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionShortcutsVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getItems", "Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionShortcutsOffset;", "getOffset"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CollectionShortcutsVO {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final List<SomaShortcutVO> items;
    private final CollectionShortcutsOffset offset;

    public CollectionShortcutsVO(@JsonProperty(FirebaseAnalytics.Param.ITEMS) List<SomaShortcutVO> list, @JsonProperty("offset") CollectionShortcutsOffset collectionShortcutsOffset) {
        Intrinsics.checkNotNullParameter(list, "");
        this.items = list;
        this.offset = collectionShortcutsOffset;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CollectionShortcutsVO(List list, CollectionShortcutsOffset collectionShortcutsOffset, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtils;
            int i3 = i2 + 27;
            IsEnabledMessageCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = i2 + 75;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            collectionShortcutsOffset = null;
        }
        this(list, collectionShortcutsOffset);
    }

    public final String toString() {
        int i = 2 % 2;
        List<SomaShortcutVO> list = this.items;
        CollectionShortcutsOffset collectionShortcutsOffset = this.offset;
        StringBuilder sb = new StringBuilder("CollectionShortcutsVO(items=");
        sb.append(list);
        sb.append(", offset=");
        sb.append(collectionShortcutsOffset);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.items.hashCode();
        CollectionShortcutsOffset collectionShortcutsOffset = this.offset;
        if (collectionShortcutsOffset == null) {
            int i2 = IsEnabledMessageCompanion + 9;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 107;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = collectionShortcutsOffset.hashCode();
        }
        return (iHashCode2 * 31) + iHashCode;
    }

    public final CollectionShortcutsOffset getOffset() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.offset;
        }
        throw null;
    }

    public final List<SomaShortcutVO> getItems() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<SomaShortcutVO> list = this.items;
        int i5 = i3 + 123;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectionShortcutsVO)) {
            int i5 = i3 + 33;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i3 + 17;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        CollectionShortcutsVO collectionShortcutsVO = (CollectionShortcutsVO) other;
        if (!Intrinsics.areEqual(this.items, collectionShortcutsVO.items)) {
            int i9 = IsEnabledMessageCompanion + 91;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.offset, collectionShortcutsVO.offset)) {
            return true;
        }
        int i11 = IsEnabledMessageCompanion + 45;
        ColorUtils = i11 % 128;
        if (i11 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final CollectionShortcutsVO copy(@JsonProperty(FirebaseAnalytics.Param.ITEMS) List<SomaShortcutVO> items, @JsonProperty("offset") CollectionShortcutsOffset offset) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(items, "");
        CollectionShortcutsVO collectionShortcutsVO = new CollectionShortcutsVO(items, offset);
        int i2 = ColorUtils + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return collectionShortcutsVO;
    }

    public final CollectionShortcutsOffset component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        CollectionShortcutsOffset collectionShortcutsOffset = this.offset;
        int i4 = i3 + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return collectionShortcutsOffset;
    }

    public final List<SomaShortcutVO> component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<SomaShortcutVO> list = this.items;
        int i4 = i3 + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CollectionShortcutsVO copy$default(CollectionShortcutsVO collectionShortcutsVO, List list, CollectionShortcutsOffset collectionShortcutsOffset, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 51;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            list = collectionShortcutsVO.items;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessageCompanion + 17;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            collectionShortcutsOffset = collectionShortcutsVO.offset;
        }
        return collectionShortcutsVO.copy(list, collectionShortcutsOffset);
    }
}

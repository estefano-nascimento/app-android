package br.com.xpinc.commons.xpuzzle.components.model;

import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleTheme;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J>\u0010\u0012\u001a\u00020\u00002\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0011R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\u0011"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaAvatarSquareVO;", "", "", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemVO;", FirebaseAnalytics.Param.ITEMS, "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleTheme;", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareThemeEnumVO;", "theme", "", "spaceItems", "<init>", "(Ljava/util/List;Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleTheme;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleTheme;", "component3", "()Ljava/lang/String;", "copy", "(Ljava/util/List;Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleTheme;Ljava/lang/String;)Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaAvatarSquareVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/util/List;", "getItems", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleTheme;", "getTheme", "Ljava/lang/String;", "getSpaceItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CollectionSomaAvatarSquareVO {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final List<SomaAvatarSquareItemVO> items;
    private final String spaceItems;
    private final XPuzzleTheme<SomaAvatarSquareThemeEnumVO> theme;

    public CollectionSomaAvatarSquareVO(@JsonProperty(FirebaseAnalytics.Param.ITEMS) List<SomaAvatarSquareItemVO> list, @JsonProperty("theme") XPuzzleTheme<SomaAvatarSquareThemeEnumVO> xPuzzleTheme, @JsonProperty("spaceItems") String str) {
        Intrinsics.checkNotNullParameter(list, "");
        this.items = list;
        this.theme = xPuzzleTheme;
        this.spaceItems = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CollectionSomaAvatarSquareVO(List list, XPuzzleTheme xPuzzleTheme, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtilsCompanion + 1;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 % 2;
            }
            xPuzzleTheme = null;
        }
        if ((i & 4) != 0) {
            int i4 = ColorUtilsCompanion + 101;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            int i5 = 2 % 2;
            str = null;
        }
        this(list, xPuzzleTheme, str);
    }

    public final String toString() {
        int i = 2 % 2;
        List<SomaAvatarSquareItemVO> list = this.items;
        XPuzzleTheme<SomaAvatarSquareThemeEnumVO> xPuzzleTheme = this.theme;
        String str = this.spaceItems;
        StringBuilder sb = new StringBuilder("CollectionSomaAvatarSquareVO(items=");
        sb.append(list);
        sb.append(", theme=");
        sb.append(xPuzzleTheme);
        sb.append(", spaceItems=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.items.hashCode();
        XPuzzleTheme<SomaAvatarSquareThemeEnumVO> xPuzzleTheme = this.theme;
        int iHashCode3 = 0;
        if (xPuzzleTheme == null) {
            int i4 = IsEnabledMessage + 25;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 5;
            }
            iHashCode = 0;
        } else {
            iHashCode = xPuzzleTheme.hashCode();
            int i6 = IsEnabledMessage + 51;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        String str = this.spaceItems;
        if (str != null) {
            int i8 = ColorUtilsCompanion + 103;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            iHashCode3 = str.hashCode();
        }
        return (((iHashCode2 * 31) + iHashCode) * 31) + iHashCode3;
    }

    public final XPuzzleTheme<SomaAvatarSquareThemeEnumVO> getTheme() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.theme;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSpaceItems() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.spaceItems;
        int i4 = i2 + 39;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 17 / 0;
        }
        return str;
    }

    public final List<SomaAvatarSquareItemVO> getItems() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 85;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<SomaAvatarSquareItemVO> list = this.items;
        int i4 = i2 + 113;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectionSomaAvatarSquareVO)) {
            return false;
        }
        CollectionSomaAvatarSquareVO collectionSomaAvatarSquareVO = (CollectionSomaAvatarSquareVO) other;
        if (!Intrinsics.areEqual(this.items, collectionSomaAvatarSquareVO.items) || !Intrinsics.areEqual(this.theme, collectionSomaAvatarSquareVO.theme)) {
            return false;
        }
        if (Intrinsics.areEqual(this.spaceItems, collectionSomaAvatarSquareVO.spaceItems)) {
            return true;
        }
        int i2 = IsEnabledMessage + 33;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 43;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final CollectionSomaAvatarSquareVO copy(@JsonProperty(FirebaseAnalytics.Param.ITEMS) List<SomaAvatarSquareItemVO> items, @JsonProperty("theme") XPuzzleTheme<SomaAvatarSquareThemeEnumVO> theme, @JsonProperty("spaceItems") String spaceItems) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(items, "");
        CollectionSomaAvatarSquareVO collectionSomaAvatarSquareVO = new CollectionSomaAvatarSquareVO(items, theme, spaceItems);
        int i2 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return collectionSomaAvatarSquareVO;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.spaceItems;
        if (i3 != 0) {
            int i4 = 32 / 0;
        }
        return str;
    }

    public final XPuzzleTheme<SomaAvatarSquareThemeEnumVO> component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 55;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        XPuzzleTheme<SomaAvatarSquareThemeEnumVO> xPuzzleTheme = this.theme;
        int i5 = i2 + 75;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return xPuzzleTheme;
    }

    public final List<SomaAvatarSquareItemVO> component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.items;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CollectionSomaAvatarSquareVO copy$default(CollectionSomaAvatarSquareVO collectionSomaAvatarSquareVO, List list, XPuzzleTheme xPuzzleTheme, String str, int i, Object obj) {
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 47;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                List<SomaAvatarSquareItemVO> list2 = collectionSomaAvatarSquareVO.items;
                throw null;
            }
            list = collectionSomaAvatarSquareVO.items;
        }
        if ((i & 2) != 0) {
            xPuzzleTheme = collectionSomaAvatarSquareVO.theme;
        }
        if ((i & 4) != 0) {
            int i4 = IsEnabledMessage + 3;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                String str2 = collectionSomaAvatarSquareVO.spaceItems;
                obj2.hashCode();
                throw null;
            }
            str = collectionSomaAvatarSquareVO.spaceItems;
        }
        return collectionSomaAvatarSquareVO.copy(list, xPuzzleTheme, str);
    }
}

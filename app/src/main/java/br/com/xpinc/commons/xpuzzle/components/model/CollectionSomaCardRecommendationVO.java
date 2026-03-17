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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J>\u0010\u0012\u001a\u00020\u00002\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0011R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\u0011"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaCardRecommendationVO;", "", "", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardRecommendationItemVO;", FirebaseAnalytics.Param.ITEMS, "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleTheme;", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardRecommendationThemeEnumVO;", "theme", "", "spaceItems", "<init>", "(Ljava/util/List;Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleTheme;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleTheme;", "component3", "()Ljava/lang/String;", "copy", "(Ljava/util/List;Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleTheme;Ljava/lang/String;)Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaCardRecommendationVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/util/List;", "getItems", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleTheme;", "getTheme", "Ljava/lang/String;", "getSpaceItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CollectionSomaCardRecommendationVO {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final List<SomaCardRecommendationItemVO> items;
    private final String spaceItems;
    private final XPuzzleTheme<SomaCardRecommendationThemeEnumVO> theme;

    public CollectionSomaCardRecommendationVO(@JsonProperty(FirebaseAnalytics.Param.ITEMS) List<SomaCardRecommendationItemVO> list, @JsonProperty("theme") XPuzzleTheme<SomaCardRecommendationThemeEnumVO> xPuzzleTheme, @JsonProperty("spaceItems") String str) {
        Intrinsics.checkNotNullParameter(list, "");
        this.items = list;
        this.theme = xPuzzleTheme;
        this.spaceItems = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CollectionSomaCardRecommendationVO(List list, XPuzzleTheme xPuzzleTheme, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = FlutterError + 61;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 17;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            xPuzzleTheme = null;
        }
        if ((i & 4) != 0) {
            int i8 = FlutterError + 65;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            str = null;
        }
        this(list, xPuzzleTheme, str);
    }

    public final String toString() {
        int i = 2 % 2;
        List<SomaCardRecommendationItemVO> list = this.items;
        XPuzzleTheme<SomaCardRecommendationThemeEnumVO> xPuzzleTheme = this.theme;
        String str = this.spaceItems;
        StringBuilder sb = new StringBuilder("CollectionSomaCardRecommendationVO(items=");
        sb.append(list);
        sb.append(", theme=");
        sb.append(xPuzzleTheme);
        sb.append(", spaceItems=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026 A[PHI: r1 r3
      0x0026: PHI (r1v12 int) = (r1v5 int), (r1v14 int) binds: [B:8:0x0022, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x0026: PHI (r3v3 br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleTheme<br.com.xpinc.commons.xpuzzle.components.model.SomaCardRecommendationThemeEnumVO>) = 
      (r3v0 br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleTheme<br.com.xpinc.commons.xpuzzle.components.model.SomaCardRecommendationThemeEnumVO>)
      (r3v5 br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleTheme<br.com.xpinc.commons.xpuzzle.components.model.SomaCardRecommendationThemeEnumVO>)
     binds: [B:8:0x0022, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024 A[PHI: r1
      0x0024: PHI (r1v6 int) = (r1v5 int), (r1v14 int) binds: [B:8:0x0022, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.xpuzzle.components.model.CollectionSomaCardRecommendationVO.ColorUtilsCompanion
            int r1 = r1 + 73
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.components.model.CollectionSomaCardRecommendationVO.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L1a
            java.util.List<br.com.xpinc.commons.xpuzzle.components.model.SomaCardRecommendationItemVO> r1 = r6.items
            int r1 = r1.hashCode()
            br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleTheme<br.com.xpinc.commons.xpuzzle.components.model.SomaCardRecommendationThemeEnumVO> r3 = r6.theme
            if (r3 != 0) goto L26
            goto L24
        L1a:
            java.util.List<br.com.xpinc.commons.xpuzzle.components.model.SomaCardRecommendationItemVO> r1 = r6.items
            int r1 = r1.hashCode()
            br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleTheme<br.com.xpinc.commons.xpuzzle.components.model.SomaCardRecommendationThemeEnumVO> r3 = r6.theme
            if (r3 != 0) goto L26
        L24:
            r3 = r2
            goto L33
        L26:
            int r3 = r3.hashCode()
            int r4 = br.com.xpinc.commons.xpuzzle.components.model.CollectionSomaCardRecommendationVO.FlutterError
            int r4 = r4 + 15
            int r5 = r4 % 128
            br.com.xpinc.commons.xpuzzle.components.model.CollectionSomaCardRecommendationVO.ColorUtilsCompanion = r5
            int r4 = r4 % r0
        L33:
            java.lang.String r0 = r6.spaceItems
            if (r0 == 0) goto L3b
            int r2 = r0.hashCode()
        L3b:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.model.CollectionSomaCardRecommendationVO.hashCode():int");
    }

    public final XPuzzleTheme<SomaCardRecommendationThemeEnumVO> getTheme() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        XPuzzleTheme<SomaCardRecommendationThemeEnumVO> xPuzzleTheme = this.theme;
        int i5 = i2 + 61;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return xPuzzleTheme;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSpaceItems() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.spaceItems;
        int i4 = i3 + 37;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final List<SomaCardRecommendationItemVO> getItems() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.items;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectionSomaCardRecommendationVO)) {
            return false;
        }
        CollectionSomaCardRecommendationVO collectionSomaCardRecommendationVO = (CollectionSomaCardRecommendationVO) other;
        if (!Intrinsics.areEqual(this.items, collectionSomaCardRecommendationVO.items)) {
            int i2 = ColorUtilsCompanion + 125;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.theme, collectionSomaCardRecommendationVO.theme) || !Intrinsics.areEqual(this.spaceItems, collectionSomaCardRecommendationVO.spaceItems)) {
            return false;
        }
        int i4 = FlutterError + 33;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 93 / 0;
        }
        return true;
    }

    public final CollectionSomaCardRecommendationVO copy(@JsonProperty(FirebaseAnalytics.Param.ITEMS) List<SomaCardRecommendationItemVO> items, @JsonProperty("theme") XPuzzleTheme<SomaCardRecommendationThemeEnumVO> theme, @JsonProperty("spaceItems") String spaceItems) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(items, "");
        CollectionSomaCardRecommendationVO collectionSomaCardRecommendationVO = new CollectionSomaCardRecommendationVO(items, theme, spaceItems);
        int i2 = ColorUtilsCompanion + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 26 / 0;
        }
        return collectionSomaCardRecommendationVO;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.spaceItems;
        }
        throw null;
    }

    public final XPuzzleTheme<SomaCardRecommendationThemeEnumVO> component2() {
        XPuzzleTheme<SomaCardRecommendationThemeEnumVO> xPuzzleTheme;
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            xPuzzleTheme = this.theme;
            int i4 = 29 / 0;
        } else {
            xPuzzleTheme = this.theme;
        }
        int i5 = i3 + 65;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return xPuzzleTheme;
    }

    public final List<SomaCardRecommendationItemVO> component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<SomaCardRecommendationItemVO> list = this.items;
        if (i3 == 0) {
            int i4 = 75 / 0;
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CollectionSomaCardRecommendationVO copy$default(CollectionSomaCardRecommendationVO collectionSomaCardRecommendationVO, List list, XPuzzleTheme xPuzzleTheme, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 69;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            list = collectionSomaCardRecommendationVO.items;
        }
        if ((i & 2) != 0) {
            xPuzzleTheme = collectionSomaCardRecommendationVO.theme;
        }
        if ((i & 4) != 0) {
            int i5 = ColorUtilsCompanion + 77;
            int i6 = i5 % 128;
            FlutterError = i6;
            int i7 = i5 % 2;
            str = collectionSomaCardRecommendationVO.spaceItems;
            int i8 = i6 + 1;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
        }
        return collectionSomaCardRecommendationVO.copy(list, xPuzzleTheme, str);
    }
}

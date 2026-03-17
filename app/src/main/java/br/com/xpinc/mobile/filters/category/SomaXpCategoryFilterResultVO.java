package br.com.xpinc.mobile.filters.category;

import com.google.android.gms.actions.SearchIntents;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterResultVO;", "", "", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO;", "somaXpCategoryFilterVOS", "", SearchIntents.EXTRA_QUERY, "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "copy", "(Ljava/util/List;Ljava/lang/String;)Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterResultVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/util/List;", "getSomaXpCategoryFilterVOS", "Ljava/lang/String;", "getQuery"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaXpCategoryFilterResultVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String query;
    private final List<SomaXpCategoryFilterVO> somaXpCategoryFilterVOS;

    public SomaXpCategoryFilterResultVO(List<SomaXpCategoryFilterVO> list, String str) {
        Intrinsics.checkNotNullParameter(list, "");
        this.somaXpCategoryFilterVOS = list;
        this.query = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpCategoryFilterResultVO(List list, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 125;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            list = CollectionsKt.emptyList();
            int i4 = ColorUtils + 69;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 2;
            }
        }
        this(list, (i & 2) != 0 ? null : str);
    }

    public final String toString() {
        int i = 2 % 2;
        List<SomaXpCategoryFilterVO> list = this.somaXpCategoryFilterVOS;
        String str = this.query;
        StringBuilder sb = new StringBuilder("SomaXpCategoryFilterResultVO(somaXpCategoryFilterVOS=");
        sb.append(list);
        sb.append(", query=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.somaXpCategoryFilterVOS.hashCode();
            throw null;
        }
        int iHashCode2 = this.somaXpCategoryFilterVOS.hashCode();
        String str = this.query;
        if (str == null) {
            int i3 = ColorUtils + 23;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return (iHashCode2 * 31) + iHashCode;
    }

    public final List<SomaXpCategoryFilterVO> getSomaXpCategoryFilterVOS() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 29;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<SomaXpCategoryFilterVO> list = this.somaXpCategoryFilterVOS;
        int i5 = i2 + 113;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 32 / 0;
        }
        return list;
    }

    public final String getQuery() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.query;
        if (i3 == 0) {
            int i4 = 94 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaXpCategoryFilterResultVO)) {
            int i2 = ColorUtilsCompanion + 101;
            ColorUtils = i2 % 128;
            return i2 % 2 != 0;
        }
        SomaXpCategoryFilterResultVO somaXpCategoryFilterResultVO = (SomaXpCategoryFilterResultVO) other;
        if (!Intrinsics.areEqual(this.somaXpCategoryFilterVOS, somaXpCategoryFilterResultVO.somaXpCategoryFilterVOS)) {
            int i3 = ColorUtils + 117;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.query, somaXpCategoryFilterResultVO.query)) {
            return true;
        }
        int i5 = ColorUtils + 5;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final SomaXpCategoryFilterResultVO copy(List<SomaXpCategoryFilterVO> somaXpCategoryFilterVOS, String query) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCategoryFilterVOS, "");
        SomaXpCategoryFilterResultVO somaXpCategoryFilterResultVO = new SomaXpCategoryFilterResultVO(somaXpCategoryFilterVOS, query);
        int i2 = ColorUtils + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return somaXpCategoryFilterResultVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.query;
        int i4 = i3 + 7;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 55 / 0;
        }
        return str;
    }

    public final List<SomaXpCategoryFilterVO> component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.somaXpCategoryFilterVOS;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SomaXpCategoryFilterResultVO copy$default(SomaXpCategoryFilterResultVO somaXpCategoryFilterResultVO, List list, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            list = somaXpCategoryFilterResultVO.somaXpCategoryFilterVOS;
        }
        if ((i & 2) != 0) {
            int i6 = i3 + 1;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str = somaXpCategoryFilterResultVO.query;
            int i8 = i3 + 1;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
        }
        return somaXpCategoryFilterResultVO.copy(list, str);
    }

    public SomaXpCategoryFilterResultVO() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}

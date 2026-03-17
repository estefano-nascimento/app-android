package br.com.xpinc.mobile.filters.simple;

import com.google.android.gms.actions.SearchIntents;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/filters/simple/SomaXpSimpleFilterResultVO;", "", "", "Lbr/com/xpinc/mobile/filters/simple/SomaXpSimpleFilterItemVO;", "chipsSelected", "", SearchIntents.EXTRA_QUERY, "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "copy", "(Ljava/util/List;Ljava/lang/String;)Lbr/com/xpinc/mobile/filters/simple/SomaXpSimpleFilterResultVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/util/List;", "getChipsSelected", "Ljava/lang/String;", "getQuery"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaXpSimpleFilterResultVO {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final List<SomaXpSimpleFilterItemVO> chipsSelected;
    private final String query;

    public SomaXpSimpleFilterResultVO(List<SomaXpSimpleFilterItemVO> list, String str) {
        Intrinsics.checkNotNullParameter(list, "");
        this.chipsSelected = list;
        this.query = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpSimpleFilterResultVO(List list, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
            int i2 = 2 % 2;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 47;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 125;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 4 % 5;
            } else {
                int i8 = 2 % 2;
            }
            str = null;
        }
        this(list, str);
    }

    public final String toString() {
        int i = 2 % 2;
        List<SomaXpSimpleFilterItemVO> list = this.chipsSelected;
        String str = this.query;
        StringBuilder sb = new StringBuilder("SomaXpSimpleFilterResultVO(chipsSelected=");
        sb.append(list);
        sb.append(", query=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 33;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int iHashCode = this.chipsSelected.hashCode();
        String str = this.query;
        if (str == null) {
            int i5 = FlutterError + 37;
            ColorUtilsCompanion = i5 % 128;
            i = i5 % 2 == 0 ? 1 : 0;
        } else {
            int iHashCode2 = str.hashCode();
            int i6 = FlutterError + 45;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 5 % 2;
            }
            i = iHashCode2;
        }
        return (iHashCode * 31) + i;
    }

    public final String getQuery() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.query;
        int i5 = i3 + 61;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<SomaXpSimpleFilterItemVO> getChipsSelected() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 49;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<SomaXpSimpleFilterItemVO> list = this.chipsSelected;
        int i5 = i2 + 31;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterResultVO) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r2 = r2 + 53;
        br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterResultVO.FlutterError = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterResultVO) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.chipsSelected, r6.chipsSelected) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.query, r6.query) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterResultVO.FlutterError
            int r1 = r1 + 7
            int r2 = r1 % 128
            br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterResultVO.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L16
            r1 = 88
            int r1 = r1 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterResultVO
            if (r1 != 0) goto L25
            int r2 = r2 + 53
            int r6 = r2 % 128
            br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterResultVO.FlutterError = r6
            int r2 = r2 % r0
            return r4
        L25:
            br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterResultVO r6 = (br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterResultVO) r6
            java.util.List<br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO> r0 = r5.chipsSelected
            java.util.List<br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO> r1 = r6.chipsSelected
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L32
            return r4
        L32:
            java.lang.String r0 = r5.query
            java.lang.String r6 = r6.query
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto L3d
            return r4
        L3d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterResultVO.equals(java.lang.Object):boolean");
    }

    public final SomaXpSimpleFilterResultVO copy(List<SomaXpSimpleFilterItemVO> chipsSelected, String query) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(chipsSelected, "");
        SomaXpSimpleFilterResultVO somaXpSimpleFilterResultVO = new SomaXpSimpleFilterResultVO(chipsSelected, query);
        int i2 = FlutterError + 101;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 95 / 0;
        }
        return somaXpSimpleFilterResultVO;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.query;
        int i5 = i3 + 107;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final List<SomaXpSimpleFilterItemVO> component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<SomaXpSimpleFilterItemVO> list = this.chipsSelected;
        int i5 = i3 + 109;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SomaXpSimpleFilterResultVO copy$default(SomaXpSimpleFilterResultVO somaXpSimpleFilterResultVO, List list, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            list = somaXpSimpleFilterResultVO.chipsSelected;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtilsCompanion + 91;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            str = somaXpSimpleFilterResultVO.query;
        }
        SomaXpSimpleFilterResultVO somaXpSimpleFilterResultVOCopy = somaXpSimpleFilterResultVO.copy(list, str);
        int i5 = FlutterError + 41;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return somaXpSimpleFilterResultVOCopy;
        }
        throw null;
    }

    public SomaXpSimpleFilterResultVO() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}

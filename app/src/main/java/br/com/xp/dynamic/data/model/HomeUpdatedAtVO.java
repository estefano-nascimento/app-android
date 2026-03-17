package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xp/dynamic/data/model/HomeUpdatedAtVO;", "", "", "title", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xp/dynamic/data/model/HomeUpdatedAtVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HomeUpdatedAtVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String title;

    @JsonCreator
    public HomeUpdatedAtVO(@JsonProperty("title") String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        StringBuilder sb = new StringBuilder("HomeUpdatedAtVO(title=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 32 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.title.hashCode();
        int i4 = ColorUtils + 121;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 7;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xp.dynamic.data.model.HomeUpdatedAtVO) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r1 = r1 + 61;
        br.com.xp.dynamic.data.model.HomeUpdatedAtVO.ColorUtils = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.title, ((br.com.xp.dynamic.data.model.HomeUpdatedAtVO) r6).title) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        r6 = br.com.xp.dynamic.data.model.HomeUpdatedAtVO.ColorUtilsCompanion + 5;
        br.com.xp.dynamic.data.model.HomeUpdatedAtVO.ColorUtils = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if ((r6 % 2) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        r6 = 13 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
    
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
            int r1 = br.com.xp.dynamic.data.model.HomeUpdatedAtVO.ColorUtilsCompanion
            int r2 = r1 + 33
            int r3 = r2 % 128
            br.com.xp.dynamic.data.model.HomeUpdatedAtVO.ColorUtils = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L16
            r2 = 51
            int r2 = r2 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r2 = r6 instanceof br.com.xp.dynamic.data.model.HomeUpdatedAtVO
            if (r2 != 0) goto L25
            int r1 = r1 + 61
            int r6 = r1 % 128
            br.com.xp.dynamic.data.model.HomeUpdatedAtVO.ColorUtils = r6
            int r1 = r1 % r0
            return r4
        L25:
            br.com.xp.dynamic.data.model.HomeUpdatedAtVO r6 = (br.com.xp.dynamic.data.model.HomeUpdatedAtVO) r6
            java.lang.String r1 = r5.title
            java.lang.String r6 = r6.title
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L40
            int r6 = br.com.xp.dynamic.data.model.HomeUpdatedAtVO.ColorUtilsCompanion
            int r6 = r6 + 5
            int r1 = r6 % 128
            br.com.xp.dynamic.data.model.HomeUpdatedAtVO.ColorUtils = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L3f
            r6 = 13
            int r6 = r6 / r4
        L3f:
            return r4
        L40:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.data.model.HomeUpdatedAtVO.equals(java.lang.Object):boolean");
    }

    public final HomeUpdatedAtVO copy(@JsonProperty("title") String title) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        HomeUpdatedAtVO homeUpdatedAtVO = new HomeUpdatedAtVO(title);
        int i2 = ColorUtilsCompanion + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return homeUpdatedAtVO;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 113;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 54 / 0;
        }
        return str;
    }

    public static /* synthetic */ HomeUpdatedAtVO copy$default(HomeUpdatedAtVO homeUpdatedAtVO, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 23;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                String str2 = homeUpdatedAtVO.title;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = homeUpdatedAtVO.title;
        }
        HomeUpdatedAtVO homeUpdatedAtVOCopy = homeUpdatedAtVO.copy(str);
        int i4 = ColorUtils + 73;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 30 / 0;
        }
        return homeUpdatedAtVOCopy;
    }
}

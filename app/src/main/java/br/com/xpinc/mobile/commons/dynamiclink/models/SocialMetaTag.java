package br.com.xpinc.mobile.commons.dynamiclink.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/mobile/commons/dynamiclink/models/SocialMetaTag;", "", "", "title", "description", "imageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/dynamiclink/models/SocialMetaTag;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getImageUrl"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SocialMetaTag {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final String description;
    private final String imageUrl;
    private final String title;

    public SocialMetaTag(String str, String str2, String str3) {
        this.title = str;
        this.description = str2;
        this.imageUrl = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SocialMetaTag(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            int i2 = ColorUtils;
            int i3 = i2 + 19;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 15;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            str2 = null;
        }
        if ((i & 4) != 0) {
            int i7 = ColorUtils + 3;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            str3 = null;
        }
        this(str, str2, str3);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.imageUrl;
        StringBuilder sb = new StringBuilder("SocialMetaTag(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", imageUrl=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 119;
        ColorUtilsCompanion = i2 % 128;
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
        int i2 = ColorUtils + 33;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int iHashCode2 = 0;
        if (str == null) {
            int i5 = i3 + 59;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.description;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.imageUrl;
        if (str3 != null) {
            int i7 = ColorUtils + 123;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            iHashCode2 = str3.hashCode();
        }
        return (((iHashCode * 31) + iHashCode3) * 31) + iHashCode2;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getImageUrl() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 11;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.imageUrl;
        int i5 = i2 + 55;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 33;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 62 / 0;
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002a, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        if ((r6 instanceof br.com.xpinc.mobile.commons.dynamiclink.models.SocialMetaTag) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        r6 = (br.com.xpinc.mobile.commons.dynamiclink.models.SocialMetaTag) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.title, r6.title) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.description, r6.description) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.imageUrl, r6.imageUrl) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0053, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r6 = r1 + 51;
        br.com.xpinc.mobile.commons.dynamiclink.models.SocialMetaTag.ColorUtilsCompanion = r6 % 128;
        r6 = r6 % 2;
        r1 = r1 + 73;
        br.com.xpinc.mobile.commons.dynamiclink.models.SocialMetaTag.ColorUtilsCompanion = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
    
        if ((r1 % 2) != 0) goto L11;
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
            int r1 = br.com.xpinc.mobile.commons.dynamiclink.models.SocialMetaTag.ColorUtils
            int r2 = r1 + 41
            int r3 = r2 % 128
            br.com.xpinc.mobile.commons.dynamiclink.models.SocialMetaTag.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L16
            r2 = 27
            int r2 = r2 / r4
            if (r5 != r6) goto L2b
            goto L18
        L16:
            if (r5 != r6) goto L2b
        L18:
            int r6 = r1 + 51
            int r2 = r6 % 128
            br.com.xpinc.mobile.commons.dynamiclink.models.SocialMetaTag.ColorUtilsCompanion = r2
            int r6 = r6 % r0
            int r1 = r1 + 73
            int r6 = r1 % 128
            br.com.xpinc.mobile.commons.dynamiclink.models.SocialMetaTag.ColorUtilsCompanion = r6
            int r1 = r1 % r0
            if (r1 != 0) goto L29
            return r3
        L29:
            r6 = 0
            throw r6
        L2b:
            boolean r0 = r6 instanceof br.com.xpinc.mobile.commons.dynamiclink.models.SocialMetaTag
            if (r0 != 0) goto L30
            return r4
        L30:
            br.com.xpinc.mobile.commons.dynamiclink.models.SocialMetaTag r6 = (br.com.xpinc.mobile.commons.dynamiclink.models.SocialMetaTag) r6
            java.lang.String r0 = r5.title
            java.lang.String r1 = r6.title
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L3d
            return r4
        L3d:
            java.lang.String r0 = r5.description
            java.lang.String r1 = r6.description
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L48
            return r4
        L48:
            java.lang.String r0 = r5.imageUrl
            java.lang.String r6 = r6.imageUrl
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto L53
            return r4
        L53:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.dynamiclink.models.SocialMetaTag.equals(java.lang.Object):boolean");
    }

    public final SocialMetaTag copy(String title, String description, String imageUrl) {
        int i = 2 % 2;
        SocialMetaTag socialMetaTag = new SocialMetaTag(title, description, imageUrl);
        int i2 = ColorUtilsCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return socialMetaTag;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 119;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.imageUrl;
        int i5 = i2 + 1;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 74 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 5;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.description;
        int i4 = i2 + 125;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 47;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.title;
            int i4 = 8 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 43;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ SocialMetaTag copy$default(SocialMetaTag socialMetaTag, String str, String str2, String str3, int i, Object obj) {
        String str4;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = socialMetaTag.title;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtils;
            int i4 = i3 + 87;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                str4 = socialMetaTag.description;
                int i5 = 10 / 0;
            } else {
                str4 = socialMetaTag.description;
            }
            int i6 = i3 + 107;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str2 = str4;
        }
        if ((i & 4) != 0) {
            str3 = socialMetaTag.imageUrl;
        }
        return socialMetaTag.copy(str, str2, str3);
    }

    public SocialMetaTag() {
        this(null, null, null, 7, null);
    }
}

package br.com.xpinc.soma.assetcard.components.vo;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015Jb\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b\"\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b#\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b$\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b%\u0010\u000eR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b\n\u0010\u0015"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardTitleStampIconVO;", "", "", "iconRef", "colorHex", "contentDescription", "title", "description", "iconTitle", "", "isIconFilled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardTitleStampIconVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIconRef", "getColorHex", "getContentDescription", "getTitle", "getDescription", "getIconTitle", "Ljava/lang/Boolean;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaAssetCardTitleStampIconVO {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String colorHex;
    private final String contentDescription;
    private final String description;
    private final String iconRef;
    private final String iconTitle;
    private final Boolean isIconFilled;
    private final String title;

    public SomaAssetCardTitleStampIconVO(String str, String str2, String str3, String str4, String str5, String str6, Boolean bool) {
        Intrinsics.checkNotNullParameter(str, "");
        this.iconRef = str;
        this.colorHex = str2;
        this.contentDescription = str3;
        this.title = str4;
        this.description = str5;
        this.iconTitle = str6;
        this.isIconFilled = bool;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaAssetCardTitleStampIconVO(String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        String str8;
        String str9;
        Boolean bool2;
        if ((i & 2) != 0) {
            int i2 = 2 % 2;
            str7 = null;
        } else {
            str7 = str2;
        }
        if ((i & 4) != 0) {
            int i3 = IsEnabledMessageCompanion + 83;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            str8 = null;
        } else {
            str8 = str3;
        }
        String str10 = (i & 8) != 0 ? null : str4;
        if ((i & 16) != 0) {
            int i5 = IsEnabledMessage + 9;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            str9 = null;
        } else {
            str9 = str5;
        }
        String str11 = (i & 32) == 0 ? str6 : null;
        if ((i & 64) != 0) {
            int i7 = IsEnabledMessage + 29;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            bool2 = Boolean.FALSE;
        } else {
            bool2 = bool;
        }
        this(str, str7, str8, str10, str9, str11, bool2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.iconRef;
        String str2 = this.colorHex;
        String str3 = this.contentDescription;
        String str4 = this.title;
        String str5 = this.description;
        String str6 = this.iconTitle;
        Boolean bool = this.isIconFilled;
        StringBuilder sb = new StringBuilder("SomaAssetCardTitleStampIconVO(iconRef=");
        sb.append(str);
        sb.append(", colorHex=");
        sb.append(str2);
        sb.append(", contentDescription=");
        sb.append(str3);
        sb.append(", title=");
        sb.append(str4);
        sb.append(", description=");
        sb.append(str5);
        sb.append(", iconTitle=");
        sb.append(str6);
        sb.append(", isIconFilled=");
        sb.append(bool);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final Boolean isIconFilled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Boolean bool = this.isIconFilled;
        int i5 = i3 + 103;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026 A[PHI: r1 r3
      0x0026: PHI (r1v20 int) = (r1v5 int), (r1v22 int) binds: [B:8:0x0022, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x0026: PHI (r3v3 java.lang.String) = (r3v0 java.lang.String), (r3v5 java.lang.String) binds: [B:8:0x0022, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024 A[PHI: r1
      0x0024: PHI (r1v6 int) = (r1v5 int), (r1v22 int) binds: [B:8:0x0022, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.soma.assetcard.components.vo.SomaAssetCardTitleStampIconVO.IsEnabledMessage
            int r1 = r1 + 55
            int r2 = r1 % 128
            br.com.xpinc.soma.assetcard.components.vo.SomaAssetCardTitleStampIconVO.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L1a
            java.lang.String r1 = r8.iconRef
            int r1 = r1.hashCode()
            java.lang.String r3 = r8.colorHex
            if (r3 != 0) goto L26
            goto L24
        L1a:
            java.lang.String r1 = r8.iconRef
            int r1 = r1.hashCode()
            java.lang.String r3 = r8.colorHex
            if (r3 != 0) goto L26
        L24:
            r3 = r2
            goto L2a
        L26:
            int r3 = r3.hashCode()
        L2a:
            java.lang.String r4 = r8.contentDescription
            if (r4 != 0) goto L30
            r4 = r2
            goto L34
        L30:
            int r4 = r4.hashCode()
        L34:
            java.lang.String r5 = r8.title
            if (r5 != 0) goto L3a
            r5 = r2
            goto L3e
        L3a:
            int r5 = r5.hashCode()
        L3e:
            java.lang.String r6 = r8.description
            if (r6 != 0) goto L4d
            int r6 = br.com.xpinc.soma.assetcard.components.vo.SomaAssetCardTitleStampIconVO.IsEnabledMessage
            int r6 = r6 + 63
            int r7 = r6 % 128
            br.com.xpinc.soma.assetcard.components.vo.SomaAssetCardTitleStampIconVO.IsEnabledMessageCompanion = r7
            int r6 = r6 % r0
            r0 = r2
            goto L51
        L4d:
            int r0 = r6.hashCode()
        L51:
            java.lang.String r6 = r8.iconTitle
            if (r6 != 0) goto L57
            r6 = r2
            goto L5b
        L57:
            int r6 = r6.hashCode()
        L5b:
            java.lang.Boolean r7 = r8.isIconFilled
            if (r7 == 0) goto L63
            int r2 = r7.hashCode()
        L63:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r1 = r1 * 31
            int r1 = r1 + r5
            int r1 = r1 * 31
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r1 = r1 + r6
            int r1 = r1 * 31
            int r1 = r1 + r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.assetcard.components.vo.SomaAssetCardTitleStampIconVO.hashCode():int");
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 5;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 95;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getIconTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 123;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.iconTitle;
        int i4 = i2 + 41;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getIconRef() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.iconRef;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.description;
            int i4 = 4 / 0;
        } else {
            str = this.description;
        }
        int i5 = i3 + 107;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getContentDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.contentDescription;
        int i4 = i3 + 61;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getColorHex() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.colorHex;
        if (i3 == 0) {
            int i4 = 13 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaAssetCardTitleStampIconVO)) {
            int i2 = IsEnabledMessageCompanion + 23;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        SomaAssetCardTitleStampIconVO somaAssetCardTitleStampIconVO = (SomaAssetCardTitleStampIconVO) other;
        if (!Intrinsics.areEqual(this.iconRef, somaAssetCardTitleStampIconVO.iconRef)) {
            int i4 = IsEnabledMessage + 5;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!Intrinsics.areEqual(this.colorHex, somaAssetCardTitleStampIconVO.colorHex)) {
            int i5 = IsEnabledMessageCompanion + 95;
            IsEnabledMessage = i5 % 128;
            return i5 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.contentDescription, somaAssetCardTitleStampIconVO.contentDescription)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.title, somaAssetCardTitleStampIconVO.title)) {
            int i6 = IsEnabledMessage + 91;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.description, somaAssetCardTitleStampIconVO.description) || !Intrinsics.areEqual(this.iconTitle, somaAssetCardTitleStampIconVO.iconTitle)) {
            return false;
        }
        if (Intrinsics.areEqual(this.isIconFilled, somaAssetCardTitleStampIconVO.isIconFilled)) {
            return true;
        }
        int i8 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final SomaAssetCardTitleStampIconVO copy(String iconRef, String colorHex, String contentDescription, String title, String description, String iconTitle, Boolean isIconFilled) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(iconRef, "");
        SomaAssetCardTitleStampIconVO somaAssetCardTitleStampIconVO = new SomaAssetCardTitleStampIconVO(iconRef, colorHex, contentDescription, title, description, iconTitle, isIconFilled);
        int i2 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return somaAssetCardTitleStampIconVO;
    }

    public final Boolean component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 71;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.isIconFilled;
        int i5 = i2 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 90 / 0;
        }
        return bool;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 125;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.iconTitle;
        int i5 = i2 + 41;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 65;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 119;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.contentDescription;
        int i4 = i2 + 125;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.colorHex;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.iconRef;
        int i5 = i3 + 69;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SomaAssetCardTitleStampIconVO copy$default(SomaAssetCardTitleStampIconVO somaAssetCardTitleStampIconVO, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, int i, Object obj) {
        String str7;
        String str8;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 97;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        String str9 = (i3 % 2 == 0 || (i & 1) == 0) ? str : somaAssetCardTitleStampIconVO.iconRef;
        if ((i & 2) != 0) {
            str7 = somaAssetCardTitleStampIconVO.colorHex;
            int i5 = i4 + 1;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 5 % 5;
            }
        } else {
            str7 = str2;
        }
        String str10 = (i & 4) != 0 ? somaAssetCardTitleStampIconVO.contentDescription : str3;
        String str11 = (i & 8) != 0 ? somaAssetCardTitleStampIconVO.title : str4;
        String str12 = (i & 16) != 0 ? somaAssetCardTitleStampIconVO.description : str5;
        if ((i & 32) != 0) {
            str8 = somaAssetCardTitleStampIconVO.iconTitle;
            int i7 = IsEnabledMessageCompanion + 111;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        } else {
            str8 = str6;
        }
        return somaAssetCardTitleStampIconVO.copy(str9, str7, str10, str11, str12, str8, (i & 64) != 0 ? somaAssetCardTitleStampIconVO.isIconFilled : bool);
    }
}

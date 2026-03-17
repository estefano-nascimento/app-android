package br.com.xpinc.soma.assetcard.components.vo;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardBodyItemInfoVO;", "", "", "title", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardBodyItemInfoVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaAssetCardBodyItemInfoVO {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final String description;
    private final String title;

    public SomaAssetCardBodyItemInfoVO(String str, String str2) {
        this.title = str;
        this.description = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        StringBuilder sb = new StringBuilder("SomaAssetCardBodyItemInfoVO(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 39;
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
        String str = this.title;
        int iHashCode2 = 0;
        if (str == null) {
            int i2 = ColorUtils + 117;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.description;
        if (str2 != null) {
            int i4 = IsEnabledMessage + 5;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = str2.hashCode();
            int i6 = ColorUtils + 17;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        return (iHashCode * 31) + iHashCode2;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 119;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.description;
        if (i3 != 0) {
            int i4 = 17 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 55;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof SomaAssetCardBodyItemInfoVO)) {
            return false;
        }
        SomaAssetCardBodyItemInfoVO somaAssetCardBodyItemInfoVO = (SomaAssetCardBodyItemInfoVO) other;
        if (!Intrinsics.areEqual(this.title, somaAssetCardBodyItemInfoVO.title)) {
            return false;
        }
        if (Intrinsics.areEqual(this.description, somaAssetCardBodyItemInfoVO.description)) {
            return true;
        }
        int i4 = ColorUtils + 29;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final SomaAssetCardBodyItemInfoVO copy(String title, String description) {
        int i = 2 % 2;
        SomaAssetCardBodyItemInfoVO somaAssetCardBodyItemInfoVO = new SomaAssetCardBodyItemInfoVO(title, description);
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 97 / 0;
        }
        return somaAssetCardBodyItemInfoVO;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.description;
            int i4 = 10 / 0;
        } else {
            str = this.description;
        }
        int i5 = i3 + 13;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 38 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        throw null;
    }

    public static /* synthetic */ SomaAssetCardBodyItemInfoVO copy$default(SomaAssetCardBodyItemInfoVO somaAssetCardBodyItemInfoVO, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 95;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i6 = i3 + 121;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                String str3 = somaAssetCardBodyItemInfoVO.title;
                throw null;
            }
            str = somaAssetCardBodyItemInfoVO.title;
        }
        if ((i & 2) != 0) {
            int i7 = i3 + 57;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0) {
                String str4 = somaAssetCardBodyItemInfoVO.description;
                obj2.hashCode();
                throw null;
            }
            str2 = somaAssetCardBodyItemInfoVO.description;
        }
        SomaAssetCardBodyItemInfoVO somaAssetCardBodyItemInfoVOCopy = somaAssetCardBodyItemInfoVO.copy(str, str2);
        int i8 = IsEnabledMessage + 15;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
        return somaAssetCardBodyItemInfoVOCopy;
    }
}

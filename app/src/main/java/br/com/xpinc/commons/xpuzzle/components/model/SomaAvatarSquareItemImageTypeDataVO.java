package br.com.xpinc.commons.xpuzzle.components.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\f\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemImageTypeDataVO;", "", "", "icon", "iconColor", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemImageTypeDataVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIcon", "getIconColor", "getUrl"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaAvatarSquareItemImageTypeDataVO {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String icon;
    private final String iconColor;
    private final String url;

    public SomaAvatarSquareItemImageTypeDataVO(@JsonProperty("icon") String str, @JsonProperty("iconColor") String str2, @JsonProperty("url") String str3) {
        this.icon = str;
        this.iconColor = str2;
        this.url = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaAvatarSquareItemImageTypeDataVO(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError + 69;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i4 = FlutterError + 11;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str2 = null;
        }
        if ((i & 4) != 0) {
            int i7 = FlutterError + 97;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            str3 = null;
        }
        this(str, str2, str3);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.icon;
        String str2 = this.iconColor;
        String str3 = this.url;
        StringBuilder sb = new StringBuilder("SomaAvatarSquareItemImageTypeDataVO(icon=");
        sb.append(str);
        sb.append(", iconColor=");
        sb.append(str2);
        sb.append(", url=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c A[PHI: r1 r3
      0x001c: PHI (r1v11 java.lang.String) = (r1v4 java.lang.String), (r1v13 java.lang.String) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]
      0x001c: PHI (r3v8 int) = (r3v0 int), (r3v9 int) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a A[PHI: r3
      0x001a: PHI (r3v1 int) = (r3v0 int), (r3v9 int) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemImageTypeDataVO.FlutterError
            int r1 = r1 + 37
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemImageTypeDataVO.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L15
            java.lang.String r1 = r6.icon
            r3 = 1
            if (r1 != 0) goto L1c
            goto L1a
        L15:
            java.lang.String r1 = r6.icon
            r3 = r2
            if (r1 != 0) goto L1c
        L1a:
            r1 = r2
            goto L20
        L1c:
            int r1 = r1.hashCode()
        L20:
            java.lang.String r4 = r6.iconColor
            if (r4 != 0) goto L2e
            int r4 = br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemImageTypeDataVO.IsEnabledMessage
            int r4 = r4 + 39
            int r5 = r4 % 128
            br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemImageTypeDataVO.FlutterError = r5
            int r4 = r4 % r0
            goto L32
        L2e:
            int r2 = r4.hashCode()
        L32:
            java.lang.String r4 = r6.url
            if (r4 == 0) goto L43
            int r3 = br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemImageTypeDataVO.IsEnabledMessage
            int r3 = r3 + 27
            int r5 = r3 % 128
            br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemImageTypeDataVO.FlutterError = r5
            int r3 = r3 % r0
            int r3 = r4.hashCode()
        L43:
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r1 = r1 * 31
            int r1 = r1 + r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemImageTypeDataVO.hashCode():int");
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.url;
        int i5 = i2 + 45;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getIconColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 79;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.iconColor;
        int i5 = i2 + 23;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.icon;
        int i4 = i3 + 63;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 91;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof SomaAvatarSquareItemImageTypeDataVO)) {
            int i3 = FlutterError + 81;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        SomaAvatarSquareItemImageTypeDataVO somaAvatarSquareItemImageTypeDataVO = (SomaAvatarSquareItemImageTypeDataVO) other;
        if (Intrinsics.areEqual(this.icon, somaAvatarSquareItemImageTypeDataVO.icon)) {
            return Intrinsics.areEqual(this.iconColor, somaAvatarSquareItemImageTypeDataVO.iconColor) && Intrinsics.areEqual(this.url, somaAvatarSquareItemImageTypeDataVO.url);
        }
        int i5 = IsEnabledMessage + 43;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final SomaAvatarSquareItemImageTypeDataVO copy(@JsonProperty("icon") String icon, @JsonProperty("iconColor") String iconColor, @JsonProperty("url") String url) {
        int i = 2 % 2;
        SomaAvatarSquareItemImageTypeDataVO somaAvatarSquareItemImageTypeDataVO = new SomaAvatarSquareItemImageTypeDataVO(icon, iconColor, url);
        int i2 = FlutterError + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return somaAvatarSquareItemImageTypeDataVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.url;
        int i4 = i3 + 57;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 40 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.iconColor;
        if (i3 == 0) {
            int i4 = 70 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.icon;
        int i5 = i3 + 51;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ SomaAvatarSquareItemImageTypeDataVO copy$default(SomaAvatarSquareItemImageTypeDataVO somaAvatarSquareItemImageTypeDataVO, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 115;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 59;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str = somaAvatarSquareItemImageTypeDataVO.icon;
        }
        if ((i & 2) != 0) {
            int i8 = i3 + 79;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            str2 = somaAvatarSquareItemImageTypeDataVO.iconColor;
        }
        if ((i & 4) != 0) {
            str3 = somaAvatarSquareItemImageTypeDataVO.url;
        }
        return somaAvatarSquareItemImageTypeDataVO.copy(str, str2, str3);
    }

    public SomaAvatarSquareItemImageTypeDataVO() {
        this(null, null, null, 7, null);
    }
}

package br.com.xpinc.commons.xpuzzle.components.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ@\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/IllustrationVO;", "", "", "illustration", "icon", "iconColor", "alignment", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/commons/xpuzzle/components/model/IllustrationVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIllustration", "getIcon", "getIconColor", "getAlignment"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class IllustrationVO {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String alignment;
    private final String icon;
    private final String iconColor;
    private final String illustration;

    public IllustrationVO(@JsonProperty("illustration") String str, @JsonProperty("icon") String str2, @JsonProperty("iconColor") String str3, @JsonProperty("alignment") String str4) {
        this.illustration = str;
        this.icon = str2;
        this.iconColor = str3;
        this.alignment = str4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ IllustrationVO(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            int i2 = ColorUtils + 123;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str2 = null;
        }
        str3 = (i & 4) != 0 ? null : str3;
        if ((i & 8) != 0) {
            int i5 = IsEnabledMessage;
            int i6 = i5 + 27;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            int i8 = i5 + 37;
            ColorUtils = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 2 % 2;
            }
            str4 = null;
        }
        this(str, str2, str3, str4);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.illustration;
        String str2 = this.icon;
        String str3 = this.iconColor;
        String str4 = this.alignment;
        StringBuilder sb = new StringBuilder("IllustrationVO(illustration=");
        sb.append(str);
        sb.append(", icon=");
        sb.append(str2);
        sb.append(", iconColor=");
        sb.append(str3);
        sb.append(", alignment=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 19 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.illustration;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        String str2 = this.icon;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.iconColor;
        if (str3 == null) {
            int i4 = IsEnabledMessage + 41;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str3.hashCode();
        }
        String str4 = this.alignment;
        return (((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode) * 31) + (str4 != null ? str4.hashCode() : 0);
    }

    public final String getIllustration() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.illustration;
        if (i3 != 0) {
            int i4 = 48 / 0;
        }
        return str;
    }

    public final String getIconColor() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 27;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.iconColor;
            int i4 = 16 / 0;
        } else {
            str = this.iconColor;
        }
        int i5 = i2 + 75;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 2 / 0;
        }
        return str;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.icon;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAlignment() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.alignment;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 89;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof IllustrationVO)) {
            int i4 = IsEnabledMessage + 29;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        IllustrationVO illustrationVO = (IllustrationVO) other;
        if (!Intrinsics.areEqual(this.illustration, illustrationVO.illustration)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.icon, illustrationVO.icon)) {
            int i6 = IsEnabledMessage + 29;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.iconColor, illustrationVO.iconColor)) {
            int i8 = IsEnabledMessage + 93;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.alignment, illustrationVO.alignment)) {
            return true;
        }
        int i10 = ColorUtils + 33;
        IsEnabledMessage = i10 % 128;
        return i10 % 2 != 0;
    }

    public final IllustrationVO copy(@JsonProperty("illustration") String illustration, @JsonProperty("icon") String icon, @JsonProperty("iconColor") String iconColor, @JsonProperty("alignment") String alignment) {
        int i = 2 % 2;
        IllustrationVO illustrationVO = new IllustrationVO(illustration, icon, iconColor, alignment);
        int i2 = IsEnabledMessage + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return illustrationVO;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.alignment;
        int i5 = i3 + 23;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.iconColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.icon;
            int i4 = 42 / 0;
        } else {
            str = this.icon;
        }
        int i5 = i3 + 33;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.illustration;
        int i5 = i3 + 97;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ IllustrationVO copy$default(IllustrationVO illustrationVO, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 49;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 115;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str = illustrationVO.illustration;
        }
        if ((i & 2) != 0) {
            str2 = illustrationVO.icon;
        }
        if ((i & 4) != 0) {
            str3 = illustrationVO.iconColor;
        }
        if ((i & 8) != 0) {
            int i8 = i4 + 41;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            str4 = illustrationVO.alignment;
        }
        return illustrationVO.copy(str, str2, str3, str4);
    }

    public IllustrationVO() {
        this(null, null, null, null, 15, null);
    }
}

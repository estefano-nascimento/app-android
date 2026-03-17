package br.com.xpinc.commons.xpuzzle.components.model;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJX\u0010\u0012\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b!\u0010\fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\"\u0010\f"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaBannerImageChipVO;", "", "", "description", "descriptionColor", "icon", "radius", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "iconColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/commons/xpuzzle/components/model/SomaBannerImageChipVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDescription", "getDescriptionColor", "getIcon", "getRadius", "getBackgroundColor", "getIconColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaBannerImageChipVO {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String backgroundColor;
    private final String description;
    private final String descriptionColor;
    private final String icon;
    private final String iconColor;
    private final String radius;

    public SomaBannerImageChipVO(@JsonProperty("description") String str, @JsonProperty("descriptionColor") String str2, @JsonProperty("icon") String str3, @JsonProperty("radius") String str4, @JsonProperty(TtmlNode.ATTR_TTS_BACKGROUND_COLOR) String str5, @JsonProperty("iconColor") String str6) {
        this.description = str;
        this.descriptionColor = str2;
        this.icon = str3;
        this.radius = str4;
        this.backgroundColor = str5;
        this.iconColor = str6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaBannerImageChipVO(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        String str8;
        String str9 = null;
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 125;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str = null;
        }
        String str10 = (i & 2) != 0 ? null : str2;
        String str11 = (i & 4) != 0 ? null : str3;
        if ((i & 8) != 0) {
            int i5 = 2 % 2;
            str7 = null;
        } else {
            str7 = str4;
        }
        if ((i & 16) != 0) {
            int i6 = ColorUtils + 63;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str8 = null;
        } else {
            str8 = str5;
        }
        if ((i & 32) != 0) {
            int i8 = IsEnabledMessageCompanion + 61;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
        } else {
            str9 = str6;
        }
        this(str, str10, str11, str7, str8, str9);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.description;
        String str2 = this.descriptionColor;
        String str3 = this.icon;
        String str4 = this.radius;
        String str5 = this.backgroundColor;
        String str6 = this.iconColor;
        StringBuilder sb = new StringBuilder("SomaBannerImageChipVO(description=");
        sb.append(str);
        sb.append(", descriptionColor=");
        sb.append(str2);
        sb.append(", icon=");
        sb.append(str3);
        sb.append(", radius=");
        sb.append(str4);
        sb.append(", backgroundColor=");
        sb.append(str5);
        sb.append(", iconColor=");
        sb.append(str6);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 15;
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
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        String str = this.description;
        int iHashCode4 = 0;
        int iHashCode5 = str == null ? 0 : str.hashCode();
        String str2 = this.descriptionColor;
        if (str2 == null) {
            int i2 = ColorUtils + 67;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
        }
        String str3 = this.icon;
        if (str3 == null) {
            int i4 = IsEnabledMessageCompanion + 61;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str3.hashCode();
        }
        String str4 = this.radius;
        if (str4 == null) {
            int i6 = ColorUtils + 47;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 4 / 4;
            }
            iHashCode3 = 0;
        } else {
            iHashCode3 = str4.hashCode();
        }
        String str5 = this.backgroundColor;
        int iHashCode6 = str5 == null ? 0 : str5.hashCode();
        String str6 = this.iconColor;
        Object obj = null;
        if (str6 != null) {
            int i8 = IsEnabledMessageCompanion + 65;
            ColorUtils = i8 % 128;
            if (i8 % 2 != 0) {
                str6.hashCode();
                throw null;
            }
            iHashCode4 = str6.hashCode();
        }
        int i9 = (((((((((iHashCode5 * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode6) * 31) + iHashCode4;
        int i10 = IsEnabledMessageCompanion + 39;
        ColorUtils = i10 % 128;
        if (i10 % 2 == 0) {
            return i9;
        }
        obj.hashCode();
        throw null;
    }

    public final String getRadius() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 107;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.radius;
        int i4 = i2 + 37;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getIconColor() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.iconColor;
        int i5 = i3 + 35;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 77;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.icon;
        int i5 = i2 + 81;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getDescriptionColor() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.descriptionColor;
        int i4 = i3 + 57;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.description;
        int i4 = i3 + 83;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getBackgroundColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.backgroundColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 65;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof SomaBannerImageChipVO)) {
            return false;
        }
        SomaBannerImageChipVO somaBannerImageChipVO = (SomaBannerImageChipVO) other;
        if (!(!Intrinsics.areEqual(this.description, somaBannerImageChipVO.description))) {
            if (!Intrinsics.areEqual(this.descriptionColor, somaBannerImageChipVO.descriptionColor)) {
                return false;
            }
            if (Intrinsics.areEqual(this.icon, somaBannerImageChipVO.icon)) {
                return !(Intrinsics.areEqual(this.radius, somaBannerImageChipVO.radius) ^ true) && Intrinsics.areEqual(this.backgroundColor, somaBannerImageChipVO.backgroundColor) && Intrinsics.areEqual(this.iconColor, somaBannerImageChipVO.iconColor);
            }
            int i4 = ColorUtils + 117;
            IsEnabledMessageCompanion = i4 % 128;
            return i4 % 2 == 0;
        }
        int i5 = ColorUtils;
        int i6 = i5 + 73;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        int i8 = i5 + 9;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final SomaBannerImageChipVO copy(@JsonProperty("description") String description, @JsonProperty("descriptionColor") String descriptionColor, @JsonProperty("icon") String icon, @JsonProperty("radius") String radius, @JsonProperty(TtmlNode.ATTR_TTS_BACKGROUND_COLOR) String backgroundColor, @JsonProperty("iconColor") String iconColor) {
        int i = 2 % 2;
        SomaBannerImageChipVO somaBannerImageChipVO = new SomaBannerImageChipVO(description, descriptionColor, icon, radius, backgroundColor, iconColor);
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return somaBannerImageChipVO;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.iconColor;
        int i4 = i2 + 69;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.backgroundColor;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.radius;
        int i5 = i3 + 19;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.icon;
        int i5 = i3 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.descriptionColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ SomaBannerImageChipVO copy$default(SomaBannerImageChipVO somaBannerImageChipVO, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = somaBannerImageChipVO.description;
        }
        String str7 = str;
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 35;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                String str8 = somaBannerImageChipVO.descriptionColor;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = somaBannerImageChipVO.descriptionColor;
        }
        String str9 = str2;
        if ((i & 4) != 0) {
            str3 = somaBannerImageChipVO.icon;
        }
        String str10 = str3;
        if ((i & 8) != 0) {
            str4 = somaBannerImageChipVO.radius;
        }
        String str11 = str4;
        if ((i & 16) != 0) {
            int i4 = ColorUtils + 87;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            str5 = somaBannerImageChipVO.backgroundColor;
        }
        String str12 = str5;
        if ((i & 32) != 0) {
            str6 = somaBannerImageChipVO.iconColor;
        }
        return somaBannerImageChipVO.copy(str7, str9, str10, str11, str12, str6);
    }

    public SomaBannerImageChipVO() {
        this(null, null, null, null, null, null, 63, null);
    }
}

package br.com.xp.dynamic.data.model;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B7\b\u0007\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ>\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xp/dynamic/data/model/IconVO;", "", "", "icon", "type", TtmlNode.ATTR_TTS_COLOR, "Lbr/com/xp/dynamic/data/model/TooltipVO;", "tooltip", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xp/dynamic/data/model/TooltipVO;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lbr/com/xp/dynamic/data/model/TooltipVO;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xp/dynamic/data/model/TooltipVO;)Lbr/com/xp/dynamic/data/model/IconVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIcon", "getType", "getColor", "Lbr/com/xp/dynamic/data/model/TooltipVO;", "getTooltip"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class IconVO {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final String color;
    private final String icon;
    private final TooltipVO tooltip;
    private final String type;

    @JsonCreator
    public IconVO(@JsonProperty("icon") String str, @JsonProperty("type") String str2, @JsonProperty(TtmlNode.ATTR_TTS_COLOR) String str3, @JsonProperty("tooltip") TooltipVO tooltipVO) {
        Intrinsics.checkNotNullParameter(str, "");
        this.icon = str;
        this.type = str2;
        this.color = str3;
        this.tooltip = tooltipVO;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ IconVO(String str, String str2, String str3, TooltipVO tooltipVO, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i & 1) != 0 ? "" : str;
        Object obj = null;
        str2 = (i & 2) != 0 ? null : str2;
        if ((i & 4) != 0) {
            int i2 = IsEnabledMessage + 71;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            str3 = null;
        }
        if ((i & 8) != 0) {
            int i4 = ColorUtils + 111;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 91 / 0;
            }
            int i6 = 2 % 2;
            tooltipVO = null;
        }
        this(str, str2, str3, tooltipVO);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.icon;
        String str2 = this.type;
        String str3 = this.color;
        TooltipVO tooltipVO = this.tooltip;
        StringBuilder sb = new StringBuilder("IconVO(icon=");
        sb.append(str);
        sb.append(", type=");
        sb.append(str2);
        sb.append(", color=");
        sb.append(str3);
        sb.append(", tooltip=");
        sb.append(tooltipVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.icon.hashCode();
        String str = this.type;
        int iHashCode3 = 0;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        String str2 = this.color;
        if (str2 == null) {
            int i2 = IsEnabledMessage + 45;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
        }
        TooltipVO tooltipVO = this.tooltip;
        if (tooltipVO != null) {
            int i4 = ColorUtils + 69;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                tooltipVO.hashCode();
                throw null;
            }
            iHashCode3 = tooltipVO.hashCode();
        }
        return (((((iHashCode2 * 31) + iHashCode4) * 31) + iHashCode) * 31) + iHashCode3;
    }

    public final String getType() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.type;
            int i4 = 36 / 0;
        } else {
            str = this.type;
        }
        int i5 = i3 + 67;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final TooltipVO getTooltip() {
        TooltipVO tooltipVO;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            tooltipVO = this.tooltip;
            int i4 = 43 / 0;
        } else {
            tooltipVO = this.tooltip;
        }
        int i5 = i3 + 3;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 66 / 0;
        }
        return tooltipVO;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 41;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.icon;
        int i5 = i2 + 9;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.color;
        int i5 = i3 + 41;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            int i4 = i2 + 27;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(other instanceof IconVO)) {
            return false;
        }
        IconVO iconVO = (IconVO) other;
        if (!Intrinsics.areEqual(this.icon, iconVO.icon) || !Intrinsics.areEqual(this.type, iconVO.type) || !Intrinsics.areEqual(this.color, iconVO.color)) {
            return false;
        }
        if (Intrinsics.areEqual(this.tooltip, iconVO.tooltip)) {
            return true;
        }
        int i6 = IsEnabledMessage + 27;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final IconVO copy(@JsonProperty("icon") String icon, @JsonProperty("type") String type, @JsonProperty(TtmlNode.ATTR_TTS_COLOR) String color, @JsonProperty("tooltip") TooltipVO tooltip) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(icon, "");
        IconVO iconVO = new IconVO(icon, type, color, tooltip);
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return iconVO;
    }

    public final TooltipVO component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 107;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        TooltipVO tooltipVO = this.tooltip;
        int i5 = i2 + 55;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return tooltipVO;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.color;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.type;
        int i5 = i2 + 17;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 39;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.icon;
        int i5 = i2 + 95;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 6 / 0;
        }
        return str;
    }

    public static /* synthetic */ IconVO copy$default(IconVO iconVO, String str, String str2, String str3, TooltipVO tooltipVO, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 9;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                str = iconVO.icon;
                int i4 = 58 / 0;
            } else {
                str = iconVO.icon;
            }
        }
        if ((i & 2) != 0) {
            str2 = iconVO.type;
        }
        if ((i & 4) != 0) {
            str3 = iconVO.color;
        }
        if ((i & 8) != 0) {
            int i5 = IsEnabledMessage + 119;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                TooltipVO tooltipVO2 = iconVO.tooltip;
                throw null;
            }
            tooltipVO = iconVO.tooltip;
        }
        return iconVO.copy(str, str2, str3, tooltipVO);
    }

    @JsonCreator
    public IconVO() {
        this(null, null, null, null, 15, null);
    }
}

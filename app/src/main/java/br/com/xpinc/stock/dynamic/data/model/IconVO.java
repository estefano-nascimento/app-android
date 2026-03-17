package br.com.xpinc.stock.dynamic.data.model;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B7\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ>\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/dynamic/data/model/IconVO;", "", "", "icon", "type", TtmlNode.ATTR_TTS_COLOR, "Lbr/com/xpinc/stock/dynamic/data/model/TooltipVO;", "tooltip", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/dynamic/data/model/TooltipVO;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lbr/com/xpinc/stock/dynamic/data/model/TooltipVO;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/dynamic/data/model/TooltipVO;)Lbr/com/xpinc/stock/dynamic/data/model/IconVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIcon", "getType", "getColor", "Lbr/com/xpinc/stock/dynamic/data/model/TooltipVO;", "getTooltip"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class IconVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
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
        int iHashCode2 = this.icon.hashCode();
        String str = this.type;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        String str2 = this.color;
        if (str2 == null) {
            int i2 = ColorUtils + 55;
            ColorUtilsCompanion = i2 % 128;
            iHashCode = i2 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = str2.hashCode();
        }
        TooltipVO tooltipVO = this.tooltip;
        int iHashCode4 = (((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode) * 31) + (tooltipVO != null ? tooltipVO.hashCode() : 0);
        int i3 = ColorUtils + 19;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode4;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.type;
        int i5 = i3 + 41;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TooltipVO getTooltip() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 91;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        TooltipVO tooltipVO = this.tooltip;
        int i5 = i2 + 75;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return tooltipVO;
    }

    public final String getIcon() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.icon;
            int i4 = 88 / 0;
        } else {
            str = this.icon;
        }
        int i5 = i2 + 21;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 93;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.color;
        int i5 = i2 + 97;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(!(other instanceof IconVO))) {
            IconVO iconVO = (IconVO) other;
            if (!Intrinsics.areEqual(this.icon, iconVO.icon)) {
                return false;
            }
            if (Intrinsics.areEqual(this.type, iconVO.type)) {
                return Intrinsics.areEqual(this.color, iconVO.color) && Intrinsics.areEqual(this.tooltip, iconVO.tooltip);
            }
            int i2 = ColorUtilsCompanion + 21;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        int i4 = ColorUtils + 91;
        int i5 = i4 % 128;
        ColorUtilsCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 71;
        ColorUtils = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final IconVO copy(@JsonProperty("icon") String icon, @JsonProperty("type") String type, @JsonProperty(TtmlNode.ATTR_TTS_COLOR) String color, @JsonProperty("tooltip") TooltipVO tooltip) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(icon, "");
        IconVO iconVO = new IconVO(icon, type, color, tooltip);
        int i2 = ColorUtils + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 2 / 0;
        }
        return iconVO;
    }

    public final TooltipVO component4() {
        TooltipVO tooltipVO;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 53;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            tooltipVO = this.tooltip;
            int i4 = 19 / 0;
        } else {
            tooltipVO = this.tooltip;
        }
        int i5 = i2 + 71;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return tooltipVO;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.color;
        int i5 = i3 + 57;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.type;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 9;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.icon;
        int i5 = i2 + 121;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ IconVO copy$default(IconVO iconVO, String str, String str2, String str3, TooltipVO tooltipVO, int i, Object obj) {
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 113;
            int i4 = i3 % 128;
            ColorUtils = i4;
            if (i3 % 2 != 0) {
                String str4 = iconVO.icon;
                obj2.hashCode();
                throw null;
            }
            str = iconVO.icon;
            int i5 = i4 + 111;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            int i7 = ColorUtilsCompanion + 21;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0) {
                String str5 = iconVO.type;
                obj2.hashCode();
                throw null;
            }
            str2 = iconVO.type;
        }
        if ((i & 4) != 0) {
            int i8 = ColorUtils + 39;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            str3 = iconVO.color;
        }
        if ((i & 8) != 0) {
            tooltipVO = iconVO.tooltip;
        }
        return iconVO.copy(str, str2, str3, tooltipVO);
    }
}

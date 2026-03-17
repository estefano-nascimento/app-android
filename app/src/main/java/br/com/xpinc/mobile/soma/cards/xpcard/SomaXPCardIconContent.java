package br.com.xpinc.mobile.soma.cards.xpcard;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0018\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0019\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u001a\u0010\u0013"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardIconContent;", "", "", "icon", "type", TtmlNode.ATTR_TTS_COLOR, "tintColor", "tooltip", "iconContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getIcon", "getType", "getColor", "getTintColor", "getTooltip", "getIconContentDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaXPCardIconContent {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String color;
    private final String icon;
    private final String iconContentDescription;
    private final String tintColor;
    private final String tooltip;
    private final String type;

    public SomaXPCardIconContent(String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.icon = str;
        this.type = str2;
        this.color = str3;
        this.tintColor = str4;
        this.tooltip = str5;
        this.iconContentDescription = str6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXPCardIconContent(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        String str8;
        if ((i & 8) != 0) {
            int i2 = IsEnabledMessage + 73;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            str7 = null;
        } else {
            str7 = str4;
        }
        if ((i & 32) != 0) {
            int i4 = IsEnabledMessage + 89;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 2;
            }
            str8 = null;
        } else {
            str8 = str6;
        }
        this(str, str2, str3, str7, str5, str8);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.icon;
        String str2 = this.type;
        String str3 = this.color;
        String str4 = this.tintColor;
        String str5 = this.tooltip;
        String str6 = this.iconContentDescription;
        StringBuilder sb = new StringBuilder("SomaXPCardIconContent(icon=");
        sb.append(str);
        sb.append(", type=");
        sb.append(str2);
        sb.append(", color=");
        sb.append(str3);
        sb.append(", tintColor=");
        sb.append(str4);
        sb.append(", tooltip=");
        sb.append(str5);
        sb.append(", iconContentDescription=");
        sb.append(str6);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 91;
        IsEnabledMessage = i2 % 128;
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
        int i2 = IsEnabledMessage + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode4 = this.icon.hashCode();
        int iHashCode5 = this.type.hashCode();
        String str = this.color;
        if (str == null) {
            int i4 = ColorUtils + 35;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.tintColor;
        if (str2 == null) {
            int i6 = ColorUtils + 57;
            IsEnabledMessage = i6 % 128;
            iHashCode2 = i6 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        String str3 = this.tooltip;
        if (str3 == null) {
            int i7 = ColorUtils + 87;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = str3.hashCode();
        }
        String str4 = this.iconContentDescription;
        return (((((((((iHashCode4 * 31) + iHashCode5) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (str4 != null ? str4.hashCode() : 0);
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.type;
        int i5 = i2 + 85;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 84 / 0;
        }
        return str;
    }

    public final String getTooltip() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.tooltip;
        if (i3 == 0) {
            int i4 = 66 / 0;
        }
        return str;
    }

    public final String getTintColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 113;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.tintColor;
        int i4 = i2 + 7;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getIconContentDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.iconContentDescription;
        int i4 = i3 + 65;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getIcon() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.icon;
            int i4 = 48 / 0;
        } else {
            str = this.icon;
        }
        int i5 = i3 + 79;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.color;
        }
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SomaXPCardIconContent)) {
            int i2 = ColorUtils + 67;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        SomaXPCardIconContent somaXPCardIconContent = (SomaXPCardIconContent) p0;
        if (!Intrinsics.areEqual(this.icon, somaXPCardIconContent.icon) || !Intrinsics.areEqual(this.type, somaXPCardIconContent.type) || !Intrinsics.areEqual(this.color, somaXPCardIconContent.color)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.tintColor, somaXPCardIconContent.tintColor)) {
            int i4 = IsEnabledMessage + 121;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.tooltip, somaXPCardIconContent.tooltip)) {
            int i6 = IsEnabledMessage + 115;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.iconContentDescription, somaXPCardIconContent.iconContentDescription)) {
            return true;
        }
        int i8 = IsEnabledMessage + 33;
        ColorUtils = i8 % 128;
        return i8 % 2 == 0;
    }
}

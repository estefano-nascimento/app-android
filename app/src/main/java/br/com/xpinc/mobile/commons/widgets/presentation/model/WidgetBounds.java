package br.com.xpinc.mobile.commons.widgets.presentation.model;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ@\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetBounds;", "", "", "bottom", "top", TtmlNode.LEFT, TtmlNode.RIGHT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetBounds;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getBottom", "getTop", "getLeft", "getRight"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WidgetBounds {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final String bottom;
    private final String left;
    private final String right;
    private final String top;

    public WidgetBounds(@JsonProperty("bottom") String str, @JsonProperty("top") String str2, @JsonProperty(TtmlNode.LEFT) String str3, @JsonProperty(TtmlNode.RIGHT) String str4) {
        this.bottom = str;
        this.top = str2;
        this.left = str3;
        this.right = str4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WidgetBounds(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 87;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessageCompanion + 109;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i6 = 2 % 2;
            str2 = null;
        }
        if ((i & 4) != 0) {
            int i7 = ColorUtils + 33;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            str3 = null;
        }
        this(str, str2, str3, (i & 8) != 0 ? null : str4);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.bottom;
        String str2 = this.top;
        String str3 = this.left;
        String str4 = this.right;
        StringBuilder sb = new StringBuilder("WidgetBounds(bottom=");
        sb.append(str);
        sb.append(", top=");
        sb.append(str2);
        sb.append(", left=");
        sb.append(str3);
        sb.append(", right=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.bottom;
        if (str == null) {
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i4 = ColorUtils + 81;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        String str2 = this.top;
        if (str2 == null) {
            int i6 = IsEnabledMessageCompanion + 27;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        String str3 = this.left;
        if (str3 == null) {
            int i8 = ColorUtils + 47;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = str3.hashCode();
        }
        String str4 = this.right;
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (str4 != null ? str4.hashCode() : 0);
    }

    public final String getTop() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 3;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.top;
        int i4 = i2 + 117;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getRight() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 5;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.right;
        int i5 = i2 + 79;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getLeft() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.left;
        int i5 = i3 + 59;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 53 / 0;
        }
        return str;
    }

    public final String getBottom() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.bottom;
        int i5 = i3 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 15;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof WidgetBounds)) {
            int i4 = IsEnabledMessageCompanion + 55;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 31 / 0;
            }
            return false;
        }
        WidgetBounds widgetBounds = (WidgetBounds) other;
        if (!Intrinsics.areEqual(this.bottom, widgetBounds.bottom) || !Intrinsics.areEqual(this.top, widgetBounds.top)) {
            return false;
        }
        if (Intrinsics.areEqual(this.left, widgetBounds.left)) {
            return Intrinsics.areEqual(this.right, widgetBounds.right);
        }
        int i6 = IsEnabledMessageCompanion + 27;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final WidgetBounds copy(@JsonProperty("bottom") String bottom, @JsonProperty("top") String top, @JsonProperty(TtmlNode.LEFT) String left, @JsonProperty(TtmlNode.RIGHT) String right) {
        int i = 2 % 2;
        WidgetBounds widgetBounds = new WidgetBounds(bottom, top, left, right);
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 92 / 0;
        }
        return widgetBounds;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 19;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.right;
        int i5 = i2 + 11;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 87;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.left;
        int i5 = i2 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 59;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.top;
        int i5 = i2 + 125;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.bottom;
        int i5 = i2 + 45;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 53 / 0;
        }
        return str;
    }

    public static /* synthetic */ WidgetBounds copy$default(WidgetBounds widgetBounds, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 109;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 43;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = widgetBounds.bottom;
        }
        Object obj2 = null;
        if ((i & 2) != 0) {
            int i8 = IsEnabledMessageCompanion + 117;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                String str5 = widgetBounds.top;
                obj2.hashCode();
                throw null;
            }
            str2 = widgetBounds.top;
        }
        if ((i & 4) != 0) {
            int i9 = ColorUtils + 91;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                String str6 = widgetBounds.left;
                throw null;
            }
            str3 = widgetBounds.left;
        }
        if ((i & 8) != 0) {
            str4 = widgetBounds.right;
        }
        WidgetBounds widgetBoundsCopy = widgetBounds.copy(str, str2, str3, str4);
        int i10 = ColorUtils + 47;
        IsEnabledMessageCompanion = i10 % 128;
        if (i10 % 2 == 0) {
            return widgetBoundsCopy;
        }
        throw null;
    }

    public WidgetBounds() {
        this(null, null, null, null, 15, null);
    }
}

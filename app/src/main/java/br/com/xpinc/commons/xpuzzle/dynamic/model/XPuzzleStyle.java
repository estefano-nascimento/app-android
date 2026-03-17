package br.com.xpinc.commons.xpuzzle.dynamic.model;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0010\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;", "", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleBounds;", "bounds", "", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleListStyle;", "list", "<init>", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleBounds;Ljava/lang/String;Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleListStyle;)V", "component1", "()Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleBounds;", "component2", "()Ljava/lang/String;", "component3", "()Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleListStyle;", "copy", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleBounds;Ljava/lang/String;Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleListStyle;)Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleBounds;", "getBounds", "Ljava/lang/String;", "getBackgroundColor", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleListStyle;", "getList"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XPuzzleStyle {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String backgroundColor;
    private final XPuzzleBounds bounds;
    private final XPuzzleListStyle list;

    public XPuzzleStyle(@JsonProperty("bounds") XPuzzleBounds xPuzzleBounds, @JsonProperty(TtmlNode.ATTR_TTS_BACKGROUND_COLOR) String str, @JsonProperty("list") XPuzzleListStyle xPuzzleListStyle) {
        this.bounds = xPuzzleBounds;
        this.backgroundColor = str;
        this.list = xPuzzleListStyle;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPuzzleStyle(XPuzzleBounds xPuzzleBounds, String str, XPuzzleListStyle xPuzzleListStyle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 37;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            xPuzzleBounds = null;
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtils + 3;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str = null;
        }
        if ((i & 4) != 0) {
            int i7 = IsEnabledMessage + 9;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            xPuzzleListStyle = null;
        }
        this(xPuzzleBounds, str, xPuzzleListStyle);
    }

    public final String toString() {
        int i = 2 % 2;
        XPuzzleBounds xPuzzleBounds = this.bounds;
        String str = this.backgroundColor;
        XPuzzleListStyle xPuzzleListStyle = this.list;
        StringBuilder sb = new StringBuilder("XPuzzleStyle(bounds=");
        sb.append(xPuzzleBounds);
        sb.append(", backgroundColor=");
        sb.append(str);
        sb.append(", list=");
        sb.append(xPuzzleListStyle);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        XPuzzleBounds xPuzzleBounds;
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0 ? (xPuzzleBounds = this.bounds) != null : (xPuzzleBounds = this.bounds) != null) {
            iHashCode = xPuzzleBounds.hashCode();
        } else {
            int i4 = i3 + 21;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        }
        String str = this.backgroundColor;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        XPuzzleListStyle xPuzzleListStyle = this.list;
        int iHashCode3 = (((iHashCode * 31) + iHashCode2) * 31) + (xPuzzleListStyle != null ? xPuzzleListStyle.hashCode() : 0);
        int i6 = IsEnabledMessage + 65;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 0 / 0;
        }
        return iHashCode3;
    }

    public final XPuzzleListStyle getList() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        XPuzzleListStyle xPuzzleListStyle = this.list;
        int i4 = i3 + 41;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return xPuzzleListStyle;
        }
        obj.hashCode();
        throw null;
    }

    public final XPuzzleBounds getBounds() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 39;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        XPuzzleBounds xPuzzleBounds = this.bounds;
        int i5 = i2 + 83;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return xPuzzleBounds;
    }

    public final String getBackgroundColor() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.backgroundColor;
        int i4 = i3 + 115;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 57;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof XPuzzleStyle)) {
            int i3 = IsEnabledMessage + 69;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        XPuzzleStyle xPuzzleStyle = (XPuzzleStyle) other;
        if (!Intrinsics.areEqual(this.bounds, xPuzzleStyle.bounds)) {
            return false;
        }
        if (Intrinsics.areEqual(this.backgroundColor, xPuzzleStyle.backgroundColor)) {
            return Intrinsics.areEqual(this.list, xPuzzleStyle.list);
        }
        int i5 = ColorUtils + 9;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final XPuzzleStyle copy(@JsonProperty("bounds") XPuzzleBounds bounds, @JsonProperty(TtmlNode.ATTR_TTS_BACKGROUND_COLOR) String backgroundColor, @JsonProperty("list") XPuzzleListStyle list) {
        int i = 2 % 2;
        XPuzzleStyle xPuzzleStyle = new XPuzzleStyle(bounds, backgroundColor, list);
        int i2 = ColorUtils + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return xPuzzleStyle;
        }
        throw null;
    }

    public final XPuzzleListStyle component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        XPuzzleListStyle xPuzzleListStyle = this.list;
        int i5 = i3 + 107;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return xPuzzleListStyle;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.backgroundColor;
        }
        throw null;
    }

    public final XPuzzleBounds component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 37;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        XPuzzleBounds xPuzzleBounds = this.bounds;
        int i5 = i2 + 117;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return xPuzzleBounds;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ XPuzzleStyle copy$default(XPuzzleStyle xPuzzleStyle, XPuzzleBounds xPuzzleBounds, String str, XPuzzleListStyle xPuzzleListStyle, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 105;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            xPuzzleBounds = xPuzzleStyle.bounds;
        }
        if ((i & 2) != 0) {
            str = xPuzzleStyle.backgroundColor;
            int i6 = i3 + 119;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 4) != 0) {
            xPuzzleListStyle = xPuzzleStyle.list;
        }
        return xPuzzleStyle.copy(xPuzzleBounds, str, xPuzzleListStyle);
    }

    public XPuzzleStyle() {
        this(null, null, null, 7, null);
    }
}

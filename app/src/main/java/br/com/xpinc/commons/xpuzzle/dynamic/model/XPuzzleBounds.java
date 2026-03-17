package br.com.xpinc.commons.xpuzzle.dynamic.model;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ@\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleBounds;", "", "", "bottom", "top", TtmlNode.LEFT, TtmlNode.RIGHT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleBounds;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getBottom", "getTop", "getLeft", "getRight"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XPuzzleBounds {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String bottom;
    private final String left;
    private final String right;
    private final String top;

    public XPuzzleBounds(@JsonProperty("bottom") String str, @JsonProperty("top") String str2, @JsonProperty(TtmlNode.LEFT) String str3, @JsonProperty(TtmlNode.RIGHT) String str4) {
        this.bottom = str;
        this.top = str2;
        this.left = str3;
        this.right = str4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPuzzleBounds(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        str = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            int i2 = FlutterError + 41;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            str2 = null;
        }
        if ((i & 4) != 0) {
            int i4 = FlutterError + 45;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            str3 = null;
        }
        if ((i & 8) != 0) {
            int i5 = FlutterError + 75;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str4 = null;
        }
        this(str, str2, str3, str4);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.bottom;
        String str2 = this.top;
        String str3 = this.left;
        String str4 = this.right;
        StringBuilder sb = new StringBuilder("XPuzzleBounds(bottom=");
        sb.append(str);
        sb.append(", top=");
        sb.append(str2);
        sb.append(", left=");
        sb.append(str3);
        sb.append(", right=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.bottom;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        String str2 = this.top;
        if (str2 == null) {
            int i4 = IsEnabledMessageCompanion + 73;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
        }
        String str3 = this.left;
        if (str3 == null) {
            int i6 = FlutterError + 97;
            int i7 = i6 % 128;
            IsEnabledMessageCompanion = i7;
            iHashCode2 = i6 % 2 == 0 ? 1 : 0;
            int i8 = i7 + 87;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
        } else {
            iHashCode2 = str3.hashCode();
        }
        String str4 = this.right;
        return (((((iHashCode3 * 31) + iHashCode) * 31) + iHashCode2) * 31) + (str4 != null ? str4.hashCode() : 0);
    }

    public final String getTop() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 93;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.top;
        int i5 = i2 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getRight() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.right;
        int i4 = i2 + 121;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getLeft() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.left;
        }
        throw null;
    }

    public final String getBottom() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 27;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.bottom;
        int i4 = i2 + 69;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 79 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 29;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            boolean z = i2 % 2 != 0;
            int i4 = i3 + 83;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return z;
        }
        if (!(other instanceof XPuzzleBounds)) {
            int i6 = IsEnabledMessageCompanion + 9;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        XPuzzleBounds xPuzzleBounds = (XPuzzleBounds) other;
        if (!Intrinsics.areEqual(this.bottom, xPuzzleBounds.bottom)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.top, xPuzzleBounds.top)) {
            int i8 = FlutterError + 97;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.left, xPuzzleBounds.left)) {
            return Intrinsics.areEqual(this.right, xPuzzleBounds.right);
        }
        int i10 = FlutterError + 81;
        IsEnabledMessageCompanion = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final XPuzzleBounds copy(@JsonProperty("bottom") String bottom, @JsonProperty("top") String top, @JsonProperty(TtmlNode.LEFT) String left, @JsonProperty(TtmlNode.RIGHT) String right) {
        int i = 2 % 2;
        XPuzzleBounds xPuzzleBounds = new XPuzzleBounds(bottom, top, left, right);
        int i2 = FlutterError + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 74 / 0;
        }
        return xPuzzleBounds;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.right;
        int i5 = i3 + 31;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.left;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.top;
        int i5 = i3 + 67;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.bottom;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ XPuzzleBounds copy$default(XPuzzleBounds xPuzzleBounds, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 87;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            str = xPuzzleBounds.bottom;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 87;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            str2 = xPuzzleBounds.top;
            if (i6 == 0) {
                int i7 = 77 / 0;
            }
        }
        if ((i & 4) != 0) {
            str3 = xPuzzleBounds.left;
        }
        if ((i & 8) != 0) {
            int i8 = IsEnabledMessageCompanion + 35;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                String str5 = xPuzzleBounds.right;
                throw null;
            }
            str4 = xPuzzleBounds.right;
        }
        XPuzzleBounds xPuzzleBoundsCopy = xPuzzleBounds.copy(str, str2, str3, str4);
        int i9 = IsEnabledMessageCompanion + 25;
        FlutterError = i9 % 128;
        if (i9 % 2 == 0) {
            return xPuzzleBoundsCopy;
        }
        throw null;
    }

    public XPuzzleBounds() {
        this(null, null, null, null, 15, null);
    }
}

package br.com.xpinc.commons.xpuzzle.dynamic.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0014J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0014J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJV\u0010\u001c\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00018\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b$\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b%\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010\u001b"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "", "", "id", "path", "data", "state", "tag", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;", "style", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Object;", "component4", "component5", "component6", "()Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;)Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "toString", "Ljava/lang/String;", "getId", "getPath", "Ljava/lang/Object;", "getData", "getState", "getTag", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;", "getStyle"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XPuzzleVO {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Object data;
    private final String id;
    private final String path;
    private final String state;
    private final XPuzzleStyle style;
    private final String tag;

    public XPuzzleVO(@JsonProperty("id") String str, @JsonProperty("path") String str2, @JsonProperty("data") Object obj, @JsonProperty("state") String str3, @JsonProperty("tag") String str4, @JsonProperty("style") XPuzzleStyle xPuzzleStyle) {
        Intrinsics.checkNotNullParameter(str, "");
        this.id = str;
        this.path = str2;
        this.data = obj;
        this.state = str3;
        this.tag = str4;
        this.style = xPuzzleStyle;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 119;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "");
        XPuzzleVO xPuzzleVO = (XPuzzleVO) other;
        if (!Intrinsics.areEqual(this.id, xPuzzleVO.id) || !Intrinsics.areEqual(this.path, xPuzzleVO.path)) {
            return false;
        }
        if (Intrinsics.areEqual(this.data, xPuzzleVO.data)) {
            return !(Intrinsics.areEqual(this.style, xPuzzleVO.style) ^ true);
        }
        int i4 = ColorUtils + 11;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 65 / 0;
        }
        return false;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int iHashCode = this.id.hashCode();
        String str = this.path;
        int iHashCode2 = 0;
        int iHashCode3 = str != null ? str.hashCode() : 0;
        Object obj = this.data;
        int iHashCode4 = obj != null ? obj.hashCode() : 0;
        XPuzzleStyle xPuzzleStyle = this.style;
        if (xPuzzleStyle != null) {
            int i2 = ColorUtils + 77;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                xPuzzleStyle.hashCode();
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            iHashCode2 = xPuzzleStyle.hashCode();
        }
        int i3 = (((((iHashCode * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode2;
        int i4 = FlutterError + 79;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return i3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.path;
        Object obj = this.data;
        String str3 = this.state;
        String str4 = this.tag;
        XPuzzleStyle xPuzzleStyle = this.style;
        StringBuilder sb = new StringBuilder("XPuzzleVO(id=");
        sb.append(str);
        sb.append(", path=");
        sb.append(str2);
        sb.append(", data=");
        sb.append(obj);
        sb.append(", state=");
        sb.append(str3);
        sb.append(", tag=");
        sb.append(str4);
        sb.append(", style=");
        sb.append(xPuzzleStyle);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final String getTag() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 89;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.tag;
        int i5 = i2 + 57;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final XPuzzleStyle getStyle() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 47;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        XPuzzleStyle xPuzzleStyle = this.style;
        int i5 = i2 + 21;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return xPuzzleStyle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getState() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.state;
        int i5 = i3 + 1;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 72 / 0;
        }
        return str;
    }

    public final String getPath() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 57;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.path;
        int i4 = i2 + 41;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 19;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 36 / 0;
        }
        return str;
    }

    public final Object getData() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Object obj = this.data;
        int i5 = i3 + 5;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return obj;
    }

    public final XPuzzleVO copy(@JsonProperty("id") String id, @JsonProperty("path") String path, @JsonProperty("data") Object data, @JsonProperty("state") String state, @JsonProperty("tag") String tag, @JsonProperty("style") XPuzzleStyle style) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        XPuzzleVO xPuzzleVO = new XPuzzleVO(id, path, data, state, tag, style);
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return xPuzzleVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final XPuzzleStyle component6() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 53;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        XPuzzleStyle xPuzzleStyle = this.style;
        int i5 = i2 + 35;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return xPuzzleStyle;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.tag;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.state;
        int i5 = i3 + 39;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 65 / 0;
        }
        return str;
    }

    public final Object component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 7;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Object obj = this.data;
        int i5 = i2 + 37;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return obj;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.path;
        if (i3 != 0) {
            int i4 = 59 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 97;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ XPuzzleVO copy$default(XPuzzleVO xPuzzleVO, String str, String str2, Object obj, String str3, String str4, XPuzzleStyle xPuzzleStyle, int i, Object obj2) {
        String str5;
        Object obj3;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 5;
        int i4 = i3 % 128;
        FlutterError = i4;
        String str6 = (i3 % 2 != 0 ? (i & 1) == 0 : (i & 1) == 0) ? str : xPuzzleVO.id;
        if ((i & 2) != 0) {
            int i5 = i4 + 45;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                String str7 = xPuzzleVO.path;
                throw null;
            }
            str5 = xPuzzleVO.path;
        } else {
            str5 = str2;
        }
        if ((i & 4) != 0) {
            int i6 = ColorUtils + 17;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                Object obj4 = xPuzzleVO.data;
                throw null;
            }
            obj3 = xPuzzleVO.data;
        } else {
            obj3 = obj;
        }
        return xPuzzleVO.copy(str6, str5, obj3, (i & 8) != 0 ? xPuzzleVO.state : str3, (i & 16) != 0 ? xPuzzleVO.tag : str4, (i & 32) != 0 ? xPuzzleVO.style : xPuzzleStyle);
    }
}

package br.com.xpinc.mobile.commons.widgets.domain.model;

import br.com.xpinc.mobile.commons.widgets.presentation.model.WidgetStyle;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J`\u0010\u0017\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b$\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b%\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00018\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b(\u0010\u000eR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b*\u0010\u0016"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/domain/model/WidgetVO;", "", "", "id", "tag", "state", "path", "data", "message", "Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetStyle;", "style", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetStyle;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/lang/Object;", "component6", "component7", "()Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetStyle;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetStyle;)Lbr/com/xpinc/mobile/commons/widgets/domain/model/WidgetVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getTag", "getState", "getPath", "Ljava/lang/Object;", "getData", "getMessage", "Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetStyle;", "getStyle"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WidgetVO {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Object data;
    private final String id;
    private final String message;
    private final String path;
    private final String state;
    private final WidgetStyle style;
    private final String tag;

    public WidgetVO(@JsonProperty("id") String str, @JsonProperty("tag") String str2, @JsonProperty("state") String str3, @JsonProperty("path") String str4, @JsonProperty("data") Object obj, @JsonProperty("message") String str5, @JsonProperty("style") WidgetStyle widgetStyle) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.id = str;
        this.tag = str2;
        this.state = str3;
        this.path = str4;
        this.data = obj;
        this.message = str5;
        this.style = widgetStyle;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WidgetVO(String str, String str2, String str3, String str4, Object obj, String str5, WidgetStyle widgetStyle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str6;
        Object obj2;
        String str7;
        String str8 = "";
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 105;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            str = "";
        }
        String str9 = (i & 2) != 0 ? null : str2;
        if ((i & 4) != 0) {
            int i3 = IsEnabledMessage + 23;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
        } else {
            str8 = str3;
        }
        if ((i & 8) != 0) {
            int i6 = 2 % 2;
            str6 = null;
        } else {
            str6 = str4;
        }
        if ((i & 16) != 0) {
            int i7 = IsEnabledMessage + 109;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 2 % 2;
            }
            obj2 = null;
        } else {
            obj2 = obj;
        }
        if ((i & 32) != 0) {
            int i9 = ColorUtils + 83;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 3 % 2;
            } else {
                int i11 = 2 % 2;
            }
            str7 = null;
        } else {
            str7 = str5;
        }
        this(str, str9, str8, str6, obj2, str7, (i & 64) == 0 ? widgetStyle : null);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.tag;
        String str3 = this.state;
        String str4 = this.path;
        Object obj = this.data;
        String str5 = this.message;
        WidgetStyle widgetStyle = this.style;
        StringBuilder sb = new StringBuilder("WidgetVO(id=");
        sb.append(str);
        sb.append(", tag=");
        sb.append(str2);
        sb.append(", state=");
        sb.append(str3);
        sb.append(", path=");
        sb.append(str4);
        sb.append(", data=");
        sb.append(obj);
        sb.append(", message=");
        sb.append(str5);
        sb.append(", style=");
        sb.append(widgetStyle);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        int iHashCode4 = this.id.hashCode();
        String str = this.tag;
        if (str == null) {
            int i2 = ColorUtils;
            int i3 = i2 + 111;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 21;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int iHashCode5 = this.state.hashCode();
        String str2 = this.path;
        if (str2 == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
            int i7 = ColorUtils + 5;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
        Object obj = this.data;
        if (obj == null) {
            int i9 = IsEnabledMessage + 9;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = obj.hashCode();
        }
        String str3 = this.message;
        int iHashCode6 = str3 == null ? 0 : str3.hashCode();
        WidgetStyle widgetStyle = this.style;
        int iHashCode7 = (((((((((((iHashCode4 * 31) + iHashCode) * 31) + iHashCode5) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode6) * 31) + (widgetStyle != null ? widgetStyle.hashCode() : 0);
        int i11 = IsEnabledMessage + 107;
        ColorUtils = i11 % 128;
        int i12 = i11 % 2;
        return iHashCode7;
    }

    public final String getTag() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            str = this.tag;
            int i4 = 97 / 0;
        } else {
            str = this.tag;
        }
        int i5 = i3 + 11;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final WidgetStyle getStyle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.style;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getState() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 37;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.state;
        int i5 = i2 + 99;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getPath() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.path;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.message;
        int i5 = i3 + 63;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 45 / 0;
        }
        return str;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.id;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Object getData() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 31;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Object obj = this.data;
        int i5 = i2 + 81;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return obj;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetVO)) {
            int i2 = ColorUtils;
            int i3 = i2 + 45;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 55;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        WidgetVO widgetVO = (WidgetVO) other;
        if (!Intrinsics.areEqual(this.id, widgetVO.id) || !Intrinsics.areEqual(this.tag, widgetVO.tag) || !Intrinsics.areEqual(this.state, widgetVO.state) || !Intrinsics.areEqual(this.path, widgetVO.path)) {
            return false;
        }
        if (Intrinsics.areEqual(this.data, widgetVO.data)) {
            return Intrinsics.areEqual(this.message, widgetVO.message) && Intrinsics.areEqual(this.style, widgetVO.style);
        }
        int i7 = ColorUtils;
        int i8 = i7 + 61;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        int i10 = i7 + 101;
        IsEnabledMessage = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final WidgetVO copy(@JsonProperty("id") String id, @JsonProperty("tag") String tag, @JsonProperty("state") String state, @JsonProperty("path") String path, @JsonProperty("data") Object data, @JsonProperty("message") String message, @JsonProperty("style") WidgetStyle style) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(state, "");
        WidgetVO widgetVO = new WidgetVO(id, tag, state, path, data, message, style);
        int i2 = ColorUtils + 37;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return widgetVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final WidgetStyle component7() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 85;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        WidgetStyle widgetStyle = this.style;
        int i5 = i2 + 65;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return widgetStyle;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 91;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.message;
        int i5 = i2 + 97;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Object component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Object obj = this.data;
        int i5 = i3 + 51;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 10 / 0;
        }
        return obj;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 105;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.path;
        int i5 = i2 + 77;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 1;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.state;
        int i5 = i2 + 119;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.tag;
            int i4 = 23 / 0;
        } else {
            str = this.tag;
        }
        int i5 = i3 + 117;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 9 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 111;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ WidgetVO copy$default(WidgetVO widgetVO, String str, String str2, String str3, String str4, Object obj, String str5, WidgetStyle widgetStyle, int i, Object obj2) {
        String str6;
        String str7;
        Object obj3;
        WidgetStyle widgetStyle2;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 49;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 != 0 ? (i & 1) == 0 : (i & 1) == 0) {
            str6 = str;
        } else {
            str6 = widgetVO.id;
            int i5 = i4 + 39;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        String str8 = (i & 2) != 0 ? widgetVO.tag : str2;
        String str9 = (i & 4) != 0 ? widgetVO.state : str3;
        if ((i & 8) != 0) {
            int i7 = IsEnabledMessage + 85;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                str7 = widgetVO.path;
                int i8 = 49 / 0;
            } else {
                str7 = widgetVO.path;
            }
        } else {
            str7 = str4;
        }
        if ((i & 16) != 0) {
            int i9 = IsEnabledMessage + 29;
            ColorUtils = i9 % 128;
            if (i9 % 2 == 0) {
                Object obj4 = widgetVO.data;
                throw null;
            }
            obj3 = widgetVO.data;
        } else {
            obj3 = obj;
        }
        String str10 = (i & 32) != 0 ? widgetVO.message : str5;
        if ((i & 64) != 0) {
            int i10 = IsEnabledMessage + 13;
            ColorUtils = i10 % 128;
            if (i10 % 2 == 0) {
                WidgetStyle widgetStyle3 = widgetVO.style;
                throw null;
            }
            widgetStyle2 = widgetVO.style;
        } else {
            widgetStyle2 = widgetStyle;
        }
        return widgetVO.copy(str6, str8, str9, str7, obj3, str10, widgetStyle2);
    }

    public WidgetVO() {
        this(null, null, null, null, null, null, null, 127, null);
    }
}

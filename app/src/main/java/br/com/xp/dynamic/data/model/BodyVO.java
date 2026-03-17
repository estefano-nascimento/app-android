package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xp/dynamic/data/model/BodyVO;", "", "", "name", "title", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/dynamic/data/model/BodyVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getName", "getTitle", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BodyVO {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String name;
    private final String title;
    private final String value;

    @JsonCreator
    public BodyVO(@JsonProperty("name") String str, @JsonProperty("title") String str2, @JsonProperty("value") String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.name = str;
        this.title = str2;
        this.value = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BodyVO(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 77;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            str = "";
        }
        if ((i & 2) != 0) {
            int i4 = 2 % 2;
            str2 = "";
        }
        if ((i & 4) != 0) {
            int i5 = ColorUtils + 45;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
            str3 = "";
        }
        this(str, str2, str3);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        String str2 = this.title;
        String str3 = this.value;
        StringBuilder sb = new StringBuilder("BodyVO(name=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", value=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 19;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.name.hashCode() * 31) + this.title.hashCode()) * 31) + this.value.hashCode();
        int i4 = ColorUtils + 73;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.value;
        if (i3 == 0) {
            int i4 = 6 / 0;
        }
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 53;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 73;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 53;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof BodyVO)) {
            return false;
        }
        BodyVO bodyVO = (BodyVO) other;
        if (!Intrinsics.areEqual(this.name, bodyVO.name)) {
            int i4 = ColorUtils + 1;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, bodyVO.title)) {
            int i6 = ColorUtils + 9;
            FlutterError = i6 % 128;
            return i6 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.value, bodyVO.value)) {
            return false;
        }
        int i7 = ColorUtils + 125;
        FlutterError = i7 % 128;
        if (i7 % 2 != 0) {
            return true;
        }
        throw null;
    }

    public final BodyVO copy(@JsonProperty("name") String name, @JsonProperty("title") String title, @JsonProperty("value") String value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(value, "");
        BodyVO bodyVO = new BodyVO(name, title, value);
        int i2 = FlutterError + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return bodyVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 67;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 71;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 111;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 103;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 59;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ BodyVO copy$default(BodyVO bodyVO, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 119;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                String str4 = bodyVO.name;
                throw null;
            }
            str = bodyVO.name;
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtils + 5;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            str2 = bodyVO.title;
        }
        if ((i & 4) != 0) {
            str3 = bodyVO.value;
        }
        return bodyVO.copy(str, str2, str3);
    }

    @JsonCreator
    public BodyVO() {
        this(null, null, null, 7, null);
    }
}

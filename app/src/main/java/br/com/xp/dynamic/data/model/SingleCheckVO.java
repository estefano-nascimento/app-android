package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B5\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ<\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001e\u0010\u000e"}, d2 = {"Lbr/com/xp/dynamic/data/model/SingleCheckVO;", "", "", "title", "value", "", "selected", "enabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Boolean;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lbr/com/xp/dynamic/data/model/SingleCheckVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getValue", "Ljava/lang/Boolean;", "getSelected", "getEnabled"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SingleCheckVO {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Boolean enabled;
    private final Boolean selected;
    private final String title;
    private final String value;

    @JsonCreator
    public SingleCheckVO(@JsonProperty("title") String str, @JsonProperty("value") String str2, @JsonProperty("selected") Boolean bool, @JsonProperty("enabled") Boolean bool2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.value = str2;
        this.selected = bool;
        this.enabled = bool2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.value;
        Boolean bool = this.selected;
        Boolean bool2 = this.enabled;
        StringBuilder sb = new StringBuilder("SingleCheckVO(title=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", selected=");
        sb.append(bool);
        sb.append(", enabled=");
        sb.append(bool2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 63;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.title.hashCode();
        int iHashCode3 = this.value.hashCode();
        Boolean bool = this.selected;
        if (bool == null) {
            int i4 = FlutterError + 35;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = bool.hashCode();
        }
        Boolean bool2 = this.enabled;
        return (((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode) * 31) + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 119;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 33;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 59;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 1 / 0;
        }
        return str;
    }

    public final Boolean getSelected() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.selected;
        int i5 = i2 + 91;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final Boolean getEnabled() {
        Boolean bool;
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            bool = this.enabled;
            int i4 = 38 / 0;
        } else {
            bool = this.enabled;
        }
        int i5 = i3 + 55;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return bool;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof SingleCheckVO)) {
            return false;
        }
        SingleCheckVO singleCheckVO = (SingleCheckVO) other;
        if (!Intrinsics.areEqual(this.title, singleCheckVO.title)) {
            int i3 = ColorUtils + 55;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 113;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 26 / 0;
            }
            return false;
        }
        if (!Intrinsics.areEqual(this.value, singleCheckVO.value)) {
            int i8 = FlutterError + 5;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                return false;
            }
            throw null;
        }
        if (Intrinsics.areEqual(this.selected, singleCheckVO.selected)) {
            return Intrinsics.areEqual(this.enabled, singleCheckVO.enabled);
        }
        int i9 = ColorUtils + 109;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final SingleCheckVO copy(@JsonProperty("title") String title, @JsonProperty("value") String value, @JsonProperty("selected") Boolean selected, @JsonProperty("enabled") Boolean enabled) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(value, "");
        SingleCheckVO singleCheckVO = new SingleCheckVO(title, value, selected, enabled);
        int i2 = ColorUtils + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return singleCheckVO;
    }

    public final Boolean component4() {
        Boolean bool;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            bool = this.enabled;
            int i4 = 65 / 0;
        } else {
            bool = this.enabled;
        }
        int i5 = i2 + 125;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return bool;
        }
        throw null;
    }

    public final Boolean component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 23;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.selected;
        int i5 = i2 + 27;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 115;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 25;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ SingleCheckVO copy$default(SingleCheckVO singleCheckVO, String str, String str2, Boolean bool, Boolean bool2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 91;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            str = singleCheckVO.title;
        }
        if ((i & 2) != 0) {
            str2 = singleCheckVO.value;
        }
        if ((i & 4) != 0) {
            int i5 = FlutterError;
            int i6 = i5 + 19;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            Boolean bool3 = singleCheckVO.selected;
            int i8 = i5 + 101;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            bool = bool3;
        }
        if ((i & 8) != 0) {
            bool2 = singleCheckVO.enabled;
        }
        return singleCheckVO.copy(str, str2, bool, bool2);
    }
}

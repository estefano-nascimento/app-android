package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B)\b\u0007\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ0\u0010\f\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xp/dynamic/data/model/LinkedAccountItemVO;", "", "", "action", "title", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/dynamic/data/model/LinkedAccountItemVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAction", "getTitle", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LinkedAccountItemVO {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String action;
    private final String title;
    private final String value;

    @JsonCreator
    public LinkedAccountItemVO(@JsonProperty("action") String str, @JsonProperty("title") String str2, @JsonProperty("value") String str3) {
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.action = str;
        this.title = str2;
        this.value = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LinkedAccountItemVO(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils;
            int i3 = i2 + 113;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 65;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 4 % 2;
            } else {
                int i7 = 2 % 2;
            }
            str = null;
        }
        this(str, str2, str3);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.action;
        String str2 = this.title;
        String str3 = this.value;
        StringBuilder sb = new StringBuilder("LinkedAccountItemVO(action=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", value=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 91;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        if (str == null) {
            int i5 = i2 + 5;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i2 + 89;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return (((iHashCode * 31) + this.title.hashCode()) * 31) + this.value.hashCode();
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 3;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 != 0) {
            int i4 = 3 / 0;
        }
        return str;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 33;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 125;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof LinkedAccountItemVO)) {
            return false;
        }
        LinkedAccountItemVO linkedAccountItemVO = (LinkedAccountItemVO) other;
        if (!Intrinsics.areEqual(this.action, linkedAccountItemVO.action) || !Intrinsics.areEqual(this.title, linkedAccountItemVO.title)) {
            return false;
        }
        if (Intrinsics.areEqual(this.value, linkedAccountItemVO.value)) {
            return true;
        }
        int i4 = ColorUtils;
        int i5 = i4 + 27;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 79;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final LinkedAccountItemVO copy(@JsonProperty("action") String action, @JsonProperty("title") String title, @JsonProperty("value") String value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(value, "");
        LinkedAccountItemVO linkedAccountItemVO = new LinkedAccountItemVO(action, title, value);
        int i2 = ColorUtils + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 58 / 0;
        }
        return linkedAccountItemVO;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 15;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 75;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 15;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.action;
        }
        throw null;
    }

    public static /* synthetic */ LinkedAccountItemVO copy$default(LinkedAccountItemVO linkedAccountItemVO, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 11;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 91;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                String str4 = linkedAccountItemVO.action;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = linkedAccountItemVO.action;
        }
        if ((i & 2) != 0) {
            str2 = linkedAccountItemVO.title;
            int i7 = FlutterError + 79;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        }
        if ((i & 4) != 0) {
            int i9 = FlutterError;
            int i10 = i9 + 19;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
            String str5 = linkedAccountItemVO.value;
            int i12 = i9 + 9;
            ColorUtils = i12 % 128;
            int i13 = i12 % 2;
            str3 = str5;
        }
        return linkedAccountItemVO.copy(str, str2, str3);
    }
}

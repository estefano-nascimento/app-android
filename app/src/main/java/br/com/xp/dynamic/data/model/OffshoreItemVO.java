package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xp/dynamic/data/model/OffshoreItemVO;", "", "", "title", "value", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/dynamic/data/model/OffshoreItemVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getValue", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OffshoreItemVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String action;
    private final String title;
    private final String value;

    @JsonCreator
    public OffshoreItemVO(@JsonProperty("title") String str, @JsonProperty("value") String str2, @JsonProperty("action") String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.title = str;
        this.value = str2;
        this.action = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.value;
        String str3 = this.action;
        StringBuilder sb = new StringBuilder("OffshoreItemVO(title=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", action=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 91;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 91 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.title.hashCode();
        return i3 != 0 ? (((iHashCode - 5) - this.value.hashCode()) >> 43) % this.action.hashCode() : (((iHashCode * 31) + this.value.hashCode()) * 31) + this.action.hashCode();
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 27;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 27;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 61;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 13;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            int i5 = i4 + 3;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof OffshoreItemVO)) {
            int i7 = i2 + 59;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        OffshoreItemVO offshoreItemVO = (OffshoreItemVO) other;
        if (!(!Intrinsics.areEqual(this.title, offshoreItemVO.title))) {
            return Intrinsics.areEqual(this.value, offshoreItemVO.value) && Intrinsics.areEqual(this.action, offshoreItemVO.action);
        }
        int i9 = ColorUtilsCompanion + 125;
        ColorUtils = i9 % 128;
        return !(i9 % 2 == 0);
    }

    public final OffshoreItemVO copy(@JsonProperty("title") String title, @JsonProperty("value") String value, @JsonProperty("action") String action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(value, "");
        Intrinsics.checkNotNullParameter(action, "");
        OffshoreItemVO offshoreItemVO = new OffshoreItemVO(title, value, action);
        int i2 = ColorUtils + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return offshoreItemVO;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.action;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 87;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 67;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ OffshoreItemVO copy$default(OffshoreItemVO offshoreItemVO, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = offshoreItemVO.title;
        }
        if ((i & 2) != 0) {
            str2 = offshoreItemVO.value;
        }
        if ((i & 4) != 0) {
            int i3 = ColorUtilsCompanion + 79;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                str3 = offshoreItemVO.action;
                int i4 = 74 / 0;
            } else {
                str3 = offshoreItemVO.action;
            }
        }
        OffshoreItemVO offshoreItemVOCopy = offshoreItemVO.copy(str, str2, str3);
        int i5 = ColorUtilsCompanion + 39;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return offshoreItemVOCopy;
    }
}

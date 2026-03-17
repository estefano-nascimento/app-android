package br.com.xpinc.stock.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B)\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/dynamic/data/model/SimpleHorizontalItemVO;", "", "", "label", "value", "", "valueColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lbr/com/xpinc/stock/dynamic/data/model/SimpleHorizontalItemVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getValue", "Ljava/lang/Integer;", "getValueColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SimpleHorizontalItemVO {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String label;
    private final String value;
    private final Integer valueColor;

    @JsonCreator
    public SimpleHorizontalItemVO(@JsonProperty("label") String str, @JsonProperty("value") String str2, @JsonProperty("valueColor") Integer num) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.label = str;
        this.value = str2;
        this.valueColor = num;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SimpleHorizontalItemVO(String str, String str2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = IsEnabledMessageCompanion + 91;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 59 / 0;
            }
            int i4 = 2 % 2;
            num = null;
        }
        this(str, str2, num);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        String str2 = this.value;
        Integer num = this.valueColor;
        StringBuilder sb = new StringBuilder("SimpleHorizontalItemVO(label=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", valueColor=");
        sb.append(num);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 61 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.label.hashCode();
        int iHashCode3 = this.value.hashCode();
        Integer num = this.valueColor;
        if (num == null) {
            int i2 = IsEnabledMessageCompanion + 87;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 57;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = num.hashCode();
        }
        return (((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode;
    }

    public final Integer getValueColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Integer num = this.valueColor;
        int i4 = i3 + 19;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 59 / 0;
        }
        return num;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.value;
        if (i3 != 0) {
            int i4 = 80 / 0;
        }
        return str;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 51;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SimpleHorizontalItemVO)) {
            int i2 = ColorUtils + 19;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        SimpleHorizontalItemVO simpleHorizontalItemVO = (SimpleHorizontalItemVO) other;
        if (!Intrinsics.areEqual(this.label, simpleHorizontalItemVO.label)) {
            int i4 = IsEnabledMessageCompanion + 1;
            ColorUtils = i4 % 128;
            return i4 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.value, simpleHorizontalItemVO.value)) {
            return Intrinsics.areEqual(this.valueColor, simpleHorizontalItemVO.valueColor);
        }
        int i5 = ColorUtils + 83;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 22 / 0;
        }
        return false;
    }

    public final SimpleHorizontalItemVO copy(@JsonProperty("label") String label, @JsonProperty("value") String value, @JsonProperty("valueColor") Integer valueColor) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(value, "");
        SimpleHorizontalItemVO simpleHorizontalItemVO = new SimpleHorizontalItemVO(label, value, valueColor);
        int i2 = ColorUtils + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 27 / 0;
        }
        return simpleHorizontalItemVO;
    }

    public final Integer component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Integer num = this.valueColor;
        int i4 = i3 + 63;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.value;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.label;
        if (i3 == 0) {
            int i4 = 71 / 0;
        }
        return str;
    }

    public static /* synthetic */ SimpleHorizontalItemVO copy$default(SimpleHorizontalItemVO simpleHorizontalItemVO, String str, String str2, Integer num, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 59;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = simpleHorizontalItemVO.label;
        }
        if ((i & 2) != 0) {
            str2 = simpleHorizontalItemVO.value;
            int i5 = i4 + 53;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 4) != 0) {
            int i7 = ColorUtils + 97;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            num = simpleHorizontalItemVO.valueColor;
        }
        return simpleHorizontalItemVO.copy(str, str2, num);
    }
}

package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B)\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\r"}, d2 = {"Lbr/com/xp/dynamic/data/model/SimpleHorizontalItemVO;", "", "", "label", "value", "", "valueColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lbr/com/xp/dynamic/data/model/SimpleHorizontalItemVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getValue", "Ljava/lang/Integer;", "getValueColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SimpleHorizontalItemVO {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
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
            int i2 = ColorUtils + 101;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            int i4 = i3 + 101;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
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
        int i2 = IsEnabledMessage + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            this.label.hashCode();
            this.value.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iHashCode2 = this.label.hashCode();
        int iHashCode3 = this.value.hashCode();
        Integer num = this.valueColor;
        if (num == null) {
            int i3 = IsEnabledMessage + 5;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = num.hashCode();
        }
        return (((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode;
    }

    public final Integer getValueColor() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 115;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.valueColor;
        int i5 = i2 + 53;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 31;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.value;
        int i4 = i2 + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.label;
        int i4 = i3 + 89;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SimpleHorizontalItemVO)) {
            int i2 = IsEnabledMessage + 39;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        SimpleHorizontalItemVO simpleHorizontalItemVO = (SimpleHorizontalItemVO) other;
        if (!Intrinsics.areEqual(this.label, simpleHorizontalItemVO.label)) {
            return false;
        }
        if (Intrinsics.areEqual(this.value, simpleHorizontalItemVO.value)) {
            return Intrinsics.areEqual(this.valueColor, simpleHorizontalItemVO.valueColor);
        }
        int i4 = ColorUtils + 71;
        IsEnabledMessage = i4 % 128;
        return i4 % 2 != 0;
    }

    public final SimpleHorizontalItemVO copy(@JsonProperty("label") String label, @JsonProperty("value") String value, @JsonProperty("valueColor") Integer valueColor) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(value, "");
        SimpleHorizontalItemVO simpleHorizontalItemVO = new SimpleHorizontalItemVO(label, value, valueColor);
        int i2 = ColorUtils + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return simpleHorizontalItemVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Integer num = this.valueColor;
        int i5 = i3 + 105;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.value;
        int i4 = i3 + 33;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 85;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SimpleHorizontalItemVO copy$default(SimpleHorizontalItemVO simpleHorizontalItemVO, String str, String str2, Integer num, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 103;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str = simpleHorizontalItemVO.label;
        }
        if ((i & 2) != 0) {
            str2 = simpleHorizontalItemVO.value;
        }
        if ((i & 4) != 0) {
            int i6 = i4 + 97;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            num = simpleHorizontalItemVO.valueColor;
        }
        return simpleHorizontalItemVO.copy(str, str2, num);
    }
}

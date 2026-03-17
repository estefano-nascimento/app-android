package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xp/dynamic/data/model/OrderHeaderVO;", "", "", "label", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/dynamic/data/model/OrderHeaderVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OrderHeaderVO {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final String label;
    private final String value;

    @JsonCreator
    public OrderHeaderVO(@JsonProperty("label") String str, @JsonProperty("value") String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.label = str;
        this.value = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        String str2 = this.value;
        StringBuilder sb = new StringBuilder("OrderHeaderVO(label=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.label.hashCode() * 31) + this.value.hashCode();
        int i4 = IsEnabledMessageCompanion + 69;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 79;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 101;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 119;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 31 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 45;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            int i4 = i2 + 13;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(other instanceof OrderHeaderVO)) {
            return false;
        }
        OrderHeaderVO orderHeaderVO = (OrderHeaderVO) other;
        return Intrinsics.areEqual(this.label, orderHeaderVO.label) && Intrinsics.areEqual(this.value, orderHeaderVO.value);
    }

    public final OrderHeaderVO copy(@JsonProperty("label") String label, @JsonProperty("value") String value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(value, "");
        OrderHeaderVO orderHeaderVO = new OrderHeaderVO(label, value);
        int i2 = ColorUtils + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 50 / 0;
        }
        return orderHeaderVO;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.value;
            int i4 = 44 / 0;
        } else {
            str = this.value;
        }
        int i5 = i3 + 113;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            str = this.label;
            int i4 = 36 / 0;
        } else {
            str = this.label;
        }
        int i5 = i3 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ OrderHeaderVO copy$default(OrderHeaderVO orderHeaderVO, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 25;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str = orderHeaderVO.label;
        }
        if ((i & 2) != 0) {
            int i6 = i4 + 73;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str2 = orderHeaderVO.value;
        }
        OrderHeaderVO orderHeaderVOCopy = orderHeaderVO.copy(str, str2);
        int i8 = IsEnabledMessageCompanion + 113;
        ColorUtils = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 7 / 0;
        }
        return orderHeaderVOCopy;
    }
}

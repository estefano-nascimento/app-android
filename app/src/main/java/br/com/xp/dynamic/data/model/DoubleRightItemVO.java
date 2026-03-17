package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B)\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ0\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xp/dynamic/data/model/DoubleRightItemVO;", "", "", "title", "action", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/dynamic/data/model/DoubleRightItemVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getAction", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DoubleRightItemVO {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String action;
    private final String title;
    private final String value;

    @JsonCreator
    public DoubleRightItemVO(@JsonProperty("title") String str, @JsonProperty("action") String str2, @JsonProperty("value") String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.title = str;
        this.action = str2;
        this.value = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.action;
        String str3 = this.value;
        StringBuilder sb = new StringBuilder("DoubleRightItemVO(title=");
        sb.append(str);
        sb.append(", action=");
        sb.append(str2);
        sb.append(", value=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.title.hashCode();
        String str = this.action;
        int iHashCode2 = (((iHashCode * 31) + (str == null ? 0 : str.hashCode())) * 31) + this.value.hashCode();
        int i4 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode2;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 95;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 105;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 51;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 63 / 0;
        }
        return str;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 1;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 65;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 41 / 0;
            }
            return true;
        }
        if (!(other instanceof DoubleRightItemVO)) {
            return false;
        }
        DoubleRightItemVO doubleRightItemVO = (DoubleRightItemVO) other;
        if (!Intrinsics.areEqual(this.title, doubleRightItemVO.title)) {
            int i4 = ColorUtilsCompanion + 21;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return false;
            }
            throw null;
        }
        if (Intrinsics.areEqual(this.action, doubleRightItemVO.action)) {
            return Intrinsics.areEqual(this.value, doubleRightItemVO.value);
        }
        int i5 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final DoubleRightItemVO copy(@JsonProperty("title") String title, @JsonProperty("action") String action, @JsonProperty("value") String value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(value, "");
        DoubleRightItemVO doubleRightItemVO = new DoubleRightItemVO(title, action, value);
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return doubleRightItemVO;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 125;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.value;
            int i4 = 16 / 0;
        } else {
            str = this.value;
        }
        int i5 = i2 + 15;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.action;
            int i4 = 70 / 0;
        } else {
            str = this.action;
        }
        int i5 = i3 + 55;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 73;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 13;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ DoubleRightItemVO copy$default(DoubleRightItemVO doubleRightItemVO, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = doubleRightItemVO.title;
        }
        if ((i & 2) != 0) {
            str2 = doubleRightItemVO.action;
        }
        if ((i & 4) != 0) {
            int i3 = IsEnabledMessage + 37;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                String str4 = doubleRightItemVO.value;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str3 = doubleRightItemVO.value;
        }
        DoubleRightItemVO doubleRightItemVOCopy = doubleRightItemVO.copy(str, str2, str3);
        int i4 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 99 / 0;
        }
        return doubleRightItemVOCopy;
    }
}

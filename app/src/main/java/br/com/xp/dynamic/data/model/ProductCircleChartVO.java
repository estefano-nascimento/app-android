package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B3\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ:\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xp/dynamic/data/model/ProductCircleChartVO;", "", "", "title", "value", "prefix", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/dynamic/data/model/ProductCircleChartVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getValue", "getPrefix", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ProductCircleChartVO {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final String action;
    private final String prefix;
    private final String title;
    private final String value;

    @JsonCreator
    public ProductCircleChartVO(@JsonProperty("title") String str, @JsonProperty("value") String str2, @JsonProperty("prefix") String str3, @JsonProperty("action") String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.title = str;
        this.value = str2;
        this.prefix = str3;
        this.action = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.value;
        String str3 = this.prefix;
        String str4 = this.action;
        StringBuilder sb = new StringBuilder("ProductCircleChartVO(title=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", prefix=");
        sb.append(str3);
        sb.append(", action=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 67 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.title.hashCode();
        int iHashCode3 = this.value.hashCode();
        int iHashCode4 = this.prefix.hashCode();
        String str = this.action;
        if (str == null) {
            int i4 = ColorUtilsCompanion + 57;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int i6 = (((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode;
        int i7 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 94 / 0;
        }
        return i6;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 91 / 0;
        }
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 83 / 0;
        }
        return str;
    }

    public final String getPrefix() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.prefix;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductCircleChartVO)) {
            int i2 = IsEnabledMessageCompanion + 117;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        ProductCircleChartVO productCircleChartVO = (ProductCircleChartVO) other;
        if (!Intrinsics.areEqual(this.title, productCircleChartVO.title)) {
            int i4 = IsEnabledMessageCompanion + 17;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.value, productCircleChartVO.value)) {
            int i6 = ColorUtilsCompanion + 1;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.prefix, productCircleChartVO.prefix)) {
            if (Intrinsics.areEqual(this.action, productCircleChartVO.action)) {
                return true;
            }
            int i8 = ColorUtilsCompanion + 23;
            IsEnabledMessageCompanion = i8 % 128;
            return i8 % 2 != 0;
        }
        int i9 = ColorUtilsCompanion + 109;
        int i10 = i9 % 128;
        IsEnabledMessageCompanion = i10;
        int i11 = i9 % 2;
        int i12 = i10 + 19;
        ColorUtilsCompanion = i12 % 128;
        if (i12 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ProductCircleChartVO copy(@JsonProperty("title") String title, @JsonProperty("value") String value, @JsonProperty("prefix") String prefix, @JsonProperty("action") String action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(value, "");
        Intrinsics.checkNotNullParameter(prefix, "");
        ProductCircleChartVO productCircleChartVO = new ProductCircleChartVO(title, value, prefix, action);
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return productCircleChartVO;
        }
        throw null;
    }

    public final String component4() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 11;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.action;
            int i4 = 20 / 0;
        } else {
            str = this.action;
        }
        int i5 = i2 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 59;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.prefix;
        int i5 = i2 + 87;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 == 0) {
            int i4 = 1 / 0;
        }
        return str;
    }

    public static /* synthetic */ ProductCircleChartVO copy$default(ProductCircleChartVO productCircleChartVO, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 11;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str = productCircleChartVO.title;
        }
        if ((i & 2) != 0) {
            int i6 = i4 + 73;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str2 = productCircleChartVO.value;
            if (i7 == 0) {
                int i8 = 25 / 0;
            }
        }
        if ((i & 4) != 0) {
            str3 = productCircleChartVO.prefix;
        }
        if ((i & 8) != 0) {
            str4 = productCircleChartVO.action;
        }
        ProductCircleChartVO productCircleChartVOCopy = productCircleChartVO.copy(str, str2, str3, str4);
        int i9 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
        return productCircleChartVOCopy;
    }
}

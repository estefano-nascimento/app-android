package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B5\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ<\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xp/dynamic/data/model/ProductDetailSectionHeaderVO;", "", "", "title", "value", "action", "actionTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/dynamic/data/model/ProductDetailSectionHeaderVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getValue", "getAction", "getActionTitle"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ProductDetailSectionHeaderVO {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String action;
    private final String actionTitle;
    private final String title;
    private final String value;

    @JsonCreator
    public ProductDetailSectionHeaderVO(@JsonProperty("title") String str, @JsonProperty("value") String str2, @JsonProperty("action") String str3, @JsonProperty("actionTitle") String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.value = str2;
        this.action = str3;
        this.actionTitle = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.value;
        String str3 = this.action;
        String str4 = this.actionTitle;
        StringBuilder sb = new StringBuilder("ProductDetailSectionHeaderVO(title=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", action=");
        sb.append(str3);
        sb.append(", actionTitle=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.title.hashCode();
        int iHashCode3 = this.value.hashCode();
        String str = this.action;
        int iHashCode4 = 0;
        if (str == null) {
            int i2 = FlutterError + 25;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i4 = ColorUtilsCompanion + 49;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        String str2 = this.actionTitle;
        if (str2 != null) {
            int i6 = ColorUtilsCompanion + 123;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            iHashCode4 = str2.hashCode();
        }
        return (((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode) * 31) + iHashCode4;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 35;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 1 / 0;
        }
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        throw null;
    }

    public final String getActionTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.actionTitle;
        int i5 = i3 + 51;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.action;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 85;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            boolean z = i2 % 2 != 0;
            int i4 = i3 + 123;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 43 / 0;
            }
            return z;
        }
        if (!(other instanceof ProductDetailSectionHeaderVO)) {
            return false;
        }
        ProductDetailSectionHeaderVO productDetailSectionHeaderVO = (ProductDetailSectionHeaderVO) other;
        if (Intrinsics.areEqual(this.title, productDetailSectionHeaderVO.title)) {
            return Intrinsics.areEqual(this.value, productDetailSectionHeaderVO.value) && Intrinsics.areEqual(this.action, productDetailSectionHeaderVO.action) && !(Intrinsics.areEqual(this.actionTitle, productDetailSectionHeaderVO.actionTitle) ^ true);
        }
        int i6 = ColorUtilsCompanion + 49;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final ProductDetailSectionHeaderVO copy(@JsonProperty("title") String title, @JsonProperty("value") String value, @JsonProperty("action") String action, @JsonProperty("actionTitle") String actionTitle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(value, "");
        ProductDetailSectionHeaderVO productDetailSectionHeaderVO = new ProductDetailSectionHeaderVO(title, value, action, actionTitle);
        int i2 = FlutterError + 37;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return productDetailSectionHeaderVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.actionTitle;
        int i4 = i3 + 33;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 53;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 73;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 95;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.value;
        int i4 = i2 + 11;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 45;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 43;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 86 / 0;
        }
        return str;
    }

    public static /* synthetic */ ProductDetailSectionHeaderVO copy$default(ProductDetailSectionHeaderVO productDetailSectionHeaderVO, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 69;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                str = productDetailSectionHeaderVO.title;
                int i4 = 17 / 0;
            } else {
                str = productDetailSectionHeaderVO.title;
            }
        }
        if ((i & 2) != 0) {
            str2 = productDetailSectionHeaderVO.value;
        }
        if ((i & 4) != 0) {
            str3 = productDetailSectionHeaderVO.action;
        }
        if ((i & 8) != 0) {
            str4 = productDetailSectionHeaderVO.actionTitle;
        }
        ProductDetailSectionHeaderVO productDetailSectionHeaderVOCopy = productDetailSectionHeaderVO.copy(str, str2, str3, str4);
        int i5 = FlutterError + 125;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return productDetailSectionHeaderVOCopy;
    }
}

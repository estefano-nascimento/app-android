package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u000b"}, d2 = {"Lbr/com/xp/dynamic/data/model/ProductSectionVO;", "", "", "title", "", "badge", "<init>", "(Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "()I", "copy", "(Ljava/lang/String;I)Lbr/com/xp/dynamic/data/model/ProductSectionVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getTitle", "I", "getBadge"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ProductSectionVO {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final int badge;
    private final String title;

    @JsonCreator
    public ProductSectionVO(@JsonProperty("title") String str, @JsonProperty("badge") int i) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        this.badge = i;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        int i2 = this.badge;
        StringBuilder sb = new StringBuilder("ProductSectionVO(title=");
        sb.append(str);
        sb.append(", badge=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 123;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 74 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.title.hashCode() * 31) + this.badge;
        int i4 = ColorUtilsCompanion + 97;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 26 / 0;
        }
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 7;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 69;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getBadge() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.badge;
        int i5 = i3 + 7;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 31;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof ProductSectionVO)) {
            return false;
        }
        ProductSectionVO productSectionVO = (ProductSectionVO) other;
        return Intrinsics.areEqual(this.title, productSectionVO.title) && this.badge == productSectionVO.badge;
    }

    public final ProductSectionVO copy(@JsonProperty("title") String title, @JsonProperty("badge") int badge) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        ProductSectionVO productSectionVO = new ProductSectionVO(title, badge);
        int i2 = FlutterError + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return productSectionVO;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.badge;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 21;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ ProductSectionVO copy$default(ProductSectionVO productSectionVO, String str, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion + 39;
        int i5 = i4 % 128;
        FlutterError = i5;
        int i6 = i4 % 2;
        Object obj2 = null;
        if ((i2 & 1) != 0) {
            int i7 = i5 + 83;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                String str2 = productSectionVO.title;
                obj2.hashCode();
                throw null;
            }
            str = productSectionVO.title;
        }
        if ((i2 & 2) != 0) {
            int i8 = ColorUtilsCompanion + 79;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = productSectionVO.badge;
                obj2.hashCode();
                throw null;
            }
            i = productSectionVO.badge;
        }
        return productSectionVO.copy(str, i);
    }
}

package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xp/dynamic/data/model/ProductDetailHeaderVO;", "", "", "title", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/dynamic/data/model/ProductDetailHeaderVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ProductDetailHeaderVO {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String name;
    private final String title;

    @JsonCreator
    public ProductDetailHeaderVO(@JsonProperty("title") String str, @JsonProperty("name") String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.name = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.name;
        StringBuilder sb = new StringBuilder("ProductDetailHeaderVO(title=");
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.title.hashCode() * 31) + this.name.hashCode();
        int i4 = FlutterError + 117;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 41;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.title;
            int i4 = 64 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 125;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.name;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductDetailHeaderVO)) {
            return false;
        }
        ProductDetailHeaderVO productDetailHeaderVO = (ProductDetailHeaderVO) other;
        if (Intrinsics.areEqual(this.title, productDetailHeaderVO.title)) {
            return Intrinsics.areEqual(this.name, productDetailHeaderVO.name);
        }
        int i4 = ColorUtils + 51;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final ProductDetailHeaderVO copy(@JsonProperty("title") String title, @JsonProperty("name") String name) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(name, "");
        ProductDetailHeaderVO productDetailHeaderVO = new ProductDetailHeaderVO(title, name);
        int i2 = FlutterError + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return productDetailHeaderVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 47;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.title;
            int i4 = 70 / 0;
        } else {
            str = this.title;
        }
        int i5 = i3 + 5;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ ProductDetailHeaderVO copy$default(ProductDetailHeaderVO productDetailHeaderVO, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 5;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            int i5 = i4 + 35;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str = productDetailHeaderVO.title;
        }
        if ((i & 2) != 0) {
            str2 = productDetailHeaderVO.name;
        }
        return productDetailHeaderVO.copy(str, str2);
    }
}

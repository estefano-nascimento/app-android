package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0001\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xp/dynamic/data/model/ProductDetailOrdersVO;", "", "", "title", "", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "orders", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xp/dynamic/data/model/ProductDetailOrdersVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getOrders"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ProductDetailOrdersVO {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final List<SimpleVO> orders;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    @JsonCreator
    public ProductDetailOrdersVO(@JsonProperty("title") String str, @JsonProperty("orders") List<? extends SimpleVO> list) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        this.orders = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        List<SimpleVO> list = this.orders;
        StringBuilder sb = new StringBuilder("ProductDetailOrdersVO(title=");
        sb.append(str);
        sb.append(", orders=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 34 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.title.hashCode();
        List<SimpleVO> list = this.orders;
        if (list == null) {
            int i2 = FlutterError + 123;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 41;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = list.hashCode();
        }
        int i7 = (iHashCode2 * 31) + iHashCode;
        int i8 = FlutterError + 27;
        IsEnabledMessageCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 93 / 0;
        }
        return i7;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<SimpleVO> getOrders() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        List<SimpleVO> list = this.orders;
        int i4 = i3 + 17;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 87;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 23;
            IsEnabledMessageCompanion = i5 % 128;
            return i5 % 2 != 0;
        }
        if (!(other instanceof ProductDetailOrdersVO)) {
            return false;
        }
        ProductDetailOrdersVO productDetailOrdersVO = (ProductDetailOrdersVO) other;
        if (Intrinsics.areEqual(this.title, productDetailOrdersVO.title)) {
            return Intrinsics.areEqual(this.orders, productDetailOrdersVO.orders);
        }
        int i6 = FlutterError + 107;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final ProductDetailOrdersVO copy(@JsonProperty("title") String title, @JsonProperty("orders") List<? extends SimpleVO> orders) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        ProductDetailOrdersVO productDetailOrdersVO = new ProductDetailOrdersVO(title, orders);
        int i2 = IsEnabledMessageCompanion + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return productDetailOrdersVO;
        }
        throw null;
    }

    public final List<SimpleVO> component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<SimpleVO> list = this.orders;
        int i5 = i3 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 44 / 0;
        }
        return list;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 81;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductDetailOrdersVO copy$default(ProductDetailOrdersVO productDetailOrdersVO, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 61;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 37;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str = productDetailOrdersVO.title;
        }
        if ((i & 2) != 0) {
            list = productDetailOrdersVO.orders;
        }
        ProductDetailOrdersVO productDetailOrdersVOCopy = productDetailOrdersVO.copy(str, list);
        int i8 = IsEnabledMessageCompanion + 71;
        FlutterError = i8 % 128;
        if (i8 % 2 != 0) {
            int i9 = 67 / 0;
        }
        return productDetailOrdersVOCopy;
    }
}

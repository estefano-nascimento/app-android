package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xp/dynamic/data/model/ProductDetailMultipleDisclaimerVO;", "", "", "Lbr/com/xp/dynamic/data/model/ProductDetailDisclaimerVO;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xp/dynamic/data/model/ProductDetailMultipleDisclaimerVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ProductDetailMultipleDisclaimerVO {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final List<ProductDetailDisclaimerVO> items;

    @JsonCreator
    public ProductDetailMultipleDisclaimerVO(@JsonProperty(FirebaseAnalytics.Param.ITEMS) List<ProductDetailDisclaimerVO> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.items = list;
    }

    public final String toString() {
        int i = 2 % 2;
        List<ProductDetailDisclaimerVO> list = this.items;
        StringBuilder sb = new StringBuilder("ProductDetailMultipleDisclaimerVO(items=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<ProductDetailDisclaimerVO> list = this.items;
        if (i3 != 0) {
            return list.hashCode();
        }
        list.hashCode();
        throw null;
    }

    public final List<ProductDetailDisclaimerVO> getItems() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<ProductDetailDisclaimerVO> list = this.items;
        int i4 = i3 + 43;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductDetailMultipleDisclaimerVO)) {
            return false;
        }
        if (Intrinsics.areEqual(this.items, ((ProductDetailMultipleDisclaimerVO) other).items)) {
            return true;
        }
        int i3 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i3 % 128;
        return i3 % 2 != 0;
    }

    public final ProductDetailMultipleDisclaimerVO copy(@JsonProperty(FirebaseAnalytics.Param.ITEMS) List<ProductDetailDisclaimerVO> items) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(items, "");
        ProductDetailMultipleDisclaimerVO productDetailMultipleDisclaimerVO = new ProductDetailMultipleDisclaimerVO(items);
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 7 / 0;
        }
        return productDetailMultipleDisclaimerVO;
    }

    public final List<ProductDetailDisclaimerVO> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 111;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<ProductDetailDisclaimerVO> list = this.items;
        int i5 = i2 + 111;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductDetailMultipleDisclaimerVO copy$default(ProductDetailMultipleDisclaimerVO productDetailMultipleDisclaimerVO, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 25;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 113;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                List<ProductDetailDisclaimerVO> list2 = productDetailMultipleDisclaimerVO.items;
                throw null;
            }
            list = productDetailMultipleDisclaimerVO.items;
        }
        ProductDetailMultipleDisclaimerVO productDetailMultipleDisclaimerVOCopy = productDetailMultipleDisclaimerVO.copy(list);
        int i7 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return productDetailMultipleDisclaimerVOCopy;
    }
}

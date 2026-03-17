package br.com.xp.dynamic.data.model;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ:\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\u0014\b\u0003\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR&\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xp/dynamic/data/model/ProductDetailPreviewVO;", "", "", "title", "", "percentage", "", PaymentManager.EXTRA_KEY_ADDITIONAL_DATA, "<init>", "(Ljava/lang/String;FLjava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()F", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;FLjava/util/List;)Lbr/com/xp/dynamic/data/model/ProductDetailPreviewVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", CoreConstants.Wrapper.Type.FLUTTER, "getPercentage", "Ljava/util/List;", "getAdditionalData"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ProductDetailPreviewVO {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final List<List<String>> additionalData;
    private final float percentage;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public ProductDetailPreviewVO(@JsonProperty("title") String str, @JsonProperty("percentage") float f, @JsonProperty(PaymentManager.EXTRA_KEY_ADDITIONAL_DATA) List<? extends List<String>> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.percentage = f;
        this.additionalData = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        float f = this.percentage;
        List<List<String>> list = this.additionalData;
        StringBuilder sb = new StringBuilder("ProductDetailPreviewVO(title=");
        sb.append(str);
        sb.append(", percentage=");
        sb.append(f);
        sb.append(", additionalData=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        FlutterError = i2 % 128;
        int iHashCode = (i2 % 2 != 0 ? ((this.title.hashCode() >> 7) / Float.floatToIntBits(this.percentage)) * 50 : ((this.title.hashCode() * 31) + Float.floatToIntBits(this.percentage)) * 31) + this.additionalData.hashCode();
        int i3 = IsEnabledMessage + 73;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.title;
            int i4 = 6 / 0;
        } else {
            str = this.title;
        }
        int i5 = i3 + 9;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final float getPercentage() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        float f = this.percentage;
        int i5 = i3 + 95;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return f;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<List<String>> getAdditionalData() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<List<String>> list = this.additionalData;
        int i5 = i2 + 49;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 125;
            FlutterError = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof ProductDetailPreviewVO)) {
            int i3 = FlutterError + 65;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        ProductDetailPreviewVO productDetailPreviewVO = (ProductDetailPreviewVO) other;
        if (!Intrinsics.areEqual(this.title, productDetailPreviewVO.title)) {
            int i5 = IsEnabledMessage + 27;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Float.compare(this.percentage, productDetailPreviewVO.percentage) != 0) {
            int i7 = FlutterError + 45;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.additionalData, productDetailPreviewVO.additionalData)) {
            int i9 = IsEnabledMessage + 25;
            FlutterError = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 8 / 0;
            }
            return false;
        }
        int i11 = IsEnabledMessage + 85;
        FlutterError = i11 % 128;
        if (i11 % 2 == 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ProductDetailPreviewVO copy(@JsonProperty("title") String title, @JsonProperty("percentage") float percentage, @JsonProperty(PaymentManager.EXTRA_KEY_ADDITIONAL_DATA) List<? extends List<String>> additionalData) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(additionalData, "");
        ProductDetailPreviewVO productDetailPreviewVO = new ProductDetailPreviewVO(title, percentage, additionalData);
        int i2 = FlutterError + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return productDetailPreviewVO;
        }
        throw null;
    }

    public final List<List<String>> component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 23;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<List<String>> list = this.additionalData;
        int i5 = i2 + 109;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final float component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        float f = this.percentage;
        int i5 = i2 + 1;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 123;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 5;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductDetailPreviewVO copy$default(ProductDetailPreviewVO productDetailPreviewVO, String str, float f, List list, int i, Object obj) {
        String str2;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage;
            int i4 = i3 + 9;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                str2 = productDetailPreviewVO.title;
                int i5 = 41 / 0;
            } else {
                str2 = productDetailPreviewVO.title;
            }
            int i6 = i3 + 105;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str = str2;
        }
        if ((i & 2) != 0) {
            f = productDetailPreviewVO.percentage;
        }
        if ((i & 4) != 0) {
            list = productDetailPreviewVO.additionalData;
        }
        return productDetailPreviewVO.copy(str, f, list);
    }
}

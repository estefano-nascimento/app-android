package br.com.xp.push.pendingItem.fragments.editOrder.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/model/ProductFeatureFlag;", "", "", "Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/model/ProductAvailability;", "products", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/model/ProductFeatureFlag;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getProducts"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ProductFeatureFlag {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final List<ProductAvailability> products;

    public ProductFeatureFlag(List<ProductAvailability> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.products = list;
    }

    public final String toString() {
        int i = 2 % 2;
        List<ProductAvailability> list = this.products;
        StringBuilder sb = new StringBuilder("ProductFeatureFlag(products=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List<ProductAvailability> list = this.products;
        if (i3 != 0) {
            return list.hashCode();
        }
        list.hashCode();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<ProductAvailability> getProducts() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.products;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
    
        if ((r6 instanceof br.com.xp.push.pendingItem.fragments.editOrder.domain.model.ProductFeatureFlag) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        r2 = r2 + 87;
        br.com.xp.push.pendingItem.fragments.editOrder.domain.model.ProductFeatureFlag.ColorUtilsCompanion = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.products, ((br.com.xp.push.pendingItem.fragments.editOrder.domain.model.ProductFeatureFlag) r6).products) == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.push.pendingItem.fragments.editOrder.domain.model.ProductFeatureFlag.ColorUtilsCompanion
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xp.push.pendingItem.fragments.editOrder.domain.model.ProductFeatureFlag.ColorUtils = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L15
            r1 = 5
            int r1 = r1 / r4
            if (r5 != r6) goto L18
            goto L17
        L15:
            if (r5 != r6) goto L18
        L17:
            return r3
        L18:
            boolean r1 = r6 instanceof br.com.xp.push.pendingItem.fragments.editOrder.domain.model.ProductFeatureFlag
            if (r1 != 0) goto L24
            int r2 = r2 + 87
            int r6 = r2 % 128
            br.com.xp.push.pendingItem.fragments.editOrder.domain.model.ProductFeatureFlag.ColorUtilsCompanion = r6
            int r2 = r2 % r0
            return r4
        L24:
            br.com.xp.push.pendingItem.fragments.editOrder.domain.model.ProductFeatureFlag r6 = (br.com.xp.push.pendingItem.fragments.editOrder.domain.model.ProductFeatureFlag) r6
            java.util.List<br.com.xp.push.pendingItem.fragments.editOrder.domain.model.ProductAvailability> r0 = r5.products
            java.util.List<br.com.xp.push.pendingItem.fragments.editOrder.domain.model.ProductAvailability> r6 = r6.products
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 == 0) goto L31
            return r3
        L31:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.pendingItem.fragments.editOrder.domain.model.ProductFeatureFlag.equals(java.lang.Object):boolean");
    }

    public final ProductFeatureFlag copy(List<ProductAvailability> products) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(products, "");
        ProductFeatureFlag productFeatureFlag = new ProductFeatureFlag(products);
        int i2 = ColorUtilsCompanion + 41;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 33 / 0;
        }
        return productFeatureFlag;
    }

    public final List<ProductAvailability> component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<ProductAvailability> list = this.products;
        int i5 = i3 + 117;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductFeatureFlag copy$default(ProductFeatureFlag productFeatureFlag, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 123;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 49;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            list = productFeatureFlag.products;
            if (i7 == 0) {
                int i8 = 55 / 0;
            }
        }
        ProductFeatureFlag productFeatureFlagCopy = productFeatureFlag.copy(list);
        int i9 = ColorUtilsCompanion + 111;
        ColorUtils = i9 % 128;
        if (i9 % 2 != 0) {
            return productFeatureFlagCopy;
        }
        throw null;
    }
}

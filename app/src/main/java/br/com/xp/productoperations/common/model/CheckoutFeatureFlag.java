package br.com.xp.productoperations.common.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xp/productoperations/common/model/CheckoutFeatureFlag;", "", "", "Lbr/com/xp/productoperations/common/model/CheckoutProductAvailability;", "products", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xp/productoperations/common/model/CheckoutFeatureFlag;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getProducts"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CheckoutFeatureFlag {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final List<CheckoutProductAvailability> products;

    public CheckoutFeatureFlag(List<CheckoutProductAvailability> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.products = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CheckoutFeatureFlag(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 87;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            list = CollectionsKt.emptyList();
            int i4 = IsEnabledMessage + 61;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 2;
            }
        }
        this(list);
    }

    public final String toString() {
        int i = 2 % 2;
        List<CheckoutProductAvailability> list = this.products;
        StringBuilder sb = new StringBuilder("CheckoutFeatureFlag(products=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 84 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.products.hashCode();
            obj.hashCode();
            throw null;
        }
        int iHashCode = this.products.hashCode();
        int i3 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return iHashCode;
        }
        obj.hashCode();
        throw null;
    }

    public final List<CheckoutProductAvailability> getProducts() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 27;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<CheckoutProductAvailability> list = this.products;
        int i5 = i2 + 85;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 7;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (other instanceof CheckoutFeatureFlag) {
            return Intrinsics.areEqual(this.products, ((CheckoutFeatureFlag) other).products);
        }
        int i4 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i4 % 128;
        return i4 % 2 == 0;
    }

    public final CheckoutFeatureFlag copy(List<CheckoutProductAvailability> products) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(products, "");
        CheckoutFeatureFlag checkoutFeatureFlag = new CheckoutFeatureFlag(products);
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return checkoutFeatureFlag;
        }
        throw null;
    }

    public final List<CheckoutProductAvailability> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<CheckoutProductAvailability> list = this.products;
        int i5 = i2 + 99;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckoutFeatureFlag copy$default(CheckoutFeatureFlag checkoutFeatureFlag, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 25;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            list = checkoutFeatureFlag.products;
        }
        CheckoutFeatureFlag checkoutFeatureFlagCopy = checkoutFeatureFlag.copy(list);
        int i5 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return checkoutFeatureFlagCopy;
    }

    public CheckoutFeatureFlag() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}

package br.com.xpinc.stock.home.products.domain.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/home/products/domain/models/ProductsModel;", "", "", "title", "", "Lbr/com/xpinc/stock/home/products/domain/models/ProductModel;", "products", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/stock/home/products/domain/models/ProductsModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getProducts"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ProductsModel {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final List<ProductModel> products;
    private final String title;

    public ProductsModel(String str, List<ProductModel> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.products = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        List<ProductModel> list = this.products;
        StringBuilder sb = new StringBuilder("ProductsModel(title=");
        sb.append(str);
        sb.append(", products=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 65;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 84 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 15;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        if (str == null) {
            int i5 = i2 + 19;
            int i6 = i5 % 128;
            FlutterError = i6;
            iHashCode = i5 % 2 != 0 ? 1 : 0;
            int i7 = i6 + 29;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        } else {
            iHashCode = str.hashCode();
        }
        return (iHashCode * 31) + this.products.hashCode();
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 87;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 25;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final List<ProductModel> getProducts() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<ProductModel> list = this.products;
        int i5 = i3 + 89;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (other instanceof ProductsModel) {
            ProductsModel productsModel = (ProductsModel) other;
            return Intrinsics.areEqual(this.title, productsModel.title) && !(Intrinsics.areEqual(this.products, productsModel.products) ^ true);
        }
        int i5 = i3 + 65;
        int i6 = i5 % 128;
        FlutterError = i6;
        int i7 = i5 % 2;
        int i8 = i6 + 97;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final ProductsModel copy(String title, List<ProductModel> products) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(products, "");
        ProductsModel productsModel = new ProductsModel(title, products);
        int i2 = IsEnabledMessageCompanion + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 1 / 0;
        }
        return productsModel;
    }

    public final List<ProductModel> component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 119;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        List<ProductModel> list = this.products;
        int i4 = i2 + 55;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 23;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductsModel copy$default(ProductsModel productsModel, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 63;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = productsModel.title;
        }
        if ((i & 2) != 0) {
            list = productsModel.products;
            int i5 = i4 + 37;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        return productsModel.copy(str, list);
    }
}

package br.com.xpinc.stock.home.products.presentation.model;

import br.com.xpinc.stock.home.products.domain.models.ProductModel;
import br.com.xpinc.stock.home.products.domain.models.ProductsModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ,\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\rR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/home/products/presentation/model/ProductsUiModel;", "", "", "title", "", "Lbr/com/xpinc/stock/home/products/presentation/model/ProductUiModel;", "products", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "Lbr/com/xpinc/stock/home/products/domain/models/ProductsModel;", "productsModel", "(Lbr/com/xpinc/stock/home/products/domain/models/ProductsModel;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/stock/home/products/presentation/model/ProductsUiModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getProducts"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ProductsUiModel {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final List<ProductUiModel> products;
    private final String title;

    public ProductsUiModel(String str, List<ProductUiModel> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.products = list;
    }

    public ProductsUiModel(ProductsModel productsModel) {
        Intrinsics.checkNotNullParameter(productsModel, "");
        String title = productsModel.getTitle();
        List<ProductModel> products = productsModel.getProducts();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(products, 10));
        Iterator<T> it = products.iterator();
        while (it.hasNext()) {
            arrayList.add(new ProductUiModel((ProductModel) it.next()));
            int i = ColorUtilsCompanion + 49;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 4 % 5;
            } else {
                int i3 = 2 % 2;
            }
        }
        this(title, arrayList);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        List<ProductUiModel> list = this.products;
        StringBuilder sb = new StringBuilder("ProductsUiModel(title=");
        sb.append(str);
        sb.append(", products=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        if (str == null) {
            int i5 = i3 + 35;
            IsEnabledMessageCompanion = i5 % 128;
            iHashCode = i5 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = str.hashCode();
        }
        return (iHashCode * 31) + this.products.hashCode();
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 65;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<ProductUiModel> getProducts() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 115;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<ProductUiModel> list = this.products;
        int i4 = i2 + 99;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductsUiModel)) {
            int i2 = ColorUtilsCompanion + 81;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        ProductsUiModel productsUiModel = (ProductsUiModel) other;
        if (Intrinsics.areEqual(this.title, productsUiModel.title)) {
            return Intrinsics.areEqual(this.products, productsUiModel.products);
        }
        int i4 = IsEnabledMessageCompanion;
        int i5 = i4 + 15;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 99;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final ProductsUiModel copy(String title, List<ProductUiModel> products) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(products, "");
        ProductsUiModel productsUiModel = new ProductsUiModel(title, products);
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return productsUiModel;
    }

    public final List<ProductUiModel> component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.products;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 17;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductsUiModel copy$default(ProductsUiModel productsUiModel, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 105;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            str = productsUiModel.title;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 109;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            list = productsUiModel.products;
        }
        return productsUiModel.copy(str, list);
    }
}

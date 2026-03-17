package br.com.xpinc.stock.home.products.di;

import br.com.xpinc.stock.home.products.data.service.ProductsService;
import br.com.xpinc.stock.home.products.di.ProductsModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class ProductsModule_Companion_ProvideApimServiceFactory implements Factory<ProductsService> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final ProductsModule.Companion IsEnabledMessage;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        ProductsService productsServiceColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            productsServiceColorUtils = ColorUtils();
            int i3 = 83 / 0;
        } else {
            productsServiceColorUtils = ColorUtils();
        }
        int i4 = ColorUtilsCompanion + 69;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return productsServiceColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ProductsService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ProductsService productsServiceColorUtils = ColorUtils(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtilsCompanion + 75;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return productsServiceColorUtils;
    }

    private static ProductsService ColorUtils(ProductsModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ProductsService productsService = (ProductsService) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 37;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return productsService;
        }
        obj.hashCode();
        throw null;
    }
}

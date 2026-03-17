package br.com.xpinc.stock.home.products.di;

import br.com.xpinc.stock.home.products.data.service.ProductsService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class ProductsModule_ProvideApimServiceFactory implements Factory<ProductsService> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ProductsService productsServiceColorUtils = ColorUtils();
        int i3 = ColorUtilsCompanion + 119;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return productsServiceColorUtils;
    }

    private ProductsModule_ProvideApimServiceFactory(Provider<Retrofit> provider) {
        this.FlutterError = provider;
    }

    private ProductsService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.FlutterError.get());
        }
        ColorUtilsCompanion(this.FlutterError.get());
        throw null;
    }

    public static ProductsModule_ProvideApimServiceFactory IsEnabledMessageCompanion(Provider<Retrofit> provider) {
        int i = 2 % 2;
        ProductsModule_ProvideApimServiceFactory productsModule_ProvideApimServiceFactory = new ProductsModule_ProvideApimServiceFactory(provider);
        int i2 = ColorUtilsCompanion + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return productsModule_ProvideApimServiceFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ProductsService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ProductsService productsService = (ProductsService) Preconditions.IsEnabledMessage(ProductsModule.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 21;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 77 / 0;
        }
        return productsService;
    }
}

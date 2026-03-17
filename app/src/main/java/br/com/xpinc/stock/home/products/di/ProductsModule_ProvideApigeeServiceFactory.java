package br.com.xpinc.stock.home.products.di;

import br.com.xpinc.stock.home.products.data.service.ProductsService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class ProductsModule_ProvideApigeeServiceFactory implements Factory<ProductsService> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ProductsService productsServiceIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return productsServiceIsEnabledMessage;
    }

    private ProductsModule_ProvideApigeeServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtils = provider;
    }

    private ProductsService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(this.ColorUtils.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ProductsService productsServiceColorUtils = ColorUtils(this.ColorUtils.get());
        int i3 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return productsServiceColorUtils;
    }

    public static ProductsModule_ProvideApigeeServiceFactory FlutterError(Provider<Retrofit> provider) {
        int i = 2 % 2;
        ProductsModule_ProvideApigeeServiceFactory productsModule_ProvideApigeeServiceFactory = new ProductsModule_ProvideApigeeServiceFactory(provider);
        int i2 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return productsModule_ProvideApigeeServiceFactory;
    }

    private static ProductsService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(ProductsModule.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (ProductsService) objIsEnabledMessage;
        }
        int i4 = 33 / 0;
        return (ProductsService) objIsEnabledMessage;
    }
}

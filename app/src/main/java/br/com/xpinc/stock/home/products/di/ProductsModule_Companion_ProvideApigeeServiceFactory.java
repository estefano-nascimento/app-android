package br.com.xpinc.stock.home.products.di;

import br.com.xpinc.stock.home.products.data.service.ProductsService;
import br.com.xpinc.stock.home.products.di.ProductsModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class ProductsModule_Companion_ProvideApigeeServiceFactory implements Factory<ProductsService> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<Retrofit> ColorUtils;
    private final ProductsModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        ProductsService productsServiceIsEnabledMessage;
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            productsServiceIsEnabledMessage = IsEnabledMessage();
            int i3 = 83 / 0;
        } else {
            productsServiceIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = FlutterError + 93;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 0 / 0;
        }
        return productsServiceIsEnabledMessage;
    }

    private ProductsService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ProductsService productsServiceColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.ColorUtils.get());
        int i4 = ColorUtilsCompanion + 99;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 17 / 0;
        }
        return productsServiceColorUtilsCompanion;
    }

    private static ProductsService ColorUtilsCompanion(ProductsModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (ProductsService) objIsEnabledMessage;
        }
        int i4 = 0 / 0;
        return (ProductsService) objIsEnabledMessage;
    }
}

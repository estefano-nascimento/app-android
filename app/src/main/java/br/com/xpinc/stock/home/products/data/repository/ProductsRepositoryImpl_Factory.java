package br.com.xpinc.stock.home.products.data.repository;

import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.home.products.data.service.ProductsService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ProductsRepositoryImpl_Factory implements Factory<ProductsRepositoryImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<ProductsService> ColorUtils;
    private final Provider<RemoteConfigRepository> FlutterError;
    private final Provider<ProductsService> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ProductsRepositoryImpl productsRepositoryImplColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 == 0) {
            int i4 = 75 / 0;
        }
        return productsRepositoryImplColorUtilsCompanion;
    }

    private ProductsRepositoryImpl_Factory(Provider<ProductsService> provider, Provider<ProductsService> provider2, Provider<RemoteConfigRepository> provider3) {
        this.ColorUtils = provider;
        this.IsEnabledMessage = provider2;
        this.FlutterError = provider3;
    }

    private ProductsRepositoryImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        ProductsRepositoryImpl productsRepositoryImpl = new ProductsRepositoryImpl(this.ColorUtils.get(), this.IsEnabledMessage.get(), this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return productsRepositoryImpl;
    }

    public static ProductsRepositoryImpl_Factory IsEnabledMessage(Provider<ProductsService> provider, Provider<ProductsService> provider2, Provider<RemoteConfigRepository> provider3) {
        int i = 2 % 2;
        ProductsRepositoryImpl_Factory productsRepositoryImpl_Factory = new ProductsRepositoryImpl_Factory(provider, provider2, provider3);
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return productsRepositoryImpl_Factory;
    }
}

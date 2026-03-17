package br.com.xpinc.stock.home.products.domain.interactor;

import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.home.products.domain.repository.ProductsRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ProductsInteractorImpl_Factory implements Factory<ProductsInteractorImpl> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<RemoteConfigRepository> ColorUtilsCompanion;
    private final Provider<ProductsRepository> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            throw null;
        }
        ProductsInteractorImpl productsInteractorImplColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return productsInteractorImplColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private ProductsInteractorImpl_Factory(Provider<ProductsRepository> provider, Provider<RemoteConfigRepository> provider2) {
        this.FlutterError = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private ProductsInteractorImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        ProductsInteractorImpl productsInteractorImpl = new ProductsInteractorImpl(this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return productsInteractorImpl;
    }

    public static ProductsInteractorImpl_Factory FlutterError(Provider<ProductsRepository> provider, Provider<RemoteConfigRepository> provider2) {
        int i = 2 % 2;
        ProductsInteractorImpl_Factory productsInteractorImpl_Factory = new ProductsInteractorImpl_Factory(provider, provider2);
        int i2 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return productsInteractorImpl_Factory;
    }
}

package br.com.xpinc.stock.home.products.domain.analytics;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ProductsAnalyticsImpl_Factory implements Factory<ProductsAnalyticsImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Analytics> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ProductsAnalyticsImpl productsAnalyticsImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 81;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return productsAnalyticsImplIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ProductsAnalyticsImpl_Factory(Provider<Analytics> provider) {
        this.FlutterError = provider;
    }

    private ProductsAnalyticsImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ProductsAnalyticsImpl productsAnalyticsImpl = new ProductsAnalyticsImpl(this.FlutterError.get());
        int i2 = ColorUtils + 21;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 99 / 0;
        }
        return productsAnalyticsImpl;
    }

    public static ProductsAnalyticsImpl_Factory IsEnabledMessage(Provider<Analytics> provider) {
        int i = 2 % 2;
        ProductsAnalyticsImpl_Factory productsAnalyticsImpl_Factory = new ProductsAnalyticsImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return productsAnalyticsImpl_Factory;
    }
}

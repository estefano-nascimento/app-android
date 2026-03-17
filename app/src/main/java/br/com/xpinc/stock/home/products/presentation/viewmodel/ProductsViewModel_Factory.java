package br.com.xpinc.stock.home.products.presentation.viewmodel;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.home.products.domain.analytics.ProductsAnalytics;
import br.com.xpinc.stock.home.products.domain.interactor.ProductsInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ProductsViewModel_Factory implements Factory<ProductsViewModel> {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<CrashReporter> ColorUtilsCompanion;
    private final Provider<ProductsInteractor> FlutterError;
    private final Provider<ProductsAnalytics> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private ProductsViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<ProductsInteractor> provider3, Provider<ProductsAnalytics> provider4, Provider<CrashReporter> provider5) {
        this.ColorUtils = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.FlutterError = provider3;
        this.IsEnabledMessage = provider4;
        this.ColorUtilsCompanion = provider5;
    }

    private ProductsViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        ProductsViewModel productsViewModel = new ProductsViewModel(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i2 = ToggleMessage + 25;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return productsViewModel;
        }
        throw null;
    }

    public static ProductsViewModel_Factory IsEnabledMessageCompanion(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<ProductsInteractor> provider3, Provider<ProductsAnalytics> provider4, Provider<CrashReporter> provider5) {
        int i = 2 % 2;
        ProductsViewModel_Factory productsViewModel_Factory = new ProductsViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = ToggleMessageCompanion + 55;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return productsViewModel_Factory;
        }
        throw null;
    }
}

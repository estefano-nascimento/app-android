package br.com.xpinc.stock.services.serviceswidget.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class ServicesWidgetAnalyticsImpl_Factory implements Factory<ServicesWidgetAnalyticsImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<XpIncBrandsRepository> FlutterError;
    private final Provider<Analytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ServicesWidgetAnalyticsImpl servicesWidgetAnalyticsImplFlutterError = FlutterError();
        if (i3 == 0) {
            int i4 = 6 / 0;
        }
        return servicesWidgetAnalyticsImplFlutterError;
    }

    private ServicesWidgetAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.FlutterError = provider2;
    }

    private ServicesWidgetAnalyticsImpl FlutterError() {
        int i = 2 % 2;
        ServicesWidgetAnalyticsImpl servicesWidgetAnalyticsImpl = new ServicesWidgetAnalyticsImpl(this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 45 / 0;
        }
        return servicesWidgetAnalyticsImpl;
    }

    public static ServicesWidgetAnalyticsImpl_Factory IsEnabledMessage(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        int i = 2 % 2;
        ServicesWidgetAnalyticsImpl_Factory servicesWidgetAnalyticsImpl_Factory = new ServicesWidgetAnalyticsImpl_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 33 / 0;
        }
        return servicesWidgetAnalyticsImpl_Factory;
    }
}

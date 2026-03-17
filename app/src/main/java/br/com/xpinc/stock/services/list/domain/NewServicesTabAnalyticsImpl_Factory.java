package br.com.xpinc.stock.services.list.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class NewServicesTabAnalyticsImpl_Factory implements Factory<NewServicesTabAnalyticsImpl> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<XpIncBrandsRepository> ColorUtilsCompanion;
    private final Provider<Analytics> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        NewServicesTabAnalyticsImpl newServicesTabAnalyticsImplIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            newServicesTabAnalyticsImplIsEnabledMessage = IsEnabledMessage();
            int i3 = 55 / 0;
        } else {
            newServicesTabAnalyticsImplIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return newServicesTabAnalyticsImplIsEnabledMessage;
    }

    private NewServicesTabAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        this.FlutterError = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private NewServicesTabAnalyticsImpl IsEnabledMessage() {
        int i = 2 % 2;
        NewServicesTabAnalyticsImpl newServicesTabAnalyticsImpl = new NewServicesTabAnalyticsImpl(this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return newServicesTabAnalyticsImpl;
    }

    public static NewServicesTabAnalyticsImpl_Factory ColorUtilsCompanion(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        int i = 2 % 2;
        NewServicesTabAnalyticsImpl_Factory newServicesTabAnalyticsImpl_Factory = new NewServicesTabAnalyticsImpl_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return newServicesTabAnalyticsImpl_Factory;
    }
}

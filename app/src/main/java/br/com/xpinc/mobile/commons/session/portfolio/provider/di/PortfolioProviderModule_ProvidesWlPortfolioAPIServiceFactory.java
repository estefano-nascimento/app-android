package br.com.xpinc.mobile.commons.session.portfolio.provider.di;

import br.com.xpinc.mobile.commons.session.portfolio.provider.data.service.WlUserPortfolioAPIService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class PortfolioProviderModule_ProvidesWlPortfolioAPIServiceFactory implements Factory<WlUserPortfolioAPIService> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        WlUserPortfolioAPIService wlUserPortfolioAPIServiceFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 37;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return wlUserPortfolioAPIServiceFlutterError;
    }

    private PortfolioProviderModule_ProvidesWlPortfolioAPIServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private WlUserPortfolioAPIService FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        WlUserPortfolioAPIService wlUserPortfolioAPIServiceIsEnabledMessage = IsEnabledMessage(this.ColorUtilsCompanion.get());
        int i4 = FlutterError + 73;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return wlUserPortfolioAPIServiceIsEnabledMessage;
    }

    public static PortfolioProviderModule_ProvidesWlPortfolioAPIServiceFactory ColorUtilsCompanion(Provider<Retrofit> provider) {
        int i = 2 % 2;
        PortfolioProviderModule_ProvidesWlPortfolioAPIServiceFactory portfolioProviderModule_ProvidesWlPortfolioAPIServiceFactory = new PortfolioProviderModule_ProvidesWlPortfolioAPIServiceFactory(provider);
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return portfolioProviderModule_ProvidesWlPortfolioAPIServiceFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static WlUserPortfolioAPIService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        WlUserPortfolioAPIService wlUserPortfolioAPIService = (WlUserPortfolioAPIService) Preconditions.IsEnabledMessage(PortfolioProviderModule.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 23;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return wlUserPortfolioAPIService;
    }
}

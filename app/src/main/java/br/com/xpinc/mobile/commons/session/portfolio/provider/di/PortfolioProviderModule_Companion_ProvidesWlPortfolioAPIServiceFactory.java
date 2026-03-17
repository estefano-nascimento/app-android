package br.com.xpinc.mobile.commons.session.portfolio.provider.di;

import br.com.xpinc.mobile.commons.session.portfolio.provider.data.service.WlUserPortfolioAPIService;
import br.com.xpinc.mobile.commons.session.portfolio.provider.di.PortfolioProviderModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class PortfolioProviderModule_Companion_ProvidesWlPortfolioAPIServiceFactory implements Factory<WlUserPortfolioAPIService> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final PortfolioProviderModule.Companion FlutterError;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        WlUserPortfolioAPIService wlUserPortfolioAPIServiceColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 125;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return wlUserPortfolioAPIServiceColorUtils;
        }
        throw null;
    }

    private WlUserPortfolioAPIService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        WlUserPortfolioAPIService wlUserPortfolioAPIServiceColorUtilsCompanion = ColorUtilsCompanion(this.FlutterError, this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtils + 97;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 38 / 0;
        }
        return wlUserPortfolioAPIServiceColorUtilsCompanion;
    }

    private static WlUserPortfolioAPIService ColorUtilsCompanion(PortfolioProviderModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (WlUserPortfolioAPIService) objIsEnabledMessage;
        }
        int i4 = 56 / 0;
        return (WlUserPortfolioAPIService) objIsEnabledMessage;
    }
}

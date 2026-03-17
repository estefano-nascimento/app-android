package br.com.xpinc.mobile.commons.session.balanceprovider.di;

import br.com.xpinc.mobile.commons.session.balanceprovider.data.service.BalanceProviderAPIService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class BalanceProviderModule_ProvidesPortfolioAPIServiceFactory implements Factory<BalanceProviderAPIService> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        BalanceProviderAPIService balanceProviderAPIServiceColorUtils = ColorUtils();
        int i4 = ColorUtils + 13;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return balanceProviderAPIServiceColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private BalanceProviderModule_ProvidesPortfolioAPIServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private BalanceProviderAPIService ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(this.ColorUtilsCompanion.get());
        }
        int i3 = 75 / 0;
        return IsEnabledMessageCompanion(this.ColorUtilsCompanion.get());
    }

    public static BalanceProviderModule_ProvidesPortfolioAPIServiceFactory ColorUtils(Provider<Retrofit> provider) {
        int i = 2 % 2;
        BalanceProviderModule_ProvidesPortfolioAPIServiceFactory balanceProviderModule_ProvidesPortfolioAPIServiceFactory = new BalanceProviderModule_ProvidesPortfolioAPIServiceFactory(provider);
        int i2 = FlutterError + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return balanceProviderModule_ProvidesPortfolioAPIServiceFactory;
    }

    private static BalanceProviderAPIService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        BalanceProviderAPIService balanceProviderAPIService = (BalanceProviderAPIService) Preconditions.IsEnabledMessage(BalanceProviderModule.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 13;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 52 / 0;
        }
        return balanceProviderAPIService;
    }
}

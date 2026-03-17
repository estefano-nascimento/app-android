package br.com.xpinc.mobile.commons.session.portfolio.provider.di;

import br.com.xpinc.mobile.commons.session.portfolio.provider.data.service.UserPortfolioAPIService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class PortfolioProviderModule_ProvidesPortfolioAPIServiceFactory implements Factory<UserPortfolioAPIService> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        UserPortfolioAPIService userPortfolioAPIServiceColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 15;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return userPortfolioAPIServiceColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PortfolioProviderModule_ProvidesPortfolioAPIServiceFactory(Provider<Retrofit> provider) {
        this.IsEnabledMessage = provider;
    }

    private UserPortfolioAPIService ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(this.IsEnabledMessage.get());
        }
        IsEnabledMessage(this.IsEnabledMessage.get());
        throw null;
    }

    public static PortfolioProviderModule_ProvidesPortfolioAPIServiceFactory ColorUtils(Provider<Retrofit> provider) {
        int i = 2 % 2;
        PortfolioProviderModule_ProvidesPortfolioAPIServiceFactory portfolioProviderModule_ProvidesPortfolioAPIServiceFactory = new PortfolioProviderModule_ProvidesPortfolioAPIServiceFactory(provider);
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return portfolioProviderModule_ProvidesPortfolioAPIServiceFactory;
    }

    public static UserPortfolioAPIService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        UserPortfolioAPIService userPortfolioAPIService = (UserPortfolioAPIService) Preconditions.IsEnabledMessage(PortfolioProviderModule.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 125;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return userPortfolioAPIService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

package br.com.xpinc.mobile.commons.session.portfolio.provider.di;

import br.com.xpinc.mobile.commons.session.portfolio.provider.data.service.UserPortfolioAPIService;
import br.com.xpinc.mobile.commons.session.portfolio.provider.di.PortfolioProviderModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class PortfolioProviderModule_Companion_ProvidesPortfolioAPIServiceFactory implements Factory<UserPortfolioAPIService> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Retrofit> ColorUtilsCompanion;
    private final PortfolioProviderModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        UserPortfolioAPIService userPortfolioAPIServiceIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            userPortfolioAPIServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 86 / 0;
        } else {
            userPortfolioAPIServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ColorUtils + 65;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return userPortfolioAPIServiceIsEnabledMessageCompanion;
    }

    private UserPortfolioAPIService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        UserPortfolioAPIService userPortfolioAPIServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
        int i4 = ColorUtils + 39;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return userPortfolioAPIServiceIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static UserPortfolioAPIService IsEnabledMessageCompanion(PortfolioProviderModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        UserPortfolioAPIService userPortfolioAPIService = (UserPortfolioAPIService) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return userPortfolioAPIService;
    }
}

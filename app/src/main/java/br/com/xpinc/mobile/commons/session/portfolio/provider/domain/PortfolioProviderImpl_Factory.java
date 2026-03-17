package br.com.xpinc.mobile.commons.session.portfolio.provider.domain;

import br.com.xpinc.mobile.commons.session.portfolio.fallback.UserPortfolioFallback;
import br.com.xpinc.mobile.commons.session.portfolio.provider.data.repository.PortfolioRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class PortfolioProviderImpl_Factory implements Factory<PortfolioProviderImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<UserPortfolioFallback> ColorUtils;
    private final Provider<PortfolioRepository> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        PortfolioProviderImpl portfolioProviderImplColorUtils = ColorUtils();
        int i3 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return portfolioProviderImplColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private PortfolioProviderImpl_Factory(Provider<PortfolioRepository> provider, Provider<UserPortfolioFallback> provider2) {
        this.FlutterError = provider;
        this.ColorUtils = provider2;
    }

    private PortfolioProviderImpl ColorUtils() {
        int i = 2 % 2;
        PortfolioProviderImpl portfolioProviderImpl = new PortfolioProviderImpl(this.FlutterError.get(), this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 42 / 0;
        }
        return portfolioProviderImpl;
    }

    public static PortfolioProviderImpl_Factory IsEnabledMessage(Provider<PortfolioRepository> provider, Provider<UserPortfolioFallback> provider2) {
        int i = 2 % 2;
        PortfolioProviderImpl_Factory portfolioProviderImpl_Factory = new PortfolioProviderImpl_Factory(provider, provider2);
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return portfolioProviderImpl_Factory;
    }
}

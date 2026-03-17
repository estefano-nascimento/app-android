package br.com.xpinc.finance.investment.account.shared.portfolio;

import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.PortfolioProvider;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class FinancePortfolioProviderUseCaseImpl_Factory implements Factory<FinancePortfolioProviderUseCaseImpl> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<SchedulerFacade> ColorUtils;
    private final Provider<PortfolioProvider> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FinancePortfolioProviderUseCaseImpl financePortfolioProviderUseCaseImplColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 111;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return financePortfolioProviderUseCaseImplColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FinancePortfolioProviderUseCaseImpl_Factory(Provider<PortfolioProvider> provider, Provider<SchedulerFacade> provider2) {
        this.ColorUtilsCompanion = provider;
        this.ColorUtils = provider2;
    }

    private FinancePortfolioProviderUseCaseImpl ColorUtils() {
        int i = 2 % 2;
        FinancePortfolioProviderUseCaseImpl financePortfolioProviderUseCaseImpl = new FinancePortfolioProviderUseCaseImpl(this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i2 = FlutterError + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return financePortfolioProviderUseCaseImpl;
        }
        throw null;
    }

    public static FinancePortfolioProviderUseCaseImpl_Factory IsEnabledMessage(Provider<PortfolioProvider> provider, Provider<SchedulerFacade> provider2) {
        int i = 2 % 2;
        FinancePortfolioProviderUseCaseImpl_Factory financePortfolioProviderUseCaseImpl_Factory = new FinancePortfolioProviderUseCaseImpl_Factory(provider, provider2);
        int i2 = FlutterError + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return financePortfolioProviderUseCaseImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

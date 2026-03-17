package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository;

import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountPortfolio;
import br.com.xpinc.finance.investment.account.shared.portfolio.FinancePortfolioProviderUseCase;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.model.UserPortfolio;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentAccountHomePortfolioRepository_Factory implements Factory<InvestmentAccountHomePortfolioRepository> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<IMapper<UserPortfolio, InvestmentAccountPortfolio>> FlutterError;
    private final Provider<FinancePortfolioProviderUseCase> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomePortfolioRepository investmentAccountHomePortfolioRepositoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return investmentAccountHomePortfolioRepositoryIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private InvestmentAccountHomePortfolioRepository_Factory(Provider<FinancePortfolioProviderUseCase> provider, Provider<IMapper<UserPortfolio, InvestmentAccountPortfolio>> provider2) {
        this.IsEnabledMessage = provider;
        this.FlutterError = provider2;
    }

    private InvestmentAccountHomePortfolioRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        InvestmentAccountHomePortfolioRepository investmentAccountHomePortfolioRepository = new InvestmentAccountHomePortfolioRepository(this.IsEnabledMessage.get(), this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return investmentAccountHomePortfolioRepository;
        }
        throw null;
    }

    public static InvestmentAccountHomePortfolioRepository_Factory IsEnabledMessageCompanion(Provider<FinancePortfolioProviderUseCase> provider, Provider<IMapper<UserPortfolio, InvestmentAccountPortfolio>> provider2) {
        int i = 2 % 2;
        InvestmentAccountHomePortfolioRepository_Factory investmentAccountHomePortfolioRepository_Factory = new InvestmentAccountHomePortfolioRepository_Factory(provider, provider2);
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return investmentAccountHomePortfolioRepository_Factory;
        }
        throw null;
    }
}

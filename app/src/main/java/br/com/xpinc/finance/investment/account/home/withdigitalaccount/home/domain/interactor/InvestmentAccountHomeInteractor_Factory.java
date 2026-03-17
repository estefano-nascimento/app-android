package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor;

import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.data.IInvestmentAccountHomeRepository;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model.InvestmentAccountPortfolio;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.pattern.IInvestmentAccountHomeSectionFactory;
import br.com.xpinc.finance.investment.account.shared.portfolio.FinancePortfolioProviderUseCase;
import br.com.xpinc.finance.investmentaccount.service.model.FutureWithdrawal;
import br.com.xpinc.finance.remoteconfig.account.investment.IInvestmentAccountFeatureToggle;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import br.com.xpinc.financecomponenents.patterns.IDeeplinkFactory;
import br.com.xpinc.financecomponenents.patterns.IEyeToggleCommand;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financecomponenents.patterns.IShowDisclaimerStrategy;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.session.balanceprovider.IBalanceProvider;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.model.UserPortfolio;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentAccountHomeInteractor_Factory implements Factory<InvestmentAccountHomeInteractor> {
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private final Provider<IInvestmentAccountFeatureToggle> ArtificialStackFrames;
    private final Provider<CustomerCache> ColorUtils;
    private final Provider<IEyeToggleCommand> ColorUtilsCompanion;
    private final Provider<IBalanceProvider> FlutterError;
    private final Provider<IShowDisclaimerStrategy> IsEnabledMessage;
    private final Provider<IMapper<FutureWithdrawal, FutureWithdrawalVO>> IsEnabledMessageCompanion;
    private final Provider<IMapper<UserPortfolio, InvestmentAccountPortfolio>> Messages_gKt;
    private final Provider<Boolean> ToggleMessage;
    private final Provider<IDeeplinkFactory> ToggleMessageCompanion;
    private final Provider<IInvestmentAccountHomeSectionFactory> WakelockPlusApi;
    private final Provider<FinancePortfolioProviderUseCase> WakelockPlusApiCompanion;
    private final Provider<SelectedFlavor> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Provider<IInvestmentAccountHomeRepository> WakelockPlusApiCompanionExternalSyntheticLambda1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 57;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeInteractor investmentAccountHomeInteractorIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCompanioncodec2 + 109;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountHomeInteractorIsEnabledMessageCompanion;
    }

    private InvestmentAccountHomeInteractor_Factory(Provider<IDeeplinkFactory> provider, Provider<IInvestmentAccountHomeSectionFactory> provider2, Provider<FinancePortfolioProviderUseCase> provider3, Provider<IBalanceProvider> provider4, Provider<IMapper<UserPortfolio, InvestmentAccountPortfolio>> provider5, Provider<IMapper<FutureWithdrawal, FutureWithdrawalVO>> provider6, Provider<IInvestmentAccountFeatureToggle> provider7, Provider<IInvestmentAccountHomeRepository> provider8, Provider<SelectedFlavor> provider9, Provider<CustomerCache> provider10, Provider<Boolean> provider11, Provider<IShowDisclaimerStrategy> provider12, Provider<IEyeToggleCommand> provider13) {
        this.ToggleMessageCompanion = provider;
        this.WakelockPlusApi = provider2;
        this.WakelockPlusApiCompanion = provider3;
        this.FlutterError = provider4;
        this.Messages_gKt = provider5;
        this.IsEnabledMessageCompanion = provider6;
        this.ArtificialStackFrames = provider7;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = provider8;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = provider9;
        this.ColorUtils = provider10;
        this.ToggleMessage = provider11;
        this.IsEnabledMessage = provider12;
        this.ColorUtilsCompanion = provider13;
    }

    private InvestmentAccountHomeInteractor IsEnabledMessageCompanion() {
        int i = 2 % 2;
        InvestmentAccountHomeInteractor investmentAccountHomeInteractor = new InvestmentAccountHomeInteractor(this.ToggleMessageCompanion.get(), this.WakelockPlusApi.get(), this.WakelockPlusApiCompanion.get(), this.FlutterError.get(), this.Messages_gKt.get(), this.IsEnabledMessageCompanion.get(), this.ArtificialStackFrames.get(), this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(), this.WakelockPlusApiCompanionExternalSyntheticLambda0.get(), this.ColorUtils.get(), this.ToggleMessage.get().booleanValue(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i2 = WakelockPlusApiCompanioncodec2 + 39;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 39 / 0;
        }
        return investmentAccountHomeInteractor;
    }

    public static InvestmentAccountHomeInteractor_Factory IsEnabledMessageCompanion(Provider<IDeeplinkFactory> provider, Provider<IInvestmentAccountHomeSectionFactory> provider2, Provider<FinancePortfolioProviderUseCase> provider3, Provider<IBalanceProvider> provider4, Provider<IMapper<UserPortfolio, InvestmentAccountPortfolio>> provider5, Provider<IMapper<FutureWithdrawal, FutureWithdrawalVO>> provider6, Provider<IInvestmentAccountFeatureToggle> provider7, Provider<IInvestmentAccountHomeRepository> provider8, Provider<SelectedFlavor> provider9, Provider<CustomerCache> provider10, Provider<Boolean> provider11, Provider<IShowDisclaimerStrategy> provider12, Provider<IEyeToggleCommand> provider13) {
        int i = 2 % 2;
        InvestmentAccountHomeInteractor_Factory investmentAccountHomeInteractor_Factory = new InvestmentAccountHomeInteractor_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13);
        int i2 = WakelockPlusApiCodec + 15;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountHomeInteractor_Factory;
    }
}

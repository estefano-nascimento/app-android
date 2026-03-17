package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor;

import br.com.xpinc.finance.financecomponents.allowlist.investmentaccount.CanReactivateDigitalAccountFeatureFlag;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.analytics.IInvestmentAccountHomeWithoutActivationAnalytics;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.mapper.IInvestmentAccountHomeVOMapper;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeAdvertisementBottomSheetRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeAdvertisementTypeRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeBannerRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeCanReactivateRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeDataRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomePortfolioRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeWaitListFeedbackRepository;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.eye.data.EyeControlPrefs;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentAccountHomeWithoutActivationInteractor_Factory implements Factory<InvestmentAccountHomeWithoutActivationInteractor> {
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private final Provider<SchedulerFacade> ArtificialStackFrames;
    private final Provider<IInvestmentAccountHomeDataRepository> ColorUtils;
    private final Provider<IInvestmentAccountHomeAdvertisementBottomSheetRepository> ColorUtilsCompanion;
    private final Provider<IInvestmentAccountHomeBannerRepository> FlutterError;
    private final Provider<IInvestmentAccountHomeWithoutActivationAnalytics> IsEnabledMessage;
    private final Provider<IInvestmentAccountHomeAdvertisementTypeRepository> IsEnabledMessageCompanion;
    private final Provider<CanReactivateDigitalAccountFeatureFlag> Messages_gKt;
    private final Provider<IInvestmentAccountHomeCanReactivateRepository> ToggleMessage;
    private final Provider<IInvestmentAccountHomePortfolioRepository> ToggleMessageCompanion;
    private final Provider<IReporter> WakelockPlusApi;
    private final Provider<EyeControlPrefs> WakelockPlusApiCompanion;
    private final Provider<IInvestmentAccountHomeVOMapper> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Provider<IInvestmentAccountHomeWaitListFeedbackRepository> WakelockPlusApiCompanionExternalSyntheticLambda1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 125;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractorIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCodec + 5;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return investmentAccountHomeWithoutActivationInteractorIsEnabledMessage;
        }
        throw null;
    }

    private InvestmentAccountHomeWithoutActivationInteractor_Factory(Provider<IInvestmentAccountHomeWaitListFeedbackRepository> provider, Provider<IInvestmentAccountHomeAdvertisementTypeRepository> provider2, Provider<IInvestmentAccountHomeBannerRepository> provider3, Provider<IInvestmentAccountHomePortfolioRepository> provider4, Provider<IInvestmentAccountHomeAdvertisementBottomSheetRepository> provider5, Provider<IInvestmentAccountHomeDataRepository> provider6, Provider<SchedulerFacade> provider7, Provider<EyeControlPrefs> provider8, Provider<IInvestmentAccountHomeVOMapper> provider9, Provider<IInvestmentAccountHomeWithoutActivationAnalytics> provider10, Provider<IReporter> provider11, Provider<IInvestmentAccountHomeCanReactivateRepository> provider12, Provider<CanReactivateDigitalAccountFeatureFlag> provider13) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.FlutterError = provider3;
        this.ToggleMessageCompanion = provider4;
        this.ColorUtilsCompanion = provider5;
        this.ColorUtils = provider6;
        this.ArtificialStackFrames = provider7;
        this.WakelockPlusApiCompanion = provider8;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = provider9;
        this.IsEnabledMessage = provider10;
        this.WakelockPlusApi = provider11;
        this.ToggleMessage = provider12;
        this.Messages_gKt = provider13;
    }

    private InvestmentAccountHomeWithoutActivationInteractor IsEnabledMessage() {
        int i = 2 % 2;
        InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = new InvestmentAccountHomeWithoutActivationInteractor(this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.ToggleMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.ArtificialStackFrames.get(), this.WakelockPlusApiCompanion.get(), this.WakelockPlusApiCompanionExternalSyntheticLambda0.get(), this.IsEnabledMessage.get(), this.WakelockPlusApi.get(), this.ToggleMessage.get(), this.Messages_gKt.get());
        int i2 = WakelockPlusApiCodec + 75;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return investmentAccountHomeWithoutActivationInteractor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static InvestmentAccountHomeWithoutActivationInteractor_Factory IsEnabledMessage(Provider<IInvestmentAccountHomeWaitListFeedbackRepository> provider, Provider<IInvestmentAccountHomeAdvertisementTypeRepository> provider2, Provider<IInvestmentAccountHomeBannerRepository> provider3, Provider<IInvestmentAccountHomePortfolioRepository> provider4, Provider<IInvestmentAccountHomeAdvertisementBottomSheetRepository> provider5, Provider<IInvestmentAccountHomeDataRepository> provider6, Provider<SchedulerFacade> provider7, Provider<EyeControlPrefs> provider8, Provider<IInvestmentAccountHomeVOMapper> provider9, Provider<IInvestmentAccountHomeWithoutActivationAnalytics> provider10, Provider<IReporter> provider11, Provider<IInvestmentAccountHomeCanReactivateRepository> provider12, Provider<CanReactivateDigitalAccountFeatureFlag> provider13) {
        int i = 2 % 2;
        InvestmentAccountHomeWithoutActivationInteractor_Factory investmentAccountHomeWithoutActivationInteractor_Factory = new InvestmentAccountHomeWithoutActivationInteractor_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13);
        int i2 = WakelockPlusApiCodec + 97;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountHomeWithoutActivationInteractor_Factory;
    }
}

package br.com.xpinc.finance.digitalaccount.home.domain.interactor;

import br.com.xpinc.finance.digitalaccount.home.data.repository.IDigitalAccountHomeRepository;
import br.com.xpinc.finance.digitalaccount.home.domain.delegate.IDigitalAccountStateDelegate;
import br.com.xpinc.finance.digitalaccount.home.domain.mapper.IOverdraftMapper;
import br.com.xpinc.finance.digitalaccount.home.domain.mapper.IToInvestmentAccountWidgetPortfolioMapper;
import br.com.xpinc.finance.digitalaccount.home.domain.pattern.IClipboardStrategy;
import br.com.xpinc.finance.digitalaccount.home.domain.pattern.IDigitalAccountHomeSectionFactory;
import br.com.xpinc.finance.financecomponents.allowlist.debitcard.IDebitCardFeatureFlag;
import br.com.xpinc.finance.financecomponents.allowlist.directdebit.IDirectDebitFeatureFlag;
import br.com.xpinc.finance.financecomponents.allowlist.insurance.IInsuranceFeatureFlag;
import br.com.xpinc.finance.financecomponents.allowlist.payment.IVehicularDebitsFeatureFlag;
import br.com.xpinc.finance.investment.account.shared.portfolio.FinancePortfolioProviderUseCase;
import br.com.xpinc.financecomponenents.patterns.IDeeplinkFactory;
import br.com.xpinc.financecomponenents.patterns.IEyeToggleCommand;
import br.com.xpinc.financecomponenents.patterns.IShowDisclaimerStrategy;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountHomeInteractor_Factory implements Factory<DigitalAccountHomeInteractor> {
    private static int CoroutineDebuggingKt = 0;
    private static int _CREATION = 1;
    private final Provider<IVehicularDebitsFeatureFlag> ArtificialStackFrames;
    private final Provider<IDeeplinkFactory> ColorUtils;
    private final Provider<IDigitalAccountStateDelegate> ColorUtilsCompanion;
    private final Provider<IDirectDebitFeatureFlag> FlutterError;
    private final Provider<IClipboardStrategy> IsEnabledMessage;
    private final Provider<IDebitCardFeatureFlag> IsEnabledMessageCompanion;
    private final Provider<IOverdraftMapper> Messages_gKt;
    private final Provider<IShowDisclaimerStrategy> ToggleMessage;
    private final Provider<IInsuranceFeatureFlag> ToggleMessageCompanion;
    private final Provider<IEyeToggleCommand> WakelockPlusApi;
    private final Provider<IDigitalAccountHomeRepository> WakelockPlusApiCodec;
    private final Provider<IDigitalAccountHomeSectionFactory> WakelockPlusApiCompanion;
    private final Provider<IToInvestmentAccountWidgetPortfolioMapper> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Provider<SelectedFlavor> WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Provider<FinancePortfolioProviderUseCase> WakelockPlusApiCompanioncodec2;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        DigitalAccountHomeInteractor digitalAccountHomeInteractorColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = _CREATION + 19;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            digitalAccountHomeInteractorColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = 79 / 0;
        } else {
            digitalAccountHomeInteractorColorUtilsCompanion = ColorUtilsCompanion();
        }
        int i4 = _CREATION + 107;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            return digitalAccountHomeInteractorColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private DigitalAccountHomeInteractor_Factory(Provider<FinancePortfolioProviderUseCase> provider, Provider<IDigitalAccountHomeRepository> provider2, Provider<IDigitalAccountHomeSectionFactory> provider3, Provider<IToInvestmentAccountWidgetPortfolioMapper> provider4, Provider<IOverdraftMapper> provider5, Provider<IDeeplinkFactory> provider6, Provider<IClipboardStrategy> provider7, Provider<SelectedFlavor> provider8, Provider<IDebitCardFeatureFlag> provider9, Provider<IDirectDebitFeatureFlag> provider10, Provider<IVehicularDebitsFeatureFlag> provider11, Provider<IInsuranceFeatureFlag> provider12, Provider<IShowDisclaimerStrategy> provider13, Provider<IEyeToggleCommand> provider14, Provider<IDigitalAccountStateDelegate> provider15) {
        this.WakelockPlusApiCompanioncodec2 = provider;
        this.WakelockPlusApiCodec = provider2;
        this.WakelockPlusApiCompanion = provider3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = provider4;
        this.Messages_gKt = provider5;
        this.ColorUtils = provider6;
        this.IsEnabledMessage = provider7;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = provider8;
        this.IsEnabledMessageCompanion = provider9;
        this.FlutterError = provider10;
        this.ArtificialStackFrames = provider11;
        this.ToggleMessageCompanion = provider12;
        this.ToggleMessage = provider13;
        this.WakelockPlusApi = provider14;
        this.ColorUtilsCompanion = provider15;
    }

    private DigitalAccountHomeInteractor ColorUtilsCompanion() {
        int i = 2 % 2;
        DigitalAccountHomeInteractor digitalAccountHomeInteractor = new DigitalAccountHomeInteractor(this.WakelockPlusApiCompanioncodec2.get(), this.WakelockPlusApiCodec.get(), this.WakelockPlusApiCompanion.get(), this.WakelockPlusApiCompanionExternalSyntheticLambda0.get(), this.Messages_gKt.get(), this.ColorUtils.get(), this.IsEnabledMessage.get(), this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.ArtificialStackFrames.get(), this.ToggleMessageCompanion.get(), this.ToggleMessage.get(), this.WakelockPlusApi.get(), this.ColorUtilsCompanion.get());
        int i2 = _CREATION + 11;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountHomeInteractor;
    }

    public static DigitalAccountHomeInteractor_Factory IsEnabledMessageCompanion(Provider<FinancePortfolioProviderUseCase> provider, Provider<IDigitalAccountHomeRepository> provider2, Provider<IDigitalAccountHomeSectionFactory> provider3, Provider<IToInvestmentAccountWidgetPortfolioMapper> provider4, Provider<IOverdraftMapper> provider5, Provider<IDeeplinkFactory> provider6, Provider<IClipboardStrategy> provider7, Provider<SelectedFlavor> provider8, Provider<IDebitCardFeatureFlag> provider9, Provider<IDirectDebitFeatureFlag> provider10, Provider<IVehicularDebitsFeatureFlag> provider11, Provider<IInsuranceFeatureFlag> provider12, Provider<IShowDisclaimerStrategy> provider13, Provider<IEyeToggleCommand> provider14, Provider<IDigitalAccountStateDelegate> provider15) {
        int i = 2 % 2;
        DigitalAccountHomeInteractor_Factory digitalAccountHomeInteractor_Factory = new DigitalAccountHomeInteractor_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15);
        int i2 = _CREATION + 53;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountHomeInteractor_Factory;
    }
}

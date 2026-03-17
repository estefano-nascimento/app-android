package br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.interactor;

import br.com.xpinc.finance.transference.ted.data.repository.ITransferenceUsingAgencyAndAccountRepository;
import br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder;
import br.com.xpinc.financecomponenents.patterns.IDateHelper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class TransferenceSummaryInteractor_Factory implements Factory<TransferenceSummaryInteractor> {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<IDateHelper> ColorUtils;
    private final Provider<String> ColorUtilsCompanion;
    private final Provider<ITransferenceUsingAgencyAndAccountRepository> FlutterError;
    private final Provider<Boolean> IsEnabledMessage;
    private final Provider<ITransferenceUsingAgencyAndAccountBuilder> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 63;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TransferenceSummaryInteractor transferenceSummaryInteractorColorUtils = ColorUtils();
        if (i3 != 0) {
            int i4 = 67 / 0;
        }
        return transferenceSummaryInteractorColorUtils;
    }

    private TransferenceSummaryInteractor_Factory(Provider<ITransferenceUsingAgencyAndAccountBuilder> provider, Provider<IDateHelper> provider2, Provider<String> provider3, Provider<ITransferenceUsingAgencyAndAccountRepository> provider4, Provider<Boolean> provider5) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtils = provider2;
        this.ColorUtilsCompanion = provider3;
        this.FlutterError = provider4;
        this.IsEnabledMessage = provider5;
    }

    private TransferenceSummaryInteractor ColorUtils() {
        int i = 2 % 2;
        TransferenceSummaryInteractor transferenceSummaryInteractor = new TransferenceSummaryInteractor(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get().booleanValue());
        int i2 = WakelockPlusApiCompanion + 51;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 82 / 0;
        }
        return transferenceSummaryInteractor;
    }

    public static TransferenceSummaryInteractor_Factory IsEnabledMessage(Provider<ITransferenceUsingAgencyAndAccountBuilder> provider, Provider<IDateHelper> provider2, Provider<String> provider3, Provider<ITransferenceUsingAgencyAndAccountRepository> provider4, Provider<Boolean> provider5) {
        int i = 2 % 2;
        TransferenceSummaryInteractor_Factory transferenceSummaryInteractor_Factory = new TransferenceSummaryInteractor_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = WakelockPlusApiCompanion + 111;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return transferenceSummaryInteractor_Factory;
    }
}

package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.interactor;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern.IUsingXPAccountTransferenceBuilder;
import br.com.xpinc.financecomponenents.patterns.IDateHelper;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StepTransferenceSummaryInteractor_Factory implements Factory<StepTransferenceSummaryInteractor> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<IReporter> ColorUtilsCompanion;
    private final Provider<IDateHelper> IsEnabledMessage;
    private final Provider<IUsingXPAccountTransferenceBuilder> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StepTransferenceSummaryInteractor_Factory(Provider<IReporter> provider, Provider<IUsingXPAccountTransferenceBuilder> provider2, Provider<IDateHelper> provider3) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.IsEnabledMessage = provider3;
    }

    private StepTransferenceSummaryInteractor IsEnabledMessage() {
        int i = 2 % 2;
        StepTransferenceSummaryInteractor stepTransferenceSummaryInteractor = new StepTransferenceSummaryInteractor(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtils + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stepTransferenceSummaryInteractor;
    }

    public static StepTransferenceSummaryInteractor_Factory IsEnabledMessage(Provider<IReporter> provider, Provider<IUsingXPAccountTransferenceBuilder> provider2, Provider<IDateHelper> provider3) {
        int i = 2 % 2;
        StepTransferenceSummaryInteractor_Factory stepTransferenceSummaryInteractor_Factory = new StepTransferenceSummaryInteractor_Factory(provider, provider2, provider3);
        int i2 = FlutterError + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stepTransferenceSummaryInteractor_Factory;
    }
}

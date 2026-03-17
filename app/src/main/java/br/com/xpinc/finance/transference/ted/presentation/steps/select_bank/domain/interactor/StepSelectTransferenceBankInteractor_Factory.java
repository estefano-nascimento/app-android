package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor;

import br.com.xpinc.finance.transference.service.model.TEDBanksResponse;
import br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.data.repository.IStepSelectTransferenceBankRepository;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankListable;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import dagger.internal.Factory;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StepSelectTransferenceBankInteractor_Factory implements Factory<StepSelectTransferenceBankInteractor> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<IStepSelectTransferenceBankRepository> FlutterError;
    private final Provider<IMapper<TEDBanksResponse, List<BankListable>>> IsEnabledMessage;
    private final Provider<ITransferenceUsingAgencyAndAccountBuilder> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StepSelectTransferenceBankInteractor stepSelectTransferenceBankInteractorIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 57;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stepSelectTransferenceBankInteractorIsEnabledMessage;
        }
        throw null;
    }

    private StepSelectTransferenceBankInteractor_Factory(Provider<ITransferenceUsingAgencyAndAccountBuilder> provider, Provider<IMapper<TEDBanksResponse, List<BankListable>>> provider2, Provider<IStepSelectTransferenceBankRepository> provider3) {
        this.IsEnabledMessageCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.FlutterError = provider3;
    }

    private StepSelectTransferenceBankInteractor IsEnabledMessage() {
        int i = 2 % 2;
        StepSelectTransferenceBankInteractor stepSelectTransferenceBankInteractor = new StepSelectTransferenceBankInteractor(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.FlutterError.get());
        int i2 = ColorUtils + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stepSelectTransferenceBankInteractor;
        }
        throw null;
    }

    public static StepSelectTransferenceBankInteractor_Factory ColorUtilsCompanion(Provider<ITransferenceUsingAgencyAndAccountBuilder> provider, Provider<IMapper<TEDBanksResponse, List<BankListable>>> provider2, Provider<IStepSelectTransferenceBankRepository> provider3) {
        int i = 2 % 2;
        StepSelectTransferenceBankInteractor_Factory stepSelectTransferenceBankInteractor_Factory = new StepSelectTransferenceBankInteractor_Factory(provider, provider2, provider3);
        int i2 = ColorUtilsCompanion + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return stepSelectTransferenceBankInteractor_Factory;
        }
        throw null;
    }
}

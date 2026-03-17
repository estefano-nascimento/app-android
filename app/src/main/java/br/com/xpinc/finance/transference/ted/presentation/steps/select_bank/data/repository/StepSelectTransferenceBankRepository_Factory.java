package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.data.repository;

import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StepSelectTransferenceBankRepository_Factory implements Factory<StepSelectTransferenceBankRepository> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<ITransferenceRequestHandler> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StepSelectTransferenceBankRepository stepSelectTransferenceBankRepositoryColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 5 / 0;
        }
        return stepSelectTransferenceBankRepositoryColorUtilsCompanion;
    }

    private StepSelectTransferenceBankRepository_Factory(Provider<ITransferenceRequestHandler> provider) {
        this.ColorUtils = provider;
    }

    private StepSelectTransferenceBankRepository ColorUtilsCompanion() {
        int i = 2 % 2;
        StepSelectTransferenceBankRepository stepSelectTransferenceBankRepository = new StepSelectTransferenceBankRepository(this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stepSelectTransferenceBankRepository;
    }

    public static StepSelectTransferenceBankRepository_Factory ColorUtilsCompanion(Provider<ITransferenceRequestHandler> provider) {
        int i = 2 % 2;
        StepSelectTransferenceBankRepository_Factory stepSelectTransferenceBankRepository_Factory = new StepSelectTransferenceBankRepository_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 89 / 0;
        }
        return stepSelectTransferenceBankRepository_Factory;
    }
}

package br.com.xpinc.finance.transference.ted.data.repository;

import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class TransferenceUsingAgencyAndAccountRepository_Factory implements Factory<TransferenceUsingAgencyAndAccountRepository> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<Boolean> ColorUtils;
    private final Provider<ITransferenceRequestHandler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private TransferenceUsingAgencyAndAccountRepository_Factory(Provider<ITransferenceRequestHandler> provider, Provider<Boolean> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtils = provider2;
    }

    private TransferenceUsingAgencyAndAccountRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        TransferenceUsingAgencyAndAccountRepository transferenceUsingAgencyAndAccountRepository = new TransferenceUsingAgencyAndAccountRepository(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get().booleanValue());
        int i2 = ColorUtilsCompanion + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return transferenceUsingAgencyAndAccountRepository;
    }

    public static TransferenceUsingAgencyAndAccountRepository_Factory ColorUtils(Provider<ITransferenceRequestHandler> provider, Provider<Boolean> provider2) {
        int i = 2 % 2;
        TransferenceUsingAgencyAndAccountRepository_Factory transferenceUsingAgencyAndAccountRepository_Factory = new TransferenceUsingAgencyAndAccountRepository_Factory(provider, provider2);
        int i2 = FlutterError + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return transferenceUsingAgencyAndAccountRepository_Factory;
    }
}

package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.data;

import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AccountDetailsRepository_Factory implements Factory<AccountDetailsRepository> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<ITransferenceRequestHandler> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AccountDetailsRepository accountDetailsRepositoryColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return accountDetailsRepositoryColorUtilsCompanion;
    }

    private AccountDetailsRepository_Factory(Provider<ITransferenceRequestHandler> provider) {
        this.IsEnabledMessage = provider;
    }

    private AccountDetailsRepository ColorUtilsCompanion() {
        int i = 2 % 2;
        AccountDetailsRepository accountDetailsRepository = new AccountDetailsRepository(this.IsEnabledMessage.get());
        int i2 = ColorUtils + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return accountDetailsRepository;
    }

    public static AccountDetailsRepository_Factory IsEnabledMessage(Provider<ITransferenceRequestHandler> provider) {
        int i = 2 % 2;
        AccountDetailsRepository_Factory accountDetailsRepository_Factory = new AccountDetailsRepository_Factory(provider);
        int i2 = ColorUtils + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return accountDetailsRepository_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.domain.interactor;

import br.com.xpinc.finance.service.core.model.XPDigitalAccountResponse;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.data.IAccountDetailsRepository;
import br.com.xpinc.finance.transference.service.model.AccountDetailsResponse;
import br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation.model.BeneficiaryInformation;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AccountDetailsInteractor_Factory implements Factory<AccountDetailsInteractor> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<IMapper<XPDigitalAccountResponse<AccountDetailsResponse>, BeneficiaryInformation>> FlutterError;
    private final Provider<IAccountDetailsRepository> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AccountDetailsInteractor accountDetailsInteractorFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 77;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 84 / 0;
        }
        return accountDetailsInteractorFlutterError;
    }

    private AccountDetailsInteractor_Factory(Provider<IAccountDetailsRepository> provider, Provider<IMapper<XPDigitalAccountResponse<AccountDetailsResponse>, BeneficiaryInformation>> provider2) {
        this.IsEnabledMessage = provider;
        this.FlutterError = provider2;
    }

    private AccountDetailsInteractor FlutterError() {
        int i = 2 % 2;
        AccountDetailsInteractor accountDetailsInteractor = new AccountDetailsInteractor(this.IsEnabledMessage.get(), this.FlutterError.get());
        int i2 = ColorUtils + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return accountDetailsInteractor;
        }
        throw null;
    }

    public static AccountDetailsInteractor_Factory IsEnabledMessageCompanion(Provider<IAccountDetailsRepository> provider, Provider<IMapper<XPDigitalAccountResponse<AccountDetailsResponse>, BeneficiaryInformation>> provider2) {
        int i = 2 % 2;
        AccountDetailsInteractor_Factory accountDetailsInteractor_Factory = new AccountDetailsInteractor_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return accountDetailsInteractor_Factory;
    }
}

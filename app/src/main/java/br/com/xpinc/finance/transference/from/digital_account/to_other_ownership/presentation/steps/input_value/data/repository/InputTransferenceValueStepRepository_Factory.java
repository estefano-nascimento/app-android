package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.data.repository;

import br.com.xpinc.finance.transfer.service.commons.strategy.IAvailableBalanceToTransferRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.IHasDuplicityRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.IValidateDateRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.IWithdrawalContextRequestStrategy;
import br.com.xpinc.finance.transference.service.model.DigitalAccountTransferenceContextResponse;
import br.com.xpinc.finance.transference.service.model.DigitalAccountValidationDateResponse;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InputTransferenceValueStepRepository_Factory implements Factory<InputTransferenceValueStepRepository> {
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<IValidateDateRequestStrategy<DigitalAccountValidationDateResponse>> ColorUtils;
    private final Provider<IWithdrawalContextRequestStrategy<DigitalAccountTransferenceContextResponse>> FlutterError;
    private final Provider<IHasDuplicityRequestStrategy> IsEnabledMessage;
    private final Provider<IAvailableBalanceToTransferRequestStrategy> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        InputTransferenceValueStepRepository inputTransferenceValueStepRepositoryColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ToggleMessageCompanion + 79;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return inputTransferenceValueStepRepositoryColorUtilsCompanion;
    }

    private InputTransferenceValueStepRepository_Factory(Provider<IHasDuplicityRequestStrategy> provider, Provider<IWithdrawalContextRequestStrategy<DigitalAccountTransferenceContextResponse>> provider2, Provider<IValidateDateRequestStrategy<DigitalAccountValidationDateResponse>> provider3, Provider<IAvailableBalanceToTransferRequestStrategy> provider4) {
        this.IsEnabledMessage = provider;
        this.FlutterError = provider2;
        this.ColorUtils = provider3;
        this.IsEnabledMessageCompanion = provider4;
    }

    private InputTransferenceValueStepRepository ColorUtilsCompanion() {
        int i = 2 % 2;
        InputTransferenceValueStepRepository inputTransferenceValueStepRepository = new InputTransferenceValueStepRepository(this.IsEnabledMessage.get(), this.FlutterError.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return inputTransferenceValueStepRepository;
    }

    public static InputTransferenceValueStepRepository_Factory FlutterError(Provider<IHasDuplicityRequestStrategy> provider, Provider<IWithdrawalContextRequestStrategy<DigitalAccountTransferenceContextResponse>> provider2, Provider<IValidateDateRequestStrategy<DigitalAccountValidationDateResponse>> provider3, Provider<IAvailableBalanceToTransferRequestStrategy> provider4) {
        int i = 2 % 2;
        InputTransferenceValueStepRepository_Factory inputTransferenceValueStepRepository_Factory = new InputTransferenceValueStepRepository_Factory(provider, provider2, provider3, provider4);
        int i2 = ToggleMessageCompanion + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return inputTransferenceValueStepRepository_Factory;
    }
}

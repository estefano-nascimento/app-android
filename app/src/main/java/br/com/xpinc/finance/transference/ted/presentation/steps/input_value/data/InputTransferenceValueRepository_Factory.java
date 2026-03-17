package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.data;

import br.com.xpinc.finance.transfer.service.commons.strategy.ICheckLimitStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.IHasDuplicityRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.IValidateDateRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.IWithdrawalContextRequestStrategy;
import br.com.xpinc.finance.transference.service.model.DigitalAccountTransferenceContextResponse;
import br.com.xpinc.finance.transference.service.model.DigitalAccountValidationDateResponse;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InputTransferenceValueRepository_Factory implements Factory<InputTransferenceValueRepository> {
    private static int FlutterError = 0;
    private static int ToggleMessage = 1;
    private final Provider<IHasDuplicityRequestStrategy> ColorUtils;
    private final Provider<IWithdrawalContextRequestStrategy<DigitalAccountTransferenceContextResponse>> ColorUtilsCompanion;
    private final Provider<ICheckLimitStrategy> IsEnabledMessage;
    private final Provider<IValidateDateRequestStrategy<DigitalAccountValidationDateResponse>> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        InputTransferenceValueRepository inputTransferenceValueRepositoryColorUtils;
        int i = 2 % 2;
        int i2 = ToggleMessage + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            inputTransferenceValueRepositoryColorUtils = ColorUtils();
            int i3 = 81 / 0;
        } else {
            inputTransferenceValueRepositoryColorUtils = ColorUtils();
        }
        int i4 = ToggleMessage + 51;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return inputTransferenceValueRepositoryColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private InputTransferenceValueRepository_Factory(Provider<IHasDuplicityRequestStrategy> provider, Provider<IValidateDateRequestStrategy<DigitalAccountValidationDateResponse>> provider2, Provider<IWithdrawalContextRequestStrategy<DigitalAccountTransferenceContextResponse>> provider3, Provider<ICheckLimitStrategy> provider4) {
        this.ColorUtils = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.ColorUtilsCompanion = provider3;
        this.IsEnabledMessage = provider4;
    }

    private InputTransferenceValueRepository ColorUtils() {
        int i = 2 % 2;
        InputTransferenceValueRepository inputTransferenceValueRepository = new InputTransferenceValueRepository(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get());
        int i2 = FlutterError + 71;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return inputTransferenceValueRepository;
    }

    public static InputTransferenceValueRepository_Factory IsEnabledMessageCompanion(Provider<IHasDuplicityRequestStrategy> provider, Provider<IValidateDateRequestStrategy<DigitalAccountValidationDateResponse>> provider2, Provider<IWithdrawalContextRequestStrategy<DigitalAccountTransferenceContextResponse>> provider3, Provider<ICheckLimitStrategy> provider4) {
        int i = 2 % 2;
        InputTransferenceValueRepository_Factory inputTransferenceValueRepository_Factory = new InputTransferenceValueRepository_Factory(provider, provider2, provider3, provider4);
        int i2 = ToggleMessage + 35;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return inputTransferenceValueRepository_Factory;
        }
        throw null;
    }
}

package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.interactor;

import br.com.xpinc.finance.remoteconfig.transfer.IDuplicityFeatureToggle;
import br.com.xpinc.finance.transference.commons.pattern.command.IDigitalAccountOperationTypeValidationCommand;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern.IUsingXPAccountTransferenceBuilder;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.data.repository.IInputTransferenceValueStepRepository;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.BusinessDayValidation;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.InputValue;
import br.com.xpinc.financecomponenents.patterns.IDateHelper;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.AccountBalance;
import dagger.internal.Factory;
import java.util.Date;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InputTransferenceValueInteractor_Factory implements Factory<InputTransferenceValueInteractor> {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<IMapper<AccountBalance, InputValue>> ColorUtils;
    private final Provider<IInputTransferenceValueStepRepository> ColorUtilsCompanion;
    private final Provider<IDigitalAccountOperationTypeValidationCommand> FlutterError;
    private final Provider<IMapper<Date, BusinessDayValidation>> IsEnabledMessage;
    private final Provider<IDateHelper> IsEnabledMessageCompanion;
    private final Provider<IDuplicityFeatureToggle> ToggleMessage;
    private final Provider<IUsingXPAccountTransferenceBuilder> ToggleMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private InputTransferenceValueInteractor_Factory(Provider<IInputTransferenceValueStepRepository> provider, Provider<IDuplicityFeatureToggle> provider2, Provider<IMapper<Date, BusinessDayValidation>> provider3, Provider<IMapper<AccountBalance, InputValue>> provider4, Provider<IDateHelper> provider5, Provider<IUsingXPAccountTransferenceBuilder> provider6, Provider<IDigitalAccountOperationTypeValidationCommand> provider7) {
        this.ColorUtilsCompanion = provider;
        this.ToggleMessage = provider2;
        this.IsEnabledMessage = provider3;
        this.ColorUtils = provider4;
        this.IsEnabledMessageCompanion = provider5;
        this.ToggleMessageCompanion = provider6;
        this.FlutterError = provider7;
    }

    private InputTransferenceValueInteractor IsEnabledMessageCompanion() {
        int i = 2 % 2;
        InputTransferenceValueInteractor inputTransferenceValueInteractor = new InputTransferenceValueInteractor(this.ColorUtilsCompanion.get(), this.ToggleMessage.get(), this.IsEnabledMessage.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.ToggleMessageCompanion.get(), this.FlutterError.get());
        int i2 = Messages_gKt + 103;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return inputTransferenceValueInteractor;
        }
        throw null;
    }

    public static InputTransferenceValueInteractor_Factory IsEnabledMessageCompanion(Provider<IInputTransferenceValueStepRepository> provider, Provider<IDuplicityFeatureToggle> provider2, Provider<IMapper<Date, BusinessDayValidation>> provider3, Provider<IMapper<AccountBalance, InputValue>> provider4, Provider<IDateHelper> provider5, Provider<IUsingXPAccountTransferenceBuilder> provider6, Provider<IDigitalAccountOperationTypeValidationCommand> provider7) {
        int i = 2 % 2;
        InputTransferenceValueInteractor_Factory inputTransferenceValueInteractor_Factory = new InputTransferenceValueInteractor_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
        int i2 = WakelockPlusApi + 35;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return inputTransferenceValueInteractor_Factory;
        }
        throw null;
    }
}

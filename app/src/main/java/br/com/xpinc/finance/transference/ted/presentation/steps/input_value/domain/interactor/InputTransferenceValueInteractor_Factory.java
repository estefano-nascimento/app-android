package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor;

import br.com.xpinc.finance.appconfig.firebase.overdraft.IOverdraftFeatureToggle;
import br.com.xpinc.finance.remoteconfig.transfer.IDuplicityFeatureToggle;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.transference.commons.pattern.command.IDigitalAccountOperationTypeValidationCommand;
import br.com.xpinc.finance.transference.service.model.DigitalAccountLimitResponse;
import br.com.xpinc.finance.transference.service.model.DigitalAccountTransferenceContextResponse;
import br.com.xpinc.finance.transference.service.model.DigitalAccountValidationDateResponse;
import br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.data.IInputTransferenceValueRepository;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.BusinessDayValidation;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.CheckLimit;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.InputValue;
import br.com.xpinc.financecomponenents.patterns.IDateHelper;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.mobile.commons.session.balanceprovider.IBalanceProvider;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.AccountBalance;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import dagger.internal.Factory;
import io.reactivex.functions.BiFunction;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InputTransferenceValueInteractor_Factory implements Factory<InputTransferenceValueInteractor> {
    private static int ArtificialStackFrames = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Provider<IBalanceProvider> ColorUtils;
    private final Provider<BiFunction<AccountBalance, XPDigitalAccountBody<DigitalAccountTransferenceContextResponse>, InputValue>> ColorUtilsCompanion;
    private final Provider<IDateHelper> FlutterError;
    private final Provider<IMapper<XPDigitalAccountBody<DigitalAccountValidationDateResponse>, BusinessDayValidation>> IsEnabledMessage;
    private final Provider<Boolean> IsEnabledMessageCompanion;
    private final Provider<IOverdraftFeatureToggle> Messages_gKt;
    private final Provider<IDigitalAccountOperationTypeValidationCommand> ToggleMessage;
    private final Provider<IInputTransferenceValueRepository> ToggleMessageCompanion;
    private final Provider<IMapper<DigitalAccountLimitResponse, CheckLimit>> WakelockPlusApi;
    private final Provider<IDuplicityFeatureToggle> WakelockPlusApiCompanion;
    private final Provider<UserSessionManager> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Provider<ITransferenceUsingAgencyAndAccountBuilder> WakelockPlusApiCompanioncodec2;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        InputTransferenceValueInteractor inputTransferenceValueInteractorColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 59;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            inputTransferenceValueInteractorColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = 94 / 0;
        } else {
            inputTransferenceValueInteractorColorUtilsCompanion = ColorUtilsCompanion();
        }
        int i4 = ArtificialStackFrames + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return inputTransferenceValueInteractorColorUtilsCompanion;
        }
        throw null;
    }

    private InputTransferenceValueInteractor_Factory(Provider<IInputTransferenceValueRepository> provider, Provider<IMapper<XPDigitalAccountBody<DigitalAccountValidationDateResponse>, BusinessDayValidation>> provider2, Provider<IMapper<DigitalAccountLimitResponse, CheckLimit>> provider3, Provider<BiFunction<AccountBalance, XPDigitalAccountBody<DigitalAccountTransferenceContextResponse>, InputValue>> provider4, Provider<IBalanceProvider> provider5, Provider<IDateHelper> provider6, Provider<IDuplicityFeatureToggle> provider7, Provider<ITransferenceUsingAgencyAndAccountBuilder> provider8, Provider<IDigitalAccountOperationTypeValidationCommand> provider9, Provider<IOverdraftFeatureToggle> provider10, Provider<Boolean> provider11, Provider<UserSessionManager> provider12) {
        this.ToggleMessageCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.WakelockPlusApi = provider3;
        this.ColorUtilsCompanion = provider4;
        this.ColorUtils = provider5;
        this.FlutterError = provider6;
        this.WakelockPlusApiCompanion = provider7;
        this.WakelockPlusApiCompanioncodec2 = provider8;
        this.ToggleMessage = provider9;
        this.Messages_gKt = provider10;
        this.IsEnabledMessageCompanion = provider11;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = provider12;
    }

    private InputTransferenceValueInteractor ColorUtilsCompanion() {
        int i = 2 % 2;
        InputTransferenceValueInteractor inputTransferenceValueInteractor = new InputTransferenceValueInteractor(this.ToggleMessageCompanion.get(), this.IsEnabledMessage.get(), this.WakelockPlusApi.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.FlutterError.get(), this.WakelockPlusApiCompanion.get(), this.WakelockPlusApiCompanioncodec2.get(), this.ToggleMessage.get(), this.Messages_gKt.get(), this.IsEnabledMessageCompanion.get().booleanValue(), this.WakelockPlusApiCompanionExternalSyntheticLambda0.get());
        int i2 = ArtificialStackFrames + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        return inputTransferenceValueInteractor;
    }

    public static InputTransferenceValueInteractor_Factory ColorUtils(Provider<IInputTransferenceValueRepository> provider, Provider<IMapper<XPDigitalAccountBody<DigitalAccountValidationDateResponse>, BusinessDayValidation>> provider2, Provider<IMapper<DigitalAccountLimitResponse, CheckLimit>> provider3, Provider<BiFunction<AccountBalance, XPDigitalAccountBody<DigitalAccountTransferenceContextResponse>, InputValue>> provider4, Provider<IBalanceProvider> provider5, Provider<IDateHelper> provider6, Provider<IDuplicityFeatureToggle> provider7, Provider<ITransferenceUsingAgencyAndAccountBuilder> provider8, Provider<IDigitalAccountOperationTypeValidationCommand> provider9, Provider<IOverdraftFeatureToggle> provider10, Provider<Boolean> provider11, Provider<UserSessionManager> provider12) {
        int i = 2 % 2;
        InputTransferenceValueInteractor_Factory inputTransferenceValueInteractor_Factory = new InputTransferenceValueInteractor_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12);
        int i2 = ArtificialStackFrames + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 86 / 0;
        }
        return inputTransferenceValueInteractor_Factory;
    }
}

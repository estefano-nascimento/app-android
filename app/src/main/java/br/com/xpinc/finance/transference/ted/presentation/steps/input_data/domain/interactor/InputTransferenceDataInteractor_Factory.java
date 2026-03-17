package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.interactor;

import br.com.xpinc.finance.appconfig.firebase.transference.new_experience.ISummaryTEDScreenInFlutterFeatureToggle;
import br.com.xpinc.finance.transference.ted.data.repository.ITransferenceUsingAgencyAndAccountRepository;
import br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.data.repository.IInputTransferenceDataRepository;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.AccountType;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.InputBeneficiaryDataForm;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.pattern.ITransferenceFormValidationStrategy;
import dagger.internal.Factory;
import io.reactivex.functions.BiFunction;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InputTransferenceDataInteractor_Factory implements Factory<InputTransferenceDataInteractor> {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    private final Provider<BiFunction<List<AccountType>, Boolean, InputBeneficiaryDataForm>> ColorUtils;
    private final Provider<IInputTransferenceDataRepository> ColorUtilsCompanion;
    private final Provider<ITransferenceUsingAgencyAndAccountRepository> FlutterError;
    private final Provider<ISummaryTEDScreenInFlutterFeatureToggle> IsEnabledMessage;
    private final Provider<Boolean> IsEnabledMessageCompanion;
    private final Provider<ITransferenceFormValidationStrategy> Messages_gKt;
    private final Provider<ITransferenceUsingAgencyAndAccountBuilder> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        InputTransferenceDataInteractor inputTransferenceDataInteractorColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            inputTransferenceDataInteractorColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = 55 / 0;
        } else {
            inputTransferenceDataInteractorColorUtilsCompanion = ColorUtilsCompanion();
        }
        int i4 = ToggleMessageCompanion + 83;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return inputTransferenceDataInteractorColorUtilsCompanion;
    }

    private InputTransferenceDataInteractor_Factory(Provider<IInputTransferenceDataRepository> provider, Provider<ITransferenceUsingAgencyAndAccountRepository> provider2, Provider<BiFunction<List<AccountType>, Boolean, InputBeneficiaryDataForm>> provider3, Provider<ITransferenceUsingAgencyAndAccountBuilder> provider4, Provider<Boolean> provider5, Provider<ITransferenceFormValidationStrategy> provider6, Provider<ISummaryTEDScreenInFlutterFeatureToggle> provider7) {
        this.ColorUtilsCompanion = provider;
        this.FlutterError = provider2;
        this.ColorUtils = provider3;
        this.WakelockPlusApi = provider4;
        this.IsEnabledMessageCompanion = provider5;
        this.Messages_gKt = provider6;
        this.IsEnabledMessage = provider7;
    }

    private InputTransferenceDataInteractor ColorUtilsCompanion() {
        int i = 2 % 2;
        InputTransferenceDataInteractor inputTransferenceDataInteractor = new InputTransferenceDataInteractor(this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.ColorUtils.get(), this.WakelockPlusApi.get(), this.IsEnabledMessageCompanion.get().booleanValue(), this.Messages_gKt.get(), this.IsEnabledMessage.get());
        int i2 = ToggleMessageCompanion + 15;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return inputTransferenceDataInteractor;
    }

    public static InputTransferenceDataInteractor_Factory ColorUtilsCompanion(Provider<IInputTransferenceDataRepository> provider, Provider<ITransferenceUsingAgencyAndAccountRepository> provider2, Provider<BiFunction<List<AccountType>, Boolean, InputBeneficiaryDataForm>> provider3, Provider<ITransferenceUsingAgencyAndAccountBuilder> provider4, Provider<Boolean> provider5, Provider<ITransferenceFormValidationStrategy> provider6, Provider<ISummaryTEDScreenInFlutterFeatureToggle> provider7) {
        int i = 2 % 2;
        InputTransferenceDataInteractor_Factory inputTransferenceDataInteractor_Factory = new InputTransferenceDataInteractor_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
        int i2 = ToggleMessageCompanion + 49;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return inputTransferenceDataInteractor_Factory;
    }
}

package br.com.xpinc.finance.activation.termsandcondition.domain;

import br.com.xpinc.finance.activation.termsandcondition.domain.usecase.IActivateDigitalAccountV1UseCase;
import br.com.xpinc.finance.activation.termsandcondition.domain.usecase.IActivateDigitalAccountV2UseCase;
import br.com.xpinc.finance.activation.termsandcondition.domain.usecase.IDigitalActivationTermsAndConditionsUseCase;
import br.com.xpinc.financecomponenents.otp.IRxOtpStopWatch;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountTermsAndConditionsInteractor_Factory implements Factory<DigitalAccountTermsAndConditionsInteractor> {
    private static int ColorUtils = 0;
    private static int ToggleMessage = 1;
    private final Provider<IActivateDigitalAccountV2UseCase> ColorUtilsCompanion;
    private final Provider<IRxOtpStopWatch> FlutterError;
    private final Provider<IActivateDigitalAccountV1UseCase> IsEnabledMessage;
    private final Provider<IDigitalActivationTermsAndConditionsUseCase> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountTermsAndConditionsInteractor digitalAccountTermsAndConditionsInteractorFlutterError = FlutterError();
        int i4 = ToggleMessage + 7;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountTermsAndConditionsInteractorFlutterError;
    }

    private DigitalAccountTermsAndConditionsInteractor_Factory(Provider<IActivateDigitalAccountV1UseCase> provider, Provider<IActivateDigitalAccountV2UseCase> provider2, Provider<IDigitalActivationTermsAndConditionsUseCase> provider3, Provider<IRxOtpStopWatch> provider4) {
        this.IsEnabledMessage = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.FlutterError = provider4;
    }

    private DigitalAccountTermsAndConditionsInteractor FlutterError() {
        int i = 2 % 2;
        DigitalAccountTermsAndConditionsInteractor digitalAccountTermsAndConditionsInteractor = new DigitalAccountTermsAndConditionsInteractor(this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i2 = ColorUtils + 13;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return digitalAccountTermsAndConditionsInteractor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static DigitalAccountTermsAndConditionsInteractor_Factory ColorUtils(Provider<IActivateDigitalAccountV1UseCase> provider, Provider<IActivateDigitalAccountV2UseCase> provider2, Provider<IDigitalActivationTermsAndConditionsUseCase> provider3, Provider<IRxOtpStopWatch> provider4) {
        int i = 2 % 2;
        DigitalAccountTermsAndConditionsInteractor_Factory digitalAccountTermsAndConditionsInteractor_Factory = new DigitalAccountTermsAndConditionsInteractor_Factory(provider, provider2, provider3, provider4);
        int i2 = ColorUtils + 101;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 99 / 0;
        }
        return digitalAccountTermsAndConditionsInteractor_Factory;
    }
}

package br.com.xpinc.finance.activation.termsandcondition.domain.usecase;

import br.com.xpinc.finance.activation.termsandcondition.data.repository.IDigitalAccountActivationRepository;
import br.com.xpinc.financecomponenents.otp.OtpProvider;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivateDigitalAccountV1UseCase_Factory implements Factory<ActivateDigitalAccountV1UseCase> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<IDigitalAccountActivationRepository> ColorUtils;
    private final Provider<OtpProvider> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FlutterError();
            obj.hashCode();
            throw null;
        }
        ActivateDigitalAccountV1UseCase activateDigitalAccountV1UseCaseFlutterError = FlutterError();
        int i3 = IsEnabledMessage + 107;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return activateDigitalAccountV1UseCaseFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    private ActivateDigitalAccountV1UseCase_Factory(Provider<IDigitalAccountActivationRepository> provider, Provider<OtpProvider> provider2) {
        this.ColorUtils = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private ActivateDigitalAccountV1UseCase FlutterError() {
        int i = 2 % 2;
        ActivateDigitalAccountV1UseCase activateDigitalAccountV1UseCase = new ActivateDigitalAccountV1UseCase(this.ColorUtils.get(), this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return activateDigitalAccountV1UseCase;
    }

    public static ActivateDigitalAccountV1UseCase_Factory ColorUtils(Provider<IDigitalAccountActivationRepository> provider, Provider<OtpProvider> provider2) {
        int i = 2 % 2;
        ActivateDigitalAccountV1UseCase_Factory activateDigitalAccountV1UseCase_Factory = new ActivateDigitalAccountV1UseCase_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return activateDigitalAccountV1UseCase_Factory;
    }
}

package br.com.xpinc.finance.activation.termsandcondition.domain.usecase;

import br.com.xpinc.finance.activation.advertisement.domain.boundaries.IDigitalAccountActivationAntiFraudRepository;
import br.com.xpinc.finance.activation.termsandcondition.data.repository.IDigitalAccountActivationRepository;
import br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.IDigitalAccountFeatureToggle;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivateDigitalAccountV2UseCase_Factory implements Factory<ActivateDigitalAccountV2UseCase> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<IDigitalAccountActivationAntiFraudRepository> ColorUtilsCompanion;
    private final Provider<IDigitalAccountFeatureToggle> FlutterError;
    private final Provider<IDigitalAccountActivationRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            throw null;
        }
        ActivateDigitalAccountV2UseCase activateDigitalAccountV2UseCaseIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtils + 121;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return activateDigitalAccountV2UseCaseIsEnabledMessage;
        }
        throw null;
    }

    private ActivateDigitalAccountV2UseCase_Factory(Provider<IDigitalAccountActivationRepository> provider, Provider<IDigitalAccountActivationAntiFraudRepository> provider2, Provider<IDigitalAccountFeatureToggle> provider3) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtilsCompanion = provider2;
        this.FlutterError = provider3;
    }

    private ActivateDigitalAccountV2UseCase IsEnabledMessage() {
        int i = 2 % 2;
        ActivateDigitalAccountV2UseCase activateDigitalAccountV2UseCase = new ActivateDigitalAccountV2UseCase(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = ColorUtils + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return activateDigitalAccountV2UseCase;
    }

    public static ActivateDigitalAccountV2UseCase_Factory ColorUtilsCompanion(Provider<IDigitalAccountActivationRepository> provider, Provider<IDigitalAccountActivationAntiFraudRepository> provider2, Provider<IDigitalAccountFeatureToggle> provider3) {
        int i = 2 % 2;
        ActivateDigitalAccountV2UseCase_Factory activateDigitalAccountV2UseCase_Factory = new ActivateDigitalAccountV2UseCase_Factory(provider, provider2, provider3);
        int i2 = ColorUtils + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return activateDigitalAccountV2UseCase_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

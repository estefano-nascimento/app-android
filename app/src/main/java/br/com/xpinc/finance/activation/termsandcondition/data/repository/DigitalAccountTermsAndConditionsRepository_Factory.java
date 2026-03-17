package br.com.xpinc.finance.activation.termsandcondition.data.repository;

import br.com.xpinc.finance.activation.service.IActivationRequestHandler;
import br.com.xpinc.mobile.commons.firestore.IFirestore;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountTermsAndConditionsRepository_Factory implements Factory<DigitalAccountTermsAndConditionsRepository> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<IActivationRequestHandler> FlutterError;
    private final Provider<IFirestore> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountTermsAndConditionsRepository digitalAccountTermsAndConditionsRepositoryColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 99;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountTermsAndConditionsRepositoryColorUtilsCompanion;
    }

    private DigitalAccountTermsAndConditionsRepository_Factory(Provider<IFirestore> provider, Provider<IActivationRequestHandler> provider2) {
        this.IsEnabledMessage = provider;
        this.FlutterError = provider2;
    }

    private DigitalAccountTermsAndConditionsRepository ColorUtilsCompanion() {
        int i = 2 % 2;
        DigitalAccountTermsAndConditionsRepository digitalAccountTermsAndConditionsRepository = new DigitalAccountTermsAndConditionsRepository(this.IsEnabledMessage.get(), this.FlutterError.get());
        int i2 = ColorUtils + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountTermsAndConditionsRepository;
    }

    public static DigitalAccountTermsAndConditionsRepository_Factory IsEnabledMessage(Provider<IFirestore> provider, Provider<IActivationRequestHandler> provider2) {
        int i = 2 % 2;
        DigitalAccountTermsAndConditionsRepository_Factory digitalAccountTermsAndConditionsRepository_Factory = new DigitalAccountTermsAndConditionsRepository_Factory(provider, provider2);
        int i2 = ColorUtils + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountTermsAndConditionsRepository_Factory;
    }
}

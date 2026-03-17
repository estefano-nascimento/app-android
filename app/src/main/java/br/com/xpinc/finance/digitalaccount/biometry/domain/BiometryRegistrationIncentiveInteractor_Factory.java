package br.com.xpinc.finance.digitalaccount.biometry.domain;

import br.com.xpinc.finance.digitalaccount.biometry.data.IBiometryRegistrationIncentiveRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BiometryRegistrationIncentiveInteractor_Factory implements Factory<BiometryRegistrationIncentiveInteractor> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<IBiometryRegistrationIncentiveRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BiometryRegistrationIncentiveInteractor biometryRegistrationIncentiveInteractorColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 2 / 0;
        }
        return biometryRegistrationIncentiveInteractorColorUtils;
    }

    private BiometryRegistrationIncentiveInteractor_Factory(Provider<IBiometryRegistrationIncentiveRepository> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private BiometryRegistrationIncentiveInteractor ColorUtils() {
        int i = 2 % 2;
        BiometryRegistrationIncentiveInteractor biometryRegistrationIncentiveInteractor = new BiometryRegistrationIncentiveInteractor(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return biometryRegistrationIncentiveInteractor;
    }

    public static BiometryRegistrationIncentiveInteractor_Factory ColorUtilsCompanion(Provider<IBiometryRegistrationIncentiveRepository> provider) {
        int i = 2 % 2;
        BiometryRegistrationIncentiveInteractor_Factory biometryRegistrationIncentiveInteractor_Factory = new BiometryRegistrationIncentiveInteractor_Factory(provider);
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return biometryRegistrationIncentiveInteractor_Factory;
        }
        throw null;
    }
}

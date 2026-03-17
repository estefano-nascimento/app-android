package br.com.xpinc.finance.digitalaccount.biometry.data;

import br.com.xpinc.finance.digitalaccount.biometry.service.IBiometryRegistrationRequestHandler;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BiometryRegistrationIncentiveRepository_Factory implements Factory<BiometryRegistrationIncentiveRepository> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<IBiometryRegistrationRequestHandler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BiometryRegistrationIncentiveRepository biometryRegistrationIncentiveRepositoryIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 11;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return biometryRegistrationIncentiveRepositoryIsEnabledMessage;
    }

    private BiometryRegistrationIncentiveRepository_Factory(Provider<IBiometryRegistrationRequestHandler> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private BiometryRegistrationIncentiveRepository IsEnabledMessage() {
        int i = 2 % 2;
        BiometryRegistrationIncentiveRepository biometryRegistrationIncentiveRepository = new BiometryRegistrationIncentiveRepository(this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return biometryRegistrationIncentiveRepository;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static BiometryRegistrationIncentiveRepository_Factory FlutterError(Provider<IBiometryRegistrationRequestHandler> provider) {
        int i = 2 % 2;
        BiometryRegistrationIncentiveRepository_Factory biometryRegistrationIncentiveRepository_Factory = new BiometryRegistrationIncentiveRepository_Factory(provider);
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return biometryRegistrationIncentiveRepository_Factory;
    }
}

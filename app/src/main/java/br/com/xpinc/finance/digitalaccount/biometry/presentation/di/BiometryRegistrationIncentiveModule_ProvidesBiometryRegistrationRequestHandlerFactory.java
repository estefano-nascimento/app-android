package br.com.xpinc.finance.digitalaccount.biometry.presentation.di;

import br.com.xpinc.finance.digitalaccount.biometry.service.IBiometryRegistrationRequestHandler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class BiometryRegistrationIncentiveModule_ProvidesBiometryRegistrationRequestHandlerFactory implements Factory<IBiometryRegistrationRequestHandler> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            throw null;
        }
        IBiometryRegistrationRequestHandler iBiometryRegistrationRequestHandlerColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = FlutterError + 123;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 44 / 0;
        }
        return iBiometryRegistrationRequestHandlerColorUtilsCompanion;
    }

    private BiometryRegistrationIncentiveModule_ProvidesBiometryRegistrationRequestHandlerFactory(Provider<Retrofit> provider) {
        this.IsEnabledMessage = provider;
    }

    private IBiometryRegistrationRequestHandler ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IBiometryRegistrationRequestHandler iBiometryRegistrationRequestHandlerFlutterError = FlutterError(this.IsEnabledMessage.get());
        int i4 = IsEnabledMessageCompanion + 123;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return iBiometryRegistrationRequestHandlerFlutterError;
        }
        throw null;
    }

    public static BiometryRegistrationIncentiveModule_ProvidesBiometryRegistrationRequestHandlerFactory ColorUtilsCompanion(Provider<Retrofit> provider) {
        int i = 2 % 2;
        BiometryRegistrationIncentiveModule_ProvidesBiometryRegistrationRequestHandlerFactory biometryRegistrationIncentiveModule_ProvidesBiometryRegistrationRequestHandlerFactory = new BiometryRegistrationIncentiveModule_ProvidesBiometryRegistrationRequestHandlerFactory(provider);
        int i2 = FlutterError + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return biometryRegistrationIncentiveModule_ProvidesBiometryRegistrationRequestHandlerFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static IBiometryRegistrationRequestHandler FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(BiometryRegistrationIncentiveModule.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        IBiometryRegistrationRequestHandler iBiometryRegistrationRequestHandler = (IBiometryRegistrationRequestHandler) objIsEnabledMessage;
        int i4 = FlutterError + 37;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iBiometryRegistrationRequestHandler;
        }
        obj.hashCode();
        throw null;
    }
}

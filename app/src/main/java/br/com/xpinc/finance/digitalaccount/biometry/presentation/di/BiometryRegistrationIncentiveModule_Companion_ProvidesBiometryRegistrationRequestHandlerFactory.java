package br.com.xpinc.finance.digitalaccount.biometry.presentation.di;

import br.com.xpinc.finance.digitalaccount.biometry.presentation.di.BiometryRegistrationIncentiveModule;
import br.com.xpinc.finance.digitalaccount.biometry.service.IBiometryRegistrationRequestHandler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class BiometryRegistrationIncentiveModule_Companion_ProvidesBiometryRegistrationRequestHandlerFactory implements Factory<IBiometryRegistrationRequestHandler> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final BiometryRegistrationIncentiveModule.Companion ColorUtils;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IBiometryRegistrationRequestHandler iBiometryRegistrationRequestHandlerColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iBiometryRegistrationRequestHandlerColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private IBiometryRegistrationRequestHandler ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IBiometryRegistrationRequestHandler iBiometryRegistrationRequestHandlerIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtils, this.IsEnabledMessage.get());
        int i4 = IsEnabledMessageCompanion + 47;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iBiometryRegistrationRequestHandlerIsEnabledMessageCompanion;
    }

    private static IBiometryRegistrationRequestHandler IsEnabledMessageCompanion(BiometryRegistrationIncentiveModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IBiometryRegistrationRequestHandler iBiometryRegistrationRequestHandler = (IBiometryRegistrationRequestHandler) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 121;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iBiometryRegistrationRequestHandler;
        }
        throw null;
    }
}

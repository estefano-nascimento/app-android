package br.com.xpinc.finance.digitalaccount.biometry.service;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class BiometryRegistrationRequestHandler_Factory implements Factory<BiometryRegistrationRequestHandler> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<BiometryRegistrationService> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        BiometryRegistrationRequestHandler biometryRegistrationRequestHandlerColorUtils = ColorUtils();
        int i3 = ColorUtils + 119;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return biometryRegistrationRequestHandlerColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private BiometryRegistrationRequestHandler ColorUtils() {
        int i = 2 % 2;
        BiometryRegistrationRequestHandler biometryRegistrationRequestHandler = new BiometryRegistrationRequestHandler(this.ColorUtilsCompanion.get());
        int i2 = ColorUtils + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return biometryRegistrationRequestHandler;
    }
}

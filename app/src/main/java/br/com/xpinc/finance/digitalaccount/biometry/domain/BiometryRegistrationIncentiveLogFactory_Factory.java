package br.com.xpinc.finance.digitalaccount.biometry.domain;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class BiometryRegistrationIncentiveLogFactory_Factory implements Factory<BiometryRegistrationIncentiveLogFactory> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static final BiometryRegistrationIncentiveLogFactory_Factory IsEnabledMessageCompanion = new BiometryRegistrationIncentiveLogFactory_Factory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        BiometryRegistrationIncentiveLogFactory biometryRegistrationIncentiveLogFactoryIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 73;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return biometryRegistrationIncentiveLogFactoryIsEnabledMessage;
    }

    static {
        int i = IsEnabledMessage + 31;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    private static BiometryRegistrationIncentiveLogFactory IsEnabledMessage() {
        int i = 2 % 2;
        BiometryRegistrationIncentiveLogFactory biometryRegistrationIncentiveLogFactory = new BiometryRegistrationIncentiveLogFactory();
        int i2 = ColorUtilsCompanion + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return biometryRegistrationIncentiveLogFactory;
    }

    public static BiometryRegistrationIncentiveLogFactory_Factory ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        BiometryRegistrationIncentiveLogFactory_Factory biometryRegistrationIncentiveLogFactory_Factory = IsEnabledMessageCompanion;
        int i4 = i3 + 99;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return biometryRegistrationIncentiveLogFactory_Factory;
        }
        throw null;
    }
}

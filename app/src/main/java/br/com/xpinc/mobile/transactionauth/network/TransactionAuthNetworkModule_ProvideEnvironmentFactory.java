package br.com.xpinc.mobile.transactionauth.network;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.transactionauth.network.enviroment.BiometricEnviroment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class TransactionAuthNetworkModule_ProvideEnvironmentFactory implements Factory<BiometricEnviroment> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final TransactionAuthNetworkModule ColorUtilsCompanion;
    private final Provider<SelectedEnvironment> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BiometricEnviroment biometricEnviromentColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return biometricEnviromentColorUtilsCompanion;
    }

    private BiometricEnviroment ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BiometricEnviroment biometricEnviromentFlutterError = FlutterError(this.ColorUtilsCompanion, this.FlutterError.get());
        int i4 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return biometricEnviromentFlutterError;
    }

    private static BiometricEnviroment FlutterError(TransactionAuthNetworkModule transactionAuthNetworkModule, SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BiometricEnviroment biometricEnviroment = (BiometricEnviroment) Preconditions.IsEnabledMessage(transactionAuthNetworkModule.IsEnabledMessageCompanion(selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return biometricEnviroment;
    }
}

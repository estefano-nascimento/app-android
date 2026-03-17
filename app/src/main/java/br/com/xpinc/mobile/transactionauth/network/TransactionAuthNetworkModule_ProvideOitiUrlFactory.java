package br.com.xpinc.mobile.transactionauth.network;

import br.com.xpinc.mobile.transactionauth.network.enviroment.BiometricEnviroment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class TransactionAuthNetworkModule_ProvideOitiUrlFactory implements Factory<String> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final TransactionAuthNetworkModule ColorUtilsCompanion;
    private final Provider<BiometricEnviroment> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 35;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 20 / 0;
        }
        return strIsEnabledMessageCompanion;
    }

    private String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(this.ColorUtilsCompanion, this.IsEnabledMessage.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String strFlutterError = FlutterError(this.ColorUtilsCompanion, this.IsEnabledMessage.get());
        int i3 = ColorUtils + 81;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return strFlutterError;
    }

    private static String FlutterError(TransactionAuthNetworkModule transactionAuthNetworkModule, BiometricEnviroment biometricEnviroment) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(transactionAuthNetworkModule.IsEnabledMessage(biometricEnviroment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 67;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}

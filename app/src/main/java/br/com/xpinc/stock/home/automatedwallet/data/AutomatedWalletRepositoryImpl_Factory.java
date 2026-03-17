package br.com.xpinc.stock.home.automatedwallet.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AutomatedWalletRepositoryImpl_Factory implements Factory<AutomatedWalletRepositoryImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<AutomatedWalletService> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        AutomatedWalletRepositoryImpl automatedWalletRepositoryImplFlutterError = FlutterError();
        int i3 = FlutterError + 47;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return automatedWalletRepositoryImplFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    private AutomatedWalletRepositoryImpl_Factory(Provider<AutomatedWalletService> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private AutomatedWalletRepositoryImpl FlutterError() {
        int i = 2 % 2;
        AutomatedWalletRepositoryImpl automatedWalletRepositoryImpl = new AutomatedWalletRepositoryImpl(this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 45 / 0;
        }
        return automatedWalletRepositoryImpl;
    }

    public static AutomatedWalletRepositoryImpl_Factory IsEnabledMessage(Provider<AutomatedWalletService> provider) {
        int i = 2 % 2;
        AutomatedWalletRepositoryImpl_Factory automatedWalletRepositoryImpl_Factory = new AutomatedWalletRepositoryImpl_Factory(provider);
        int i2 = FlutterError + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return automatedWalletRepositoryImpl_Factory;
    }
}

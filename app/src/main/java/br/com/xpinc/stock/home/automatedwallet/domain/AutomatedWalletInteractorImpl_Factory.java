package br.com.xpinc.stock.home.automatedwallet.domain;

import br.com.xpinc.stock.home.automatedwallet.data.AutomatedWalletRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AutomatedWalletInteractorImpl_Factory implements Factory<AutomatedWalletInteractorImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<AutomatedWalletRepository> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AutomatedWalletInteractorImpl automatedWalletInteractorImplFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 25;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return automatedWalletInteractorImplFlutterError;
    }

    private AutomatedWalletInteractorImpl_Factory(Provider<AutomatedWalletRepository> provider) {
        this.IsEnabledMessage = provider;
    }

    private AutomatedWalletInteractorImpl FlutterError() {
        int i = 2 % 2;
        AutomatedWalletInteractorImpl automatedWalletInteractorImpl = new AutomatedWalletInteractorImpl(this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return automatedWalletInteractorImpl;
    }

    public static AutomatedWalletInteractorImpl_Factory IsEnabledMessage(Provider<AutomatedWalletRepository> provider) {
        int i = 2 % 2;
        AutomatedWalletInteractorImpl_Factory automatedWalletInteractorImpl_Factory = new AutomatedWalletInteractorImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 37;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return automatedWalletInteractorImpl_Factory;
        }
        throw null;
    }
}

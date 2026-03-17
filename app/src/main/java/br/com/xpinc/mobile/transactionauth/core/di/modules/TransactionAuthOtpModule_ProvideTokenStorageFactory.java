package br.com.xpinc.mobile.transactionauth.core.di.modules;

import br.com.xpinc.login.tokenlegacy.storage.di.LocalStorageInjector;
import br.com.xpinc.login.tokenlegacy.storage.domain.XpTokenStorageInteractor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class TransactionAuthOtpModule_ProvideTokenStorageFactory implements Factory<XpTokenStorageInteractor> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final TransactionAuthOtpModule IsEnabledMessage;
    private final Provider<LocalStorageInjector> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        XpTokenStorageInteractor xpTokenStorageInteractorFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 51;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 65 / 0;
        }
        return xpTokenStorageInteractorFlutterError;
    }

    private XpTokenStorageInteractor FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
        }
        int i3 = 18 / 0;
        return FlutterError(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
    }

    private static XpTokenStorageInteractor FlutterError(TransactionAuthOtpModule transactionAuthOtpModule, LocalStorageInjector localStorageInjector) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        XpTokenStorageInteractor xpTokenStorageInteractor = (XpTokenStorageInteractor) Preconditions.IsEnabledMessage(transactionAuthOtpModule.ColorUtilsCompanion(localStorageInjector), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return xpTokenStorageInteractor;
        }
        throw null;
    }
}

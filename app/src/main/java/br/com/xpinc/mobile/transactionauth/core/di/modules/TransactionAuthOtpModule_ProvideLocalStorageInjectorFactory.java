package br.com.xpinc.mobile.transactionauth.core.di.modules;

import br.com.xpinc.login.tokenlegacy.core.di.ProvideSharedPreferences;
import br.com.xpinc.login.tokenlegacy.storage.di.LocalStorageInjector;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class TransactionAuthOtpModule_ProvideLocalStorageInjectorFactory implements Factory<LocalStorageInjector> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final TransactionAuthOtpModule FlutterError;
    private final Provider<ProvideSharedPreferences> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        LocalStorageInjector localStorageInjectorIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 11;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return localStorageInjectorIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private LocalStorageInjector IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(this.FlutterError, this.IsEnabledMessage.get());
            throw null;
        }
        LocalStorageInjector localStorageInjectorIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError, this.IsEnabledMessage.get());
        int i3 = ColorUtils + 7;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 45 / 0;
        }
        return localStorageInjectorIsEnabledMessageCompanion;
    }

    private static LocalStorageInjector IsEnabledMessageCompanion(TransactionAuthOtpModule transactionAuthOtpModule, ProvideSharedPreferences provideSharedPreferences) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        LocalStorageInjector localStorageInjector = (LocalStorageInjector) Preconditions.IsEnabledMessage(transactionAuthOtpModule.ColorUtilsCompanion(provideSharedPreferences), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return localStorageInjector;
    }
}

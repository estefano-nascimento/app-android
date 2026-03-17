package br.com.xpinc.login.tokenlegacy.di;

import br.com.xpinc.login.tokenlegacy.core.di.ProvideSharedPreferences;
import br.com.xpinc.login.tokenlegacy.storage.di.LocalStorageInjector;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class OtpModule_ProvideLocalStorageInjectorFactory implements Factory<LocalStorageInjector> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final OtpModule ColorUtils;
    private final Provider<ProvideSharedPreferences> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LocalStorageInjector localStorageInjectorIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return localStorageInjectorIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private LocalStorageInjector IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        LocalStorageInjector localStorageInjectorColorUtils = ColorUtils(this.ColorUtils, this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return localStorageInjectorColorUtils;
    }

    private static LocalStorageInjector ColorUtils(OtpModule otpModule, ProvideSharedPreferences provideSharedPreferences) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LocalStorageInjector localStorageInjector = (LocalStorageInjector) Preconditions.IsEnabledMessage(otpModule.FlutterError(provideSharedPreferences), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return localStorageInjector;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

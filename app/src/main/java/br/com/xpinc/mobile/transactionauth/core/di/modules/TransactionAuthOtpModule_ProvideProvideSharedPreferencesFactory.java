package br.com.xpinc.mobile.transactionauth.core.di.modules;

import android.content.Context;
import br.com.xpinc.login.tokenlegacy.core.di.ProvideSharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class TransactionAuthOtpModule_ProvideProvideSharedPreferencesFactory implements Factory<ProvideSharedPreferences> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Context> FlutterError;
    private final TransactionAuthOtpModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ProvideSharedPreferences provideSharedPreferencesIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return provideSharedPreferencesIsEnabledMessageCompanion;
    }

    private ProvideSharedPreferences IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ProvideSharedPreferences provideSharedPreferencesIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.FlutterError.get());
        int i4 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return provideSharedPreferencesIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ProvideSharedPreferences IsEnabledMessageCompanion(TransactionAuthOtpModule transactionAuthOtpModule, Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ProvideSharedPreferences provideSharedPreferences = (ProvideSharedPreferences) Preconditions.IsEnabledMessage(transactionAuthOtpModule.FlutterError(context), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return provideSharedPreferences;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

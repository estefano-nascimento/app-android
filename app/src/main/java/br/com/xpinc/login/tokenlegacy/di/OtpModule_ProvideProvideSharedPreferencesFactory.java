package br.com.xpinc.login.tokenlegacy.di;

import android.content.Context;
import br.com.xpinc.login.tokenlegacy.core.di.ProvideSharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class OtpModule_ProvideProvideSharedPreferencesFactory implements Factory<ProvideSharedPreferences> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Context> FlutterError;
    private final OtpModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ProvideSharedPreferences provideSharedPreferencesColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return provideSharedPreferencesColorUtilsCompanion;
    }

    private ProvideSharedPreferences ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ProvideSharedPreferences provideSharedPreferencesColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.FlutterError.get());
        int i4 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return provideSharedPreferencesColorUtilsCompanion;
    }

    private static ProvideSharedPreferences ColorUtilsCompanion(OtpModule otpModule, Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ProvideSharedPreferences provideSharedPreferences = (ProvideSharedPreferences) Preconditions.IsEnabledMessage(otpModule.IsEnabledMessageCompanion(context), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 53;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return provideSharedPreferences;
    }
}

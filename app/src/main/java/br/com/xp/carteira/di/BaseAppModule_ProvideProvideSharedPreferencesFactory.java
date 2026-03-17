package br.com.xp.carteira.di;

import android.content.Context;
import br.com.xpinc.login.tokenlegacy.core.di.ProvideSharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class BaseAppModule_ProvideProvideSharedPreferencesFactory implements Factory<ProvideSharedPreferences> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<Context> ColorUtilsCompanion;
    private final BaseAppModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ProvideSharedPreferences provideSharedPreferencesColorUtils = ColorUtils();
        int i4 = FlutterError + 61;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return provideSharedPreferencesColorUtils;
        }
        throw null;
    }

    private ProvideSharedPreferences ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
            throw null;
        }
        ProvideSharedPreferences provideSharedPreferencesColorUtils = ColorUtils(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
        int i3 = FlutterError + 93;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return provideSharedPreferencesColorUtils;
    }

    private static ProvideSharedPreferences ColorUtils(BaseAppModule baseAppModule, Context context) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ProvideSharedPreferences provideSharedPreferences = (ProvideSharedPreferences) Preconditions.IsEnabledMessage(baseAppModule.ColorUtils(context), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 3;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 19 / 0;
        }
        return provideSharedPreferences;
    }
}

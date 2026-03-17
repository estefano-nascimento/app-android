package br.com.xpinc.mobile.commons.preference.di;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsPreferenceModule_ProvideSharedPrefsFactory implements Factory<SharedPreferences> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final CommonsPreferenceModule FlutterError;
    private final Provider<Context> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SharedPreferences sharedPreferencesColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 67;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return sharedPreferencesColorUtilsCompanion;
    }

    private CommonsPreferenceModule_ProvideSharedPrefsFactory(CommonsPreferenceModule commonsPreferenceModule, Provider<Context> provider) {
        this.FlutterError = commonsPreferenceModule;
        this.IsEnabledMessage = provider;
    }

    private SharedPreferences ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SharedPreferences sharedPreferencesIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError, this.IsEnabledMessage.get());
        int i4 = ColorUtils + 43;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 25 / 0;
        }
        return sharedPreferencesIsEnabledMessageCompanion;
    }

    public static CommonsPreferenceModule_ProvideSharedPrefsFactory FlutterError(CommonsPreferenceModule commonsPreferenceModule, Provider<Context> provider) {
        int i = 2 % 2;
        CommonsPreferenceModule_ProvideSharedPrefsFactory commonsPreferenceModule_ProvideSharedPrefsFactory = new CommonsPreferenceModule_ProvideSharedPrefsFactory(commonsPreferenceModule, provider);
        int i2 = ColorUtilsCompanion + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return commonsPreferenceModule_ProvideSharedPrefsFactory;
    }

    public static SharedPreferences IsEnabledMessageCompanion(CommonsPreferenceModule commonsPreferenceModule, Context context) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(commonsPreferenceModule.ColorUtils(context), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SharedPreferences sharedPreferences = (SharedPreferences) objIsEnabledMessage;
        int i4 = ColorUtils + 111;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return sharedPreferences;
    }
}

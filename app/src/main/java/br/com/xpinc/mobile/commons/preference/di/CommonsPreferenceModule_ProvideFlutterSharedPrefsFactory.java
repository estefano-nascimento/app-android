package br.com.xpinc.mobile.commons.preference.di;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsPreferenceModule_ProvideFlutterSharedPrefsFactory implements Factory<SharedPreferences> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final CommonsPreferenceModule FlutterError;
    private final Provider<Context> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private CommonsPreferenceModule_ProvideFlutterSharedPrefsFactory(CommonsPreferenceModule commonsPreferenceModule, Provider<Context> provider) {
        this.FlutterError = commonsPreferenceModule;
        this.IsEnabledMessage = provider;
    }

    private SharedPreferences IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SharedPreferences sharedPreferencesColorUtils = ColorUtils(this.FlutterError, this.IsEnabledMessage.get());
        int i4 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return sharedPreferencesColorUtils;
    }

    public static CommonsPreferenceModule_ProvideFlutterSharedPrefsFactory ColorUtilsCompanion(CommonsPreferenceModule commonsPreferenceModule, Provider<Context> provider) {
        int i = 2 % 2;
        CommonsPreferenceModule_ProvideFlutterSharedPrefsFactory commonsPreferenceModule_ProvideFlutterSharedPrefsFactory = new CommonsPreferenceModule_ProvideFlutterSharedPrefsFactory(commonsPreferenceModule, provider);
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return commonsPreferenceModule_ProvideFlutterSharedPrefsFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static SharedPreferences ColorUtils(CommonsPreferenceModule commonsPreferenceModule, Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SharedPreferences sharedPreferences = (SharedPreferences) Preconditions.IsEnabledMessage(commonsPreferenceModule.FlutterError(context), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 119;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return sharedPreferences;
    }
}

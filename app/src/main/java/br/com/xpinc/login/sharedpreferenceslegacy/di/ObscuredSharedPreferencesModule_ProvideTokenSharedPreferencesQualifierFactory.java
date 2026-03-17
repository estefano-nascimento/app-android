package br.com.xpinc.login.sharedpreferenceslegacy.di;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ObscuredSharedPreferencesModule_ProvideTokenSharedPreferencesQualifierFactory implements Factory<SharedPreferences> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<Context> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils();
            obj.hashCode();
            throw null;
        }
        SharedPreferences sharedPreferencesColorUtils = ColorUtils();
        int i3 = ColorUtilsCompanion + 105;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return sharedPreferencesColorUtils;
        }
        throw null;
    }

    private SharedPreferences ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SharedPreferences sharedPreferencesIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage.get());
        int i4 = FlutterError + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return sharedPreferencesIsEnabledMessage;
    }

    private static SharedPreferences IsEnabledMessage(Context context) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SharedPreferences sharedPreferences = (SharedPreferences) Preconditions.IsEnabledMessage(ObscuredSharedPreferencesModule.IsEnabledMessageCompanion(context), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 31;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return sharedPreferences;
    }
}

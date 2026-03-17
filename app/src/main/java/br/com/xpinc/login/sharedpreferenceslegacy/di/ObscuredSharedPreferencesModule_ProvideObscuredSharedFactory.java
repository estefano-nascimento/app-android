package br.com.xpinc.login.sharedpreferenceslegacy.di;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ObscuredSharedPreferencesModule_ProvideObscuredSharedFactory implements Factory<SharedPreferences> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<Context> ColorUtilsCompanion;
    private final ObscuredSharedPreferencesModule IsEnabledMessage;
    private final Provider<SharedPreferences> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SharedPreferences sharedPreferencesIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 77;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return sharedPreferencesIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SharedPreferences IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.IsEnabledMessage, this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        }
        int i3 = 62 / 0;
        return ColorUtilsCompanion(this.IsEnabledMessage, this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
    }

    private static SharedPreferences ColorUtilsCompanion(ObscuredSharedPreferencesModule obscuredSharedPreferencesModule, Context context, SharedPreferences sharedPreferences) {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SharedPreferences sharedPreferences2 = (SharedPreferences) Preconditions.IsEnabledMessage(obscuredSharedPreferencesModule.FlutterError(context, sharedPreferences), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 71 / 0;
        }
        return sharedPreferences2;
    }
}

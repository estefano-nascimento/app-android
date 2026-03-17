package br.com.xpinc.login.sharedpreferenceslegacy.di;

import android.content.Context;
import android.content.SharedPreferences;
import br.com.xpinc.login.sharedpreferenceslegacy.di.ObscuredSharedPreferencesModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ObscuredSharedPreferencesModule_Companion_ProvideTokenSharedPreferencesQualifierFactory implements Factory<SharedPreferences> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Context> ColorUtils;
    private final ObscuredSharedPreferencesModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SharedPreferences ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SharedPreferences sharedPreferencesFlutterError = FlutterError(this.IsEnabledMessage, this.ColorUtils.get());
        int i4 = IsEnabledMessageCompanion + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 37 / 0;
        }
        return sharedPreferencesFlutterError;
    }

    private static SharedPreferences FlutterError(ObscuredSharedPreferencesModule.Companion companion, Context context) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtils(context), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return (SharedPreferences) objIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

package br.com.xpinc.login.sharedpreferenceslegacy.data;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ObscuredSharedPreferences_Factory implements Factory<ObscuredSharedPreferences> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<SharedPreferences> FlutterError;
    private final Provider<Context> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ObscuredSharedPreferences obscuredSharedPreferencesIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return obscuredSharedPreferencesIsEnabledMessageCompanion;
        }
        throw null;
    }

    private ObscuredSharedPreferences IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ObscuredSharedPreferences obscuredSharedPreferences = new ObscuredSharedPreferences(this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return obscuredSharedPreferences;
    }
}

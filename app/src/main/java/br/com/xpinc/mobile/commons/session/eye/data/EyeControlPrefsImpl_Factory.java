package br.com.xpinc.mobile.commons.session.eye.data;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class EyeControlPrefsImpl_Factory implements Factory<EyeControlPrefsImpl> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<SharedPreferences> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        EyeControlPrefsImpl eyeControlPrefsImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 93;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return eyeControlPrefsImplIsEnabledMessageCompanion;
    }

    private EyeControlPrefsImpl_Factory(Provider<SharedPreferences> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private EyeControlPrefsImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        EyeControlPrefsImpl eyeControlPrefsImpl = new EyeControlPrefsImpl(this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return eyeControlPrefsImpl;
    }

    public static EyeControlPrefsImpl_Factory IsEnabledMessageCompanion(Provider<SharedPreferences> provider) {
        int i = 2 % 2;
        EyeControlPrefsImpl_Factory eyeControlPrefsImpl_Factory = new EyeControlPrefsImpl_Factory(provider);
        int i2 = FlutterError + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return eyeControlPrefsImpl_Factory;
        }
        throw null;
    }
}

package br.com.xp.analytics.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class LoginAppsFlyerModule_ProvideAppsFlyerTokenFactory implements Factory<String> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final LoginAppsFlyerModule FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        String strColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            strColorUtils = ColorUtils();
            int i3 = 99 / 0;
        } else {
            strColorUtils = ColorUtils();
        }
        int i4 = ColorUtils + 11;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return strColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private String ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError);
        int i4 = IsEnabledMessage + 27;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return strIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String IsEnabledMessageCompanion(LoginAppsFlyerModule loginAppsFlyerModule) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(loginAppsFlyerModule.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 19;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }
}

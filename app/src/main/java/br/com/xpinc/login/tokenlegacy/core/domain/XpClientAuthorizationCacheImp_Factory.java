package br.com.xpinc.login.tokenlegacy.core.domain;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class XpClientAuthorizationCacheImp_Factory implements Factory<XpClientAuthorizationCacheImp> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<SharedPreferences> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        XpClientAuthorizationCacheImp xpClientAuthorizationCacheImpFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 21 / 0;
        }
        return xpClientAuthorizationCacheImpFlutterError;
    }

    private XpClientAuthorizationCacheImp FlutterError() {
        int i = 2 % 2;
        XpClientAuthorizationCacheImp xpClientAuthorizationCacheImp = new XpClientAuthorizationCacheImp(this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 4 / 0;
        }
        return xpClientAuthorizationCacheImp;
    }
}

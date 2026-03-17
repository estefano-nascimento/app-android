package br.com.xpinc.mobile.commons.mvp;

import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class BaseActivity_MembersInjector implements MembersInjector<BaseActivity> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static void IsEnabledMessageCompanion(BaseActivity baseActivity, SecurityScreenCachingConfig securityScreenCachingConfig) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        baseActivity.securityScreenCachingConfig = securityScreenCachingConfig;
        int i4 = FlutterError + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void FlutterError(BaseActivity baseActivity, IAdobe iAdobe) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        baseActivity.adobe = iAdobe;
        int i4 = IsEnabledMessageCompanion + 109;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}

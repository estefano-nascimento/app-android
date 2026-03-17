package br.com.xpinc.mobile.commons.base;

import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class BaseMvvmActivity_MembersInjector implements MembersInjector<BaseMvvmActivity> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static void FlutterError(BaseMvvmActivity baseMvvmActivity, DaggerViewModelFactory daggerViewModelFactory) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        baseMvvmActivity.vmFactory = daggerViewModelFactory;
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 39;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void ColorUtilsCompanion(BaseMvvmActivity baseMvvmActivity, SecurityScreenCachingConfig securityScreenCachingConfig) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        baseMvvmActivity.securityScreenCachingConfig = securityScreenCachingConfig;
        if (i3 == 0) {
            int i4 = 26 / 0;
        }
    }

    public static void IsEnabledMessageCompanion(BaseMvvmActivity baseMvvmActivity, IAdobe iAdobe) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        baseMvvmActivity.adobe = iAdobe;
        int i4 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}

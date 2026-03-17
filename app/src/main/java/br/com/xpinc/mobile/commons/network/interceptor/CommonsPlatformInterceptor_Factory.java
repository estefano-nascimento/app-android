package br.com.xpinc.mobile.commons.network.interceptor;

import android.content.SharedPreferences;
import br.com.xpinc.platform.PlatformProvider;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsPlatformInterceptor_Factory implements Factory<CommonsPlatformInterceptor> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<PlatformProvider> ColorUtils;
    private final Provider<SharedPreferences> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private CommonsPlatformInterceptor_Factory(Provider<PlatformProvider> provider, Provider<SharedPreferences> provider2) {
        this.ColorUtils = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private CommonsPlatformInterceptor IsEnabledMessageCompanion() {
        int i = 2 % 2;
        CommonsPlatformInterceptor commonsPlatformInterceptor = new CommonsPlatformInterceptor(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 119;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 35 / 0;
        }
        return commonsPlatformInterceptor;
    }

    public static CommonsPlatformInterceptor_Factory IsEnabledMessageCompanion(Provider<PlatformProvider> provider, Provider<SharedPreferences> provider2) {
        int i = 2 % 2;
        CommonsPlatformInterceptor_Factory commonsPlatformInterceptor_Factory = new CommonsPlatformInterceptor_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return commonsPlatformInterceptor_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

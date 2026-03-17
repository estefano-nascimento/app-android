package br.com.xp.repository.network.interceptors;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes6.dex */
public final class HCaptchaInterceptor_Factory implements Factory<HCaptchaInterceptor> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final HCaptchaInterceptor_Factory FlutterError = new HCaptchaInterceptor_Factory();
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 21;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static HCaptchaInterceptor ColorUtils() {
        int i = 2 % 2;
        HCaptchaInterceptor hCaptchaInterceptor = new HCaptchaInterceptor();
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 58 / 0;
        }
        return hCaptchaInterceptor;
    }
}

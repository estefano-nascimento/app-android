package br.com.xp.carteira.splash.presentation;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SplashModule_ProvideShouldFinishForResultFactory implements Factory<Boolean> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<SplashActivity> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return boolColorUtils;
    }

    private Boolean ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Boolean.valueOf(ColorUtilsCompanion(this.FlutterError.get()));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean boolValueOf = Boolean.valueOf(ColorUtilsCompanion(this.FlutterError.get()));
        int i3 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 46 / 0;
        }
        return boolValueOf;
    }

    private static boolean ColorUtilsCompanion(SplashActivity splashActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            SplashModule.provideShouldFinishForResult(splashActivity);
            obj.hashCode();
            throw null;
        }
        boolean zProvideShouldFinishForResult = SplashModule.provideShouldFinishForResult(splashActivity);
        int i3 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return zProvideShouldFinishForResult;
        }
        obj.hashCode();
        throw null;
    }
}

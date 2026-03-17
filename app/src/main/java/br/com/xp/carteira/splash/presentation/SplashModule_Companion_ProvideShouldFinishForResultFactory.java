package br.com.xp.carteira.splash.presentation;

import br.com.xp.carteira.splash.presentation.SplashModule;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SplashModule_Companion_ProvideShouldFinishForResultFactory implements Factory<Boolean> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<SplashActivity> ColorUtilsCompanion;
    private final SplashModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 91;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return boolIsEnabledMessageCompanion;
    }

    private Boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolValueOf = Boolean.valueOf(ColorUtils(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get()));
        int i4 = IsEnabledMessage + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return boolValueOf;
    }

    private static boolean ColorUtils(SplashModule.Companion companion, SplashActivity splashActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            companion.ColorUtilsCompanion(splashActivity);
            obj.hashCode();
            throw null;
        }
        boolean zColorUtilsCompanion = companion.ColorUtilsCompanion(splashActivity);
        int i3 = FlutterError + 103;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return zColorUtilsCompanion;
        }
        throw null;
    }
}

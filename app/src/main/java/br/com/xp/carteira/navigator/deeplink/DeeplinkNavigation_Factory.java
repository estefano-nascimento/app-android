package br.com.xp.carteira.navigator.deeplink;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes6.dex */
public final class DeeplinkNavigation_Factory implements Factory<DeeplinkNavigation> {
    private static final DeeplinkNavigation_Factory ColorUtils = new DeeplinkNavigation_Factory();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DeeplinkNavigation deeplinkNavigationFlutterError = FlutterError();
        int i4 = FlutterError + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return deeplinkNavigationFlutterError;
    }

    static {
        int i = ColorUtilsCompanion + 73;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 38 / 0;
        }
    }

    private static DeeplinkNavigation FlutterError() {
        int i = 2 % 2;
        DeeplinkNavigation deeplinkNavigation = new DeeplinkNavigation();
        int i2 = FlutterError + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return deeplinkNavigation;
    }
}

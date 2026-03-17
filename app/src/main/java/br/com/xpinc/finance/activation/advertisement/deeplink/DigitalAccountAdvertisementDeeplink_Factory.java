package br.com.xpinc.finance.activation.advertisement.deeplink;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountAdvertisementDeeplink_Factory implements Factory<DigitalAccountAdvertisementDeeplink> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static final DigitalAccountAdvertisementDeeplink_Factory IsEnabledMessage = new DigitalAccountAdvertisementDeeplink_Factory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountAdvertisementDeeplink digitalAccountAdvertisementDeeplinkColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 67;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountAdvertisementDeeplinkColorUtilsCompanion;
    }

    static {
        int i = ColorUtils + 77;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static DigitalAccountAdvertisementDeeplink ColorUtilsCompanion() {
        int i = 2 % 2;
        DigitalAccountAdvertisementDeeplink digitalAccountAdvertisementDeeplink = new DigitalAccountAdvertisementDeeplink();
        int i2 = ColorUtilsCompanion + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountAdvertisementDeeplink;
    }

    public static DigitalAccountAdvertisementDeeplink_Factory IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        DigitalAccountAdvertisementDeeplink_Factory digitalAccountAdvertisementDeeplink_Factory = IsEnabledMessage;
        int i4 = i3 + 69;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 56 / 0;
        }
        return digitalAccountAdvertisementDeeplink_Factory;
    }
}
